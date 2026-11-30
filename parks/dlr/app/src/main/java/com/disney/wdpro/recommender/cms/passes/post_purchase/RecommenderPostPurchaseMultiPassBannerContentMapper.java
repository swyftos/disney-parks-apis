package com.disney.wdpro.recommender.cms.passes.post_purchase;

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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseMultiPassBannerContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData;", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;", "<init>", "()V", "map", "input", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPostPurchaseMultiPassBannerContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPostPurchaseMultiPassBannerContentMapper.kt\ncom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseMultiPassBannerContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class RecommenderPostPurchaseMultiPassBannerContentMapper implements ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent> {
    @Inject
    public RecommenderPostPurchaseMultiPassBannerContentMapper() {
    }

    @NotNull
    public RecommenderPostPurchaseBannerContent map(@NotNull GeniePassData input) throws RecommenderCMSException {
        String str;
        TextWithAccessibility textWithAccessibility;
        TextWithAccessibility textWithAccessibility2;
        TextWithAccessibility textWithAccessibility3;
        RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA postPurchaseBannerCTA;
        RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA postPurchaseBannerCTA2;
        RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA postPurchaseBannerCTA3;
        Intrinsics.checkNotNullParameter(input, "input");
        GeniePassData.Module module = input.getModule();
        if (module == null) {
            throw new RecommenderCMSException("Module content for PostPurchaseBanner is null", null, 2, null);
        }
        GeniePassData.DashboardImageData image = module.getImage();
        if (image == null || (url = image.getSrc()) == null) {
            GeniePassData.DashboardImageData image2 = module.getImage();
            if (image2 != null) {
                String url = image2.getUrl();
                str = url;
            } else {
                str = null;
            }
        } else {
            str = url;
        }
        GeniePassData.DashboardImageData backgroundImage = module.getBackgroundImage();
        String src = backgroundImage != null ? backgroundImage.getSrc() : null;
        GeniePassData.DashboardImageData image3 = module.getImage();
        String accessibility = image3 != null ? image3.getAccessibility() : null;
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
        GeniePassData.TextWithAccessibility subtitle = module.getSubtitle();
        if (subtitle != null) {
            String text3 = subtitle.getText();
            if (text3 == null) {
                text3 = "";
            }
            String accessibility4 = subtitle.getAccessibility();
            if (accessibility4 == null && (accessibility4 = subtitle.getText()) == null) {
                accessibility4 = "";
            }
            textWithAccessibility3 = new TextWithAccessibility(text3, accessibility4);
        } else {
            textWithAccessibility3 = null;
        }
        String orderingId = module.getOrderingId();
        GeniePassData.DashboardCTAData primaryCta = module.getPrimaryCta();
        if (primaryCta != null) {
            GeniePassData.DashboardCTAData.CTAColors defaultColors = primaryCta.getDefaultColors();
            String title2 = primaryCta.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String deepLink = primaryCta.getDeepLink();
            postPurchaseBannerCTA = new RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA(title2, deepLink == null ? "" : deepLink, null, defaultColors != null ? defaultColors.getBackgroundColor() : null, defaultColors != null ? defaultColors.getBorderColor() : null, defaultColors != null ? defaultColors.getTextColor() : null, 4, null);
        } else {
            postPurchaseBannerCTA = null;
        }
        GeniePassData.DashboardCTAData secondaryCta = module.getSecondaryCta();
        if (secondaryCta != null) {
            GeniePassData.DashboardCTAData.CTAColors defaultColors2 = secondaryCta.getDefaultColors();
            String title3 = secondaryCta.getTitle();
            if (title3 == null) {
                title3 = "";
            }
            String deepLink2 = secondaryCta.getDeepLink();
            postPurchaseBannerCTA2 = new RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA(title3, deepLink2 == null ? "" : deepLink2, null, defaultColors2 != null ? defaultColors2.getBackgroundColor() : null, defaultColors2 != null ? defaultColors2.getBorderColor() : null, defaultColors2 != null ? defaultColors2.getTextColor() : null, 4, null);
        } else {
            postPurchaseBannerCTA2 = null;
        }
        GeniePassData.DashboardCTAData primaryCta2 = module.getPrimaryCta();
        if (primaryCta2 != null) {
            GeniePassData.DashboardCTAData.CTAColors defaultColors3 = primaryCta2.getDefaultColors();
            String title4 = primaryCta2.getTitle();
            if (title4 == null) {
                title4 = "";
            }
            String deepLink3 = primaryCta2.getDeepLink();
            postPurchaseBannerCTA3 = new RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA(title4, deepLink3 == null ? "" : deepLink3, null, defaultColors3 != null ? defaultColors3.getBackgroundColor() : null, defaultColors3 != null ? defaultColors3.getBorderColor() : null, defaultColors3 != null ? defaultColors3.getTextColor() : null, 4, null);
        } else {
            postPurchaseBannerCTA3 = null;
        }
        return new RecommenderPostPurchaseBannerContent(str, src, accessibility, gradientColor, textWithAccessibility, textWithAccessibility2, textColor, textWithAccessibility3, orderingId, postPurchaseBannerCTA, postPurchaseBannerCTA2, postPurchaseBannerCTA3, module.getMaxAppVersion(), module.getMinAppVersion());
    }
}
