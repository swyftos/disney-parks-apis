package Q0;

/* JADX INFO: compiled from: RendererConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f10028c = new p(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10030b;

    public p(int i10, boolean z10) {
        this.f10029a = i10;
        this.f10030b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p.class == obj.getClass()) {
            p pVar = (p) obj;
            if (this.f10029a == pVar.f10029a && this.f10030b == pVar.f10030b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f10029a << 1) + (this.f10030b ? 1 : 0);
    }
}
