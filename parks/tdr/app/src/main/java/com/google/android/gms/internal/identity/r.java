package com.google.android.gms.internal.identity;

import Q4.m;
import Q4.n;
import X4.AbstractC0766j;
import X4.C0767k;
import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.AbstractC0797p;
import com.google.android.gms.common.api.internal.InterfaceC0795n;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class r extends b implements Q4.r {
    public r(Activity activity) {
        super(activity, (a<a.d.c>) C0835e.l, a.d.a, b.a.c);
    }

    @Override // Q4.r
    public final AbstractC0766j<n> h(final m mVar) {
        return l(AbstractC0797p.a().b(new InterfaceC0795n() { // from class: com.google.android.gms.internal.location.s
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final /* synthetic */ void a(Object obj, Object obj2) throws RemoteException {
                C0767k c0767k = (C0767k) obj2;
                A a = (A) obj;
                m mVar2 = mVar;
                C0819m.b(mVar2 != null, "locationSettingsRequest can't be null");
                ((zzv) a.D()).U3(mVar2, new zzde(c0767k), null);
            }
        }).e(2426).a());
    }
}
