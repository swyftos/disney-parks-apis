package p098u;

/* JADX INFO: renamed from: u.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_Event.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1385f extends c0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c0 f19999b;

    C1385f(int i5, c0 c0Var) {
        this.f19998a = i5;
        if (c0Var == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f19999b = c0Var;
    }

    @Override // u.c0.b
    public int a() {
        return this.f19998a;
    }

    @Override // u.c0.b
    public c0 b() {
        return this.f19999b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0.b) {
            c0.b bVar = (c0.b) obj;
            if (this.f19998a == bVar.a() && this.f19999b.equals(bVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f19999b.hashCode() ^ ((this.f19998a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Event{eventCode=" + this.f19998a + ", surfaceOutput=" + this.f19999b + "}";
    }
}
