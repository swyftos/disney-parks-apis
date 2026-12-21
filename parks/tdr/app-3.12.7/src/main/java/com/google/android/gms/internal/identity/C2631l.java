package com.google.android.gms.internal.identity;

import P4.h;
import P4.j;
import W4.AbstractC2002j;
import W4.C2003k;
import android.app.PendingIntent;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.AbstractC2586p;
import com.google.android.gms.common.api.internal.InterfaceC2584n;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2631l extends b implements h {
    public C2631l(Context context) {
        super(context, (a<a.d.c>) C2624e.f26941l, a.d.f26366a, b.a.f26377c);
    }

    @Override // P4.h
    public final AbstractC2002j<Void> b(final List<String> list) {
        return o(AbstractC2586p.a().b(new InterfaceC2584n() { // from class: com.google.android.gms.internal.location.n
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final /* synthetic */ void b(Object obj, Object obj2) throws RemoteException {
                ((A) obj).m0(K.h(list), (C2003k) obj2);
            }
        }).e(2425).a());
    }

    @Override // P4.h
    public final AbstractC2002j<Void> e(final j jVar, final PendingIntent pendingIntent) {
        return o(AbstractC2586p.a().b(new InterfaceC2584n() { // from class: com.google.android.gms.internal.location.o
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final /* synthetic */ void b(Object obj, Object obj2) throws RemoteException {
                ((A) obj).l0(jVar, pendingIntent, (C2003k) obj2);
            }
        }).e(2424).a());
    }

    @Override // P4.h
    public final AbstractC2002j<Void> g(final PendingIntent pendingIntent) {
        return o(AbstractC2586p.a().b(new InterfaceC2584n() { // from class: com.google.android.gms.internal.location.m
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final /* synthetic */ void b(Object obj, Object obj2) throws RemoteException {
                ((A) obj).m0(K.X(pendingIntent), (C2003k) obj2);
            }
        }).e(2425).a());
    }
}
