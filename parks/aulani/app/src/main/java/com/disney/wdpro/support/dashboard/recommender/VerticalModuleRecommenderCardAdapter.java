package com.disney.wdpro.support.dashboard.recommender;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.RecommenderCardType;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateViewHolderVerticalModuleDashboardCard.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\u0014\u0010\u0019\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/VerticalModuleRecommenderCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "list", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "Lkotlin/collections/ArrayList;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Ljava/util/ArrayList;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "onBoardingViewType", "", "sectionViewType", "standardViewType", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewRecycled", "setData", "newList", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class VerticalModuleRecommenderCardAdapter extends RecyclerView.Adapter<TemplateViewHolderRecommenderCard> {
    private final ActionHandler actionHandler;
    private final ArrayList<RecommenderCellCardItem> list;
    private final int onBoardingViewType;
    private final int sectionViewType;
    private final int standardViewType;

    /* JADX INFO: compiled from: TemplateViewHolderVerticalModuleDashboardCard.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderCardType.values().length];
            try {
                iArr[RecommenderCardType.fullWidth.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderCardType.rightAligned.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderCardType.onboarding.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VerticalModuleRecommenderCardAdapter(ArrayList<RecommenderCellCardItem> arrayList, ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.list = arrayList;
        this.actionHandler = actionHandler;
        this.sectionViewType = 1;
        this.onBoardingViewType = 2;
    }

    public int getItemCount() {
        return this.list.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getItemViewType(int position) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.list.get(position).getCardType().ordinal()];
        if (i == 1) {
            return this.standardViewType;
        }
        if (i == 2) {
            return this.sectionViewType;
        }
        if (i == 3) {
            return this.onBoardingViewType;
        }
        throw new NoWhenBranchMatchedException();
    }

    public TemplateViewHolderRecommenderCard onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == this.sectionViewType) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.template_recommender_section_card, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(R.layou…tion_card, parent, false)");
            return new TemplateViewHolderRecommenderSectionCard(viewInflate, this.actionHandler);
        }
        if (viewType == this.onBoardingViewType) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.template_recommender_sub_card, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflater.inflate(R.layou…_sub_card, parent, false)");
            return new TemplateViewHolderRecommenderOnboardingCard(viewInflate2, this.actionHandler);
        }
        View viewInflate3 = layoutInflaterFrom.inflate(R.layout.template_recommender_sub_card, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflater.inflate(R.layou…_sub_card, parent, false)");
        return new TemplateViewHolderRecommenderCard(viewInflate3, this.actionHandler);
    }

    public void onBindViewHolder(TemplateViewHolderRecommenderCard holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecommenderCellCardItem recommenderCellCardItem = this.list.get(position);
        Intrinsics.checkNotNullExpressionValue(recommenderCellCardItem, "list[position]");
        holder.bind(recommenderCellCardItem);
    }

    public void onViewRecycled(TemplateViewHolderRecommenderCard holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.clearLottieAnimationOnViewRecycled();
    }

    public final void setData(List<RecommenderCellCardItem> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new RecommenderCardDiffCallback(this.list, newList));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(diffCallback)");
        this.list.clear();
        this.list.addAll(newList);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }
}
