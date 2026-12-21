package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzqa {
    private final byte[] buffer;
    private final zzqj zzawd;

    private zzqa(int i) {
        byte[] bArr = new byte[i];
        this.buffer = bArr;
        this.zzawd = zzqj.zzg(bArr);
    }

    public final zzps zzng() {
        if (this.zzawd.zzoi() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        return new zzqc(this.buffer);
    }

    public final zzqj zznh() {
        return this.zzawd;
    }

    /* synthetic */ zzqa(int i, zzpt zzptVar) {
        this(i);
    }
}
