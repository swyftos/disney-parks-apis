package com.google.ar.core;

import com.disney.id.android.OneIDError;

/* JADX INFO: compiled from: ArCoreApk.java */
/* JADX INFO: loaded from: classes6.dex */
final enum a extends ArCoreApk.Availability {
    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ a() {
        int i = 0;
        super(OneIDError.UNKNOWN, i, i, null);
    }

    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isUnknown() {
        return true;
    }
}
