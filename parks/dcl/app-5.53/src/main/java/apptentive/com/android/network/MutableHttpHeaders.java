package apptentive.com.android.network;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpHeaders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0003¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/network/MutableHttpHeaders;", "Lapptentive/com/android/network/HttpHeaders;", "<init>", "()V", "", "name", "value", "", "set", "(Ljava/lang/String;Ljava/lang/String;)V", AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE, "addAll", "(Lapptentive/com/android/network/HttpHeaders;)V", "clear", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MutableHttpHeaders extends HttpHeaders {
    public MutableHttpHeaders() {
        super(null, 1, null);
    }

    public final void set(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        getHeaders().put(name, new HttpHeader(name, value));
    }

    public final void addAll(HttpHeaders headers) {
        Intrinsics.checkNotNullParameter(headers, AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE);
        for (HttpHeader httpHeader : headers) {
            set(httpHeader.getName(), httpHeader.getValue());
        }
    }

    public final void clear() {
        getHeaders().clear();
    }
}
