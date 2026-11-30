package p000;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕϕψϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0484 extends AbstractC0460 implements InterfaceC0393 {

    /* JADX INFO: renamed from: ѣѣѣѣ0463ѣѣ, reason: contains not printable characters */
    public C0450 f22680463;

    public C0484(byte b, short s) {
        super(b, s);
        this.f22680463 = new C0450();
    }

    public C0484(ECPrivateKeyParameters eCPrivateKeyParameters) {
        super(eCPrivateKeyParameters);
        this.f22680463 = new C0450();
        mo138404180418041804180418(eCPrivateKeyParameters);
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: И04180418И041804180418 */
    public boolean mo138204180418041804180418() {
        return m17030444044404440444() && this.f22680463.m1647041804180418();
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: И0418ИИ041804180418 */
    public CipherParameters mo13830418041804180418() {
        if (!mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        return new ECPrivateKeyParameters(this.f22680463.m1648041804180418(), m170404440444());
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: ИИ04180418041804180418 */
    public void mo138404180418041804180418(CipherParameters cipherParameters) {
        this.f22680463.m1649041804180418(((ECPrivateKeyParameters) cipherParameters).getD());
    }

    @Override // p000.AbstractC0460, p000.InterfaceC0413
    /* JADX INFO: renamed from: ИИИ0418И04180418 */
    public void mo1385041804180418() {
        super.mo1385041804180418();
        this.f22680463.m1646041804180418();
    }

    @Override // p000.InterfaceC0393
    /* JADX INFO: renamed from: ф0444фф04440444ф */
    public short mo1426044404440444(byte[] bArr, short s) throws C0417 {
        return this.f22680463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0393
    /* JADX INFO: renamed from: фф0444ф04440444ф */
    public void mo1427044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f22680463.m1650041804180418(bArr, s, s2);
    }
}
