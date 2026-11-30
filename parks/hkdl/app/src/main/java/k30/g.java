package k30;

import android.content.Intent;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.EnumMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public final class g {
    private static final Pattern COMMA = Pattern.compile(",");
    private static final String TAG = "g";

    public static Map<vd0.e, Object> a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(vd0.e.class);
        for (vd0.e eVar : vd0.e.values()) {
            if (eVar != vd0.e.CHARACTER_SET && eVar != vd0.e.NEED_RESULT_POINT_CALLBACK && eVar != vd0.e.POSSIBLE_FORMATS) {
                String strName = eVar.name();
                if (extras.containsKey(strName)) {
                    if (eVar.getValueType().equals(Void.class)) {
                        enumMap.put(eVar, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (eVar.getValueType().isInstance(obj)) {
                            enumMap.put(eVar, obj);
                        } else {
                            LogInstrumentation.w(TAG, "Ignoring hint " + eVar + " because it is not assignable from " + obj);
                        }
                    }
                }
            }
        }
        LogInstrumentation.i(TAG, "Hints from the Intent: " + enumMap);
        return enumMap;
    }
}
