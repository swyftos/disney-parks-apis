package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000e"}, d2 = {"Lco/ujet/android/api/request/ChatCreateRequest;", "", "<init>", "()V", "Lco/ujet/android/api/request/ChatCreateRequest$Chat;", "chat", "Lco/ujet/android/api/request/ChatCreateRequest$Chat;", "", "verifiable", "Z", "cobrowsable", "Chat", "Companion", "CustomData", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatCreateRequest {

    @SerializedName("chat")
    private Chat chat;

    @SerializedName("cobrowsable")
    private boolean cobrowsable;

    @SerializedName("verifiable")
    private boolean verifiable;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\t\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\t\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lco/ujet/android/api/request/ChatCreateRequest$Chat;", "", "<init>", "()V", "", "menuId", "I", "getMenuId", "()I", "a", "(I)V", "", "language", "Ljava/lang/String;", "getLanguage", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "ticketId", "getTicketId", AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "greeting", "getGreeting", "Lco/ujet/android/api/request/ChatCreateRequest$CustomData;", "customData", "Lco/ujet/android/api/request/ChatCreateRequest$CustomData;", "()Lco/ujet/android/api/request/ChatCreateRequest$CustomData;", "setCustomData", "(Lco/ujet/android/api/request/ChatCreateRequest$CustomData;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Chat {

        @SerializedName("custom_data")
        private CustomData customData = new CustomData();

        @SerializedName("greeting")
        private String greeting;

        @SerializedName("lang")
        private String language;

        @SerializedName("menu_id")
        private int menuId;

        @SerializedName("ticket_id")
        private String ticketId;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CustomData getCustomData() {
            return this.customData;
        }

        public final void b(String str) {
            this.language = str;
        }

        public final void c(String str) {
            this.ticketId = str;
        }

        public final String toString() {
            return "Chat{menuId=" + this.menuId + ", language='" + this.language + "', ticketId='" + this.ticketId + "'}";
        }

        public final void a(String str) {
            this.greeting = str;
        }

        public final void a(int i) {
            this.menuId = i;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/request/ChatCreateRequest$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR<\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\t\u0010\u0010¨\u0006\u0011"}, d2 = {"Lco/ujet/android/api/request/ChatCreateRequest$CustomData;", "", "<init>", "()V", "", "signedCustomData", "Ljava/lang/String;", "getSignedCustomData", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "", "unsignedCustomData", "Ljava/util/Map;", "getUnsignedCustomData", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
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
        return "ChatCreateRequest{chat=" + this.chat + ", verifiable=" + this.verifiable + "}";
    }
}
