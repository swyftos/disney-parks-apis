package dk0;

import com.snap.camerakit.ImageProcessor;
import hk0.qd;
import java.io.Closeable;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\t\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/snap/camerakit/ImageProcessor;", "P", "Ljava/io/File;", "file", "", "width", "height", "", "captureAudio", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/ImageProcessor;Ljava/io/File;IIZ)Ljava/io/Closeable;", "camera-kit-support-media-recording_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class j {
    public static final <P extends ImageProcessor> Closeable a(P p, File file, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(p, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        if (i <= 0) {
            throw new IllegalArgumentException(("Expected width to be greater than 0 but got: " + i).toString());
        }
        if (i2 > 0) {
            return qd.b(p, file, i, i2, z);
        }
        throw new IllegalArgumentException(("Expected height to be greater than 0 but got: " + i2).toString());
    }
}
