package co.ujet.android.clean.entity.inappivrcall;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InAppIvrCallArgs {

    @SerializedName("call_id")
    private int callId;

    @SerializedName("link")
    private boolean isStartedFromLink;

    @Keep
    public InAppIvrCallArgs() {
    }

    public final int a() {
        return this.callId;
    }

    public final boolean b() {
        return this.isStartedFromLink;
    }

    public InAppIvrCallArgs(int i, boolean z) {
        this.callId = i;
        this.isStartedFromLink = z;
    }
}
