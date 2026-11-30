package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import gb0.d0;
import gb0.q;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ sb0.e a(gb0.d dVar) {
        return new c((db0.e) dVar.get(db0.e.class), dVar.c(pb0.i.class), (ExecutorService) dVar.d(d0.a(fb0.a.class, ExecutorService.class)), hb0.i.a((Executor) dVar.d(d0.a(fb0.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<gb0.c<?>> getComponents() {
        return Arrays.asList(gb0.c.e(sb0.e.class).g(LIBRARY_NAME).b(q.k(db0.e.class)).b(q.i(pb0.i.class)).b(q.j(d0.a(fb0.a.class, ExecutorService.class))).b(q.j(d0.a(fb0.b.class, Executor.class))).e(new gb0.g() { // from class: sb0.f
            @Override // gb0.g
            public final Object a(gb0.d dVar) {
                return FirebaseInstallationsRegistrar.a(dVar);
            }
        }).d(), pb0.h.a(), ac0.h.b(LIBRARY_NAME, "18.0.0"));
    }
}
