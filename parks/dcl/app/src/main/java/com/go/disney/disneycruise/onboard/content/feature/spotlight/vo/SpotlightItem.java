package com.go.disney.disneycruise.onboard.content.feature.spotlight.vo;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class SpotlightItem implements Serializable {
    private String description;
    private String imageUrl;
    private String name;

    public SpotlightItem(String name, String description, String imageUrl) {
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SpotlightItem)) {
            return false;
        }
        SpotlightItem spotlightItem = (SpotlightItem) obj;
        return this.name.equals(spotlightItem.getName()) && this.description.equals(spotlightItem.getDescription()) && this.imageUrl.equals(spotlightItem.getImageUrl());
    }
}
