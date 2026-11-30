package p000;

import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόϕϕόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0532 implements ReaderSession {

    /* JADX INFO: renamed from: щщ0449щ0449щ0449, reason: contains not printable characters */
    private static final Logger f2488044904490449 = LoggerFactory.getLogger((Class<?>) C0532.class);

    /* JADX INFO: renamed from: щ04490449щ0449щ0449, reason: contains not printable characters */
    private final SecureElementConnection f24890449044904490449;

    /* JADX INFO: renamed from: щщщ04490449щ0449, reason: contains not printable characters */
    private boolean f2490044904490449;

    public C0532(SecureElementConnection secureElementConnection, byte[] bArr, boolean z) throws IOException {
        this.f24890449044904490449 = secureElementConnection;
        secureElementConnection.select(bArr, z);
        this.f2490044904490449 = true;
    }

    /* JADX INFO: renamed from: Ѭ046CѬѬ046CѬ046C, reason: contains not printable characters */
    private void m2072046C046C046C() {
        if (!isSessionOpen()) {
            throw new IllegalStateException(C0441.m1559040F040F040F(";LYXMRP\u0001IR}@HJM><w", (char) (C0420.m1522046D046D() ^ 831682824), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        }
    }

    public void close() {
        if (this.f2490044904490449) {
            if (this.f24890449044904490449.isConnectionOpen()) {
                this.f24890449044904490449.close();
            }
            this.f2490044904490449 = false;
        }
    }

    public boolean isSessionOpen() {
        return this.f2490044904490449 && this.f24890449044904490449.isConnectionOpen();
    }

    public ApduResult process(ApduCommand apduCommand) {
        m2072046C046C046C();
        try {
            return this.f24890449044904490449.send(apduCommand);
        } catch (Exception unused) {
            return new ApduResult(StatusWord.UNKNOWN.toBytes());
        }
    }
}
