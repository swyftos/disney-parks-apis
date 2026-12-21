package p188o4;

import java.util.Map;
import p071f4.e;
import p227r4.a;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f49257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<e, f.b> f49258b;

    b(a aVar, Map<e, f.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f49257a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f49258b = map;
    }

    @Override // p188o4.f
    a e() {
        return this.f49257a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f49257a.equals(fVar.e()) && this.f49258b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p188o4.f
    Map<e, f.b> h() {
        return this.f49258b;
    }

    public int hashCode() {
        return this.f49258b.hashCode() ^ ((this.f49257a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f49257a + ", values=" + this.f49258b + "}";
    }
}
