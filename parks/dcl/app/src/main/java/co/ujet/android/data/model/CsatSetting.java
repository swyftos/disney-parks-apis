package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class CsatSetting {

    @SerializedName("enabled")
    private boolean enabled;

    @SerializedName("feedback_enabled")
    private boolean feedbackEnabled;

    public CsatSetting() {
    }

    public final boolean a() {
        return this.enabled;
    }

    public final boolean b() {
        return this.feedbackEnabled;
    }

    public CsatSetting(boolean z) {
        this.enabled = z;
    }
}
