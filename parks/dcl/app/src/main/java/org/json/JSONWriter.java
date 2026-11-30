package org.json;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@Instrumented
public class JSONWriter {
    private boolean comma = false;
    protected char mode = 'i';
    private final JSONObject[] stack = new JSONObject[200];
    private int top = 0;
    protected Appendable writer;

    public JSONWriter(Appendable appendable) {
        this.writer = appendable;
    }

    public static String valueToString(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (obj instanceof JSONString) {
            try {
                String jSONString = ((JSONString) obj).toJSONString();
                if (jSONString != null) {
                    return jSONString;
                }
                throw new JSONException("Bad value from toJSONString: " + ((Object) jSONString));
            } catch (Exception e) {
                throw new JSONException(e);
            }
        }
        if (obj instanceof Number) {
            String strNumberToString = JSONObject.numberToString((Number) obj);
            try {
                new BigDecimal(strNumberToString);
                return strNumberToString;
            } catch (NumberFormatException unused) {
                return JSONObject.quote(strNumberToString);
            }
        }
        if ((obj instanceof Boolean) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) {
            return obj.toString();
        }
        if (obj instanceof Map) {
            return JSONObjectInstrumentation.toString(new JSONObject((Map<?, ?>) obj));
        }
        if (obj instanceof Collection) {
            return JSONArrayInstrumentation.toString(new JSONArray((Collection<?>) obj));
        }
        if (obj.getClass().isArray()) {
            return JSONArrayInstrumentation.toString(new JSONArray(obj));
        }
        if (obj instanceof Enum) {
            return JSONObject.quote(((Enum) obj).name());
        }
        return JSONObject.quote(obj.toString());
    }
}
