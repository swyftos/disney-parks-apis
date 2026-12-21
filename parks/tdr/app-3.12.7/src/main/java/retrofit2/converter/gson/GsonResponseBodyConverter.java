package retrofit2.converter.gson;

import com.google.gson.JsonIOException;
import java.io.IOException;
import p165m6.e;
import p165m6.v;
import p221qb.E;
import p229r6.a;
import p229r6.b;
import retrofit2.Converter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
final class GsonResponseBodyConverter<T> implements Converter<E, T> {
    private final v<T> adapter;
    private final e gson;

    GsonResponseBodyConverter(e eVar, v<T> vVar) {
        this.gson = eVar;
        this.adapter = vVar;
    }

    @Override // retrofit2.Converter
    public T convert(E e10) throws IOException {
        a aVarP = this.gson.p(e10.charStream());
        try {
            T tB = this.adapter.b(aVarP);
            if (aVarP.N0() != b.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            e10.close();
            return tB;
        } catch (Throwable th) {
            e10.close();
            throw th;
        }
    }
}
