package com.disney.wdpro.ma.support.review_selection.adapter;

import android.view.View;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyViewType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderAdapter;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "position", "", "isStickyHeader", "(I)Z", "Landroid/view/View;", "stickyHeader", "", "setupStickyHeaderView", "(Landroid/view/View;)V", "teardownStickyHeaderView", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewSelectionAdapter extends MABaseDiffUtilAdapter implements MAStickyHeaderAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MAReviewSelectionAdapter(@NotNull Map<Integer, c<?, ?>> map) {
        super(map, null, 2, null);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderAdapter
    public boolean isStickyHeader(int position) {
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        return CollectionsKt.getOrNull(currentList, position) instanceof MAStickyViewType;
    }

    @Override // com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderAdapter
    public void setupStickyHeaderView(@NotNull View stickyHeader) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
        stickyHeader.setElevation(4.0f);
    }

    @Override // com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderAdapter
    public void teardownStickyHeaderView(@NotNull View stickyHeader) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
        stickyHeader.setElevation(0.0f);
    }
}
