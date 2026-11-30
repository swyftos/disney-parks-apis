package retrofit2.converter.moshi;

import com.squareup.moshi.h;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.f;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
final class MoshiStreamingRequestBody<T> extends RequestBody {
    private final h<T> adapter;
    private final T value;

    public MoshiStreamingRequestBody(h<T> hVar, T t) {
        this.adapter = hVar;
        this.value = t;
    }

    public MediaType contentType() {
        return MoshiRequestBodyConverter.MEDIA_TYPE;
    }

    public void writeTo(f fVar) throws IOException {
        this.adapter.toJson(fVar, this.value);
    }
}
