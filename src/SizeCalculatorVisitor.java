public class SizeCalculatorVisitor implements FileSystemVisitor {
    private int totalMb = 0;

    @Override
    public void visit(File file) {
        totalMb += file.getSizeMb();
    }

    @Override
    public void visit(Directory directory) {
        // nothing to add for directories themselves
    }

    public int getTotalMb() {
        return totalMb;
    }
}
