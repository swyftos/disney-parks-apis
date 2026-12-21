package apptentive.com.android.network;

import apptentive.com.android.serialization.json.JsonConverter;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: createHttpRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lapptentive/com/android/network/HttpJsonRequestBody;", "Lapptentive/com/android/network/HttpRequestBody;", "obj", "", "(Ljava/lang/Object;)V", "contentType", "", "getContentType", "()Ljava/lang/String;", "write", "", "stream", "Ljava/io/OutputStream;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HttpJsonRequestBody implements HttpRequestBody {
    private final Object obj;

    public HttpJsonRequestBody(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.obj = obj;
    }

    @Override // apptentive.com.android.network.HttpRequestBody
    public String asString() {
        return HttpRequestBody.DefaultImpls.asString(this);
    }

    @Override // apptentive.com.android.network.HttpRequestBody
    public String getContentType() {
        return NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION;
    }

    @Override // apptentive.com.android.network.HttpRequestBody
    public void write(OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        byte[] bytes = JsonConverter.INSTANCE.toJson(this.obj).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        stream.write(bytes);
    }
}
