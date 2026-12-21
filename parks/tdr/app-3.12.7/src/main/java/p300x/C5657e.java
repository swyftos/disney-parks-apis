package p300x;

/* JADX INFO: renamed from: x.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StateObservable_ErrorWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5657e extends s0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f59974a;

    C5657e(Throwable th) {
        if (th == null) {
            throw new NullPointerException("Null error");
        }
        this.f59974a = th;
    }

    @Override // x.s0.a
    public Throwable a() {
        return this.f59974a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s0.a) {
            return this.f59974a.equals(((s0.a) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f59974a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f59974a + "}";
    }
}
