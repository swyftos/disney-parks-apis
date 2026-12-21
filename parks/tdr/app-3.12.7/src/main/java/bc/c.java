package bc;

import java.util.List;
import rx.exceptions.OnErrorNotImplementedException;

/* JADX INFO: compiled from: InternalObservableUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public enum c {
    ;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f22912a = new Xb.e<Integer, Object, Integer>() { // from class: bc.c.e
        @Override // Xb.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer b(Integer num, Object obj) {
            return Integer.valueOf(num.intValue() + 1);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f22913b = new Xb.e<Long, Object, Long>() { // from class: bc.c.f
        @Override // Xb.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long b(Long l10, Object obj) {
            return Long.valueOf(l10.longValue() + 1);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f22914c = new Xb.e<Object, Object, Boolean>() { // from class: bc.c.d
        @Override // Xb.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean b(Object obj, Object obj2) {
            return Boolean.valueOf(obj == obj2 || (obj != null && obj.equals(obj2)));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f22915d = new Xb.d<List<? extends Tb.c<?>>, Tb.c<?>[]>() { // from class: bc.c.h
        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Tb.c<?>[] a(List<? extends Tb.c<?>> list) {
            return (Tb.c[]) list.toArray(new Tb.c[list.size()]);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final g f22916e = new Xb.d<Object, Void>() { // from class: bc.c.g
        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(Object obj) {
            return null;
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final C0263c f22917f = new Xb.d<Tb.b<?>, Throwable>() { // from class: bc.c.c
        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Throwable a(Tb.b<?> bVar) {
            return bVar.b();
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Xb.b<Throwable> f22918g = new Xb.b<Throwable>() { // from class: bc.c.a
        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Tb.c.b<Boolean, Object> f22919h = new Yb.g(k.a(), true);

    /* JADX INFO: compiled from: InternalObservableUtils.java */
    static final class b implements Xb.d<Object, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<?> f22921a;

        public b(Class<?> cls) {
            this.f22921a = cls;
        }

        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(Object obj) {
            return Boolean.valueOf(this.f22921a.isInstance(obj));
        }
    }

    public static Xb.d<Object, Boolean> a(Class<?> cls) {
        return new b(cls);
    }
}
