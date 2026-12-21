package co.ujet.android.api.lib;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/lib/HttpResponse;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class HttpResponse {
    public final int a;
    public final HttpHeaders b;
    public final InputStream c;

    public HttpResponse(int i, InputStream inputStream, Map map) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(map, AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE);
        this.a = i;
        this.c = inputStream;
        this.b = new HttpHeaders(map);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HttpHeaders getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final InputStream getC() {
        return this.c;
    }
}
