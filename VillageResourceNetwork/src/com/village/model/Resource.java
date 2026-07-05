package com.village.model;

public class Resource {
    private String resourceId;
    private String name;
    private String category;
    private String ownerId;
    private boolean isAvailable;
    private String condition;

    public Resource(String resourceId, String name, String category, String ownerId, String condition) {
        this.resourceId = resourceId;
        this.name = name;
        this.category = category;
        this.ownerId = ownerId;
        this.condition = condition;
        this.isAvailable = true;
    }

    public String getResourceId() { return resourceId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getOwnerId() { return ownerId; }
    public boolean isAvailable() { return isAvailable; }
    public String getCondition() { return condition; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return "Resource{name='" + name + "', category='" + category +
                "', available=" + isAvailable + ", condition='" + condition + "'}";
    }
}
