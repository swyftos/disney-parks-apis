package p261u;

/* JADX INFO: renamed from: u.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraState_StateError.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5131c extends AbstractC5145q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f54667b;

    C5131c(int i10, Throwable th) {
        this.f54666a = i10;
        this.f54667b = th;
    }

    @Override // p261u.AbstractC5145q.a
    public Throwable c() {
        return this.f54667b;
    }

    @Override // p261u.AbstractC5145q.a
    public int d() {
        return this.f54666a;
    }

    public boolean equals(Object obj) {
        Throwable th;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5145q.a) {
            AbstractC5145q.a aVar = (AbstractC5145q.a) obj;
            if (this.f54666a == aVar.d() && ((th = this.f54667b) != null ? th.equals(aVar.c()) : aVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (this.f54666a ^ 1000003) * 1000003;
        Throwable th = this.f54667b;
        return (th == null ? 0 : th.hashCode()) ^ i10;
    }

    public String toString() {
        return "StateError{code=" + this.f54666a + ", cause=" + this.f54667b + "}";
    }
}
