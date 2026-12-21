package apptentive.com.android.network;

import com.adobe.marketing.mobile.services.NetworkingConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HttpRequestBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/network/BinaryRequestBody;", "Lapptentive/com/android/network/HttpRequestBody;", "data", "", "contentType", "", "([BLjava/lang/String;)V", "getContentType", "()Ljava/lang/String;", "asString", "write", "", "stream", "Ljava/io/OutputStream;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BinaryRequestBody implements HttpRequestBody {
    private final String contentType;
    private final byte[] data;

    public BinaryRequestBody(byte[] bArr, String str) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(str, "contentType");
        this.data = bArr;
        this.contentType = str;
    }

    @Override // apptentive.com.android.network.HttpRequestBody
    public String getContentType() {
        return this.contentType;
    }

    @Override // apptentive.com.android.network.HttpRequestBody
    public void write(OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.write(this.data);
    }

    @Override // apptentive.com.android.network.HttpRequestBody
    public String asString() {
        try {
            if (this.data.length > 5000) {
                return "Request body too large to print.";
            }
            if (StringsKt.startsWith$default(getContentType(), NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION, false, 2, (Object) null)) {
                return new String(this.data, Charsets.UTF_8);
            }
            return "Binary data: " + Base64.getEncoder().encodeToString(this.data);
        } catch (Exception e) {
            return "Error while printing request body: " + e.getMessage();
        }
    }
}
