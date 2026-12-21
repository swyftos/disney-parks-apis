package com.go.disney.disneycruise.dcl_vga.domain;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VgaEvents.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u0001:\u0004\u000e\u000f\u0010\u0011B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u0082\u0001\u0003\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent;", "", "vgaEventName", "", "companyKey", "companyUrl", "configJwtUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVgaEventName", "()Ljava/lang/String;", "getCompanyKey", "getCompanyUrl", "getConfigJwtUrl", "Companion", "DeeplinkClick", "TokenRequest", "VgaError", "Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent$DeeplinkClick;", "Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent$TokenRequest;", "Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent$VgaError;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class VgaEvent {
    private final String companyKey;
    private final String companyUrl;
    private final String configJwtUrl;
    private final String vgaEventName;

    public /* synthetic */ VgaEvent(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4);
    }

    private VgaEvent(String str, String str2, String str3, String str4) {
        this.vgaEventName = str;
        this.companyKey = str2;
        this.companyUrl = str3;
        this.configJwtUrl = str4;
    }

    public final String getVgaEventName() {
        return this.vgaEventName;
    }

    public final String getCompanyKey() {
        return this.companyKey;
    }

    public final String getCompanyUrl() {
        return this.companyUrl;
    }

    public final String getConfigJwtUrl() {
        return this.configJwtUrl;
    }

    /* JADX INFO: compiled from: VgaEvents.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent$DeeplinkClick;", "Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent;", OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, "", "companyKey", "companyUrl", "configJwtUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeeplink", "()Ljava/lang/String;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class DeeplinkClick extends VgaEvent {
        private final String deeplink;

        public final String getDeeplink() {
            return this.deeplink;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeeplinkClick(String str, String str2, String str3, String str4) {
            super("DeeplinkClick", str2, str3, str4, null);
            Intrinsics.checkNotNullParameter(str, OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK);
            Intrinsics.checkNotNullParameter(str2, "companyKey");
            Intrinsics.checkNotNullParameter(str3, "companyUrl");
            Intrinsics.checkNotNullParameter(str4, "configJwtUrl");
            this.deeplink = str;
        }
    }

    /* JADX INFO: compiled from: VgaEvents.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent$TokenRequest;", "Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent;", "payload", "", "statusCode", "responseTime", "companyKey", "companyUrl", "configJwtUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPayload", "()Ljava/lang/String;", "getStatusCode", "getResponseTime", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class TokenRequest extends VgaEvent {
        private final String payload;
        private final String responseTime;
        private final String statusCode;

        public final String getPayload() {
            return this.payload;
        }

        public final String getStatusCode() {
            return this.statusCode;
        }

        public final String getResponseTime() {
            return this.responseTime;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TokenRequest(String str, String str2, String str3, String str4, String str5, String str6) {
            super("TokenRequest", str4, str5, str6, null);
            Intrinsics.checkNotNullParameter(str, "payload");
            Intrinsics.checkNotNullParameter(str2, "statusCode");
            Intrinsics.checkNotNullParameter(str3, "responseTime");
            Intrinsics.checkNotNullParameter(str4, "companyKey");
            Intrinsics.checkNotNullParameter(str5, "companyUrl");
            Intrinsics.checkNotNullParameter(str6, "configJwtUrl");
            this.payload = str;
            this.statusCode = str2;
            this.responseTime = str3;
        }
    }

    /* JADX INFO: compiled from: VgaEvents.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent$VgaError;", "Lcom/go/disney/disneycruise/dcl_vga/domain/VgaEvent;", "errorName", "", "companyKey", "companyUrl", "configJwtUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorName", "()Ljava/lang/String;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class VgaError extends VgaEvent {
        private final String errorName;

        public final String getErrorName() {
            return this.errorName;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VgaError(String str, String str2, String str3, String str4) {
            super("VgaError", str2, str3, str4, null);
            Intrinsics.checkNotNullParameter(str, "errorName");
            Intrinsics.checkNotNullParameter(str2, "companyKey");
            Intrinsics.checkNotNullParameter(str3, "companyUrl");
            Intrinsics.checkNotNullParameter(str4, "configJwtUrl");
            this.errorName = str;
        }
    }
}
