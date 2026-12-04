package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class IncorrectJpegMetadataQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f7593a = new HashSet(Arrays.asList("A24"));

    private boolean c(byte[] bArr) {
        byte b5;
        int i5 = 2;
        while (i5 + 4 <= bArr.length && (b5 = bArr[i5]) == -1) {
            if (b5 == -1 && bArr[i5 + 1] == -38) {
                return true;
            }
            i5 += (((bArr[i5 + 2] & 255) << 8) | (bArr[i5 + 3] & 255)) + 2;
        }
        return false;
    }

    private int d(byte[] bArr) {
        int i5 = 2;
        while (true) {
            int i6 = i5 + 1;
            if (i6 > bArr.length) {
                return -1;
            }
            if (bArr[i5] == -1 && bArr[i6] == -40) {
                return i5;
            }
            i5 = i6;
        }
    }

    private static boolean e() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f7593a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    static boolean g() {
        return e();
    }

    public byte[] f(n nVar) {
        int iD = 0;
        ByteBuffer byteBufferB = nVar.g0()[0].b();
        byte[] bArr = new byte[byteBufferB.capacity()];
        byteBufferB.rewind();
        byteBufferB.get(bArr);
        return (c(bArr) || (iD = d(bArr)) != -1) ? Arrays.copyOfRange(bArr, iD, byteBufferB.limit()) : bArr;
    }
}
