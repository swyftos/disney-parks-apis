package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class th extends fk {

    public static final class a {
        /* JADX WARN: Code duplicated, block: B:13:0x0070  */
        @JvmStatic
        @NotNull
        public static th a(@NotNull JSONObject jSONObject, @NotNull i0 i0Var) {
            m6 qcVar;
            m6 m6Var;
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkNotNullParameter(jSONObject, "gestureObject");
            Intrinsics.checkNotNullParameter(i0Var, "defaultPathDescriptor");
            th thVar = new th();
            thVar.b = jSONObject.optInt("type", -1);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString("path", ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullExpressionValue(strOptString, "tvp");
                String str = i0Var.b;
                if (fk.a.a(str)) {
                    qcVar = new je(i0Var, strOptString);
                } else if (fk.a.b(str)) {
                    m6Var = i0Var;
                    qcVar = new qc(i0Var, strOptString);
                } else {
                    m6Var = i0Var;
                    thVar.c = m6Var;
                    thVar.e = jSONObjectOptJSONObject2.optDouble("distance", 0.0d);
                    thVar.f = jSONObjectOptJSONObject2.optDouble("velocity", 0.0d);
                    thVar.d = jSONObjectOptJSONObject2.optInt("direction", 0);
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("position");
                    if (jSONObjectOptJSONObject != null) {
                        Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(DATA_POSITION_KEY)");
                        String strOptString2 = jSONObjectOptJSONObject.optString("heatmapId");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "it.optString(DATA_POSITION_HEATMAP_ID_KEY)");
                        int iOptInt = jSONObjectOptJSONObject.optInt("x");
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("y");
                        Intrinsics.checkNotNullParameter(strOptString2, "ref");
                        thVar.l = new j0(new j0.b(strOptString2, new j0.a(iOptInt, iOptInt2)));
                    }
                }
                m6Var = qcVar;
                m6Var = i0Var;
                thVar.c = m6Var;
                thVar.e = jSONObjectOptJSONObject2.optDouble("distance", 0.0d);
                thVar.f = jSONObjectOptJSONObject2.optDouble("velocity", 0.0d);
                thVar.d = jSONObjectOptJSONObject2.optInt("direction", 0);
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("position");
                if (jSONObjectOptJSONObject != null) {
                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(DATA_POSITION_KEY)");
                    String strOptString3 = jSONObjectOptJSONObject.optString("heatmapId");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "it.optString(DATA_POSITION_HEATMAP_ID_KEY)");
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("x");
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("y");
                    Intrinsics.checkNotNullParameter(strOptString3, "ref");
                    thVar.l = new j0(new j0.b(strOptString3, new j0.a(iOptInt3, iOptInt4)));
                }
            }
            return thVar;
        }
    }
}
