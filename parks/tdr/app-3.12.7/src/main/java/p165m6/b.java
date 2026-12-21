package p165m6;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import p190o6.a;

/* JADX INFO: compiled from: FieldAttributes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f47815a;

    public b(Field field) {
        a.b(field);
        this.f47815a = field;
    }

    public <T extends Annotation> T a(Class<T> cls) {
        return (T) this.f47815a.getAnnotation(cls);
    }

    public Class<?> b() {
        return this.f47815a.getDeclaringClass();
    }

    public String toString() {
        return this.f47815a.toString();
    }
}
