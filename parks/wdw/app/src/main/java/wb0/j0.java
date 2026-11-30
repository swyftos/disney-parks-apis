package wb0;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public final class j0 implements vb0.a {
    private static final byte[] d = new byte[0];
    private static final Set<String> e = g();
    private final String a;
    private final vb0.t b;
    private final vb0.a c;

    @Deprecated
    public j0(gc0.g0 g0Var, vb0.a aVar) throws GeneralSecurityException {
        if (f(g0Var.V())) {
            this.a = g0Var.V();
            this.b = e(g0Var);
            this.c = aVar;
        } else {
            throw new IllegalArgumentException("Unsupported DEK key type: " + g0Var.V() + ". Only Tink AEAD key types are supported.");
        }
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }

    public static vb0.a d(d dVar, vb0.a aVar) throws GeneralSecurityException {
        try {
            return new j0(gc0.g0.Z(vb0.x.b(dVar), com.google.crypto.tink.shaded.protobuf.p.b()), aVar);
        } catch (com.google.crypto.tink.shaded.protobuf.b0 e2) {
            throw new GeneralSecurityException((Throwable) e2);
        }
    }

    private vb0.t e(gc0.g0 g0Var) throws GeneralSecurityException {
        return vb0.x.a(((gc0.g0) gc0.g0.Y(g0Var).r(gc0.o0.RAW).e()).g());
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

    @Override // vb0.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        vb0.g gVarC = com.google.crypto.tink.internal.p.f().c(this.b, null);
        byte[] bArrA = this.c.a(((com.google.crypto.tink.internal.f0) com.google.crypto.tink.internal.w.c().n(gVarC, com.google.crypto.tink.internal.f0.class, vb0.f.a())).g().t(), d);
        if (bArrA.length <= 4096) {
            return c(bArrA, ((vb0.a) com.google.crypto.tink.internal.t.b().a(gVarC, vb0.a.class)).a(bArr, bArr2));
        }
        throw new GeneralSecurityException("length of encrypted DEK too large");
    }

    @Override // vb0.a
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
            return ((vb0.a) com.google.crypto.tink.internal.t.b().a(com.google.crypto.tink.internal.w.c().f(com.google.crypto.tink.internal.f0.b(this.a, com.google.crypto.tink.shaded.protobuf.h.g(this.c.b(bArr3, d)), gc0.e0.c.SYMMETRIC, gc0.o0.RAW, null), vb0.f.a()), vb0.a.class)).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e2) {
            throw new GeneralSecurityException("invalid ciphertext", e2);
        }
    }
}
