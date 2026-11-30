package wb0;

import com.google.crypto.tink.internal.a0;
import com.google.crypto.tink.internal.b0;
import com.google.crypto.tink.internal.e0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class s implements e0<ob0.s, ob0.s> {
    private static final s a = new s();
    private static final b0<com.google.crypto.tink.internal.j, ob0.s> b = b0.b(new b0.b() { // from class: wb0.r
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return xb0.n.c((com.google.crypto.tink.internal.j) gVar);
        }
    }, com.google.crypto.tink.internal.j.class, ob0.s.class);

    private static class b {
        public final ob0.s a;
        public final int b;

        public b(ob0.s sVar, int i) {
            this.a = sVar;
            this.b = i;
        }
    }

    private static class c implements ob0.s {
        private final b a;
        private final a0<b> b;
        private final com.google.crypto.tink.internal.m.a c;
        private final com.google.crypto.tink.internal.m.a d;

        @Override // ob0.s
        public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            for (b bVar : this.b.a(bArr)) {
                try {
                    bVar.a.a(bArr, bArr2);
                    this.d.b(bVar.b, bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.d.a();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // ob0.s
        public byte[] b(byte[] bArr) throws GeneralSecurityException {
            try {
                byte[] bArrB = this.a.a.b(bArr);
                this.c.b(this.a.b, bArr.length);
                return bArrB;
            } catch (GeneralSecurityException e) {
                this.c.a();
                throw e;
            }
        }

        private c(b bVar, a0<b> a0Var, com.google.crypto.tink.internal.m.a aVar, com.google.crypto.tink.internal.m.a aVar2) {
            this.a = bVar;
            this.b = a0Var;
            this.c = aVar;
            this.d = aVar2;
        }
    }

    s() {
    }

    private static dc0.a d(ob0.g gVar) throws GeneralSecurityException {
        if (gVar instanceof p) {
            return ((p) gVar).b();
        }
        if (gVar instanceof com.google.crypto.tink.internal.j) {
            return ((com.google.crypto.tink.internal.j) gVar).d();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + gVar.getClass().getName() + " with parameters " + gVar.a());
    }

    static void e() throws GeneralSecurityException {
        com.google.crypto.tink.internal.t.b().d(a);
        com.google.crypto.tink.internal.t.b().c(b);
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<ob0.s> a() {
        return ob0.s.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<ob0.s> b() {
        return ob0.s.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public ob0.s c(com.google.crypto.tink.internal.h hVar, com.google.crypto.tink.internal.l lVar, e0.a<ob0.s> aVar) throws GeneralSecurityException {
        com.google.crypto.tink.internal.m.a aVar2;
        com.google.crypto.tink.internal.m.a aVarA;
        a0.b bVar = new a0.b();
        for (int i = 0; i < hVar.size(); i++) {
            com.google.crypto.tink.internal.h.a aVarA2 = hVar.a(i);
            if (aVarA2.getStatus().equals(ob0.i.b)) {
                bVar.b(d(aVarA2.getKey()), new b(aVar.a(aVarA2), aVarA2.getId()));
            }
        }
        if (lVar.a()) {
            aVar2 = com.google.crypto.tink.internal.n.a;
            aVarA = aVar2;
        } else {
            com.google.crypto.tink.internal.m mVarA = com.google.crypto.tink.internal.r.b().a();
            com.google.crypto.tink.internal.m.a aVarA3 = mVarA.a(hVar, lVar, "mac", "compute");
            aVarA = mVarA.a(hVar, lVar, "mac", "verify");
            aVar2 = aVarA3;
        }
        return new c(new b(aVar.a(hVar.b()), hVar.b().getId()), bVar.a(), aVar2, aVarA);
    }
}
