package retrofit2.converter.gson;

import Eb.C0797d;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import p165m6.e;
import p165m6.v;
import p221qb.C;
import p221qb.x;
import p229r6.c;
import retrofit2.Converter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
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
    public C convert(T t10) throws IOException {
        C0797d c0797d = new C0797d();
        c cVarQ = this.gson.q(new OutputStreamWriter(c0797d.H0(), UTF_8));
        this.adapter.d(cVarQ, t10);
        cVarQ.close();
        return C.create(MEDIA_TYPE, c0797d.J0());
    }
}
