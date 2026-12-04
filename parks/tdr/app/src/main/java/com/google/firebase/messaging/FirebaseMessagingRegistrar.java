package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(F5.A a, F5.d dVar) {
        return new FirebaseMessaging((com.google.firebase.e) dVar.a(com.google.firebase.e.class), (p006c6.a) dVar.a(p006c6.a.class), dVar.g(p035m6.i.class), dVar.g(p003b6.j.class), (p011e6.f) dVar.a(p011e6.f.class), dVar.f(a), (p001a6.d) dVar.a(p001a6.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<F5.c<?>> getComponents() {
        final F5.A a = F5.A.a(U5.b.class, g4.i.class);
        return Arrays.asList(F5.c.e(FirebaseMessaging.class).h(LIBRARY_NAME).b(F5.q.l(com.google.firebase.e.class)).b(F5.q.h(p006c6.a.class)).b(F5.q.j(p035m6.i.class)).b(F5.q.j(p003b6.j.class)).b(F5.q.l(p011e6.f.class)).b(F5.q.i(a)).b(F5.q.l(p001a6.d.class)).f(new F5.g() { // from class: com.google.firebase.messaging.F
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return FirebaseMessagingRegistrar.a(a, dVar);
            }
        }).c().d(), p035m6.h.b(LIBRARY_NAME, "24.1.0"));
    }
}
