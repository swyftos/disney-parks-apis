package apptentive.com.android.network;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: HttpRequestBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/network/HttpRequestBody;", "", "contentType", "", "getContentType", "()Ljava/lang/String;", "asString", "write", "", "stream", "Ljava/io/OutputStream;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HttpRequestBody {
    String asString();

    String getContentType();

    void write(OutputStream stream);

    /* JADX INFO: compiled from: HttpRequestBody.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static String asString(HttpRequestBody httpRequestBody) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            httpRequestBody.write(byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "stream.toByteArray()");
            return new String(byteArray, Charsets.UTF_8);
        }
    }
}
