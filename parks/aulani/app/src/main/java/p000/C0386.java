package p000;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.generators.DSAKeyPairGenerator;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.generators.RSAKeyPairGenerator;
import org.mozilla.javascript.tools.debugger.Dim;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήξξξξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0386 {

    /* JADX INFO: renamed from: ѣ046304630463ѣ0463ѣ, reason: contains not printable characters */
    public KeyGenerationParameters f11650463046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣѣ0463ѣ, reason: contains not printable characters */
    public AsymmetricCipherKeyPairGenerator f1166046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣ0463ѣ0463ѣ, reason: contains not printable characters */
    public InterfaceC0389 f1167046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣѣ0463ѣ, reason: contains not printable characters */
    public byte f116804630463;

    /* JADX INFO: renamed from: ѣѣ04630463ѣ0463ѣ, reason: contains not printable characters */
    public SecureRandom f1169046304630463 = new SecureRandom();

    /* JADX INFO: renamed from: ѣѣ0463ѣѣ0463ѣ, reason: contains not printable characters */
    public short f117004630463;

    /* JADX INFO: renamed from: ѣѣѣ0463ѣ0463ѣ, reason: contains not printable characters */
    public InterfaceC0373 f117104630463;

    public C0386(byte b, short s) throws C0417 {
        this.f116804630463 = b;
        this.f117004630463 = s;
        m140504440444();
    }

    public C0386(InterfaceC0389 interfaceC0389, InterfaceC0373 interfaceC0373) throws C0417 {
        if (interfaceC0389 == null && interfaceC0373 == null) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        if (interfaceC0389 != null && !(interfaceC0389 instanceof InterfaceC0402)) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        this.f1167046304630463 = interfaceC0389;
        if (interfaceC0389 != null) {
            m14030444044404440444(interfaceC0389.mo150704440444());
        }
        if (interfaceC0373 != null && !(interfaceC0373 instanceof InterfaceC0402)) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        this.f117104630463 = interfaceC0373;
        if (interfaceC0373 != null) {
            m14030444044404440444(interfaceC0373.mo150704440444());
        }
    }

    /* JADX INFO: renamed from: ф044404440444фф0444, reason: contains not printable characters */
    private void m14030444044404440444(byte b) {
        byte b2;
        switch (b) {
            case Dim.BREAK /* 4 */:
            case Dim.EXIT /* 5 */:
                b2 = 1;
                break;
            case 6:
                b2 = 2;
                break;
            case 7:
            case 8:
                b2 = 3;
                break;
            case 9:
            case 10:
                b2 = 4;
                break;
            case 11:
            case 12:
                b2 = 5;
                break;
            default:
                return;
        }
        this.f116804630463 = b2;
    }

    /* JADX INFO: renamed from: фф04440444фф0444, reason: contains not printable characters */
    private void m1404044404440444() {
        ECKeyPairGenerator rSAKeyPairGenerator;
        InterfaceC0413 interfaceC0413 = this.f1167046304630463;
        if (interfaceC0413 != null) {
            this.f11650463046304630463 = ((AbstractC0468) interfaceC0413).mo139504180418041804180418(this.f1169046304630463);
        }
        byte b = this.f116804630463;
        if (b == 1 || b == 2) {
            if (this.f11650463046304630463 == null) {
                this.f11650463046304630463 = C0410.m15030444044404440444(this.f117004630463, this.f1169046304630463);
            }
            rSAKeyPairGenerator = new RSAKeyPairGenerator();
        } else {
            if (b != 3) {
                if (b == 4 || b == 5) {
                    if (this.f11650463046304630463 == null) {
                        this.f11650463046304630463 = AbstractC0460.m17020444(b, this.f117004630463, this.f1169046304630463);
                    }
                    rSAKeyPairGenerator = new ECKeyPairGenerator();
                } else {
                    C0417.m1513040F040F040F040F((short) 3);
                }
                this.f1166046304630463.init(this.f11650463046304630463);
            }
            short s = this.f117004630463;
            if (s < 512 || s > 1024 || s % 64 != 0) {
                C0417.m1513040F040F040F040F((short) 1);
            }
            if (this.f11650463046304630463 == null) {
                this.f11650463046304630463 = C0486.m18710418041804180418(this.f117004630463, this.f1169046304630463);
            }
            rSAKeyPairGenerator = new DSAKeyPairGenerator();
        }
        this.f1166046304630463 = rSAKeyPairGenerator;
        this.f1166046304630463.init(this.f11650463046304630463);
    }

    /* JADX INFO: renamed from: фф0444ффф0444, reason: contains not printable characters */
    private void m140504440444() {
        byte b = this.f116804630463;
        byte b2 = 5;
        byte b3 = 4;
        if (b != 1) {
            if (b == 2) {
                b2 = 6;
            } else if (b == 3) {
                b3 = 7;
                b2 = 8;
            } else if (b == 4) {
                b3 = 9;
                b2 = 10;
            } else if (b != 5) {
                C0417.m1513040F040F040F040F((short) 3);
                b2 = 0;
                b3 = 0;
            } else {
                b3 = 11;
                b2 = 12;
            }
        }
        InterfaceC0389 interfaceC0389 = this.f1167046304630463;
        if (interfaceC0389 != null && this.f117004630463 == 0) {
            this.f117004630463 = interfaceC0389.mo15080444();
        }
        if (this.f1167046304630463 == null) {
            this.f1167046304630463 = (InterfaceC0389) C0397.m1435040F040F040F040F040F(b3, this.f117004630463, false);
        }
        if (this.f117104630463 == null) {
            this.f117104630463 = (InterfaceC0373) C0397.m1435040F040F040F040F040F(b2, this.f117004630463, false);
        }
    }

    /* JADX INFO: renamed from: ф04440444ффф0444, reason: contains not printable characters */
    public final void m1406044404440444() throws C0417 {
        m1404044404440444();
        m140504440444();
        AsymmetricCipherKeyPair asymmetricCipherKeyPairGenerateKeyPair = this.f1166046304630463.generateKeyPair();
        ((InterfaceC0402) this.f1167046304630463).mo138404180418041804180418(asymmetricCipherKeyPairGenerateKeyPair.getPublic());
        ((InterfaceC0402) this.f117104630463).mo138404180418041804180418(asymmetricCipherKeyPairGenerateKeyPair.getPrivate());
    }

    /* JADX INFO: renamed from: ф0444ф0444фф0444, reason: contains not printable characters */
    public InterfaceC0389 m1407044404440444() {
        return this.f1167046304630463;
    }

    /* JADX INFO: renamed from: ффф0444фф0444, reason: contains not printable characters */
    public InterfaceC0373 m140804440444() {
        return this.f117104630463;
    }
}
