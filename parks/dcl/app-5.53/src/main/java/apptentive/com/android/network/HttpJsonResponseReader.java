package apptentive.com.android.network;

import apptentive.com.android.serialization.json.JsonConverter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: createHttpRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0002\u0010\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lapptentive/com/android/network/HttpJsonResponseReader;", "T", "Lapptentive/com/android/network/HttpResponseReader;", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "read", "response", "Lapptentive/com/android/network/HttpNetworkResponse;", "(Lapptentive/com/android/network/HttpNetworkResponse;)Ljava/lang/Object;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HttpJsonResponseReader<T> implements HttpResponseReader<T> {
    private final Class<T> type;

    public HttpJsonResponseReader(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "type");
        this.type = cls;
    }

    @Override // apptentive.com.android.network.HttpResponseReader
    public T read(HttpNetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        byte[] data = response.getData();
        return (T) JsonConverter.INSTANCE.fromJson(data.length == 0 ? "{}" : new String(data, Charsets.UTF_8), this.type);
    }
}
