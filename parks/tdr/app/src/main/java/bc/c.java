package bc;

import java.util.List;
import rx.exceptions.OnErrorNotImplementedException;

/* JADX INFO: compiled from: InternalObservableUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public enum c {
    ;

    public static final e a = new Xb.e<Integer, Object, Integer>() { // from class: bc.c.e
        @Override // Xb.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer b(Integer num, Object obj) {
            return Integer.valueOf(num.intValue() + 1);
        }
    };
    public static final f b = new Xb.e<Long, Object, Long>() { // from class: bc.c.f
        @Override // Xb.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long b(Long l, Object obj) {
            return Long.valueOf(l.longValue() + 1);
        }
    };
    public static final d c = new Xb.e<Object, Object, Boolean>() { // from class: bc.c.d
        @Override // Xb.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean b(Object obj, Object obj2) {
            return Boolean.valueOf(obj == obj2 || (obj != null && obj.equals(obj2)));
        }
    };
    public static final h d = new Xb.d<List<? extends Tb.c<?>>, Tb.c<?>[]>() { // from class: bc.c.h
        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Tb.c<?>[] a(List<? extends Tb.c<?>> list) {
            return (Tb.c[]) list.toArray(new Tb.c[list.size()]);
        }
    };
    static final g e = new Xb.d<Object, Void>() { // from class: bc.c.g
        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(Object obj) {
            return null;
        }
    };
    static final C0073c f = new Xb.d<Tb.b<?>, Throwable>() { // from class: bc.c.c
        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Throwable a(Tb.b<?> bVar) {
            return bVar.b();
        }
    };
    public static final Xb.b<Throwable> g = new Xb.b<Throwable>() { // from class: bc.c.a
        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }
    };
    public static final Tb.c.b<Boolean, Object> h = new Yb.g(k.a(), true);

    /* JADX INFO: compiled from: InternalObservableUtils.java */
    static final class b implements Xb.d<Object, Boolean> {
        final Class<?> a;

        public b(Class<?> cls) {
            this.a = cls;
        }

        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(Object obj) {
            return Boolean.valueOf(this.a.isInstance(obj));
        }
    }

    public static Xb.d<Object, Boolean> a(Class<?> cls) {
        return new b(cls);
    }
}
