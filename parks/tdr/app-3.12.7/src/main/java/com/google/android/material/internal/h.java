package com.google.android.material.internal;

import android.widget.Checkable;
import com.google.android.material.internal.h;

/* JADX INFO: compiled from: MaterialCheckable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface h<T extends h<T>> extends Checkable {

    /* JADX INFO: compiled from: MaterialCheckable.java */
    public interface a<C> {
        void a(C c10, boolean z10);
    }

    int getId();

    void setInternalOnCheckedChangeListener(a<T> aVar);
}
