package z5;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class k0 extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24840b;

    public k0(int i6, int i7) {
        super(a(i6, i7));
        this.f24839a = i6;
        this.f24840b = i7;
    }

    private static String a(int i6, int i7) {
        if (i6 == 0) {
            return "Player stuck buffering and not loading for " + i7 + " ms";
        }
        if (i6 == 1) {
            return "Player stuck buffering with no progress for " + i7 + " ms";
        }
        if (i6 == 2) {
            return "Player stuck playing with no progress for " + i7 + " ms";
        }
        if (i6 == 3) {
            return "Player stuck playing without ending for " + i7 + " ms";
        }
        if (i6 != 4) {
            throw new IllegalStateException();
        }
        return "Player stuck suppressed for " + i7 + " ms";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k0.class == obj.getClass()) {
            k0 k0Var = (k0) obj;
            if (this.f24839a == k0Var.f24839a && this.f24840b == k0Var.f24840b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f24839a) * 31) + this.f24840b;
    }
}
