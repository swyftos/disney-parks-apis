package M4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class V9 extends X9 {
    private final float a;
    private final float b;
    private final float c;
    private final float d;

    V9(float f, float f2, float f3, float f4, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // M4.X9
    final float a() {
        return 0.0f;
    }

    @Override // M4.X9
    final float b() {
        return this.c;
    }

    @Override // M4.X9
    final float c() {
        return this.a;
    }

    @Override // M4.X9
    final float d() {
        return this.d;
    }

    @Override // M4.X9
    final float e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof X9) {
            X9 x9 = (X9) obj;
            if (Float.floatToIntBits(this.a) == Float.floatToIntBits(x9.c()) && Float.floatToIntBits(this.b) == Float.floatToIntBits(x9.e()) && Float.floatToIntBits(this.c) == Float.floatToIntBits(x9.b()) && Float.floatToIntBits(this.d) == Float.floatToIntBits(x9.d())) {
                int iFloatToIntBits = Float.floatToIntBits(0.0f);
                x9.a();
                if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c);
        return ((Float.floatToIntBits(this.d) ^ (iFloatToIntBits * 1000003)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.a + ", yMin=" + this.b + ", xMax=" + this.c + ", yMax=" + this.d + ", confidenceScore=0.0}";
    }
}
