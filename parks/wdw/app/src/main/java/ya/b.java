package ya;

import android.view.Surface;
import app.rive.rive_native.RiveNativePluginKt;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.view.TextureRegistry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lya/b;", "Lio/flutter/view/TextureRegistry$SurfaceProducer$Callback;", "Lio/flutter/view/TextureRegistry$SurfaceProducer;", "surfaceProducer", ResidentOffersDataFactory.EMPTY_STRING, "width", "height", "<init>", "(Lio/flutter/view/TextureRegistry$SurfaceProducer;II)V", ResidentOffersDataFactory.EMPTY_STRING, "b", "()V", "onSurfaceAvailable", "onSurfaceCleanup", "c", "a", "Lio/flutter/view/TextureRegistry$SurfaceProducer;", "producer", "Landroid/view/Surface;", "Landroid/view/Surface;", "surface", ResidentOffersDataFactory.EMPTY_STRING, "J", "()J", "setRiveRenderer", "(J)V", "riveRenderer", "rive_native_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class b implements TextureRegistry.SurfaceProducer.Callback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final TextureRegistry.SurfaceProducer producer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private Surface surface;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long riveRenderer;

    public b(@NotNull TextureRegistry.SurfaceProducer surfaceProducer, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceProducer, "surfaceProducer");
        this.producer = surfaceProducer;
        surfaceProducer.setSize(i, i2);
        surfaceProducer.setCallback(this);
        Surface surface = surfaceProducer.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        this.surface = surface;
        this.riveRenderer = RiveNativePluginKt.createRiveRenderer(surface, i, i2);
    }

    private final void b() {
        synchronized (this) {
            try {
                long j = this.riveRenderer;
                if (j != 0) {
                    RiveNativePluginKt.markDestroyedRiveRenderer(j);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getRiveRenderer() {
        return this.riveRenderer;
    }

    public final void c() {
        synchronized (this) {
            long j = this.riveRenderer;
            if (j != 0) {
                RiveNativePluginKt.destroyRiveRenderer(j);
                this.riveRenderer = 0L;
            }
            try {
                this.surface.release();
                this.producer.release();
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                LogInstrumentation.w("RiveNativePlugin", "release: error releasing surface: " + e);
            }
        }
    }

    public void onSurfaceAvailable() {
        b();
        Surface surface = this.producer.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        this.surface = surface;
    }

    public void onSurfaceCleanup() {
        b();
    }
}
