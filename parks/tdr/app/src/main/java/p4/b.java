package p4;

import java.util.Map;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s4.a f19318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<g4.e, f.b> f19319b;

    b(s4.a aVar, Map<g4.e, f.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f19318a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f19319b = map;
    }

    @Override // p4.f
    s4.a e() {
        return this.f19318a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f19318a.equals(fVar.e()) && this.f19319b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p4.f
    Map<g4.e, f.b> h() {
        return this.f19319b;
    }

    public int hashCode() {
        return this.f19319b.hashCode() ^ ((this.f19318a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f19318a + ", values=" + this.f19319b + "}";
    }
}
