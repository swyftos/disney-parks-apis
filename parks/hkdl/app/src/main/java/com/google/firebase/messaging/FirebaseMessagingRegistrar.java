package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(hc0.d0 d0Var, hc0.d dVar) {
        return new FirebaseMessaging((ec0.e) dVar.get(ec0.e.class), (rc0.a) dVar.get(rc0.a.class), dVar.b(bd0.i.class), dVar.b(qc0.j.class), (tc0.e) dVar.get(tc0.e.class), dVar.f(d0Var), (pc0.d) dVar.get(pc0.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<hc0.c<?>> getComponents() {
        final hc0.d0 d0VarA = hc0.d0.a(jc0.b.class, k90.i.class);
        return Arrays.asList(hc0.c.e(FirebaseMessaging.class).g(LIBRARY_NAME).b(hc0.q.k(ec0.e.class)).b(hc0.q.g(rc0.a.class)).b(hc0.q.i(bd0.i.class)).b(hc0.q.i(qc0.j.class)).b(hc0.q.k(tc0.e.class)).b(hc0.q.h(d0VarA)).b(hc0.q.k(pc0.d.class)).e(new hc0.g() { // from class: com.google.firebase.messaging.f0
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return FirebaseMessagingRegistrar.a(d0VarA, dVar);
            }
        }).c().d(), bd0.h.b(LIBRARY_NAME, "24.1.1"));
    }
}
