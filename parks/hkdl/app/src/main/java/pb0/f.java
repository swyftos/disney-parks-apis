package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class f implements com.google.crypto.tink.internal.e0<ob0.a, ob0.a> {
    private static final f a = new f();
    private static final com.google.crypto.tink.internal.b0<com.google.crypto.tink.internal.j, ob0.a> b = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: pb0.e
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return qb0.k0.c((com.google.crypto.tink.internal.j) gVar);
        }
    }, com.google.crypto.tink.internal.j.class, ob0.a.class);

    private static class b {
        public final ob0.a a;
        public final int b;

        public b(ob0.a aVar, int i) {
            this.a = aVar;
            this.b = i;
        }
    }

    private static class c implements ob0.a {
        private final b a;
        private final com.google.crypto.tink.internal.a0<b> b;
        private final com.google.crypto.tink.internal.m.a c;
        private final com.google.crypto.tink.internal.m.a d;

        @Override // ob0.a
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrA = this.a.a.a(bArr, bArr2);
                this.c.b(this.a.b, bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e) {
                this.c.a();
                throw e;
            }
        }

        @Override // ob0.a
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            for (b bVar : this.b.a(bArr)) {
                try {
                    byte[] bArrB = bVar.a.b(bArr, bArr2);
                    this.d.b(bVar.b, bArr.length);
                    return bArrB;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.d.a();
            throw new GeneralSecurityException("decryption failed");
        }

        private c(b bVar, com.google.crypto.tink.internal.a0<b> a0Var, com.google.crypto.tink.internal.m.a aVar, com.google.crypto.tink.internal.m.a aVar2) {
            this.a = bVar;
            this.b = a0Var;
            this.c = aVar;
            this.d = aVar2;
        }
    }

    f() {
    }

    private static dc0.a d(ob0.g gVar) throws GeneralSecurityException {
        if (gVar instanceof pb0.b) {
            return ((pb0.b) gVar).b();
        }
        if (gVar instanceof com.google.crypto.tink.internal.j) {
            return ((com.google.crypto.tink.internal.j) gVar).d();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + gVar.getClass().getName() + " with parameters " + gVar.a());
    }

    public static void e() throws GeneralSecurityException {
        com.google.crypto.tink.internal.t.b().d(a);
        com.google.crypto.tink.internal.t.b().c(b);
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<ob0.a> a() {
        return ob0.a.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<ob0.a> b() {
        return ob0.a.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public ob0.a c(com.google.crypto.tink.internal.h hVar, com.google.crypto.tink.internal.l lVar, com.google.crypto.tink.internal.e0.a<ob0.a> aVar) throws GeneralSecurityException {
        com.google.crypto.tink.internal.m.a aVar2;
        com.google.crypto.tink.internal.m.a aVarA;
        com.google.crypto.tink.internal.a0.b bVar = new com.google.crypto.tink.internal.a0.b();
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
            com.google.crypto.tink.internal.m.a aVarA3 = mVarA.a(hVar, lVar, "aead", "encrypt");
            aVarA = mVarA.a(hVar, lVar, "aead", "decrypt");
            aVar2 = aVarA3;
        }
        return new c(new b(aVar.a(hVar.b()), hVar.b().getId()), bVar.a(), aVar2, aVarA);
    }
}
