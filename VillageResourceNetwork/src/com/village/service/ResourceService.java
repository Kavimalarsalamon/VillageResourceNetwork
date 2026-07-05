package com.village.service;

import com.village.model.Resource;
import java.util.ArrayList;
import java.util.List;

public class ResourceService {
    private List<Resource> resources = new ArrayList<>();
    private int idCounter = 1;

    // Add new resource
    public Resource addResource(String name, String category, String ownerId, String condition) {
        String resourceId = "R" + String.format("%03d", idCounter++);
        Resource r = new Resource(resourceId, name, category, ownerId, condition);
        resources.add(r);
        System.out.println("Resource added: " + name + " (ID: " + resourceId + ")");
        return r;
    }

    // Get all available resources
    public List<Resource> getAvailableResources() {
        List<Resource> available = new ArrayList<>();
        for (Resource r : resources) {
            if (r.isAvailable()) available.add(r);
        }
        return available;
    }

    // Search by category
    public List<Resource> searchByCategory(String category) {
        List<Resource> result = new ArrayList<>();
        for (Resource r : resources) {
            if (r.getCategory().equalsIgnoreCase(category) && r.isAvailable()) {
                result.add(r);
            }
        }
        return result;
    }

    // Get resource by ID
    public Resource getResourceById(String resourceId) {
        for (Resource r : resources) {
            if (r.getResourceId().equals(resourceId)) return r;
        }
        return null;
    }

    // Get resources by owner
    public List<Resource> getResourcesByOwner(String ownerId) {
        List<Resource> result = new ArrayList<>();
        for (Resource r : resources) {
            if (r.getOwnerId().equals(ownerId)) result.add(r);
        }
        return result;
    }
}
