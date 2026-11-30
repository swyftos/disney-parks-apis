package tb0;

import com.google.crypto.tink.internal.a0;
import com.google.crypto.tink.internal.b0;
import com.google.crypto.tink.internal.e0;
import com.google.crypto.tink.internal.m;
import com.google.crypto.tink.internal.n;
import com.google.crypto.tink.internal.r;
import com.google.crypto.tink.internal.t;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class j implements e0<ob0.e, ob0.e> {
    private static final j a = new j();
    private static final b0<com.google.crypto.tink.internal.j, ob0.e> b = b0.b(new b0.b() { // from class: tb0.i
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return ub0.f.c((com.google.crypto.tink.internal.j) gVar);
        }
    }, com.google.crypto.tink.internal.j.class, ob0.e.class);

    private static class a {
        public final ob0.e a;
        public final int b;

        public a(ob0.e eVar, int i) {
            this.a = eVar;
            this.b = i;
        }
    }

    private static class b implements ob0.e {
        private final a a;
        private final a0<a> b;
        private final m.a c;
        private final m.a d;

        public b(a aVar, a0<a> a0Var, m.a aVar2, m.a aVar3) {
            this.a = aVar;
            this.b = a0Var;
            this.c = aVar2;
            this.d = aVar3;
        }

        @Override // ob0.e
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            for (a aVar : this.b.a(bArr)) {
                try {
                    byte[] bArrA = aVar.a.a(bArr, bArr2);
                    this.d.b(aVar.b, bArr.length);
                    return bArrA;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.d.a();
            throw new GeneralSecurityException("decryption failed");
        }

        @Override // ob0.e
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrB = this.a.a.b(bArr, bArr2);
                this.c.b(this.a.b, bArr.length);
                return bArrB;
            } catch (GeneralSecurityException e) {
                this.c.a();
                throw e;
            }
        }
    }

    j() {
    }

    private static dc0.a d(ob0.g gVar) throws GeneralSecurityException {
        if (gVar instanceof g) {
            return ((g) gVar).b();
        }
        if (gVar instanceof com.google.crypto.tink.internal.j) {
            return ((com.google.crypto.tink.internal.j) gVar).d();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + gVar.getClass().getName() + " with parameters " + gVar.a());
    }

    public static void e() throws GeneralSecurityException {
        t.b().d(a);
        t.b().c(b);
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<ob0.e> a() {
        return ob0.e.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<ob0.e> b() {
        return ob0.e.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public ob0.e c(com.google.crypto.tink.internal.h hVar, com.google.crypto.tink.internal.l lVar, e0.a<ob0.e> aVar) throws GeneralSecurityException {
        m.a aVarA;
        m.a aVarA2;
        a0.b bVar = new a0.b();
        for (int i = 0; i < hVar.size(); i++) {
            com.google.crypto.tink.internal.h.a aVarA3 = hVar.a(i);
            if (aVarA3.getStatus().equals(ob0.i.b)) {
                bVar.b(d(aVarA3.getKey()), new a(aVar.a(aVarA3), aVarA3.getId()));
            }
        }
        if (lVar.a()) {
            aVarA = n.a;
            aVarA2 = aVarA;
        } else {
            m mVarA = r.b().a();
            aVarA = mVarA.a(hVar, lVar, "daead", "encrypt");
            aVarA2 = mVarA.a(hVar, lVar, "daead", "decrypt");
        }
        return new b(new a(aVar.a(hVar.b()), hVar.b().getId()), bVar.a(), aVarA, aVarA2);
    }
}
