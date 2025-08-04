package urls;

public enum Links {
   ANDERSEN ("https://qa-course-01.andersenlab.com/login");
    private final String url;

    Links(String url) {
        this.url = url;
    }

    public String getLink() {
        return url;
    }
}

