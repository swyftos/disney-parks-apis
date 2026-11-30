package hc0;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class d0<T> {
    private final Class<? extends Annotation> a;
    private final Class<T> b;

    private @interface a {
    }

    public d0(Class<? extends Annotation> cls, Class<T> cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static <T> d0<T> a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new d0<>(cls, cls2);
    }

    public static <T> d0<T> b(Class<T> cls) {
        return new d0<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0.class != obj.getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (this.b.equals(d0Var.b)) {
            return this.a.equals(d0Var.a);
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
