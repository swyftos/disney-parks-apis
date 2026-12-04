package com.google.firebase.iid;

import X4.AbstractC0766j;
import X4.C0769m;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Keep
public final class Registrar implements ComponentRegistrar {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
    static class a implements p006c6.a {
        final FirebaseInstanceId a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.a = firebaseInstanceId;
        }

        @Override // p006c6.a
        public String a() {
            return this.a.getToken();
        }

        @Override // p006c6.a
        public void b(String str, String str2) throws IOException {
            this.a.deleteToken(str, str2);
        }

        @Override // p006c6.a
        public void c(p006c6.a.InterfaceC0050a interfaceC0050a) {
            this.a.addNewTokenListener(interfaceC0050a);
        }

        @Override // p006c6.a
        public AbstractC0766j<String> d() {
            String token = this.a.getToken();
            return token != null ? C0769m.f(token) : this.a.getInstanceId().j(q.a);
        }
    }

    static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(F5.d dVar) {
        return new FirebaseInstanceId((com.google.firebase.e) dVar.a(com.google.firebase.e.class), dVar.g(p035m6.i.class), dVar.g(p003b6.j.class), (p011e6.f) dVar.a(p011e6.f.class));
    }

    static final /* synthetic */ p006c6.a lambda$getComponents$1$Registrar(F5.d dVar) {
        return new a((FirebaseInstanceId) dVar.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<F5.c<?>> getComponents() {
        return Arrays.asList(F5.c.e(FirebaseInstanceId.class).b(F5.q.l(com.google.firebase.e.class)).b(F5.q.j(p035m6.i.class)).b(F5.q.j(p003b6.j.class)).b(F5.q.l(p011e6.f.class)).f(o.a).c().d(), F5.c.e(p006c6.a.class).b(F5.q.l(FirebaseInstanceId.class)).f(p.a).d(), p035m6.h.b("fire-iid", "21.1.0"));
    }
}
