package p098u;

import android.graphics.Rect;
import android.util.Size;
import p112x.InterfaceC1464z;

/* JADX INFO: renamed from: u.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_CameraInputInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1384e extends c0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f19991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f19992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1464z f19993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f19995e;

    C1384e(Size size, Rect rect, InterfaceC1464z interfaceC1464z, int i5, boolean z4) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f19991a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f19992b = rect;
        this.f19993c = interfaceC1464z;
        this.f19994d = i5;
        this.f19995e = z4;
    }

    @Override // u.c0.a
    public InterfaceC1464z a() {
        return this.f19993c;
    }

    @Override // u.c0.a
    public Rect b() {
        return this.f19992b;
    }

    @Override // u.c0.a
    public Size c() {
        return this.f19991a;
    }

    @Override // u.c0.a
    public boolean d() {
        return this.f19995e;
    }

    @Override // u.c0.a
    public int e() {
        return this.f19994d;
    }

    public boolean equals(Object obj) {
        InterfaceC1464z interfaceC1464z;
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0.a) {
            c0.a aVar = (c0.a) obj;
            if (this.f19991a.equals(aVar.c()) && this.f19992b.equals(aVar.b()) && ((interfaceC1464z = this.f19993c) != null ? interfaceC1464z.equals(aVar.a()) : aVar.a() == null) && this.f19994d == aVar.e() && this.f19995e == aVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f19991a.hashCode() ^ 1000003) * 1000003) ^ this.f19992b.hashCode()) * 1000003;
        InterfaceC1464z interfaceC1464z = this.f19993c;
        return (this.f19995e ? 1231 : 1237) ^ ((((iHashCode ^ (interfaceC1464z == null ? 0 : interfaceC1464z.hashCode())) * 1000003) ^ this.f19994d) * 1000003);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f19991a + ", inputCropRect=" + this.f19992b + ", cameraInternal=" + this.f19993c + ", rotationDegrees=" + this.f19994d + ", mirroring=" + this.f19995e + "}";
    }
}
