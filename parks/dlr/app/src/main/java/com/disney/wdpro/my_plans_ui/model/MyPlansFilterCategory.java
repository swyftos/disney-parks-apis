package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.support.filter.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public enum MyPlansFilterCategory implements e {
    DATE(true),
    TYPE(true);

    private final boolean multipleSelectionAllowed;

    MyPlansFilterCategory(boolean z) {
        this.multipleSelectionAllowed = z;
    }

    public boolean isMultipleSelectionAllowed() {
        return this.multipleSelectionAllowed;
    }
}
