package p000;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕψψϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0474 extends C0486 implements InterfaceC0409 {

    /* JADX INFO: renamed from: С04210421С042104210421, reason: contains not printable characters */
    public C0450 f221604210421042104210421;

    public C0474(DSAPublicKeyParameters dSAPublicKeyParameters) {
        super(dSAPublicKeyParameters);
        this.f221604210421042104210421 = new C0450();
        mo138404180418041804180418(dSAPublicKeyParameters);
    }

    public C0474(short s) {
        super((byte) 7, s);
        this.f221604210421042104210421 = new C0450();
    }

    @Override // p000.C0486, p000.InterfaceC0413
    /* JADX INFO: renamed from: И04180418И041804180418 */
    public boolean mo138204180418041804180418() {
        return super.mo138204180418041804180418() && this.f221604210421042104210421.m1647041804180418();
    }

    @Override // p000.C0486, p000.InterfaceC0402
    /* JADX INFO: renamed from: И0418ИИ041804180418 */
    public CipherParameters mo13830418041804180418() {
        if (!mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        return new DSAPublicKeyParameters(this.f221604210421042104210421.m1648041804180418(), super.mo13830418041804180418().getParameters());
    }

    @Override // p000.C0486, p000.InterfaceC0402
    /* JADX INFO: renamed from: ИИ04180418041804180418 */
    public void mo138404180418041804180418(CipherParameters cipherParameters) {
        this.f221604210421042104210421.m1649041804180418(((DSAPublicKeyParameters) cipherParameters).getY());
    }

    @Override // p000.C0486, p000.InterfaceC0413
    /* JADX INFO: renamed from: ИИИ0418И04180418 */
    public void mo1385041804180418() {
        super.mo1385041804180418();
        this.f221604210421042104210421.m1646041804180418();
    }

    @Override // p000.InterfaceC0409
    /* JADX INFO: renamed from: ф0444ф0444ффф */
    public void mo150104440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f221604210421042104210421.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0409
    /* JADX INFO: renamed from: ффф0444ффф */
    public short mo15020444(byte[] bArr, short s) {
        return this.f221604210421042104210421.m165104180418(bArr, s);
    }
}
