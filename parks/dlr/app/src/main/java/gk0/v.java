package gk0;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import android.util.SizeF;
import android.view.Display;
import android.view.WindowManager;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.SurfaceOrientedMeteringPointFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0018\u0010(\u001a\u00020%*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0018\u0010,\u001a\u00020\u0002*\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+*0\b\u0002\u00101\"\u0014\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0-2\u0014\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0-¨\u00062"}, d2 = {"Lfk0/c;", "configurationRatio", Utils.Str.EMPTY_STRING, "l", "(Lfk0/c;)I", "Landroid/hardware/camera2/CameraCharacteristics;", "Landroid/util/SizeF;", "defaultFieldOfView", "m", "(Landroid/hardware/camera2/CameraCharacteristics;Landroid/util/SizeF;)Landroid/util/SizeF;", "sensorSizeMillimeters", Utils.Str.EMPTY_STRING, "focalLengthMillimeters", "defaultDegrees", "n", "(Landroid/util/SizeF;FLandroid/util/SizeF;)Landroid/util/SizeF;", "rotation", "r", "(I)I", "destRotationDegrees", "sourceRotationDegrees", Utils.Str.EMPTY_STRING, "isOppositeFacing", "q", "(IIZ)I", "Ljava/io/Closeable;", "a", "Ljava/io/Closeable;", "EMPTY_CLOSEABLE", "Landroidx/camera/core/FocusMeteringAction;", "b", "Landroidx/camera/core/FocusMeteringAction;", "CENTER_FOCUS_POINT", "c", "Landroid/util/SizeF;", "DEFAULT_FIELD_OF_VIEW", "Lgk0/x;", "Landroid/util/Size;", "p", "(Lgk0/x;)Landroid/util/Size;", "processedTextureSize", "Landroid/content/Context;", "o", "(Landroid/content/Context;)I", "displayRotation", "Lkotlin/Pair;", "Lcom/snap/camerakit/ImageProcessor$Input;", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/ImageProcessor$Input$d;", "InputWithOptions", "camera-kit-support-camerax_release"}, k = 2, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@Instrumented
public final class v {

    @NotNull
    private static final Closeable a = new Closeable() { // from class: gk0.u
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            v.b();
        }
    };

    @NotNull
    private static final FocusMeteringAction b;

    @NotNull
    private static final SizeF c;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fk0.c.values().length];
            try {
                iArr[fk0.c.RATIO_16_9.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fk0.c.RATIO_4_3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    static {
        FocusMeteringAction focusMeteringActionBuild = new FocusMeteringAction.Builder(new SurfaceOrientedMeteringPointFactory(1.0f, 1.0f).createPoint(0.5f, 0.5f)).disableAutoCancel().build();
        Intrinsics.checkNotNullExpressionValue(focusMeteringActionBuild, "Builder(\n    SurfaceOrie…sableAutoCancel().build()");
        b = focusMeteringActionBuild;
        c = new SizeF(59.0f, 42.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(fk0.c cVar) {
        int i = a.a[cVar.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SizeF m(CameraCharacteristics cameraCharacteristics, SizeF sizeF) {
        float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        SizeF sizeF2 = (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
        return (fArr == null || fArr.length == 0 || sizeF2 == null) ? sizeF : n(new SizeF(sizeF2.getWidth(), sizeF2.getHeight()), fArr[0], sizeF);
    }

    private static final SizeF n(SizeF sizeF, float f, SizeF sizeF2) {
        if (f <= 0.0f || sizeF.getWidth() <= 0.0f || sizeF.getHeight() <= 0.0f) {
            return sizeF2;
        }
        double d = 2;
        float f2 = 2;
        double d2 = f;
        return new SizeF((float) (Math.toDegrees(Math.atan2(sizeF.getWidth() / f2, d2)) * d), (float) (d * Math.toDegrees(Math.atan2(sizeF.getHeight() / f2, d2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(Context context) {
        Display defaultDisplay;
        Object systemService = context.getSystemService(WebViewBridge.JAVASCRIPT_WINDOW_PREFIX);
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return 0;
        }
        return defaultDisplay.getRotation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Size p(PreviewOutput previewOutput) {
        Rect textureCrop = previewOutput.getTextureCrop();
        return textureCrop != null ? new Size(textureCrop.width(), textureCrop.height()) : previewOutput.getTextureSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(int i, int i2, boolean z) {
        return z ? ((i2 - i) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER : (i2 + i) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER;
        }
        if (i == 3) {
            return n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER;
        }
        throw new IllegalArgumentException("Unsupported surface rotation: " + i);
    }
}
