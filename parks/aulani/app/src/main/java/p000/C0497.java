package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.api.session.SessionBase;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.domain.SelectionResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόόϕϕόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0497 implements Session, SessionBase {

    /* JADX INFO: renamed from: щщ04490449щщ0449, reason: contains not printable characters */
    private static final Logger f2323044904490449 = LoggerFactory.getLogger((Class<?>) C0497.class);

    /* JADX INFO: renamed from: щ044904490449щщ0449, reason: contains not printable characters */
    private final SecureElementConnection f23240449044904490449;

    /* JADX INFO: renamed from: щ0449щщ0449щ0449, reason: contains not printable characters */
    private boolean f2325044904490449 = true;

    /* JADX INFO: renamed from: щщщщ0449щ0449, reason: contains not printable characters */
    private final Session f232604490449;

    public C0497(SecureElementConnection secureElementConnection, Session session) {
        this.f23240449044904490449 = secureElementConnection;
        this.f232604490449 = session;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ѬѬѬѬ046CѬ046C, reason: contains not printable characters */
    private void m1909046C046C() throws ApiException {
        if (!isSessionOpen()) {
            throw new ApiException(InternalErrorCode.API_SESSION_CLOSED);
        }
    }

    public void close() {
        if (isSessionOpen()) {
            this.f2325044904490449 = false;
            this.f232604490449.close();
            this.f23240449044904490449.close();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    public <T> CommandResult<T> execute(Command<T> command) throws ApiException {
        m1909046C046C();
        return this.f232604490449.execute(command);
    }

    public boolean isOpen() {
        return isSessionOpen();
    }

    public boolean isSessionOpen() {
        return this.f2325044904490449 && this.f232604490449.isOpen();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    public void reSelect(SessionParameters sessionParameters) throws ApiException, SessionException {
        m1909046C046C();
        this.f232604490449.reSelect(sessionParameters);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    public SelectionResult selectionResult() throws ApiException {
        m1909046C046C();
        return this.f232604490449.selectionResult();
    }
}
