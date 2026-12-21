package co.ujet.android.clean.entity.menu.setting;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AfterHoursMenuSetting {

    @SerializedName("message")
    private Message message;

    public static class Message {

        @SerializedName("header")
        private String header;

        @SerializedName("customized")
        private boolean isCustomized;

        @SerializedName("enabled")
        private boolean isEnabled;

        @SerializedName(MessagingConstants.ContentCard.UIKeys.TEXT)
        private String text;

        @Keep
        public Message() {
        }

        public final String a() {
            return this.header;
        }

        public final String b() {
            return this.text;
        }

        public final boolean c() {
            return this.isCustomized;
        }

        public final boolean d() {
            return this.isEnabled;
        }
    }

    @Keep
    public AfterHoursMenuSetting() {
    }

    public final Message a() {
        return this.message;
    }
}
