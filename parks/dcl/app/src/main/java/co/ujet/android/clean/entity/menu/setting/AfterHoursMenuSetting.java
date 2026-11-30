package co.ujet.android.clean.entity.menu.setting;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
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

        @SerializedName("text")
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
