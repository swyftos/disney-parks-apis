package com.disney.wdpro.recommender.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.PartySectionSubmenuItemBinding;
import com.disney.wdpro.recommender.ui.interfaces.PeekViewSubMenuActions;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter$ViewType;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter$ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter$ViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "ViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPartySectionSubMenuItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPartySectionSubMenuItemAdapter.kt\ncom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1563#2:96\n1634#2,3:97\n1#3:100\n*S KotlinDebug\n*F\n+ 1 RecommenderPartySectionSubMenuItemAdapter.kt\ncom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter\n*L\n49#1:96\n49#1:97,3\n*E\n"})
public final class RecommenderPartySectionSubMenuItemAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, ViewType> {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/PartySectionSubmenuItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/PartySectionSubmenuItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/PartySectionSubmenuItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/PartySectionSubmenuItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final PartySectionSubmenuItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PartySectionSubmenuItemBinding partySectionSubmenuItemBinding) {
            super(partySectionSubmenuItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(partySectionSubmenuItemBinding, "binding");
            this.binding = partySectionSubmenuItemBinding;
        }

        @NotNull
        public final PartySectionSubmenuItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderPartySectionSubMenuItemAdapter$ViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "actions", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "", "onTap", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerPeekMenuOption;", "peekMenuOption", "<init>", "(Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerPeekMenuOption;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "getActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "Lkotlin/jvm/functions/Function1;", "getOnTap", "()Lkotlin/jvm/functions/Function1;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerPeekMenuOption;", "getPeekMenuOption", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerPeekMenuOption;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 8;

        @NotNull
        private final PeekViewSubMenuActions actions;

        @Nullable
        private final Function1<Action.DeepLink, Unit> onTap;

        @NotNull
        private final RecommenderLLBundleContent.BundleBannerPeekMenuOption peekMenuOption;

        public ViewType(@NotNull PeekViewSubMenuActions peekViewSubMenuActions, @Nullable Function1<? super Action.DeepLink, Unit> function1, @NotNull RecommenderLLBundleContent.BundleBannerPeekMenuOption bundleBannerPeekMenuOption) {
            Intrinsics.checkNotNullParameter(peekViewSubMenuActions, "actions");
            Intrinsics.checkNotNullParameter(bundleBannerPeekMenuOption, "peekMenuOption");
            this.actions = peekViewSubMenuActions;
            this.onTap = function1;
            this.peekMenuOption = bundleBannerPeekMenuOption;
        }

        @NotNull
        public final PeekViewSubMenuActions getActions() {
            return this.actions;
        }

        @Nullable
        public final Function1<Action.DeepLink, Unit> getOnTap() {
            return this.onTap;
        }

        @NotNull
        public final RecommenderLLBundleContent.BundleBannerPeekMenuOption getPeekMenuOption() {
            return this.peekMenuOption;
        }

        public int getViewType() {
            return RecommenderAdapterViewTypes.PARTY_SECTION_SUBMENU_VIEW_TYPE;
        }
    }

    public RecommenderPartySectionSubMenuItemAdapter(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.recommenderThemer = recommenderThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$3$0(ViewType viewType, RecommenderLLBundleContent.BundleBannerPeekMenuOption bundleBannerPeekMenuOption) {
        Function1<Action.DeepLink, Unit> onTap;
        PeekViewSubMenuActions.onSubMenuItemClick$default(viewType.getActions(), bundleBannerPeekMenuOption.getType(), null, 2, null);
        String ctaDeepLink = bundleBannerPeekMenuOption.getCtaDeepLink();
        if (ctaDeepLink != null && (onTap = viewType.getOnTap()) != null) {
            onTap.invoke(new Action.DeepLink(ctaDeepLink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null));
        }
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PartySectionSubmenuItemBinding partySectionSubmenuItemBindingInflate = PartySectionSubmenuItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(partySectionSubmenuItemBindingInflate, "inflate(...)");
        return new ViewHolder(partySectionSubmenuItemBindingInflate);
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [android.view.View, com.disney.wdpro.recommender.ui.common.compose.RecommenderAvatarStackComposeUI] */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull final ViewType item) {
        String text;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        PartySectionSubmenuItemBinding binding = holder.getBinding();
        final RecommenderLLBundleContent.BundleBannerPeekMenuOption peekMenuOption = item.getPeekMenuOption();
        if (!peekMenuOption.getGuestAvatars().isEmpty()) {
            List<MAAssetType> guestAvatars = peekMenuOption.getGuestAvatars();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guestAvatars, 10));
            Iterator<T> it = guestAvatars.iterator();
            while (it.hasNext()) {
                MAAssetType.MAImageAsset mAImageAsset = (MAAssetType) it.next();
                if (mAImageAsset instanceof MAAssetType.MAImageAsset) {
                    MAAssetType.MAImageAsset mAImageAsset2 = mAImageAsset;
                    if (mAImageAsset2.getImageType() instanceof MAImageAssetType.MAImageUrl) {
                        MAImageAssetType.MAImageUrl imageType = mAImageAsset2.getImageType();
                        Intrinsics.checkNotNull(imageType, "null cannot be cast to non-null type com.disney.wdpro.ma.support.images.MAImageAssetType.MAImageUrl");
                        mAImageAsset = imageType.getUrl().length() > 0 ? mAImageAsset2 : new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.mdx_default_avatar, (Float) null, 2, (DefaultConstructorMarker) null), MAImageCropStrategy.CIRCULAR);
                    }
                }
                arrayList.add(mAImageAsset);
            }
            ?? r1 = binding.partySection;
            r1.setAvatars(arrayList);
            r1.setVisibility(0);
        }
        TextWithAccessibility description = peekMenuOption.getDescription();
        if (description != null && (text = description.getText()) != null) {
            TextView textView = binding.submenuDescription;
            textView.setText(text);
            textView.setVisibility(0);
        }
        if (peekMenuOption.getShowCTA()) {
            HyperionButton hyperionButton = binding.ctaButton;
            TextWithAccessibility ctaTitle = peekMenuOption.getCtaTitle();
            hyperionButton.setText(ctaTitle != null ? ctaTitle.getText() : null);
            hyperionButton.setVisibility(0);
            Intrinsics.checkNotNull(hyperionButton);
            ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.recommender.ui.common.i
                public final Object invoke() {
                    return RecommenderPartySectionSubMenuItemAdapter.onBindViewHolder$lambda$0$3$0(item, peekMenuOption);
                }
            }, 1, (Object) null);
        }
        binding.submenuTitle.setText(peekMenuOption.getTitle().getText());
        binding.submenuContainer.setContentDescription(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", peekMenuOption.getTitle().getAccessibilityText()))));
    }
}
