package com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.MAReviewSelectionGuestModel;
import com.disney.wdpro.ma.support.review_selection.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0016\u0017\u0015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewHolder;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewType;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "", "usesAdmissionTypeIcons", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Z)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewHolder;Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewType;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Z", "Companion", "MAReviewSelectionPartyListViewHolder", "MAReviewSelectionPartyListViewType", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewSelectionPartyListDelegateAdapter implements c<MAReviewSelectionPartyListViewHolder, MAReviewSelectionPartyListViewType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_review_selection_party_list_view_type;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    private final boolean usesAdmissionTypeIcons;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAReviewSelectionPartyListDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewType;)V", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView;", "selectedPartyListCustomView", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView;", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MAReviewSelectionPartyListViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAReviewSelectionExpandedPartyListView selectedPartyListCustomView;
        final /* synthetic */ MAReviewSelectionPartyListDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAReviewSelectionPartyListViewHolder(@NotNull MAReviewSelectionPartyListDelegateAdapter mAReviewSelectionPartyListDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAReviewSelectionPartyListDelegateAdapter;
            Object objFindViewById = view.findViewById(R.id.cl_ma_review_expanded_party_list);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.selectedPartyListCustomView = (MAReviewSelectionExpandedPartyListView) objFindViewById;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull MAReviewSelectionPartyListViewType item) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(item, "item");
            this.selectedPartyListCustomView.setupView(this.this$0.rendererFactory, this.this$0.usesAdmissionTypeIcons, item.getHeaderText(), item.getSelectedGuests(), item.isExpanded(), item.getOnPartyContainerState());
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0019HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyListDelegateAdapter$MAReviewSelectionPartyListViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "selectedGuests", "", "Lcom/disney/wdpro/ma/support/review_selection/MAReviewSelectionGuestModel;", "isExpanded", "", "onPartyContainerState", "Lkotlin/Function1;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;ZLkotlin/jvm/functions/Function1;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSelectedGuests", "()Ljava/util/List;", "()Z", "getOnPartyContainerState", "()Lkotlin/jvm/functions/Function1;", "compareContentTo", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAReviewSelectionPartyListViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final TextWithAccessibility headerText;
        private final boolean isExpanded;

        @NotNull
        private final Function1<Boolean, Unit> onPartyContainerState;

        @NotNull
        private final List<MAReviewSelectionGuestModel> selectedGuests;

        /* JADX WARN: Multi-variable type inference failed */
        public MAReviewSelectionPartyListViewType(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<MAReviewSelectionGuestModel> list, boolean z, @NotNull Function1<? super Boolean, Unit> function1) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
            Intrinsics.checkNotNullParameter(list, "selectedGuests");
            Intrinsics.checkNotNullParameter(function1, "onPartyContainerState");
            this.headerText = textWithAccessibility;
            this.selectedGuests = list;
            this.isExpanded = z;
            this.onPartyContainerState = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAReviewSelectionPartyListViewType copy$default(MAReviewSelectionPartyListViewType mAReviewSelectionPartyListViewType, TextWithAccessibility textWithAccessibility, List list, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = mAReviewSelectionPartyListViewType.headerText;
            }
            if ((i & 2) != 0) {
                list = mAReviewSelectionPartyListViewType.selectedGuests;
            }
            if ((i & 4) != 0) {
                z = mAReviewSelectionPartyListViewType.isExpanded;
            }
            if ((i & 8) != 0) {
                function1 = mAReviewSelectionPartyListViewType.onPartyContainerState;
            }
            return mAReviewSelectionPartyListViewType.copy(textWithAccessibility, list, z, function1);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeaderText() {
            return this.headerText;
        }

        @NotNull
        public final List<MAReviewSelectionGuestModel> component2() {
            return this.selectedGuests;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsExpanded() {
            return this.isExpanded;
        }

        @NotNull
        public final Function1<Boolean, Unit> component4() {
            return this.onPartyContainerState;
        }

        @NotNull
        public final MAReviewSelectionPartyListViewType copy(@NotNull TextWithAccessibility headerText, @NotNull List<MAReviewSelectionGuestModel> selectedGuests, boolean isExpanded, @NotNull Function1<? super Boolean, Unit> onPartyContainerState) {
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
            Intrinsics.checkNotNullParameter(onPartyContainerState, "onPartyContainerState");
            return new MAReviewSelectionPartyListViewType(headerText, selectedGuests, isExpanded, onPartyContainerState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAReviewSelectionPartyListViewType)) {
                return false;
            }
            MAReviewSelectionPartyListViewType mAReviewSelectionPartyListViewType = (MAReviewSelectionPartyListViewType) other;
            return Intrinsics.areEqual(this.headerText, mAReviewSelectionPartyListViewType.headerText) && Intrinsics.areEqual(this.selectedGuests, mAReviewSelectionPartyListViewType.selectedGuests) && this.isExpanded == mAReviewSelectionPartyListViewType.isExpanded && Intrinsics.areEqual(this.onPartyContainerState, mAReviewSelectionPartyListViewType.onPartyContainerState);
        }

        @NotNull
        public final TextWithAccessibility getHeaderText() {
            return this.headerText;
        }

        @NotNull
        public final Function1<Boolean, Unit> getOnPartyContainerState() {
            return this.onPartyContainerState;
        }

        @NotNull
        public final List<MAReviewSelectionGuestModel> getSelectedGuests() {
            return this.selectedGuests;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAReviewSelectionPartyListDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((((this.headerText.hashCode() * 31) + this.selectedGuests.hashCode()) * 31) + Boolean.hashCode(this.isExpanded)) * 31) + this.onPartyContainerState.hashCode();
        }

        public final boolean isExpanded() {
            return this.isExpanded;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof MAReviewSelectionPartyListViewType) && Intrinsics.areEqual(this.selectedGuests, ((MAReviewSelectionPartyListViewType) other).selectedGuests);
        }

        @NotNull
        public String toString() {
            return "MAReviewSelectionPartyListViewType(headerText=" + this.headerText + ", selectedGuests=" + this.selectedGuests + ", isExpanded=" + this.isExpanded + ", onPartyContainerState=" + this.onPartyContainerState + ")";
        }
    }

    public MAReviewSelectionPartyListDelegateAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, boolean z) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.usesAdmissionTypeIcons = z;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MAReviewSelectionPartyListViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAReviewSelectionPartyListViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_review_selection_expanded_party_list_custom_view, false, 2, (Object) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull MAReviewSelectionPartyListViewHolder holder, @NotNull MAReviewSelectionPartyListViewType item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
