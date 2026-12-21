package L4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class V9 extends X9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f6147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f6148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f6149d;

    V9(float f10, float f11, float f12, float f13, float f14) {
        this.f6146a = f10;
        this.f6147b = f11;
        this.f6148c = f12;
        this.f6149d = f13;
    }

    @Override // L4.X9
    final float a() {
        return 0.0f;
    }

    @Override // L4.X9
    final float b() {
        return this.f6148c;
    }

    @Override // L4.X9
    final float c() {
        return this.f6146a;
    }

    @Override // L4.X9
    final float d() {
        return this.f6149d;
    }

    @Override // L4.X9
    final float e() {
        return this.f6147b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof X9) {
            X9 x10 = (X9) obj;
            if (Float.floatToIntBits(this.f6146a) == Float.floatToIntBits(x10.c()) && Float.floatToIntBits(this.f6147b) == Float.floatToIntBits(x10.e()) && Float.floatToIntBits(this.f6148c) == Float.floatToIntBits(x10.b()) && Float.floatToIntBits(this.f6149d) == Float.floatToIntBits(x10.d())) {
                int iFloatToIntBits = Float.floatToIntBits(0.0f);
                x10.a();
                if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.f6146a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f6147b)) * 1000003) ^ Float.floatToIntBits(this.f6148c);
        return ((Float.floatToIntBits(this.f6149d) ^ (iFloatToIntBits * 1000003)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.f6146a + ", yMin=" + this.f6147b + ", xMax=" + this.f6148c + ", yMax=" + this.f6149d + ", confidenceScore=0.0}";
    }
}
