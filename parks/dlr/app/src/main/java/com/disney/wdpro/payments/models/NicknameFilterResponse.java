package com.disney.wdpro.payments.models;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class NicknameFilterResponse implements Serializable {
    private static final long serialVersionUID = 842361241344080363L;
    private boolean dirtyWordFound;

    public NicknameFilterResponse(boolean z) {
        this.dirtyWordFound = z;
    }

    public boolean isDirtyWordFound() {
        return this.dirtyWordFound;
    }

    public void setDirtyWordFound(boolean z) {
        this.dirtyWordFound = z;
    }
}
