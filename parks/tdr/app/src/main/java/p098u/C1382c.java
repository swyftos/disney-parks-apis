package p098u;

/* JADX INFO: renamed from: u.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraState_StateError.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1382c extends AbstractC1396q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f19986b;

    C1382c(int i5, Throwable th) {
        this.f19985a = i5;
        this.f19986b = th;
    }

    @Override // p098u.AbstractC1396q.a
    public Throwable c() {
        return this.f19986b;
    }

    @Override // p098u.AbstractC1396q.a
    public int d() {
        return this.f19985a;
    }

    public boolean equals(Object obj) {
        Throwable th;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1396q.a) {
            AbstractC1396q.a aVar = (AbstractC1396q.a) obj;
            if (this.f19985a == aVar.d() && ((th = this.f19986b) != null ? th.equals(aVar.c()) : aVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i5 = (this.f19985a ^ 1000003) * 1000003;
        Throwable th = this.f19986b;
        return (th == null ? 0 : th.hashCode()) ^ i5;
    }

    public String toString() {
        return "StateError{code=" + this.f19985a + ", cause=" + this.f19986b + "}";
    }
}
