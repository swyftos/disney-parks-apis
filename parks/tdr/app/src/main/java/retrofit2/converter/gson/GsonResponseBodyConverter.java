package retrofit2.converter.gson;

import com.google.gson.JsonIOException;
import java.io.IOException;
import p050qb.E;
import q6.e;
import q6.v;
import retrofit2.Converter;
import v6.a;
import v6.b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
final class GsonResponseBodyConverter<T> implements Converter<E, T> {
    private final v<T> adapter;
    private final e gson;

    GsonResponseBodyConverter(e eVar, v<T> vVar) {
        this.gson = eVar;
        this.adapter = vVar;
    }

    @Override // retrofit2.Converter
    public T convert(E e) throws IOException {
        a aVarO = this.gson.o(e.charStream());
        try {
            T t = (T) this.adapter.b(aVarO);
            if (aVarO.U0() != b.j) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            e.close();
            return t;
        } catch (Throwable th) {
            e.close();
            throw th;
        }
    }
}
