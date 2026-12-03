package N4;

import android.os.SystemClock;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I5 {
    public static void a(C0681x5 c0681x5, int i, int i2, long j, int i3, int i4, int i9, int i10) {
        c0681x5.c(b(i, i2, j, i3, i4, i9, i10), F3.INPUT_IMAGE_CONSTRUCTION);
    }

    private static H5 b(int i, int i2, long j, int i3, int i4, int i9, int i10) {
        return new H5(i, i2, i9, i3, i4, SystemClock.elapsedRealtime() - j, i10);
    }
}
