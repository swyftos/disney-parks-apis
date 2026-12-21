package bo.app;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class i4 extends j {
    public static final a j = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i4 a(String str) throws JSONException {
            Intrinsics.checkNotNullParameter(str, "campaignId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", str);
            return new i4(h1.PUSH_CLICKED, jSONObject, null);
        }

        private a() {
        }

        public final String a(x1 x1Var) throws JSONException {
            Intrinsics.checkNotNullParameter(x1Var, TextModalViewModel.CODE_POINT_EVENT);
            String string = x1Var.q().getString("cid");
            Intrinsics.checkNotNullExpressionValue(string, "event.data.getString(IBrazeEvent.DATA_CAMPAIGN_ID)");
            return string;
        }
    }

    public /* synthetic */ i4(h1 h1Var, JSONObject jSONObject, DefaultConstructorMarker defaultConstructorMarker) {
        this(h1Var, jSONObject);
    }

    private i4(h1 h1Var, JSONObject jSONObject) {
        super(h1Var, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
    }
}
