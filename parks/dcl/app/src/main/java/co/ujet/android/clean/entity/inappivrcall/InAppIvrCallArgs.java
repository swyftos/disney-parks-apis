package co.ujet.android.clean.entity.inappivrcall;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;

/* JADX INFO: loaded from: classes2.dex */
public class InAppIvrCallArgs {

    @SerializedName("call_id")
    private int callId;

    @SerializedName(AnalyticsConstants.LINK)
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
