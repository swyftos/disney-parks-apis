package se0;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.stream.JsonWriter;
import com.launchdarkly.sdk.AttributeRef;
import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import com.looksery.sdk.listener.AnalyticsListener;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
final class m {
    private final l a;

    m(q qVar) {
        boolean z = qVar.a;
        List<AttributeRef> list = qVar.k;
        this.a = new l(z, (AttributeRef[]) list.toArray(new AttributeRef[list.size()]));
    }

    private static void a(JsonWriter jsonWriter, j.e eVar) throws IOException {
        eVar.d();
    }

    private void b(LDContext lDContext, JsonWriter jsonWriter, boolean z) throws IOException {
        jsonWriter.name("context");
        this.a.e(lDContext, jsonWriter, z);
    }

    private static void c(JsonWriter jsonWriter, j.e eVar) throws IOException {
        eVar.f();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    private void d(EvaluationReason evaluationReason, JsonWriter jsonWriter) throws JsonIOException, IOException {
        if (evaluationReason == null) {
            return;
        }
        jsonWriter.name(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE);
        Gson gsonA = re0.a.a();
        if (gsonA == null) {
            gsonA.toJson(evaluationReason, EvaluationReason.class, jsonWriter);
        } else {
            GsonInstrumentation.toJson(gsonA, evaluationReason, EvaluationReason.class, jsonWriter);
        }
    }

    private static void e(JsonWriter jsonWriter, j.e eVar) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.name("key").value("invoked");
        eVar.i();
        jsonWriter.name("values");
        jsonWriter.beginObject();
        throw null;
    }

