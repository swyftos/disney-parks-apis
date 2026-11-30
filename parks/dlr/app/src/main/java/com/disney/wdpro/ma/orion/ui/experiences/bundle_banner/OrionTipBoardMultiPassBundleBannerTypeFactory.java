package com.disney.wdpro.ma.orion.ui.experiences.bundle_banner;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionPurchasedBannerDataConfig;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionPurchasedBundleBannerContentConfiguration;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainBannerNotPurchasedDisplayState;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.OrionTipBoardNotPurchasedBundleBannerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.OrionNotPurchasedBannerDataConfig;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.model.OrionNotPurchasedBundleBannerContentConfiguration;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.purchased.OrionTipBoardPurchasedBundleBannerDelegateAdapter;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/OrionTipBoardMultiPassBundleBannerTypeFactory;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "bundleBannerDisplay", "Lkotlin/Function0;", "", "purchasedBannerTask", "notPurchasedBannerTask", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "content", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;)V", "", "qualifiesForNotPurchasedBanner", "()Z", "qualifiesForPurchasedBanner", "isBannerDisabled", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/purchased/OrionTipBoardPurchasedBundleBannerDelegateAdapter$Model;", "getPurchasedBundleBannerDelegateAdapterModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/purchased/OrionTipBoardPurchasedBundleBannerDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/OrionTipBoardNotPurchasedBundleBannerDelegateAdapter$Model;", "getNotPurchasedBundleBannerDelegateAdapterModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/OrionTipBoardNotPurchasedBundleBannerDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getBannerModel", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "Lkotlin/jvm/functions/Function0;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardMultiPassBundleBannerTypeFactory {
    public static final int $stable = 8;

    @Nullable
    private final LightningLaneBundleBannerDisplay bundleBannerDisplay;

    @NotNull
    private final OrionTipBoardScreenContent content;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final Function0<Unit> notPurchasedBannerTask;

    @NotNull
    private final Function0<Unit> purchasedBannerTask;

    public OrionTipBoardMultiPassBundleBannerTypeFactory(@NotNull o oVar, @Nullable LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull OrionTipBoardScreenContent orionTipBoardScreenContent) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(function0, "purchasedBannerTask");
        Intrinsics.checkNotNullParameter(function1, "notPurchasedBannerTask");
        Intrinsics.checkNotNullParameter(orionTipBoardScreenContent, "content");
        this.crashHelper = oVar;
        this.bundleBannerDisplay = lightningLaneBundleBannerDisplay;
        this.purchasedBannerTask = function0;
        this.notPurchasedBannerTask = function1;
        this.content = orionTipBoardScreenContent;
    }

    private final OrionTipBoardNotPurchasedBundleBannerDelegateAdapter.Model getNotPurchasedBundleBannerDelegateAdapterModel() {
        LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay = this.bundleBannerDisplay;
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState bannerDisplayState = lightningLaneBundleBannerDisplay != null ? lightningLaneBundleBannerDisplay.getBannerDisplayState() : null;
        Intrinsics.checkNotNull(bannerDisplayState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay");
        DomainBannerNotPurchasedDisplayState bannerNotPurchasedDisplayState = ((LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay) bannerDisplayState).getBannerNotPurchasedDisplayState();
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerData = (OrionTipBoardScreenContent.TipBoardBundleBannerData) this.content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardNotPurchasedBundleBannerStates().get(bannerNotPurchasedDisplayState != null ? bannerNotPurchasedDisplayState.name() : null);
        if (tipBoardBundleBannerData != null) {
            OrionNotPurchasedBundleBannerContentConfiguration orionNotPurchasedBundleBannerContentConfiguration = new OrionNotPurchasedBundleBannerContentConfiguration(tipBoardBundleBannerData.getTitle(), null, 2, null);
            MAAssetType.MAImageAsset assetId = tipBoardBundleBannerData.getAssetId();
            if (assetId == null) {
                assetId = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            }
            return new OrionTipBoardNotPurchasedBundleBannerDelegateAdapter.Model(new OrionNotPurchasedBannerDataConfig(orionNotPurchasedBundleBannerContentConfiguration, assetId, this.notPurchasedBannerTask));
        }
        this.crashHelper.recordHandledException(new IllegalStateException("No valid state for the Bundle banner was found. Banner state [" + bannerNotPurchasedDisplayState + "]. Available keys are: " + this.content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardPurchasedBundleBannerStates() + " and " + this.content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardNotPurchasedBundleBannerStates() + ". Banner keys are: " + this.content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardNotPurchasedBundleBannerStates().keySet() + "."));
        return null;
    }

    private final OrionTipBoardPurchasedBundleBannerDelegateAdapter.Model getPurchasedBundleBannerDelegateAdapterModel() {
        LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay = this.bundleBannerDisplay;
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState bannerDisplayState = lightningLaneBundleBannerDisplay != null ? lightningLaneBundleBannerDisplay.getBannerDisplayState() : null;
        Intrinsics.checkNotNull(bannerDisplayState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay");
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay purchasedBundleBannerDisplay = (LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay) bannerDisplayState;
        LightningLanePurchasedBannerDisplay bannerPurchasedDisplayState = purchasedBundleBannerDisplay.getBannerPurchasedDisplayState();
        LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState bannerPurchasedDisplayState2 = bannerPurchasedDisplayState != null ? bannerPurchasedDisplayState.getBannerPurchasedDisplayState() : null;
        LightningLanePurchasedBannerDisplay bannerPurchasedDisplayState3 = purchasedBundleBannerDisplay.getBannerPurchasedDisplayState();
        String facilityName = bannerPurchasedDisplayState3 != null ? bannerPurchasedDisplayState3.getFacilityName() : null;
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerData = (OrionTipBoardScreenContent.TipBoardBundleBannerData) this.content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardPurchasedBundleBannerStates().get(bannerPurchasedDisplayState2 != null ? bannerPurchasedDisplayState2.name() : null);
        if (tipBoardBundleBannerData != null) {
            boolean z = !(facilityName == null || facilityName.length() == 0);
            TextWithAccessibility title = tipBoardBundleBannerData.getTitle();
            if (facilityName == null) {
                facilityName = "";
            }
            OrionPurchasedBundleBannerContentConfiguration orionPurchasedBundleBannerContentConfiguration = new OrionPurchasedBundleBannerContentConfiguration(z, title, new TextWithAccessibility(facilityName, (String) null, 2, (DefaultConstructorMarker) null), (g3) null, (g3) null, 24, (DefaultConstructorMarker) null);
            MAAssetType.MAImageAsset assetId = tipBoardBundleBannerData.getAssetId();
            if (assetId == null) {
                assetId = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            }
            MAAssetType.MAImageAsset mAImageAsset = assetId;
            MAAssetType.MAImageAsset mAImageAsset2 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue313", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            Function0<Unit> function0 = this.purchasedBannerTask;
            MAAssetType.MAImageAsset backgroundImage = tipBoardBundleBannerData.getBackgroundImage();
            if (backgroundImage == null) {
                backgroundImage = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
            }
            return new OrionTipBoardPurchasedBundleBannerDelegateAdapter.Model(new OrionPurchasedBannerDataConfig(orionPurchasedBundleBannerContentConfiguration, mAImageAsset, backgroundImage, mAImageAsset2, function0));
        }
        this.crashHelper.recordHandledException(new IllegalStateException("No valid state for the Bundle banner was found. Banner state [" + bannerPurchasedDisplayState2 + "]. Available keys are: " + this.content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardPurchasedBundleBannerStates() + " and " + this.content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardNotPurchasedBundleBannerStates() + ". Banner keys are: " + this.content.getTipBoardBundleBannerContent().getMultiPass().getBanner().getTipBoardPurchasedBundleBannerStates().keySet() + "."));
        return null;
    }

    private final boolean isBannerDisabled() {
        return this.bundleBannerDisplay == null;
    }

    private final boolean qualifiesForNotPurchasedBanner() {
        LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay = this.bundleBannerDisplay;
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState bannerDisplayState = lightningLaneBundleBannerDisplay != null ? lightningLaneBundleBannerDisplay.getBannerDisplayState() : null;
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay notPurchasedBundleBannerDisplay = bannerDisplayState instanceof LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay ? (LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.NotPurchasedBundleBannerDisplay) bannerDisplayState : null;
        return (notPurchasedBundleBannerDisplay == null || notPurchasedBundleBannerDisplay.getBannerNotPurchasedDisplayState() == DomainBannerNotPurchasedDisplayState.NOT_AVAILABLE) ? false : true;
    }

    private final boolean qualifiesForPurchasedBanner() {
        LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay = this.bundleBannerDisplay;
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState bannerDisplayState = lightningLaneBundleBannerDisplay != null ? lightningLaneBundleBannerDisplay.getBannerDisplayState() : null;
        LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay purchasedBundleBannerDisplay = bannerDisplayState instanceof LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay ? (LightningLaneBundleBannerDisplay.LightningLaneBundleBannerState.PurchasedBundleBannerDisplay) bannerDisplayState : null;
        if (purchasedBundleBannerDisplay == null) {
            return false;
        }
        LightningLanePurchasedBannerDisplay bannerPurchasedDisplayState = purchasedBundleBannerDisplay.getBannerPurchasedDisplayState();
        return (bannerPurchasedDisplayState != null ? bannerPurchasedDisplayState.getBannerPurchasedDisplayState() : null) != LightningLanePurchasedBannerDisplay.DomainBannerPurchasedDisplayState.NOT_AVAILABLE;
    }

    @Nullable
    public final MADiffUtilAdapterItem getBannerModel() {
        if (isBannerDisabled()) {
            return null;
        }
        if (qualifiesForPurchasedBanner()) {
            return getPurchasedBundleBannerDelegateAdapterModel();
        }
        if (qualifiesForNotPurchasedBanner()) {
            return getNotPurchasedBundleBannerDelegateAdapterModel();
        }
        return null;
    }
}
