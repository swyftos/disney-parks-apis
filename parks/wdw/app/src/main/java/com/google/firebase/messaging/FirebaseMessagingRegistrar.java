package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(oc0.d0 d0Var, oc0.d dVar) {
        return new FirebaseMessaging((lc0.e) dVar.get(lc0.e.class), (yc0.a) dVar.get(yc0.a.class), dVar.c(id0.i.class), dVar.c(xc0.j.class), (ad0.e) dVar.get(ad0.e.class), dVar.b(d0Var), (wc0.d) dVar.get(wc0.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<oc0.c<?>> getComponents() {
        final oc0.d0 d0VarA = oc0.d0.a(qc0.b.class, ba0.i.class);
        return Arrays.asList(oc0.c.c(FirebaseMessaging.class).g(LIBRARY_NAME).b(oc0.q.j(lc0.e.class)).b(oc0.q.g(yc0.a.class)).b(oc0.q.h(id0.i.class)).b(oc0.q.h(xc0.j.class)).b(oc0.q.j(ad0.e.class)).b(oc0.q.i(d0VarA)).b(oc0.q.j(wc0.d.class)).e(new oc0.g() { // from class: com.google.firebase.messaging.f0
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return FirebaseMessagingRegistrar.a(d0VarA, dVar);
            }
        }).c().d(), id0.h.b(LIBRARY_NAME, "24.1.1"));
    }
}
