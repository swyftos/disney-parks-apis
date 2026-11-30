package hk0;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ne {
    public static final String a(MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkNotNullParameter(bufferInfo, "<this>");
        return "{flag:" + bufferInfo.flags + ",size:" + bufferInfo.size + ",time:" + bufferInfo.presentationTimeUs + '}';
    }

    public static final String b(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byteBufferAsReadOnlyBuffer.position(i);
        try {
            byte[] bArr = new byte[2];
            byteBufferAsReadOnlyBuffer.get(bArr, 0, 2);
            String string = Arrays.toString(bArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
            return string;
        } catch (Exception unused) {
            return null;
        }
    }
}
