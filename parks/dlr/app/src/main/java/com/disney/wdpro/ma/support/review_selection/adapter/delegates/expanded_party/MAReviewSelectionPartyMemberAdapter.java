package com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.support.review_selection.MAReviewSelectionGuestModel;
import com.disney.wdpro.ma.support.review_selection.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001cB%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00162\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyMemberAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyMemberAdapter$MAReviewSelectionPartyMemberViewHolder;", "", "Lcom/disney/wdpro/ma/support/review_selection/MAReviewSelectionGuestModel;", "selectedGuests", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "", "usesAdmissionTypeIcons", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyMemberAdapter$MAReviewSelectionPartyMemberViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyMemberAdapter$MAReviewSelectionPartyMemberViewHolder;I)V", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Z", "MAReviewSelectionPartyMemberViewHolder", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewSelectionPartyMemberAdapter extends RecyclerView.h<MAReviewSelectionPartyMemberViewHolder> {

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final List<MAReviewSelectionGuestModel> selectedGuests;
    private final boolean usesAdmissionTypeIcons;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyMemberAdapter$MAReviewSelectionPartyMemberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionPartyMemberAdapter;Landroid/view/View;)V", "", "displayedText", "sanitizeForDisplay", "(Ljava/lang/String;)Ljava/lang/String;", "", "position", "", "bind", "(I)V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "displayIcon", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "displayName", "Landroid/widget/TextView;", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MAReviewSelectionPartyMemberViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAAssetView displayIcon;

        @NotNull
        private final TextView displayName;
        final /* synthetic */ MAReviewSelectionPartyMemberAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAReviewSelectionPartyMemberViewHolder(@NotNull MAReviewSelectionPartyMemberAdapter mAReviewSelectionPartyMemberAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAReviewSelectionPartyMemberAdapter;
            MAAssetView mAAssetViewFindViewById = view.findViewById(R.id.iv_ma_review_selection_party_member_icon);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            MAAssetView mAAssetView = mAAssetViewFindViewById;
            this.displayIcon = mAAssetView;
            View viewFindViewById = view.findViewById(R.id.tv_ma_review_selection_party_member_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.displayName = (TextView) viewFindViewById;
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(mAReviewSelectionPartyMemberAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        private final String sanitizeForDisplay(String displayedText) {
            return new Regex("\\s").replace(displayedText, "\n");
        }

        public final void bind(int position) {
            int i = this.this$0.usesAdmissionTypeIcons ? R.dimen.ma_guest_admission_icon_size : R.dimen.ma_guest_avatar_icon_size;
            int dimensionPixelSize = ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(i);
            MAImageConfigKt.applyImageConfig(this.displayIcon, new MAImageConfig(((MAReviewSelectionGuestModel) this.this$0.selectedGuests.get(position)).getGuestImage(), i, 0, 4, null));
            MAReviewSelectionGuestModel mAReviewSelectionGuestModel = (MAReviewSelectionGuestModel) this.this$0.selectedGuests.get(position);
            this.displayName.setMaxWidth(dimensionPixelSize * 2);
            this.displayName.setText(sanitizeForDisplay(mAReviewSelectionGuestModel.getDisplayedText()));
            if (mAReviewSelectionGuestModel.getAccessibilityText().length() > 0) {
                this.displayName.setContentDescription(mAReviewSelectionGuestModel.getAccessibilityText());
            }
        }
    }

    public MAReviewSelectionPartyMemberAdapter(@NotNull List<MAReviewSelectionGuestModel> list, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, boolean z) {
        Intrinsics.checkNotNullParameter(list, "selectedGuests");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.selectedGuests = list;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.usesAdmissionTypeIcons = z;
    }

    public int getItemCount() {
        return this.selectedGuests.size();
    }

    public void onBindViewHolder(@NotNull MAReviewSelectionPartyMemberViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(position);
    }

    @NotNull
    public MAReviewSelectionPartyMemberViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAReviewSelectionPartyMemberViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_review_selection_party_member, false, 2, (Object) null));
    }
}
