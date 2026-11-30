package com.disney.wdpro.ma.support.jam;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.couchbase.extensions.MACouchbaseStringExtensions;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.jam.config.MAJamRemoveGuestsButtonLayoutState;
import com.disney.wdpro.ma.support.jam.config.MAJamScreenConfig;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.MAViewCommonsViewExtensions;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.decorators.MAMarginItemDecoration;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00022\u00020\u00052\u00020\u00062\u00020\u0007:\u0002-.B%\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H$¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H$¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0010H$¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0010H$¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH$¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J%\u0010(\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter;", "GuestModelType", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$SectionViewHolder;", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/view_commons/MAViewCommonsViewExtensions;", "Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroidx/recyclerview/widget/RecyclerView$w;", "viewPool", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "listener", "<init>", "(Landroidx/recyclerview/widget/RecyclerView$w;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;)V", "", "getLayout", "()I", "Lcom/disney/wdpro/ma/support/jam/config/MAJamScreenConfig;", "getConfig", "()Lcom/disney/wdpro/ma/support/jam/config/MAJamScreenConfig;", "position", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getAvatarConfig", "(I)Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "", "getDisplayedText", "(I)Ljava/lang/String;", "", "guests", "", "setPartyMembers", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$SectionViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$SectionViewHolder;Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;)V", "Landroidx/recyclerview/widget/RecyclerView$w;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "SectionViewHolder", "PartyMemberCardAdapter", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAJamSectionDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAJamSectionDelegateAdapter.kt\ncom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,187:1\n3946#2:188\n4464#2,2:189\n*S KotlinDebug\n*F\n+ 1 MAJamSectionDelegateAdapter.kt\ncom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter\n*L\n74#1:188\n74#1:189,2\n*E\n"})
public abstract class MAJamSectionDelegateAdapter<GuestModelType> implements com.disney.wdpro.commons.adapter.c<SectionViewHolder, MAJamSection<? extends GuestModelType>>, MAViewCommonsViewExtensions, MACouchbaseStringExtensions, MAViewAccessibilityExtensions {

    @NotNull
    private final MAJamSectionDelegateAdapterListener<GuestModelType> listener;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final RecyclerView.w viewPool;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u001c\u0012\u0012\u0012\u00100\u0002R\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00028\u00000\u0001:\u0001\u0017B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u00020\u000f2\u0014\u0010\u0010\u001a\u00100\u0002R\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u001e\u0010\u0014\u001a\u00100\u0002R\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$PartyMemberCardAdapter;", "Lcom/disney/wdpro/ma/support/jam/MAJamPartyMemberCardAdapter;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$PartyMemberCardAdapter$PartyMemberViewHolder;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter;", "guestModels", "", "showCheckMark", "", "checkMarkAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "partyMemberCardAccessibilityText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter;Ljava/util/List;ZLcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "onBindViewHolder", "", "holder", "position", "", "getLayout", "getPartyMemberViewHolder", "view", "Landroid/view/View;", "PartyMemberViewHolder", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class PartyMemberCardAdapter extends MAJamPartyMemberCardAdapter<MAJamSectionDelegateAdapter<GuestModelType>.PartyMemberCardAdapter.PartyMemberViewHolder, GuestModelType> {

        @NotNull
        private final MAAssetType checkMarkAssetType;

