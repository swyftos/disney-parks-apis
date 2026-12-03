package retrofit2.converter.gson;

import Eb.C0325d;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import p050qb.C;
import p050qb.x;
import q6.e;
import q6.v;
import retrofit2.Converter;
import v6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, C> {
    private static final x MEDIA_TYPE = x.e("application/json; charset=UTF-8");
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final v<T> adapter;
    private final e gson;

    GsonRequestBodyConverter(e eVar, v<T> vVar) {
        this.gson = eVar;
        this.adapter = vVar;
    }

    @Override // retrofit2.Converter
    public C convert(T t) throws IOException {
        C0325d c0325d = new C0325d();
        c cVarP = this.gson.p(new OutputStreamWriter(c0325d.K0(), UTF_8));
        this.adapter.d(cVarP, t);
        cVarP.close();
        return C.create(MEDIA_TYPE, c0325d.H0());
    }
}
