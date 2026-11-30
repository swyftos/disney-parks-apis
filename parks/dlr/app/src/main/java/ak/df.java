package ak;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class df extends mi {

    @NotNull
    public final bj.a c;

    @NotNull
    public final cj.c d;

    public df(fj.e eVar, zi.b bVar) {
        bj.a aVar = new bj.a();
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        super(eVar, bVar);
        this.c = aVar;
        this.d = new cj.c("TelemetryQASubscriber");
    }

    @Override // ak.mi
    @NotNull
    public final JSONObject a(@NotNull rf rfVar) {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        return rfVar.a;
    }

    @Override // ak.mi
    @NotNull
    public final JSONObject b(@NotNull rf rfVar) {
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        Intrinsics.checkNotNullParameter(rfVar, "telemetryReport");
        JSONObject jSONObject = rfVar.a;
        String string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(string, "subscriberData.toString()");
        bj.d dVarG = bj.a.g(this.c, gj.v.d(gj.v.a, null, true, 1, null), string, null, 4, null);
        if (dVarG.p()) {
            this.d.k("Telemetry report successfully sent to Qa server: " + jSONObject);
            return jSONObject;
        }
        this.d.k("Could not send the telemetry report to Qa server: " + dVarG.getStatus() + '|' + dVarG.getStringResponse());
        return jSONObject;
    }
}
