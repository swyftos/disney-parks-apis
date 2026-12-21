package com.google.mlkit.common;

import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class MlKitException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32285a;

    public MlKitException(String str, int i10) {
        super(C2608m.g(str, "Provided message must not be empty."));
        this.f32285a = i10;
    }

    public int a() {
        return this.f32285a;
    }

    public MlKitException(String str, int i10, Throwable th) {
        super(C2608m.g(str, "Provided message must not be empty."), th);
        this.f32285a = i10;
    }
}
