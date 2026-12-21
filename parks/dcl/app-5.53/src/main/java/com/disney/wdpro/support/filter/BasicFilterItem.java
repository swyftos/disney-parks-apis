package com.disney.wdpro.support.filter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
