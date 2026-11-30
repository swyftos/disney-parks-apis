package com.sticky.emokeyboard.continuous;

import disney.com.stickies.lib.beans.Category;

/* JADX INFO: loaded from: classes6.dex */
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
