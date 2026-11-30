package p000;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.ProgressType;
import com.assaabloy.mobilekeys.api.secureelement.AsynchronousUninstallParameters;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import com.assaabloy.mobilekeys.endpointApi.dto.CommandStatus;
import com.assaabloy.mobilekeys.endpointApi.dto.SeosAcknowledgement;
import com.assaabloy.mobilekeys.endpointApi.dto.SeosCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.SeosCommandType;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.Collections;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏϏϏϏϏ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0277 extends AbstractC0067 {

    /* JADX INFO: renamed from: В04120412ВВВВ, reason: contains not printable characters */
    private final InterfaceC0583 f91304120412;

    /* JADX INFO: renamed from: В0412ВВВВВ, reason: contains not printable characters */
    public final String f9140412;

    /* JADX INFO: renamed from: ВВ0412ВВВВ, reason: contains not printable characters */
    private final C0514 f9150412;

    /* JADX INFO: renamed from: ВВВ0412ВВВ, reason: contains not printable characters */
    private final InterfaceC0305 f9160412;

    /* JADX INFO: renamed from: ЯЯ042F042F042F042F042F, reason: contains not printable characters */
    public final String f917042F042F042F042F042F;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏϏϏϏϏ$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: В0412В0412ВВВ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f91804120412;

        static {
            int[] iArr = new int[SeosCommandType.values().length];
            f91804120412 = iArr;
            try {
                iArr[SeosCommandType.ISSUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91804120412[SeosCommandType.REVOKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91804120412[SeosCommandType.UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f91804120412[SeosCommandType.UNINSTALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public AbstractC0277(String str, String str2, InterfaceC0583 interfaceC0583, InterfaceC0605 interfaceC0605, C0514 c0514, MobileKeysCallback mobileKeysCallback, InterfaceC0305 interfaceC0305) {
        super(interfaceC0605, mobileKeysCallback);
        this.f917042F042F042F042F042F = str;
        this.f9140412 = str2;
        this.f91304120412 = interfaceC0583;
        this.f9150412 = c0514;
        this.f9160412 = interfaceC0305;
    }

    /* JADX INFO: renamed from: ѕ04550455ѕ045504550455, reason: contains not printable characters */
    private void m116604550455045504550455(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: ѕ0455ѕѕ045504550455, reason: contains not printable characters */
    private void m11670455045504550455(SeosCommandType seosCommandType) {
        InterfaceC0305 interfaceC0305;
        InterfaceC0309 c0311;
        int iOrdinal = seosCommandType.ordinal();
        if (iOrdinal == 0) {
            interfaceC0305 = this.f9160412;
            c0311 = new C0311();
        } else if (iOrdinal == 1) {
            interfaceC0305 = this.f9160412;
            c0311 = new C0306();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            interfaceC0305 = this.f9160412;
            c0311 = new C0320();
        }
        interfaceC0305.mo1160047104710471(c0311);
    }

    /* JADX INFO: renamed from: ѕѕѕ0455ѕ04550455, reason: contains not printable characters */
    private String m1168045504550455(String str) {
        return C0075.m5870401040104010401(this.f917042F042F042F042F042F, this.f9140412, str);
    }

    /* JADX INFO: renamed from: ѕ045504550455ѕ04550455, reason: contains not printable characters */
    public String m116904550455045504550455() {
        return this.f9140412;
    }

    @Override // p000.AbstractC0067
    /* JADX INFO: renamed from: ѕ04550455ѕѕ04550455 */
    public void mo5600455045504550455() {
        this.f91304120412.mo221304450445044504450445(this.f9140412, System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: ѕ0455ѕ0455ѕ04550455, reason: contains not printable characters */
    public String m11700455045504550455() {
        return this.f91304120412.mo2224044504450445();
    }

    /* JADX INFO: renamed from: ѕѕ04550455ѕ04550455, reason: contains not printable characters */
    public String m11710455045504550455() {
        return this.f917042F042F042F042F042F;
    }

    @Override // p000.AbstractC0067
    /* JADX INFO: renamed from: ѕѕ0455ѕ045504550455 */
    public abstract C0578 mo5550455045504550455(InterfaceC0605 interfaceC0605) throws C0554;

    @Override // p000.AbstractC0067
    /* JADX INFO: renamed from: ѕѕѕѕ045504550455 */
    public AbstractC0067.C0069 mo561045504550455(String str) throws AbstractC0067.C0068 {
        Gson gson = new Gson();
        SeosCommand seosCommand = (SeosCommand) (!(gson instanceof Gson) ? gson.fromJson(str, SeosCommand.class) : GsonInstrumentation.fromJson(gson, str, SeosCommand.class));
        m5590401040104010401(ProgressType.fromCommandType(seosCommand.getSeosCommandType()));
        String strM1168045504550455 = m1168045504550455(seosCommand.getCommandId());
        if (seosCommand.getSeosCommandType() == SeosCommandType.POLL) {
            m116604550455045504550455(seosCommand.getPollIntervalMillis());
            SeosAcknowledgement seosAcknowledgementWithResponseApdus = new SeosAcknowledgement().withCommandStatus(CommandStatus.OK).withResponseApdus(Collections.emptyList());
            Gson gson2 = new Gson();
            return new AbstractC0067.C0069(!(gson2 instanceof Gson) ? gson2.toJson(seosAcknowledgementWithResponseApdus) : GsonInstrumentation.toJson(gson2, seosAcknowledgementWithResponseApdus), strM1168045504550455, m11700455045504550455());
        }
        SeosAcknowledgement seosAcknowledgementWithResponseApdus2 = new SeosAcknowledgement().withCommandStatus(CommandStatus.OK).withResponseApdus(this.f9150412.m1977046C046C046C046C(C0521.m2008046C(seosCommand.getSnmpApdus())).m1935046C046C());
        if (seosCommand.getSeosCommandType() == SeosCommandType.UNINSTALL) {
            C0514 c0514 = this.f9150412;
            Gson gson3 = new Gson();
            SecureElementConnection.UninstallResult uninstallResultM1976046C046C046C = c0514.m1976046C046C046C(new AsynchronousUninstallParameters(strM1168045504550455, !(gson3 instanceof Gson) ? gson3.toJson(seosAcknowledgementWithResponseApdus2) : GsonInstrumentation.toJson(gson3, seosAcknowledgementWithResponseApdus2)));
            if (uninstallResultM1976046C046C046C == SecureElementConnection.UninstallResult.ASYNCHRONOUS) {
                throw new AbstractC0067.C0068(C0441.m1557040F040F040F040F("\u000fBI?5;FDDFMLyPJFLRTBNO", (char) (C0420.m1522046D046D() ^ 831683016), (char) (C0419.m1520046D046D046D() ^ 402053409), (char) (C0419.m1520046D046D046D() ^ 402053599)), null);
            }
            if (uninstallResultM1976046C046C046C != SecureElementConnection.UninstallResult.OK) {
                seosAcknowledgementWithResponseApdus2.setCommandStatus(CommandStatus.FAILED);
            }
        }
        m11670455045504550455(seosCommand.getSeosCommandType());
        Gson gson4 = new Gson();
        return new AbstractC0067.C0069(!(gson4 instanceof Gson) ? gson4.toJson(seosAcknowledgementWithResponseApdus2) : GsonInstrumentation.toJson(gson4, seosAcknowledgementWithResponseApdus2), strM1168045504550455, m11700455045504550455());
    }
}
