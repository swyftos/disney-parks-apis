package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p300x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class IncorrectJpegMetadataQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f16945a = new HashSet(Arrays.asList("A24"));

    private boolean c(byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                return true;
            }
            i10 += (((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255)) + 2;
        }
        return false;
    }

    private int d(byte[] bArr) {
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i11 > bArr.length) {
                return -1;
            }
            if (bArr[i10] == -1 && bArr[i11] == -40) {
                return i10;
            }
            i10 = i11;
        }
    }

    private static boolean e() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f16945a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    static boolean g() {
        return e();
    }

    public byte[] f(n nVar) {
        int iD = 0;
        ByteBuffer byteBufferB = nVar.j0()[0].b();
        byte[] bArr = new byte[byteBufferB.capacity()];
        byteBufferB.rewind();
        byteBufferB.get(bArr);
        return (c(bArr) || (iD = d(bArr)) != -1) ? Arrays.copyOfRange(bArr, iD, byteBufferB.limit()) : bArr;
    }
}
