package F5;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: Qualified.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A<T> {
    private final Class<? extends Annotation> a;
    private final Class<T> b;

    /* JADX INFO: compiled from: Qualified.java */
    private @interface a {
    }

    public A(Class<? extends Annotation> cls, Class<T> cls2) {
        this.a = cls;
        this.b = cls2;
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
        A a2 = (A) obj;
        if (this.b.equals(a2.b)) {
            return this.a.equals(a2.a);
        }
        return false;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        if (this.a == a.class) {
            return this.b.getName();
        }
        return "@" + this.a.getName() + " " + this.b.getName();
    }
}
