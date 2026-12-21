package M4;

/* JADX INFO: renamed from: M4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1502e implements InterfaceC1537j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC1530i f8233b;

    C1502e(int i10, EnumC1530i enumC1530i) {
        this.f8232a = i10;
        this.f8233b = enumC1530i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC1537j.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC1537j)) {
            return false;
        }
        InterfaceC1537j interfaceC1537j = (InterfaceC1537j) obj;
        return this.f8232a == interfaceC1537j.zza() && this.f8233b.equals(interfaceC1537j.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f8232a ^ 14552422) + (this.f8233b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f8232a + "intEncoding=" + this.f8233b + ')';
    }

    @Override // M4.InterfaceC1537j
    public final int zza() {
        return this.f8232a;
    }

    @Override // M4.InterfaceC1537j
    public final EnumC1530i zzb() {
        return this.f8233b;
    }
}
