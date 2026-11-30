package hk0;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z4 extends y3 {
    public z4(MediaFormat mediaFormat, String str, RuntimeException exception) {
        Intrinsics.checkNotNullParameter(mediaFormat, "mediaFormat");
        Intrinsics.checkNotNullParameter(exception, "exception");
        StringBuilder sb = new StringBuilder("Failed to addTrack. mediaFormat: ");
        sb.append(mediaFormat);
        sb.append(", previousMime: ");
        sb.append(str);
        sb.append(", csd-0: ");
        ByteBuffer byteBufferA = q1.a(mediaFormat);
        sb.append(byteBufferA != null ? ne.b(byteBufferA, 0) : null);
        sb.append(", nativeError: ");
        sb.append(exception.getMessage());
        super(sb.toString(), exception, w2.MUXER_ADD_TRACK);
    }
}
