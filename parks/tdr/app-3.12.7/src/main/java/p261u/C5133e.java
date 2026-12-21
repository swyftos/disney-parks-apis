package p261u;

import android.graphics.Rect;
import android.util.Size;
import p300x.InterfaceC5677z;

/* JADX INFO: renamed from: u.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_CameraInputInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5133e extends c0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f54672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f54673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC5677z f54674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f54675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f54676e;

    C5133e(Size size, Rect rect, InterfaceC5677z interfaceC5677z, int i10, boolean z10) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f54672a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f54673b = rect;
        this.f54674c = interfaceC5677z;
        this.f54675d = i10;
        this.f54676e = z10;
    }

    @Override // u.c0.a
    public InterfaceC5677z a() {
        return this.f54674c;
    }

    @Override // u.c0.a
    public Rect b() {
        return this.f54673b;
    }

    @Override // u.c0.a
    public Size c() {
        return this.f54672a;
    }

    @Override // u.c0.a
    public boolean d() {
        return this.f54676e;
    }

    @Override // u.c0.a
    public int e() {
        return this.f54675d;
    }

    public boolean equals(Object obj) {
        InterfaceC5677z interfaceC5677z;
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0.a) {
            c0.a aVar = (c0.a) obj;
            if (this.f54672a.equals(aVar.c()) && this.f54673b.equals(aVar.b()) && ((interfaceC5677z = this.f54674c) != null ? interfaceC5677z.equals(aVar.a()) : aVar.a() == null) && this.f54675d == aVar.e() && this.f54676e == aVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f54672a.hashCode() ^ 1000003) * 1000003) ^ this.f54673b.hashCode()) * 1000003;
        InterfaceC5677z interfaceC5677z = this.f54674c;
        return (this.f54676e ? 1231 : 1237) ^ ((((iHashCode ^ (interfaceC5677z == null ? 0 : interfaceC5677z.hashCode())) * 1000003) ^ this.f54675d) * 1000003);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f54672a + ", inputCropRect=" + this.f54673b + ", cameraInternal=" + this.f54674c + ", rotationDegrees=" + this.f54675d + ", mirroring=" + this.f54676e + "}";
    }
}
