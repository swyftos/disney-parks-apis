package com.disney.id.android.model;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.bridge.BridgeResult;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012&\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0005\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J)\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0005\u0018\u00010\u0005HÆ\u0003JW\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0005\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R1\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0005\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/model/SiteConfig;", "", "compliance", "Lcom/disney/id/android/model/Compliance;", "legal", "", "Lcom/disney/id/android/model/AgeBand;", "Lcom/disney/id/android/model/Disclosures;", BridgeResult.NEWSLETTERS, "", "", "Lcom/disney/id/android/model/NewsletterCampaign;", "<init>", "(Lcom/disney/id/android/model/Compliance;Ljava/util/Map;Ljava/util/Map;)V", "getCompliance", "()Lcom/disney/id/android/model/Compliance;", "getLegal", "()Ljava/util/Map;", "getNewsletters", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class SiteConfig {
    public static final int $stable = 8;
    private final Compliance compliance;
    private final Map<AgeBand, Disclosures> legal;
    private final Map<AgeBand, Map<String, List<NewsletterCampaign>>> newsletters;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SiteConfig copy$default(SiteConfig siteConfig, Compliance compliance, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            compliance = siteConfig.compliance;
        }
        if ((i & 2) != 0) {
            map = siteConfig.legal;
        }
        if ((i & 4) != 0) {
            map2 = siteConfig.newsletters;
        }
        return siteConfig.copy(compliance, map, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Compliance getCompliance() {
        return this.compliance;
    }

    public final Map<AgeBand, Disclosures> component2() {
        return this.legal;
    }

    public final Map<AgeBand, Map<String, List<NewsletterCampaign>>> component3() {
        return this.newsletters;
    }

    public final SiteConfig copy(Compliance compliance, Map<AgeBand, Disclosures> legal, Map<AgeBand, ? extends Map<String, ? extends List<NewsletterCampaign>>> newsletters) {
        return new SiteConfig(compliance, legal, newsletters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SiteConfig)) {
            return false;
        }
        SiteConfig siteConfig = (SiteConfig) other;
        return Intrinsics.areEqual(this.compliance, siteConfig.compliance) && Intrinsics.areEqual(this.legal, siteConfig.legal) && Intrinsics.areEqual(this.newsletters, siteConfig.newsletters);
    }

    public int hashCode() {
        Compliance compliance = this.compliance;
        int iHashCode = (compliance == null ? 0 : compliance.hashCode()) * 31;
        Map<AgeBand, Disclosures> map = this.legal;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<AgeBand, Map<String, List<NewsletterCampaign>>> map2 = this.newsletters;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "SiteConfig(compliance=" + this.compliance + ", legal=" + this.legal + ", newsletters=" + this.newsletters + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SiteConfig(Compliance compliance, Map<AgeBand, Disclosures> map, Map<AgeBand, ? extends Map<String, ? extends List<NewsletterCampaign>>> map2) {
        this.compliance = compliance;
        this.legal = map;
        this.newsletters = map2;
    }

    public final Compliance getCompliance() {
        return this.compliance;
    }

    public final Map<AgeBand, Disclosures> getLegal() {
        return this.legal;
    }

    public final Map<AgeBand, Map<String, List<NewsletterCampaign>>> getNewsletters() {
        return this.newsletters;
    }
}
