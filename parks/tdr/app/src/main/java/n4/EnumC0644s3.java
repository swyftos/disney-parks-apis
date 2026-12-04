package N4;

/* JADX INFO: renamed from: N4.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public enum EnumC0644s3 implements InterfaceC0564h {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6),
    CV_PIXEL_BUFFER_REF(9);

    private final int a;

    EnumC0644s3(int i) {
        this.a = i;
    }

    @Override // N4.InterfaceC0564h
    public final int zza() {
        return this.a;
    }
}
