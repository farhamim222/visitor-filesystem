import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

public class SearchVisitor implements FileSystemVisitor {
    private final Predicate<File> matcher;
    private final List<File> matches = new ArrayList<>();

    // Factory: search by file-name ending (extension)
    public static SearchVisitor byExtension(String extensionWithDot) {
        String ext = extensionWithDot.toLowerCase(Locale.ROOT);
        return new SearchVisitor(f -> f.getName().toLowerCase(Locale.ROOT).endsWith(ext));
    }

    // Factory: search by substring in name
    public static SearchVisitor nameContains(String fragment) {
        String frag = fragment.toLowerCase(Locale.ROOT);
        return new SearchVisitor(f -> f.getName().toLowerCase(Locale.ROOT).contains(frag));
    }

    // Generic constructor using any predicate
    public SearchVisitor(Predicate<File> matcher) {
        this.matcher = matcher;
    }

    @Override
    public void visit(File file) {
        if (matcher.test(file)) {
            matches.add(file);
        }
    }

    @Override
    public void visit(Directory directory) {
        // directories are not matched in this visitor, only files
    }

    public List<File> getMatches() {
        return List.copyOf(matches);
    }
}
