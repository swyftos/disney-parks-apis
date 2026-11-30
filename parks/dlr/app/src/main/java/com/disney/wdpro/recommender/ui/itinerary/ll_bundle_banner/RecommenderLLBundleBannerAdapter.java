package com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickType;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.databinding.LlBundleBannerBinding;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.common.RecommenderAdapterViewTypes;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.RecommenderLLBundleBannerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/RecommenderLLBundleBannerAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/RecommenderLLBundleBannerAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/RecommenderLLBundleBannerAdapter$ViewType;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "recommenderItemActions", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/RecommenderLLBundleBannerAdapter$ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/RecommenderLLBundleBannerAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/RecommenderLLBundleBannerAdapter$ViewType;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "ViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SuppressLint({"VisibleForTests"})
public final class RecommenderLLBundleBannerAdapter implements c<ViewHolder, ViewType> {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderItemActions recommenderItemActions;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/RecommenderLLBundleBannerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/LlBundleBannerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/LlBundleBannerBinding;)V", "Lcom/disney/wdpro/recommender/databinding/LlBundleBannerBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/LlBundleBannerBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final LlBundleBannerBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull LlBundleBannerBinding llBundleBannerBinding) {
            super(llBundleBannerBinding.getRoot());
            Intrinsics.checkNotNullParameter(llBundleBannerBinding, "binding");
            this.binding = llBundleBannerBinding;
        }

        @NotNull
        public final LlBundleBannerBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\rHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/RecommenderLLBundleBannerAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "lLBundleBannerItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "<init>", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "getLLBundleBannerItem$recommender_lib_release", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component1$recommender_lib_release", "copy", "equals", "", "hashCode", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final UIRecommenderItem lLBundleBannerItem;

        public ViewType(@NotNull UIRecommenderItem uIRecommenderItem) {
            Intrinsics.checkNotNullParameter(uIRecommenderItem, "lLBundleBannerItem");
            this.lLBundleBannerItem = uIRecommenderItem;
        }

        public static /* synthetic */ ViewType copy$default(ViewType viewType, UIRecommenderItem uIRecommenderItem, int i, Object obj) {
            if ((i & 1) != 0) {
                uIRecommenderItem = viewType.lLBundleBannerItem;
            }
            return viewType.copy(uIRecommenderItem);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(this.lLBundleBannerItem, ((ViewType) other).lLBundleBannerItem);
        }

        @NotNull
        /* JADX INFO: renamed from: component1$recommender_lib_release, reason: from getter */
        public final UIRecommenderItem getLLBundleBannerItem() {
            return this.lLBundleBannerItem;
        }

        @NotNull
        public final ViewType copy(@NotNull UIRecommenderItem lLBundleBannerItem) {
            Intrinsics.checkNotNullParameter(lLBundleBannerItem, "lLBundleBannerItem");
            return new ViewType(lLBundleBannerItem);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewType) && Intrinsics.areEqual(this.lLBundleBannerItem, ((ViewType) other).lLBundleBannerItem);
        }

        @NotNull
        public final UIRecommenderItem getLLBundleBannerItem$recommender_lib_release() {
            return this.lLBundleBannerItem;
        }

        public int getViewType() {
            return RecommenderAdapterViewTypes.LL_BUNDLE_BANNER_VIEW_TYPE;
        }

        public int hashCode() {
            return this.lLBundleBannerItem.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(((ViewType) other).lLBundleBannerItem.getId(), this.lLBundleBannerItem.getId());
        }

        @NotNull
        public String toString() {
            return "ViewType(lLBundleBannerItem=" + this.lLBundleBannerItem + ")";
        }
    }

    public RecommenderLLBundleBannerAdapter(@NotNull RecommenderItemActions recommenderItemActions, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(recommenderItemActions, "recommenderItemActions");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.recommenderItemActions = recommenderItemActions;
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$3$0(UIRecommenderItem uIRecommenderItem, RecommenderLLBundleBannerAdapter recommenderLLBundleBannerAdapter) {
        Function2 analyticsTracker = uIRecommenderItem.getAnalyticsTracker();
        if (analyticsTracker != null) {
            analyticsTracker.invoke(uIRecommenderItem.getCardTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.ADDITIONAL_CTA, "Ellipsis"));
        }
        RecommenderItemActions.displayTopSubMenu$default(recommenderLLBundleBannerAdapter.recommenderItemActions, uIRecommenderItem, null, null, false, 14, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$6$0(UIRecommenderItem uIRecommenderItem, RecommenderLLBundleContent recommenderLLBundleContent, Action action, String str) {
        Function2 analyticsTracker = uIRecommenderItem.getAnalyticsTracker();
        if (analyticsTracker != null) {
            analyticsTracker.invoke(uIRecommenderItem.getCardTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.PRIMARY_CTA, str));
        }
        Function1<Action.DeepLink, Unit> onLLBundleBannerTapped = recommenderLLBundleContent.getOnLLBundleBannerTapped();
        Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.Action.DeepLink");
        onLLBundleBannerTapped.invoke((Action.DeepLink) action);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$7$0(UIRecommenderItem uIRecommenderItem, RecommenderLLBundleContent recommenderLLBundleContent, Action action, String str) {
        Function2 analyticsTracker = uIRecommenderItem.getAnalyticsTracker();
        if (analyticsTracker != null) {
            analyticsTracker.invoke(uIRecommenderItem.getCardTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.PRIMARY_CTA, str));
        }
        Function1<Action.DeepLink, Unit> onLLBundleBannerTapped = recommenderLLBundleContent.getOnLLBundleBannerTapped();
        Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.Action.DeepLink");
        onLLBundleBannerTapped.invoke((Action.DeepLink) action);
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LlBundleBannerBinding llBundleBannerBindingInflate = LlBundleBannerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(llBundleBannerBindingInflate, "inflate(...)");
        return new ViewHolder(llBundleBannerBindingInflate);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x016b  */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ViewType item) {
        String text;
        TextWithAccessibility title;
        TextWithAccessibility title2;
        RecommenderLLBundleContent.BannerHeaderContent bannerHeaderContent;
        TextView textView;
        MAImageAssetType.MAPeptasiaIcon headerIcon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        LlBundleBannerBinding binding = holder.getBinding();
        final UIRecommenderItem lLBundleBannerItem$recommender_lib_release = item.getLLBundleBannerItem$recommender_lib_release();
        final RecommenderLLBundleContent bundleBannerContent = lLBundleBannerItem$recommender_lib_release.getBundleBannerContent();
        MAAssetType thumbnail = lLBundleBannerItem$recommender_lib_release.getThumbnail();
        if (thumbnail != null) {
            binding.imageView.configure(new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            binding.imageView.drawAsset(thumbnail);
        }
        MAAssetView mAAssetView = binding.imageView;
        if (bundleBannerContent == null || (text = bundleBannerContent.getImageAccessibility()) == null) {
            if (bundleBannerContent == null || (title2 = bundleBannerContent.getTitle()) == null) {
                text = (bundleBannerContent == null || (title = bundleBannerContent.getTitle()) == null) ? null : title.getText();
            } else {
                text = title2.getAccessibilityText();
            }
        }
        mAAssetView.setContentDescription(text);
        mAAssetView.setImportantForAccessibility(1);
        r0.o0(mAAssetView, true);
        if (bundleBannerContent != null && (headerIcon = bundleBannerContent.getHeaderIcon()) != null) {
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(headerIcon, (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            binding.tvHeaderIcon.configure(new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            binding.tvHeaderIcon.drawAsset(mAImageAsset);
        }
        if (Intrinsics.areEqual(lLBundleBannerItem$recommender_lib_release.getItemType(), ItineraryItem.ItemType.BUNDLE_BANNER.getValue())) {
            ViewGroup.LayoutParams layoutParams = binding.containerBody.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = ((RecyclerView.g0) holder).itemView.getResources().getDimensionPixelSize(R.dimen.recommender_itinerary_multi_pass_banner_margin_top);
            binding.containerBody.setLayoutParams(marginLayoutParams);
        }
        binding.tvHeaderText.setText(lLBundleBannerItem$recommender_lib_release.getActivityType());
        binding.tvTitle.setText(lLBundleBannerItem$recommender_lib_release.getName());
        RecyclerView.r layoutParams2 = binding.cardViewContent.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.r rVar = layoutParams2;
        if (bundleBannerContent != null && bundleBannerContent.getWithDivider()) {
            rVar.setMargins(0, ((RecyclerView.g0) holder).itemView.getResources().getDimensionPixelOffset(R.dimen.margin_normal), 0, 0);
        } else {
            rVar.setMargins(0, -((RecyclerView.g0) holder).itemView.getResources().getDimensionPixelOffset(R.dimen.margin_normal), 0, 0);
        }
        final Action primaryCTAAction = lLBundleBannerItem$recommender_lib_release.getPrimaryCTAAction();
        final String primaryCTALabel = lLBundleBannerItem$recommender_lib_release.getPrimaryCTALabel();
        TextView textView2 = binding.tvSubmenu;
        textView2.setContentDescription(lLBundleBannerItem$recommender_lib_release.getEllipsesMenuButtonAccessibilityLabel());
        Intrinsics.checkNotNull(textView2);
        ViewExtensionsKt.setOnDebouncedClickListener$default(textView2, 0, new Function0() { // from class: t50.a
            public final Object invoke() {
                return RecommenderLLBundleBannerAdapter.onBindViewHolder$lambda$0$3$0(lLBundleBannerItem$recommender_lib_release, this);
            }
        }, 1, (Object) null);
        if (bundleBannerContent != null && (bannerHeaderContent = bundleBannerContent.getBannerHeaderContent()) != null) {
            binding.containerHeaderContent.setVisibility(0);
            binding.headerTitle.setText(bannerHeaderContent.getHeaderTitle().getText());
            binding.headerImage.configure(new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            binding.headerImage.drawAsset(bannerHeaderContent.getHeaderImage());
            TextWithAccessibility headerSubTitle = bannerHeaderContent.getHeaderSubTitle();
            if (headerSubTitle != null) {
                textView = binding.headerSubtitle;
                textView.setVisibility(0);
                textView.setText(headerSubTitle.getText());
            } else {
                textView = null;
            }
            if (textView == null) {
                binding.containerHeaderContent.setVisibility(8);
                Unit unit = Unit.INSTANCE;
            }
        } else {
            binding.containerHeaderContent.setVisibility(8);
            Unit unit2 = Unit.INSTANCE;
        }
        boolean z = (bundleBannerContent != null ? bundleBannerContent.getDisplayState() : null) == RecommenderLLBundleContent.BundleBannerStates.SELECTIONS_SECURED;
        if (primaryCTAAction != null && primaryCTALabel != null) {
            if ((bundleBannerContent != null ? bundleBannerContent.getOnLLBundleBannerTapped() : null) != null && !z) {
                if (bundleBannerContent.getShowTextCTA()) {
                    TextView textView3 = binding.ctaActionText;
                    textView3.setText(primaryCTALabel);
                    textView3.setVisibility(0);
                    Intrinsics.checkNotNull(textView3);
                    ViewExtensionsKt.setOnDebouncedClickListener$default(textView3, 0, new Function0() { // from class: t50.b
                        public final Object invoke() {
                            return RecommenderLLBundleBannerAdapter.onBindViewHolder$lambda$0$6$0(lLBundleBannerItem$recommender_lib_release, bundleBannerContent, primaryCTAAction, primaryCTALabel);
                        }
                    }, 1, (Object) null);
                    binding.ctaActionButton.setVisibility(8);
                    return;
                }
                HyperionButton hyperionButton = binding.ctaActionButton;
                hyperionButton.setText(primaryCTALabel);
                hyperionButton.setVisibility(0);
                Intrinsics.checkNotNull(hyperionButton);
                ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: t50.c
                    public final Object invoke() {
                        return RecommenderLLBundleBannerAdapter.onBindViewHolder$lambda$0$7$0(lLBundleBannerItem$recommender_lib_release, bundleBannerContent, primaryCTAAction, primaryCTALabel);
                    }
                }, 1, (Object) null);
                binding.ctaActionText.setVisibility(8);
                return;
            }
        }
        binding.ctaActionText.setVisibility(8);
        binding.ctaActionButton.setVisibility(8);
    }
}
