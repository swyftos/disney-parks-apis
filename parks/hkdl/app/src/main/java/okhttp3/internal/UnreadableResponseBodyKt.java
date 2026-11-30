package okhttp3.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"stripBody", "Lokhttp3/Response;", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class UnreadableResponseBodyKt {
    public static final Response stripBody(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        Response.Builder builderNewBuilder = response.newBuilder();
        UnreadableResponseBody unreadableResponseBody = new UnreadableResponseBody(response.body().getMediaType(), response.body().getContentLength());
        return (builderNewBuilder == null ? builderNewBuilder.body(unreadableResponseBody) : OkHttp3Instrumentation.body(builderNewBuilder, unreadableResponseBody)).build();
    }
}
