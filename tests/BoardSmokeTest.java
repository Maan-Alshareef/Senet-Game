public class BoardSmokeTest {
    private static final PlayerColor WHITE = PlayerColor.WHITE;
    private static final PlayerColor BLACK = PlayerColor.BLACK;

    private static void check(boolean valid, String message) {
        if (!valid) throw new AssertionError(message);
    }

    private static Board withWhiteAt(int square) {
        Board board = new Board();
        board.getSquare(square).setPiece(new Piece(WHITE));
        return board;
    }

    public static void main(String[] args) {
        Board start = withWhiteAt(5);
        start.getSquare(7).setPiece(new Piece(BLACK));
        Board swapped = start.applyMove(start.getLegalMoves(WHITE, 2).get(0));
        check(swapped.getSquare(5).hasPiece(BLACK), "Opponent should move to the vacated square");
        check(swapped.getSquare(7).hasPiece(WHITE), "Moving piece should land on square 7");
        check(start.getSquare(5).hasPiece(WHITE), "Simulated moves must leave the parent board intact");

        Board beforeGate = withWhiteAt(25);
        check(beforeGate.getLegalMoves(WHITE, 2).isEmpty(), "Cannot skip square 26");
        Board gate = withWhiteAt(26);
        Board water = gate.applyMove(gate.getLegalMoves(WHITE, 1).get(0));
        check(water.getSquare(15).hasPiece(WHITE), "Water returns a piece to Rebirth");

        Board end = withWhiteAt(28);
        check(end.getLegalMoves(WHITE, 2).isEmpty(), "Square 28 requires a three");
        Board won = end.applyMove(end.getLegalMoves(WHITE, 3).get(0));
        check(won.isFinished(WHITE), "The last exit wins");
        double total = StickThrow.getProbabilities().values().stream().mapToDouble(Double::doubleValue).sum();
        check(Math.abs(total - 1.0) < 1e-10, "Throw probabilities must add up to one");
        System.out.println("All Senet board checks passed.");
    }
}
