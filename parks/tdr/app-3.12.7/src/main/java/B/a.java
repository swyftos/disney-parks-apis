package B;

/* JADX INFO: compiled from: AutoValue_ImmutableZoomState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f408d;

    a(float f10, float f11, float f12, float f13) {
        this.f405a = f10;
        this.f406b = f11;
        this.f407c = f12;
        this.f408d = f13;
    }

    @Override // B.e, p261u.q0
    public float a() {
        return this.f406b;
    }

    @Override // B.e, p261u.q0
    public float b() {
        return this.f408d;
    }

    @Override // B.e, p261u.q0
    public float c() {
        return this.f407c;
    }

    @Override // B.e, p261u.q0
    public float d() {
        return this.f405a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (Float.floatToIntBits(this.f405a) == Float.floatToIntBits(eVar.d()) && Float.floatToIntBits(this.f406b) == Float.floatToIntBits(eVar.a()) && Float.floatToIntBits(this.f407c) == Float.floatToIntBits(eVar.c()) && Float.floatToIntBits(this.f408d) == Float.floatToIntBits(eVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f408d) ^ ((((((Float.floatToIntBits(this.f405a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f406b)) * 1000003) ^ Float.floatToIntBits(this.f407c)) * 1000003);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f405a + ", maxZoomRatio=" + this.f406b + ", minZoomRatio=" + this.f407c + ", linearZoom=" + this.f408d + "}";
    }
}
