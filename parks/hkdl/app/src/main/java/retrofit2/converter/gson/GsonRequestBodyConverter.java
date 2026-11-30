package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.e;
import okio.f;
import retrofit2.Converter;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private final TypeAdapter<T> adapter;
    private final Gson gson;
    private final boolean streaming;

    GsonRequestBodyConverter(Gson gson, TypeAdapter<T> typeAdapter, boolean z) {
        this.gson = gson;
        this.adapter = typeAdapter;
        this.streaming = z;
    }

    static <T> void writeJson(f fVar, Gson gson, TypeAdapter<T> typeAdapter, T t) throws IOException {
        JsonWriter jsonWriterNewJsonWriter = gson.newJsonWriter(new OutputStreamWriter(fVar.h2(), StandardCharsets.UTF_8));
        typeAdapter.write(jsonWriterNewJsonWriter, t);
        jsonWriterNewJsonWriter.close();
    }

    @Override // retrofit2.Converter
    public RequestBody convert(T t) throws IOException {
        if (this.streaming) {
            return new GsonStreamingRequestBody(this.gson, this.adapter, t);
        }
        e eVar = new e();
        writeJson(eVar, this.gson, this.adapter, t);
        return RequestBody.create(MEDIA_TYPE, eVar.g0());
    }
}
