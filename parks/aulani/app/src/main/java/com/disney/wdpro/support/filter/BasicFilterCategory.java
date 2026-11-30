package com.disney.wdpro.support.filter;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BasicFilterCategory implements FilterCategory {
    private static final long serialVersionUID = 1;
    private final boolean multipleSelectionAllowed;

    public BasicFilterCategory(boolean multipleSelectionAllowed) {
        this.multipleSelectionAllowed = multipleSelectionAllowed;
    }

    @Override // com.disney.wdpro.support.filter.FilterCategory
    public boolean isMultipleSelectionAllowed() {
        return this.multipleSelectionAllowed;
    }
}
