package yj;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class df extends mi {
    public final zi.a c;
    public final aj.c d;

    public df(dj.e eVar, xi.b bVar) {
        zi.a aVar = new zi.a();
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        super(eVar, bVar);
        this.c = aVar;
        this.d = new aj.c("TelemetryQASubscriber");
    }

    @Override // yj.mi
    public final JSONObject a(rf rfVar) {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        return rfVar.a;
    }

    @Override // yj.mi
    public final JSONObject b(rf rfVar) {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        JSONObject jSONObject = rfVar.a;
        String string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(string, "subscriberData.toString()");
        zi.d dVarG = zi.a.g(this.c, ej.v.d(ej.v.a, null, true, 1, null), string, null, 4, null);
        if (dVarG.p()) {
            this.d.k("Telemetry report successfully sent to Qa server: " + jSONObject);
            return jSONObject;
        }
        this.d.k("Could not send the telemetry report to Qa server: " + dVarG.getStatus() + '|' + dVarG.getStringResponse());
        return jSONObject;
    }
}
