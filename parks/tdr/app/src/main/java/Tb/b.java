package Tb;

/* JADX INFO: compiled from: Notification.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b<T> {
    private static final b<Void> d = new b<>(a.OnCompleted, null, null);
    private final a a;
    private final Throwable b;
    private final T c;

    /* JADX INFO: compiled from: Notification.java */
    public enum a {
        OnNext,
        OnError,
        OnCompleted
    }

    private b(a aVar, T t, Throwable th) {
        this.c = t;
        this.b = th;
        this.a = aVar;
    }

    public a a() {
        return this.a;
    }

    public Throwable b() {
        return this.b;
    }

    public T c() {
        return this.c;
    }

    public boolean d() {
        return f() && this.b != null;
    }

    public boolean e() {
        return g() && this.c != null;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj.getClass() != b.class) {
            return false;
        }
        b bVar = (b) obj;
        if (bVar.a() != a()) {
            return false;
        }
        if (e() && !c().equals(bVar.c())) {
            return false;
        }
        if (d() && !b().equals(bVar.b())) {
            return false;
        }
        if (e() || d() || !bVar.e()) {
            return e() || d() || !bVar.d();
        }
        return false;
    }

    public boolean f() {
        return a() == a.OnError;
    }

    public boolean g() {
        return a() == a.OnNext;
    }

    public int hashCode() {
        int iHashCode = a().hashCode();
        if (e()) {
            iHashCode = (iHashCode * 31) + c().hashCode();
        }
        return d() ? (iHashCode * 31) + b().hashCode() : iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(super.toString());
        sb2.append(" ");
        sb2.append(a());
        if (e()) {
            sb2.append(" ");
            sb2.append(c());
        }
        if (d()) {
            sb2.append(" ");
            sb2.append(b().getMessage());
        }
        sb2.append("]");
        return sb2.toString();
    }
}
