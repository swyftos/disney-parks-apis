package p300x;

/* JADX INFO: renamed from: x.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Identifier.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5654b extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f59966a;

    C5654b(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f59966a = obj;
    }

    @Override // p300x.Q
    public Object b() {
        return this.f59966a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Q) {
            return this.f59966a.equals(((Q) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f59966a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f59966a + "}";
    }
}
