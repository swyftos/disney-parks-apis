package com.disney.wdpro.recommender.cms.passes.pre_purchase;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.passes.GeniePassData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData;", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent;", "<init>", "()V", "map", "input", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPrePurchaseBannerContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPrePurchaseBannerContentMapper.kt\ncom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class RecommenderPrePurchaseBannerContentMapper implements ModelMapper<GeniePassData, RecommenderPrePurchaseBannerContent> {
    @Inject
    public RecommenderPrePurchaseBannerContentMapper() {
    }

    @NotNull
    public RecommenderPrePurchaseBannerContent map(@NotNull GeniePassData input) throws RecommenderCMSException {
        TextWithAccessibility textWithAccessibility;
        TextWithAccessibility textWithAccessibility2;
        RecommenderPrePurchaseBannerContent.PrePurchaseBannerCTA prePurchaseBannerCTA;
        RecommenderPrePurchaseBannerContent.PrePurchaseBannerCTA prePurchaseBannerCTA2;
        RecommenderPrePurchaseBannerContent.PrePurchaseBannerCTA prePurchaseBannerCTA3;
        Intrinsics.checkNotNullParameter(input, "input");
        GeniePassData.Module module = input.getModule();
        if (module == null) {
            throw new RecommenderCMSException("Module content for PrePurchaseBanner is null", null, 2, null);
        }
        GeniePassData.DashboardImageData image = module.getImage();
        String src = image != null ? image.getSrc() : null;
        GeniePassData.DashboardImageData image2 = module.getImage();
        String accessibility = image2 != null ? image2.getAccessibility() : null;
        GeniePassData.DashboardImageData backgroundImage = module.getBackgroundImage();
        String src2 = backgroundImage != null ? backgroundImage.getSrc() : null;
        String gradientColor = module.getGradientColor();
        GeniePassData.TextWithAccessibility description = module.getDescription();
        if (description != null) {
            String text = description.getText();
            if (text == null) {
                text = "";
            }
            String accessibility2 = description.getAccessibility();
            if (accessibility2 == null) {
                accessibility2 = "";
            }
            textWithAccessibility = new TextWithAccessibility(text, accessibility2);
        } else {
            textWithAccessibility = null;
        }
        GeniePassData.TextWithAccessibility title = module.getTitle();
        if (title != null) {
            String text2 = title.getText();
            if (text2 == null) {
                text2 = "";
            }
            String accessibility3 = title.getAccessibility();
            if (accessibility3 == null && (accessibility3 = title.getText()) == null) {
                accessibility3 = "";
            }
            textWithAccessibility2 = new TextWithAccessibility(text2, accessibility3);
        } else {
            textWithAccessibility2 = null;
        }
        String textColor = module.getTextColor();
        String moduleAccessibility = module.getModuleAccessibility();
        String orderingId = module.getOrderingId();
        GeniePassData.DashboardCTAData primaryCta = module.getPrimaryCta();
        if (primaryCta != null) {
            GeniePassData.DashboardCTAData.CTAColors defaultColors = primaryCta.getDefaultColors();
            String title2 = primaryCta.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String deepLink = primaryCta.getDeepLink();
            prePurchaseBannerCTA = new RecommenderPrePurchaseBannerContent.PrePurchaseBannerCTA(title2, deepLink == null ? "" : deepLink, null, defaultColors != null ? defaultColors.getBackgroundColor() : null, defaultColors != null ? defaultColors.getBorderColor() : null, defaultColors != null ? defaultColors.getTextColor() : null, 4, null);
        } else {
            prePurchaseBannerCTA = null;
        }
        GeniePassData.DashboardCTAData secondaryCta = module.getSecondaryCta();
        if (secondaryCta != null) {
            GeniePassData.DashboardCTAData.CTAColors defaultColors2 = secondaryCta.getDefaultColors();
            String title3 = secondaryCta.getTitle();
            if (title3 == null) {
                title3 = "";
            }
            String deepLink2 = secondaryCta.getDeepLink();
            prePurchaseBannerCTA2 = new RecommenderPrePurchaseBannerContent.PrePurchaseBannerCTA(title3, deepLink2 == null ? "" : deepLink2, null, defaultColors2 != null ? defaultColors2.getBackgroundColor() : null, defaultColors2 != null ? defaultColors2.getBorderColor() : null, defaultColors2 != null ? defaultColors2.getTextColor() : null, 4, null);
        } else {
            prePurchaseBannerCTA2 = null;
        }
        GeniePassData.DashboardCTAData primaryCta2 = module.getPrimaryCta();
        if (primaryCta2 != null) {
            GeniePassData.DashboardCTAData.CTAColors defaultColors3 = primaryCta2.getDefaultColors();
            String title4 = primaryCta2.getTitle();
            if (title4 == null) {
                title4 = "";
            }
            String deepLink3 = primaryCta2.getDeepLink();
            prePurchaseBannerCTA3 = new RecommenderPrePurchaseBannerContent.PrePurchaseBannerCTA(title4, deepLink3 == null ? "" : deepLink3, null, defaultColors3 != null ? defaultColors3.getBackgroundColor() : null, defaultColors3 != null ? defaultColors3.getBorderColor() : null, defaultColors3 != null ? defaultColors3.getTextColor() : null, 4, null);
        } else {
            prePurchaseBannerCTA3 = null;
        }
        return new RecommenderPrePurchaseBannerContent(src, accessibility, src2, gradientColor, textWithAccessibility, moduleAccessibility, textWithAccessibility2, textColor, orderingId, prePurchaseBannerCTA, prePurchaseBannerCTA2, prePurchaseBannerCTA3, module.getMaxAppVersion(), module.getMinAppVersion());
    }
}
