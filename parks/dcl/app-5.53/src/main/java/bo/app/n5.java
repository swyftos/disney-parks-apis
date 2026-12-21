package bo.app;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.braze.models.IPutIntoJson;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class n5 implements IPutIntoJson {
    public static final a f = new a(null);
    private final p5 b;
    private final double c;
    private volatile Double d;
    private volatile boolean e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        final /* synthetic */ double b;
        final /* synthetic */ n5 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(double d, n5 n5Var) {
            super(0);
            this.b = d;
            this.c = n5Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "End time '" + this.b + "' for session is less than the start time '" + this.c.x() + "' for this session.";
        }
    }

    static final class c extends Lambda implements Function0 {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Caught exception creating Session Json.";
        }
    }

    public n5(p5 p5Var, double d, Double d2, boolean z) {
        Intrinsics.checkNotNullParameter(p5Var, AssuranceConstants.SocketURLKeys.SESSION_ID);
        this.b = p5Var;
        this.c = d;
        a(d2);
        this.e = z;
    }

    protected void a(Double d) {
        this.d = d;
    }

    public final p5 s() {
        return this.b;
    }

    public String toString() {
        return "\nSession(sessionId=" + this.b + ", startTime=" + this.c + ", endTime=" + w() + ", isSealed=" + this.e + ", duration=" + v() + ')';
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONObject forJsonPut() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session_id", this.b);
            jSONObject.put("start_time", this.c);
            jSONObject.put("is_sealed", this.e);
            if (w() == null) {
                return jSONObject;
            }
            jSONObject.put("end_time", w());
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e, c.b);
            return jSONObject;
        }
    }

    public final long v() {
        Double dW = w();
        if (dW == null) {
            return -1L;
        }
        double dDoubleValue = dW.doubleValue();
        long j = (long) (dDoubleValue - this.c);
        if (j < 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new b(dDoubleValue, this), 2, (Object) null);
        }
        return j;
    }

    public Double w() {
        return this.d;
    }

    public final double x() {
        return this.c;
    }

    public final boolean y() {
        return this.e;
    }

    public final n3 z() {
        return new n3(this.b, this.c, w(), this.e);
    }

    protected final void a(boolean z) {
        this.e = z;
    }

    public n5(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "sessionData");
        p5.a aVar = p5.d;
        String string = jSONObject.getString("session_id");
        Intrinsics.checkNotNullExpressionValue(string, "sessionData.getString(SESSION_ID_KEY)");
        this.b = aVar.a(string);
        this.c = jSONObject.getDouble("start_time");
        this.e = jSONObject.getBoolean("is_sealed");
        a(JsonUtils.getDoubleOrNull(jSONObject, "end_time"));
    }
}
