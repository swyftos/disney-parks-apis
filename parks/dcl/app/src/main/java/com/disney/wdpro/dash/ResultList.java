package com.disney.wdpro.dash;

import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class ResultList<E> extends ArrayList<E> implements Result<E> {
    private boolean success;

    @Override // com.disney.wdpro.dash.Result
    public void addChangeListener(ChangeListener<Result<E>> changeListener) {
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }
}
