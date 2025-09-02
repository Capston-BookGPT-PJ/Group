package com.example.meltingbooks.network.group;

import java.io.Serializable;

public class GroupResponse implements Serializable {
    private int id;
    private String name;
    private String description;
    private String groupImageUrl;
    private String category;
    private int memberCount;
    private String createdAt;

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getGroupImageUrl() { return groupImageUrl; }
    public String getCategory() { return category; }
    public int getMemberCount() { return memberCount; }
    public String getCreatedAt() { return createdAt; }
}
