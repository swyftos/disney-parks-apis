package com.disney.id.android.core.scalp;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.model.AgeBand;
import com.disney.id.android.model.AgeBandDetail;
import com.disney.id.android.model.Compliance;
import com.disney.id.android.model.Disclosures;
import com.disney.id.android.model.LegalDisclosure;
import com.disney.id.android.model.NewsletterCampaign;
import com.disney.id.android.model.SiteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J \u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/core/scalp/IdentitySiteConfigHolder;", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "<init>", "()V", "siteConfig", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/model/SiteConfig;", "setSiteConfig", C4Constants.LogDomain.DEFAULT, "getSiteConfig", "getLegalDisclosures", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/LegalDisclosure;", "ageBand", "Lcom/disney/id/android/model/AgeBand;", "getNewslettersByCampaignId", "Lcom/disney/id/android/model/NewsletterCampaign;", "campaignId", C4Constants.LogDomain.DEFAULT, "getDetectedCountry", "hasPromotionId", C4Constants.LogDomain.DEFAULT, "promotionID", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSiteConfigHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SiteConfigHolder.kt\ncom/disney/id/android/core/scalp/IdentitySiteConfigHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1374#2:86\n1460#2,5:87\n*S KotlinDebug\n*F\n+ 1 SiteConfigHolder.kt\ncom/disney/id/android/core/scalp/IdentitySiteConfigHolder\n*L\n71#1:86\n71#1:87,5\n*E\n"})
public final class IdentitySiteConfigHolder implements SiteConfigHolder {
    public static final int $stable = 8;

    @NotNull
    private AtomicReference<SiteConfig> siteConfig = new AtomicReference<>(null);

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    @Nullable
    public String getDetectedCountry() {
        Compliance compliance;
        Map<AgeBand, AgeBandDetail> ageBands;
        SiteConfig siteConfig = this.siteConfig.get();
        if (siteConfig == null || (compliance = siteConfig.getCompliance()) == null || (ageBands = compliance.getAgeBands()) == null) {
            return null;
        }
        AgeBand defaultAgeBand = siteConfig.getCompliance().getDefaultAgeBand();
        if (defaultAgeBand == null) {
            defaultAgeBand = AgeBand.ADULT;
        }
        AgeBandDetail ageBandDetail = ageBands.get(defaultAgeBand);
        if (ageBandDetail != null) {
            return ageBandDetail.getCountry();
        }
        return null;
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    @Nullable
    public List<LegalDisclosure> getLegalDisclosures(@NotNull AgeBand ageBand) {
        Map<AgeBand, Disclosures> legal;
        Disclosures disclosures;
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        SiteConfig siteConfig = this.siteConfig.get();
        if (siteConfig == null || (legal = siteConfig.getLegal()) == null || (disclosures = legal.get(ageBand)) == null) {
            return null;
        }
        return disclosures.getDisclosures();
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    @Nullable
    public List<NewsletterCampaign> getNewslettersByCampaignId(@NotNull String campaignId, @NotNull AgeBand ageBand) {
        Map<AgeBand, Map<String, List<NewsletterCampaign>>> newsletters;
        Map<String, List<NewsletterCampaign>> map;
        List<NewsletterCampaign> list;
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        SiteConfig siteConfig = this.siteConfig.get();
        if (siteConfig == null || (newsletters = siteConfig.getNewsletters()) == null || (map = newsletters.get(ageBand)) == null || (list = map.get(campaignId)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<NewsletterCampaign> lists = ((NewsletterCampaign) it.next()).getLists();
            if (lists == null) {
                lists = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, lists);
        }
        return arrayList;
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    @Nullable
    public SiteConfig getSiteConfig() {
        return this.siteConfig.get();
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    public boolean hasPromotionId(@NotNull AgeBand ageBand, @NotNull String promotionID) {
        Map<AgeBand, Map<String, List<NewsletterCampaign>>> newsletters;
        Map<String, List<NewsletterCampaign>> map;
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        Intrinsics.checkNotNullParameter(promotionID, "promotionID");
        SiteConfig siteConfig = this.siteConfig.get();
        List<NewsletterCampaign> list = (siteConfig == null || (newsletters = siteConfig.getNewsletters()) == null || (map = newsletters.get(ageBand)) == null) ? null : map.get(promotionID);
        return !(list == null || list.isEmpty());
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    public void setSiteConfig(@Nullable SiteConfig siteConfig) {
        this.siteConfig.set(siteConfig);
    }
}
