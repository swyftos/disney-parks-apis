package C5;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: Qualified.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? extends Annotation> f1002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f1003b;

    /* JADX INFO: compiled from: Qualified.java */
    private @interface a {
    }

    public A(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f1002a = cls;
        this.f1003b = cls2;
    }

    public static <T> A<T> a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new A<>(cls, cls2);
    }

    public static <T> A<T> b(Class<T> cls) {
        return new A<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || A.class != obj.getClass()) {
            return false;
        }
        A a10 = (A) obj;
        if (this.f1003b.equals(a10.f1003b)) {
            return this.f1002a.equals(a10.f1002a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f1003b.hashCode() * 31) + this.f1002a.hashCode();
    }

    public String toString() {
        if (this.f1002a == a.class) {
            return this.f1003b.getName();
        }
        return "@" + this.f1002a.getName() + " " + this.f1003b.getName();
    }
}
