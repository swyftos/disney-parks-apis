package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class zzan extends zzam {
    private boolean zzwd;

    protected zzan(zzap zzapVar) {
        super(zzapVar);
    }

    protected abstract void zzaw();

    public final boolean isInitialized() {
        return this.zzwd;
    }

    protected final void zzdb() {
        if (!isInitialized()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzag() {
        zzaw();
        this.zzwd = true;
    }
}