        @NotNull
        private final TextWithAccessibility partyMemberCardAccessibilityText;
        private final boolean showCheckMark;
        final /* synthetic */ MAJamSectionDelegateAdapter<GuestModelType> this$0;

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$PartyMemberCardAdapter$PartyMemberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$PartyMemberCardAdapter;Landroid/view/View;)V", "", "position", "", "showCheckMark", "", "bind", "(IZ)V", "Lcom/google/android/material/card/MaterialCardView;", "partyMemberCard", "Lcom/google/android/material/card/MaterialCardView;", "getPartyMemberCard", "()Lcom/google/android/material/card/MaterialCardView;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "ivAvatar", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "getIvAvatar", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "allSetCheckMark", "getAllSetCheckMark", "allSetCheckMarkBg", "getAllSetCheckMarkBg", "Landroid/widget/TextView;", "tvName", "Landroid/widget/TextView;", "getTvName", "()Landroid/widget/TextView;", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class PartyMemberViewHolder extends RecyclerView.g0 {

            @NotNull
            private final MAAssetView allSetCheckMark;

            @NotNull
            private final MAAssetView allSetCheckMarkBg;

            @NotNull
            private final MAAssetView ivAvatar;

            @NotNull
            private final MaterialCardView partyMemberCard;
            final /* synthetic */ MAJamSectionDelegateAdapter<GuestModelType>.PartyMemberCardAdapter this$0;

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
                MAAssetView mAAssetViewFindViewById2 = view.findViewById(R.id.all_set_checkmark);
                Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById2, "findViewById(...)");
                MAAssetView mAAssetView2 = mAAssetViewFindViewById2;
                this.allSetCheckMark = mAAssetView2;
                MAAssetView mAAssetViewFindViewById3 = view.findViewById(R.id.all_set_checkmark_bg);
                Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById3, "findViewById(...)");
                this.allSetCheckMarkBg = mAAssetViewFindViewById3;
                View viewFindViewById = view.findViewById(R.id.tv_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvName = (TextView) viewFindViewById;
                mAAssetView.configure(new MAAssetView.MAAssetViewConfig(((MAJamSectionDelegateAdapter) partyMemberCardAdapter.this$0).rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
                mAAssetView2.configure(new MAAssetView.MAAssetViewConfig(((MAJamSectionDelegateAdapter) partyMemberCardAdapter.this$0).rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            }

            public final void bind(int position, boolean showCheckMark) {
                MAImageConfigKt.applyImageConfig(this.ivAvatar, this.this$0.this$0.getAvatarConfig(position));
                if (!showCheckMark || this.this$0.this$0.getConfig().getUsesAdmissionTypeIcons()) {
                    this.allSetCheckMark.setVisibility(8);
                    this.allSetCheckMarkBg.setVisibility(8);
                    this.partyMemberCard.setContentDescription(this.this$0.this$0.getDisplayedText(position));
                } else {
                    this.allSetCheckMark.setVisibility(0);
                    this.allSetCheckMarkBg.setVisibility(0);
                    this.allSetCheckMark.drawAsset(((PartyMemberCardAdapter) this.this$0).checkMarkAssetType);
                }
                this.tvName.setText(this.this$0.this$0.getDisplayedText(position));
            }

            @NotNull
            public final MAAssetView getAllSetCheckMark() {
                return this.allSetCheckMark;
            }

            @NotNull
            public final MAAssetView getAllSetCheckMarkBg() {
                return this.allSetCheckMarkBg;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartyMemberCardAdapter(@NotNull MAJamSectionDelegateAdapter mAJamSectionDelegateAdapter, List<? extends GuestModelType> list, @NotNull boolean z, @NotNull MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility) {
            super(list);
            Intrinsics.checkNotNullParameter(list, "guestModels");
            Intrinsics.checkNotNullParameter(mAAssetType, "checkMarkAssetType");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "partyMemberCardAccessibilityText");
            this.this$0 = mAJamSectionDelegateAdapter;
            this.showCheckMark = z;
            this.checkMarkAssetType = mAAssetType;
            this.partyMemberCardAccessibilityText = textWithAccessibility;
        }

        @Override // com.disney.wdpro.ma.support.jam.MAJamPartyMemberCardAdapter
        public int getLayout() {
            return R.layout.ma_jam_party_member;
        }

        @Override // com.disney.wdpro.ma.support.jam.MAJamPartyMemberCardAdapter
        @NotNull
        public MAJamSectionDelegateAdapter<GuestModelType>.PartyMemberCardAdapter.PartyMemberViewHolder getPartyMemberViewHolder(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return new PartyMemberViewHolder(this, view);
        }

        public void onBindViewHolder(@NotNull MAJamSectionDelegateAdapter<GuestModelType>.PartyMemberCardAdapter.PartyMemberViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(position, this.showCheckMark);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$SectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "tvTitle", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvDescription", "getTvDescription", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "btnRemove", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "getBtnRemove", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "Landroidx/recyclerview/widget/RecyclerView;", "rvPartyMembers", "Landroidx/recyclerview/widget/RecyclerView;", "getRvPartyMembers", "()Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/LinearLayout;", "resolutionButtonsContainer", "Landroid/widget/LinearLayout;", "getResolutionButtonsContainer", "()Landroid/widget/LinearLayout;", "Landroidx/constraintlayout/helper/widget/Flow;", "flow", "Landroidx/constraintlayout/helper/widget/Flow;", "getFlow", "()Landroidx/constraintlayout/helper/widget/Flow;", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SectionViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAHyperionButton btnRemove;

        @NotNull
        private final Flow flow;

        @NotNull
        private final LinearLayout resolutionButtonsContainer;

        @NotNull
        private final RecyclerView rvPartyMembers;

        @NotNull
        private final TextView tvDescription;

        @NotNull
        private final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvDescription = (TextView) viewFindViewById2;
            MAHyperionButton mAHyperionButtonFindViewById = view.findViewById(R.id.btn_remove);
            Intrinsics.checkNotNullExpressionValue(mAHyperionButtonFindViewById, "findViewById(...)");
            this.btnRemove = mAHyperionButtonFindViewById;
            RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_party_members);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.rvPartyMembers = recyclerViewFindViewById;
            View viewFindViewById3 = view.findViewById(R.id.resolution_buttons_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.resolutionButtonsContainer = (LinearLayout) viewFindViewById3;
            Flow flowFindViewById = view.findViewById(R.id.jam_section_flow);
            Intrinsics.checkNotNullExpressionValue(flowFindViewById, "findViewById(...)");
            this.flow = flowFindViewById;
        }

        @NotNull
        public final MAHyperionButton getBtnRemove() {
            return this.btnRemove;
        }

        @NotNull
        public final Flow getFlow() {
            return this.flow;
        }

        @NotNull
        public final LinearLayout getResolutionButtonsContainer() {
            return this.resolutionButtonsContainer;
        }

        @NotNull
        public final RecyclerView getRvPartyMembers() {
            return this.rvPartyMembers;
        }

        @NotNull
        public final TextView getTvDescription() {
            return this.tvDescription;
        }

        @NotNull
        public final TextView getTvTitle() {
            return this.tvTitle;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAJamRemoveGuestsButtonLayoutState.values().length];
            try {
                iArr[MAJamRemoveGuestsButtonLayoutState.TOP_OF_RESOLUTIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAJamRemoveGuestsButtonLayoutState.BOTTOM_OF_RESOLUTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MAJamSectionDelegateAdapter(@NotNull RecyclerView.w wVar, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MAJamSectionDelegateAdapterListener<GuestModelType> mAJamSectionDelegateAdapterListener) {
        Intrinsics.checkNotNullParameter(wVar, "viewPool");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mAJamSectionDelegateAdapterListener, "listener");
        this.viewPool = wVar;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.listener = mAJamSectionDelegateAdapterListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$0$1(MAJamSectionDelegateAdapter mAJamSectionDelegateAdapter, MAJamSection mAJamSection) {
        return mAJamSectionDelegateAdapter.getConfig().getSupportsIndividualConflictResolutions() && mAJamSection.getConflictType().hasConflict();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$3(MAJamSectionDelegateAdapter mAJamSectionDelegateAdapter, MAJamSection mAJamSection) {
        mAJamSectionDelegateAdapter.listener.onRemoveSectionClicked(mAJamSection);
        return Unit.INSTANCE;
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    protected abstract MAImageConfig getAvatarConfig(int position);

    @NotNull
    protected abstract MAJamScreenConfig getConfig();

    @NotNull
    protected abstract String getDisplayedText(int position);

    protected abstract int getLayout();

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

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    protected abstract void setPartyMembers(@NotNull List<? extends GuestModelType> guests);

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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull SectionViewHolder holder, @NotNull final MAJamSection<? extends GuestModelType> item) throws NoWhenBranchMatchedException {
        List listListOf;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        setPartyMembers(item.getPartyMembers());
        Flow flow = holder.getFlow();
        int[] referencedIds = holder.getFlow().getReferencedIds();
        Intrinsics.checkNotNullExpressionValue(referencedIds, "getReferencedIds(...)");
        ArrayList arrayList = new ArrayList();
        for (int i : referencedIds) {
            if (i != R.id.btn_remove && i != R.id.resolution_buttons_container && i != R.id.space) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[item.getRemoveGuestsButtonLayoutPosition().ordinal()];
        if (i2 == 1) {
            listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.id.btn_remove), Integer.valueOf(R.id.space), Integer.valueOf(R.id.resolution_buttons_container)});
        } else if (i2 == 2) {
            listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.id.resolution_buttons_container), Integer.valueOf(R.id.space), Integer.valueOf(R.id.btn_remove)});
        } else {
            throw new NoWhenBranchMatchedException();
        }
        flow.setReferencedIds(CollectionsKt.toIntArray(CollectionsKt.plus(arrayList, listListOf)));
        MATextStyleConfigKt.applyTextConfig(holder.getTvTitle(), new MATextStyleConfig(item.getTitle(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null));
        r0.o0(holder.getTvTitle(), true);
        if (item.getDescription().getText().length() > 0) {
            holder.getTvDescription().setVisibility(0);
            MATextStyleConfigKt.applyTextConfig(holder.getTvDescription(), new MATextStyleConfig(item.getDescription(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null));
        } else {
            holder.getTvDescription().setVisibility(8);
        }
        MAViewCommonsViewExtensions.showOnlyIf$default(this, holder.getBtnRemove(), 0, new Function0() { // from class: com.disney.wdpro.ma.support.jam.a
            public final Object invoke() {
                return Boolean.valueOf(MAJamSectionDelegateAdapter.onBindViewHolder$lambda$0$1(this.a, item));
            }
        }, 1, (Object) null);
        RecyclerView rvPartyMembers = holder.getRvPartyMembers();
        rvPartyMembers.setLayoutManager(new LinearLayoutManager(((RecyclerView.g0) holder).itemView.getContext(), 1, false));
        rvPartyMembers.setAdapter(new PartyMemberCardAdapter(this, item.getPartyMembers(), item.getConflictType().hasNoConflict(), item.getCheckMarkAssetType(), item.getTitle()));
        if (rvPartyMembers.getItemDecorationCount() == 0) {
            rvPartyMembers.addItemDecoration(new MAMarginItemDecoration(new Rect(0, 0, 0, (int) ((RecyclerView.g0) holder).itemView.getResources().getDimension(R.dimen.margin_normal))));
        }
        rvPartyMembers.setRecycledViewPool(this.viewPool);
        if (holder.getBtnRemove().getVisibility() == 0) {
            holder.getBtnRemove().configure(new MAHyperionButton.Config(item.getRemoveCtaStyle(), new MATextStyleConfig(TextWithAccessibility.Companion.toAccessibilityText(MACouchbaseStringExtensions.replacePlurals$default(this, item.getCtaText().getText(), item.getPartyMembers().size(), (String) null, 2, (Object) null), MACouchbaseStringExtensions.replacePlurals$default(this, item.getCtaText().getAccessibilityText(), item.getPartyMembers().size(), (String) null, 2, (Object) null)), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MAHyperionButton.Config.IconConfig) null, 4, (DefaultConstructorMarker) null));
            ViewExtensionsKt.setOnDebouncedClickListener$default(holder.getBtnRemove(), 0, new Function0() { // from class: com.disney.wdpro.ma.support.jam.b
                public final Object invoke() {
                    return MAJamSectionDelegateAdapter.onBindViewHolder$lambda$0$3(this.a, item);
                }
            }, 1, (Object) null);
        }
    }
}
