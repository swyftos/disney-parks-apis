package org.json;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.asn1.x509.DisplayText;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Instrumented
public class JSONWriter {
    private boolean comma = false;
    protected char mode = 'i';
    private final JSONObject[] stack = new JSONObject[DisplayText.DISPLAY_TEXT_MAXIMUM_SIZE];
    private int top = 0;
    protected Appendable writer;

    public JSONWriter(Appendable appendable) {
        this.writer = appendable;
    }

    public static String valueToString(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return AbstractJsonLexerKt.NULL;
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
