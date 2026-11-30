package retrofit2.converter.moshi;

import com.squareup.moshi.h;
import com.squareup.moshi.s;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.e;
import retrofit2.Converter;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
final class MoshiRequestBodyConverter<T> implements Converter<T, RequestBody> {
    static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private final h<T> adapter;
    private final boolean streaming;

    MoshiRequestBodyConverter(h<T> hVar, boolean z) {
        this.adapter = hVar;
        this.streaming = z;
    }

    @Override // retrofit2.Converter
    public RequestBody convert(T t) throws IOException {
        if (this.streaming) {
            return new MoshiStreamingRequestBody(this.adapter, t);
        }
        e eVar = new e();
        this.adapter.toJson(s.W(eVar), t);
        return RequestBody.create(MEDIA_TYPE, eVar.l0());
    }
}
