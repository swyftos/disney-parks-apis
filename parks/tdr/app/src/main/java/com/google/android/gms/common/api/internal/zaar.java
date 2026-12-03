package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zac;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zaar extends zac {
    private final WeakReference f;

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    public final void A0(com.google.android.gms.signin.internal.d dVar) {
        C0805y c0805y = (C0805y) this.f.get();
        if (c0805y == null) {
            return;
        }
        C0805y.a(c0805y);
        new C0804x(this, c0805y, c0805y, dVar);
        throw null;
    }
}
