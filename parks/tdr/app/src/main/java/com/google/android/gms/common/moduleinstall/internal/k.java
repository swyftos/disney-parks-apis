package com.google.android.gms.common.moduleinstall.internal;

import X4.AbstractC0766j;
import X4.C0767k;
import X4.C0769m;
import X4.InterfaceC0765i;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0797p;
import com.google.android.gms.common.api.internal.C0789h;
import com.google.android.gms.common.api.internal.C0790i;
import com.google.android.gms.common.api.internal.C0794m;
import com.google.android.gms.common.api.internal.InterfaceC0795n;
import com.google.android.gms.common.internal.C0819m;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class k extends com.google.android.gms.common.api.b implements p078z4.d {
    private static final com.google.android.gms.common.api.a.g k;
    private static final com.google.android.gms.common.api.a.AbstractC0051a l;
    private static final com.google.android.gms.common.api.a m;
    public static final /* synthetic */ int n = 0;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        k = gVar;
        j jVar = new j();
        l = jVar;
        m = new com.google.android.gms.common.api.a("ModuleInstall.API", jVar, gVar);
    }

    public k(Context context) {
        super(context, (com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c>) m, com.google.android.gms.common.api.a.d.a, com.google.android.gms.common.api.b.a.c);
    }

    static final a w(boolean z, p070x4.b... bVarArr) {
        C0819m.m(bVarArr, "Requested APIs must not be null.");
        C0819m.b(bVarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (p070x4.b bVar : bVarArr) {
            C0819m.m(bVar, "Requested API must not be null.");
        }
        return a.Y(Arrays.asList(bVarArr), z);
    }

    @Override // p078z4.d
    public final AbstractC0766j<p078z4.b> b(p070x4.b... bVarArr) {
        final a aVarW = w(false, bVarArr);
        if (aVarW.X().isEmpty()) {
            return C0769m.f(new p078z4.b(true, 0));
        }
        AbstractC0797p.a aVarA = AbstractC0797p.a();
        aVarA.d(H4.i.a);
        aVarA.e(27301);
        aVarA.c(false);
        aVarA.b(new InterfaceC0795n() { // from class: com.google.android.gms.common.moduleinstall.internal.h
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((l) obj).D()).r4(new zar(this.a, (C0767k) obj2), aVarW);
            }
        });
        return l(aVarA.a());
    }

    @Override // p078z4.d
    public final AbstractC0766j<p078z4.g> f(p078z4.f fVar) {
        final a aVarH = a.h(fVar);
        final p078z4.a aVarB = fVar.b();
        Executor executorC = fVar.c();
        if (aVarH.X().isEmpty()) {
            return C0769m.f(new p078z4.g(0));
        }
        if (aVarB == null) {
            AbstractC0797p.a aVarA = AbstractC0797p.a();
            aVarA.d(H4.i.a);
            aVarA.c(true);
            aVarA.e(27304);
            aVarA.b(new InterfaceC0795n() { // from class: com.google.android.gms.common.moduleinstall.internal.i
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
                public final void a(Object obj, Object obj2) throws RemoteException {
                    ((zaf) ((l) obj).D()).s4(new zat(this.a, (C0767k) obj2), aVarH, null);
                }
            });
            return l(aVarA.a());
        }
        C0819m.l(aVarB);
        C0789h c0789hR = executorC == null ? r(aVarB, p078z4.a.class.getSimpleName()) : C0790i.b(aVarB, executorC, p078z4.a.class.getSimpleName());
        final zaab zaabVar = new zaab(c0789hR);
        final AtomicReference atomicReference = new AtomicReference();
        InterfaceC0795n interfaceC0795n = new InterfaceC0795n() { // from class: com.google.android.gms.common.moduleinstall.internal.e
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((l) obj).D()).s4(new zau(this.a, atomicReference, (C0767k) obj2, aVarB), aVarH, zaabVar);
            }
        };
        InterfaceC0795n interfaceC0795n2 = new InterfaceC0795n() { // from class: com.google.android.gms.common.moduleinstall.internal.f
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((zaf) ((l) obj).D()).t4(new zav(this.a, (C0767k) obj2), zaabVar);
            }
        };
        C0794m.a aVarA2 = C0794m.a();
        aVarA2.g(c0789hR);
        aVarA2.d(H4.i.a);
        aVarA2.c(true);
        aVarA2.b(interfaceC0795n);
        aVarA2.f(interfaceC0795n2);
        aVarA2.e(27305);
        return m(aVarA2.a()).s(new InterfaceC0765i() { // from class: com.google.android.gms.common.moduleinstall.internal.g
            @Override // X4.InterfaceC0765i
            public final AbstractC0766j a(Object obj) {
                int i = k.n;
                AtomicReference atomicReference2 = atomicReference;
                return atomicReference2.get() != null ? C0769m.f((p078z4.g) atomicReference2.get()) : C0769m.e(new ApiException(Status.h));
            }
        });
    }
}
