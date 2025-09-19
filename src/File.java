public class File implements FileSystemElement {
    private final String name;   // e.g., "notes.txt"
    private final int sizeMb;    // size in megabytes

    public File(String name, int sizeMb) {
        this.name = name;
        this.sizeMb = sizeMb;
    }

    public int getSizeMb() {
        return sizeMb;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return name + " (" + sizeMb + " MB)";
    }
}
