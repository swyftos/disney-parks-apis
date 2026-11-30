package p000;

import java.security.SecureRandom;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.params.KeyParameter;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήξξήξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0382 extends AbstractC0468 implements InterfaceC0385, InterfaceC0388 {

    /* JADX INFO: renamed from: ѣ046304630463ѣѣ0463, reason: contains not printable characters */
    public C0450 f11630463046304630463;

    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public C0382(byte b, short s) {
        C0450 c0450;
        this.f21960463046304630463 = s;
        this.f21970463 = b;
        if (b == 1) {
            c0450 = new C0450((byte) 1);
        } else if (b == 2) {
            c0450 = new C0450((byte) 2);
        } else {
            if (b != 3) {
                switch (b) {
                    case 13:
                        c0450 = new C0450((byte) 1);
                        break;
                    case 14:
                        c0450 = new C0450((byte) 2);
                        break;
                    case 15:
                        break;
                    default:
                        return;
                }
            }
            c0450 = new C0450((byte) 0);
        }
        this.f11630463046304630463 = c0450;
    }

    @Override // p000.InterfaceC0385, p000.InterfaceC0388
    /* JADX INFO: renamed from: Ѝ040D040DЍЍЍЍ, reason: contains not printable characters */
    public void mo1391040D040D(byte[] bArr, short s) throws C0417, ArrayIndexOutOfBoundsException, NullPointerException {
        this.f11630463046304630463.m1650041804180418(bArr, s, (short) (this.f21960463046304630463 / 8));
    }

    /* JADX INFO: renamed from: Ѝ040DЍЍЍЍЍ, reason: contains not printable characters */
    public BlockCipher m1392040D() throws C0417 {
        if (!this.f11630463046304630463.m1647041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        byte b = this.f21970463;
        if (b == 1 || b == 2 || b == 3) {
            DESEngine dESEngine = this.f21960463046304630463 == 64 ? new DESEngine() : null;
            short s = this.f21960463046304630463;
            return (s == 128 || s == 192) ? new DESedeEngine() : dESEngine;
        }
        switch (b) {
            case 13:
            case 14:
            case 15:
                return new AESEngine();
            default:
                return null;
        }
    }

    @Override // p000.InterfaceC0385, p000.InterfaceC0388
    /* JADX INFO: renamed from: ЍЍ040DЍЍЍЍ, reason: contains not printable characters */
    public byte mo1393040D(byte[] bArr, short s) {
        return (byte) this.f11630463046304630463.m165104180418(bArr, s);
    }

    /* JADX INFO: renamed from: ЍЍЍ040DЍЍЍ, reason: contains not printable characters */
    public void m1394040D(byte[] bArr, short s, short s2) throws C0417, ArrayIndexOutOfBoundsException, NullPointerException {
        this.f11630463046304630463.m1650041804180418(bArr, s, s2);
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: И041804180418И04180418, reason: contains not printable characters */
    public KeyGenerationParameters mo139504180418041804180418(SecureRandom secureRandom) {
        return null;
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: И04180418И041804180418 */
    public boolean mo138204180418041804180418() {
        return this.f11630463046304630463.m1647041804180418();
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: И0418ИИ041804180418 */
    public CipherParameters mo13830418041804180418() throws C0417 {
        if (!this.f11630463046304630463.m1647041804180418()) {
            C0417.m1513040F040F040F040F((short) 2);
        }
        return new KeyParameter(this.f11630463046304630463.m16440418041804180418((byte) 1));
    }

    @Override // p000.InterfaceC0402
    /* JADX INFO: renamed from: ИИ04180418041804180418 */
    public void mo138404180418041804180418(CipherParameters cipherParameters) {
        this.f11630463046304630463.m16450418041804180418(((KeyParameter) cipherParameters).getKey());
    }

    @Override // p000.InterfaceC0413
    /* JADX INFO: renamed from: ИИИ0418И04180418 */
    public void mo1385041804180418() {
        this.f11630463046304630463.m1646041804180418();
    }
}
