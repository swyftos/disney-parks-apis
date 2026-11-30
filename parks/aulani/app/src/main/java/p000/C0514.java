package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.AsynchronousUninstallParameters;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnectionException;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.SeosConnection;
import com.assaabloy.seos.access.SeosOfflineScriptExecutor;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.util.SeosConstants;
import java.io.IOException;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕϕϕόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0514 {

    /* JADX INFO: renamed from: щ0449044904490449щ0449, reason: contains not printable characters */
    private static final int f239604490449044904490449 = 2000;

    /* JADX INFO: renamed from: щ0449щ04490449щ0449, reason: contains not printable characters */
    private static final Logger f23970449044904490449 = LoggerFactory.getLogger((Class<?>) C0514.class);

    /* JADX INFO: renamed from: щщ044904490449щ0449, reason: contains not printable characters */
    private static final int f23980449044904490449 = 20;

    /* JADX INFO: renamed from: щ04490449щщ04490449, reason: contains not printable characters */
    private final SeosConnection f23990449044904490449;

    /* JADX INFO: renamed from: щ0449щщщ04490449, reason: contains not printable characters */
    private int f2400044904490449 = 20;

    /* JADX INFO: renamed from: щщ0449щщ04490449, reason: contains not printable characters */
    private int f2401044904490449 = f239604490449044904490449;

    /* JADX INFO: renamed from: щщщ0449щ04490449, reason: contains not printable characters */
    private InterfaceC0559 f2402044904490449;

    /* JADX INFO: renamed from: щщщщщ04490449, reason: contains not printable characters */
    private final SecureElementConnection f240304490449;

    public C0514(SecureElementConnection secureElementConnection, InterfaceC0559 interfaceC0559) {
        this.f240304490449 = secureElementConnection;
        this.f23990449044904490449 = new SeosConnection(secureElementConnection);
        this.f2402044904490449 = interfaceC0559;
    }

    /* JADX INFO: renamed from: Ѭ046C046C046C046CѬ046C, reason: contains not printable characters */
    public boolean m1973046C046C046C046C046C() {
        return this.f240304490449.removeVault();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: Ѭ046C046CѬ046CѬ046C, reason: contains not printable characters */
    public void m1974046C046C046C046C(SecureElementConnection secureElementConnection, int i, int i2) throws ApiException {
        do {
            synchronized (secureElementConnection) {
                if (!secureElementConnection.isConnectionOpen()) {
                    secureElementConnection.open();
                    return;
                } else {
                    try {
                        Thread.sleep(i2);
                    } catch (InterruptedException unused) {
                    }
                    i -= i2;
                }
            }
        } while (i > 0);
        throw new ApiException(InternalErrorCode.SDK_BUSY, C0441.m1557040F040F040F040F("Qkrtlj%xr\"ppdl\u001do`]nj\\\u0016Z`X_V^c\u000eP[YXNK[OTR", (char) (C0418.m1516046D046D046D() ^ 1672317617), (char) (C0418.m1516046D046D046D() ^ 1672317477), (char) (C0420.m1522046D046D() ^ 831682817)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementConnectionException */
    /* JADX INFO: renamed from: Ѭ046CѬ046C046CѬ046C, reason: contains not printable characters */
    public Session m1975046C046C046C046C(SessionParameters sessionParameters) throws ApiException, SecureElementConnectionException, SessionException {
        this.f2402044904490449.mo2151040A();
        m1974046C046C046C046C(this.f240304490449, this.f2401044904490449, this.f2400044904490449);
        try {
            this.f240304490449.select(SeosConstants.getSeosAppletAid(), false);
            return new C0497(this.f240304490449, this.f23990449044904490449.establishSession(sessionParameters));
        } catch (IOException e) {
            throw new SecureElementConnectionException(C0441.m1557040F040F040F040F("Vpwyqo*}w'uuiq\"tenq\u001do`mlafd", (char) (C0420.m1522046D046D() ^ 831683008), (char) (C0418.m1516046D046D046D() ^ 1672317668), (char) (C0418.m1516046D046D046D() ^ 1672317493)), e);
        }
    }

    /* JADX INFO: renamed from: Ѭ046CѬѬѬ046C046C, reason: contains not printable characters */
    public SecureElementConnection.UninstallResult m1976046C046C046C(AsynchronousUninstallParameters asynchronousUninstallParameters) {
        this.f2402044904490449.mo2151040A();
        try {
            return this.f240304490449.uninstall(asynchronousUninstallParameters);
        } catch (Exception unused) {
            return SecureElementConnection.UninstallResult.FAILED;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ѬѬ046C046C046CѬ046C, reason: contains not printable characters */
    public C0506 m1977046C046C046C046C(C0521 c0521) throws ApiException {
        this.f2402044904490449.mo2151040A();
        m1974046C046C046C046C(this.f240304490449, this.f2401044904490449, this.f2400044904490449);
        try {
            try {
                this.f240304490449.select(m1978046C046C046C(), false);
                List listExecute = new SeosOfflineScriptExecutor(this.f240304490449).execute(c0521.m2010046C046C());
                this.f240304490449.close();
                return new C0506(listExecute);
            } catch (IOException e) {
                throw new ApiException(InternalErrorCode.SECURE_ELEMENT_ERROR, e, C0441.m1559040F040F040F("o\n\u0011\u0013\u000b\tC\u0017\u0011@\u0005\u0017\u0003\u007f\u0011\u000f~8\u000b{\b\u000bx\u00051\u0004r\u0001v|\u007f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079858)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
            }
        } catch (Throwable th) {
            this.f240304490449.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ѬѬ046CѬ046CѬ046C, reason: contains not printable characters */
    public byte[] m1978046C046C046C() {
        return SeosConstants.getSeosAppletAid();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementConnectionException */
    /* JADX INFO: renamed from: ѬѬѬ046C046CѬ046C, reason: contains not printable characters */
    public ReaderSession m1979046C046C046C(byte[] bArr, boolean z) throws ApiException, SecureElementConnectionException {
        this.f2402044904490449.mo2151040A();
        m1974046C046C046C046C(this.f240304490449, this.f2401044904490449, this.f2400044904490449);
        try {
            return new C0532(this.f240304490449, bArr, z);
        } catch (IOException e) {
            throw new SecureElementConnectionException(C0441.m1559040F040F040F("\t#*,$\"\\0*Y((\u001c$T&\u0018\u0013\u0015\u0015!M \u0011\u001e\u001d\u0012\u0017\u0015", (char) (C0419.m1520046D046D046D() ^ 402053382), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), e);
        }
    }

    /* JADX INFO: renamed from: ѬѬѬѬѬ046C046C, reason: contains not printable characters */
    public void m1980046C046C(int i, int i2) {
        this.f2400044904490449 = i;
        this.f2401044904490449 = i2;
    }
}
