import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Directory implements FileSystemElement {
    private final String name;
    private final List<FileSystemElement> children = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public Directory add(FileSystemElement child) {
        children.add(child);
        return this;
    }

    public List<FileSystemElement> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        // Pre-order: visit the directory itself, then its children
        visitor.visit(this);
        for (FileSystemElement child : children) {
            child.accept(visitor);
        }
    }

    @Override
    public String toString() {
        return "Dir(" + name + ")";
    }
}
