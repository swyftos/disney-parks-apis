package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(C5.A a10, C5.d dVar) {
        return new FirebaseMessaging((com.google.firebase.e) dVar.a(com.google.firebase.e.class), (Z5.a) dVar.a(Z5.a.class), dVar.h(p125j6.i.class), dVar.h(Y5.j.class), (p021b6.f) dVar.a(p021b6.f.class), dVar.d(a10), (X5.d) dVar.a(X5.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C5.c<?>> getComponents() {
        final C5.A a10 = C5.A.a(R5.b.class, p071f4.i.class);
        return Arrays.asList(C5.c.e(FirebaseMessaging.class).h(LIBRARY_NAME).b(C5.q.l(com.google.firebase.e.class)).b(C5.q.h(Z5.a.class)).b(C5.q.j(p125j6.i.class)).b(C5.q.j(Y5.j.class)).b(C5.q.l(p021b6.f.class)).b(C5.q.i(a10)).b(C5.q.l(X5.d.class)).f(new C5.g() { // from class: com.google.firebase.messaging.F
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return FirebaseMessagingRegistrar.a(a10, dVar);
            }
        }).c().d(), p125j6.h.b(LIBRARY_NAME, "24.1.0"));
    }
}
