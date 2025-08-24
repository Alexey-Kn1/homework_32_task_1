import com.fasterxml.jackson.annotation.JsonProperty;

public class FactAboutCat {
    private String id;
    private String text;
    private String type;

    public Long getUpvotes() {
        return upvotes;
    }

    public void setUpvotes(Long upvotes) {
        this.upvotes = upvotes;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String user;
    private Long upvotes;

    public FactAboutCat(
        @JsonProperty("id") String id,
        @JsonProperty("text") String text,
        @JsonProperty("type") String type,
        @JsonProperty("user") String user,
        @JsonProperty("upvotes") Long upvotes
    ) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.user = user;
        this.upvotes = upvotes;
    }

    @Override
    public String toString() {
        return String.format(
                """
                        {
                            "id": "%s",
                            "text": "%s",
                            "type": "%s",
                            "user": "%s",
                            "upvotes": %d,
                        }""",
                id,
                text,
                type,
                user,
                upvotes
        );
    }
}
