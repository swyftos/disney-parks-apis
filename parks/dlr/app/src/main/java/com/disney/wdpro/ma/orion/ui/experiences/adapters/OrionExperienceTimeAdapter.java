package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.view.View;
import androidx.recyclerview.widget.h;
import com.disney.wdpro.ma.orion.ui.experiences.views.MADividerDecorationViewType;
import com.disney.wdpro.ma.orion.ui.experiences.views.MADividerItemDecorationAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B#\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTimeAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/views/MADividerItemDecorationAdapter;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "position", "", "isStickyHeader", "(I)Z", "Landroid/view/View;", "stickyHeader", "", "setupStickyHeaderView", "(Landroid/view/View;)V", "teardownStickyHeaderView", "getDividerDecorationHeight", "(I)I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperienceTimeAdapter extends MABaseDiffUtilAdapter implements MAStickyHeaderAdapter, MADividerItemDecorationAdapter {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionExperienceTimeAdapter(@NotNull Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map, (h.f) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.views.MADividerItemDecorationAdapter
    public int getDividerDecorationHeight(int position) {
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        MADividerDecorationViewType mADividerDecorationViewType = (MADiffUtilAdapterItem) CollectionsKt.getOrNull(currentList, position);
        if (mADividerDecorationViewType instanceof MADividerDecorationViewType) {
            return mADividerDecorationViewType.getDividerDecorationHeight();
        }
        return -1;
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
