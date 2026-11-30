package com.disney.wdpro.support.filter;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BasicFilterItem implements FilterItem {
    private static final long serialVersionUID = 1;
    private final boolean defaultSelection;
    private final String id;
    private final String value;

    public BasicFilterItem(String id, String value, boolean defaultSelection) {
        this.id = id;
        this.value = value;
        this.defaultSelection = defaultSelection;
    }

    @Override // com.disney.wdpro.support.filter.FilterItem
    public String getId() {
        return this.id;
    }

    @Override // com.disney.wdpro.support.filter.FilterItem
    public String getValue() {
        return this.value;
    }

    @Override // com.disney.wdpro.support.filter.FilterItem
    public boolean isDefault() {
        return this.defaultSelection;
    }

    public int hashCode() {
        return getId().hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        return getId().equals(((BasicFilterItem) obj).getId());
    }
}