    private void f(JsonWriter jsonWriter, String str, long j) throws IOException {
        jsonWriter.name("kind").value(str);
        jsonWriter.name("creationDate").value(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    private void g(String str, LDValue lDValue, JsonWriter jsonWriter) throws JsonIOException, IOException {
        if (lDValue == null || lDValue.k()) {
            return;
        }
        jsonWriter.name(str);
        Gson gsonA = re0.a.a();
        if (gsonA == null) {
            gsonA.toJson(lDValue, LDValue.class, jsonWriter);
        } else {
            GsonInstrumentation.toJson(gsonA, lDValue, LDValue.class, jsonWriter);
        }
    }

    private static void h(JsonWriter jsonWriter, j.e eVar) throws IOException {
        eVar.j();
    }

    private static void i(JsonWriter jsonWriter, j.e eVar) throws IOException {
        jsonWriter.name("measurements");
        jsonWriter.beginArray();
        e(jsonWriter, eVar);
        a(jsonWriter, eVar);
        h(jsonWriter, eVar);
        c(jsonWriter, eVar);
        jsonWriter.endArray();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    private void j(JsonWriter jsonWriter, j.e eVar) throws JsonIOException, IOException {
        jsonWriter.name("evaluation");
        jsonWriter.beginObject();
        jsonWriter.name("key").value(eVar.g());
        if (eVar.n() >= 0) {
            jsonWriter.name("variation");
            jsonWriter.value(eVar.n());
        }
        if (eVar.h() >= 0) {
            jsonWriter.name("version");
            jsonWriter.value(eVar.h());
        }
        g("value", eVar.m(), jsonWriter);
        g(ComposeSessionReplayConstants.Defaults.DEFAULT_FONT_NAME, eVar.e(), jsonWriter);
        d(eVar.l(), jsonWriter);
        jsonWriter.endObject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    private boolean k(j jVar, JsonWriter jsonWriter) throws JsonIOException, IOException {
        if (jVar.a() != null && jVar.a().w()) {
            if (jVar instanceof j.b) {
                j.b bVar = (j.b) jVar;
                jsonWriter.beginObject();
                f(jsonWriter, bVar.l() ? "debug" : "feature", jVar.b());
                jsonWriter.name("key").value(bVar.f());
                b(bVar.a(), jsonWriter, !bVar.l());
                if (bVar.k() >= 0) {
                    jsonWriter.name("version");
                    jsonWriter.value(bVar.k());
                }
                if (bVar.j() >= 0) {
                    jsonWriter.name("variation");
                    jsonWriter.value(bVar.j());
                }
                g("value", bVar.i(), jsonWriter);
                g(ComposeSessionReplayConstants.Defaults.DEFAULT_FONT_NAME, bVar.e(), jsonWriter);
                if (bVar.g() != null) {
                    jsonWriter.name("prereqOf");
                    jsonWriter.value(bVar.g());
                }
                d(bVar.h(), jsonWriter);
                jsonWriter.endObject();
            } else if (jVar instanceof j.c) {
                jsonWriter.beginObject();
                f(jsonWriter, "identify", jVar.b());
                b(jVar.a(), jsonWriter, false);
                jsonWriter.endObject();
            } else if (jVar instanceof j.a) {
                j.a aVar = (j.a) jVar;
                jsonWriter.beginObject();
                f(jsonWriter, ComposeSessionReplayConstants.Modes.CUSTOM, jVar.b());
                jsonWriter.name("key").value(aVar.e());
                b(aVar.a(), jsonWriter, false);
                g("data", aVar.d(), jsonWriter);
                if (aVar.f() != null) {
                    jsonWriter.name("metricValue");
                    jsonWriter.value(aVar.f());
                }
                jsonWriter.endObject();
            } else if (jVar instanceof j.d) {
                jsonWriter.beginObject();
                f(jsonWriter, "index", jVar.b());
                b(jVar.a(), jsonWriter, false);
                jsonWriter.endObject();
            } else if (jVar instanceof j.e) {
                jsonWriter.beginObject();
                f(jsonWriter, "migration_op", jVar.b());
                b(jVar.a(), jsonWriter, false);
                j.e eVar = (j.e) jVar;
                jsonWriter.name("operation").value(eVar.k());
                long jC = eVar.c();
                if (jC != 1) {
                    jsonWriter.name("samplingRatio").value(jC);
                }
                j(jsonWriter, eVar);
                i(jsonWriter, eVar);
                jsonWriter.endObject();
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    private void m(o.b bVar, JsonWriter jsonWriter) throws JsonIOException, IOException {
        jsonWriter.beginObject();
        jsonWriter.name("kind");
        jsonWriter.value("summary");
        jsonWriter.name("startDate");
        jsonWriter.value(bVar.b);
        jsonWriter.name("endDate");
        jsonWriter.value(bVar.c);
        LDContext lDContext = bVar.d;
        if (lDContext != null) {
            b(lDContext, jsonWriter, true);
        }
        jsonWriter.name("features");
        jsonWriter.beginObject();
        for (Map.Entry<String, o.c> entry : bVar.a.entrySet()) {
            String key = entry.getKey();
            o.c value = entry.getValue();
            jsonWriter.name(key);
            jsonWriter.beginObject();
            g(ComposeSessionReplayConstants.Defaults.DEFAULT_FONT_NAME, value.a, jsonWriter);
            jsonWriter.name("contextKinds").beginArray();
            Iterator<String> it = value.c.iterator();
            while (it.hasNext()) {
                jsonWriter.value(it.next());
            }
            jsonWriter.endArray();
            jsonWriter.name("counters");
            jsonWriter.beginArray();
            for (int i = 0; i < value.b.d(); i++) {
                int iB = value.b.b(i);
                o.d<o.a> dVarE = value.b.e(i);
                for (int i2 = 0; i2 < dVarE.d(); i2++) {
                    int iB2 = dVarE.b(i2);
                    o.a aVarE = dVarE.e(i2);
                    jsonWriter.beginObject();
                    if (iB2 >= 0) {
                        jsonWriter.name("variation").value(iB2);
                    }
                    if (iB >= 0) {
                        jsonWriter.name("version").value(iB);
                    } else {
                        jsonWriter.name("unknown").value(true);
                    }
                    g("value", aVarE.b, jsonWriter);
                    jsonWriter.name(AnalyticsListener.ANALYTICS_COUNT_KEY).value(aVarE.a);
                    jsonWriter.endObject();
                }
            }
            jsonWriter.endArray();
            jsonWriter.endObject();
        }
        jsonWriter.endObject();
        jsonWriter.endObject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    int l(j[] jVarArr, List<o.b> list, Writer writer) throws JsonIOException, IOException {
        JsonWriter jsonWriter = new JsonWriter(writer);
        jsonWriter.beginArray();
        int i = 0;
        for (j jVar : jVarArr) {
            if (k(jVar, jsonWriter)) {
                i++;
            }
        }
        for (o.b bVar : list) {
            if (!bVar.b()) {
                m(bVar, jsonWriter);
                i++;
            }
        }
        jsonWriter.endArray();
        jsonWriter.flush();
        return i;
    }
}
