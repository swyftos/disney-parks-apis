package n3;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ln3/e0;", "start", "stop", "", "fraction", "a", "(Ln3/e0;Ln3/e0;F)Ln3/e0;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h0 {
    @NotNull
    public static final FontWeight a(@NotNull FontWeight fontWeight, @NotNull FontWeight fontWeight2, float f6) {
        return new FontWeight(RangesKt.coerceIn(z3.c.c(fontWeight.v(), fontWeight2.v(), f6), 1, CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL));
    }
}
