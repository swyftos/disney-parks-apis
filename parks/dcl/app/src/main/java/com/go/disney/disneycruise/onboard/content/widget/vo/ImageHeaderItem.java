package com.go.disney.disneycruise.onboard.content.widget.vo;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ImageHeaderItem implements Serializable {
    private boolean iconVisible;
    private String imageUrl;
    private String title;

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isIconVisible() {
        return this.iconVisible;
    }

    public void setIconVisible(boolean iconVisible) {
        this.iconVisible = iconVisible;
    }
}
