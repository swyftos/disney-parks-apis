package A8;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TicketQRScanScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"LA8/e0;", "Lw8/a;", "<init>", "()V", "c", "f", "g", "e", "d", "a", "b", "LA8/e0$a;", "LA8/e0$b;", "LA8/e0$c;", "LA8/e0$d;", "LA8/e0$e;", "LA8/e0$f;", "LA8/e0$g;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class e0 implements p066w8.a {

    /* JADX INFO: compiled from: TicketQRScanScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/e0$a;", "LA8/e0;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends e0 {
        public static final a a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TicketQRScanScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/e0$b;", "LA8/e0;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends e0 {
        public static final b a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.e0$c, reason: from toString */
    /* JADX INFO: compiled from: TicketQRScanScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/e0$c;", "LA8/e0;", "LG7/f;", "qPlatformLicenseResponse", "<init>", "(LG7/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/f;", "()LG7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class QPlatformLicenseFetched extends e0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.f qPlatformLicenseResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QPlatformLicenseFetched(G7.f qPlatformLicenseResponse) {
            super(null);
            C1346t.f(qPlatformLicenseResponse, "qPlatformLicenseResponse");
            this.qPlatformLicenseResponse = qPlatformLicenseResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.f getQPlatformLicenseResponse() {
            return this.qPlatformLicenseResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QPlatformLicenseFetched) && C1346t.a(this.qPlatformLicenseResponse, ((QPlatformLicenseFetched) other).qPlatformLicenseResponse);
        }

        public int hashCode() {
            return this.qPlatformLicenseResponse.hashCode();
        }

        public String toString() {
            return "QPlatformLicenseFetched(qPlatformLicenseResponse=" + this.qPlatformLicenseResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.e0$d, reason: from toString */
    /* JADX INFO: compiled from: TicketQRScanScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/e0$d;", "LA8/e0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ignoredActionsError", "<init>", "(Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketRelatedDataFetched extends e0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Exception ignoredActionsError;

        public TicketRelatedDataFetched(Exception exc) {
            super(null);
            this.ignoredActionsError = exc;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getIgnoredActionsError() {
            return this.ignoredActionsError;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketRelatedDataFetched) && C1346t.a(this.ignoredActionsError, ((TicketRelatedDataFetched) other).ignoredActionsError);
        }

        public int hashCode() {
            Exception exc = this.ignoredActionsError;
            if (exc == null) {
                return 0;
            }
            return exc.hashCode();
        }

        public String toString() {
            return "TicketRelatedDataFetched(ignoredActionsError=" + this.ignoredActionsError + ")";
        }
    }

    /* JADX INFO: renamed from: A8.e0$e, reason: from toString */
    /* JADX INFO: compiled from: TicketQRScanScreenAction.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012 \u0010\u0007\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R1\u0010\u0007\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"LA8/e0$e;", "LA8/e0;", "Lza/v;", "Ljava/util/Date;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "registeredInfo", "<init>", "(Lza/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lza/v;", "()Lza/v;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class UpdateSucceededTakeIn extends e0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final p079za.v<Date, String, Exception> registeredInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public UpdateSucceededTakeIn(p079za.v<? extends Date, String, ? extends Exception> registeredInfo) {
            super(null);
            C1346t.f(registeredInfo, "registeredInfo");
            this.registeredInfo = registeredInfo;
        }

        public final p079za.v<Date, String, Exception> a() {
            return this.registeredInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateSucceededTakeIn) && C1346t.a(this.registeredInfo, ((UpdateSucceededTakeIn) other).registeredInfo);
        }

        public int hashCode() {
            return this.registeredInfo.hashCode();
        }

        public String toString() {
            return "UpdateSucceededTakeIn(registeredInfo=" + this.registeredInfo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.e0$f, reason: from toString */
    /* JADX INFO: compiled from: TicketQRScanScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"LA8/e0$f;", "LA8/e0;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "Lp8/s;", "validateResult", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Lp8/s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "b", "Lp8/s;", "()Lp8/s;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class UpdateTicketInfo extends e0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TicketInfoV7 ticketInfo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final p8.s validateResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateTicketInfo(TicketInfoV7 ticketInfo, p8.s validateResult) {
            super(null);
            C1346t.f(ticketInfo, "ticketInfo");
            C1346t.f(validateResult, "validateResult");
            this.ticketInfo = ticketInfo;
            this.validateResult = validateResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketInfoV7 getTicketInfo() {
            return this.ticketInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final p8.s getValidateResult() {
            return this.validateResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateTicketInfo)) {
                return false;
            }
            UpdateTicketInfo updateTicketInfo = (UpdateTicketInfo) other;
            return C1346t.a(this.ticketInfo, updateTicketInfo.ticketInfo) && this.validateResult == updateTicketInfo.validateResult;
        }

        public int hashCode() {
            return (this.ticketInfo.hashCode() * 31) + this.validateResult.hashCode();
        }

        public String toString() {
            return "UpdateTicketInfo(ticketInfo=" + this.ticketInfo + ", validateResult=" + this.validateResult + ")";
        }
    }

    /* JADX INFO: renamed from: A8.e0$g, reason: from toString */
    /* JADX INFO: compiled from: TicketQRScanScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/e0$g;", "LA8/e0;", "Lp8/s;", "validateResult", "<init>", "(Lp8/s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lp8/s;", "()Lp8/s;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class UpdateValidateResult extends e0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final p8.s validateResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateValidateResult(p8.s validateResult) {
            super(null);
            C1346t.f(validateResult, "validateResult");
            this.validateResult = validateResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final p8.s getValidateResult() {
            return this.validateResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateValidateResult) && this.validateResult == ((UpdateValidateResult) other).validateResult;
        }

        public int hashCode() {
            return this.validateResult.hashCode();
        }

        public String toString() {
            return "UpdateValidateResult(validateResult=" + this.validateResult + ")";
        }
    }

    public /* synthetic */ e0(C1338k c1338k) {
        this();
    }

    private e0() {
    }
}
