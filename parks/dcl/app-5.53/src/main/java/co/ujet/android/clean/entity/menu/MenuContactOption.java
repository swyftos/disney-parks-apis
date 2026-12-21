package co.ujet.android.clean.entity.menu;

import android.text.TextUtils;
import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MenuContactOption {

    @SerializedName("data")
    private String data;

    @SerializedName("option")
    private String option;

    @Keep
    public MenuContactOption() {
    }

    public final String a() {
        return this.data;
    }

    public final boolean b() {
        return !TextUtils.isEmpty(this.option);
    }

    public final boolean c() {
        return "message".equals(this.option);
    }

    public final boolean d() {
        return "phone".equals(this.option);
    }

    public final boolean e() {
        return "url".equals(this.option);
    }

    public final boolean f() {
        return "voicemail".equals(this.option);
    }
}
