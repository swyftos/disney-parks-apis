package M4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class F0 implements K0 {
    private final int a;
    private final J0 b;

    F0(int i, J0 j0) {
        this.a = i;
        this.b = j0;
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
        K0 k0 = (K0) obj;
        return this.a == k0.zza() && this.b.equals(k0.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (this.b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
    }

    @Override // M4.K0
    public final int zza() {
        return this.a;
    }

    @Override // M4.K0
    public final J0 zzb() {
        return this.b;
    }
}
