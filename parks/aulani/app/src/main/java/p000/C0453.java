package p000;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψψϕϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0453 extends AbstractC0460 implements InterfaceC0361 {

    /* JADX INFO: renamed from: ѣ0463ѣѣ0463ѣѣ, reason: contains not printable characters */
    public C0450 f210104630463;

    public C0453(byte b, short s) {
        super(b, s);
        this.f210104630463 = new C0450();
    }

    public C0453(ECPublicKeyParameters eCPublicKeyParameters) {
        super(eCPublicKeyParameters);
        this.f210104630463 = new C0450();
        mo138404180418041804180418(eCPublicKeyParameters);
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: И04180418И041804180418 */
    public boolean mo138204180418041804180418() {
        return m17030444044404440444() && this.f210104630463.m1647041804180418();
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: И0418ИИ041804180418 */
    public CipherParameters mo13830418041804180418() {
        if (!mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        ECDomainParameters eCDomainParametersM170404440444 = m170404440444();
        return new ECPublicKeyParameters(eCDomainParametersM170404440444.getCurve().decodePoint(this.f210104630463.m16440418041804180418((byte) 1)), eCDomainParametersM170404440444);
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: ИИ04180418041804180418 */
    public void mo138404180418041804180418(CipherParameters cipherParameters) {
        this.f210104630463.m16450418041804180418(((ECPublicKeyParameters) cipherParameters).getQ().getEncoded(false));
    }

    @Override // p000.AbstractC0460, p000.InterfaceC0413
    /* JADX INFO: renamed from: ИИИ0418И04180418 */
    public void mo1385041804180418() {
        super.mo1385041804180418();
        this.f210104630463.m1646041804180418();
    }

    @Override // p000.InterfaceC0361
    /* JADX INFO: renamed from: ф04440444ф04440444ф */
    public short mo13240444044404440444(byte[] bArr, short s) throws C0417 {
        return this.f210104630463.m165104180418(bArr, s);
    }

    @Override // p000.InterfaceC0361
    /* JADX INFO: renamed from: ффф044404440444ф */
    public void mo1325044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f210104630463.m1650041804180418(bArr, s, s2);
    }
}
