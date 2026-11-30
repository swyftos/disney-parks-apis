package com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.review_selection.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansDuringThisTimeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansDuringThisTimeAdapter$MAReviewSelectionPlanViewHolder;", "", "", "plans", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansDuringThisTimeAdapter$MAReviewSelectionPlanViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansDuringThisTimeAdapter$MAReviewSelectionPlanViewHolder;I)V", "Ljava/util/List;", "MAReviewSelectionPlanViewHolder", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewSelectionPlansDuringThisTimeAdapter extends RecyclerView.h<MAReviewSelectionPlanViewHolder> {

    @NotNull
    private final List<String> plans;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansDuringThisTimeAdapter$MAReviewSelectionPlanViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "planDetail", "Landroid/widget/TextView;", "getPlanDetail", "()Landroid/widget/TextView;", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MAReviewSelectionPlanViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView planDetail;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAReviewSelectionPlanViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_plans_this_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.planDetail = (TextView) viewFindViewById;
        }

        @NotNull
        public final TextView getPlanDetail() {
            return this.planDetail;
        }
    }

    public MAReviewSelectionPlansDuringThisTimeAdapter(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "plans");
        this.plans = list;
    }

    public int getItemCount() {
        return this.plans.size();
    }

    public void onBindViewHolder(@NotNull MAReviewSelectionPlanViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getPlanDetail().setText(this.plans.get(position));
    }

    @NotNull
    public MAReviewSelectionPlanViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAReviewSelectionPlanViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.ma_review_selection_plan_during_this_time, false, 2, (Object) null));
    }
}
