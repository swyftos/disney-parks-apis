package p108w;

import androidx.camera.core.n;

/* JADX INFO: renamed from: w.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_InputPacket.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1410f extends O.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f20535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f20536b;

    C1410f(P p5, n nVar) {
        if (p5 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f20535a = p5;
        if (nVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f20536b = nVar;
    }

    @Override // w.O.b
    n a() {
        return this.f20536b;
    }

    @Override // w.O.b
    P b() {
        return this.f20535a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O.b) {
            O.b bVar = (O.b) obj;
            if (this.f20535a.equals(bVar.b()) && this.f20536b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20536b.hashCode() ^ ((this.f20535a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f20535a + ", imageProxy=" + this.f20536b + "}";
    }
}
