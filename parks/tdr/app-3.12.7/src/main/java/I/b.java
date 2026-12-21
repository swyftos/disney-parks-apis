package I;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: AutoValue_OutConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f2630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f2633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f2634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f2636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f2637h;

    b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f2630a = uuid;
        this.f2631b = i10;
        this.f2632c = i11;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f2633d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f2634e = size;
        this.f2635f = i12;
        this.f2636g = z10;
        this.f2637h = z11;
    }

    @Override // I.f
    public Rect a() {
        return this.f2633d;
    }

    @Override // I.f
    public int b() {
        return this.f2632c;
    }

    @Override // I.f
    public int c() {
        return this.f2635f;
    }

    @Override // I.f
    public Size d() {
        return this.f2634e;
    }

    @Override // I.f
    public int e() {
        return this.f2631b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f2630a.equals(fVar.f()) && this.f2631b == fVar.e() && this.f2632c == fVar.b() && this.f2633d.equals(fVar.a()) && this.f2634e.equals(fVar.d()) && this.f2635f == fVar.c() && this.f2636g == fVar.g() && this.f2637h == fVar.k()) {
                return true;
            }
        }
        return false;
    }

    @Override // I.f
    UUID f() {
        return this.f2630a;
    }

    @Override // I.f
    public boolean g() {
        return this.f2636g;
    }

    public int hashCode() {
        return ((((((((((((((this.f2630a.hashCode() ^ 1000003) * 1000003) ^ this.f2631b) * 1000003) ^ this.f2632c) * 1000003) ^ this.f2633d.hashCode()) * 1000003) ^ this.f2634e.hashCode()) * 1000003) ^ this.f2635f) * 1000003) ^ (this.f2636g ? 1231 : 1237)) * 1000003) ^ (this.f2637h ? 1231 : 1237);
    }

    @Override // I.f
    public boolean k() {
        return this.f2637h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f2630a + ", getTargets=" + this.f2631b + ", getFormat=" + this.f2632c + ", getCropRect=" + this.f2633d + ", getSize=" + this.f2634e + ", getRotationDegrees=" + this.f2635f + ", isMirroring=" + this.f2636g + ", shouldRespectInputCropRect=" + this.f2637h + "}";
    }
}
