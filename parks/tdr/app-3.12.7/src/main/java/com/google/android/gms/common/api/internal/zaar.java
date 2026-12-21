package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zac;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zaar extends zac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WeakReference f26560f;

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    public final void A0(com.google.android.gms.signin.internal.d dVar) {
        C2594y c2594y = (C2594y) this.f26560f.get();
        if (c2594y == null) {
            return;
        }
        C2594y.a(c2594y);
        new C2593x(this, c2594y, c2594y, dVar);
        throw null;
    }
}
