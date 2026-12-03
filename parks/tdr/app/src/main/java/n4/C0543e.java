package N4;

/* JADX INFO: renamed from: N4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0543e implements InterfaceC0578j {
    private final int a;
    private final EnumC0571i b;

    C0543e(int i, EnumC0571i enumC0571i) {
        this.a = i;
        this.b = enumC0571i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC0578j.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC0578j)) {
            return false;
        }
        InterfaceC0578j interfaceC0578j = (InterfaceC0578j) obj;
        return this.a == interfaceC0578j.zza() && this.b.equals(interfaceC0578j.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (this.b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
    }

    @Override // N4.InterfaceC0578j
    public final int zza() {
        return this.a;
    }

    @Override // N4.InterfaceC0578j
    public final EnumC0571i zzb() {
        return this.b;
    }
}
