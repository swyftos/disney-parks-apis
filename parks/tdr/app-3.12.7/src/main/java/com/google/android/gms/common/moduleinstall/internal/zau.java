package com.google.android.gms.common.moduleinstall.internal;

import W4.C2003k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2579i;
import com.google.android.gms.common.api.internal.C2587q;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zau extends zaa {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ AtomicReference f26809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ C2003k f26810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ p318y4.a f26811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ k f26812i;

    zau(k kVar, AtomicReference atomicReference, C2003k c2003k, p318y4.a aVar) {
        this.f26812i = kVar;
        this.f26809f = atomicReference;
        this.f26810g = c2003k;
        this.f26811h = aVar;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void h2(Status status, p318y4.g gVar) {
        if (gVar != null) {
            this.f26809f.set(gVar);
        }
        C2587q.c(status, null, this.f26810g);
        if (!status.b0() || (gVar != null && gVar.X())) {
            this.f26812i.n(C2579i.c(this.f26811h, p318y4.a.class.getSimpleName()), 27306);
        }
    }
}
