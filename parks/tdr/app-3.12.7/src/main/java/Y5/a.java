package Y5;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_HeartBeatResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f13647b;

    a(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f13646a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f13647b = list;
    }

    @Override // Y5.l
    public List<String> b() {
        return this.f13647b;
    }

    @Override // Y5.l
    public String c() {
        return this.f13646a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f13646a.equals(lVar.c()) && this.f13647b.equals(lVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f13647b.hashCode() ^ ((this.f13646a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f13646a + ", usedDates=" + this.f13647b + "}";
    }
}
