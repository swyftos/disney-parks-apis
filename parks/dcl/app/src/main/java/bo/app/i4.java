package bo.app;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class i4 extends j {
    public static final a j = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i4 a(String campaignId) {
            Intrinsics.checkNotNullParameter(campaignId, "campaignId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", campaignId);
            return new i4(h1.PUSH_CLICKED, jSONObject, null);
        }

        private a() {
        }

        public final String a(x1 event) {
            Intrinsics.checkNotNullParameter(event, "event");
            String string = event.q().getString("cid");
            Intrinsics.checkNotNullExpressionValue(string, "event.data.getString(IBrazeEvent.DATA_CAMPAIGN_ID)");
            return string;
        }
    }

    public /* synthetic */ i4(h1 h1Var, JSONObject jSONObject, DefaultConstructorMarker defaultConstructorMarker) {
        this(h1Var, jSONObject);
    }

    private i4(h1 h1Var, JSONObject jSONObject) {
        super(h1Var, jSONObject, FolioConstants.AMOUNT_ZERO, (String) null, 12, (DefaultConstructorMarker) null);
    }
}
