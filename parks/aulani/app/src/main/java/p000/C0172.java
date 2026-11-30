package p000;

import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.EndpointSetupConfiguration;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.MobileKeysListener;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.common.invitation.InvitationCode;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.Commands;
import com.assaabloy.seos.access.commands.SeosObjects;
import com.assaabloy.seos.access.domain.AuthenticationInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααααδδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0172 implements MobileKeys, InterfaceC0180 {

    /* JADX INFO: renamed from: Ѷ04760476Ѷ0476ѶѶ, reason: contains not printable characters */
    private static final Logger f623047604760476 = LoggerFactory.getLogger((Class<?>) C0172.class);

    /* JADX INFO: renamed from: Ѷ0476047604760476ѶѶ, reason: contains not printable characters */
    private final InterfaceC0305 f6240476047604760476;

    /* JADX INFO: renamed from: Ѷ04760476ѶѶ0476Ѷ, reason: contains not printable characters */
    private final Queue<C0582> f626047604760476;

    /* JADX INFO: renamed from: Ѷ0476Ѷ04760476ѶѶ, reason: contains not printable characters */
    private final InterfaceC0212 f627047604760476;

    /* JADX INFO: renamed from: Ѷ0476Ѷ0476Ѷ0476Ѷ, reason: contains not printable characters */
    private final C0489 f628047604760476;

    /* JADX INFO: renamed from: Ѷ0476ѶѶ04760476Ѷ, reason: contains not printable characters */
    private InterfaceC0559 f629047604760476;

    /* JADX INFO: renamed from: Ѷ0476ѶѶѶ0476Ѷ, reason: contains not printable characters */
    private final C0511 f63004760476;

    /* JADX INFO: renamed from: ѶѶ047604760476ѶѶ, reason: contains not printable characters */
    private final ApiConfiguration f631047604760476;

    /* JADX INFO: renamed from: ѶѶ04760476Ѷ0476Ѷ, reason: contains not printable characters */
    private final C0546 f632047604760476;

    /* JADX INFO: renamed from: ѶѶ0476ѶѶ0476Ѷ, reason: contains not printable characters */
    private final InterfaceC0583 f63304760476;

    /* JADX INFO: renamed from: ѶѶѶ04760476ѶѶ, reason: contains not printable characters */
    private final C0514 f63404760476;

    /* JADX INFO: renamed from: ѶѶѶ0476Ѷ0476Ѷ, reason: contains not printable characters */
    private final InterfaceC0605 f63504760476;

    /* JADX INFO: renamed from: ѶѶѶѶѶ0476Ѷ, reason: contains not printable characters */
    private final InterfaceC0296 f6370476;

    /* JADX INFO: renamed from: ѶѶѶѶ04760476Ѷ, reason: contains not printable characters */
    private boolean f63604760476 = false;

    /* JADX INFO: renamed from: Ѷ047604760476Ѷ0476Ѷ, reason: contains not printable characters */
    private final C0209 f6250476047604760476 = new C0209();

    public C0172(C0514 c0514, InterfaceC0212 interfaceC0212, ApiConfiguration apiConfiguration, Queue<C0582> queue, InterfaceC0305 interfaceC0305, InterfaceC0583 interfaceC0583, InterfaceC0568 interfaceC0568, InterfaceC0296 interfaceC0296, C0489 c0489, C0546 c0546, InterfaceC0605 interfaceC0605, InterfaceC0559 interfaceC0559) {
        this.f63404760476 = c0514;
        this.f627047604760476 = interfaceC0212;
        this.f631047604760476 = apiConfiguration;
        this.f626047604760476 = queue;
        this.f63304760476 = interfaceC0583;
        this.f6240476047604760476 = interfaceC0305;
        this.f6370476 = interfaceC0296;
        this.f63504760476 = interfaceC0605;
        this.f63004760476 = new C0511(interfaceC0212, interfaceC0568, c0514);
        this.f628047604760476 = c0489;
        this.f632047604760476 = c0546;
        this.f629047604760476 = interfaceC0559;
    }

    /* JADX INFO: renamed from: Й041904190419Й04190419, reason: contains not printable characters */
    private AuthenticationInfo m88804190419041904190419() throws MobileKeysException {
        Session sessionOpenSeosAccessApiSession = null;
        try {
            sessionOpenSeosAccessApiSession = openSeosAccessApiSession(MobileKeys.ADMIN_SESSION_PARAMS);
            CommandResult commandResultExecute = sessionOpenSeosAccessApiSession.execute(Commands.getSeosObject(SeosObjects.LAST_AUTHENTICATION_INFO));
            C0114.m726042A042A(commandResultExecute, C0441.m1559040F040F040F(" 6EG\u0019NJ?AKNDCBRH33\u000b1.8", (char) (C0420.m1522046D046D() ^ 831683026), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
            AuthenticationInfo authenticationInfo = (AuthenticationInfo) commandResultExecute.responseData();
            sessionOpenSeosAccessApiSession.close();
            return authenticationInfo;
        } catch (Throwable th) {
            if (sessionOpenSeosAccessApiSession != null) {
                sessionOpenSeosAccessApiSession.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: Й04190419Й041904190419, reason: contains not printable characters */
    private boolean m88904190419041904190419(EndpointInfo endpointInfo) {
        return endpointInfo.isPersonalized() && this.f626047604760476.isEmpty();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: Й0419Й0419041904190419, reason: contains not printable characters */
    private void m89004190419041904190419(InterfaceC0195 interfaceC0195, boolean z) throws ApiException {
        try {
            if (z) {
                this.f627047604760476.mo1036045704570457(interfaceC0195);
            } else {
                this.f627047604760476.mo1037045704570457(interfaceC0195);
            }
        } catch (Exception e) {
            throw m8920419041904190419(e);
        }
    }

    /* JADX INFO: renamed from: Й0419Й0419Й04190419, reason: contains not printable characters */
    private MobileKeysException m8910419041904190419(ApiException apiException) {
        new Object[]{apiException.getClass().getName(), apiException.getMessage(), apiException};
        return new MobileKeysException(apiException.getErrorCode(), apiException.getCause(), apiException.getErrorStatus());
    }

    /* JADX INFO: renamed from: Й0419ЙЙ041904190419, reason: contains not printable characters */
    private ApiException m8920419041904190419(Exception exc) {
        return exc instanceof ApiException ? (ApiException) exc : new ApiException(InternalErrorCode.UNKNOWN_ERROR, exc);
    }

    /* JADX INFO: renamed from: ЙЙ04190419041904190419, reason: contains not printable characters */
    private void m89304190419041904190419() {
        this.f63404760476.m1973046C046C046C046C046C();
    }

    /* JADX INFO: renamed from: ЙЙ04190419Й04190419, reason: contains not printable characters */
    private MobileKeysException m8940419041904190419(Exception exc) {
        if (exc instanceof MobileKeysException) {
            return (MobileKeysException) exc;
        }
        if (exc instanceof ApiException) {
            return m8910419041904190419((ApiException) exc);
        }
        new Object[]{exc.getClass().getName(), exc.getMessage(), exc};
        return new MobileKeysException(MobileKeysApiErrorCode.INTERNAL_ERROR, exc);
    }

    /* JADX INFO: renamed from: ЙЙ0419Й041904190419, reason: contains not printable characters */
    private static boolean m8950419041904190419(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ЙЙЙ0419041904190419, reason: contains not printable characters */
    private void m8960419041904190419(InterfaceC0195 interfaceC0195) throws ApiException {
        m89004190419041904190419(interfaceC0195, false);
    }

    /* JADX INFO: renamed from: ЙЙЙ0419Й04190419, reason: contains not printable characters */
    private void m897041904190419(ApiException apiException) {
        this.f6240476047604760476.mo1160047104710471(new C0257(apiException));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: renamed from: ЙЙЙЙ041904190419, reason: contains not printable characters */
    private EndpointInfo m898041904190419() throws MobileKeysException {
        try {
            return getEndpointInfo();
        } catch (MobileKeysException e) {
            if (e.getErrorCode() == MobileKeysApiErrorCode.VAULT_CORRUPT) {
                return null;
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: ї045704570457їїї, reason: contains not printable characters */
    private void m899045704570457(MobileKey mobileKey, boolean z) throws MobileKeysException {
        Session sessionOpenSeosAccessApiSession = null;
        try {
            sessionOpenSeosAccessApiSession = openSeosAccessApiSession(MobileKeys.ADMIN_SESSION_PARAMS);
            C0114.m726042A042A(sessionOpenSeosAccessApiSession.execute(Commands.enableDisableAdf(mobileKey.getIdentifier().oid(), z)), C0441.m1557040F040F040F040F("{/\u0002Dh?*2\u001d", (char) (C0421.m1523046D046D046D046D() ^ (-2116079730)), (char) (C0418.m1516046D046D046D() ^ 1672317603), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            sessionOpenSeosAccessApiSession.close();
        } catch (Throwable th) {
            if (sessionOpenSeosAccessApiSession != null) {
                sessionOpenSeosAccessApiSession.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ї04570457їїїї, reason: contains not printable characters */
    private void m90004570457(MobileKeysCallback mobileKeysCallback) throws MobileKeysException, ApiException {
        EndpointInfo endpointInfo = getEndpointInfo();
        m8960419041904190419(new C0115(endpointInfo.getDirectDownloadURL(), endpointInfo.getSeosId(), this.f63304760476, this.f63504760476, this.f63404760476, mobileKeysCallback, this.f6240476047604760476));
    }

    /* JADX INFO: renamed from: ї0457ї0457їїї, reason: contains not printable characters */
    private void m90104570457(boolean z) {
        this.f6240476047604760476.mo1160047104710471(new C0272(C0272.EnumC0273.f90804690469, z));
    }

    /* JADX INFO: renamed from: ї0457їїїїї, reason: contains not printable characters */
    private void m9020457() {
        this.f63404760476.m1976046C046C046C(null);
        this.f626047604760476.clear();
    }

    /* JADX INFO: renamed from: її04570457їїї, reason: contains not printable characters */
    private void m90304570457() {
        this.f6240476047604760476.mo116204710471(InterfaceC0309.EnumC0310.f97204690469046904690469);
        this.f6240476047604760476.mo116204710471(InterfaceC0309.EnumC0310.f99404690469);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: її0457їїїї, reason: contains not printable characters */
    private void m9040457(MobileKeysCallback mobileKeysCallback) throws ApiException {
        m8960419041904190419(new C0111(mobileKeysCallback, this.f63404760476));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: renamed from: їїї0457їїї, reason: contains not printable characters */
    private void m9050457(InterfaceC0305 interfaceC0305) throws MobileKeysException {
        try {
            EndpointInfo endpointInfo = getEndpointInfo();
            if (endpointInfo.isPersonalized()) {
                Environment environmentM6930401 = C0102.m6930401(endpointInfo.getServer());
                int size = listMobileKeys().size();
                if (this.f63604760476) {
                    return;
                }
                interfaceC0305.mo1161047104710471(environmentM6930401.displayName(), size);
                this.f63604760476 = true;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: renamed from: їїїї0457її, reason: contains not printable characters */
    private void m9060457() throws MobileKeysException {
        if (this.f627047604760476.mo10350457045704570457()) {
            throw new MobileKeysException(MobileKeysApiErrorCode.SDK_BUSY);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public void activateKey(MobileKey mobileKey) throws MobileKeysException {
        m899045704570457(mobileKey, true);
    }

    public void addListener(MobileKeysListener mobileKeysListener) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    public void applicationStartup(MobileKeysCallback mobileKeysCallback, ApplicationProperty... applicationPropertyArr) {
        MobileKeysCallback mobileKeysCallback2;
        ApiException apiException;
        MobileKeysException mobileKeysExceptionM8910419041904190419;
        this.f629047604760476.mo2151040A();
        try {
            m9050457(this.f6240476047604760476);
            EndpointInfo endpointInfoM898041904190419 = m898041904190419();
            try {
                if (endpointInfoM898041904190419 != null) {
                    ArrayList arrayList = new ArrayList();
                    if (endpointInfoM898041904190419.isPersonalized()) {
                        C0074 c0074 = new C0074(endpointInfoM898041904190419, this.f63304760476, this.f631047604760476, this.f63404760476);
                        arrayList.add(new C0607(mobileKeysCallback, this.f6240476047604760476, this.f63304760476));
                        mobileKeysCallback2 = mobileKeysCallback;
                        arrayList.add(this.f6370476.mo1194046C046C046C(mobileKeysCallback2, this.f63504760476, c0074, this.f63304760476, this.f626047604760476, Arrays.asList(applicationPropertyArr)));
                        arrayList.add(new C0085(this.f63504760476, mobileKeysCallback2, c0074, applicationPropertyArr));
                        m8960419041904190419(new C0581(arrayList));
                    } else {
                        try {
                            mobileKeysCallback.handleMobileKeysTransactionCompleted();
                            return;
                        } catch (ApiException e) {
                            apiException = e;
                            mobileKeysCallback2 = mobileKeysCallback;
                            mobileKeysExceptionM8910419041904190419 = m8910419041904190419(apiException);
                            mobileKeysCallback2.handleMobileKeysTransactionFailed(mobileKeysExceptionM8910419041904190419);
                        } catch (MobileKeysException e2) {
                            mobileKeysExceptionM8910419041904190419 = e2;
                            mobileKeysCallback2 = mobileKeysCallback;
                        }
                    }
                    mobileKeysExceptionM8910419041904190419 = e;
                    mobileKeysCallback2.handleMobileKeysTransactionFailed(mobileKeysExceptionM8910419041904190419);
                }
                mobileKeysCallback2 = mobileKeysCallback;
                m90104570457(false);
                m9040457(mobileKeysCallback2);
                this.f63004760476.m1966046C046C();
            } catch (MobileKeysException e3) {
                e = e3;
                mobileKeysExceptionM8910419041904190419 = e;
            } catch (ApiException e4) {
                e = e4;
                apiException = e;
                mobileKeysExceptionM8910419041904190419 = m8910419041904190419(apiException);
                mobileKeysCallback2.handleMobileKeysTransactionFailed(mobileKeysExceptionM8910419041904190419);
            }
        } catch (MobileKeysException e5) {
            e = e5;
            mobileKeysCallback2 = mobileKeysCallback;
        } catch (ApiException e6) {
            e = e6;
            mobileKeysCallback2 = mobileKeysCallback;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public void deactivateKey(MobileKey mobileKey) throws MobileKeysException {
        m899045704570457(mobileKey, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    public void endpointSetup(MobileKeysCallback mobileKeysCallback, String str, EndpointSetupConfiguration endpointSetupConfiguration) throws MobileKeysException {
        ApiException apiException;
        Exception exc;
        Environment environment;
        this.f629047604760476.mo2151040A();
        if (endpointSetupConfiguration == null) {
            endpointSetupConfiguration = new EndpointSetupConfiguration.Builder().build();
        }
        try {
            m90304570457();
            try {
                if (!InvitationCode.validateCodeFormat(str)) {
                    throw new ApiException(InternalErrorCode.UNKNOWN_INVITATION_CODE);
                }
                EndpointInfo endpointInfoM898041904190419 = m898041904190419();
                if (endpointInfoM898041904190419 == null) {
                    try {
                        m89304190419041904190419();
                        endpointInfoM898041904190419 = getEndpointInfo();
                    } catch (ApiException e) {
                        apiException = e;
                        MobileKeysException mobileKeysExceptionM8910419041904190419 = m8910419041904190419(apiException);
                        m897041904190419(apiException);
                        mobileKeysCallback.handleMobileKeysTransactionFailed(mobileKeysExceptionM8910419041904190419);
                        return;
                    } catch (Exception e2) {
                        exc = e2;
                    }
                }
                if (!m88904190419041904190419(endpointInfoM898041904190419) && !str.equals(this.f63304760476.mo2218044504450445())) {
                    m9020457();
                }
                this.f63304760476.mo22280445044504450445(str);
                if (this.f631047604760476.environment() == null) {
                    environment = C0102.m68904010401(str);
                } else {
                    environment = this.f631047604760476.environment();
                    C0102.m688040104010401(environment, str);
                }
                Environment environment2 = environment;
                C0102.m69004010401(environment2, endpointInfoM898041904190419);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C0607(mobileKeysCallback, this.f6240476047604760476, this.f63304760476));
                arrayList.add(new C0077(this.f626047604760476, environment2, this.f63504760476, str, mobileKeysCallback, new C0074(endpointInfoM898041904190419, this.f63304760476, this.f631047604760476, this.f63404760476), this.f6240476047604760476, this.f63304760476, endpointSetupConfiguration.applicationProperties()));
                if (endpointSetupConfiguration.setupAkeKey() != null) {
                    C0577.m2248040A040A040A040A(endpointSetupConfiguration.setupAkeKey());
                }
                m8960419041904190419(new C0581(arrayList));
                return;
            } catch (Exception e3) {
                e = e3;
                exc = e;
            } catch (ApiException e4) {
                e = e4;
                apiException = e;
                MobileKeysException mobileKeysExceptionM89104190419041904110 = m8910419041904190419(apiException);
                m897041904190419(apiException);
                mobileKeysCallback.handleMobileKeysTransactionFailed(mobileKeysExceptionM89104190419041904110);
                return;
            }
        } catch (Exception e5) {
            e = e5;
        } catch (ApiException e6) {
            e = e6;
        }
        exc = e;
        ApiException apiExceptionM8920419041904190419 = m8920419041904190419(exc);
        m897041904190419(apiExceptionM8920419041904190419);
        mobileKeysCallback.handleMobileKeysTransactionFailed(m8910419041904190419(apiExceptionM8920419041904190419));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public void endpointSetup(MobileKeysCallback mobileKeysCallback, String str, ApplicationProperty... applicationPropertyArr) throws MobileKeysException {
        endpointSetup(mobileKeysCallback, str, new EndpointSetupConfiguration.Builder().setApplicationProperties(applicationPropertyArr).build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    public void endpointUpdate(MobileKeysCallback mobileKeysCallback) {
        MobileKeysException mobileKeysExceptionM8910419041904190419;
        this.f629047604760476.mo2151040A();
        try {
            EndpointInfo endpointInfoM898041904190419 = m898041904190419();
            try {
                if (endpointInfoM898041904190419 != null) {
                    if (!endpointInfoM898041904190419.isPersonalized()) {
                        throw new ApiException(InternalErrorCode.ENDPOINT_NOT_SETUP);
                    }
                    if (m8950419041904190419(endpointInfoM898041904190419.getSeosId()) || m8950419041904190419(endpointInfoM898041904190419.getDirectDownloadURL())) {
                        throw new ApiException(InternalErrorCode.INTERNAL_ERROR);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C0064(endpointInfoM898041904190419.getDirectDownloadURL(), endpointInfoM898041904190419.getSeosId(), this.f63304760476, this.f63504760476, this.f63404760476, mobileKeysCallback, this.f6240476047604760476));
                    m8960419041904190419(new C0581(arrayList));
                    mobileKeysExceptionM8910419041904190419 = e;
                    mobileKeysCallback.handleMobileKeysTransactionFailed(mobileKeysExceptionM8910419041904190419);
                }
                m90104570457(false);
                m9040457(mobileKeysCallback);
                this.f63004760476.m1966046C046C();
            } catch (ApiException e) {
                e = e;
                mobileKeysExceptionM8910419041904190419 = m8910419041904190419(e);
                mobileKeysCallback.handleMobileKeysTransactionFailed(mobileKeysExceptionM8910419041904190419);
            } catch (MobileKeysException e2) {
                e = e2;
            }
        } catch (MobileKeysException e3) {
            e = e3;
        } catch (ApiException e4) {
            e = e4;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public String generateOtp(MobileKey mobileKey) throws MobileKeysException {
        try {
            m9060457();
            return new C0519(this.f63404760476, mobileKey).m2004046C046C046C046C();
        } catch (Exception e) {
            throw m8940419041904190419(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public EndpointInfo getEndpointInfo() throws MobileKeysException {
        this.f629047604760476.mo2151040A();
        try {
            return this.f632047604760476.m2132046C046C046C();
        } catch (Exception e) {
            throw m8940419041904190419(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public AuthenticationInfo getLastAuthenticationInfo() throws MobileKeysException {
        this.f629047604760476.mo2151040A();
        try {
            return m88804190419041904190419();
        } catch (Exception e) {
            throw m8940419041904190419(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public long getOtpCounter(MobileKey mobileKey) throws MobileKeysException {
        try {
            m9060457();
            return new C0519(this.f63404760476, mobileKey).m2003046C046C046C046C046C();
        } catch (Exception e) {
            throw m8940419041904190419(e);
        }
    }

    public boolean isEndpointSetupComplete() throws MobileKeysException {
        return m88904190419041904190419(getEndpointInfo());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public List<MobileKey> listMobileKeys() throws MobileKeysException {
        this.f629047604760476.mo2151040A();
        try {
            return this.f628047604760476.m1876046C046C046C();
        } catch (Exception e) {
            throw m8940419041904190419(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public ReaderSession openReaderSession() throws MobileKeysException {
        this.f629047604760476.mo2151040A();
        try {
            C0514 c0514 = this.f63404760476;
            return c0514.m1979046C046C046C(c0514.m1978046C046C046C(), true);
        } catch (Exception e) {
            throw m8940419041904190419(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    public Session openSeosAccessApiSession(SessionParameters sessionParameters) throws MobileKeysException {
        this.f629047604760476.mo2151040A();
        try {
            return this.f63404760476.m1975046C046C046C046C(sessionParameters);
        } catch (Exception e) {
            throw m8940419041904190419(e);
        }
    }

    public void removeListener(MobileKeysListener mobileKeysListener) {
        throw new UnsupportedOperationException();
    }

    public void scheduleReadback() {
        this.f63004760476.m1965046C046C046C();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    public void unregisterEndpoint(MobileKeysCallback mobileKeysCallback) throws ApiException {
        this.f629047604760476.mo2151040A();
        try {
            m90004570457(mobileKeysCallback);
        } catch (MobileKeysException e) {
            mobileKeysCallback.handleMobileKeysTransactionFailed(e);
        }
    }

    /* JADX INFO: renamed from: Й04190419ЙЙ04190419, reason: contains not printable characters */
    public C0209 m9070419041904190419() {
        return this.f6250476047604760476;
    }

    @Override // p000.InterfaceC0180
    /* JADX INFO: renamed from: Й0419ЙЙЙЙ0419, reason: contains not printable characters */
    public InterfaceC0305 mo90804190419() {
        return this.f6240476047604760476;
    }
}
