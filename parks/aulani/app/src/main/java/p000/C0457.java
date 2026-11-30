package p000;

import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.RSAEngine;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕψψϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0457 extends AbstractC0375 {

    /* JADX INFO: renamed from: С042104210421СС0421, reason: contains not printable characters */
    public short f21060421042104210421;

    /* JADX INFO: renamed from: С04210421ССС0421, reason: contains not printable characters */
    public AsymmetricBlockCipher f2107042104210421;

    /* JADX INFO: renamed from: С0421С0421СС0421, reason: contains not printable characters */
    public boolean f2108042104210421;

    /* JADX INFO: renamed from: СС04210421СС0421, reason: contains not printable characters */
    public byte[] f2109042104210421;

    /* JADX INFO: renamed from: СС0421ССС0421, reason: contains not printable characters */
    public byte f211004210421;

    /* JADX INFO: renamed from: ССС0421СС0421, reason: contains not printable characters */
    public BlockCipherPadding f211104210421;

    public C0457(byte b) {
        this.f211004210421 = b;
        if (b != 12) {
            C0417.m1513040F040F040F040F((short) 3);
        } else {
            this.f2107042104210421 = new RSAEngine();
            this.f211104210421 = null;
        }
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: И041804180418И0418И */
    public void mo13610418041804180418(InterfaceC0413 interfaceC0413, byte b, byte[] bArr, short s, short s2) throws C0417 {
        C0417.m1513040F040F040F040F((short) 1);
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: И0418И0418И0418И */
    public byte mo1362041804180418() {
        return this.f211004210421;
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: ИИ04180418И0418И */
    public void mo1363041804180418(InterfaceC0413 interfaceC0413, byte b) throws C0417 {
        if (interfaceC0413 == null) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!interfaceC0413.mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!(interfaceC0413 instanceof InterfaceC0402)) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        this.f2107042104210421.init(b == 2, ((InterfaceC0402) interfaceC0413).mo13830418041804180418());
        this.f2109042104210421 = C0408.m1498040F((short) this.f2107042104210421.getInputBlockSize(), (byte) 2);
        this.f21060421042104210421 = (short) 0;
        this.f2108042104210421 = true;
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: ИИИ0418И0418И */
    public short mo136404180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) throws C0417 {
        if (!this.f2108042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        if (bArr2.length - s3 < this.f2107042104210421.getOutputBlockSize()) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        mo136504180418(bArr, s, s2, bArr2, s3);
        if (this.f21060421042104210421 < this.f2107042104210421.getInputBlockSize() && this.f211104210421 == null) {
            C0417.m1513040F040F040F040F((short) 5);
        } else if (this.f21060421042104210421 < this.f2107042104210421.getInputBlockSize()) {
            this.f211104210421.addPadding(this.f2109042104210421, this.f21060421042104210421);
        }
        try {
            AsymmetricBlockCipher asymmetricBlockCipher = this.f2107042104210421;
            byte[] bArr3 = this.f2109042104210421;
            byte[] bArrProcessBlock = asymmetricBlockCipher.processBlock(bArr3, 0, (short) bArr3.length);
            return C0372.m1352040F040F040F040F(bArrProcessBlock, (short) 0, bArr2, s3, (short) bArrProcessBlock.length);
        } catch (InvalidCipherTextException unused) {
            C0417.m1513040F040F040F040F((short) 5);
            return (short) -1;
        }
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: ИИИИ04180418И */
    public short mo136504180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) throws C0417 {
        if (!this.f2108042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        if (s2 > this.f2109042104210421.length - this.f21060421042104210421) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        short s4 = this.f21060421042104210421;
        short sM1352040F040F040F040F = (short) (C0372.m1352040F040F040F040F(bArr, s, this.f2109042104210421, s4, s2) + s4);
        this.f21060421042104210421 = sM1352040F040F040F040F;
        return sM1352040F040F040F040F;
    }
}
