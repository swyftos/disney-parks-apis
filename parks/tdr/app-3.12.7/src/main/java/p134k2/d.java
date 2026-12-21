package p134k2;

/* JADX INFO: compiled from: Preference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f47010b;

    public d(String str, boolean z10) {
        this(str, z10 ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f47009a.equals(dVar.f47009a)) {
            return false;
        }
        Long l10 = this.f47010b;
        if (l10 != null) {
            return l10.equals(dVar.f47010b);
        }
        return dVar.f47010b == null;
    }

    public int hashCode() {
        int iHashCode = this.f47009a.hashCode() * 31;
        Long l10 = this.f47010b;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public d(String str, long j10) {
        this.f47009a = str;
        this.f47010b = Long.valueOf(j10);
    }
}
