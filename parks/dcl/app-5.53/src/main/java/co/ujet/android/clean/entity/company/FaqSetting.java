package co.ujet.android.clean.entity.company;

import android.text.TextUtils;
import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
