package p261u;

/* JADX INFO: renamed from: u.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_Event.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5134f extends c0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c0 f54680b;

    C5134f(int i10, c0 c0Var) {
        this.f54679a = i10;
        if (c0Var == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f54680b = c0Var;
    }

    @Override // u.c0.b
    public int a() {
        return this.f54679a;
    }

    @Override // u.c0.b
    public c0 b() {
        return this.f54680b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0.b) {
            c0.b bVar = (c0.b) obj;
            if (this.f54679a == bVar.a() && this.f54680b.equals(bVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f54680b.hashCode() ^ ((this.f54679a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Event{eventCode=" + this.f54679a + ", surfaceOutput=" + this.f54680b + "}";
    }
}
