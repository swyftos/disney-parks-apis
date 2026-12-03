package retrofit2.converter.gson;

import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import p050qb.C;
import p050qb.E;
import q6.e;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class GsonConverterFactory extends Converter.Factory {
    private final e gson;

    private GsonConverterFactory(e eVar) {
        this.gson = eVar;
    }

    public static GsonConverterFactory create() {
        return create(new e());
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, C> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new GsonRequestBodyConverter(this.gson, this.gson.k(TypeToken.get(type)));
    }

    @Override // retrofit2.Converter.Factory
    public Converter<E, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.gson, this.gson.k(TypeToken.get(type)));
    }

    public static GsonConverterFactory create(e eVar) {
        if (eVar != null) {
            return new GsonConverterFactory(eVar);
        }
        throw new NullPointerException("gson == null");
    }
}
