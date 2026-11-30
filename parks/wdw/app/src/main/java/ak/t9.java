package ak;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class t9 extends mi {

    @NotNull
    public final bj.a c;

    @NotNull
    public final cj.c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(@NotNull bj.a aVar, @NotNull fj.e eVar, @NotNull zi.b bVar) {
        super(eVar, bVar);
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.c = aVar;
        this.d = new cj.c("TelemetryDCMonitorSubscriber");
    }

    @Override // ak.mi
    @NotNull
    public final JSONObject b(@NotNull rf rfVar) {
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
        bj.d dVarG = bj.a.g(this.c, gj.v.d(gj.v.a, null, false, 3, null), string, null, 4, null);
        if (dVarG.p()) {
            this.d.f("Telemetry report successfully sent to DC monitor: " + jSONObject);
            return;
        }
        this.d.f("Could not send the telemetry report to DC monitor: " + dVarG.getStatus() + '|' + dVarG.getStringResponse());
    }
}
