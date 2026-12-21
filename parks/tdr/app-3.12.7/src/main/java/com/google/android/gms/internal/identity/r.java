package com.google.android.gms.internal.identity;

import P4.m;
import P4.n;
import W4.AbstractC2002j;
import W4.C2003k;
import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.AbstractC2586p;
import com.google.android.gms.common.api.internal.InterfaceC2584n;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class r extends b implements P4.r {
    public r(Activity activity) {
        super(activity, (a<a.d.c>) C2624e.f26941l, a.d.f26366a, b.a.f26377c);
    }

    @Override // P4.r
    public final AbstractC2002j<n> f(final m mVar) {
        return l(AbstractC2586p.a().b(new InterfaceC2584n() { // from class: com.google.android.gms.internal.location.s
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final /* synthetic */ void b(Object obj, Object obj2) throws RemoteException {
                C2003k c2003k = (C2003k) obj2;
                A a10 = (A) obj;
                m mVar2 = mVar;
                C2608m.b(mVar2 != null, "locationSettingsRequest can't be null");
                ((zzv) a10.D()).f1(mVar2, new zzde(c2003k), null);
            }
        }).e(2426).a());
    }
}
