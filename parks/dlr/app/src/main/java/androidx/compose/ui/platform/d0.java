package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.AndroidPointerIcon;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/d0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lt2/v;", "icon", "Landroid/view/PointerIcon;", "b", "(Landroid/content/Context;Lt2/v;)Landroid/view/PointerIcon;", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;Lt2/v;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d0 f5715a = new d0();

    private d0() {
    }

    public final void a(@NotNull View view, @Nullable t2.v icon) {
        PointerIcon pointerIconB = b(view.getContext(), icon);
        if (Intrinsics.areEqual(view.getPointerIcon(), pointerIconB)) {
            return;
        }
        view.setPointerIcon(pointerIconB);
    }

    @NotNull
    public final PointerIcon b(@NotNull Context context, @Nullable t2.v icon) {
        if (icon instanceof t2.a) {
            return ((t2.a) icon).a();
        }
        return icon instanceof AndroidPointerIcon ? PointerIcon.getSystemIcon(context, ((AndroidPointerIcon) icon).getType()) : PointerIcon.getSystemIcon(context, CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
    }
}
