package la0;

/* JADX INFO: loaded from: classes30.dex */
final class b extends k {
    private final long a;
    private final da0.o b;
    private final da0.i c;

    b(long j, da0.o oVar, da0.i iVar) {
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

    @Override // la0.k
    public da0.i b() {
        return this.c;
    }

    @Override // la0.k
    public long c() {
        return this.a;
    }

    @Override // la0.k
    public da0.o d() {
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
