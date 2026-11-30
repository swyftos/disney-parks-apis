package jk0;

import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {Utils.Str.EMPTY_STRING, "a", "F", "OVERSHOOT_TENSION_INVERSE", "Landroid/view/animation/OvershootInterpolator;", "b", "Landroid/view/animation/OvershootInterpolator;", "DEFAULT_PROGRESS_CYCLE_EXPAND_INTERPOLATOR", "Landroid/view/animation/LinearInterpolator;", "c", "Landroid/view/animation/LinearInterpolator;", "DEFAULT_PROGRESS_CYCLE_INTERPOLATOR", "d", "DEFAULT_CENTER_FILL_EXPAND_INTERPOLATOR", "camera-kit-support-snap-button_release"}, k = 2, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class e {
    private static final float a = 1.0f / ((float) Math.pow(4.0f, 2.0f));

    @NotNull
    private static final OvershootInterpolator b = new OvershootInterpolator(4.0f);

    @NotNull
    private static final LinearInterpolator c = new LinearInterpolator();

    @NotNull
    private static final LinearInterpolator d = new LinearInterpolator();
}
