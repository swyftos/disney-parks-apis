package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
