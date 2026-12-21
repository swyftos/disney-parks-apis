package com.google.android.gms.common.moduleinstall.internal;

import W4.AbstractC2002j;
import W4.C2003k;
import W4.C2005m;
import W4.InterfaceC2001i;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC2586p;
import com.google.android.gms.common.api.internal.C2578h;
import com.google.android.gms.common.api.internal.C2579i;
import com.google.android.gms.common.api.internal.C2583m;
import com.google.android.gms.common.api.internal.InterfaceC2584n;
import com.google.android.gms.common.internal.C2608m;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class k extends com.google.android.gms.common.api.b implements p318y4.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g f26801k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0285a f26802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f26803m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f26804n = 0;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        f26801k = gVar;
        j jVar = new j();
        f26802l = jVar;
        f26803m = new com.google.android.gms.common.api.a("ModuleInstall.API", jVar, gVar);
    }

    public k(Context context) {
        super(context, (com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c>) f26803m, com.google.android.gms.common.api.a.d.f26366a, com.google.android.gms.common.api.b.a.f26377c);
    }

    static final a w(boolean z10, p292w4.b... bVarArr) {
        C2608m.m(bVarArr, "Requested APIs must not be null.");
        C2608m.b(bVarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (p292w4.b bVar : bVarArr) {
            C2608m.m(bVar, "Requested API must not be null.");
        }
        return a.Y(Arrays.asList(bVarArr), z10);
    }

    @Override // p318y4.d
    public final AbstractC2002j<p318y4.b> d(p292w4.b... bVarArr) {
        final a aVarW = w(false, bVarArr);
        if (aVarW.X().isEmpty()) {
            return C2005m.f(new p318y4.b(true, 0));
        }
        AbstractC2586p.a aVarA = AbstractC2586p.a();
        aVarA.d(G4.i.f2328a);
        aVarA.e(27301);
        aVarA.c(false);
        aVarA.b(new InterfaceC2584n() { // from class: com.google.android.gms.common.moduleinstall.internal.h
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final void b(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((l) obj).D()).r4(new zar(this.f26797a, (C2003k) obj2), aVarW);
            }
        });
        return l(aVarA.a());
    }

    @Override // p318y4.d
    public final AbstractC2002j<p318y4.g> h(p318y4.f fVar) {
        final a aVarH = a.h(fVar);
        final p318y4.a aVarB = fVar.b();
        Executor executorC = fVar.c();
        if (aVarH.X().isEmpty()) {
            return C2005m.f(new p318y4.g(0));
        }
        if (aVarB == null) {
            AbstractC2586p.a aVarA = AbstractC2586p.a();
            aVarA.d(G4.i.f2328a);
            aVarA.c(true);
            aVarA.e(27304);
            aVarA.b(new InterfaceC2584n() { // from class: com.google.android.gms.common.moduleinstall.internal.i
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
                public final void b(Object obj, Object obj2) throws RemoteException {
                    ((zaf) ((l) obj).D()).s4(new zat(this.f26799a, (C2003k) obj2), aVarH, null);
                }
            });
            return l(aVarA.a());
        }
        C2608m.l(aVarB);
        C2578h c2578hR = executorC == null ? r(aVarB, p318y4.a.class.getSimpleName()) : C2579i.b(aVarB, executorC, p318y4.a.class.getSimpleName());
        final zaab zaabVar = new zaab(c2578hR);
        final AtomicReference atomicReference = new AtomicReference();
        InterfaceC2584n interfaceC2584n = new InterfaceC2584n() { // from class: com.google.android.gms.common.moduleinstall.internal.e
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final void b(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((l) obj).D()).s4(new zau(this.f26789a, atomicReference, (C2003k) obj2, aVarB), aVarH, zaabVar);
            }
        };
        InterfaceC2584n interfaceC2584n2 = new InterfaceC2584n() { // from class: com.google.android.gms.common.moduleinstall.internal.f
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
            public final void b(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((l) obj).D()).t4(new zav(this.f26794a, (C2003k) obj2), zaabVar);
            }
        };
        C2583m.a aVarA2 = C2583m.a();
        aVarA2.g(c2578hR);
        aVarA2.d(G4.i.f2328a);
        aVarA2.c(true);
        aVarA2.b(interfaceC2584n);
        aVarA2.f(interfaceC2584n2);
        aVarA2.e(27305);
        return m(aVarA2.a()).s(new InterfaceC2001i() { // from class: com.google.android.gms.common.moduleinstall.internal.g
            @Override // W4.InterfaceC2001i
            public final AbstractC2002j a(Object obj) {
                int i10 = k.f26804n;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? C2005m.f((p318y4.g) atomicReference2.get()) : C2005m.e(new ApiException(Status.f26353h));
            }
        });
    }
}
