package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import hc0.d0;
import hc0.q;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ tc0.e a(hc0.d dVar) {
        return new c((ec0.e) dVar.get(ec0.e.class), dVar.b(qc0.i.class), (ExecutorService) dVar.c(d0.a(gc0.a.class, ExecutorService.class)), ic0.i.a((Executor) dVar.c(d0.a(gc0.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<hc0.c<?>> getComponents() {
        return Arrays.asList(hc0.c.e(tc0.e.class).g(LIBRARY_NAME).b(q.k(ec0.e.class)).b(q.i(qc0.i.class)).b(q.j(d0.a(gc0.a.class, ExecutorService.class))).b(q.j(d0.a(gc0.b.class, Executor.class))).e(new hc0.g() { // from class: tc0.f
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return FirebaseInstallationsRegistrar.a(dVar);
            }
        }).d(), qc0.h.a(), bd0.h.b(LIBRARY_NAME, "18.0.0"));
    }
}
