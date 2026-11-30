package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import oc0.d0;
import oc0.q;

/* JADX INFO: loaded from: classes35.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ ad0.e a(oc0.d dVar) {
        return new c((lc0.e) dVar.get(lc0.e.class), dVar.c(xc0.i.class), (ExecutorService) dVar.e(d0.a(nc0.a.class, ExecutorService.class)), pc0.i.a((Executor) dVar.e(d0.a(nc0.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oc0.c<?>> getComponents() {
        return Arrays.asList(oc0.c.c(ad0.e.class).g(LIBRARY_NAME).b(q.j(lc0.e.class)).b(q.h(xc0.i.class)).b(q.k(d0.a(nc0.a.class, ExecutorService.class))).b(q.k(d0.a(nc0.b.class, Executor.class))).e(new oc0.g() { // from class: ad0.f
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return FirebaseInstallationsRegistrar.a(dVar);
            }
        }).d(), xc0.h.a(), id0.h.b(LIBRARY_NAME, "18.0.0"));
    }
}
