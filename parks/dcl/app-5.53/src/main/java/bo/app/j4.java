package bo.app;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class j4 extends j {
    private j4(h1 h1Var, JSONObject jSONObject, double d) {
        super(h1Var, jSONObject, d, (String) null, 8, (DefaultConstructorMarker) null);
    }

    public final String x() throws JSONException {
        String string = q().getString("cid");
        Intrinsics.checkNotNullExpressionValue(string, "data.getString(IBrazeEvent.DATA_CAMPAIGN_ID)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j4(String str, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "campaignId");
        h1 h1Var = h1.PUSH_DELIVERY_EVENT;
        JSONObject jSONObjectPut = new JSONObject().put("cid", str);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(IBrazeE…_CAMPAIGN_ID, campaignId)");
        this(h1Var, jSONObjectPut, j);
    }
}
