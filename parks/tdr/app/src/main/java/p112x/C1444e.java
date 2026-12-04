package p112x;

/* JADX INFO: renamed from: x.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StateObservable_ErrorWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1444e extends s0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f21179a;

    C1444e(Throwable th) {
        if (th == null) {
            throw new NullPointerException("Null error");
        }
        this.f21179a = th;
    }

    @Override // x.s0.a
    public Throwable a() {
        return this.f21179a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s0.a) {
            return this.f21179a.equals(((s0.a) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f21179a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f21179a + "}";
    }
}
