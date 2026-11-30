package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nWebViewSessionReplayEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewSessionReplayEventProcessor.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/webview/WebViewSessionReplayEventProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class ra {

    @NotNull
    public final q7 a;

    @NotNull
    public final z7.a b;

    @NotNull
    public final z7.b c;

    @NotNull
    public final j4 d;

    @NotNull
    public final qi.a e;

    @NotNull
    public final cj.c f;

    public ra(@NotNull q7 q7Var, @NotNull z7.a aVar, @NotNull z7.b bVar, @NotNull j4 j4Var, @NotNull qi.a aVar2) {
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(aVar, "errorAnalysisModuleProvider");
        Intrinsics.checkNotNullParameter(bVar, "sessionReplayProvider");
        Intrinsics.checkNotNullParameter(j4Var, "eventLimiter");
        Intrinsics.checkNotNullParameter(aVar2, "screenViewTracker");
        this.a = q7Var;
        this.b = aVar;
        this.c = bVar;
        this.d = j4Var;
        this.e = aVar2;
        this.f = new cj.c("WebViewSessionReplayEventProcessor");
    }

    public final void a(@NotNull JSONObject jSONObject) {
        boolean zA;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        int i = jSONObject.getInt("type");
        if (this.d.a(i)) {
            return;
        }
        if (i == SessionRecordingV1$Event.b.JS_ERROR.getNumber()) {
            zA = zi.c.a(pi.a.INSTANCE.a(), "webview_javascript_errors");
            if (zA) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                q7 q7Var = this.a;
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "dataObject");
                h6 h6Var = new h6(n7.c(q7Var, jSONObject2, this.e));
                pg pgVar = (pg) this.c.invoke();
                if (pgVar != null) {
                    g7 g7Var = new g7(h6Var);
                    Intrinsics.checkNotNullParameter(g7Var, "event");
                    v6 v6Var = pgVar.b;
                    Intrinsics.checkNotNullParameter(g7Var, "newEvent");
                    a9 a9Var = v6Var.a;
                    synchronized (a9Var) {
                        Intrinsics.checkNotNullParameter(g7Var, "event");
                        a9Var.a.add(g7Var);
                    }
                }
            }
        } else if (i == SessionRecordingV1$Event.b.CUSTOM_ERROR.getNumber()) {
            zA = zi.c.a(pi.a.INSTANCE.a(), "webview_custom_errors");
            if (zA) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                q7 q7Var2 = this.a;
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "dataObject");
                hb hbVar = new hb(n7.a(q7Var2, jSONObject3, this.e));
                pg pgVar2 = (pg) this.c.invoke();
                if (pgVar2 != null) {
                    fc fcVar = new fc(hbVar);
                    Intrinsics.checkNotNullParameter(fcVar, "event");
                    pgVar2.c.a(fcVar);
                }
            }
        } else if (i == SessionRecordingV1$Event.b.NETWORK_REQUEST_METRIC.getNumber()) {
            boolean zA2 = zi.c.a(pi.a.INSTANCE.a(), "webview_api_errors");
            JSONObject jSONObject4 = jSONObject.getJSONObject("data");
            Intrinsics.checkNotNullExpressionValue(jSONObject4, "dataObject");
            wi.b bVarB = n7.b(jSONObject4);
            vi.a aVar = (vi.a) this.b.invoke();
            if (aVar == null || !zA2) {
                this.f.h("Unable to send API Error - Error Analysis Module is not available");
                zA = false;
            } else {
                if (bVarB != null) {
                    aVar.e(bVarB);
                }
                zA = true;
            }
        } else {
            zA = false;
        }
        if (zA) {
            j4 j4Var = this.d;
            j4Var.getClass();
            if (j4.c.contains(Integer.valueOf(i))) {
                LinkedHashMap linkedHashMap = j4Var.b;
                Integer numValueOf = Integer.valueOf(i);
                Integer num = (Integer) j4Var.b.get(Integer.valueOf(i));
                linkedHashMap.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            }
        }
    }
}
