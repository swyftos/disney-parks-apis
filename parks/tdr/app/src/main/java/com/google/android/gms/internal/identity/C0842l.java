package com.google.android.gms.internal.identity;

import Q4.h;
import Q4.j;
import X4.AbstractC0766j;
import X4.C0767k;
import android.app.PendingIntent;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.AbstractC0797p;
import com.google.android.gms.common.api.internal.InterfaceC0795n;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0842l extends b implements h {
    public C0842l(Context context) {
        super(context, (a<a.d.c>) C0835e.l, a.d.a, b.a.c);
    }

    @Override // Q4.h
    public final AbstractC0766j<Void> a(final List<String> list) {
        return o(AbstractC0797p.a().b(new InterfaceC0795n() { // from class: com.google.android.gms.internal.location.n
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final /* synthetic */ void a(Object obj, Object obj2) throws RemoteException {
                ((A) obj).m0(K.h(list), (C0767k) obj2);
            }
        }).e(2425).a());
    }

    @Override // Q4.h
    public final AbstractC0766j<Void> g(final PendingIntent pendingIntent) {
        return o(AbstractC0797p.a().b(new InterfaceC0795n() { // from class: com.google.android.gms.internal.location.m
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final /* synthetic */ void a(Object obj, Object obj2) throws RemoteException {
                ((A) obj).m0(K.X(pendingIntent), (C0767k) obj2);
            }
        }).e(2425).a());
    }

    @Override // Q4.h
    public final AbstractC0766j<Void> i(final j jVar, final PendingIntent pendingIntent) {
        return o(AbstractC0797p.a().b(new InterfaceC0795n() { // from class: com.google.android.gms.internal.location.o
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final /* synthetic */ void a(Object obj, Object obj2) throws RemoteException {
                ((A) obj).l0(jVar, pendingIntent, (C0767k) obj2);
            }
        }).e(2424).a());
    }
}
