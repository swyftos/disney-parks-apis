package com.google.firebase.installations;

import C5.A;
import C5.d;
import C5.q;
import Y5.i;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ p021b6.f a(C5.d dVar) {
        return new c((com.google.firebase.e) dVar.a(com.google.firebase.e.class), dVar.h(i.class), (ExecutorService) dVar.g(A.a(B5.a.class, ExecutorService.class)), D5.i.a((Executor) dVar.g(A.a(B5.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C5.c<?>> getComponents() {
        return Arrays.asList(C5.c.e(p021b6.f.class).h(LIBRARY_NAME).b(q.l(com.google.firebase.e.class)).b(q.j(i.class)).b(q.k(A.a(B5.a.class, ExecutorService.class))).b(q.k(A.a(B5.b.class, Executor.class))).f(new C5.g() { // from class: b6.g
            @Override // C5.g
            public final Object a(d dVar) {
                return FirebaseInstallationsRegistrar.a(dVar);
            }
        }).d(), Y5.h.a(), p125j6.h.b(LIBRARY_NAME, "17.2.0"));
    }
}
