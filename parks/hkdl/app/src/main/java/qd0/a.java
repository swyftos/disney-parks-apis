package qd0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_common.zzms;
import com.google.android.gms.internal.mlkit_vision_common.zzmu;
import com.google.mlkit.common.sdkinternal.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class a implements h {
    private volatile Bitmap a;
    private volatile ByteBuffer b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final Matrix g;

    private a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4) {
        boolean z;
        if (i4 == 842094169) {
            z = true;
        } else if (i4 == 17) {
            i4 = 17;
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        this.b = (ByteBuffer) Preconditions.checkNotNull(byteBuffer);
        Preconditions.checkArgument(byteBuffer.limit() > i * i2, "Image dimension, ByteBuffer size and format don't match. Please check if the ByteBuffer is in the decalred format.");
        byteBuffer.rewind();
        this.c = i;
        this.d = i2;
        k(i3);
        this.e = i3;
        this.f = i4;
        this.g = null;
    }

    public static a a(byte[] bArr, int i, int i2, int i3, int i4) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a aVar = new a(ByteBuffer.wrap((byte[]) Preconditions.checkNotNull(bArr)), i, i2, i3, i4);
        l(i4, 2, jElapsedRealtime, i2, i, bArr.length, i3);
        return aVar;
    }

    private static int k(int i) {
        boolean z = true;
        if (i != 0 && i != 90 && i != 180) {
            if (i == 270) {
                i = 270;
            } else {
                z = false;
            }
        }
        Preconditions.checkArgument(z, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i;
    }

    private static void l(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        zzmu.zza(zzms.zzb("vision-common"), i, i2, j, i3, i4, i5, i6);
    }

    @KeepForSdk
    public Bitmap b() {
        return this.a;
    }

    @KeepForSdk
    public ByteBuffer c() {
        return this.b;
    }

    @KeepForSdk
    public Matrix d() {
        return this.g;
    }

    @KeepForSdk
    public int e() {
        return this.f;
    }

    @KeepForSdk
    public int f() {
        return this.d;
    }

    @KeepForSdk
    public Image g() {
        return null;
    }

    @KeepForSdk
    public Image.Plane[] h() {
        return null;
    }

    @KeepForSdk
    public int i() {
        return this.e;
    }

    @KeepForSdk
    public int j() {
        return this.c;
    }
}
