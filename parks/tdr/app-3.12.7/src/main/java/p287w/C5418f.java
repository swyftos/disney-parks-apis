package p287w;

import androidx.camera.core.n;

/* JADX INFO: renamed from: w.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_InputPacket.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5418f extends O.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f57850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f57851b;

    C5418f(P p10, n nVar) {
        if (p10 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f57850a = p10;
        if (nVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f57851b = nVar;
    }

    @Override // w.O.b
    n a() {
        return this.f57851b;
    }

    @Override // w.O.b
    P b() {
        return this.f57850a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O.b) {
            O.b bVar = (O.b) obj;
            if (this.f57850a.equals(bVar.b()) && this.f57851b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f57851b.hashCode() ^ ((this.f57850a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f57850a + ", imageProxy=" + this.f57851b + "}";
    }
}
