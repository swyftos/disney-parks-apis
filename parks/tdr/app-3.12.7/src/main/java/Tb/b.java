package Tb;

/* JADX INFO: compiled from: Notification.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class b<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b<Void> f11430d = new b<>(a.OnCompleted, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f11431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f11432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f11433c;

    /* JADX INFO: compiled from: Notification.java */
    public enum a {
        OnNext,
        OnError,
        OnCompleted
    }

    private b(a aVar, T t10, Throwable th) {
        this.f11433c = t10;
        this.f11432b = th;
        this.f11431a = aVar;
    }

    public a a() {
        return this.f11431a;
    }

    public Throwable b() {
        return this.f11432b;
    }

    public T c() {
        return this.f11433c;
    }

    public boolean d() {
        return f() && this.f11432b != null;
    }

    public boolean e() {
        return g() && this.f11433c != null;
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
