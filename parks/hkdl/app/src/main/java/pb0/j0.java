package pb0;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class j0 implements ob0.a {
    private static final byte[] d = new byte[0];
    private static final Set<String> e = g();
    private final String a;
    private final ob0.t b;
    private final ob0.a c;

    @Deprecated
    public j0(zb0.g0 g0Var, ob0.a aVar) throws GeneralSecurityException {
        if (f(g0Var.W())) {
            this.a = g0Var.W();
            this.b = e(g0Var);
            this.c = aVar;
        } else {
            throw new IllegalArgumentException("Unsupported DEK key type: " + g0Var.W() + ". Only Tink AEAD key types are supported.");
        }
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }

    public static ob0.a d(d dVar, ob0.a aVar) throws GeneralSecurityException {
        try {
            return new j0(zb0.g0.a0(ob0.x.b(dVar), com.google.crypto.tink.shaded.protobuf.p.b()), aVar);
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException(e2);
        }
    }

    private ob0.t e(zb0.g0 g0Var) throws GeneralSecurityException {
        return ob0.x.a(zb0.g0.Z(g0Var).s(zb0.o0.RAW).build().h());
    }

    public static boolean f(String str) {
        return e.contains(str);
    }

    private static Set<String> g() {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // ob0.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ob0.g gVarC = com.google.crypto.tink.internal.p.f().c(this.b, null);
        byte[] bArrA = this.c.a(((com.google.crypto.tink.internal.f0) com.google.crypto.tink.internal.w.c().n(gVarC, com.google.crypto.tink.internal.f0.class, ob0.f.a())).g().t(), d);
        if (bArrA.length <= 4096) {
            return c(bArrA, ((ob0.a) com.google.crypto.tink.internal.t.b().a(gVarC, ob0.a.class)).a(bArr, bArr2));
        }
        throw new GeneralSecurityException("length of encrypted DEK too large");
    }

    @Override // ob0.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > 4096 || i > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((ob0.a) com.google.crypto.tink.internal.t.b().a(com.google.crypto.tink.internal.w.c().f(com.google.crypto.tink.internal.f0.b(this.a, com.google.crypto.tink.shaded.protobuf.h.f(this.c.b(bArr3, d)), zb0.e0.c.SYMMETRIC, zb0.o0.RAW, null), ob0.f.a()), ob0.a.class)).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e2) {
            throw new GeneralSecurityException("invalid ciphertext", e2);
        }
    }
}
