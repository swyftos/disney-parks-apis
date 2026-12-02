package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.db.entities.ContentImage;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class Product implements Serializable {
    private String description;
    private String id;
    private ContentImage images;
    private String name;

    public String getId() {
        return this.id;
    }

    public String getDescription() {
        return this.description;
    }

    public String getName() {
        return this.name;
    }

    public ContentImage getImages() {
        return this.images;
    }

    public String toString() {
        return "Product [id = " + this.id + ", description = " + this.description + ", name = " + this.name + "]";
    }
}
