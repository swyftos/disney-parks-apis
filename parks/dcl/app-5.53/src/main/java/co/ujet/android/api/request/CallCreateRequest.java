package co.ujet.android.api.request;

import co.ujet.android.api.lib.b;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\f\r\u000eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000f"}, d2 = {"Lco/ujet/android/api/request/CallCreateRequest;", "", "Lco/ujet/android/api/request/CallCreateRequest$Call;", "call", "Lco/ujet/android/api/request/CallCreateRequest$Call;", "", "phoneNumber", "Ljava/lang/String;", "", "verifiable", "Z", "cobrowsable", "Call", "Companion", "CustomData", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallCreateRequest {

    @SerializedName("call")
    private Call call = new Call();

    @SerializedName("cobrowsable")
    private boolean cobrowsable;

    @SerializedName("phone_number")
    private String phoneNumber;

    @SerializedName("verifiable")
    private boolean verifiable;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\t\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR$\u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b\t\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lco/ujet/android/api/request/CallCreateRequest$Call;", "", "<init>", "()V", "", "callType", "Ljava/lang/String;", "getCallType", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "", "menuId", "Ljava/lang/Integer;", "getMenuId", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "scheduledAt", "getScheduledAt", "d", "voicemailReason", "getVoicemailReason", "f", "voipProvider", "getVoipProvider", "g", "language", "getLanguage", "b", "ticketId", "getTicketId", "e", "recordingPermission", "getRecordingPermission", AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "Lco/ujet/android/api/request/CallCreateRequest$CustomData;", "customData", "Lco/ujet/android/api/request/CallCreateRequest$CustomData;", "()Lco/ujet/android/api/request/CallCreateRequest$CustomData;", "setCustomData", "(Lco/ujet/android/api/request/CallCreateRequest$CustomData;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Call {

        @SerializedName("type")
        private String callType;

        @SerializedName("custom_data")
        private CustomData customData = new CustomData();

        @SerializedName("lang")
        private String language;

        @SerializedName("menu_id")
        private Integer menuId;

        @SerializedName("recording_permission")
        private String recordingPermission;

        @SerializedName("scheduled_at")
        private String scheduledAt;

        @SerializedName("ticket_id")
        private String ticketId;

        @SerializedName("voicemail_reason")
        private String voicemailReason;

        @SerializedName("voip_provider")
        private String voipProvider;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CustomData getCustomData() {
            return this.customData;
        }

        public final void b(String str) {
            this.language = str;
        }

        public final void c(String str) {
            this.recordingPermission = str;
        }

        public final void d(String str) {
            this.scheduledAt = str;
        }

        public final void e(String str) {
            this.ticketId = str;
        }

        public final void f(String str) {
            this.voicemailReason = str;
        }

        public final void g(String str) {
            this.voipProvider = str;
        }

        public final String toString() {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            return b.a(new Object[]{Call.class.getSimpleName(), this.menuId, this.callType, this.voicemailReason, this.voipProvider, this.language, this.scheduledAt, this.ticketId}, 8, Locale.ENGLISH, "%s{menuId=%d, type=%s, voicemail=%s, voip=%s, lang=%s, scheduled=%s, ticketId=%s}", "format(...)");
        }

        public final void a(String str) {
            this.callType = str;
        }

        public final void a(Integer num) {
            this.menuId = num;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/request/CallCreateRequest$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR<\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\t\u0010\u0010¨\u0006\u0011"}, d2 = {"Lco/ujet/android/api/request/CallCreateRequest$CustomData;", "", "<init>", "()V", "", "signedCustomData", "Ljava/lang/String;", "getSignedCustomData", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "", "unsignedCustomData", "Ljava/util/Map;", "getUnsignedCustomData", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class CustomData {

        @SerializedName("signed")
        private String signedCustomData;

        @SerializedName("unsigned")
        private Map<String, ? extends Map<String, ? extends Object>> unsignedCustomData;

        public final void a(String str) {
            this.signedCustomData = str;
        }

        public final void a(Map map) {
            this.unsignedCustomData = map;
        }
    }

    public final String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return b.a(new Object[]{"CallCreateRequest", Boolean.valueOf(this.verifiable), Boolean.valueOf(this.phoneNumber != null), Boolean.valueOf(this.cobrowsable), this.call}, 5, Locale.ENGLISH, "%s{verifiable=%s, phoneNumber=%s, cobrowsable=%s, call=%s}", "format(...)");
    }
}
