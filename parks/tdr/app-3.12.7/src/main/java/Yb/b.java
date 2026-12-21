package Yb;

import java.io.Serializable;

/* JADX INFO: compiled from: NotificationLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f13780a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f13781b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f13782c = new C0155b();

    /* JADX INFO: compiled from: NotificationLite.java */
    static class a implements Serializable {
        a() {
        }

        public String toString() {
            return "Notification=>Completed";
        }
    }

    /* JADX INFO: renamed from: Yb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationLite.java */
    static class C0155b implements Serializable {
        C0155b() {
        }

        public String toString() {
            return "Notification=>NULL";
        }
    }

    /* JADX INFO: compiled from: NotificationLite.java */
    private static class c implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f13783a;

        public c(Throwable th) {
            this.f13783a = th;
        }

        public String toString() {
            return "Notification=>Error:" + this.f13783a;
        }
    }

    private b() {
    }

    public static <T> b<T> e() {
        return f13780a;
    }

    public boolean a(Tb.d<? super T> dVar, Object obj) {
        if (obj == f13781b) {
            dVar.a();
            return true;
        }
        if (obj == f13782c) {
            dVar.e(null);
            return false;
        }
        if (obj == null) {
            throw new IllegalArgumentException("The lite notification can not be null");
        }
        if (obj.getClass() == c.class) {
            dVar.onError(((c) obj).f13783a);
            return true;
        }
        dVar.e(obj);
        return false;
    }

    public Object b() {
        return f13781b;
    }

    public Object c(Throwable th) {
        return new c(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T d(Object obj) {
        if (obj == f13782c) {
            return null;
        }
        return obj;
    }

    public Object f(T t10) {
        return t10 == null ? f13782c : t10;
    }
}
