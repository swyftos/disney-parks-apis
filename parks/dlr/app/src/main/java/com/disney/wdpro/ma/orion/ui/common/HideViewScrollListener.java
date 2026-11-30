package com.disney.wdpro.ma.orion.ui.common;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/HideViewScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lkotlin/Function0;", "", "show", "hide", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Lkotlin/jvm/functions/Function0;", "", "_viewIsShown", "Z", "getViewIsShown", "()Z", "viewIsShown", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HideViewScrollListener extends RecyclerView.v {
    private static final long ANIMATION_DURATION = 350;
    private boolean _viewIsShown;

    @NotNull
    private final Function0<Unit> hide;

    @NotNull
    private final Function0<Unit> show;
    public static final int $stable = 8;

    public HideViewScrollListener(@NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(function0, "show");
        Intrinsics.checkNotNullParameter(function1, "hide");
        this.show = function0;
        this.hide = function1;
    }

    /* JADX INFO: renamed from: getViewIsShown, reason: from getter */
    public final boolean get_viewIsShown() {
        return this._viewIsShown;
    }

    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (recyclerView.computeVerticalScrollOffset() >= recyclerView.getHeight() * 2) {
            if (this._viewIsShown) {
                return;
            }
            this._viewIsShown = true;
            this.show.invoke();
            return;
        }
        if (this._viewIsShown) {
            this._viewIsShown = false;
            this.hide.invoke();
        }
    }
}
