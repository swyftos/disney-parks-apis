package p059l2;

/* JADX INFO: compiled from: Preference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f18048b;

    public d(String str, boolean z4) {
        this(str, z4 ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f18047a.equals(dVar.f18047a)) {
            return false;
        }
        Long l5 = this.f18048b;
        if (l5 != null) {
            return l5.equals(dVar.f18048b);
        }
        return dVar.f18048b == null;
    }

    public int hashCode() {
        int iHashCode = this.f18047a.hashCode() * 31;
        Long l5 = this.f18048b;
        return iHashCode + (l5 != null ? l5.hashCode() : 0);
    }

    public d(String str, long j5) {
        this.f18047a = str;
        this.f18048b = Long.valueOf(j5);
    }
}
