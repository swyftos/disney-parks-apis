package E;

import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;

/* JADX INFO: compiled from: InvalidJpegDataParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LargeJpegImageQuirk f779a = (LargeJpegImageQuirk) androidx.camera.core.internal.compat.quirk.a.b(LargeJpegImageQuirk.class);

    public static int a(byte[] bArr) {
        byte b5;
        int i5 = 2;
        while (i5 + 4 <= bArr.length && (b5 = bArr[i5]) == -1) {
            int i6 = i5 + 2;
            int i7 = ((bArr[i6] & 255) << 8) | (bArr[i5 + 3] & 255);
            if (b5 == -1 && bArr[i5 + 1] == -38) {
                while (true) {
                    int i8 = i6 + 2;
                    if (i8 > bArr.length) {
                        return -1;
                    }
                    if (bArr[i6] == -1 && bArr[i6 + 1] == -39) {
                        return i8;
                    }
                    i6++;
                }
            } else {
                i5 += i7 + 2;
            }
        }
        return -1;
    }

    public int b(byte[] bArr) {
        LargeJpegImageQuirk largeJpegImageQuirk = this.f779a;
        if (largeJpegImageQuirk == null || !largeJpegImageQuirk.g(bArr)) {
            return bArr.length;
        }
        int iA = a(bArr);
        return iA != -1 ? iA : bArr.length;
    }
}
