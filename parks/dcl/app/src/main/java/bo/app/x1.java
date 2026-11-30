package bo.app;

import com.braze.models.IPutIntoJson;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Instrumented
public interface x1 extends IPutIntoJson {
    public static final a a = a.a;

    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }
    }

    h1 a();

    void a(p5 p5Var);

    void a(String str);

    default String f() {
        JSONObject jSONObject = (JSONObject) getJsonObject();
        String string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(string, "forJsonPut().toString()");
        return string;
    }

    boolean m();

    JSONObject q();

    p5 s();

    String t();
}
