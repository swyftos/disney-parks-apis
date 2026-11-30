package hk0;

import com.snap.camerakit.ImageProcessor;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class qd {
    public static final x4.i a = new x4.i(8);

    public static final ql a() {
        return new ql();
    }

    public static final Closeable b(ImageProcessor imageProcessor, File file, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(imageProcessor, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        final ad adVar = (z && (imageProcessor instanceof com.snap.camerakit.a)) ? new ad((com.snap.camerakit.a) imageProcessor) : null;
        go videoEncoderConfiguration = ep.b(new qb(i, i2));
        go goVarA = z ? ep.a() : null;
        ym ymVar = z ? ym.d : null;
        go goVar = goVarA;
        o7 mediaRecorder = new o7(new z5() { // from class: hk0.nd
            @Override // hk0.z5
            public final Object get() {
                return qd.a();
            }
        }, new z5() { // from class: hk0.od
            @Override // hk0.z5
            public final Object get() {
                return qd.d();
            }
        });
        Intrinsics.checkNotNullParameter(imageProcessor, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(videoEncoderConfiguration, "videoEncoderConfiguration");
        Intrinsics.checkNotNullParameter(mediaRecorder, "mediaRecorder");
        final kc kcVar = new kc(file, videoEncoderConfiguration, goVar, ymVar, adVar, mediaRecorder, imageProcessor, ImageProcessor.c.f.RECORDING, o9.l);
        return new Closeable() { // from class: hk0.pd
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                qd.c(kcVar, adVar);
            }
        };
    }

    public static final void c(Closeable outputConnection, va vaVar) throws IOException {
        Intrinsics.checkNotNullParameter(outputConnection, "$outputConnection");
        outputConnection.close();
        if (vaVar != null) {
            ((ad) vaVar).c();
        }
    }

    public static final gb d() {
        return fa.a;
    }
}
