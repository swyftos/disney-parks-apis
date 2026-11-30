package p000;

import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.internal.util.ArrayUtils;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕψψϕψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0472 implements InterfaceC0458 {

    /* JADX INFO: renamed from: Ѹ04780478ѸѸ0478Ѹ, reason: contains not printable characters */
    private final SymmetricKey f2211047804780478;

    /* JADX INFO: renamed from: Ѹ0478Ѹ0478Ѹ0478Ѹ, reason: contains not printable characters */
    private final boolean f2212047804780478;

    /* JADX INFO: renamed from: ѸѸ04780478Ѹ0478Ѹ, reason: contains not printable characters */
    private final byte[] f2213047804780478;

    /* JADX INFO: renamed from: ѸѸѸ0478Ѹ0478Ѹ, reason: contains not printable characters */
    private final SymmetricKey f221404780478;

    public AbstractC0472(SymmetricKey symmetricKey, SymmetricKey symmetricKey2, boolean z, byte[] bArr) {
        this.f2211047804780478 = symmetricKey;
        this.f221404780478 = symmetricKey2;
        this.f2212047804780478 = z;
        this.f2213047804780478 = ArrayUtils.copy(bArr);
    }

    /* JADX INFO: renamed from: о043E043E043Eо043Eо, reason: contains not printable characters */
    public byte[] m1827043E043E043E043E(byte[] bArr) {
        return this.f221404780478.cmac(bArr);
    }

    /* JADX INFO: renamed from: о043E043Eо043E043Eо, reason: contains not printable characters */
    public SymmetricKey m1828043E043E043E043E() {
        return this.f221404780478;
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: о043Eоо043E043Eо */
    public byte[] mo1685043E043E043E(byte[] bArr) {
        return this.f2211047804780478.encrypt(bArr, this.f2213047804780478, this.f2212047804780478);
    }

    /* JADX INFO: renamed from: оо043Eо043E043Eо, reason: contains not printable characters */
    public SymmetricKey m1829043E043E043E() {
        return this.f2211047804780478;
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: оооо043E043Eо */
    public byte[] mo1690043E043E(byte[] bArr) {
        return this.f2211047804780478.decrypt(bArr, this.f2213047804780478, this.f2212047804780478);
    }
}
