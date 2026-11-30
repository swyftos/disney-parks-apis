package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.g;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes10.dex */
final class MoshiResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private static final g UTF8_BOM = g.d("EFBBBF");
    private final JsonAdapter<T> adapter;

    MoshiResponseBodyConverter(JsonAdapter<T> jsonAdapter) {
        this.adapter = jsonAdapter;
    }

    @Override // retrofit2.Converter
    public T convert(ResponseBody responseBody) throws IOException {
        BufferedSource bufferedSourceSource = responseBody.source();
        try {
            g gVar = UTF8_BOM;
            if (bufferedSourceSource.B(0L, gVar)) {
                bufferedSourceSource.skip(gVar.size());
            }
            JsonReader jsonReaderOf = JsonReader.of(bufferedSourceSource);
            T t = (T) this.adapter.fromJson(jsonReaderOf);
            if (jsonReaderOf.peek() != JsonReader.Token.END_DOCUMENT) {
                throw new JsonDataException("JSON document was not fully consumed.");
            }
            responseBody.close();
            return t;
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }
}
