package p000;

import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.seos.access.Select;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.auth.GenesisPrivacyKeyset;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.Commands;
import com.assaabloy.seos.access.commands.SeosObjects;
import com.assaabloy.seos.access.domain.DataObject;
import com.assaabloy.seos.access.domain.EndpointParameters;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕϕϕόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0546 {

    /* JADX INFO: renamed from: щ044904490449щ04490449, reason: contains not printable characters */
    private final C0514 f256704490449044904490449;

    /* JADX INFO: renamed from: щ0449щ0449щ04490449, reason: contains not printable characters */
    private final InterfaceC0583 f25680449044904490449;

    /* JADX INFO: renamed from: щщ04490449щ04490449, reason: contains not printable characters */
    private final Environment f25690449044904490449;

    public C0546(C0514 c0514, InterfaceC0583 interfaceC0583, Environment environment) {
        this.f256704490449044904490449 = c0514;
        this.f25680449044904490449 = interfaceC0583;
        this.f25690449044904490449 = environment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.secureelement.SecureElementException */
    /* JADX INFO: renamed from: Ѭ046C046CѬѬ046C046C, reason: contains not printable characters */
    private EndpointInfo m2130046C046C046C046C(Session session) throws ApiException, SecureElementException {
        C0198 c0198M9990457045704570457;
        Environment environmentM2131046C046C046C;
        CommandResult commandResultExecute = session.execute(Commands.getSeosObject(SeosObjects.ENDPOINT_PARAMETERS));
        C0114.m726042A042A(commandResultExecute, C0441.m1559040F040F040F("}NKchLRv>\r\fW4\f\t\"b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079728)), (char) (C0420.m1522046D046D() ^ 831682821)));
        CommandResult commandResultExecute2 = session.execute(Commands.getSeosObject(SeosObjects.dataObject(C0198.f70904760476)));
        C0114.m726042A042A(commandResultExecute2, C0441.m1559040F040F040F("^{\n4\u0007w\u0004\u0007\u0005\u0011=\u0001|\u000fz", (char) (C0418.m1516046D046D046D() ^ 1672317532), (char) (C0420.m1522046D046D() ^ 831682816)));
        if (commandResultExecute2.hasResponseData()) {
            c0198M9990457045704570457 = C0198.m9990457045704570457(((DataObject) commandResultExecute2.responseData()).seosData());
            environmentM2131046C046C046C = m2131046C046C046C(c0198M9990457045704570457);
        } else {
            c0198M9990457045704570457 = C0198.f708047604760476;
            environmentM2131046C046C046C = null;
        }
        C0198 c0198 = c0198M9990457045704570457;
        Environment environment = environmentM2131046C046C046C;
        if (commandResultExecute.hasResponseData()) {
            return new EndpointInfo(c0198, environment, (EndpointParameters) commandResultExecute.responseData(), session.selectionResult(), this.f25680449044904490449.mo22140445044504450445(), this.f25680449044904490449);
        }
        throw new SecureElementException(C0441.m1557040F040F040F040F("Hd;nIF<?J\u0006\u0014l2\u000b\"4A|M\u0012@ZFq,.8?b%h\u0018\u001f&!P]_\u000f", (char) (C0418.m1516046D046D046D() ^ 1672317488), (char) (C0418.m1516046D046D046D() ^ 1672317459), (char) (C0419.m1520046D046D046D() ^ 402053598)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ѬѬѬ046CѬ046C046C, reason: contains not printable characters */
    private Environment m2131046C046C046C(C0198 c0198) throws ApiException {
        int iM10010457045704570457 = c0198.m10010457045704570457();
        Environment environment = this.f25690449044904490449;
        if (environment != null && environment.code() != iM10010457045704570457) {
            throw new ApiException(InternalErrorCode.ENDPOINT_ERROR, C0441.m1557040F040F040F040F("g\u0018%\u0019\u001e\u0013V;o/y\"\u0002d\fOT'aI]^]8Cq`+f\u001df.\u001e\u001e]J\bys\n^dr(}(\f1`\u001dTi'y7\u0006V\rgmM~\u001cI\u0015\u0007\u001eF4~y\bG&\u0010Z~\u001c\foiDIWt7U=y[\u0006P", (char) (C0421.m1523046D046D046D046D() ^ (-2116079688)), (char) (C0419.m1520046D046D046D() ^ 402053377), (char) (C0420.m1522046D046D() ^ 831682819)));
        }
        Environment environment2 = this.f25690449044904490449;
        if (environment2 == null && iM10010457045704570457 == 4) {
            throw new ApiException(InternalErrorCode.ENDPOINT_ERROR, C0441.m1559040F040F040F("3$sRFe\u001bw\u0003ufQ.zbC\u001a\u0004i^\u0010n\u0015F\u0017S\u001fCRc\u00105Pdk*H\u001es~)\u0006KefS)\u0001*\u000eQ\u0002^{US\"~}MeDi|5}m)~X\u001bne>\u0007]d\n\u0017:\f[", (char) (C0419.m1520046D046D046D() ^ 402053457), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        }
        return iM10010457045704570457 == 4 ? environment2 : C0102.m6920401(c0198.m10010457045704570457());
    }

    /* JADX INFO: renamed from: ѬѬ046CѬѬ046C046C, reason: contains not printable characters */
    public EndpointInfo m2132046C046C046C() throws SessionException {
        Session sessionM1975046C046C046C046C = null;
        try {
            try {
                sessionM1975046C046C046C046C = this.f256704490449044904490449.m1975046C046C046C046C(MobileKeys.ADMIN_SESSION_PARAMS);
            } catch (SessionException unused) {
                sessionM1975046C046C046C046C = this.f256704490449044904490449.m1975046C046C046C046C(new SessionParameters.Builder().setSelection(Select.selectEmptySeos()).setPrivacyKeyset(new GenesisPrivacyKeyset()).build());
            }
            EndpointInfo endpointInfoM2130046C046C046C046C = m2130046C046C046C046C(sessionM1975046C046C046C046C);
            sessionM1975046C046C046C046C.close();
            return endpointInfoM2130046C046C046C046C;
        } catch (Throwable th) {
            if (sessionM1975046C046C046C046C != null) {
                sessionM1975046C046C046C046C.close();
            }
            throw th;
        }
    }
}
