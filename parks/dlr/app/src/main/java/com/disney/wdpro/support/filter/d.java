package com.disney.wdpro.support.filter;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class d implements w {
    private static final long serialVersionUID = 1;
    private final boolean defaultSelection;
    private final String id;
    private final String value;

    public d(String str, String str2, boolean z) {
        this.id = str;
        this.value = str2;
        this.defaultSelection = z;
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
        return getId().equals(((d) obj).getId());
    }

    @Override // com.disney.wdpro.support.filter.w
    public String getId() {
        return this.id;
    }

    @Override // com.disney.wdpro.support.filter.w
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return getId().hashCode();
    }
}
