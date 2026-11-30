package hk0;

import android.os.Handler;
import android.os.Looper;
import com.snap.camerakit.ImageProcessor;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kc implements Closeable {
    public final s0 a;
    public final ImageProcessor b;
    public final ImageProcessor.c.f c;
    public final Function1 d;
    public final AtomicReference e;
    public final AtomicBoolean f;
    public long g;

    public kc(File file, go videoEncoderConfiguration, go goVar, ym ymVar, ad adVar, o7 mediaRecorder, ImageProcessor imageProcessor, ImageProcessor.c.f imageProcessorOutputPurpose, Function1 clock) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(videoEncoderConfiguration, "videoEncoderConfiguration");
        Intrinsics.checkNotNullParameter(mediaRecorder, "mediaRecorder");
        Intrinsics.checkNotNullParameter(imageProcessor, "imageProcessor");
        Intrinsics.checkNotNullParameter(imageProcessorOutputPurpose, "imageProcessorOutputPurpose");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.a = mediaRecorder;
        this.b = imageProcessor;
        this.c = imageProcessorOutputPurpose;
        this.d = clock;
        nc ncVar = new nc(videoEncoderConfiguration, goVar, ymVar, adVar, file);
        this.e = new AtomicReference();
        this.f = new AtomicBoolean();
        ef.a(mediaRecorder, ncVar, new ma(this), new Handler(Looper.getMainLooper()));
        mediaRecorder.L();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        o oVar;
        if (!this.f.compareAndSet(false, true)) {
            Object[] args = new Object[0];
            Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
            Intrinsics.checkNotNullParameter(args, "args");
            return;
        }
        Object[] args2 = new Object[0];
        Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
        Intrinsics.checkNotNullParameter(args2, "args");
        Closeable closeable = (Closeable) this.e.getAndSet(null);
        if (closeable != null) {
            closeable.close();
        }
        o7 o7Var = (o7) this.a;
        o7Var.getClass();
        lm lmVar = lm.b;
        o7Var.j(SetsKt.setOf(lmVar), jp.b, "stop", true, new t2(o7Var, false));
        do {
            oVar = (o) ((o7) this.a).H.r();
            if (oVar == null) {
                throw new IllegalStateException("Illegal null state for the recorder");
            }
        } while (Intrinsics.areEqual(oVar, jp.b));
        ((o7) this.a).x();
        Object[] args3 = new Object[0];
        Intrinsics.checkNotNullParameter("MediaRecorderOutputConnector", "tag");
        Intrinsics.checkNotNullParameter(args3, "args");
    }
}
