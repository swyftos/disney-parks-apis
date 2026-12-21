package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.feature.menu.model.MenuImages;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Menu implements Serializable {
    private String displayName;
    private MenuGroup[] groups;
    private String id;
    private MenuImages images = null;
    private String name;
    private String type;

    public enum MenuType {
        ADULT,
        CHILD,
        BEVERAGE,
        SNACK,
        DINNER,
        REMY,
        f0ENCHANT
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public MenuGroup[] getGroups() {
        return this.groups;
    }

    public MenuImages getImages() {
        return this.images;
    }

    public void setImages(MenuImages images) {
        this.images = images;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }
}
