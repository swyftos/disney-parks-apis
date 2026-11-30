package p000;

import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.util.SeosConstants;
import com.licel.jcardsim.base.AppletFactory;
import java.io.IOException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόόόόϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0490 {

    /* JADX INFO: renamed from: Љ04090409Љ04090409Љ, reason: contains not printable characters */
    public static int f22800409040904090409 = 34;

    /* JADX INFO: renamed from: Љ0409Љ040904090409Љ, reason: contains not printable characters */
    public static int f22810409040904090409 = 1;

    /* JADX INFO: renamed from: ЉЉЉ040904090409Љ, reason: contains not printable characters */
    public static int f2282040904090409 = 0;

    /* JADX INFO: renamed from: ЉЉЉЉЉЉ0409, reason: contains not printable characters */
    public static int f22830409 = 2;

    /* JADX INFO: renamed from: О041E041EО041EОО, reason: contains not printable characters */
    private static final C0366 f2284041E041E041E;

    /* JADX INFO: renamed from: О041EО041E041EОО, reason: contains not printable characters */
    private static final AppletFactory f2285041E041E041E;

    /* JADX INFO: renamed from: ОО041EО041EОО, reason: contains not printable characters */
    private static final C0366 f2286041E041E = new C0366(SeosConstants.getSeosAppletAid(), 0, (byte) SeosConstants.getSeosAppletAid().length);

    /* JADX INFO: renamed from: ООО041E041EОО, reason: contains not printable characters */
    private static final AppletFactory f2287041E041E;

    /* JADX INFO: renamed from: О041E041E041E041EОО, reason: contains not printable characters */
    private final AbstractC0494 f2288041E041E041E041E;

    /* JADX INFO: renamed from: ОО041E041E041EОО, reason: contains not printable characters */
    private final InterfaceC0483 f2289041E041E041E;

    /* JADX INFO: renamed from: ООООО041EО, reason: contains not printable characters */
    private boolean f2290041E;

    static {
        int i = f22800409040904090409;
        if ((i * (f22810409040904090409 + i)) % f22830409 != 0) {
            f22800409040904090409 = m187704090409040904090409();
            f2282040904090409 = 49;
        }
        f2284041E041E041E = new C0366(SeosConstants.getSeosFileSystemAppletAid(), (short) 0, (byte) SeosConstants.getSeosFileSystemAppletAid().length);
        f2287041E041E = new AppletFactory() { // from class: νεββρλνλοϕγώγθθ.όόόόόϕϕ$$ExternalSyntheticLambda0
            public final void install(byte[] bArr, Short sh, Byte b) {
                C0490.m18810437043704370437(bArr, sh, b);
            }
        };
        f2285041E041E041E = new AppletFactory() { // from class: νεββρλνλοϕγώγθθ.όόόόόϕϕ$$ExternalSyntheticLambda1
            public final void install(byte[] bArr, Short sh, Byte b) {
                C0490.m1882043704370437(bArr, sh, b);
            }
        };
    }

    public C0490(InterfaceC0483 interfaceC0483, AbstractC0494 abstractC0494) {
        this.f2289041E041E041E = interfaceC0483;
        this.f2288041E041E041E041E = abstractC0494;
    }

    public C0490(AbstractC0494 abstractC0494) {
        this(new C0443(), abstractC0494);
    }

    /* JADX INFO: renamed from: Љ04090409040904090409Љ, reason: contains not printable characters */
    public static int m187704090409040904090409() {
        return 32;
    }

    /* JADX INFO: renamed from: Љ0409ЉЉЉЉ0409, reason: contains not printable characters */
    public static int m187804090409() {
        return 0;
    }

    /* JADX INFO: renamed from: ЉЉ0409040904090409Љ, reason: contains not printable characters */
    public static int m18790409040904090409() {
        return 2;
    }

    /* JADX INFO: renamed from: ЉЉ0409ЉЉЉ0409, reason: contains not printable characters */
    public static int m188004090409() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: з04370437з0437з0437, reason: contains not printable characters */
    public static /* synthetic */ void m18810437043704370437(byte[] bArr, Short sh, Byte b) {
        C0444.m1605040E040E040E(bArr, sh.shortValue(), b.byteValue());
        int i = f22800409040904090409;
        if ((i * (f22810409040904090409 + i)) % f22830409 != 0) {
            f22800409040904090409 = 31;
            f2282040904090409 = m187704090409040904090409();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ззз04370437з0437, reason: contains not printable characters */
    public static /* synthetic */ void m1882043704370437(byte[] bArr, Short sh, Byte b) {
        int i = f22800409040904090409;
        if (((f22810409040904090409 + i) * i) % m18790409040904090409() != f2282040904090409) {
            f22800409040904090409 = 64;
            f2282040904090409 = m187704090409040904090409();
        }
        C0528.m205204370437(bArr, sh.shortValue(), b.byteValue());
    }

    /* JADX INFO: renamed from: з0437043704370437з0437, reason: contains not printable characters */
    public void m188304370437043704370437(byte b) {
        int i = f22800409040904090409;
        if ((i * (m188004090409() + i)) % f22830409 != 0) {
            f22800409040904090409 = 76;
            f2282040904090409 = 41;
        }
        this.f2289041E041E041E.mo1573045004500450(b);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    /* JADX INFO: renamed from: з043704370437зз0437, reason: contains not printable characters */
    public void m18840437043704370437() throws SecureElementException, IOException {
        if (((m187704090409040904090409() + f22810409040904090409) * m187704090409040904090409()) % f22830409 != f2282040904090409) {
            f22800409040904090409 = 82;
            f2282040904090409 = m187704090409040904090409();
        }
        if (!this.f2290041E) {
            throw new SecureElementException(C0441.m1557040F040F040F040F("Fvwtn~~,{}\u00040z\u0001\u0007\tv\u0003\u0004}}", (char) (C0419.m1520046D046D046D() ^ 402053461), (char) (C0420.m1522046D046D() ^ 831683060), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        }
        m18850437043704370437();
        m18880437043704370437(SeosApduFactory.clearFileSystemCommand());
        m18880437043704370437(SeosApduFactory.initializeFileSystemCommand(C0545.m212604710471().m212704710471()));
        this.f2289041E041E041E.mo156704500450045004500450();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    /* JADX INFO: renamed from: з0437з04370437з0437, reason: contains not printable characters */
    public ApduResult m18850437043704370437() throws SecureElementException {
        if (!this.f2290041E) {
            throw new SecureElementException(C0441.m1559040F040F040F("A!_u\u001dVCNYx\u0006MGH_x\u0010#iL\b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079653)), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        }
        ApduResult apduResult = new ApduResult(this.f2289041E041E041E.mo1571045004500450(f2286041E041E).mo163904500450());
        int i = f22800409040904090409;
        if ((i * (f22810409040904090409 + i)) % f22830409 != 0) {
            f22800409040904090409 = m187704090409040904090409();
            f2282040904090409 = m187704090409040904090409();
        }
        return apduResult;
    }

    /* JADX INFO: renamed from: з0437зз0437з0437, reason: contains not printable characters */
    public void m1886043704370437(C0545 c0545, C0516 c0516) {
        InterfaceC0483 interfaceC0483 = this.f2289041E041E041E;
        int i = f22800409040904090409;
        if (((f22810409040904090409 + i) * i) % f22830409 != m187804090409()) {
            f22800409040904090409 = 36;
            f2282040904090409 = 37;
        }
        interfaceC0483.mo15700450045004500450(f2284041E041E041E, f2285041E041E041E, c0545.m21290471(), (short) 0, (byte) c0545.m21290471().length);
        ((C0528) this.f2289041E041E041E.mo15680450045004500450(this.f2289041E041E041E.mo15720450045004500450(SeosConstants.getSeosFileSystemAppletAid(), (short) 0, (byte) SeosConstants.getSeosFileSystemAppletAid().length))).m20530437(c0516, this.f2288041E041E041E041E);
        byte[] bArrM212804710471 = c0545.m212804710471(c0516.m1991046804680468());
        this.f2289041E041E041E.mo15700450045004500450(f2286041E041E, f2287041E041E, bArrM212804710471, (short) 0, (byte) bArrM212804710471.length);
        this.f2290041E = true;
    }

    /* JADX INFO: renamed from: з0437ззз04370437, reason: contains not printable characters */
    public void m1887043704370437() {
        if (((m187704090409040904090409() + m188004090409()) * m187704090409040904090409()) % f22830409 != f2282040904090409) {
            f22800409040904090409 = 81;
            f2282040904090409 = 8;
        }
        this.f2289041E041E041E.mo156704500450045004500450();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    /* JADX INFO: renamed from: зз043704370437з0437, reason: contains not printable characters */
    public ApduResult m18880437043704370437(ApduCommand apduCommand) throws SecureElementException, IOException {
        if (this.f2290041E) {
            return new ApduResult(this.f2289041E041E041E.mo15690450045004500450(new C0485(apduCommand.toBytes())).mo163904500450());
        }
        SecureElementException secureElementException = new SecureElementException(C0441.m1557040F040F040F040F("\u0012@?:2@>i77;e.266\",+#!", (char) (C0419.m1520046D046D046D() ^ 402053428), (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        int i = f22800409040904090409;
        if (((f22810409040904090409 + i) * i) % f22830409 == f2282040904090409) {
            throw secureElementException;
        }
        f22800409040904090409 = 80;
        f2282040904090409 = m187704090409040904090409();
        throw secureElementException;
    }

    /* JADX INFO: renamed from: зз0437з0437з0437, reason: contains not printable characters */
    public boolean m1889043704370437() {
        return this.f2290041E;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    /* JADX INFO: renamed from: зззз0437з0437, reason: contains not printable characters */
    public C0466 m189004370437() throws SecureElementException {
        if (!this.f2290041E) {
            throw new SecureElementException(C0441.m1559040F040F040F("NCWu\u0019dAXa\u0011\u0016aYj\u0017u()\u0001u0", (char) (C0420.m1522046D046D() ^ 831682873), (char) (C0420.m1522046D046D() ^ 831682824)));
        }
        InterfaceC0483 interfaceC0483 = this.f2289041E041E041E;
        byte[] seosFileSystemAppletAid = SeosConstants.getSeosFileSystemAppletAid();
        byte length = (byte) SeosConstants.getSeosFileSystemAppletAid().length;
        int i = f22800409040904090409;
        if (((f22810409040904090409 + i) * i) % f22830409 != f2282040904090409) {
            f22800409040904090409 = m187704090409040904090409();
            f2282040904090409 = m187704090409040904090409();
        }
        return (C0466) this.f2289041E041E041E.mo15680450045004500450(interfaceC0483.mo15720450045004500450(seosFileSystemAppletAid, (short) 0, length));
    }

    /* JADX INFO: renamed from: ззззз04370437, reason: contains not printable characters */
    public void m189104370437() throws IOException {
        this.f2289041E041E041E.mo156704500450045004500450();
        this.f2289041E041E041E.mo1575045004500450();
        this.f2290041E = false;
    }
}
