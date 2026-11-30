package p000;

import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.seos.access.Select;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.auth.DisabledPrivacyKeyset;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.Commands;
import com.assaabloy.seos.access.commands.SeosObjects;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.OtpCounter;
import com.assaabloy.seos.access.domain.OtpValue;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόόϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0519 {

    /* JADX INFO: renamed from: щ0449щщ044904490449, reason: contains not printable characters */
    private final C0514 f24310449044904490449;

    /* JADX INFO: renamed from: щщ0449щ044904490449, reason: contains not printable characters */
    private final MobileKey f24320449044904490449;

    public C0519(C0514 c0514, MobileKey mobileKey) {
        this.f24310449044904490449 = c0514;
        this.f24320449044904490449 = mobileKey;
    }

    /* JADX INFO: renamed from: Ѭ046C046CѬ046C046C046C, reason: contains not printable characters */
    public long m2003046C046C046C046C046C() throws SessionException {
        Session session = null;
        try {
            Session sessionM1975046C046C046C046C = this.f24310449044904490449.m1975046C046C046C046C(new SessionParameters.Builder().setSelection(Select.extendedSelectAdf(this.f24320449044904490449.getIdentifier().oid(), new Oid[0])).setPrivacyKeyset(new DisabledPrivacyKeyset(KeyNumber.KEY_0)).build());
            CommandResult commandResultExecute = sessionM1975046C046C046C046C.execute(Commands.getSeosObject(SeosObjects.OTP_COUNTER_VALUE));
            C0114.m726042A042A(commandResultExecute, C0441.m1559040F040F040F("\f+;g\u0018\u001e\u001b", (char) (C0418.m1516046D046D046D() ^ 1672317687), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
            if (!commandResultExecute.hasResponseData()) {
                throw new SecureElementException(C0441.m1559040F040F040F(";+\u0006\\@}\u0016+\u0003Ex\u001bm|W=\u0004-K8|u\u000ff\u00141^{38[|G\u0013~C/\u0014\u0004\u000f:\u001cjry", (char) (C0418.m1516046D046D046D() ^ 1672317661), (char) (C0420.m1522046D046D() ^ 831682821)) + this.f24320449044904490449);
            }
            long jCounter = ((OtpCounter) commandResultExecute.responseData()).counter();
            sessionM1975046C046C046C046C.close();
            return jCounter;
        } catch (Throwable th) {
            if (0 != 0) {
                session.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ѬѬ046CѬ046C046C046C, reason: contains not printable characters */
    public String m2004046C046C046C046C() throws SessionException {
        Session session = null;
        try {
            Session sessionM1975046C046C046C046C = this.f24310449044904490449.m1975046C046C046C046C(new SessionParameters.Builder().setSelection(Select.extendedSelectAdf(this.f24320449044904490449.getIdentifier().oid(), new Oid[0])).setPrivacyKeyset(new DisabledPrivacyKeyset(KeyNumber.KEY_0)).build());
            CommandResult commandResultExecute = sessionM1975046C046C046C046C.execute(Commands.getSeosObject(SeosObjects.OTP_VALUE));
            C0114.m726042A042A(commandResultExecute, C0441.m1559040F040F040F("0O_\f<B?", (char) (C0421.m1523046D046D046D046D() ^ (-2116079795)), (char) (C0420.m1522046D046D() ^ 831682817)));
            if (!commandResultExecute.hasResponseData()) {
                throw new SecureElementException(C0441.m1559040F040F040F("AUa[V_^SXV\u0007JJRLGE\u007fEMO{B?G=I7I=A9p\u001f#\u001el2:<h3,?d", (char) (C0419.m1520046D046D046D() ^ 402053405), (char) (C0419.m1520046D046D046D() ^ 402053592)) + this.f24320449044904490449);
            }
            String str = ((OtpValue) commandResultExecute.responseData()).formatted();
            sessionM1975046C046C046C046C.close();
            return str;
        } catch (Throwable th) {
            if (0 != 0) {
                session.close();
            }
            throw th;
        }
    }
}
