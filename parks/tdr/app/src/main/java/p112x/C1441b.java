package p112x;

/* JADX INFO: renamed from: x.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Identifier.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1441b extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21171a;

    C1441b(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f21171a = obj;
    }

    @Override // p112x.Q
    public Object b() {
        return this.f21171a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Q) {
            return this.f21171a.equals(((Q) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f21171a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f21171a + "}";
    }
}
