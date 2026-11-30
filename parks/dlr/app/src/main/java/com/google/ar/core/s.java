package com.google.ar.core;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final enum s extends ArCoreApk.Availability {
    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ s() {
        int i = 1;
        super("UNKNOWN_CHECKING", i, i, null);
    }

    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isTransient() {
        return true;
    }

    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isUnknown() {
        return true;
    }
}
