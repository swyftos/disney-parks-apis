package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class x extends z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Callable f26841f;

    /* synthetic */ x(Callable callable, w wVar) {
        super();
        this.f26841f = callable;
    }

    @Override // com.google.android.gms.common.z
    final String a() {
        try {
            return (String) this.f26841f.call();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
