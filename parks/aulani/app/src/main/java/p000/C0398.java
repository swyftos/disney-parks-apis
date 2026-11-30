package p000;

import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.ZeroBytePadding;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.mozilla.javascript.tools.debugger.Dim;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξξήξήξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0398 extends AbstractC0407 {

    /* JADX INFO: renamed from: ѣ04630463ѣ0463ѣ0463, reason: contains not printable characters */
    public BlockCipherPadding f12380463046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣ0463ѣ0463, reason: contains not printable characters */
    public byte f1239046304630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣ0463ѣ0463, reason: contains not printable characters */
    public boolean f1240046304630463;

    /* JADX INFO: renamed from: ѣѣѣ04630463ѣ0463, reason: contains not printable characters */
    public short f1241046304630463;

    /* JADX INFO: renamed from: ѣѣѣѣ0463ѣ0463, reason: contains not printable characters */
    public Mac f124204630463;

    public C0398(byte b) {
        this.f1239046304630463 = b;
        if (b == 18) {
            this.f1241046304630463 = (short) 128;
            this.f12380463046304630463 = null;
            return;
        }
        switch (b) {
            case 1:
                this.f1241046304630463 = (short) 32;
                this.f12380463046304630463 = null;
                break;
            case 2:
                this.f1241046304630463 = (short) 64;
                this.f12380463046304630463 = null;
                break;
            case 3:
                this.f1241046304630463 = (short) 32;
                this.f12380463046304630463 = new ZeroBytePadding();
                break;
            case Dim.BREAK /* 4 */:
                this.f1241046304630463 = (short) 64;
                this.f12380463046304630463 = new ZeroBytePadding();
                break;
            case Dim.EXIT /* 5 */:
                this.f1241046304630463 = (short) 32;
                this.f12380463046304630463 = new ISO7816d4Padding();
                break;
            case 6:
                this.f1241046304630463 = (short) 64;
                this.f12380463046304630463 = new ISO7816d4Padding();
                break;
            case 7:
                this.f1241046304630463 = (short) 32;
                this.f12380463046304630463 = new PKCS7Padding();
                break;
            case 8:
                this.f1241046304630463 = (short) 64;
                this.f12380463046304630463 = new PKCS7Padding();
                break;
            default:
                C0417.m1513040F040F040F040F((short) 3);
                break;
        }
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: И04180418041804180418И, reason: contains not printable characters */
    public short mo143604180418041804180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) throws C0417 {
        if (!this.f1240046304630463) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        byte b = this.f1239046304630463;
        if ((b == 2 || b == 1) && s2 % 8 != 0) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        this.f124204630463.update(bArr, s, s2);
        short sDoFinal = (short) this.f124204630463.doFinal(bArr2, s3);
        this.f124204630463.reset();
        return sDoFinal;
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: И04180418И04180418И, reason: contains not printable characters */
    public short mo14370418041804180418() throws C0417 {
        if (!this.f1240046304630463) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        return (short) this.f124204630463.getMacSize();
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: И0418И041804180418И, reason: contains not printable characters */
    public void mo14380418041804180418(InterfaceC0413 interfaceC0413, byte b, byte[] bArr, short s, short s2) throws C0417 {
        if (interfaceC0413 == null) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!interfaceC0413.mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!(interfaceC0413 instanceof C0382)) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        if (s2 != 8) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        C0382 c0382 = (C0382) interfaceC0413;
        CBCBlockCipherMac cBCBlockCipherMac = new CBCBlockCipherMac(c0382.m1392040D(), this.f1241046304630463, this.f12380463046304630463);
        this.f124204630463 = cBCBlockCipherMac;
        cBCBlockCipherMac.init(new ParametersWithIV(c0382.mo13830418041804180418(), bArr, s, s2));
        this.f1240046304630463 = true;
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: ИИ0418И04180418И, reason: contains not printable characters */
    public byte mo1439041804180418() {
        return this.f1239046304630463;
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: ИИ0418ИИИ0418, reason: contains not printable characters */
    public void mo144004180418(byte[] bArr, short s, short s2) throws C0417 {
        if (!this.f1240046304630463) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        this.f124204630463.update(bArr, s, s2);
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: ИИИ041804180418И, reason: contains not printable characters */
    public void mo1441041804180418(InterfaceC0413 interfaceC0413, byte b) throws C0417 {
        if (interfaceC0413 == null) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!interfaceC0413.mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!(interfaceC0413 instanceof C0382)) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        C0382 c0382 = (C0382) interfaceC0413;
        CBCBlockCipherMac cBCBlockCipherMac = new CBCBlockCipherMac(c0382.m1392040D(), this.f1241046304630463, this.f12380463046304630463);
        this.f124204630463 = cBCBlockCipherMac;
        cBCBlockCipherMac.init(c0382.mo13830418041804180418());
        this.f1240046304630463 = true;
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: ИИИ0418ИИ0418, reason: contains not printable characters */
    public boolean mo144204180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3, short s4) throws C0417 {
        if (!this.f1240046304630463) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        byte b = this.f1239046304630463;
        if ((b == 2 || b == 1) && s2 % 8 != 0) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        this.f124204630463.update(bArr, s, s2);
        byte[] bArrM1498040F = C0408.m1498040F((short) (this.f1241046304630463 / 8), (byte) 1);
        this.f124204630463.doFinal(bArrM1498040F, 0);
        this.f124204630463.reset();
        return C0372.m1354040F040F040F(bArrM1498040F, (short) 0, bArr2, s3, (short) bArrM1498040F.length) == 0;
    }
}
