package p134k2;

/* JADX INFO: compiled from: SystemIdInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47015b;

    public g(String str, int i10) {
        this.f47014a = str;
        this.f47015b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f47015b != gVar.f47015b) {
            return false;
        }
        return this.f47014a.equals(gVar.f47014a);
    }

    public int hashCode() {
        return (this.f47014a.hashCode() * 31) + this.f47015b;
    }
}
