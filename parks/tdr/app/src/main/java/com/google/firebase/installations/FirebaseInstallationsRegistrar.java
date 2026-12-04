package com.google.firebase.installations;

import F5.A;
import F5.d;
import F5.q;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p003b6.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ p011e6.f a(F5.d dVar) {
        return new c((com.google.firebase.e) dVar.a(com.google.firebase.e.class), dVar.g(i.class), (ExecutorService) dVar.c(A.a(E5.a.class, ExecutorService.class)), G5.i.a((Executor) dVar.c(A.a(E5.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<F5.c<?>> getComponents() {
        return Arrays.asList(F5.c.e(p011e6.f.class).h(LIBRARY_NAME).b(q.l(com.google.firebase.e.class)).b(q.j(i.class)).b(q.k(A.a(E5.a.class, ExecutorService.class))).b(q.k(A.a(E5.b.class, Executor.class))).f(new F5.g() { // from class: e6.g
            @Override // F5.g
            public final Object a(d dVar) {
                return FirebaseInstallationsRegistrar.a(dVar);
            }
        }).d(), p003b6.h.a(), p035m6.h.b(LIBRARY_NAME, "17.2.0"));
    }
}
