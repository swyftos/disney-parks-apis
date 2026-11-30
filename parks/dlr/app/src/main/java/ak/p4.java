package ak;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class p4 implements nf {
    @Override // ak.nf
    public final boolean a(@NotNull View view, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        if (view instanceof ImageView) {
            return gj.g.h(viewGroup, "SwipeRefreshLayout") || gj.g.h(viewGroup, "SwipeToRefreshLayout");
        }
        return false;
    }
}
