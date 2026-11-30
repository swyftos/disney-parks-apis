package com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.extensions.MAAssetTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.OrionGeniePlusPurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.pricing_segments.MAPricingSegmentsScreenConfig;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionViewType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.couchbase.extensions.MACouchbaseStringExtensions;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.MAViewCommonsViewExtensions;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.decorators.MAMarginItemDecoration;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 >2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0003>?@Bc\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020!¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00122\u0006\u0010(\u001a\u00020!¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0003H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00102R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00103R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00104R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00105R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00107R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00108R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00109R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010 ¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$SectionViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionViewType;", "Lcom/disney/wdpro/ma/view_commons/MAViewCommonsViewExtensions;", "Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroidx/recyclerview/widget/RecyclerView$w;", "viewPool", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "segmentHeader", "segmentsCTAText", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "segmentsCTAStyle", "", "completionDeeplink", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PricingSegmentSelectedAction;", "", "purchaseBtnClick", "<init>", "(Landroidx/recyclerview/widget/RecyclerView$w;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsScreenConfig;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;Ljava/lang/String;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V", "", MooPath.PATH_GUESTS, "setPartyMembers", "(Ljava/util/List;)V", "", "getLayout", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$SectionViewHolder;", "position", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getAvatarConfig", "(I)Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getDisplayedText", "(I)Ljava/lang/String;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$SectionViewHolder;Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionViewType;)V", "Landroidx/recyclerview/widget/RecyclerView$w;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsScreenConfig;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "Ljava/lang/String;", "Ljava/util/Set;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/List;", "getGuests", "()Ljava/util/List;", "setGuests", "Companion", "SectionViewHolder", "PartyMemberCardAdapter", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPricingSegmentsSectionDelegateAdapter implements c<SectionViewHolder, MAPricingSegmentsSectionViewType>, MAViewCommonsViewExtensions, MACouchbaseStringExtensions, MAViewAccessibilityExtensions {
    public static final int VIEW_TYPE = 1001;

    @Nullable
    private final String completionDeeplink;
    public List<OrionGuestModel> guests;

    @NotNull
    private final Set<OrionGuestModel> ineligibleGuests;

    @NotNull
    private final Function1<OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction, Unit> purchaseBtnClick;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final MAPricingSegmentsScreenConfig screenConfig;

    @NotNull
    private final TextWithAccessibility segmentHeader;

    @NotNull
    private final MAHyperionButton.Style segmentsCTAStyle;

    @NotNull
    private final TextWithAccessibility segmentsCTAText;

    @NotNull
    private final RecyclerView.w viewPool;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u001cB\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u001d\u0010\u0014\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$PartyMemberCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$PartyMemberCardAdapter$PartyMemberViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter;", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "guestModels", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter;Ljava/util/List;)V", "", "getLayout", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$PartyMemberCardAdapter$PartyMemberViewHolder;I)V", "getItemCount", "Landroid/view/View;", "view", "getPartyMemberViewHolder", "(Landroid/view/View;)Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$PartyMemberCardAdapter$PartyMemberViewHolder;", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$PartyMemberCardAdapter$PartyMemberViewHolder;", "Ljava/util/List;", "PartyMemberViewHolder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class PartyMemberCardAdapter extends RecyclerView.h<PartyMemberViewHolder> {

        @NotNull
        private final List<OrionGuestModel> guestModels;
        final /* synthetic */ MAPricingSegmentsSectionDelegateAdapter this$0;

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$PartyMemberCardAdapter$PartyMemberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$PartyMemberCardAdapter;Landroid/view/View;)V", "", "position", "", "bind", "(I)V", "Lcom/google/android/material/card/MaterialCardView;", "partyMemberCard", "Lcom/google/android/material/card/MaterialCardView;", "getPartyMemberCard", "()Lcom/google/android/material/card/MaterialCardView;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "ivAvatar", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "getIvAvatar", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "tvName", "Landroid/widget/TextView;", "getTvName", "()Landroid/widget/TextView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class PartyMemberViewHolder extends RecyclerView.g0 {

            @NotNull
            private final MAAssetView ivAvatar;

            @NotNull
            private final MaterialCardView partyMemberCard;
            final /* synthetic */ PartyMemberCardAdapter this$0;

            @NotNull
            private final TextView tvName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PartyMemberViewHolder(@NotNull PartyMemberCardAdapter partyMemberCardAdapter, View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.this$0 = partyMemberCardAdapter;
                MaterialCardView materialCardViewFindViewById = view.findViewById(R.id.party_member_card);
                Intrinsics.checkNotNullExpressionValue(materialCardViewFindViewById, "findViewById(...)");
                this.partyMemberCard = materialCardViewFindViewById;
                MAAssetView mAAssetViewFindViewById = view.findViewById(R.id.iv_avatar);
                Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
                MAAssetView mAAssetView = mAAssetViewFindViewById;
                this.ivAvatar = mAAssetView;
                View viewFindViewById = view.findViewById(R.id.tv_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvName = (TextView) viewFindViewById;
                mAAssetView.configure(new MAAssetView.MAAssetViewConfig(partyMemberCardAdapter.this$0.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            }

            public final void bind(int position) {
                MAImageConfigKt.applyImageConfig(this.ivAvatar, this.this$0.this$0.getAvatarConfig(position));
                this.partyMemberCard.setContentDescription(this.this$0.this$0.getDisplayedText(position));
                this.tvName.setText(this.this$0.this$0.getDisplayedText(position));
            }

            @NotNull
            public final MAAssetView getIvAvatar() {
                return this.ivAvatar;
            }

            @NotNull
            public final MaterialCardView getPartyMemberCard() {
                return this.partyMemberCard;
            }

            @NotNull
            public final TextView getTvName() {
                return this.tvName;
            }
        }

        public PartyMemberCardAdapter(@NotNull MAPricingSegmentsSectionDelegateAdapter mAPricingSegmentsSectionDelegateAdapter, List<OrionGuestModel> list) {
            Intrinsics.checkNotNullParameter(list, "guestModels");
            this.this$0 = mAPricingSegmentsSectionDelegateAdapter;
            this.guestModels = list;
        }

        private final int getLayout() {
            return R.layout.fragment_orion_pricing_segments_party_member;
        }

        public int getItemCount() {
            return this.guestModels.size();
        }

        @NotNull
        public final PartyMemberViewHolder getPartyMemberViewHolder(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return new PartyMemberViewHolder(this, view);
        }

        public void onBindViewHolder(@NotNull PartyMemberViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(position);
        }

        @NotNull
        public PartyMemberViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(getLayout(), parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return getPartyMemberViewHolder(viewInflate);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/MAPricingSegmentsSectionDelegateAdapter$SectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "tvTitle", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "btnPurchase", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "getBtnPurchase", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "Landroidx/recyclerview/widget/RecyclerView;", "rvPartyMembers", "Landroidx/recyclerview/widget/RecyclerView;", "getRvPartyMembers", "()Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/constraintlayout/helper/widget/Flow;", "flow", "Landroidx/constraintlayout/helper/widget/Flow;", "getFlow", "()Landroidx/constraintlayout/helper/widget/Flow;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SectionViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final MAHyperionButton btnPurchase;

        @NotNull
        private final Flow flow;

        @NotNull
        private final RecyclerView rvPartyMembers;

        @NotNull
        private final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            MAHyperionButton mAHyperionButtonFindViewById = view.findViewById(R.id.btn_purchase);
            Intrinsics.checkNotNullExpressionValue(mAHyperionButtonFindViewById, "findViewById(...)");
            this.btnPurchase = mAHyperionButtonFindViewById;
            RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_party_members);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.rvPartyMembers = recyclerViewFindViewById;
            Flow flowFindViewById = view.findViewById(R.id.pricing_segments_section_flow);
            Intrinsics.checkNotNullExpressionValue(flowFindViewById, "findViewById(...)");
            this.flow = flowFindViewById;
        }

        @NotNull
        public final MAHyperionButton getBtnPurchase() {
            return this.btnPurchase;
        }

        @NotNull
        public final Flow getFlow() {
            return this.flow;
        }

        @NotNull
        public final RecyclerView getRvPartyMembers() {
            return this.rvPartyMembers;
        }

        @NotNull
        public final TextView getTvTitle() {
            return this.tvTitle;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MAPricingSegmentsSectionDelegateAdapter(@NotNull RecyclerView.w wVar, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MAPricingSegmentsScreenConfig mAPricingSegmentsScreenConfig, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAHyperionButton.Style style, @Nullable String str, @NotNull Set<OrionGuestModel> set, @NotNull Function1<? super OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(wVar, "viewPool");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mAPricingSegmentsScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "segmentHeader");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "segmentsCTAText");
        Intrinsics.checkNotNullParameter(style, "segmentsCTAStyle");
        Intrinsics.checkNotNullParameter(set, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(function1, "purchaseBtnClick");
        this.viewPool = wVar;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.screenConfig = mAPricingSegmentsScreenConfig;
        this.segmentHeader = textWithAccessibility;
        this.segmentsCTAText = textWithAccessibility2;
        this.segmentsCTAStyle = style;
        this.completionDeeplink = str;
        this.ineligibleGuests = set;
        this.purchaseBtnClick = function1;
    }

    private final int getLayout() {
        return R.layout.fragment_orion_pricing_segments_section;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$1(MAPricingSegmentsSectionDelegateAdapter mAPricingSegmentsSectionDelegateAdapter, MAPricingSegmentsSectionViewType mAPricingSegmentsSectionViewType) {
        mAPricingSegmentsSectionDelegateAdapter.purchaseBtnClick.invoke(new OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction(new MAPricingSegmentsSectionData(mAPricingSegmentsSectionViewType.getKey(), mAPricingSegmentsSectionViewType.getGuests()), mAPricingSegmentsSectionDelegateAdapter.completionDeeplink, mAPricingSegmentsSectionDelegateAdapter.ineligibleGuests));
        return Unit.INSTANCE;
    }

    private final void setPartyMembers(List<OrionGuestModel> guests) {
        setGuests(guests);
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public final MAImageConfig getAvatarConfig(int position) {
        return MAAssetTypeExtensionsKt.getAvatarConfig(getGuests().get(position).getGuestImage(), this.screenConfig.getUsesAdmissionTypeIcons());
    }

    @NotNull
    public final String getDisplayedText(int position) {
        return getGuests().get(position).getDisplayedText();
    }

    @NotNull
    public final List<OrionGuestModel> getGuests() {
        List<OrionGuestModel> list = this.guests;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MooPath.PATH_GUESTS);
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public /* bridge */ String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        return super.replacePlurals(str, i, str2);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public final void setGuests(@NotNull List<OrionGuestModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.guests = list;
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    public /* bridge */ void setTextWithContentDescription(@NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
        super.setTextWithContentDescription(textView, textWithAccessibility, str);
    }

    public /* bridge */ void showOnlyIf(@NotNull View view, int i, @NotNull Function0<Boolean> function0) {
        super.showOnlyIf(view, i, function0);
    }

    public /* bridge */ void showTextOnlyIfPresent(@NotNull TextView textView, @NotNull String str, int i) {
        super.showTextOnlyIfPresent(textView, str, i);
    }

    @NotNull
    public SectionViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(getLayout(), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new SectionViewHolder(viewInflate);
    }

    public void onBindViewHolder(@NotNull SectionViewHolder holder, @NotNull final MAPricingSegmentsSectionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        setPartyMembers(item.getGuests());
        MATextStyleConfigKt.applyTextConfig(holder.getTvTitle(), new MATextStyleConfig(this.segmentHeader, Integer.valueOf(R.style.OrionPricingSegmentsHeaderStyle), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null));
        r0.o0(holder.getTvTitle(), true);
        RecyclerView rvPartyMembers = holder.getRvPartyMembers();
        rvPartyMembers.setLayoutManager(new LinearLayoutManager(((RecyclerView.g0) holder).itemView.getContext(), 1, false));
        rvPartyMembers.setAdapter(new PartyMemberCardAdapter(this, item.getGuests()));
        if (rvPartyMembers.getItemDecorationCount() == 0) {
            rvPartyMembers.addItemDecoration(new MAMarginItemDecoration(new Rect(0, 0, 0, (int) ((RecyclerView.g0) holder).itemView.getResources().getDimension(R.dimen.margin_normal))));
        }
        rvPartyMembers.setRecycledViewPool(this.viewPool);
        holder.getBtnPurchase().configure(new MAHyperionButton.Config(this.segmentsCTAStyle, new MATextStyleConfig(this.segmentsCTAText, (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MAHyperionButton.Config.IconConfig) null, 4, (DefaultConstructorMarker) null));
        ViewExtensionsKt.setOnDebouncedClickListener$default(holder.getBtnPurchase(), 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.a
            public final Object invoke() {
                return MAPricingSegmentsSectionDelegateAdapter.onBindViewHolder$lambda$0$1(this.a, item);
            }
        }, 1, (Object) null);
    }
}
