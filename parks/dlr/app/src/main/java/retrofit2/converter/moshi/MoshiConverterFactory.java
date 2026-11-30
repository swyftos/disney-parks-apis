package retrofit2.converter.moshi;

import com.squareup.moshi.h;
import com.squareup.moshi.l;
import com.squareup.moshi.v;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class MoshiConverterFactory extends Converter.Factory {
    private final boolean failOnUnknown;
    private final boolean lenient;
    private final v moshi;
    private final boolean serializeNulls;
    private final boolean streaming;

    private MoshiConverterFactory(v vVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.moshi = vVar;
        this.lenient = z;
        this.failOnUnknown = z2;
        this.serializeNulls = z3;
        this.streaming = z4;
    }

    public static MoshiConverterFactory create() {
        return create(new v.b().e());
    }

    private static Set<? extends Annotation> jsonAnnotations(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(l.class)) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.add(annotation);
            }
        }
        return linkedHashSet != null ? Collections.unmodifiableSet(linkedHashSet) : Collections.EMPTY_SET;
    }

    public MoshiConverterFactory asLenient() {
        return new MoshiConverterFactory(this.moshi, true, this.failOnUnknown, this.serializeNulls, this.streaming);
    }

    public MoshiConverterFactory failOnUnknown() {
        return new MoshiConverterFactory(this.moshi, this.lenient, true, this.serializeNulls, this.streaming);
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        h hVarE = this.moshi.e(type, jsonAnnotations(annotationArr));
        if (this.lenient) {
            hVarE = hVarE.lenient();
        }
        if (this.failOnUnknown) {
            hVarE = hVarE.failOnUnknown();
        }
        if (this.serializeNulls) {
            hVarE = hVarE.serializeNulls();
        }
        return new MoshiRequestBodyConverter(hVarE, this.streaming);
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        h hVarE = this.moshi.e(type, jsonAnnotations(annotationArr));
        if (this.lenient) {
            hVarE = hVarE.lenient();
        }
        if (this.failOnUnknown) {
            hVarE = hVarE.failOnUnknown();
        }
        if (this.serializeNulls) {
            hVarE = hVarE.serializeNulls();
        }
        return new MoshiResponseBodyConverter(hVarE);
    }

    public MoshiConverterFactory withNullSerialization() {
        return new MoshiConverterFactory(this.moshi, this.lenient, this.failOnUnknown, true, this.streaming);
    }

    public MoshiConverterFactory withStreaming() {
        return new MoshiConverterFactory(this.moshi, this.lenient, this.failOnUnknown, this.serializeNulls, true);
    }

    public static MoshiConverterFactory create(v vVar) {
        if (vVar != null) {
            return new MoshiConverterFactory(vVar, false, false, false, false);
        }
        throw new NullPointerException("moshi == null");
    }
}
