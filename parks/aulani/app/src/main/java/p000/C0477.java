package p000;

import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;
import org.bouncycastle.crypto.agreement.ECDHCBasicAgreement;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.util.BigIntegers;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕψϕϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0477 extends AbstractC0381 {

    /* JADX INFO: renamed from: ѣ04630463ѣ0463ѣѣ, reason: contains not printable characters */
    private SHA1Digest f2239046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣ04630463ѣѣ, reason: contains not printable characters */
    private C0484 f2240046304630463;

    /* JADX INFO: renamed from: ѣѣ046304630463ѣѣ, reason: contains not printable characters */
    private boolean f2241046304630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣ0463ѣѣ, reason: contains not printable characters */
    private BasicAgreement f224204630463;

    /* JADX INFO: renamed from: ѣѣѣ04630463ѣѣ, reason: contains not printable characters */
    private byte f224304630463;

    public C0477(byte b) {
        ECDHCBasicAgreement eCDHBasicAgreement;
        this.f2241046304630463 = false;
        this.f224304630463 = b;
        if (b == 1) {
            eCDHBasicAgreement = new ECDHBasicAgreement();
            this.f224204630463 = eCDHBasicAgreement;
        } else if (b == 2) {
            eCDHBasicAgreement = new ECDHCBasicAgreement();
            this.f224204630463 = eCDHBasicAgreement;
        } else if (b != 3) {
            C0417.m1513040F040F040F040F((short) 3);
        } else {
            this.f2241046304630463 = true;
            eCDHBasicAgreement = new ECDHBasicAgreement();
            this.f224204630463 = eCDHBasicAgreement;
        }
        this.f2239046304630463 = new SHA1Digest();
    }

    @Override // p000.AbstractC0381
    /* JADX INFO: renamed from: ф04440444044404440444ф */
    public void mo138804440444044404440444(InterfaceC0373 interfaceC0373) throws C0417 {
        if (interfaceC0373 == null) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!(interfaceC0373 instanceof C0484)) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        C0484 c0484 = (C0484) interfaceC0373;
        this.f224204630463.init(c0484.mo13830418041804180418());
        this.f2240046304630463 = c0484;
    }

    @Override // p000.AbstractC0381
    /* JADX INFO: renamed from: ф0444ф044404440444ф */
    public short mo13890444044404440444(byte[] bArr, short s, short s2, byte[] bArr2, short s3) throws C0417 {
        byte[] bArr3 = new byte[s2];
        C0372.m1352040F040F040F040F(bArr, s, bArr3, (short) 0, s2);
        byte[] bArrAsUnsignedByteArray = BigIntegers.asUnsignedByteArray(32, this.f224204630463.calculateAgreement(new ECPublicKeyParameters(this.f2240046304630463.mo13830418041804180418().getParameters().getCurve().decodePoint(bArr3), this.f2240046304630463.mo13830418041804180418().getParameters())));
        if (!this.f2241046304630463) {
            byte[] bArr4 = new byte[20];
            this.f2239046304630463.update(bArrAsUnsignedByteArray, 0, bArrAsUnsignedByteArray.length);
            this.f2239046304630463.doFinal(bArr4, 0);
            bArrAsUnsignedByteArray = bArr4;
        }
        C0372.m1352040F040F040F040F(bArrAsUnsignedByteArray, (short) 0, bArr2, s3, (short) bArrAsUnsignedByteArray.length);
        return (short) bArrAsUnsignedByteArray.length;
    }

    @Override // p000.AbstractC0381
    /* JADX INFO: renamed from: фф0444044404440444ф */
    public byte mo13900444044404440444() {
        return this.f224304630463;
    }
}
