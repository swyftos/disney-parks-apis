package ka0;

import java.util.Map;

/* JADX INFO: loaded from: classes30.dex */
final class b extends f {
    private final na0.a a;
    private final Map<ba0.e, f.b> b;

    b(na0.a aVar, Map<ba0.e, f.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.b = map;
    }

    @Override // ka0.f
    na0.a e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.a.equals(fVar.e()) && this.b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // ka0.f
    Map<ba0.e, f.b> h() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
