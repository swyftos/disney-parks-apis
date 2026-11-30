package com.disney.wdpro.support.decorators;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dashboard.RecommenderCardType;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RecommenderSubCardDecoration.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003H\u0002J\u001e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/decorators/RecommenderSubCardDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "verticalSpaceHeightTop", "", "verticalSpaceHeightBottom", "horizontalSpaceHeightLeft", "horizontalSpaceHeightRight", "sectionCardTopSpace", "extendedVerticalSpaceHeightBottom", "cards", "", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "(IIIIIILjava/util/List;)V", "getBottomSpace", "predicate", "Lkotlin/Function0;", "", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "isLastPosition", "currentPosition", "cardSize", "nextCardIsNotSectionCard", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RecommenderSubCardDecoration extends RecyclerView.ItemDecoration {
    private final List<RecommenderCellCardItem> cards;
    private final int extendedVerticalSpaceHeightBottom;
    private final int horizontalSpaceHeightLeft;
    private final int horizontalSpaceHeightRight;
    private final int sectionCardTopSpace;
    private final int verticalSpaceHeightBottom;
    private final int verticalSpaceHeightTop;

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLastPosition(int currentPosition, int cardSize) {
        return currentPosition == cardSize - 1;
    }

    public /* synthetic */ RecommenderSubCardDecoration(int i, int i2, int i3, int i4, int i5, int i6, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, i5, i6, list);
    }

    public RecommenderSubCardDecoration(int i, int i2, int i3, int i4, int i5, int i6, List<RecommenderCellCardItem> list) {
        Intrinsics.checkNotNullParameter(list, "cards");
        this.verticalSpaceHeightTop = i;
        this.verticalSpaceHeightBottom = i2;
        this.horizontalSpaceHeightLeft = i3;
        this.horizontalSpaceHeightRight = i4;
        this.sectionCardTopSpace = i5;
        this.extendedVerticalSpaceHeightBottom = i6;
        this.cards = list;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        final int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecommenderCellCardItem recommenderCellCardItem = this.cards.get(childAdapterPosition);
        if (recommenderCellCardItem.getCardType() == RecommenderCardType.onboarding && childAdapterPosition == 0 && this.cards.size() == 1) {
            outRect.setEmpty();
            return;
        }
        if (recommenderCellCardItem.getCardType() == RecommenderCardType.fullWidth && childAdapterPosition == 0) {
            outRect.setEmpty();
            outRect.top = 1;
            outRect.bottom = getBottomSpace(new Function0<Boolean>() { // from class: com.disney.wdpro.support.decorators.RecommenderSubCardDecoration.getItemOffsets.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m65invoke() {
                    RecommenderSubCardDecoration recommenderSubCardDecoration = RecommenderSubCardDecoration.this;
                    return Boolean.valueOf(!recommenderSubCardDecoration.isLastPosition(childAdapterPosition, recommenderSubCardDecoration.cards.size()));
                }
            });
            return;
        }
        String sectionTitle = recommenderCellCardItem.getSectionTitle();
        if (sectionTitle != null && !StringsKt.isBlank(sectionTitle) && recommenderCellCardItem.getCardType() == RecommenderCardType.rightAligned && childAdapterPosition != 0) {
            outRect.setEmpty();
            outRect.top = this.sectionCardTopSpace;
            outRect.bottom = getBottomSpace(new Function0<Boolean>() { // from class: com.disney.wdpro.support.decorators.RecommenderSubCardDecoration.getItemOffsets.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m66invoke() {
                    RecommenderSubCardDecoration recommenderSubCardDecoration = RecommenderSubCardDecoration.this;
                    return Boolean.valueOf(recommenderSubCardDecoration.nextCardIsNotSectionCard(childAdapterPosition, recommenderSubCardDecoration.cards));
                }
            });
            return;
        }
        String sectionTitle2 = recommenderCellCardItem.getSectionTitle();
        if ((sectionTitle2 == null || StringsKt.isBlank(sectionTitle2)) && recommenderCellCardItem.getCardType() == RecommenderCardType.rightAligned) {
            outRect.setEmpty();
            outRect.bottom = getBottomSpace(new Function0<Boolean>() { // from class: com.disney.wdpro.support.decorators.RecommenderSubCardDecoration.getItemOffsets.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m67invoke() {
                    RecommenderSubCardDecoration recommenderSubCardDecoration = RecommenderSubCardDecoration.this;
                    return Boolean.valueOf(recommenderSubCardDecoration.nextCardIsNotSectionCard(childAdapterPosition, recommenderSubCardDecoration.cards));
                }
            });
        } else {
            if (isLastPosition(childAdapterPosition, this.cards.size())) {
                outRect.setEmpty();
                outRect.bottom = this.extendedVerticalSpaceHeightBottom;
                return;
            }
            outRect.setEmpty();
            outRect.bottom = this.verticalSpaceHeightBottom;
            outRect.top = this.verticalSpaceHeightTop;
            outRect.left = this.horizontalSpaceHeightLeft;
            outRect.right = this.horizontalSpaceHeightRight;
        }
    }

    private final int getBottomSpace(Function0<Boolean> predicate) {
        if (((Boolean) predicate.invoke()).booleanValue()) {
            return this.verticalSpaceHeightBottom;
        }
        return this.extendedVerticalSpaceHeightBottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean nextCardIsNotSectionCard(int currentPosition, List<RecommenderCellCardItem> cards) {
        try {
            return cards.get(currentPosition + 1).getCardType() == RecommenderCardType.rightAligned;
        } catch (IndexOutOfBoundsException unused) {
        }
    }
}
