package com.google.android.gms.internal.identity;

import Q4.InterfaceC0753d;
import Q4.k;
import X4.AbstractC0766j;
import X4.C0767k;
import android.app.Activity;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.C0789h;
import com.google.android.gms.common.api.internal.C0790i;
import com.google.android.gms.common.api.internal.C0794m;
import com.google.android.gms.common.api.internal.InterfaceC0795n;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0835e extends b implements InterfaceC0753d {
    static final a.g k;
    public static final a l;
    private static final Object m;

    static {
        a.g gVar = new a.g();
        k = gVar;
        l = new a("LocationServices.API", new b(), gVar);
        m = new Object();
    }

    public C0835e(Activity activity) {
        super(activity, (a<a.d.c>) l, a.d.a, b.a.c);
    }

    private final AbstractC0766j w(final LocationRequest locationRequest, C0789h c0789h) {
        final C0834d c0834d = new C0834d(this, c0789h, C0838h.a);
        return m(C0794m.a().b(new InterfaceC0795n() { // from class: com.google.android.gms.internal.location.f
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final /* synthetic */ void a(Object obj, Object obj2) throws RemoteException {
                a aVar = C0835e.l;
                ((A) obj).o0(c0834d, locationRequest, (C0767k) obj2);
            }
        }).f(c0834d).g(c0789h).e(2436).a());
    }

    @Override // Q4.InterfaceC0753d
    public final AbstractC0766j<Void> c(k kVar) {
        return n(C0790i.c(kVar, k.class.getSimpleName()), 2418).k(ExecutorC0840j.a, C0837g.a);
    }

    @Override // Q4.InterfaceC0753d
    public final AbstractC0766j<Void> e(LocationRequest locationRequest, k kVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            C0819m.m(looper, "invalid null looper");
        }
        return w(locationRequest, C0790i.a(kVar, looper, k.class.getSimpleName()));
    }
}
