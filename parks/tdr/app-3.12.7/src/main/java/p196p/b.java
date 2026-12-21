package p196p;

import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import androidx.camera.core.impl.k;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p158m.a;
import p314y0.e;

/* JADX INFO: compiled from: CaptureRequestParameterCompat.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lp/b;", "", "<init>", "()V", "Lm/a$a;", "options", "Landroidx/camera/core/impl/k$c;", "priority", "Lza/G;", "a", "(Lm/a$a;Landroidx/camera/core/impl/k$c;)V", "camera-camera2_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f49804a = new b();

    private b() {
    }

    public static final void a(a.C0445a options, k.c priority) {
        C4448t.f(options, "options");
        C4448t.f(priority, "priority");
        if (Build.VERSION.SDK_INT >= 34) {
            options.g(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, priority);
        }
    }
}
