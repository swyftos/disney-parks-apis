package p082g2;

/* JADX INFO: compiled from: NetworkState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33451d;

    public b(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f33448a = z10;
        this.f33449b = z11;
        this.f33450c = z12;
        this.f33451d = z13;
    }

    public boolean a() {
        return this.f33448a;
    }

    public boolean b() {
        return this.f33450c;
    }

    public boolean c() {
        return this.f33451d;
    }

    public boolean d() {
        return this.f33449b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f33448a == bVar.f33448a && this.f33449b == bVar.f33449b && this.f33450c == bVar.f33450c && this.f33451d == bVar.f33451d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r10 = this.f33448a;
        int i10 = r10;
        if (this.f33449b) {
            i10 = r10 + 16;
        }
        int i11 = i10;
        if (this.f33450c) {
            i11 = i10 + 256;
        }
        return this.f33451d ? i11 + 4096 : i11;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f33448a), Boolean.valueOf(this.f33449b), Boolean.valueOf(this.f33450c), Boolean.valueOf(this.f33451d));
    }
}
