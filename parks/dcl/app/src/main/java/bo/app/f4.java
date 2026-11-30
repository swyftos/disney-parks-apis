package bo.app;

import com.braze.Constants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends j {
    public static final a k = new a(null);
    private final boolean j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x1 a(String campaignId, String actionId, String actionType) {
            Intrinsics.checkNotNullParameter(campaignId, "campaignId");
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", campaignId);
            jSONObject.put("a", actionId);
            return new f4(h1.PUSH_ACTION_BUTTON_CLICKED, jSONObject, actionType, null);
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
        super(h1Var, jSONObject, FolioConstants.AMOUNT_ZERO, (String) null, 12, (DefaultConstructorMarker) null);
        this.j = Intrinsics.areEqual(str, Constants.BRAZE_PUSH_ACTION_TYPE_NONE);
    }
}
