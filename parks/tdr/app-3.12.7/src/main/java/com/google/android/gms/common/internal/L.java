package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class L extends T {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f26613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC2597b f26614f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected L(AbstractC2597b abstractC2597b, int i10, Bundle bundle) {
        super(abstractC2597b, Boolean.TRUE);
        this.f26614f = abstractC2597b;
        this.f26612d = i10;
        this.f26613e = bundle;
    }

    @Override // com.google.android.gms.common.internal.T
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.f26612d != 0) {
            this.f26614f.i0(1, null);
            Bundle bundle = this.f26613e;
            f(new com.google.android.gms.common.b(this.f26612d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f26614f.i0(1, null);
            f(new com.google.android.gms.common.b(8, null));
        }
    }

    protected abstract void f(com.google.android.gms.common.b bVar);

    protected abstract boolean g();

    @Override // com.google.android.gms.common.internal.T
    protected final void b() {
    }
}
