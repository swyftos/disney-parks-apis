package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.endpointApi.dto.AkeCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.CommandStatus;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import com.assaabloy.mobilekeys.endpointApi.dto.PollForMoreData;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommandType;
import com.assaabloy.mobilekeys.endpointApi.dto.v2.RedeemInvitationRequest;
import com.assaabloy.mobilekeys.endpointApi.dto.v2.SetupAcknowledge;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.util.SeosConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήςήςήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0077 implements InterfaceC0195 {

    /* JADX INFO: renamed from: ВВВ041204120412В, reason: contains not printable characters */
    private static final Logger f392041204120412 = LoggerFactory.getLogger((Class<?>) C0077.class);

    /* JADX INFO: renamed from: В04120412041204120412В, reason: contains not printable characters */
    private final InterfaceC0605 f39304120412041204120412;

    /* JADX INFO: renamed from: В041204120412ВВ0412, reason: contains not printable characters */
    private String f3940412041204120412 = null;

    /* JADX INFO: renamed from: В04120412ВВВ0412, reason: contains not printable characters */
    private final C0074 f395041204120412;

    /* JADX INFO: renamed from: В0412В041204120412В, reason: contains not printable characters */
    private final Queue<C0582> f3960412041204120412;

    /* JADX INFO: renamed from: В0412В0412ВВ0412, reason: contains not printable characters */
    private final InterfaceC0583 f397041204120412;

    /* JADX INFO: renamed from: В0412ВВВВ0412, reason: contains not printable characters */
    private final String f39804120412;

    /* JADX INFO: renamed from: ВВ0412041204120412В, reason: contains not printable characters */
    private final Environment f3990412041204120412;

    /* JADX INFO: renamed from: ВВ04120412ВВ0412, reason: contains not printable characters */
    private ReaderSession f400041204120412;

    /* JADX INFO: renamed from: ВВ0412ВВВ0412, reason: contains not printable characters */
    private final ApplicationProperty[] f40104120412;

    /* JADX INFO: renamed from: ВВВ0412ВВ0412, reason: contains not printable characters */
    private final C0099 f40204120412;

    /* JADX INFO: renamed from: ВВВВВВ0412, reason: contains not printable characters */
    private final MobileKeysCallback f4030412;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήςήςήή$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: ВВВВ0412В0412, reason: contains not printable characters */
        public static final /* synthetic */ int[] f40404120412;

        static {
            int[] iArr = new int[SetupCommandType.values().length];
            f40404120412 = iArr;
            try {
                iArr[SetupCommandType.POLL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f40404120412[SetupCommandType.AKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήςήςήή$ήήήςςήή, reason: contains not printable characters */
    public private static class C0078 extends Exception {

        /* JADX INFO: renamed from: В0412ВВ0412В0412, reason: contains not printable characters */
        private final InternalErrorCode f405041204120412;

        public C0078(String str, InternalErrorCode internalErrorCode) {
            super(str);
            this.f405041204120412 = internalErrorCode;
        }
    }

    public C0077(Queue<C0582> queue, Environment environment, InterfaceC0605 interfaceC0605, String str, MobileKeysCallback mobileKeysCallback, C0074 c0074, InterfaceC0305 interfaceC0305, InterfaceC0583 interfaceC0583, ApplicationProperty... applicationPropertyArr) {
        this.f3960412041204120412 = queue;
        this.f3990412041204120412 = environment;
        this.f39304120412041204120412 = interfaceC0605;
        this.f4030412 = mobileKeysCallback;
        this.f39804120412 = str;
        this.f395041204120412 = c0074;
        this.f397041204120412 = interfaceC0583;
        this.f40104120412 = applicationPropertyArr;
        this.f40204120412 = new C0099(interfaceC0305);
    }

    /* JADX INFO: renamed from: Ё04010401040104010401Ё, reason: contains not printable characters */
    private C0578 m59304010401040104010401() throws C0554 {
        C0582 c0582Poll = this.f3960412041204120412.poll();
        return m6060401(c0582Poll.m2254046C046C046C(), c0582Poll.m2255046C046C(), c0582Poll.m2256046C());
    }

    /* JADX INFO: renamed from: Ё040104010401Ё0401Ё, reason: contains not printable characters */
    private String m5940401040104010401() {
        return C0075.m58504010401040104010401(m60504010401());
    }

    /* JADX INFO: renamed from: Ё04010401Ё04010401Ё, reason: contains not printable characters */
    private C0578 m5950401040104010401() throws C0554, C0078 {
        Map<EndpointApiProperty, String> mapM1211045504550455 = C0308.m1211045504550455(this.f395041204120412, this.f40104120412);
        RedeemInvitationRequest redeemInvitationRequest = new RedeemInvitationRequest();
        redeemInvitationRequest.setInvitationCode(this.f39804120412);
        redeemInvitationRequest.setProperties(mapM1211045504550455);
        InterfaceC0605 interfaceC0605 = this.f39304120412041204120412;
        String strM5940401040104010401 = m5940401040104010401();
        Gson gson = new Gson();
        C0578 c0578Mo2264040A040A040A040A040A = interfaceC0605.mo2264040A040A040A040A040A(strM5940401040104010401, !(gson instanceof Gson) ? gson.toJson(redeemInvitationRequest) : GsonInstrumentation.toJson(gson, redeemInvitationRequest), InterfaceC0605.EnumC0606.f2730043F043F, this.f3940412041204120412);
        this.f40204120412.m679040104010401(c0578Mo2264040A040A040A040A040A.m2251046C046C());
        if (c0578Mo2264040A040A040A040A040A.m2251046C046C() == 404 || c0578Mo2264040A040A040A040A040A.m2251046C046C() == 400) {
            throw new C0078(C0441.m1557040F040F040F040F("A\\!d\u0004oYl\u007f\u007f\u0017LT6_\\!:<\u0002`E\u001a", (char) (C0418.m1516046D046D046D() ^ 1672317488), (char) (C0421.m1523046D046D046D046D() ^ (-2116079628)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))), InternalErrorCode.UNKNOWN_INVITATION_CODE);
        }
        return c0578Mo2264040A040A040A040A040A;
    }

    /* JADX INFO: renamed from: Ё0401Ё040104010401Ё, reason: contains not printable characters */
    private SetupAcknowledge m5960401040104010401(SetupCommand setupCommand, int i) {
        int iOrdinal = setupCommand.getCommandType().ordinal();
        if (iOrdinal == 1) {
            m59904010401(setupCommand);
            return new SetupAcknowledge().withCommandStatus(CommandStatus.OK);
        }
        if (iOrdinal == 3) {
            return m604040104010401((AkeCommand) setupCommand, i);
        }
        throw new IllegalArgumentException(GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("<TQIQFQIS\u000eT_XWNZ[\u0016mqcW/\u0014", (char) (C0419.m1520046D046D046D() ^ 402053438), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)))).append(setupCommand.getCommandType()).toString());
    }

    /* JADX INFO: renamed from: Ё0401Ё0401Ё0401Ё, reason: contains not printable characters */
    private void m597040104010401(int i) {
        try {
            ReaderSession readerSession = this.f400041204120412;
            if (readerSession == null || !readerSession.isSessionOpen()) {
                return;
            }
            this.f400041204120412.close();
        } catch (Exception e) {
            this.f40204120412.m677040104010401(new ApiException(InternalErrorCode.UNKNOWN_ERROR, e), i);
        }
    }

    /* JADX INFO: renamed from: Ё0401ЁЁ04010401Ё, reason: contains not printable characters */
    private C0573 m598040104010401(InternalErrorCode internalErrorCode, Exception exc, int i) {
        ApiException apiException = new ApiException(internalErrorCode, exc);
        this.f40204120412.m677040104010401(apiException, i);
        return new C0573(this.f4030412, apiException);
    }

    /* JADX INFO: renamed from: Ё0401ЁЁЁЁ0401, reason: contains not printable characters */
    private void m59904010401(SetupCommand setupCommand) {
        try {
            Thread.sleep(((PollForMoreData) setupCommand).getPollIntervalMillis());
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: ЁЁ0401040104010401Ё, reason: contains not printable characters */
    private EndpointInfo m6000401040104010401(C0514 c0514) {
        try {
            return new C0546(c0514, this.f397041204120412, this.f3990412041204120412).m2132046C046C046C();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ЁЁ04010401Ё0401Ё, reason: contains not printable characters */
    private String m601040104010401(String str) {
        return C0075.m59104010401(m60504010401(), str);
    }

    /* JADX INFO: renamed from: ЁЁ0401Ё04010401Ё, reason: contains not printable characters */
    private C0578 m602040104010401(C0578 c0578, int i) throws C0554, C0078 {
        String json;
        SetupCommand setupCommandM636040104010401 = C0087.m636040104010401(c0578.m2252046C());
        try {
            SetupAcknowledge setupAcknowledgeM5960401040104010401 = m5960401040104010401(setupCommandM636040104010401, i);
            setupAcknowledgeM5960401040104010401.setInvitationCode(this.f39804120412);
            String strM601040104010401 = m601040104010401(setupCommandM636040104010401.getCommandId());
            Gson gson = new Gson();
            if (gson instanceof Gson) {
                json = GsonInstrumentation.toJson(gson, setupAcknowledgeM5960401040104010401);
            } else {
                json = gson.toJson(setupAcknowledgeM5960401040104010401);
            }
            C0578 c0578M6060401 = m6060401(strM601040104010401, json, InterfaceC0605.EnumC0606.f2728043F043F043F);
            this.f40204120412.m68204010401(setupCommandM636040104010401, c0578M6060401.m2251046C046C());
            return c0578M6060401;
        } catch (ApiException e) {
            SetupAcknowledge setupAcknowledgeWithCommandStatus = new SetupAcknowledge().withCommandStatus(CommandStatus.FAILED);
            setupAcknowledgeWithCommandStatus.setInvitationCode(this.f39804120412);
            String strM601040104010402 = m601040104010401(setupCommandM636040104010401.getCommandId());
            Gson gson2 = new Gson();
            this.f40204120412.m678040104010401(setupCommandM636040104010401, e.getErrorCode(), m6060401(strM601040104010402, !(gson2 instanceof Gson) ? gson2.toJson(setupAcknowledgeWithCommandStatus) : GsonInstrumentation.toJson(gson2, setupAcknowledgeWithCommandStatus), InterfaceC0605.EnumC0606.f2728043F043F043F).m2251046C046C());
            throw new C0078(e.getMessage(), e.getErrorCode());
        }
    }

    /* JADX INFO: renamed from: ЁЁ0401ЁЁЁ0401, reason: contains not printable characters */
    private C0578 m60304010401() throws C0554, C0078 {
        return this.f3960412041204120412.isEmpty() ? m5950401040104010401() : m59304010401040104010401();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ЁЁЁ040104010401Ё, reason: contains not printable characters */
    private SetupAcknowledge m604040104010401(AkeCommand akeCommand, int i) throws ApiException {
        ReaderSession readerSession = this.f400041204120412;
        if (readerSession == null || !readerSession.isSessionOpen()) {
            this.f400041204120412 = this.f395041204120412.m58204550455045504550455().m1979046C046C046C(SeosConstants.getSeosAppletAid(), false);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = akeCommand.getCommands().iterator();
        while (it.hasNext()) {
            ApduResult apduResultProcess = this.f400041204120412.process(ApduCommand.parseHexString((String) it.next()));
            if (!apduResultProcess.isValidStatus()) {
                throw new ApiException(InternalErrorCode.SECURE_ELEMENT_ERROR);
            }
            arrayList.add(apduResultProcess.toHexString());
        }
        if (!akeCommand.isKeepSession()) {
            m597040104010401(i);
        }
        SetupAcknowledge setupAcknowledge = new SetupAcknowledge();
        setupAcknowledge.setCommandStatus(CommandStatus.OK);
        setupAcknowledge.setResponseApdus(arrayList);
        return setupAcknowledge;
    }

    /* JADX INFO: renamed from: ЁЁЁЁ04010401Ё, reason: contains not printable characters */
    private String m60504010401() {
        return this.f3990412041204120412.url();
    }

    /* JADX INFO: renamed from: ЁЁЁЁЁЁ0401, reason: contains not printable characters */
    private C0578 m6060401(String str, String str2, InterfaceC0605.EnumC0606 enumC0606) throws C0554 {
        this.f3960412041204120412.add(new C0582(str, str2, enumC0606));
        C0578 c0578Mo2264040A040A040A040A040A = this.f39304120412041204120412.mo2264040A040A040A040A040A(str, str2, enumC0606, this.f3940412041204120412);
        this.f3960412041204120412.clear();
        return c0578Mo2264040A040A040A040A040A;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x011f: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:50:0x011f */
    @Override // p000.InterfaceC0195
    /* JADX INFO: renamed from: ї04570457їїї0457 */
    public InterfaceC0208 mo562045704570457() throws Throwable {
        int i;
        Exception e;
        Exception e2;
        C0078 e3;
        Throwable th;
        int i2;
        int i3 = 0;
        try {
            try {
                String strMo2224044504450445 = this.f395041204120412.m58304550455045504550455().mo2224044504450445();
                this.f3940412041204120412 = strMo2224044504450445;
                if (strMo2224044504450445 == null) {
                    this.f3940412041204120412 = this.f395041204120412.m58304550455045504550455().mo22350445();
                }
                C0578 c0578M60304010401 = m60304010401();
                i = 1;
                while (c0578M60304010401.m2253046C() && c0578M60304010401.m2250046C046C()) {
                    try {
                        c0578M60304010401 = m602040104010401(c0578M60304010401, i);
                        i++;
                    } catch (C0078 e4) {
                        e3 = e4;
                        C0573 c0573M598040104010401 = m598040104010401(e3.f405041204120412, e3, i);
                        m597040104010401(i);
                        return c0573M598040104010401;
                    } catch (C0554 e5) {
                        e2 = e5;
                        C0573 c0573M598040104010402 = m598040104010401(InternalErrorCode.SERVER_COMMUNICATION_FAILED, e2, i);
                        m597040104010401(i);
                        return c0573M598040104010402;
                    } catch (Exception e6) {
                        e = e6;
                        C0573 c0573M598040104010403 = m598040104010401(InternalErrorCode.UNKNOWN_ERROR, e, i);
                        m597040104010401(i);
                        return c0573M598040104010403;
                    } catch (Throwable th2) {
                        th = th2;
                        m597040104010401(i);
                        throw th;
                    }
                }
                if (!c0578M60304010401.m2253046C()) {
                    ApiException apiException = new ApiException(InternalErrorCode.fromStatusCode(c0578M60304010401.m2251046C046C()), C0441.m1559040F040F040F("\u001f3@E6EGs;7@D>>zSFRG\u007fTVDXZY\u0007KXNP\f", (char) (C0419.m1520046D046D046D() ^ 402053629), (char) (C0418.m1516046D046D046D() ^ 1672317490)) + c0578M60304010401.m2251046C046C() + C0441.m1559040F040F040F("\u0012\u0005FRFZ\u001a~", (char) (C0418.m1516046D046D046D() ^ 1672317624), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))) + c0578M60304010401.m2252046C());
                    this.f40204120412.m677040104010401(apiException, i);
                    C0573 c0573 = new C0573(this.f4030412, apiException);
                    m597040104010401(i);
                    return c0573;
                }
                EndpointInfo endpointInfoM6000401040104010401 = m6000401040104010401(this.f395041204120412.m58204550455045504550455());
                if (endpointInfoM6000401040104010401 != null) {
                    this.f40204120412.m680040104010401(endpointInfoM6000401040104010401.getServer());
                    this.f397041204120412.mo221304450445044504450445(endpointInfoM6000401040104010401.getSeosId(), System.currentTimeMillis());
                    this.f397041204120412.mo221104450445044504450445(endpointInfoM6000401040104010401.getDirectDownloadURL());
                }
                this.f397041204120412.mo22280445044504450445(null);
                this.f40204120412.m68104010401();
                C0573 c0574 = new C0573(this.f4030412);
                m597040104010401(i);
                return c0574;
            } catch (Throwable th3) {
                th = th3;
                i3 = i2;
                Throwable th4 = th;
                i = i3;
                th = th4;
                m597040104010401(i);
                throw th;
            }
        } catch (C0078 e7) {
            i = 0;
            e3 = e7;
        } catch (C0554 e8) {
            i = 0;
            e2 = e8;
        } catch (Exception e9) {
            i = 0;
            e = e9;
        } catch (Throwable th5) {
            th = th5;
            Throwable th6 = th;
            i = i3;
            th = th6;
            m597040104010401(i);
            throw th;
        }
    }
}
