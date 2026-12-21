package co.ujet.android.clean.entity.audiblemessages;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AudibleMessages {

    @SerializedName("after_hours.header")
    private AudibleMessage afterHoursHeader;

    @SerializedName("after_hours.message")
    private AudibleMessage afterHoursMessage;

    @SerializedName("call.connecting")
    private AudibleMessage connecting;

    @SerializedName("call.holding")
    private AudibleMessage holding;

    @SerializedName("pre_session_smart_action.header.description")
    private AudibleMessage psaDescription;

    @SerializedName("pre_session_smart_action.header.title")
    private AudibleMessage psaTitle;

    @SerializedName("call.record_a_call")
    private AudibleMessage recording;

    @SerializedName("call.waiting")
    private AudibleMessage waiting;

    public static class AudibleMessage {

        @SerializedName("audio_url")
        private String audioUrl;

        @SerializedName(MessagingConstants.ContentCard.UIKeys.TEXT)
        private String text;

        @SerializedName("type")
        private String type;

        public final String a() {
            return this.audioUrl;
        }

        public final String b() {
            return this.text;
        }
    }

    public final AudibleMessage a() {
        return this.afterHoursHeader;
    }

    public final AudibleMessage b() {
        return this.afterHoursMessage;
    }

    public final AudibleMessage c() {
        return this.connecting;
    }

    public final AudibleMessage d() {
        return this.holding;
    }

    public final AudibleMessage e() {
        return this.psaDescription;
    }

    public final AudibleMessage f() {
        return this.psaTitle;
    }

    public final AudibleMessage g() {
        return this.recording;
    }

    public final AudibleMessage h() {
        return this.waiting;
    }
}
