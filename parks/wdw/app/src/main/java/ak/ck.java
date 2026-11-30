package ak;

import android.view.View;
import android.view.animation.Animation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ck {
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    public static boolean a(@NotNull View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.isLaidOut() && view.getVisibility() == 0) {
            Animation animation = view.getAnimation();
            if (animation != null ? animation.hasStarted() : false) {
                if ((animation == null || animation.hasEnded()) ? false : true) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z || view.hasTransientState()) {
                return true;
            }
        }
        return false;
    }
}
