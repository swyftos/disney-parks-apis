package yj;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class t9 extends mi {
    public final zi.a c;
    public final aj.c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(zi.a aVar, dj.e eVar, xi.b bVar) {
        super(eVar, bVar);
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.c = aVar;
        this.d = new aj.c("TelemetryDCMonitorSubscriber");
    }

    @Override // yj.mi
    public final JSONObject b(rf rfVar) {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = a(rfVar);
            c(jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            wd.a(this.d, "cannot add header to telemetry report", e);
            return jSONObject;
        }
    }

    public final void c(JSONObject jSONObject) {
        String string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(string, "subscriberData.toString()");
        zi.d dVarG = zi.a.g(this.c, ej.v.d(ej.v.a, null, false, 3, null), string, null, 4, null);
        if (dVarG.p()) {
            this.d.f("Telemetry report successfully sent to DC monitor: " + jSONObject);
            return;
        }
        this.d.f("Could not send the telemetry report to DC monitor: " + dVarG.getStatus() + '|' + dVarG.getStringResponse());
    }
}
