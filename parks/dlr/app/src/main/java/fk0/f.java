package fk0;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0007\u001a/\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0010\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u0000*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroid/util/Size;", Utils.Str.EMPTY_STRING, "rotationDegrees", Utils.Str.EMPTY_STRING, "useDisplayRatio", "Landroid/content/Context;", "context", "a", "(Landroid/util/Size;IZLandroid/content/Context;)Landroid/util/Size;", "d", "(Landroid/util/Size;I)Landroid/util/Size;", "max", "f", "(Landroid/util/Size;Landroid/util/Size;)Landroid/util/Size;", Utils.Str.EMPTY_STRING, "align", "e", "(DI)I", "c", "(Landroid/content/Context;)Landroid/util/Size;", "displaySize", "camera-kit-support-camera-common_release"}, k = 2, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class f {
    @NotNull
    public static final Size a(@NotNull Size size, int i, boolean z, @Nullable Context context) {
        Size sizeC;
        Size sizeF;
        Intrinsics.checkNotNullParameter(size, "<this>");
        Size sizeD = d(size, i);
        return (!z || context == null || (sizeC = c(context)) == null || (sizeF = f(sizeC, sizeD)) == null) ? sizeD : sizeF;
    }

    public static /* synthetic */ Size b(Size size, int i, boolean z, Context context, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            context = null;
        }
        return a(size, i, z, context);
    }

    private static final Size c(Context context) {
        Display defaultDisplay;
        Object systemService = context.getSystemService(WebViewBridge.JAVASCRIPT_WINDOW_PREFIX);
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @NotNull
    public static final Size d(@NotNull Size size, int i) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        boolean z = i % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER == 90;
        return new Size(z ? size.getHeight() : size.getWidth(), z ? size.getWidth() : size.getHeight());
    }

    private static final int e(double d, int i) {
        return (((int) d) / i) * i;
    }

    private static final Size f(Size size, Size size2) {
        double width = size2.getWidth() * size2.getHeight();
        double width2 = size.getWidth() * size.getHeight();
        if (width2 < width) {
            return size;
        }
        double dSqrt = Math.sqrt(width / width2);
        return new Size(e(((double) size.getWidth()) * dSqrt, 4), e(((double) size.getHeight()) * dSqrt, 4));
    }
}
