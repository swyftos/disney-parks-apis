package p047q6;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import p053s6.a;

/* JADX INFO: compiled from: FieldAttributes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b {
    private final Field a;

    public b(Field field) {
        a.b(field);
        this.a = field;
    }

    public <T extends Annotation> T a(Class<T> cls) {
        return (T) this.a.getAnnotation(cls);
    }

    public Class<?> b() {
        return this.a.getDeclaringClass();
    }

    public String toString() {
        return this.a.toString();
    }
}
