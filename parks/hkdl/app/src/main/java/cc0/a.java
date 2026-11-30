package cc0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a extends p {
    public static final com.google.crypto.tink.config.internal.b.EnumC0027b i = com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS;
    private final int a;
    private final String b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final String g;
    private final byte[] h;

    /* JADX INFO: renamed from: cc0.a$a, reason: collision with other inner class name */
    class C0001a implements u {
        private SecretKeySpec a;
        private SecretKeySpec b;
        private Cipher c;
        private Mac d;
        private byte[] e;

        C0001a() {
        }

        @Override // cc0.u
        public synchronized void a(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
            if (byteBuffer.remaining() != a.this.e()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (byteBuffer.get() != a.this.e()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.e = new byte[7];
            byte[] bArr2 = new byte[a.this.a];
            byteBuffer.get(bArr2);
            byteBuffer.get(this.e);
            byte[] bArrV = a.this.v(bArr2, bArr);
            this.a = a.this.w(bArrV);
            this.b = a.this.u(bArrV);
            this.c = a.s();
            this.d = a.this.x();
        }

        @Override // cc0.u
        public synchronized void b(ByteBuffer byteBuffer, int i, boolean z, ByteBuffer byteBuffer2) throws GeneralSecurityException {
            int iPosition = byteBuffer.position();
            byte[] bArrA = a.this.A(this.e, i, z);
            int iRemaining = byteBuffer.remaining();
            if (iRemaining < a.this.c) {
                throw new GeneralSecurityException("Ciphertext too short");
            }
            int i2 = iPosition + (iRemaining - a.this.c);
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.limit(i2);
            ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
            byteBufferDuplicate2.position(i2);
            this.d.init(this.b);
            this.d.update(bArrA);
            this.d.update(byteBufferDuplicate);
            byte[] bArrCopyOf = Arrays.copyOf(this.d.doFinal(), a.this.c);
            byte[] bArr = new byte[a.this.c];
            byteBufferDuplicate2.get(bArr);
            if (!h.b(bArr, bArrCopyOf)) {
                throw new GeneralSecurityException("Tag mismatch");
            }
            byteBuffer.limit(i2);
            this.c.init(1, this.a, new IvParameterSpec(bArrA));
            this.c.doFinal(byteBuffer, byteBuffer2);
        }
    }

    class b implements v {
        private final SecretKeySpec a;
        private final SecretKeySpec b;
        private final Cipher c = a.s();
        private final Mac d;
        private final byte[] e;
        private ByteBuffer f;
        private long g;

        public b(byte[] bArr) throws GeneralSecurityException {
            this.g = 0L;
            this.d = a.this.x();
            this.g = 0L;
            byte[] bArrC = a.this.C();
            byte[] bArrB = a.this.B();
            this.e = bArrB;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(a.this.e());
            this.f = byteBufferAllocate;
            byteBufferAllocate.put((byte) a.this.e());
            this.f.put(bArrC);
            this.f.put(bArrB);
            this.f.flip();
            byte[] bArrV = a.this.v(bArrC, bArr);
            this.a = a.this.w(bArrV);
            this.b = a.this.u(bArrV);
        }

        @Override // cc0.v
        public synchronized void a(ByteBuffer byteBuffer, boolean z, ByteBuffer byteBuffer2) throws GeneralSecurityException {
            int iPosition = byteBuffer2.position();
            byte[] bArrA = a.this.A(this.e, this.g, z);
            this.c.init(1, this.a, new IvParameterSpec(bArrA));
            this.g++;
            this.c.doFinal(byteBuffer, byteBuffer2);
            ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
            byteBufferDuplicate.flip();
            byteBufferDuplicate.position(iPosition);
            this.d.init(this.b);
            this.d.update(bArrA);
            this.d.update(byteBufferDuplicate);
            byteBuffer2.put(this.d.doFinal(), 0, a.this.c);
        }

        @Override // cc0.v
        public synchronized void b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, ByteBuffer byteBuffer3) throws GeneralSecurityException {
            int iPosition = byteBuffer3.position();
            byte[] bArrA = a.this.A(this.e, this.g, z);
            this.c.init(1, this.a, new IvParameterSpec(bArrA));
            this.g++;
            this.c.update(byteBuffer, byteBuffer3);
            this.c.doFinal(byteBuffer2, byteBuffer3);
            ByteBuffer byteBufferDuplicate = byteBuffer3.duplicate();
            byteBufferDuplicate.flip();
            byteBufferDuplicate.position(iPosition);
            this.d.init(this.b);
            this.d.update(bArrA);
            this.d.update(byteBufferDuplicate);
            byteBuffer3.put(this.d.doFinal(), 0, a.this.c);
        }

        @Override // cc0.v
        public ByteBuffer getHeader() {
            return this.f.asReadOnlyBuffer();
        }
    }

    private a(ac0.a aVar) throws GeneralSecurityException {
        if (!i.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC streaming in FIPS-mode.");
        }
        this.h = aVar.d().d(ob0.f.a());
        ac0.e.c cVarE = aVar.a().e();
        ac0.e.c cVar = ac0.e.c.b;
        String str = "HmacSha512";
        this.g = cVarE.equals(cVar) ? "HmacSha1" : aVar.a().e().equals(ac0.e.c.c) ? "HmacSha256" : aVar.a().e().equals(ac0.e.c.d) ? "HmacSha512" : "";
        this.a = aVar.a().d();
        if (aVar.a().f().equals(cVar)) {
            str = "HmacSha1";
        } else if (aVar.a().f().equals(ac0.e.c.c)) {
            str = "HmacSha256";
        } else if (!aVar.a().f().equals(ac0.e.c.d)) {
            str = "";
        }
        this.b = str;
        int iG = aVar.a().g();
        this.c = iG;
        int iC = aVar.a().c();
        this.d = iC;
        this.f = 0;
        this.e = iC - iG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] A(byte[] bArr, long j, boolean z) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        y.b(byteBufferAllocate, j);
        byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
        byteBufferAllocate.putInt(0);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] B() {
        return t.a(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] C() {
        return t.a(this.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher s() throws GeneralSecurityException {
        return k.b.a("AES/CTR/NoPadding");
    }

    public static ob0.w t(ac0.a aVar) throws GeneralSecurityException {
        return new a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SecretKeySpec u(byte[] bArr) throws GeneralSecurityException {
        return new SecretKeySpec(bArr, this.a, 32, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] v(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return n.a(this.g, this.h, bArr, bArr2, this.a + 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SecretKeySpec w(byte[] bArr) throws GeneralSecurityException {
        return new SecretKeySpec(bArr, 0, this.a, "AES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Mac x() throws GeneralSecurityException {
        return k.c.a(this.b);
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
        return e() + this.f;
    }

    @Override // cc0.p
    public int d() {
        return this.d;
    }

    @Override // cc0.p
    public int e() {
        return this.a + 8;
    }

    @Override // cc0.p
    public int f() {
        return this.e;
    }

    @Override // cc0.p
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public C0001a g() throws GeneralSecurityException {
        return new C0001a();
    }

    @Override // cc0.p
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b h(byte[] bArr) throws GeneralSecurityException {
        return new b(bArr);
    }
}
