package com.google.mlkit.common;

import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class MlKitException extends Exception {
    private final int a;

    public MlKitException(String str, int i) {
        super(C0819m.g(str, "Provided message must not be empty."));
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public MlKitException(String str, int i, Throwable th) {
        super(C0819m.g(str, "Provided message must not be empty."), th);
        this.a = i;
    }
}
