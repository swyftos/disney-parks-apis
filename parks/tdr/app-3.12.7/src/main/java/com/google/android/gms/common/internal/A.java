package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class A extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f26594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f26595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f26596c;

    A(Intent intent, Activity activity, int i10) {
        this.f26594a = intent;
        this.f26595b = activity;
        this.f26596c = i10;
    }

    @Override // com.google.android.gms.common.internal.C
    public final void a() {
        Intent intent = this.f26594a;
        if (intent != null) {
            this.f26595b.startActivityForResult(intent, this.f26596c);
        }
    }
}
