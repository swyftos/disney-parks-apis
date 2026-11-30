package yj;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p4 implements nf {
    @Override // yj.nf
    public final boolean a(View view, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        if (view instanceof ImageView) {
            return ej.g.h(viewGroup, "SwipeRefreshLayout") || ej.g.h(viewGroup, "SwipeToRefreshLayout");
        }
        return false;
    }
}
