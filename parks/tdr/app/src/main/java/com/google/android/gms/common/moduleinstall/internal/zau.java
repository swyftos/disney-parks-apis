package com.google.android.gms.common.moduleinstall.internal;

import X4.C0767k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0790i;
import com.google.android.gms.common.api.internal.C0798q;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zau extends zaa {
    final /* synthetic */ AtomicReference f;
    final /* synthetic */ C0767k g;
    final /* synthetic */ p078z4.a h;
    final /* synthetic */ k i;

    zau(k kVar, AtomicReference atomicReference, C0767k c0767k, p078z4.a aVar) {
        this.i = kVar;
        this.f = atomicReference;
        this.g = c0767k;
        this.h = aVar;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void B3(Status status, p078z4.g gVar) {
        if (gVar != null) {
            this.f.set(gVar);
        }
        C0798q.c(status, null, this.g);
        if (!status.b0() || (gVar != null && gVar.X())) {
            this.i.n(C0790i.c(this.h, p078z4.a.class.getSimpleName()), 27306);
        }
    }
}
