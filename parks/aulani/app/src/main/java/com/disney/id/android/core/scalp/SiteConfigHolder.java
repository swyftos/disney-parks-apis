package com.disney.id.android.core.scalp;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.model.AgeBand;
import com.disney.id.android.model.LegalDisclosure;
import com.disney.id.android.model.NewsletterCampaign;
import com.disney.id.android.model.SiteConfig;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SiteConfigHolder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rH&J \u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "", "getRawSiteConfig", "", "setRawSiteConfig", "", "rawSiteConfig", "getSiteConfig", "Lcom/disney/id/android/model/SiteConfig;", "getLegalDisclosures", "", "Lcom/disney/id/android/model/LegalDisclosure;", "ageBand", "Lcom/disney/id/android/model/AgeBand;", "getNewslettersByCampaignId", "Lcom/disney/id/android/model/NewsletterCampaign;", "campaignId", "getDetectedCountry", "hasPromotionId", "", "promotionID", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface SiteConfigHolder {
    String getDetectedCountry();

    List<LegalDisclosure> getLegalDisclosures(AgeBand ageBand);

    List<NewsletterCampaign> getNewslettersByCampaignId(String campaignId, AgeBand ageBand);

    String getRawSiteConfig();

    SiteConfig getSiteConfig();

    boolean hasPromotionId(AgeBand ageBand, String promotionID);

    void setRawSiteConfig(String rawSiteConfig);
}
