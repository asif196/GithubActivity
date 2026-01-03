package ResponseSchema;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;
import java.util.Map;

public class Event {
    private String id;
    private String type;
    private Map<String, Object> actor;
    private Map<String, Object> repo;
    private Map<String, Object> payload;

    @JsonProperty("public")
    private Boolean isPublic;

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getPublic() {
        return isPublic;
    }

    public void setPublic(Boolean aPublic) {
        isPublic = aPublic;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public void setPayload(Map<String, Object> payload) {
        this.payload = payload;
    }

    public Map<String, Object> getRepo() {
        return repo;
    }

    public void setRepo(Map<String, Object> repo) {
        this.repo = repo;
    }

    public Map<String, Object> getActor() {
        return actor;
    }

    public void setActor(Map<String, Object> actor) {
        this.actor = actor;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @JsonProperty("created_at")
    private Date createdAt;
}
