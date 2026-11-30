package p000;

import java.math.BigInteger;
import org.bouncycastle.util.BigIntegers;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψψϕψϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0450 {

    /* JADX INFO: renamed from: С0421042104210421С0421, reason: contains not printable characters */
    private boolean f208104210421042104210421;

    /* JADX INFO: renamed from: СС042104210421С0421, reason: contains not printable characters */
    private byte[] f20820421042104210421;

    /* JADX INFO: renamed from: ССССС04210421, reason: contains not printable characters */
    private byte f208304210421;

    public C0450() {
        this((byte) 0);
    }

    public C0450(byte b) {
        this.f208104210421042104210421 = false;
        this.f208304210421 = b;
    }

    public C0450(BigInteger bigInteger) {
        this(bigInteger.toByteArray(), (short) 0, (short) bigInteger.toByteArray().length);
    }

    public C0450(byte[] bArr, short s, short s2) {
        m1650041804180418(bArr, s, s2);
    }

    /* JADX INFO: renamed from: И041804180418ИИ0418, reason: contains not printable characters */
    public byte[] m16440418041804180418(byte b) {
        if (!this.f208104210421042104210421) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        byte[] bArrM1498040F = C0408.m1498040F((short) this.f20820421042104210421.length, b);
        m165104180418(bArrM1498040F, (short) 0);
        return bArrM1498040F;
    }

    /* JADX INFO: renamed from: И04180418И0418И0418, reason: contains not printable characters */
    public void m16450418041804180418(byte[] bArr) {
        m1650041804180418(bArr, (short) 0, (short) bArr.length);
    }

    /* JADX INFO: renamed from: И0418И0418ИИ0418, reason: contains not printable characters */
    public void m1646041804180418() {
        byte[] bArr = this.f20820421042104210421;
        if (bArr != null) {
            C0372.m1358040F040F(bArr, (short) 0, (short) bArr.length, (byte) 0);
        }
        this.f208104210421042104210421 = false;
    }

    /* JADX INFO: renamed from: И0418ИИ0418И0418, reason: contains not printable characters */
    public boolean m1647041804180418() {
        return this.f208104210421042104210421;
    }

    /* JADX INFO: renamed from: ИИ04180418ИИ0418, reason: contains not printable characters */
    public BigInteger m1648041804180418() {
        if (!this.f208104210421042104210421) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        return BigIntegers.fromUnsignedByteArray(this.f20820421042104210421);
    }

    /* JADX INFO: renamed from: ИИ0418И0418И0418, reason: contains not printable characters */
    public void m1649041804180418(BigInteger bigInteger) {
        m16450418041804180418(BigIntegers.asUnsignedByteArray(32, bigInteger));
    }

    /* JADX INFO: renamed from: ИИИ04180418И0418, reason: contains not printable characters */
    public void m1650041804180418(byte[] bArr, short s, short s2) {
        if (this.f20820421042104210421 == null) {
            byte b = this.f208304210421;
            if (b == 1 || b == 2) {
                this.f20820421042104210421 = C0408.m1498040F(s2, (byte) 2);
            } else {
                this.f20820421042104210421 = new byte[s2];
            }
        }
        C0372.m1356040F040F040F(bArr, s, this.f20820421042104210421, (short) 0, s2);
        this.f208104210421042104210421 = true;
    }

    /* JADX INFO: renamed from: ИИИИ0418И0418, reason: contains not printable characters */
    public short m165104180418(byte[] bArr, short s) {
        if (!this.f208104210421042104210421) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (bArr.length - s < this.f20820421042104210421.length) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        byte[] bArr2 = this.f20820421042104210421;
        C0372.m1356040F040F040F(bArr2, (short) 0, bArr, s, (short) bArr2.length);
        return (short) this.f20820421042104210421.length;
    }
}
