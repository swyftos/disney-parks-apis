package Yb;

import java.io.Serializable;

/* JADX INFO: compiled from: NotificationLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b<T> {
    private static final b a = new b();
    private static final Object b = new a();
    private static final Object c = new C0056b();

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
    static class C0056b implements Serializable {
        C0056b() {
        }

        public String toString() {
            return "Notification=>NULL";
        }
    }

    /* JADX INFO: compiled from: NotificationLite.java */
    private static class c implements Serializable {
        final Throwable a;

        public c(Throwable th) {
            this.a = th;
        }

        public String toString() {
            return "Notification=>Error:" + this.a;
        }
    }

    private b() {
    }

    public static <T> b<T> e() {
        return a;
    }

    public boolean a(Tb.d<? super T> dVar, Object obj) {
        if (obj == b) {
            dVar.a();
            return true;
        }
        if (obj == c) {
            dVar.e(null);
            return false;
        }
        if (obj == null) {
            throw new IllegalArgumentException("The lite notification can not be null");
        }
        if (obj.getClass() == c.class) {
            dVar.onError(((c) obj).a);
            return true;
        }
        dVar.e(obj);
        return false;
    }

    public Object b() {
        return b;
    }

    public Object c(Throwable th) {
        return new c(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T d(Object obj) {
        if (obj == c) {
            return null;
        }
        return obj;
    }

    public Object f(T t) {
        return t == null ? c : t;
    }
}
