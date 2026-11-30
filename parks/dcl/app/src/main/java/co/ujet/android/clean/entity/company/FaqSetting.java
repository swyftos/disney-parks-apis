package co.ujet.android.clean.entity.company;

import android.text.TextUtils;
import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class FaqSetting {

    @SerializedName("enabled")
    private boolean isEnabled;

    @SerializedName("url")
    private String url;

    @Keep
    public FaqSetting() {
    }

    public final String a() {
        String str;
        String str2 = this.url;
        if (str2 != null) {
            String strTrim = str2.trim();
            this.url = strTrim;
            if (strTrim.startsWith("http")) {
                str = this.url;
            } else {
                str = "http://" + this.url;
            }
            this.url = str;
        }
        return this.url;
    }

    public final boolean b() {
        return this.isEnabled && !TextUtils.isEmpty(this.url);
    }
}
