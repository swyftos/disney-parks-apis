package t2;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\t\u0010\u0007\"\u001a\u0010\f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0005\u001a\u0004\b\u000b\u0010\u0007\"\u001a\u0010\u000e\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\r\u0010\u0007¨\u0006\u000f"}, d2 = {"", "pointerIconType", "Lt2/v;", "a", "(I)Lt2/v;", "Lt2/v;", "c", "()Lt2/v;", "pointerIconDefault", "b", "pointerIconCrosshair", "e", "pointerIconText", "d", "pointerIconHand", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final v f21903a = new AndroidPointerIcon(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final v f21904b = new AndroidPointerIcon(1007);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final v f21905c = new AndroidPointerIcon(1008);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final v f21906d = new AndroidPointerIcon(1002);

    @NotNull
    public static final v a(int i6) {
        return new AndroidPointerIcon(i6);
    }

    @NotNull
    public static final v b() {
        return f21904b;
    }

    @NotNull
    public static final v c() {
        return f21903a;
    }

    @NotNull
    public static final v d() {
        return f21906d;
    }

    @NotNull
    public static final v e() {
        return f21905c;
    }
}
