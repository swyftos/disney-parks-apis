package p039h2;

/* JADX INFO: compiled from: NetworkState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17489d;

    public b(boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f17486a = z4;
        this.f17487b = z5;
        this.f17488c = z6;
        this.f17489d = z7;
    }

    public boolean a() {
        return this.f17486a;
    }

    public boolean b() {
        return this.f17488c;
    }

    public boolean c() {
        return this.f17489d;
    }

    public boolean d() {
        return this.f17487b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f17486a == bVar.f17486a && this.f17487b == bVar.f17487b && this.f17488c == bVar.f17488c && this.f17489d == bVar.f17489d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r5 = this.f17486a;
        int i5 = r5;
        if (this.f17487b) {
            i5 = r5 + 16;
        }
        int i6 = i5;
        if (this.f17488c) {
            i6 = i5 + 256;
        }
        return this.f17489d ? i6 + 4096 : i6;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f17486a), Boolean.valueOf(this.f17487b), Boolean.valueOf(this.f17488c), Boolean.valueOf(this.f17489d));
    }
}
