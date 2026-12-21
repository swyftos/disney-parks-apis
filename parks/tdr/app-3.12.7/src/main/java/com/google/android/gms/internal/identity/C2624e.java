package com.google.android.gms.internal.identity;

import P4.InterfaceC1678d;
import P4.k;
import W4.AbstractC2002j;
import W4.C2003k;
import android.app.Activity;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.C2578h;
import com.google.android.gms.common.api.internal.C2579i;
import com.google.android.gms.common.api.internal.C2583m;
import com.google.android.gms.common.api.internal.InterfaceC2584n;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2624e extends b implements InterfaceC1678d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final a.g f26940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f26941l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f26942m;

    static {
        a.g gVar = new a.g();
        f26940k = gVar;
        f26941l = new a("LocationServices.API", new b(), gVar);
        f26942m = new Object();
    }

    public C2624e(Activity activity) {
        super(activity, (a<a.d.c>) f26941l, a.d.f26366a, b.a.f26377c);
    }

    private final AbstractC2002j w(final LocationRequest locationRequest, C2578h c2578h) {
        final C2623d c2623d = new C2623d(this, c2578h, C2627h.f26946a);
        return m(C2583m.a().b(new InterfaceC2584n() { // from class: com.google.android.gms.internal.location.f
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final /* synthetic */ void b(Object obj, Object obj2) throws RemoteException {
                a aVar = C2624e.f26941l;
                ((A) obj).o0(c2623d, locationRequest, (C2003k) obj2);
            }
        }).f(c2623d).g(c2578h).e(2436).a());
    }

    @Override // P4.InterfaceC1678d
    public final AbstractC2002j<Void> a(LocationRequest locationRequest, k kVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            C2608m.m(looper, "invalid null looper");
        }
        return w(locationRequest, C2579i.a(kVar, looper, k.class.getSimpleName()));
    }

    @Override // P4.InterfaceC1678d
    public final AbstractC2002j<Void> i(k kVar) {
        return n(C2579i.c(kVar, k.class.getSimpleName()), 2418).k(ExecutorC2629j.f26948a, C2626g.f26945a);
    }
}
