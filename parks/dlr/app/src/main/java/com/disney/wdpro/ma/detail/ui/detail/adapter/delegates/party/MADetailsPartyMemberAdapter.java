package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.models.MAPassDetailsPartyMemberUIModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002 !B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u000e2\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$PassDetailsPartyMemberViewHolder;", "", "Lcom/disney/wdpro/ma/detail/ui/detail/models/MAPassDetailsPartyMemberUIModel;", "party", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;", "avatarImageConfig", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;)V", "Landroid/widget/LinearLayout;", "container", "", "setMargin", "(Landroid/widget/LinearLayout;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$PassDetailsPartyMemberViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$PassDetailsPartyMemberViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;", "DetailPartyAvatarConfig", "PassDetailsPartyMemberViewHolder", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsPartyMemberAdapter extends RecyclerView.h<PassDetailsPartyMemberViewHolder> {

    @NotNull
    private final DetailPartyAvatarConfig avatarImageConfig;

    @NotNull
    private final List<MAPassDetailsPartyMemberUIModel> party;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;", "", "imageWidthDp", "", "imageHeightDp", "partyMemberTextWidth", "partyMemberEndMargin", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "<init>", "(IIIILcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)V", "getImageWidthDp", "()I", "getImageHeightDp", "getPartyMemberTextWidth", "getPartyMemberEndMargin", "getCropStrategy", "()Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "toString", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class DetailPartyAvatarConfig {

        @NotNull
        private final MAImageCropStrategy cropStrategy;
        private final int imageHeightDp;
        private final int imageWidthDp;
        private final int partyMemberEndMargin;
        private final int partyMemberTextWidth;

        public DetailPartyAvatarConfig(int i, int i2, int i3, int i4, @NotNull MAImageCropStrategy mAImageCropStrategy) {
            Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
            this.imageWidthDp = i;
            this.imageHeightDp = i2;
            this.partyMemberTextWidth = i3;
            this.partyMemberEndMargin = i4;
            this.cropStrategy = mAImageCropStrategy;
        }

        public static /* synthetic */ DetailPartyAvatarConfig copy$default(DetailPartyAvatarConfig detailPartyAvatarConfig, int i, int i2, int i3, int i4, MAImageCropStrategy mAImageCropStrategy, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = detailPartyAvatarConfig.imageWidthDp;
            }
            if ((i5 & 2) != 0) {
                i2 = detailPartyAvatarConfig.imageHeightDp;
            }
            if ((i5 & 4) != 0) {
                i3 = detailPartyAvatarConfig.partyMemberTextWidth;
            }
            if ((i5 & 8) != 0) {
                i4 = detailPartyAvatarConfig.partyMemberEndMargin;
            }
            if ((i5 & 16) != 0) {
                mAImageCropStrategy = detailPartyAvatarConfig.cropStrategy;
            }
            MAImageCropStrategy mAImageCropStrategy2 = mAImageCropStrategy;
            int i6 = i3;
            return detailPartyAvatarConfig.copy(i, i2, i6, i4, mAImageCropStrategy2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getImageWidthDp() {
            return this.imageWidthDp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getImageHeightDp() {
            return this.imageHeightDp;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPartyMemberTextWidth() {
            return this.partyMemberTextWidth;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPartyMemberEndMargin() {
            return this.partyMemberEndMargin;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAImageCropStrategy getCropStrategy() {
            return this.cropStrategy;
        }

        @NotNull
        public final DetailPartyAvatarConfig copy(int imageWidthDp, int imageHeightDp, int partyMemberTextWidth, int partyMemberEndMargin, @NotNull MAImageCropStrategy cropStrategy) {
            Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
            return new DetailPartyAvatarConfig(imageWidthDp, imageHeightDp, partyMemberTextWidth, partyMemberEndMargin, cropStrategy);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailPartyAvatarConfig)) {
                return false;
            }
            DetailPartyAvatarConfig detailPartyAvatarConfig = (DetailPartyAvatarConfig) other;
            return this.imageWidthDp == detailPartyAvatarConfig.imageWidthDp && this.imageHeightDp == detailPartyAvatarConfig.imageHeightDp && this.partyMemberTextWidth == detailPartyAvatarConfig.partyMemberTextWidth && this.partyMemberEndMargin == detailPartyAvatarConfig.partyMemberEndMargin && this.cropStrategy == detailPartyAvatarConfig.cropStrategy;
        }

        @NotNull
        public final MAImageCropStrategy getCropStrategy() {
            return this.cropStrategy;
        }

        public final int getImageHeightDp() {
            return this.imageHeightDp;
        }

        public final int getImageWidthDp() {
            return this.imageWidthDp;
        }

        public final int getPartyMemberEndMargin() {
            return this.partyMemberEndMargin;
        }

        public final int getPartyMemberTextWidth() {
            return this.partyMemberTextWidth;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.imageWidthDp) * 31) + Integer.hashCode(this.imageHeightDp)) * 31) + Integer.hashCode(this.partyMemberTextWidth)) * 31) + Integer.hashCode(this.partyMemberEndMargin)) * 31) + this.cropStrategy.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailPartyAvatarConfig(imageWidthDp=" + this.imageWidthDp + ", imageHeightDp=" + this.imageHeightDp + ", partyMemberTextWidth=" + this.partyMemberTextWidth + ", partyMemberEndMargin=" + this.partyMemberEndMargin + ", cropStrategy=" + this.cropStrategy + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$PassDetailsPartyMemberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter;Landroid/view/View;)V", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "getContainer", "()Landroid/widget/LinearLayout;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "avatarImageView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "getAvatarImageView", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "displayName", "Landroid/widget/TextView;", "getDisplayName", "()Landroid/widget/TextView;", "experiencesInfo", "getExperiencesInfo", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public final class PassDetailsPartyMemberViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAAssetView avatarImageView;

        @NotNull
        private final LinearLayout container;

        @NotNull
        private final TextView displayName;

        @NotNull
        private final TextView experiencesInfo;
        final /* synthetic */ MADetailsPartyMemberAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PassDetailsPartyMemberViewHolder(@NotNull MADetailsPartyMemberAdapter mADetailsPartyMemberAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mADetailsPartyMemberAdapter;
            View viewFindViewById = view.findViewById(R.id.partyMemberContainer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (LinearLayout) viewFindViewById;
            MAAssetView mAAssetViewFindViewById = view.findViewById(R.id.partyMemberAvatar);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            MAAssetView mAAssetView = mAAssetViewFindViewById;
            this.avatarImageView = mAAssetView;
            View viewFindViewById2 = view.findViewById(R.id.partyMemberName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.displayName = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.experiencesInfo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.experiencesInfo = (TextView) viewFindViewById3;
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(mADetailsPartyMemberAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        @NotNull
        public final MAAssetView getAvatarImageView() {
            return this.avatarImageView;
        }

        @NotNull
        public final LinearLayout getContainer() {
            return this.container;
        }

        @NotNull
        public final TextView getDisplayName() {
            return this.displayName;
        }

        @NotNull
        public final TextView getExperiencesInfo() {
            return this.experiencesInfo;
        }
    }

    public MADetailsPartyMemberAdapter(@NotNull List<MAPassDetailsPartyMemberUIModel> list, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull DetailPartyAvatarConfig detailPartyAvatarConfig) {
        Intrinsics.checkNotNullParameter(list, "party");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(detailPartyAvatarConfig, "avatarImageConfig");
        this.party = list;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.avatarImageConfig = detailPartyAvatarConfig;
    }

    private final void setMargin(LinearLayout container) {
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.r rVar = (RecyclerView.r) layoutParams;
        ((ViewGroup.MarginLayoutParams) rVar).rightMargin = container.getResources().getDimensionPixelSize(this.avatarImageConfig.getPartyMemberEndMargin());
        container.setLayoutParams(rVar);
    }

    public int getItemCount() {
        return this.party.size();
    }

    public void onBindViewHolder(@NotNull PassDetailsPartyMemberViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MAPassDetailsPartyMemberUIModel mAPassDetailsPartyMemberUIModel = this.party.get(position);
        MAAssetView avatarImageView = holder.getAvatarImageView();
        avatarImageView.drawAsset(new MAAssetType.MAImageAsset(mAPassDetailsPartyMemberUIModel.getAvatar(), this.avatarImageConfig.getCropStrategy()));
        avatarImageView.getLayoutParams().height = avatarImageView.getResources().getDimensionPixelSize(this.avatarImageConfig.getImageHeightDp());
        avatarImageView.getLayoutParams().width = avatarImageView.getResources().getDimensionPixelSize(this.avatarImageConfig.getImageWidthDp());
        holder.getDisplayName().setText(new Regex("\\s+").replaceFirst(mAPassDetailsPartyMemberUIModel.getName(), "\n"));
        holder.getDisplayName().setMaxWidth(holder.getDisplayName().getResources().getDimensionPixelSize(this.avatarImageConfig.getPartyMemberTextWidth()));
        setMargin(holder.getContainer());
        if (mAPassDetailsPartyMemberUIModel.getExperiencesInfo() == null) {
            holder.getExperiencesInfo().setVisibility(8);
            ((RecyclerView.g0) holder).itemView.setImportantForAccessibility(2);
        } else {
            holder.getExperiencesInfo().setVisibility(0);
            holder.getExperiencesInfo().setText(mAPassDetailsPartyMemberUIModel.getExperiencesInfo());
            ((RecyclerView.g0) holder).itemView.setImportantForAccessibility(1);
            ((RecyclerView.g0) holder).itemView.setContentDescription(mAPassDetailsPartyMemberUIModel.getContentDescription());
        }
    }

    @NotNull
    public PassDetailsPartyMemberViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PassDetailsPartyMemberViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.party_member, false, 2, (Object) null));
    }
}
