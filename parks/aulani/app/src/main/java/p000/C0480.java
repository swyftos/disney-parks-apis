package p000;

import java.lang.reflect.Field;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.digests.MD5Digest;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.engines.RSAEngine;
import org.bouncycastle.crypto.signers.DSADigestSigner;
import org.bouncycastle.crypto.signers.ECDSASigner;
import org.bouncycastle.crypto.signers.ISO9796d2Signer;
import org.bouncycastle.crypto.signers.RSADigestSigner;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕϕψψϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0480 extends AbstractC0407 {

    /* JADX INFO: renamed from: С04210421С0421С0421, reason: contains not printable characters */
    public boolean f22470421042104210421;

    /* JADX INFO: renamed from: С0421С04210421С0421, reason: contains not printable characters */
    public byte[] f22480421042104210421;

    /* JADX INFO: renamed from: С0421СС0421С0421, reason: contains not printable characters */
    public InterfaceC0413 f2249042104210421;

    /* JADX INFO: renamed from: СС0421С0421С0421, reason: contains not printable characters */
    public byte f2250042104210421;

    /* JADX INFO: renamed from: ССС04210421С0421, reason: contains not printable characters */
    public boolean f2251042104210421;

    /* JADX INFO: renamed from: СССС0421С0421, reason: contains not printable characters */
    public Signer f225204210421;

    public C0480(byte b) {
        this.f2250042104210421 = b;
        this.f2251042104210421 = false;
        if (b == -47) {
            this.f225204210421 = new ISO9796d2Signer(new RSAEngine(), new SHA1Digest());
            this.f2251042104210421 = true;
            return;
        }
        if (b == 17) {
            this.f225204210421 = new DSADigestSigner(new ECDSASigner(), new SHA1Digest());
            return;
        }
        if (b == 24) {
            this.f225204210421 = new DSADigestSigner(new ECDSASigner(), new SHA256Digest());
            return;
        }
        switch (b) {
            case 9:
                this.f225204210421 = new ISO9796d2Signer(new RSAEngine(), new SHA1Digest());
                break;
            case 10:
                this.f225204210421 = new RSADigestSigner(new SHA1Digest());
                break;
            case 11:
                this.f225204210421 = new RSADigestSigner(new MD5Digest());
                break;
            case 12:
                this.f225204210421 = new ISO9796d2Signer(new RSAEngine(), new RIPEMD160Digest());
                break;
            case 13:
                this.f225204210421 = new RSADigestSigner(new RIPEMD160Digest());
                break;
            default:
                C0417.m1513040F040F040F040F((short) 3);
                break;
        }
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: И04180418041804180418И */
    public short mo143604180418041804180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) throws C0417 {
        if (this.f2251042104210421) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        if (!this.f22470421042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        this.f225204210421.update(bArr, s, s2);
        try {
            try {
                byte[] bArrGenerateSignature = this.f225204210421.generateSignature();
                C0372.m1352040F040F040F040F(bArrGenerateSignature, (short) 0, bArr2, s3, (short) bArrGenerateSignature.length);
                short length = (short) bArrGenerateSignature.length;
                this.f225204210421.reset();
                return length;
            } catch (CryptoException unused) {
                C0417.m1513040F040F040F040F((short) 5);
                this.f225204210421.reset();
                return (short) -1;
            } catch (DataLengthException unused2) {
                C0417.m1513040F040F040F040F((short) 1);
                this.f225204210421.reset();
                return (short) -1;
            }
        } catch (Throwable th) {
            this.f225204210421.reset();
            throw th;
        }
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: И04180418И04180418И */
    public short mo14370418041804180418() throws C0417 {
        int iMo15080444;
        if (!this.f22470421042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        if (!this.f2249042104210421.mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        byte b = this.f2250042104210421;
        if (b == 17 || b == 24) {
            iMo15080444 = ((this.f2249042104210421.mo15080444() * 2) >> 3) + 8;
        } else {
            switch (b) {
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    iMo15080444 = this.f2249042104210421.mo15080444() >> 3;
                    break;
                default:
                    return (short) 0;
            }
        }
        return (short) iMo15080444;
    }

    /* JADX INFO: renamed from: И04180418ИИИ0418, reason: contains not printable characters */
    public boolean m1851041804180418(byte[] bArr, short s, short s2) throws C0417 {
        if (!this.f2251042104210421) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        if (this.f22480421042104210421 == null) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        if (!this.f22470421042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        this.f225204210421.update(bArr, s, s2);
        boolean zVerifySignature = this.f225204210421.verifySignature(this.f22480421042104210421);
        this.f225204210421.reset();
        return zVerifySignature;
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: И0418И041804180418И */
    public void mo14380418041804180418(InterfaceC0413 interfaceC0413, byte b, byte[] bArr, short s, short s2) throws C0417 {
        C0417.m1513040F040F040F040F((short) 1);
    }

    /* JADX INFO: renamed from: И0418ИИ04180418И, reason: contains not printable characters */
    public short m1852041804180418(byte[] bArr, short s, short s2) throws C0417 {
        if (!this.f2251042104210421) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        if (!this.f22470421042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        byte[] bArrM1498040F = C0408.m1498040F(s2, (byte) 1);
        this.f22480421042104210421 = bArrM1498040F;
        C0372.m1352040F040F040F040F(bArr, s, bArrM1498040F, (short) 0, s2);
        try {
            this.f225204210421.updateWithRecoveredMessage(this.f22480421042104210421);
            return (short) this.f225204210421.getRecoveredMessage().length;
        } catch (Exception unused) {
            C0417.m1513040F040F040F040F((short) 1);
            return (short) -1;
        }
    }

    /* JADX INFO: renamed from: И0418ИИИИ0418, reason: contains not printable characters */
    public short m185304180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) throws C0417 {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /* JADX INFO: renamed from: ИИ0418041804180418И, reason: contains not printable characters */
    public void m18540418041804180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3, short s4) throws C0417 {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: ИИ0418И04180418И */
    public byte mo1439041804180418() {
        return this.f2250042104210421;
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: ИИ0418ИИИ0418 */
    public void mo144004180418(byte[] bArr, short s, short s2) throws C0417 {
        if (!this.f22470421042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        this.f225204210421.update(bArr, s, s2);
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: ИИИ041804180418И */
    public void mo1441041804180418(InterfaceC0413 interfaceC0413, byte b) throws C0417 {
        if (interfaceC0413 == null) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!interfaceC0413.mo138204180418041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        if (!(interfaceC0413 instanceof InterfaceC0402)) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        this.f225204210421.init(b == 1, ((InterfaceC0402) interfaceC0413).mo13830418041804180418());
        this.f2249042104210421 = interfaceC0413;
        this.f22470421042104210421 = true;
    }

    @Override // p000.AbstractC0407
    /* JADX INFO: renamed from: ИИИ0418ИИ0418 */
    public boolean mo144204180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3, short s4) throws C0417 {
        if (this.f2251042104210421) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        if (!this.f22470421042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        this.f225204210421.update(bArr, s, s2);
        byte[] bArr3 = new byte[s4];
        C0372.m1352040F040F040F040F(bArr2, s3, bArr3, (short) 0, s4);
        boolean zVerifySignature = this.f225204210421.verifySignature(bArr3);
        this.f225204210421.reset();
        return zVerifySignature;
    }

    /* JADX INFO: renamed from: ИИИИИИ0418, reason: contains not printable characters */
    public short m18550418(byte[] bArr, short s, short s2, byte[] bArr2, short s3, short[] sArr, short s4) throws C0417 {
        if (!this.f2251042104210421) {
            C0417.m1513040F040F040F040F((short) 5);
        }
        if (!this.f22470421042104210421) {
            C0417.m1513040F040F040F040F((short) 4);
        }
        this.f225204210421.update(bArr, s, s2);
        try {
            try {
                byte[] bArrGenerateSignature = this.f225204210421.generateSignature();
                C0372.m1352040F040F040F040F(bArrGenerateSignature, (short) 0, bArr2, s3, (short) bArrGenerateSignature.length);
                short sMo15080444 = this.f2249042104210421.mo15080444();
                Field declaredField = this.f225204210421.getClass().getDeclaredField("messageLength");
                declaredField.setAccessible(true);
                int i = declaredField.getInt(this.f225204210421);
                int i2 = (((i + 20) * 8) + 20) - sMo15080444;
                if (i2 > 0) {
                    i -= (i2 + 7) / 8;
                }
                sArr[s4] = (short) i;
                short length = (short) bArrGenerateSignature.length;
                this.f225204210421.reset();
                return length;
            } catch (CryptoException | Exception unused) {
                C0417.m1513040F040F040F040F((short) 5);
                this.f225204210421.reset();
                return (short) -1;
            } catch (DataLengthException unused2) {
                C0417.m1513040F040F040F040F((short) 1);
                this.f225204210421.reset();
                return (short) -1;
            }
        } catch (Throwable th) {
            this.f225204210421.reset();
            throw th;
        }
    }
}
