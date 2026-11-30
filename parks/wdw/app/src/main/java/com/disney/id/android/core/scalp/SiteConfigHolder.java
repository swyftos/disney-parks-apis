package com.disney.id.android.core.scalp;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.model.AgeBand;
import com.disney.id.android.model.LegalDisclosure;
import com.disney.id.android.model.NewsletterCampaign;
import com.disney.id.android.model.SiteConfig;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH&J \u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000fH&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/scalp/SiteConfigHolder;", C4Constants.LogDomain.DEFAULT, "setSiteConfig", C4Constants.LogDomain.DEFAULT, "siteConfig", "Lcom/disney/id/android/model/SiteConfig;", "getSiteConfig", "getLegalDisclosures", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/LegalDisclosure;", "ageBand", "Lcom/disney/id/android/model/AgeBand;", "getNewslettersByCampaignId", "Lcom/disney/id/android/model/NewsletterCampaign;", "campaignId", C4Constants.LogDomain.DEFAULT, "getDetectedCountry", "hasPromotionId", C4Constants.LogDomain.DEFAULT, "promotionID", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface SiteConfigHolder {
    @Nullable
    String getDetectedCountry();

    @Nullable
    List<LegalDisclosure> getLegalDisclosures(@NotNull AgeBand ageBand);

    @Nullable
    List<NewsletterCampaign> getNewslettersByCampaignId(@NotNull String campaignId, @NotNull AgeBand ageBand);

    @Nullable
    SiteConfig getSiteConfig();

    boolean hasPromotionId(@NotNull AgeBand ageBand, @NotNull String promotionID);

    void setSiteConfig(@Nullable SiteConfig siteConfig);
}
