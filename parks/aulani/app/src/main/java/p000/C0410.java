package p000;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.RSAKeyGenerationParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξξξήξξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0410 extends AbstractC0468 implements InterfaceC0415, InterfaceC0383 {

    /* JADX INFO: renamed from: ѣ04630463ѣ04630463ѣ, reason: contains not printable characters */
    public C0450 f13640463046304630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣ04630463ѣ, reason: contains not printable characters */
    public C0450 f1365046304630463;

    /* JADX INFO: renamed from: ѣѣѣ046304630463ѣ, reason: contains not printable characters */
    public boolean f1366046304630463;

    public C0410(RSAKeyParameters rSAKeyParameters) {
        this(rSAKeyParameters.isPrivate(), (short) rSAKeyParameters.getModulus().bitLength());
        mo138404180418041804180418(rSAKeyParameters);
    }

    public C0410(boolean z, short s) {
        this.f1365046304630463 = new C0450();
        this.f13640463046304630463 = new C0450();
        this.f1366046304630463 = z;
        this.f21960463046304630463 = s;
        this.f21970463 = z ? (byte) 5 : (byte) 4;
    }

    /* JADX INFO: renamed from: ф0444ф04440444ф0444, reason: contains not printable characters */
    public static KeyGenerationParameters m15030444044404440444(short s, SecureRandom secureRandom) {
        return new RSAKeyGenerationParameters(new BigInteger("10001", 16), secureRandom, s, 80);
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: И041804180418И04180418 */
    public KeyGenerationParameters mo139504180418041804180418(SecureRandom secureRandom) {
        return (this.f1366046304630463 || !this.f1365046304630463.m1647041804180418()) ? m15030444044404440444(this.f21960463046304630463, secureRandom) : new RSAKeyGenerationParameters(this.f1365046304630463.m1648041804180418(), secureRandom, this.f21960463046304630463, 80);
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: И04180418И041804180418 */
    public boolean mo138204180418041804180418() {
        return this.f1365046304630463.m1647041804180418() && this.f13640463046304630463.m1647041804180418();
    }

    /* JADX INFO: renamed from: И0418ИИ041804180418 */
    public CipherParameters mo13830418041804180418() {
        if (!mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        return new RSAKeyParameters(this.f1366046304630463, this.f13640463046304630463.m1648041804180418(), this.f1365046304630463.m1648041804180418());
    }

    /* JADX INFO: renamed from: ИИ04180418041804180418 */
    public void mo138404180418041804180418(CipherParameters cipherParameters) {
        RSAKeyParameters rSAKeyParameters = (RSAKeyParameters) cipherParameters;
        this.f13640463046304630463.m1649041804180418(rSAKeyParameters.getModulus());
        this.f1365046304630463.m1649041804180418(rSAKeyParameters.getExponent());
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: ИИИ0418И04180418 */
    public void mo1385041804180418() {
        this.f1365046304630463.m1646041804180418();
        this.f13640463046304630463.m1646041804180418();
    }

    @Override // p000.InterfaceC0415, p000.InterfaceC0383
    /* JADX INFO: renamed from: ф0444044404440444ф0444 */
    public short mo139604440444044404440444(byte[] bArr, short s) {
        return this.f13640463046304630463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0415, p000.InterfaceC0383
    /* JADX INFO: renamed from: ф0444ффф04440444 */
    public void mo1397044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f13640463046304630463.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0415, p000.InterfaceC0383
    /* JADX INFO: renamed from: фф044404440444ф0444 */
    public short mo13980444044404440444(byte[] bArr, short s) {
        return this.f1365046304630463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0415, p000.InterfaceC0383
    /* JADX INFO: renamed from: ффффф04440444 */
    public void mo139904440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f1365046304630463.m1650041804180418(bArr, s, s2);
    }
}
