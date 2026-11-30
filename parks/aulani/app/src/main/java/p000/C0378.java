package p000;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήξήξξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0378 extends C0410 implements InterfaceC0357 {

    /* JADX INFO: renamed from: ѣ04630463046304630463ѣ, reason: contains not printable characters */
    public C0450 f115104630463046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣ046304630463ѣ, reason: contains not printable characters */
    public C0450 f11520463046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣѣѣ0463, reason: contains not printable characters */
    public C0450 f115304630463;

    /* JADX INFO: renamed from: ѣѣ0463046304630463ѣ, reason: contains not printable characters */
    public C0450 f11540463046304630463;

    /* JADX INFO: renamed from: ѣѣѣѣѣѣ0463, reason: contains not printable characters */
    public C0450 f11550463;

    public C0378(RSAPrivateCrtKeyParameters rSAPrivateCrtKeyParameters) {
        super(new RSAKeyParameters(true, rSAPrivateCrtKeyParameters.getModulus(), rSAPrivateCrtKeyParameters.getExponent()));
        this.f11520463046304630463 = new C0450();
        this.f11540463046304630463 = new C0450();
        this.f115104630463046304630463 = new C0450();
        this.f11550463 = new C0450();
        this.f115304630463 = new C0450();
        this.f21970463 = (byte) 6;
        mo138404180418041804180418(rSAPrivateCrtKeyParameters);
    }

    public C0378(short s) {
        super(true, s);
        this.f11520463046304630463 = new C0450();
        this.f11540463046304630463 = new C0450();
        this.f115104630463046304630463 = new C0450();
        this.f11550463 = new C0450();
        this.f115304630463 = new C0450();
        this.f21970463 = (byte) 6;
    }

    @Override // p000.C0410, p000.InterfaceC0413
    /* JADX INFO: renamed from: И04180418И041804180418, reason: contains not printable characters */
    public boolean mo138204180418041804180418() {
        return this.f11520463046304630463.m1647041804180418() && this.f11540463046304630463.m1647041804180418() && this.f115104630463046304630463.m1647041804180418() && this.f11550463.m1647041804180418() && this.f115304630463.m1647041804180418();
    }

    @Override // p000.C0410, p000.InterfaceC0402
    /* JADX INFO: renamed from: И0418ИИ041804180418, reason: contains not printable characters */
    public CipherParameters mo13830418041804180418() {
        if (!mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        return new RSAPrivateCrtKeyParameters(this.f11520463046304630463.m1648041804180418().multiply(this.f11540463046304630463.m1648041804180418()), (BigInteger) null, (BigInteger) null, this.f11520463046304630463.m1648041804180418(), this.f11540463046304630463.m1648041804180418(), this.f115104630463046304630463.m1648041804180418(), this.f11550463.m1648041804180418(), this.f115304630463.m1648041804180418());
    }

    @Override // p000.C0410, p000.InterfaceC0402
    /* JADX INFO: renamed from: ИИ04180418041804180418, reason: contains not printable characters */
    public void mo138404180418041804180418(CipherParameters cipherParameters) {
        RSAPrivateCrtKeyParameters rSAPrivateCrtKeyParameters = (RSAPrivateCrtKeyParameters) cipherParameters;
        this.f11520463046304630463.m1649041804180418(rSAPrivateCrtKeyParameters.getP());
        this.f11540463046304630463.m1649041804180418(rSAPrivateCrtKeyParameters.getQ());
        this.f115104630463046304630463.m1649041804180418(rSAPrivateCrtKeyParameters.getDP());
        this.f11550463.m1649041804180418(rSAPrivateCrtKeyParameters.getDQ());
        this.f115304630463.m1649041804180418(rSAPrivateCrtKeyParameters.getQInv());
    }

    @Override // p000.C0410, p000.InterfaceC0413
    /* JADX INFO: renamed from: ИИИ0418И04180418, reason: contains not printable characters */
    public void mo1385041804180418() {
        super.mo1385041804180418();
        this.f11520463046304630463.m1646041804180418();
        this.f11540463046304630463.m1646041804180418();
        this.f115104630463046304630463.m1646041804180418();
        this.f11550463.m1646041804180418();
        this.f115304630463.m1646041804180418();
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: ф044404440444ф04440444 */
    public void mo130804440444044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f115104630463046304630463.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: ф04440444ф044404440444 */
    public void mo130904440444044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f11540463046304630463.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: ф04440444фф04440444 */
    public short mo13100444044404440444(byte[] bArr, short s) {
        return this.f11550463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: ф0444ф0444ф04440444 */
    public short mo13110444044404440444(byte[] bArr, short s) {
        return this.f115304630463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: ф0444фф044404440444 */
    public void mo13120444044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f11520463046304630463.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: фф04440444ф04440444 */
    public short mo13130444044404440444(byte[] bArr, short s) {
        return this.f11540463046304630463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: фф0444ф044404440444 */
    public void mo13140444044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f115304630463.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: фф0444фф04440444 */
    public short mo1315044404440444(byte[] bArr, short s) {
        return this.f115104630463046304630463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: ффф0444ф04440444 */
    public short mo1316044404440444(byte[] bArr, short s) {
        return this.f11520463046304630463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0357
    /* JADX INFO: renamed from: фффф044404440444 */
    public void mo1317044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f11550463.m1650041804180418(bArr, s, s2);
    }
}
