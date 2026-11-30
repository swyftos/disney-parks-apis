package com.google.android.recaptcha.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes30.dex */
public class zzsx extends IOException {
    private boolean zza;

    public zzsx(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    final void zza() {
        this.zza = true;
    }

    final boolean zzb() {
        return this.zza;
    }

    public zzsx(String str) {
        super(str);
    }
}
