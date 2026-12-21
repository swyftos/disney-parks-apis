package co.ujet.android.clean.entity.company;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Language {

    @SerializedName("enabled")
    private boolean enabled;

    @SerializedName("lang")
    private String language;

    @Keep
    public Language() {
    }

    public final String a() {
        return this.language;
    }

    public final boolean b() {
        return this.enabled;
    }

    public Language(String str, boolean z) {
        this.language = str;
        this.enabled = z;
    }
}
