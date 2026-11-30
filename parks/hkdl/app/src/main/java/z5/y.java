package z5;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class y {
    public static void a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void b(MediaFormat mediaFormat, x5.g gVar) {
        if (gVar != null) {
            d(mediaFormat, "color-transfer", gVar.f23039c);
            d(mediaFormat, "color-standard", gVar.f23037a);
            d(mediaFormat, "color-range", gVar.f23038b);
            a(mediaFormat, "hdr-static-info", gVar.f23040d);
        }
    }

    public static void c(MediaFormat mediaFormat, String str, float f6) {
        if (f6 != -1.0f) {
            mediaFormat.setFloat(str, f6);
        }
    }

    public static void d(MediaFormat mediaFormat, String str, int i6) {
        if (i6 != -1) {
            mediaFormat.setInteger(str, i6);
        }
    }

    public static void e(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            mediaFormat.setByteBuffer("csd-" + i6, ByteBuffer.wrap(list.get(i6)));
        }
    }
}
