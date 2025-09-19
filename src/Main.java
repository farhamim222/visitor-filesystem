public class Main {
    public static void main(String[] args) {
        // Build a small file system tree:
        Directory root = new Directory("root");
        Directory photos = new Directory("photos");
        Directory docs = new Directory("docs");
        Directory projects = new Directory("projects");

        root.add(new File("readme.txt", 1))
                .add(photos.add(new File("family.jpg", 4))
                        .add(new File("trip.png", 6)))
                .add(docs.add(new File("cv.pdf", 2))
                        .add(new File("thesis.docx", 12)))
                .add(projects.add(new File("app.jar", 35))
                        .add(new File("notes.md", 1)));

        // 1) Calculate total size
        SizeCalculatorVisitor sizeVisitor = new SizeCalculatorVisitor();
        root.accept(sizeVisitor);
        System.out.println("Total size: " + sizeVisitor.getTotalMb() + " MB");

        // 2) Search: find all .txt and .md files
        SearchVisitor txtSearch = SearchVisitor.byExtension(".txt");
        root.accept(txtSearch);
        System.out.println("TXT files:");
        txtSearch.getMatches().forEach(f -> System.out.println(" - " + f));

        SearchVisitor mdSearch = SearchVisitor.byExtension(".md");
        root.accept(mdSearch);
        System.out.println("MD files:");
        mdSearch.getMatches().forEach(f -> System.out.println(" - " + f));

        // 3) Another search: name contains "app"
        SearchVisitor nameSearch = SearchVisitor.nameContains("app");
        root.accept(nameSearch);
        System.out.println("Name contains 'app':");
        nameSearch.getMatches().forEach(f -> System.out.println(" - " + f));
    }
}
