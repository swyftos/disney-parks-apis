package cc0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class d extends p {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final String e;
    private final byte[] f;

    class a implements u {
        private SecretKeySpec a;
        private Cipher b;
        private byte[] c;

        a() {
        }

        @Override // cc0.u
        public synchronized void a(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
            if (byteBuffer.remaining() != d.this.e()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (byteBuffer.get() != d.this.e()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.c = new byte[7];
            byte[] bArr2 = new byte[d.this.a];
            byteBuffer.get(bArr2);
            byteBuffer.get(this.c);
            this.a = d.this.q(bArr2, bArr);
            this.b = d.o();
        }

        @Override // cc0.u
        public synchronized void b(ByteBuffer byteBuffer, int i, boolean z, ByteBuffer byteBuffer2) throws GeneralSecurityException {
            this.b.init(2, this.a, d.t(this.c, i, z));
            this.b.doFinal(byteBuffer, byteBuffer2);
        }
    }

    class b implements v {
        private final SecretKeySpec a;
        private final Cipher b = d.o();
        private final byte[] c;
        private final ByteBuffer d;
        private long e;

        public b(byte[] bArr) throws GeneralSecurityException {
            this.e = 0L;
            this.e = 0L;
            byte[] bArrV = d.this.v();
            byte[] bArrU = d.u();
            this.c = bArrU;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(d.this.e());
            this.d = byteBufferAllocate;
            byteBufferAllocate.put((byte) d.this.e());
            byteBufferAllocate.put(bArrV);
            byteBufferAllocate.put(bArrU);
            byteBufferAllocate.flip();
            this.a = d.this.q(bArrV, bArr);
        }

        @Override // cc0.v
        public synchronized void a(ByteBuffer byteBuffer, boolean z, ByteBuffer byteBuffer2) throws GeneralSecurityException {
            this.b.init(1, this.a, d.t(this.c, this.e, z));
            this.e++;
            this.b.doFinal(byteBuffer, byteBuffer2);
        }

        @Override // cc0.v
        public synchronized void b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, ByteBuffer byteBuffer3) throws GeneralSecurityException {
            try {
                this.b.init(1, this.a, d.t(this.c, this.e, z));
                this.e++;
                if (byteBuffer2.hasRemaining()) {
                    this.b.update(byteBuffer, byteBuffer3);
                    this.b.doFinal(byteBuffer2, byteBuffer3);
                } else {
                    this.b.doFinal(byteBuffer, byteBuffer3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // cc0.v
        public ByteBuffer getHeader() {
            return this.d.asReadOnlyBuffer();
        }
    }

    private d(ac0.f fVar) throws GeneralSecurityException {
        String str;
        this.f = fVar.d().d(ob0.f.a());
        if (fVar.a().e().equals(ac0.j.c.b)) {
            str = "HmacSha1";
        } else if (fVar.a().e().equals(ac0.j.c.c)) {
            str = "HmacSha256";
        } else {
            if (!fVar.a().e().equals(ac0.j.c.d)) {
                throw new GeneralSecurityException("Unknown HKDF algorithm " + fVar.a().e());
            }
            str = "HmacSha512";
        }
        this.e = str;
        this.a = fVar.a().d();
        int iC = fVar.a().c();
        this.b = iC;
        this.d = 0;
        this.c = iC - 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher o() throws GeneralSecurityException {
        return k.b.a("AES/GCM/NoPadding");
    }

    public static ob0.w p(ac0.f fVar) throws GeneralSecurityException {
        return new d(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SecretKeySpec q(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return new SecretKeySpec(n.a(this.e, this.f, bArr, bArr2, this.a), "AES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GCMParameterSpec t(byte[] bArr, long j, boolean z) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        y.b(byteBufferAllocate, j);
        byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
        return new GCMParameterSpec(128, byteBufferAllocate.array());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] u() {
        return t.a(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] v() {
        return t.a(this.a);
    }

    @Override // cc0.p, ob0.w
    public /* bridge */ /* synthetic */ OutputStream a(OutputStream outputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return super.a(outputStream, bArr);
    }

    @Override // cc0.p, ob0.w
    public /* bridge */ /* synthetic */ InputStream b(InputStream inputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return super.b(inputStream, bArr);
    }

    @Override // cc0.p
    public int c() {
        return e() + this.d;
    }

    @Override // cc0.p
    public int d() {
        return this.b;
    }

    @Override // cc0.p
    public int e() {
        return this.a + 8;
    }

    @Override // cc0.p
    public int f() {
        return this.c;
    }

    @Override // cc0.p
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public a g() throws GeneralSecurityException {
        return new a();
    }

    @Override // cc0.p
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public b h(byte[] bArr) throws GeneralSecurityException {
        return new b(bArr);
    }
}
