package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.h;
import com.squareup.moshi.q;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class MoshiConverterFactory extends Converter.Factory {
    private final boolean failOnUnknown;
    private final boolean lenient;
    private final q moshi;
    private final boolean serializeNulls;
    private final boolean streaming;

    private MoshiConverterFactory(q qVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.moshi = qVar;
        this.lenient = z;
        this.failOnUnknown = z2;
        this.serializeNulls = z3;
        this.streaming = z4;
    }

    public static MoshiConverterFactory create() {
        return create(new q.b().e());
    }

    private static Set<? extends Annotation> jsonAnnotations(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(h.class)) {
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
        JsonAdapter jsonAdapterE = this.moshi.e(type, jsonAnnotations(annotationArr));
        if (this.lenient) {
            jsonAdapterE = jsonAdapterE.lenient();
        }
        if (this.failOnUnknown) {
            jsonAdapterE = jsonAdapterE.failOnUnknown();
        }
        if (this.serializeNulls) {
            jsonAdapterE = jsonAdapterE.serializeNulls();
        }
        return new MoshiRequestBodyConverter(jsonAdapterE, this.streaming);
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        JsonAdapter jsonAdapterE = this.moshi.e(type, jsonAnnotations(annotationArr));
        if (this.lenient) {
            jsonAdapterE = jsonAdapterE.lenient();
        }
        if (this.failOnUnknown) {
            jsonAdapterE = jsonAdapterE.failOnUnknown();
        }
        if (this.serializeNulls) {
            jsonAdapterE = jsonAdapterE.serializeNulls();
        }
        return new MoshiResponseBodyConverter(jsonAdapterE);
    }

    public MoshiConverterFactory withNullSerialization() {
        return new MoshiConverterFactory(this.moshi, this.lenient, this.failOnUnknown, true, this.streaming);
    }

    public MoshiConverterFactory withStreaming() {
        return new MoshiConverterFactory(this.moshi, this.lenient, this.failOnUnknown, this.serializeNulls, true);
    }

    public static MoshiConverterFactory create(q qVar) {
        if (qVar != null) {
            return new MoshiConverterFactory(qVar, false, false, false, false);
        }
        throw new NullPointerException("moshi == null");
    }
}
