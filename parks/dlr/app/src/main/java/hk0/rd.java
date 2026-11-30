package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rd extends y3 {
    public rd(boolean z, MediaFormat mediaFormat, MediaCodec.BufferInfo originBufferInfo, MediaCodec.BufferInfo bufferInfo, long j, ByteBuffer byteBuffer, Exception exc) {
        Intrinsics.checkNotNullParameter(mediaFormat, "mediaFormat");
        Intrinsics.checkNotNullParameter(originBufferInfo, "originBufferInfo");
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        StringBuilder sb = new StringBuilder("MuxerWriteSampleDataException: isOutOfOrderFrame: ");
        sb.append(z);
        sb.append(",mediaFormat: ");
        sb.append(mediaFormat);
        sb.append(", originBufferInfo: ");
        sb.append(ne.a(originBufferInfo));
        sb.append(", adjustedBufferInfo: ");
        sb.append(ne.a(bufferInfo));
        sb.append(", globalAdjustedTimeUs: ");
        sb.append(j);
        sb.append(", csd-0: ");
        ByteBuffer byteBufferA = q1.a(mediaFormat);
        sb.append(byteBufferA != null ? ne.b(byteBufferA, 0) : null);
        sb.append(", byteBuffer: ");
        sb.append(ne.b(byteBuffer, originBufferInfo.offset));
        sb.append(", availableDisk: ");
        sb.append(ul.a());
        sb.append(", nativeError: ");
        sb.append(exc.getMessage());
        super(sb.toString(), null, w2.MUXER_WRITE_SAMPLE_DATA, 2);
    }
}
