
package com.resumematcher.dto;

public class JobResponse {

    private Long id;
    private String title;
    private String description;
    private String requiredSkills;

    public JobResponse() {
    }

    public JobResponse(
            Long id,
            String title,
            String description,
            String requiredSkills) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.requiredSkills = requiredSkills;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }
}
