package p000;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.DSAKeyGenerationParameters;
import org.bouncycastle.crypto.params.DSAKeyParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAValidationParameters;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕϕϕψϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0486 extends AbstractC0468 implements InterfaceC0401 {

    /* JADX INFO: renamed from: С042104210421С04210421, reason: contains not printable characters */
    public C0450 f227104210421042104210421;

    /* JADX INFO: renamed from: С0421СС042104210421, reason: contains not printable characters */
    public boolean f22720421042104210421;

    /* JADX INFO: renamed from: СС04210421С04210421, reason: contains not printable characters */
    public C0450 f22730421042104210421;

    /* JADX INFO: renamed from: СССС042104210421, reason: contains not printable characters */
    public C0450 f2274042104210421;

    public C0486(byte b, short s) {
        this.f22730421042104210421 = new C0450();
        this.f227104210421042104210421 = new C0450();
        this.f2274042104210421 = new C0450();
        this.f21960463046304630463 = s;
        this.f21970463 = b;
    }

    public C0486(DSAKeyParameters dSAKeyParameters) {
        this(dSAKeyParameters.isPrivate() ? (byte) 8 : (byte) 7, (short) dSAKeyParameters.getParameters().getP().bitLength());
        mo138404180418041804180418(dSAKeyParameters);
    }

    /* JADX INFO: renamed from: И0418И0418И04180418, reason: contains not printable characters */
    public static KeyGenerationParameters m18710418041804180418(short s, SecureRandom secureRandom) {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4;
        int i;
        if (s == 512) {
            bigInteger = new BigInteger("fca682ce8e12caba26efccf7110e526db078b05edecbcd1eb4a208f3ae1617ae01f35b91a47e6df63413c5e12ed0899bcd132acd50d99151bdc43ee737592e17", 16);
            bigInteger2 = new BigInteger("962eddcc369cba8ebb260ee6b6a126d9346e38c5", 16);
            bigInteger3 = new BigInteger("678471b27a9cf44ee91a49c5147db1a9aaf244f05a434d6486931d2d14271b9e35030b71fd73da179069b32e2935630e1c2062354d0da20a6c416e50be794ca4", 16);
            bigInteger4 = new BigInteger("b869c82b35d70e1b1ff91b28e37a62ecdc34409b", 16);
            i = 123;
        } else if (s == 768) {
            bigInteger = new BigInteger("e9e642599d355f37c97ffd3567120b8e25c9cd43e927b3a9670fbec5d890141922d2c3b3ad2480093799869d1e846aab49fab0ad26d2ce6a22219d470bce7d777d4a21fbe9c270b57f607002f3cef8393694cf45ee3688c11a8c56ab127a3daf", 16);
            bigInteger2 = new BigInteger("9cdbd84c9f1ac2f38d0f80f42ab952e7338bf511", 16);
            bigInteger3 = new BigInteger("30470ad5a005fb14ce2d9dcd87e38bc7d1b1c5facbaecbe95f190aa7a31d23c4dbbcbe06174544401a5b2c020965d8c2bd2171d3668445771f74ba084d2029d83c1c158547f3a9f1a2715be23d51ae4d3e5a1f6a7064f316933a346d3f529252", 16);
            bigInteger4 = new BigInteger("77d0f8c4dad15eb8c4f2f8d6726cefd96d5bb399", 16);
            i = 263;
        } else if (s != 1024) {
            C0417.m1513040F040F040F040F((short) 1);
            bigInteger = null;
            bigInteger3 = null;
            bigInteger4 = null;
            i = 0;
            bigInteger2 = null;
        } else {
            bigInteger = new BigInteger("fd7f53811d75122952df4a9c2eece4e7f611b7523cef4400c31e3f80b6512669455d402251fb593d8d58fabfc5f5ba30f6cb9b556cd7813b801d346ff26660b76b9950a5a49f9fe8047b1022c24fbba9d7feb7c61bf83b57e7c6a8a6150f04fb83f6d3c51ec3023554135a169132f675f3ae2b61d72aeff22203199dd14801c7", 16);
            bigInteger2 = new BigInteger("9760508f15230bccb292b982a2eb840bf0581cf5", 16);
            bigInteger3 = new BigInteger("f7e1a085d69b3ddecbbcab5c36b857b97994afbbfa3aea82f9574c0b3d0782675159578ebad4594fe67107108180b449167123e84c281613b7cf09328cc8a6e13c167a8b547c8d28e0a3ae1e2bb3a675916ea37f0bfa213562f1fb627a01243bcca4f1bea8519089a883dfe15ae59f06928b665e807b552564014c3bfecf492a", 16);
            bigInteger4 = new BigInteger("8d5155894229d5e689ee01e6018a237e2cae64cd", 16);
            i = 92;
        }
        return new DSAKeyGenerationParameters(secureRandom, new DSAParameters(bigInteger, bigInteger2, bigInteger3, new DSAValidationParameters(bigInteger4.toByteArray(), i)));
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: И041804180418И04180418 */
    public KeyGenerationParameters mo139504180418041804180418(SecureRandom secureRandom) {
        return mo138204180418041804180418() ? new DSAKeyGenerationParameters(secureRandom, new DSAParameters(this.f22730421042104210421.m1648041804180418(), this.f227104210421042104210421.m1648041804180418(), this.f2274042104210421.m1648041804180418())) : m18710418041804180418(this.f21960463046304630463, secureRandom);
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: И04180418И041804180418 */
    public boolean mo138204180418041804180418() {
        return this.f22730421042104210421.m1647041804180418() && this.f227104210421042104210421.m1647041804180418() && this.f2274042104210421.m1647041804180418();
    }

    @Override // p000.InterfaceC0401
    /* JADX INFO: renamed from: И0418И0418041804180418 */
    public void mo144404180418041804180418(byte[] bArr, short s, short s2) throws C0417 {
        this.f22730421042104210421.m1650041804180418(bArr, s, s2);
    }

    /* JADX INFO: renamed from: И0418ИИ041804180418 */
    public CipherParameters mo13830418041804180418() {
        if (!mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        return new DSAKeyParameters(this.f22720421042104210421, new DSAParameters(this.f22730421042104210421.m1648041804180418(), this.f227104210421042104210421.m1648041804180418(), this.f2274042104210421.m1648041804180418()));
    }

    /* JADX INFO: renamed from: ИИ04180418041804180418 */
    public void mo138404180418041804180418(CipherParameters cipherParameters) {
        DSAKeyParameters dSAKeyParameters = (DSAKeyParameters) cipherParameters;
        this.f22730421042104210421.m1649041804180418(dSAKeyParameters.getParameters().getP());
        this.f227104210421042104210421.m1649041804180418(dSAKeyParameters.getParameters().getQ());
        this.f2274042104210421.m1649041804180418(dSAKeyParameters.getParameters().getG());
    }

    @Override // p000.InterfaceC0401
    /* JADX INFO: renamed from: ИИ04180418И04180418 */
    public short mo14450418041804180418(byte[] bArr, short s) {
        return this.f2274042104210421.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0401
    /* JADX INFO: renamed from: ИИ0418И041804180418 */
    public short mo14460418041804180418(byte[] bArr, short s) {
        return this.f227104210421042104210421.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0401
    /* JADX INFO: renamed from: ИИИ0418041804180418 */
    public void mo14470418041804180418(byte[] bArr, short s, short s2) throws C0417 {
        this.f2274042104210421.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: ИИИ0418И04180418 */
    public void mo1385041804180418() {
        this.f22730421042104210421.m1646041804180418();
        this.f227104210421042104210421.m1646041804180418();
        this.f2274042104210421.m1646041804180418();
    }

    @Override // p000.InterfaceC0401
    /* JADX INFO: renamed from: ИИИИ041804180418 */
    public short mo1448041804180418(byte[] bArr, short s) {
        return this.f22730421042104210421.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0401
    /* JADX INFO: renamed from: ф0444ффффф */
    public void mo14490444(byte[] bArr, short s, short s2) throws C0417 {
        this.f227104210421042104210421.m1650041804180418(bArr, s, s2);
    }
}
