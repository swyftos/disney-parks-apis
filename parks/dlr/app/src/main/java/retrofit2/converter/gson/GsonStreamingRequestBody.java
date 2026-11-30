package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.f;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
final class GsonStreamingRequestBody<T> extends RequestBody {
    private final TypeAdapter<T> adapter;
    private final Gson gson;
    private final T value;

    public GsonStreamingRequestBody(Gson gson, TypeAdapter<T> typeAdapter, T t) {
        this.gson = gson;
        this.adapter = typeAdapter;
        this.value = t;
    }

    public MediaType contentType() {
        return GsonRequestBodyConverter.MEDIA_TYPE;
    }

    public void writeTo(f fVar) throws IOException {
        GsonRequestBodyConverter.writeJson(fVar, this.gson, this.adapter, this.value);
    }
}
