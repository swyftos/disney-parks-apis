package p000;

import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0526 extends AbstractC0513 implements InterfaceC0530 {

    /* JADX INFO: renamed from: ОО041E041EО041E041E, reason: contains not printable characters */
    private static final Logger f2464041E041E041E041E = LoggerFactory.getLogger((Class<?>) C0526.class);

    /* JADX INFO: renamed from: ј0458ј0458ј0458ј, reason: contains not printable characters */
    public static int f2465045804580458 = 0;

    /* JADX INFO: renamed from: ј0458јј04580458ј, reason: contains not printable characters */
    public static int f2466045804580458 = 2;

    /* JADX INFO: renamed from: јј04580458ј0458ј, reason: contains not printable characters */
    public static int f2467045804580458 = 1;

    /* JADX INFO: renamed from: јјј0458ј0458ј, reason: contains not printable characters */
    public static int f246804580458 = 79;

    /* JADX INFO: renamed from: О041E041E041EО041E041E, reason: contains not printable characters */
    private final AbstractC0494 f2469041E041E041E041E041E;

    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        throw null;
     */
    static {
        try {
            throw null;
        } catch (Exception unused) {
            int i = 0;
            while (true) {
                try {
                    try {
                        i /= 0;
                    } catch (Exception unused2) {
                        return;
                    }
                } catch (Exception unused3) {
                    throw null;
                }
            }
        }
    }

    public C0526(AbstractC0494 abstractC0494) {
        this.f2469041E041E041E041E041E = abstractC0494;
    }

    /* JADX INFO: renamed from: ј045804580458ј0458ј, reason: contains not printable characters */
    public static int m20480458045804580458() {
        return 2;
    }

    /* JADX INFO: renamed from: јјјј04580458ј, reason: contains not printable characters */
    public static int m204904580458() {
        return 75;
    }

    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: з04370437043704370437з */
    public String mo202004370437043704370437(String str) {
        if (((m204904580458() + f2467045804580458) * m204904580458()) % f2466045804580458 != f2465045804580458) {
            f246804580458 = 70;
            f2465045804580458 = 16;
        }
        return null;
    }

    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: з043704370437з0437з */
    public boolean mo20210437043704370437() {
        int i = f246804580458;
        if (((f2467045804580458 + i) * i) % f2466045804580458 != f2465045804580458) {
            f246804580458 = m204904580458();
            f2465045804580458 = m204904580458();
        }
        return false;
    }

    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: зз0437з04370437з */
    public void mo2026043704370437() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: ззз043704370437з */
    public C0508 mo2027043704370437(byte[] bArr, String str) throws ApiException {
        byte[] bArrMo1903046804680468 = this.f2469041E041E041E041E041E.mo1903046804680468();
        if (Arrays.equals(AbstractC0494.f2298041E041E041E041E, bArrMo1903046804680468)) {
            throw new SecurityException(C0441.m1557040F040F040F040F("i\u0010%L\u0017\u001d\u00018a^J!\u0012y\nA\\B\u0005\u0002\u001e4a\u0016gqq7j#W\u0017]", (char) (C0418.m1516046D046D046D() ^ 1672317634), (char) (C0420.m1522046D046D() ^ 831682975), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        }
        byte[] bArrM212104680468 = C0544.m212104680468(16);
        byte[] bArrM2120046804680468 = C0544.m2120046804680468(bArr, bArrMo1903046804680468, bArrM212104680468);
        Arrays.fill(bArrMo1903046804680468, (byte) 0);
        C0508 c0508 = new C0508(bArrM2120046804680468, bArrM212104680468, null);
        int i = f246804580458;
        if (((f2467045804580458 + i) * i) % m20480458045804580458() != f2465045804580458) {
            f246804580458 = m204904580458();
            f2465045804580458 = 85;
        }
        return c0508;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: зззз04370437з */
    public byte[] mo202904370437(C0508 c0508) throws ApiException {
        int i = f246804580458;
        if ((i * (f2467045804580458 + i)) % f2466045804580458 != 0) {
            f246804580458 = 87;
            f2465045804580458 = m204904580458();
        }
        byte[] bArrMo1903046804680468 = this.f2469041E041E041E041E041E.mo1903046804680468();
        byte[] bArrM212204680468 = C0544.m212204680468(c0508.m1944046804680468(), bArrMo1903046804680468, c0508.m19430468046804680468());
        Arrays.fill(bArrMo1903046804680468, (byte) 0);
        return bArrM212204680468;
    }
}
