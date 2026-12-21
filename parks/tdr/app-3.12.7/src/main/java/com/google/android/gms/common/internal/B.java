package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.InterfaceC2577g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class B extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f26597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ InterfaceC2577g f26598b;

    B(Intent intent, InterfaceC2577g interfaceC2577g, int i10) {
        this.f26597a = intent;
        this.f26598b = interfaceC2577g;
    }

    @Override // com.google.android.gms.common.internal.C
    public final void a() {
        Intent intent = this.f26597a;
        if (intent != null) {
            this.f26598b.startActivityForResult(intent, 2);
        }
    }
}
