package retrofit2.converter.moshi;

import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import java.io.IOException;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.g;
import retrofit2.Converter;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
final class MoshiResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private static final g UTF8_BOM = g.d("EFBBBF");
    private final h<T> adapter;

    MoshiResponseBodyConverter(h<T> hVar) {
        this.adapter = hVar;
    }

    @Override // retrofit2.Converter
    public T convert(ResponseBody responseBody) throws IOException {
        BufferedSource bufferedSourceSource = responseBody.source();
        try {
            g gVar = UTF8_BOM;
            if (bufferedSourceSource.A(0L, gVar)) {
                bufferedSourceSource.skip(gVar.size());
            }
            m mVarY = m.Y(bufferedSourceSource);
            T t = (T) this.adapter.fromJson(mVarY);
            if (mVarY.b0() != m.b.END_DOCUMENT) {
                throw new j("JSON document was not fully consumed.");
            }
            responseBody.close();
            return t;
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }
}
