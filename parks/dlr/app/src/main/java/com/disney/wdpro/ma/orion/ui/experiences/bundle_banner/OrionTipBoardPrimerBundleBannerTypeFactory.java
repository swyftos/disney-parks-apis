package com.disney.wdpro.ma.orion.ui.experiences.bundle_banner;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionHasPremiumBundleContentConfiguration;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionHasPremiumBundleDataConfig;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.PremierPassBanner;
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.premium.OrionTipBoardHasPremiumBundleBannerDelegateAdapter;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/OrionTipBoardPrimerBundleBannerTypeFactory;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "premierBundleBannerDisplay", "Lkotlin/Function0;", "", "premiumBundleBannerTask", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "content", "", "isBothBannerDisplayed", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Z)V", "qualifiesForPremiumBundleBanner", "()Z", "isBannerDisabled", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$Model;", "getHasPremiumBundleBannerDelegateAdapterModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getBannerModel", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "Lkotlin/jvm/functions/Function0;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "Z", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardPrimerBundleBannerTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final OrionTipBoardScreenContent content;

    @NotNull
    private final o crashHelper;
    private final boolean isBothBannerDisplayed;

    @Nullable
    private final PremierPassBanner premierBundleBannerDisplay;

    @NotNull
    private final Function0<Unit> premiumBundleBannerTask;

    public OrionTipBoardPrimerBundleBannerTypeFactory(@NotNull o oVar, @Nullable PremierPassBanner premierPassBanner, @NotNull Function0<Unit> function0, @NotNull OrionTipBoardScreenContent orionTipBoardScreenContent, boolean z) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(function0, "premiumBundleBannerTask");
        Intrinsics.checkNotNullParameter(orionTipBoardScreenContent, "content");
        this.crashHelper = oVar;
        this.premierBundleBannerDisplay = premierPassBanner;
        this.premiumBundleBannerTask = function0;
        this.content = orionTipBoardScreenContent;
        this.isBothBannerDisplayed = z;
    }

    private final OrionTipBoardHasPremiumBundleBannerDelegateAdapter.Model getHasPremiumBundleBannerDelegateAdapterModel() {
        TextWithAccessibility textWithAccessibility;
        MAAssetType placeHolder;
        MAAssetType placeHolder2;
        OrionTipBoardScreenContent.TipBoardBundleBannerData banner = this.content.getTipBoardBundleBannerContent().getPremier().getBanner();
        if (banner == null || (textWithAccessibility = banner.getTitle()) == null) {
            textWithAccessibility = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
        }
        OrionHasPremiumBundleContentConfiguration orionHasPremiumBundleContentConfiguration = new OrionHasPremiumBundleContentConfiguration(textWithAccessibility, (g3) null, 2, (DefaultConstructorMarker) null);
        if (banner == null || (placeHolder = banner.getAssetId()) == null) {
            placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue313", 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        Function0<Unit> function0 = this.premiumBundleBannerTask;
        if (banner == null || (placeHolder2 = banner.getBackgroundImage()) == null) {
            placeHolder2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        return new OrionTipBoardHasPremiumBundleBannerDelegateAdapter.Model(new OrionHasPremiumBundleDataConfig(orionHasPremiumBundleContentConfiguration, placeHolder, mAImageAsset, this.content.getTipBoardBundleBannerContent().getPremier().getShowPassBenefitsAccessibility(), function0, placeHolder2, this.isBothBannerDisplayed));
    }

    private final boolean isBannerDisabled() {
        return this.premierBundleBannerDisplay == null;
    }

    private final boolean qualifiesForPremiumBundleBanner() {
        return this.premierBundleBannerDisplay != null;
    }

    @Nullable
    public final MADiffUtilAdapterItem getBannerModel() {
        if (!isBannerDisabled() && qualifiesForPremiumBundleBanner()) {
            return getHasPremiumBundleBannerDelegateAdapterModel();
        }
        return null;
    }

    public /* synthetic */ OrionTipBoardPrimerBundleBannerTypeFactory(o oVar, PremierPassBanner premierPassBanner, Function0 function0, OrionTipBoardScreenContent orionTipBoardScreenContent, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, premierPassBanner, (i & 4) != 0 ? new Function0() { // from class: f10.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, orionTipBoardScreenContent, z);
    }
}
