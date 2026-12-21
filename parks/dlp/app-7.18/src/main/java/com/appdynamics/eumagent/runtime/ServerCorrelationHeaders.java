package com.appdynamics.eumagent.runtime;

import com.amplitude.core.events.Identify;
import com.appdynamics.eumagent.runtime.p000private.bz;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DontObfuscate
public class ServerCorrelationHeaders {
    public static final String ADEUM_TRACE_ID_HEADER = "trace-id";
    public static final String ADEUM_TRACE_PARENT_HEADER = "traceparent";
    private static Map<String, List<String>> headers;

    static {
        HashMap map = new HashMap(2);
        headers = map;
        map.put("ADRUM", Collections.singletonList("isAjax:true"));
        headers.put("ADRUM_1", Collections.singletonList("isMobile:true"));
        headers = Collections.unmodifiableMap(headers);
    }

    private ServerCorrelationHeaders() {
    }

    public static List<String> generateTraceParentHeaderValue() {
        return Collections.singletonList(bz.a());
    }

    public static Map<String, List<String>> generate() {
        return headers;
    }

    public static Map<String, List<String>> generate(boolean z) {
        if (z) {
            HashMap map = new HashMap(4);
            map.put("ADRUM", Collections.singletonList("isAjax:true"));
            map.put("ADRUM_1", Collections.singletonList("isMobile:true"));
            String strA = bz.a();
            String str = strA.split(Identify.UNSET_VALUE)[1];
            map.put(ADEUM_TRACE_PARENT_HEADER, Collections.singletonList(strA));
            map.put(ADEUM_TRACE_ID_HEADER, Collections.singletonList(str));
            return Collections.unmodifiableMap(map);
        }
        return headers;
    }
}
