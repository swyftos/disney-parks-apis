package com.sticky.emokeyboard.continuous;

import disney.com.stickies.lib.beans.Category;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CategoryListItem {
    private Category category;
    private boolean selected;

    public CategoryListItem(Category category) {
        this.category = category;
    }

    public Category getCategory() {
        return this.category;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }
}
