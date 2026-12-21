package apptentive.com.android.network;

import kotlin.Metadata;

/* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H&J \u0010\b\u001a\u00020\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\n\u0010\t\u001a\u00060\nj\u0002`\u000bH&¨\u0006\f"}, d2 = {"Lapptentive/com/android/network/HttpLoggingInterceptor;", "", "intercept", "", "response", "Lapptentive/com/android/network/HttpNetworkResponse;", "request", "Lapptentive/com/android/network/HttpRequest;", "retry", "delay", "", "Lapptentive/com/android/core/TimeInterval;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HttpLoggingInterceptor {
    void intercept(HttpNetworkResponse response);

    void intercept(HttpRequest<?> request);

    void retry(HttpRequest<?> request, double delay);
}
