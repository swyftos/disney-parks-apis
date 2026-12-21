package T5;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FieldDescriptor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Object> f11318b;

    /* JADX INFO: renamed from: T5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FieldDescriptor.java */
    public static final class C0126b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Class<?>, Object> f11320b = null;

        C0126b(String str) {
            this.f11319a = str;
        }

        public b a() {
            return new b(this.f11319a, this.f11320b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f11320b)));
        }

        public <T extends Annotation> C0126b b(T t10) {
            if (this.f11320b == null) {
                this.f11320b = new HashMap();
            }
            this.f11320b.put(t10.annotationType(), t10);
            return this;
        }
    }

    public static C0126b a(String str) {
        return new C0126b(str);
    }

    public static b d(String str) {
        return new b(str, Collections.EMPTY_MAP);
    }

    public String b() {
        return this.f11317a;
    }

    public <T extends Annotation> T c(Class<T> cls) {
        return (T) this.f11318b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f11317a.equals(bVar.f11317a) && this.f11318b.equals(bVar.f11318b);
    }

    public int hashCode() {
        return (this.f11317a.hashCode() * 31) + this.f11318b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f11317a + ", properties=" + this.f11318b.values() + "}";
    }

    private b(String str, Map<Class<?>, Object> map) {
        this.f11317a = str;
        this.f11318b = map;
    }
}
