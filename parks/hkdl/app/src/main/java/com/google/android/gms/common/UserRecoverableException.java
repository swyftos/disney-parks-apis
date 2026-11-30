package com.google.android.gms.common;

import android.content.Intent;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class UserRecoverableException extends Exception {
    private final Intent zza;

    public UserRecoverableException(String str, Intent intent) {
        super(str);
        this.zza = intent;
    }

    public Intent getIntent() {
        return new Intent(this.zza);
    }
}
