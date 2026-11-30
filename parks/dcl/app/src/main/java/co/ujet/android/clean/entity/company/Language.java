package co.ujet.android.clean.entity.company;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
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
