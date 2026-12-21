package com.google.android.gms.common.internal.service;

import W4.AbstractC2002j;
import W4.C2003k;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.AbstractC2586p;
import com.google.android.gms.common.api.internal.InterfaceC2584n;
import com.google.android.gms.common.internal.C2612q;
import com.google.android.gms.common.internal.C2614t;
import com.google.android.gms.common.internal.InterfaceC2613s;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c extends com.google.android.gms.common.api.b implements InterfaceC2613s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g f26766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0285a f26767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f26768m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f26769n = 0;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        f26766k = gVar;
        b bVar = new b();
        f26767l = bVar;
        f26768m = new com.google.android.gms.common.api.a("ClientTelemetry.API", bVar, gVar);
    }

    public c(Context context, C2614t c2614t) {
        super(context, (com.google.android.gms.common.api.a<C2614t>) f26768m, c2614t, com.google.android.gms.common.api.b.a.f26377c);
    }

    @Override // com.google.android.gms.common.internal.InterfaceC2613s
    public final AbstractC2002j<Void> c(final C2612q c2612q) {
        AbstractC2586p.a aVarA = AbstractC2586p.a();
        aVarA.d(G4.d.f2324a);
        aVarA.c(false);
        aVarA.b(new InterfaceC2584n() { // from class: com.google.android.gms.common.internal.service.a
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final void b(Object obj, Object obj2) throws RemoteException {
                int i10 = c.f26769n;
                ((zai) ((d) obj).D()).r4(c2612q);
                ((C2003k) obj2).c(null);
            }
        });
        return k(aVarA.a());
    }
}
