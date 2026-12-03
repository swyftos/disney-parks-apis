package q4;

/* JADX INFO: renamed from: q4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1358b extends AbstractC1367k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i4.o f19598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i4.i f19599c;

    C1358b(long j5, i4.o oVar, i4.i iVar) {
        this.f19597a = j5;
        if (oVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f19598b = oVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f19599c = iVar;
    }

    @Override // q4.AbstractC1367k
    public i4.i b() {
        return this.f19599c;
    }

    @Override // q4.AbstractC1367k
    public long c() {
        return this.f19597a;
    }

    @Override // q4.AbstractC1367k
    public i4.o d() {
        return this.f19598b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1367k) {
            AbstractC1367k abstractC1367k = (AbstractC1367k) obj;
            if (this.f19597a == abstractC1367k.c() && this.f19598b.equals(abstractC1367k.d()) && this.f19599c.equals(abstractC1367k.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j5 = this.f19597a;
        return this.f19599c.hashCode() ^ ((((((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003) ^ this.f19598b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f19597a + ", transportContext=" + this.f19598b + ", event=" + this.f19599c + "}";
    }
}
