package p000;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.paddings.ZeroBytePadding;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.mozilla.javascript.tools.debugger.Dim;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξξξξήξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0414 extends AbstractC0375 {

    /* JADX INFO: renamed from: ѣ0463ѣ0463ѣѣ0463, reason: contains not printable characters */
    public BufferedBlockCipher f1368046304630463;

    /* JADX INFO: renamed from: ѣѣ04630463ѣѣ0463, reason: contains not printable characters */
    public boolean f1369046304630463;

    /* JADX INFO: renamed from: ѣѣѣ0463ѣѣ0463, reason: contains not printable characters */
    public byte f137004630463;

    public C0414(byte b) {
        this.f137004630463 = b;
    }

    /* JADX INFO: renamed from: фф04440444044404440444, reason: contains not printable characters */
    private void m150904440444044404440444(InterfaceC0413 interfaceC0413) {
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
        byte b = this.f137004630463;
        if (b == 13) {
            this.f1368046304630463 = new BufferedBlockCipher(new CBCBlockCipher(c0382.m1392040D()));
            return;
        }
        if (b != 14) {
            switch (b) {
                case 1:
                    this.f1368046304630463 = new BufferedBlockCipher(new CBCBlockCipher(c0382.m1392040D()));
                    break;
                case 2:
                    this.f1368046304630463 = new PaddedBufferedBlockCipher(new CBCBlockCipher(c0382.m1392040D()), new ZeroBytePadding());
                    break;
                case 3:
                    this.f1368046304630463 = new PaddedBufferedBlockCipher(new CBCBlockCipher(c0382.m1392040D()), new ISO7816d4Padding());
                    break;
                case Dim.BREAK /* 4 */:
                    this.f1368046304630463 = new PaddedBufferedBlockCipher(new CBCBlockCipher(c0382.m1392040D()), new PKCS7Padding());
                    break;
                case Dim.EXIT /* 5 */:
                    this.f1368046304630463 = new BufferedBlockCipher(c0382.m1392040D());
                    break;
                case 6:
                    this.f1368046304630463 = new PaddedBufferedBlockCipher(c0382.m1392040D(), new ZeroBytePadding());
                    break;
                case 7:
                    this.f1368046304630463 = new PaddedBufferedBlockCipher(c0382.m1392040D(), new ISO7816d4Padding());
                    break;
                case 8:
                    this.f1368046304630463 = new PaddedBufferedBlockCipher(c0382.m1392040D(), new PKCS7Padding());
                    break;
            }
            return;
        }
        this.f1368046304630463 = new BufferedBlockCipher(c0382.m1392040D());
        C0417.m1513040F040F040F040F((short) 3);
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: И041804180418И0418И */
    public void mo13610418041804180418(InterfaceC0413 interfaceC0413, byte b, byte[] bArr, short s, short s2) throws C0417 {
        switch (this.f137004630463) {
            case 1:
            case 2:
            case 3:
            case Dim.BREAK /* 4 */:
                if (s2 != 8) {
                }
            case Dim.EXIT /* 5 */:
            case 6:
            case 7:
            case 8:
                C0417.m1513040F040F040F040F((short) 1);
                break;
        }
        m150904440444044404440444(interfaceC0413);
        byte[] bArrM1498040F = C0408.m1498040F(s2, (byte) 1);
        C0372.m1352040F040F040F040F(bArr, s, bArrM1498040F, (short) 0, s2);
        this.f1368046304630463.init(b == 2, new ParametersWithIV(((C0382) interfaceC0413).mo13830418041804180418(), bArrM1498040F));
        this.f1369046304630463 = true;
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: И0418И0418И0418И */
    public byte mo1362041804180418() {
        return this.f137004630463;
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: ИИ04180418И0418И */
    public void mo1363041804180418(InterfaceC0413 interfaceC0413, byte b) throws C0417 {
        m150904440444044404440444(interfaceC0413);
        this.f1368046304630463.init(b == 2, ((C0382) interfaceC0413).mo13830418041804180418());
        this.f1369046304630463 = true;
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: ИИИ0418И0418И */
    public short mo136404180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) throws C0417 {
        if (!this.f1369046304630463) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        short sProcessBytes = (short) this.f1368046304630463.processBytes(bArr, s, s2, bArr2, s3);
        try {
            return (short) (this.f1368046304630463.doFinal(bArr2, s3 + sProcessBytes) + sProcessBytes);
        } catch (Exception unused) {
            C0417.m1513040F040F040F040F((short) 5);
            return (short) -1;
        }
    }

    @Override // p000.AbstractC0375
    /* JADX INFO: renamed from: ИИИИ04180418И */
    public short mo136504180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) throws C0417 {
        if (!this.f1369046304630463) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        return (short) this.f1368046304630463.processBytes(bArr, s, s2, bArr2, s3);
    }
}
