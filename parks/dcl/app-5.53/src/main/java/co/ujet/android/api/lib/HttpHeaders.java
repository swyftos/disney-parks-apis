package co.ujet.android.api.lib;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/api/lib/HttpHeaders;", "", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class HttpHeaders {
    public final Map a;

    public HttpHeaders() {
        this.a = new HashMap();
    }

    public final List a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return (List) this.a.get(str);
    }

    public final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str, "key");
        List list = (List) this.a.get(str);
        if (list == null) {
            return null;
        }
        return (String) list.get(0);
    }

    public HttpHeaders(Map map) {
        Intrinsics.checkNotNullParameter(map, AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE);
        this.a = map;
    }
}
