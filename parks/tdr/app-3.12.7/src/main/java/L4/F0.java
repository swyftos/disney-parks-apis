package L4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class F0 implements K0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final J0 f5424b;

    F0(int i10, J0 j10) {
        this.f5423a = i10;
        this.f5424b = j10;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return K0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        K0 k10 = (K0) obj;
        return this.f5423a == k10.zza() && this.f5424b.equals(k10.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f5423a ^ 14552422) + (this.f5424b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f5423a + "intEncoding=" + this.f5424b + ')';
    }

    @Override // L4.K0
    public final int zza() {
        return this.f5423a;
    }

    @Override // L4.K0
    public final J0 zzb() {
        return this.f5424b;
    }
}
