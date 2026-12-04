package N4;

/* JADX INFO: renamed from: N4.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public enum EnumC0686y3 implements InterfaceC0564h {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);

    private final int a;

    EnumC0686y3(int i) {
        this.a = i;
    }

    @Override // N4.InterfaceC0564h
    public final int zza() {
        return this.a;
    }
}
