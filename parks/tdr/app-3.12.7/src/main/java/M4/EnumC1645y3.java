package M4;

/* JADX INFO: renamed from: M4.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public enum EnumC1645y3 implements InterfaceC1523h {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8718a;

    EnumC1645y3(int i10) {
        this.f8718a = i10;
    }

    @Override // M4.InterfaceC1523h
    public final int zza() {
        return this.f8718a;
    }
}
