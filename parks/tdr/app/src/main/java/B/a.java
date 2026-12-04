package B;

/* JADX INFO: compiled from: AutoValue_ImmutableZoomState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f134d;

    a(float f5, float f6, float f7, float f8) {
        this.f131a = f5;
        this.f132b = f6;
        this.f133c = f7;
        this.f134d = f8;
    }

    @Override // B.e, p098u.q0
    public float a() {
        return this.f132b;
    }

    @Override // B.e, p098u.q0
    public float b() {
        return this.f134d;
    }

    @Override // B.e, p098u.q0
    public float c() {
        return this.f133c;
    }

    @Override // B.e, p098u.q0
    public float d() {
        return this.f131a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (Float.floatToIntBits(this.f131a) == Float.floatToIntBits(eVar.d()) && Float.floatToIntBits(this.f132b) == Float.floatToIntBits(eVar.a()) && Float.floatToIntBits(this.f133c) == Float.floatToIntBits(eVar.c()) && Float.floatToIntBits(this.f134d) == Float.floatToIntBits(eVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f134d) ^ ((((((Float.floatToIntBits(this.f131a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f132b)) * 1000003) ^ Float.floatToIntBits(this.f133c)) * 1000003);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f131a + ", maxZoomRatio=" + this.f132b + ", minZoomRatio=" + this.f133c + ", linearZoom=" + this.f134d + "}";
    }
}
