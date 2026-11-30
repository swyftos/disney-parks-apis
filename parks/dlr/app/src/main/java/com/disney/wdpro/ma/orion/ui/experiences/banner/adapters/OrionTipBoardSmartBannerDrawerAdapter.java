package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters;

import android.view.View;
import androidx.recyclerview.widget.h;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeBaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyViewType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerDrawerAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeBaseDiffUtilAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderAdapter;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "position", "", "isStickyHeader", "(I)Z", "Landroid/view/View;", "stickyHeader", "", "setupStickyHeaderView", "(Landroid/view/View;)V", "teardownStickyHeaderView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardSmartBannerDrawerAdapter extends MAComposeBaseDiffUtilAdapter implements MAStickyHeaderAdapter {
    public static final int $stable = MAComposeBaseDiffUtilAdapter.$stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionTipBoardSmartBannerDrawerAdapter(@NotNull Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map, (h.f) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public boolean isStickyHeader(int position) {
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        return CollectionsKt.getOrNull(currentList, position) instanceof MAStickyViewType;
    }

    public void setupStickyHeaderView(@NotNull View stickyHeader) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
        stickyHeader.setElevation(4.0f);
    }

    public void teardownStickyHeaderView(@NotNull View stickyHeader) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
        stickyHeader.setElevation(0.0f);
    }
}
