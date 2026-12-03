package I;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: AutoValue_OutConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f1267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f1270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f1271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f1273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f1274h;

    b(UUID uuid, int i5, int i6, Rect rect, Size size, int i7, boolean z4, boolean z5) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f1267a = uuid;
        this.f1268b = i5;
        this.f1269c = i6;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f1270d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f1271e = size;
        this.f1272f = i7;
        this.f1273g = z4;
        this.f1274h = z5;
    }

    @Override // I.f
    public Rect a() {
        return this.f1270d;
    }

    @Override // I.f
    public int b() {
        return this.f1269c;
    }

    @Override // I.f
    public int c() {
        return this.f1272f;
    }

    @Override // I.f
    public Size d() {
        return this.f1271e;
    }

    @Override // I.f
    public int e() {
        return this.f1268b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f1267a.equals(fVar.f()) && this.f1268b == fVar.e() && this.f1269c == fVar.b() && this.f1270d.equals(fVar.a()) && this.f1271e.equals(fVar.d()) && this.f1272f == fVar.c() && this.f1273g == fVar.g() && this.f1274h == fVar.k()) {
                return true;
            }
        }
        return false;
    }

    @Override // I.f
    UUID f() {
        return this.f1267a;
    }

    @Override // I.f
    public boolean g() {
        return this.f1273g;
    }

    public int hashCode() {
        return ((((((((((((((this.f1267a.hashCode() ^ 1000003) * 1000003) ^ this.f1268b) * 1000003) ^ this.f1269c) * 1000003) ^ this.f1270d.hashCode()) * 1000003) ^ this.f1271e.hashCode()) * 1000003) ^ this.f1272f) * 1000003) ^ (this.f1273g ? 1231 : 1237)) * 1000003) ^ (this.f1274h ? 1231 : 1237);
    }

    @Override // I.f
    public boolean k() {
        return this.f1274h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f1267a + ", getTargets=" + this.f1268b + ", getFormat=" + this.f1269c + ", getCropRect=" + this.f1270d + ", getSize=" + this.f1271e + ", getRotationDegrees=" + this.f1272f + ", isMirroring=" + this.f1273g + ", shouldRespectInputCropRect=" + this.f1274h + "}";
    }
}
