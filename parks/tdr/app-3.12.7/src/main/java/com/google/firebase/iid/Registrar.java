package com.google.firebase.iid;

import W4.AbstractC2002j;
import W4.C2005m;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Keep
public final class Registrar implements ComponentRegistrar {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
    static class a implements Z5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final FirebaseInstanceId f31837a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.f31837a = firebaseInstanceId;
        }

        @Override // Z5.a
        public String a() {
            return this.f31837a.getToken();
        }

        @Override // Z5.a
        public void b(Z5.a.InterfaceC0164a interfaceC0164a) {
            this.f31837a.addNewTokenListener(interfaceC0164a);
        }

        @Override // Z5.a
        public void c(String str, String str2) throws IOException {
            this.f31837a.deleteToken(str, str2);
        }

        @Override // Z5.a
        public AbstractC2002j<String> d() {
            String token = this.f31837a.getToken();
            return token != null ? C2005m.f(token) : this.f31837a.getInstanceId().j(q.f31873a);
        }
    }

    static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(C5.d dVar) {
        return new FirebaseInstanceId((com.google.firebase.e) dVar.a(com.google.firebase.e.class), dVar.h(p125j6.i.class), dVar.h(Y5.j.class), (p021b6.f) dVar.a(p021b6.f.class));
    }

    static final /* synthetic */ Z5.a lambda$getComponents$1$Registrar(C5.d dVar) {
        return new a((FirebaseInstanceId) dVar.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C5.c<?>> getComponents() {
        return Arrays.asList(C5.c.e(FirebaseInstanceId.class).b(C5.q.l(com.google.firebase.e.class)).b(C5.q.j(p125j6.i.class)).b(C5.q.j(Y5.j.class)).b(C5.q.l(p021b6.f.class)).f(o.f31871a).c().d(), C5.c.e(Z5.a.class).b(C5.q.l(FirebaseInstanceId.class)).f(p.f31872a).d(), p125j6.h.b("fire-iid", "21.1.0"));
    }
}
