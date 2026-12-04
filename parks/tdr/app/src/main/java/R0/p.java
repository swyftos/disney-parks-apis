package R0;

/* JADX INFO: compiled from: RendererConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f3815c = new p(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3817b;

    public p(int i5, boolean z4) {
        this.f3816a = i5;
        this.f3817b = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p.class == obj.getClass()) {
            p pVar = (p) obj;
            if (this.f3816a == pVar.f3816a && this.f3817b == pVar.f3817b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f3816a << 1) + (this.f3817b ? 1 : 0);
    }
}
