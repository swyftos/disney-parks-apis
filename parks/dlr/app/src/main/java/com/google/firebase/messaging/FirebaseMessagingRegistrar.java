package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(gb0.d0 d0Var, gb0.d dVar) {
        return new FirebaseMessaging((db0.e) dVar.get(db0.e.class), (qb0.a) dVar.get(qb0.a.class), dVar.c(ac0.i.class), dVar.c(pb0.j.class), (sb0.e) dVar.get(sb0.e.class), dVar.a(d0Var), (ob0.d) dVar.get(ob0.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<gb0.c<?>> getComponents() {
        final gb0.d0 d0VarA = gb0.d0.a(ib0.b.class, t80.i.class);
        return Arrays.asList(gb0.c.e(FirebaseMessaging.class).g(LIBRARY_NAME).b(gb0.q.k(db0.e.class)).b(gb0.q.g(qb0.a.class)).b(gb0.q.i(ac0.i.class)).b(gb0.q.i(pb0.j.class)).b(gb0.q.k(sb0.e.class)).b(gb0.q.h(d0VarA)).b(gb0.q.k(ob0.d.class)).e(new gb0.g() { // from class: com.google.firebase.messaging.f0
            @Override // gb0.g
            public final Object a(gb0.d dVar) {
                return FirebaseMessagingRegistrar.a(d0VarA, dVar);
            }
        }).c().d(), ac0.h.b(LIBRARY_NAME, "24.1.1"));
    }
}
