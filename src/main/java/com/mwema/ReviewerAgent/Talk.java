package com.mwema.ReviewerAgent;

public record Talk (
        String title,
        String description,
        String level,
        String format,
        Track track
){
    public String toPrompt(){
        return """
                Title: %s,
                Description: %s,
                Level: %s,
                Format: %s,
                Track: %s
                """.formatted(title, description, level, format, track.name());
    }
}
