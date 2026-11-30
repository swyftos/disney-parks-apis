package u90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class b extends k {
    private final long a;
    private final m90.o b;
    private final m90.i c;

    b(long j, m90.o oVar, m90.i iVar) {
        this.a = j;
        if (oVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.b = oVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.c = iVar;
    }

    @Override // u90.k
    public m90.i b() {
        return this.c;
    }

    @Override // u90.k
    public long c() {
        return this.a;
    }

    @Override // u90.k
    public m90.o d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.a == kVar.c() && this.b.equals(kVar.d()) && this.c.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
