package bo.app;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class j4 extends j {
    private j4(h1 h1Var, JSONObject jSONObject, double d) {
        super(h1Var, jSONObject, d, (String) null, 8, (DefaultConstructorMarker) null);
    }

    public final String x() {
        String string = q().getString("cid");
        Intrinsics.checkNotNullExpressionValue(string, "data.getString(IBrazeEvent.DATA_CAMPAIGN_ID)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j4(String campaignId, long j) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        h1 h1Var = h1.PUSH_DELIVERY_EVENT;
        JSONObject jSONObjectPut = new JSONObject().put("cid", campaignId);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(IBrazeE…_CAMPAIGN_ID, campaignId)");
        this(h1Var, jSONObjectPut, j);
    }
}
