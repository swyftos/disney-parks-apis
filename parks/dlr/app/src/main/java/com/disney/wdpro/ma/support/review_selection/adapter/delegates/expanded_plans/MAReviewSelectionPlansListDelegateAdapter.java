package com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter$MAReviewSelectionPlansListViewHolder;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter$MAReviewSelectionPlansViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter$MAReviewSelectionPlansListViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter$MAReviewSelectionPlansListViewHolder;Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter$MAReviewSelectionPlansViewType;)V", "Companion", "MAReviewSelectionPlansListViewHolder", "MAReviewSelectionPlansViewType", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewSelectionPlansListDelegateAdapter implements c<MAReviewSelectionPlansListViewHolder, MAReviewSelectionPlansViewType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_review_selection_plans_list_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAReviewSelectionPlansListDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter$MAReviewSelectionPlansListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView;", "plansListCustomView", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView;", "getPlansListCustomView", "()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView;", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MAReviewSelectionPlansListViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAReviewSelectionExpandedPlansListView plansListCustomView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAReviewSelectionPlansListViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Object objFindViewById = view.findViewById(R.id.cl_ma_review_expanded_plans_list);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.plansListCustomView = (MAReviewSelectionExpandedPlansListView) objFindViewById;
        }

        @NotNull
        public final MAReviewSelectionExpandedPlansListView getPlansListCustomView() {
            return this.plansListCustomView;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionPlansListDelegateAdapter$MAReviewSelectionPlansViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "plansConfig", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$Config;", "<init>", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$Config;)V", "getPlansConfig", "()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$Config;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "copy", "equals", "", "hashCode", "toString", "", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAReviewSelectionPlansViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final MAReviewSelectionExpandedPlansListView.Config plansConfig;

        public MAReviewSelectionPlansViewType(@NotNull MAReviewSelectionExpandedPlansListView.Config config) {
            Intrinsics.checkNotNullParameter(config, "plansConfig");
            this.plansConfig = config;
        }

        public static /* synthetic */ MAReviewSelectionPlansViewType copy$default(MAReviewSelectionPlansViewType mAReviewSelectionPlansViewType, MAReviewSelectionExpandedPlansListView.Config config, int i, Object obj) {
            if ((i & 1) != 0) {
                config = mAReviewSelectionPlansViewType.plansConfig;
            }
            return mAReviewSelectionPlansViewType.copy(config);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof MAReviewSelectionPlansViewType) && Intrinsics.areEqual(((MAReviewSelectionPlansViewType) other).plansConfig, this.plansConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAReviewSelectionExpandedPlansListView.Config getPlansConfig() {
            return this.plansConfig;
        }

        @NotNull
        public final MAReviewSelectionPlansViewType copy(@NotNull MAReviewSelectionExpandedPlansListView.Config plansConfig) {
            Intrinsics.checkNotNullParameter(plansConfig, "plansConfig");
            return new MAReviewSelectionPlansViewType(plansConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAReviewSelectionPlansViewType) && Intrinsics.areEqual(this.plansConfig, ((MAReviewSelectionPlansViewType) other).plansConfig);
        }

        @NotNull
        public final MAReviewSelectionExpandedPlansListView.Config getPlansConfig() {
            return this.plansConfig;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAReviewSelectionPlansListDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return this.plansConfig.hashCode();
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof MAReviewSelectionPlansViewType;
        }

        @NotNull
        public String toString() {
            return "MAReviewSelectionPlansViewType(plansConfig=" + this.plansConfig + ")";
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MAReviewSelectionPlansListViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAReviewSelectionPlansListViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.ma_review_selection_expanded_plans_list_custom_view, false, 2, (Object) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull MAReviewSelectionPlansListViewHolder holder, @NotNull MAReviewSelectionPlansViewType item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getPlansListCustomView().setupView(item.getPlansConfig());
    }
}
