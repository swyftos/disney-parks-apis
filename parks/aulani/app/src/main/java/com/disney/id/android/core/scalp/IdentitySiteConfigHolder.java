package com.disney.id.android.core.scalp;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.model.AgeBand;
import com.disney.id.android.model.Compliance;
import com.disney.id.android.model.Disclosures;
import com.disney.id.android.model.LegalDisclosure;
import com.disney.id.android.model.NewsletterCampaign;
import com.disney.id.android.model.SiteConfig;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteConfigHolder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J \u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0006H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/core/scalp/IdentitySiteConfigHolder;", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "<init>", "()V", "rawConfig", "Ljava/util/concurrent/atomic/AtomicReference;", "", "siteConfig", "Lcom/disney/id/android/model/SiteConfig;", "getRawSiteConfig", "setRawSiteConfig", "", "rawSiteConfig", "getSiteConfig", "getLegalDisclosures", "", "Lcom/disney/id/android/model/LegalDisclosure;", "ageBand", "Lcom/disney/id/android/model/AgeBand;", "getNewslettersByCampaignId", "Lcom/disney/id/android/model/NewsletterCampaign;", "campaignId", "getDetectedCountry", "hasPromotionId", "", "promotionID", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentitySiteConfigHolder implements SiteConfigHolder {
    public static final String COUNTRY = "country";
    private AtomicReference<String> rawConfig = new AtomicReference<>(null);
    private AtomicReference<SiteConfig> siteConfig = new AtomicReference<>(null);
    public static final int $stable = 8;

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    public String getRawSiteConfig() {
        return this.rawConfig.get();
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    public void setRawSiteConfig(String rawSiteConfig) {
        String str = rawSiteConfig;
        if (str != null && str.length() != 0) {
            this.rawConfig.set(rawSiteConfig);
            AtomicReference<SiteConfig> atomicReference = this.siteConfig;
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            atomicReference.set((SiteConfig) (!(gsonCreateStandardGson$default instanceof Gson) ? gsonCreateStandardGson$default.fromJson(rawSiteConfig, SiteConfig.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, rawSiteConfig, SiteConfig.class)));
            return;
        }
        this.rawConfig.set(null);
        this.siteConfig.set(null);
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    public SiteConfig getSiteConfig() {
        return this.siteConfig.get();
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    public List<LegalDisclosure> getLegalDisclosures(AgeBand ageBand) {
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
    public List<NewsletterCampaign> getNewslettersByCampaignId(String campaignId, AgeBand ageBand) {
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

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    public String getDetectedCountry() {
        Object obj;
        Compliance compliance;
        Map<AgeBand, Map<String, Object>> ageBands;
        SiteConfig siteConfig = this.siteConfig.get();
        if (siteConfig == null || (compliance = siteConfig.getCompliance()) == null || (ageBands = compliance.getAgeBands()) == null) {
            obj = null;
        } else {
            AgeBand defaultAgeBand = siteConfig.getCompliance().getDefaultAgeBand();
            if (defaultAgeBand == null) {
                defaultAgeBand = AgeBand.ADULT;
            }
            Map<String, Object> map = ageBands.get(defaultAgeBand);
            if (map != null) {
                obj = map.get(COUNTRY);
            } else {
                obj = null;
            }
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.disney.id.android.core.scalp.SiteConfigHolder
    public boolean hasPromotionId(AgeBand ageBand, String promotionID) {
        Map<AgeBand, Map<String, List<NewsletterCampaign>>> newsletters;
        Map<String, List<NewsletterCampaign>> map;
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        Intrinsics.checkNotNullParameter(promotionID, "promotionID");
        SiteConfig siteConfig = this.siteConfig.get();
        List<NewsletterCampaign> list = (siteConfig == null || (newsletters = siteConfig.getNewsletters()) == null || (map = newsletters.get(ageBand)) == null) ? null : map.get(promotionID);
        return !(list == null || list.isEmpty());
    }
}
