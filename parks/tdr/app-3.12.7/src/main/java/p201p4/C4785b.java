package p201p4;

import p097h4.i;
import p097h4.o;

/* JADX INFO: renamed from: p4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4785b extends AbstractC4794k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f50034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f50035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f50036c;

    C4785b(long j10, o oVar, i iVar) {
        this.f50034a = j10;
        if (oVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f50035b = oVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f50036c = iVar;
    }

    @Override // p201p4.AbstractC4794k
    public i b() {
        return this.f50036c;
    }

    @Override // p201p4.AbstractC4794k
    public long c() {
        return this.f50034a;
    }

    @Override // p201p4.AbstractC4794k
    public o d() {
        return this.f50035b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4794k) {
            AbstractC4794k abstractC4794k = (AbstractC4794k) obj;
            if (this.f50034a == abstractC4794k.c() && this.f50035b.equals(abstractC4794k.d()) && this.f50036c.equals(abstractC4794k.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f50034a;
        return this.f50036c.hashCode() ^ ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f50035b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f50034a + ", transportContext=" + this.f50035b + ", event=" + this.f50036c + "}";
    }
}
