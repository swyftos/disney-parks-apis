package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.AsynchronousUninstallParameters;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementListener;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.util.SeosConstants;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόόϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0505 implements SecureElementConnection {

    /* JADX INFO: renamed from: Љ04090409Љ0409Љ0409, reason: contains not printable characters */
    public static int f23420409040904090409 = 0;

    /* JADX INFO: renamed from: Љ0409Љ04090409Љ0409, reason: contains not printable characters */
    public static int f23430409040904090409 = 2;

    /* JADX INFO: renamed from: ЉЉ0409Љ0409Љ0409, reason: contains not printable characters */
    public static int f2344040904090409 = 13;

    /* JADX INFO: renamed from: ЉЉЉ04090409Љ0409, reason: contains not printable characters */
    public static int f2345040904090409 = 1;

    /* JADX INFO: renamed from: О041EООО041EО, reason: contains not printable characters */
    private static final Logger f2346041E041E;

    /* JADX INFO: renamed from: О041E041E041EО041EО, reason: contains not printable characters */
    private C0466 f2347041E041E041E041E;

    /* JADX INFO: renamed from: О041E041EОО041EО, reason: contains not printable characters */
    private final Set<SecureElementListener> f2348041E041E041E = new HashSet();

    /* JADX INFO: renamed from: О041EО041EО041EО, reason: contains not printable characters */
    private ApduResult f2349041E041E041E;

    /* JADX INFO: renamed from: ОО041E041EО041EО, reason: contains not printable characters */
    private boolean f2350041E041E041E;

    /* JADX INFO: renamed from: ОО041EОО041EО, reason: contains not printable characters */
    private final C0490 f2351041E041E;

    /* JADX INFO: renamed from: ООО041EО041EО, reason: contains not printable characters */
    private final InterfaceC0503 f2352041E041E;

    static {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0505.class);
        int i = f2344040904090409;
        if (((f2345040904090409 + i) * i) % f23430409040904090409 != f23420409040904090409) {
            f2344040904090409 = m19230409040904090409();
            f23420409040904090409 = m19230409040904090409();
        }
        f2346041E041E = logger;
    }

    public C0505(C0490 c0490, InterfaceC0503 interfaceC0503) {
        this.f2351041E041E = c0490;
        this.f2352041E041E = interfaceC0503;
    }

    /* JADX INFO: renamed from: Љ04090409ЉЉ04090409, reason: contains not printable characters */
    public static int m19210409040904090409() {
        return 1;
    }

    /* JADX INFO: renamed from: Љ0409ЉЉЉ04090409, reason: contains not printable characters */
    public static int m1922040904090409() {
        return 0;
    }

    /* JADX INFO: renamed from: ЉЉ040904090409Љ0409, reason: contains not printable characters */
    public static int m19230409040904090409() {
        return 33;
    }

    /* JADX INFO: renamed from: ЉЉ0409ЉЉ04090409, reason: contains not printable characters */
    public static int m1924040904090409() {
        return 2;
    }

    /* JADX INFO: renamed from: з043704370437з04370437, reason: contains not printable characters */
    private void m192504370437043704370437() {
        if (((m19230409040904090409() + f2345040904090409) * m19230409040904090409()) % f23430409040904090409 != m1922040904090409()) {
            f2344040904090409 = m19230409040904090409();
            f23420409040904090409 = 40;
        }
        this.f2352041E041E.mo191904680468();
        m19270437043704370437();
    }

    /* JADX INFO: renamed from: з0437з0437з04370437, reason: contains not printable characters */
    private void m19260437043704370437() {
        if (this.f2351041E041E.m1889043704370437()) {
            return;
        }
        this.f2351041E041E.m1886043704370437(C0545.m212604710471(), this.f2352041E041E.mo1917046804680468());
        this.f2347041E041E041E041E = this.f2351041E041E.m189004370437();
    }

    /* JADX INFO: renamed from: з0437зз043704370437, reason: contains not printable characters */
    private void m19270437043704370437() {
        Iterator<SecureElementListener> it = this.f2348041E041E041E.iterator();
        while (it.hasNext()) {
            int i = f2344040904090409;
            if (((f2345040904090409 + i) * i) % m1924040904090409() != f23420409040904090409) {
                f2344040904090409 = m19230409040904090409();
                f23420409040904090409 = 12;
            }
            it.next().onSecureElementChange();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: зз0437з043704370437, reason: contains not printable characters */
    private void m19280437043704370437() throws ApiException {
        if (!isConnectionOpen()) {
            throw new ApiException(InternalErrorCode.API_SESSION_CLOSED);
        }
    }

    /* JADX INFO: renamed from: ззз0437з04370437, reason: contains not printable characters */
    private byte[][] m1929043704370437() {
        if (this.f2352041E041E == null) {
            return null;
        }
        int iMo1746040E040E040E = this.f2347041E041E041E041E.mo1746040E040E040E();
        byte[][] bArr = new byte[iMo1746040E040E040E][];
        byte[] bArr2 = new byte[512];
        bArr[0] = bArr2;
        this.f2347041E041E041E041E.m1767043E043E043E043E043E((short) 0, (short) 0, bArr2);
        int i = 1;
        while (true) {
            int i2 = f2344040904090409;
            if (((f2345040904090409 + i2) * i2) % f23430409040904090409 != f23420409040904090409) {
                f2344040904090409 = 9;
                f23420409040904090409 = m19230409040904090409();
            }
            if (i >= iMo1746040E040E040E) {
                return bArr;
            }
            byte[] bArr3 = new byte[32767];
            bArr[i] = bArr3;
            this.f2347041E041E041E041E.m1767043E043E043E043E043E((short) i, (short) 0, bArr3);
            i++;
        }
    }

    /* JADX INFO: renamed from: зззз043704370437, reason: contains not printable characters */
    private void m1930043704370437(boolean z) {
        if (!z) {
            return;
        }
        m19270437043704370437();
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f2344040904090409 = 55;
                while (true) {
                    try {
                        int[] iArr2 = new int[-1];
                    } catch (Exception unused2) {
                        f2344040904090409 = 33;
                        return;
                    }
                }
            }
        }
    }

    public void close() {
        boolean zMo1918046804680468;
        synchronized (this) {
            if (!isConnectionOpen()) {
                throw new IllegalStateException(C0441.m1557040F040F040F040F("&QSRLI]QZX\rUb\u000eR\\eWVXp\u0016\\djmb` ", (char) (C0419.m1520046D046D046D() ^ 402053434), (char) (C0418.m1516046D046D046D() ^ 1672317493), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
            }
            this.f2351041E041E.m1887043704370437();
            this.f2350041E041E041E = false;
            zMo1918046804680468 = this.f2352041E041E.mo1918046804680468(m1929043704370437());
        }
        m1930043704370437(zMo1918046804680468);
    }

    public String getName() {
        char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682928);
        int iM1516046D046D046D = C0418.m1516046D046D046D();
        int i = f2344040904090409;
        if (((f2345040904090409 + i) * i) % f23430409040904090409 != f23420409040904090409) {
            f2344040904090409 = m19230409040904090409();
            f23420409040904090409 = 41;
        }
        return C0441.m1559040F040F040F("5RJY]HZN\nPYbZPdVV", cM1522046D046D, (char) (iM1516046D046D046D ^ 1672317490));
    }

    public boolean isConnectionOpen() {
        int i = f2344040904090409;
        if (((f2345040904090409 + i) * i) % m1924040904090409() != f23420409040904090409) {
            f2344040904090409 = m19230409040904090409();
            f23420409040904090409 = 30;
        }
        return this.f2350041E041E041E;
    }

    public void open() {
        synchronized (this) {
            if (isConnectionOpen()) {
                throw new IllegalStateException(C0441.m1559040F040F040F("'RPOEBRFKIyBKv7AF835In==19/-h", (char) (C0418.m1516046D046D046D() ^ 1672317546), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
            }
            m19260437043704370437();
            this.f2350041E041E041E = true;
        }
    }

    public void registerListener(SecureElementListener secureElementListener) {
        this.f2348041E041E041E.add(secureElementListener);
    }

    public boolean removeVault() {
        m192504370437043704370437();
        if (((f2344040904090409 + m19210409040904090409()) * f2344040904090409) % f23430409040904090409 != m1922040904090409()) {
            f2344040904090409 = 2;
            f23420409040904090409 = 57;
        }
        return true;
    }

    public boolean requiresSelectAid() {
        int i = f2344040904090409;
        if (((f2345040904090409 + i) * i) % m1924040904090409() == f23420409040904090409) {
            return false;
        }
        f2344040904090409 = m19230409040904090409();
        f23420409040904090409 = 39;
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    public ApduResult select(byte[] bArr) throws ApiException, IOException {
        m19280437043704370437();
        int i = f2344040904090409;
        if (((f2345040904090409 + i) * i) % f23430409040904090409 != f23420409040904090409) {
            f2344040904090409 = 58;
            f23420409040904090409 = 34;
        }
        return select(bArr, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    public ApduResult select(byte[] bArr, boolean z) throws ApiException, SecureElementException, IOException {
        int i = f2344040904090409;
        if ((i * (f2345040904090409 + i)) % f23430409040904090409 != 0) {
            f2344040904090409 = m19230409040904090409();
            f23420409040904090409 = 48;
        }
        m19280437043704370437();
        Boolean.valueOf(z);
        this.f2351041E041E.m188304370437043704370437(z ? (byte) -127 : (byte) 0);
        ApduResult apduResultM18850437043704370437 = this.f2351041E041E.m18850437043704370437();
        this.f2349041E041E041E = apduResultM18850437043704370437;
        return apduResultM18850437043704370437;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    public ApduResult send(ApduCommand apduCommand) throws ApiException, SecureElementException, IOException {
        m19280437043704370437();
        if (!apduCommand.isSelectAid()) {
            ApduResult apduResultM18880437043704370437 = this.f2351041E041E.m18880437043704370437(apduCommand);
            f2346041E041E.isDebugEnabled();
            return apduResultM18880437043704370437;
        }
        boolean zEquals = Arrays.equals(SeosConstants.getSeosAppletAid(), apduCommand.getData());
        int i = f2344040904090409;
        if ((i * (f2345040904090409 + i)) % f23430409040904090409 != 0) {
            f2344040904090409 = 45;
            f23420409040904090409 = m19230409040904090409();
        }
        return zEquals ? this.f2349041E041E041E : new ApduResult(StatusWord.FILE_NOT_FOUND.toBytes());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    public SecureElementConnection.UninstallResult uninstall(AsynchronousUninstallParameters asynchronousUninstallParameters) throws SecureElementException {
        try {
            this.f2351041E041E.m18840437043704370437();
            m192504370437043704370437();
            SecureElementConnection.UninstallResult uninstallResult = SecureElementConnection.UninstallResult.OK;
            int i = f2344040904090409;
            if (((f2345040904090409 + i) * i) % f23430409040904090409 != f23420409040904090409) {
                f2344040904090409 = m19230409040904090409();
                f23420409040904090409 = 56;
            }
            return uninstallResult;
        } catch (IOException unused) {
            return SecureElementConnection.UninstallResult.FAILED;
        }
    }

    public void unregisterListener(SecureElementListener secureElementListener) {
        int i = f2344040904090409;
        if (((f2345040904090409 + i) * i) % f23430409040904090409 != f23420409040904090409) {
            f2344040904090409 = m19230409040904090409();
            f23420409040904090409 = m19230409040904090409();
        }
        this.f2348041E041E041E.remove(secureElementListener);
    }

    /* JADX INFO: renamed from: зз04370437з04370437, reason: contains not printable characters */
    public boolean m19310437043704370437() {
        if (((f2344040904090409 + m19210409040904090409()) * f2344040904090409) % f23430409040904090409 != m1922040904090409()) {
            f2344040904090409 = m19230409040904090409();
            f23420409040904090409 = m19230409040904090409();
        }
        return this.f2351041E041E.m1889043704370437();
    }
}
