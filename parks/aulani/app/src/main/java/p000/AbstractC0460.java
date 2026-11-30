package p000;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.math.ec.ECCurve;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕψϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0460 extends AbstractC0468 implements InterfaceC0377 {

    /* JADX INFO: renamed from: ѣ046304630463ѣѣѣ, reason: contains not printable characters */
    public boolean f2115046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣѣѣѣ, reason: contains not printable characters */
    public short f211604630463;

    /* JADX INFO: renamed from: ѣ0463ѣ0463ѣѣѣ, reason: contains not printable characters */
    public short f211704630463;

    /* JADX INFO: renamed from: ѣѣ04630463ѣѣѣ, reason: contains not printable characters */
    public short f211904630463;

    /* JADX INFO: renamed from: ѣѣѣ0463ѣѣѣ, reason: contains not printable characters */
    public short f21210463;

    /* JADX INFO: renamed from: ССС0421042104210421, reason: contains not printable characters */
    public C0450 f21140421042104210421 = new C0450();

    /* JADX INFO: renamed from: С0421С0421042104210421, reason: contains not printable characters */
    public C0450 f211204210421042104210421 = new C0450();

    /* JADX INFO: renamed from: СС04210421042104210421, reason: contains not printable characters */
    public C0450 f211304210421042104210421 = new C0450();

    /* JADX INFO: renamed from: ѣ0463ѣѣѣѣѣ, reason: contains not printable characters */
    public C0450 f21180463 = new C0450();

    /* JADX INFO: renamed from: ѣѣ0463ѣѣѣѣ, reason: contains not printable characters */
    public C0450 f21200463 = new C0450();

    public AbstractC0460(byte b, short s) {
        this.f21960463046304630463 = s;
        this.f21970463 = b;
        m170504440444(m170104440444(this.f21970463, this.f21960463046304630463));
    }

    public AbstractC0460(ECKeyParameters eCKeyParameters) {
        boolean zIsPrivate = eCKeyParameters.isPrivate();
        boolean z = eCKeyParameters.getParameters().getCurve() instanceof ECCurve.F2m;
        this.f21970463 = zIsPrivate ? z ? (byte) 10 : (byte) 12 : z ? (byte) 9 : (byte) 11;
        this.f21960463046304630463 = (short) eCKeyParameters.getParameters().getCurve().getFieldSize();
        m170504440444(eCKeyParameters.getParameters());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x004f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0054  */
    /* JADX WARN: Code duplicated, block: B:41:0x0059  */
    /* JADX INFO: renamed from: ф0444фф0444фф, reason: contains not printable characters */
    public static ECDomainParameters m170104440444(byte b, short s) {
        boolean z;
        StringBuilder sb;
        String string;
        if (s == 112) {
            if (b != 12) {
                z = true;
            } else {
                z = false;
            }
            if (z & (b != 11)) {
                C0417.m1513040F040F040F040F((short) 1);
            }
            sb = new StringBuilder("secp");
            string = sb.append((int) s).append("r1").toString();
        } else {
            if (s != 113) {
                if (s != 128) {
                    if (s != 131) {
                        if (s != 160) {
                            if (s != 163) {
                                if (s != 256 && s != 192) {
                                    if (s != 193) {
                                        C0417.m1513040F040F040F040F((short) 1);
                                        string = "";
                                    }
                                }
                            }
                        }
                    }
                }
                if (b != 12) {
                    z = true;
                } else {
                    z = false;
                }
                if (z & (b != 11)) {
                    C0417.m1513040F040F040F040F((short) 1);
                }
                sb = new StringBuilder("secp");
                string = sb.append((int) s).append("r1").toString();
            }
            if ((b != 10) & (b != 9)) {
                C0417.m1513040F040F040F040F((short) 1);
            }
            sb = new StringBuilder("sect");
            string = sb.append((int) s).append("r1").toString();
        }
        X9ECParameters byName = SECNamedCurves.getByName(string);
        return new ECDomainParameters(byName.getCurve(), byName.getG(), byName.getN(), byName.getH(), byName.getSeed());
    }

    /* JADX INFO: renamed from: фффф0444фф, reason: contains not printable characters */
    public static KeyGenerationParameters m17020444(byte b, short s, SecureRandom secureRandom) {
        return new ECKeyGenerationParameters(m170104440444(b == 5 ? (byte) 11 : (byte) 9, s), secureRandom);
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: И041804180418И04180418 */
    public KeyGenerationParameters mo139504180418041804180418(SecureRandom secureRandom) {
        return m17030444044404440444() ? new ECKeyGenerationParameters(m170404440444(), secureRandom) : new ECKeyGenerationParameters(m170104440444(this.f21970463, this.f21960463046304630463), secureRandom);
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: ИИИ0418И04180418 */
    public void mo1385041804180418() {
        this.f21140421042104210421.m1646041804180418();
        this.f211204210421042104210421.m1646041804180418();
        this.f211304210421042104210421.m1646041804180418();
        this.f21180463.m1646041804180418();
        this.f21200463.m1646041804180418();
        this.f211604630463 = (short) 0;
        this.f21210463 = (short) 0;
        this.f211704630463 = (short) 0;
        this.f211904630463 = (short) 0;
    }

    /* JADX INFO: renamed from: ф0444044404440444фф, reason: contains not printable characters */
    public boolean m17030444044404440444() {
        if (this.f21140421042104210421.m1647041804180418() && this.f211204210421042104210421.m1647041804180418() && this.f211304210421042104210421.m1647041804180418() && this.f21180463.m1647041804180418() && this.f2115046304630463) {
            return this.f21200463.m1647041804180418() || this.f211604630463 != 0;
        }
        return false;
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ф044404440444ф0444ф */
    public void mo13680444044404440444(short s) {
        this.f211604630463 = s;
        this.f2115046304630463 = true;
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ф044404440444ффф */
    public short mo1369044404440444(byte[] bArr, short s) throws C0417 {
        return this.f211204210421042104210421.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ф04440444ф0444фф */
    public short mo1370044404440444(byte[] bArr, short s) throws C0417 {
        return this.f21200463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ф04440444фф0444ф */
    public void mo1371044404440444(short s) throws C0417 {
        mo137904440444(s, (short) 0, (short) 0);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ф0444ф04440444фф */
    public short mo1372044404440444() throws C0417 {
        if (!this.f2115046304630463) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        return this.f211604630463;
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ф0444ф0444ф0444ф */
    public void mo1373044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f21200463.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ф0444ффф0444ф */
    public void mo137404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f211204210421042104210421.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: фф044404440444фф */
    public short mo1375044404440444(byte[] bArr, short s) throws C0417 {
        return this.f21180463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: фф04440444ф0444ф */
    public void mo1376044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f211304210421042104210421.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: фф04440444ффф */
    public short mo137704440444(byte[] bArr, short s) throws C0417 {
        return this.f21140421042104210421.m165104180418(bArr, s);
    }

    /* JADX INFO: renamed from: фф0444ф0444фф, reason: contains not printable characters */
    public ECDomainParameters m170404440444() {
        if (!m17030444044404440444()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        ECCurve.Fp fp = this.f21200463.m1647041804180418() ? new ECCurve.Fp(this.f21200463.m1648041804180418(), this.f21140421042104210421.m1648041804180418(), this.f211204210421042104210421.m1648041804180418()) : new ECCurve.F2m(this.f21960463046304630463, this.f21210463, this.f211704630463, this.f211904630463, this.f21140421042104210421.m1648041804180418(), this.f211204210421042104210421.m1648041804180418(), this.f21180463.m1648041804180418(), BigInteger.valueOf(this.f211604630463));
        return new ECDomainParameters(fp, fp.decodePoint(this.f211304210421042104210421.m16440418041804180418((byte) 1)), this.f21180463.m1648041804180418(), BigInteger.valueOf(this.f211604630463));
    }

    /* JADX INFO: renamed from: фф0444фф0444ф, reason: contains not printable characters */
    public final void m170504440444(ECDomainParameters eCDomainParameters) {
        this.f21140421042104210421.m1649041804180418(eCDomainParameters.getCurve().getA().toBigInteger());
        this.f211204210421042104210421.m1649041804180418(eCDomainParameters.getCurve().getB().toBigInteger());
        this.f211304210421042104210421.m16450418041804180418(eCDomainParameters.getG().getEncoded(false));
        this.f21180463.m1649041804180418(eCDomainParameters.getN());
        mo13680444044404440444(eCDomainParameters.getH().shortValue());
        boolean z = eCDomainParameters.getCurve() instanceof ECCurve.Fp;
        ECCurve.Fp curve = eCDomainParameters.getCurve();
        if (z) {
            this.f21200463.m1649041804180418(curve.getQ());
        } else {
            ECCurve.F2m f2m = (ECCurve.F2m) curve;
            mo137904440444((short) f2m.getK1(), (short) f2m.getK2(), (short) f2m.getK3());
        }
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ффф04440444фф */
    public short mo137804440444(byte[] bArr, short s) throws C0417 {
        return this.f211304210421042104210421.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ффф0444ф0444ф */
    public void mo137904440444(short s, short s2, short s3) throws C0417 {
        this.f21210463 = s;
        this.f211704630463 = s2;
        this.f211904630463 = s3;
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: фффф04440444ф */
    public void mo138004440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f21180463.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0377
    /* JADX INFO: renamed from: ффффф0444ф */
    public void mo13810444(byte[] bArr, short s, short s2) throws C0417 {
        this.f21140421042104210421.m1650041804180418(bArr, s, s2);
    }
}
