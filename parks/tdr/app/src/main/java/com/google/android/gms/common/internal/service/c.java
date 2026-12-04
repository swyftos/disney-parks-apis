package com.google.android.gms.common.internal.service;

import X4.AbstractC0766j;
import X4.C0767k;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.AbstractC0797p;
import com.google.android.gms.common.api.internal.InterfaceC0795n;
import com.google.android.gms.common.internal.C0823q;
import com.google.android.gms.common.internal.C0825t;
import com.google.android.gms.common.internal.InterfaceC0824s;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c extends com.google.android.gms.common.api.b implements InterfaceC0824s {
    private static final com.google.android.gms.common.api.a.g k;
    private static final com.google.android.gms.common.api.a.AbstractC0051a l;
    private static final com.google.android.gms.common.api.a m;
    public static final /* synthetic */ int n = 0;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        k = gVar;
        b bVar = new b();
        l = bVar;
        m = new com.google.android.gms.common.api.a("ClientTelemetry.API", bVar, gVar);
    }

    public c(Context context, C0825t c0825t) {
        super(context, (com.google.android.gms.common.api.a<C0825t>) m, c0825t, com.google.android.gms.common.api.b.a.c);
    }

    @Override // com.google.android.gms.common.internal.InterfaceC0824s
    public final AbstractC0766j<Void> d(final C0823q c0823q) {
        AbstractC0797p.a aVarA = AbstractC0797p.a();
        aVarA.d(H4.d.a);
        aVarA.c(false);
        aVarA.b(new InterfaceC0795n() { // from class: com.google.android.gms.common.internal.service.a
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final void a(Object obj, Object obj2) throws RemoteException {
                int i = c.n;
                ((zai) ((d) obj).D()).r4(c0823q);
                ((C0767k) obj2).c(null);
            }
        });
        return k(aVarA.a());
    }
}
