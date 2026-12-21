package apptentive.com.android.network;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: createHttpRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/network/HttpByteArrayResponseReader;", "Lapptentive/com/android/network/HttpResponseReader;", "", "()V", "read", "response", "Lapptentive/com/android/network/HttpNetworkResponse;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HttpByteArrayResponseReader implements HttpResponseReader<byte[]> {
    @Override // apptentive.com.android.network.HttpResponseReader
    public byte[] read(HttpNetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return response.getData();
    }
}
