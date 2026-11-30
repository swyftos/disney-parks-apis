package ac0;

import com.google.crypto.tink.internal.l0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class t {
    public static final e a = (e) l0.a(new l0.a() { // from class: ac0.l
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return t.d();
        }
    });
    public static final e b = (e) l0.a(new l0.a() { // from class: ac0.m
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return t.e();
        }
    });
    public static final e c = (e) l0.a(new l0.a() { // from class: ac0.n
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return t.h();
        }
    });
    public static final e d = (e) l0.a(new l0.a() { // from class: ac0.o
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return t.g();
        }
    });
    public static final j e = (j) l0.a(new l0.a() { // from class: ac0.p
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return j.b().e(16).c(16).d(j.c.c).b(4096).a();
        }
    });
    public static final j f = (j) l0.a(new l0.a() { // from class: ac0.q
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return j.b().e(16).c(16).d(j.c.c).b(1048576).a();
        }
    });
    public static final j g = (j) l0.a(new l0.a() { // from class: ac0.r
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return j.b().e(32).c(32).d(j.c.c).b(4096).a();
        }
    });
    public static final j h = (j) l0.a(new l0.a() { // from class: ac0.s
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return j.b().e(32).c(32).d(j.c.c).b(1048576).a();
        }
    });

    public static /* synthetic */ e d() {
        e.b bVarC = e.b().g(16).c(16);
        e.c cVar = e.c.c;
        return bVarC.d(cVar).e(cVar).f(32).b(4096).a();
    }

    public static /* synthetic */ e e() {
        e.b bVarC = e.b().g(16).c(16);
        e.c cVar = e.c.c;
        return bVarC.d(cVar).e(cVar).f(32).b(1048576).a();
    }

    public static /* synthetic */ e g() {
        e.b bVarC = e.b().g(32).c(32);
        e.c cVar = e.c.c;
        return bVarC.d(cVar).e(cVar).f(32).b(1048576).a();
    }

    public static /* synthetic */ e h() {
        e.b bVarC = e.b().g(32).c(32);
        e.c cVar = e.c.c;
        return bVarC.d(cVar).e(cVar).f(32).b(4096).a();
    }
}
