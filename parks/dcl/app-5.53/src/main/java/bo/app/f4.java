package bo.app;

import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class f4 extends j {
    public static final a k = new a(null);
    private final boolean j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x1 a(String str, String str2, String str3) throws JSONException {
            Intrinsics.checkNotNullParameter(str, "campaignId");
            Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.TrackingKeys.ACTION_ID);
            Intrinsics.checkNotNullParameter(str3, "actionType");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", str);
            jSONObject.put("a", str2);
            return new f4(h1.PUSH_ACTION_BUTTON_CLICKED, jSONObject, str3, null);
        }

        private a() {
        }
    }

    public /* synthetic */ f4(h1 h1Var, JSONObject jSONObject, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(h1Var, jSONObject, str);
    }

    public final boolean x() {
        return this.j;
    }

    private f4(h1 h1Var, JSONObject jSONObject, String str) {
        super(h1Var, jSONObject, 0.0d, (String) null, 12, (DefaultConstructorMarker) null);
        this.j = Intrinsics.areEqual(str, "ab_none");
    }
}
