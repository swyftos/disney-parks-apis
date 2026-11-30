package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import java.io.IOException;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.g;
import retrofit2.Converter;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class MoshiResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private static final g UTF8_BOM = g.d("EFBBBF");
    private final JsonAdapter<T> adapter;

    MoshiResponseBodyConverter(JsonAdapter<T> jsonAdapter) {
        this.adapter = jsonAdapter;
    }

    @Override // retrofit2.Converter
    public T convert(ResponseBody responseBody) throws IOException {
        BufferedSource bodySource = responseBody.getBodySource();
        try {
            g gVar = UTF8_BOM;
            if (bodySource.x(0L, gVar)) {
                bodySource.skip(gVar.size());
            }
            i iVarO = i.O(bodySource);
            T t = (T) this.adapter.fromJson(iVarO);
            if (iVarO.S() != i.b.END_DOCUMENT) {
                throw new f("JSON document was not fully consumed.");
            }
            responseBody.close();
            return t;
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }
}
