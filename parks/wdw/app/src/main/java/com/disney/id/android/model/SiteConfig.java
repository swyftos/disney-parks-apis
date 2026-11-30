package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012&\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0005\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J)\u0010!\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0005\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0011HÆ\u0003J{\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0005\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\tHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R6\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0005\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/disney/id/android/model/SiteConfig;", C4Constants.LogDomain.DEFAULT, "compliance", "Lcom/disney/id/android/model/Compliance;", "legal", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/AgeBand;", "Lcom/disney/id/android/model/Disclosures;", BridgeResult.NEWSLETTERS, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/NewsletterCampaign;", "uiConfig", "Lcom/disney/id/android/model/UIConfig;", "security", "Lcom/disney/id/android/model/Security;", "displayName", "Lcom/disney/id/android/model/DisplayNameConfig;", "<init>", "(Lcom/disney/id/android/model/Compliance;Ljava/util/Map;Ljava/util/Map;Lcom/disney/id/android/model/UIConfig;Lcom/disney/id/android/model/Security;Lcom/disney/id/android/model/DisplayNameConfig;)V", "getCompliance", "()Lcom/disney/id/android/model/Compliance;", "getLegal", "()Ljava/util/Map;", "getNewsletters", "getUiConfig", "()Lcom/disney/id/android/model/UIConfig;", "getSecurity", "()Lcom/disney/id/android/model/Security;", "getDisplayName", "()Lcom/disney/id/android/model/DisplayNameConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SiteConfig {
    public static final int $stable = 8;

    @SerializedName("compliance")
    @Nullable
    private final Compliance compliance;

    @SerializedName("displayName")
    @Nullable
    private final DisplayNameConfig displayName;

    @SerializedName("legal")
    @Nullable
    private final Map<AgeBand, Disclosures> legal;

    @SerializedName(BridgeResult.NEWSLETTERS)
    @Nullable
    private final Map<AgeBand, Map<String, List<NewsletterCampaign>>> newsletters;

    @SerializedName("security")
    @Nullable
    private final Security security;

    @SerializedName("uiConfig")
    @Nullable
    private final UIConfig uiConfig;

    /* JADX WARN: Multi-variable type inference failed */
    public SiteConfig(@Nullable Compliance compliance, @Nullable Map<AgeBand, Disclosures> map, @Nullable Map<AgeBand, ? extends Map<String, ? extends List<NewsletterCampaign>>> map2, @Nullable UIConfig uIConfig, @Nullable Security security, @Nullable DisplayNameConfig displayNameConfig) {
        this.compliance = compliance;
        this.legal = map;
        this.newsletters = map2;
        this.uiConfig = uIConfig;
        this.security = security;
        this.displayName = displayNameConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SiteConfig copy$default(SiteConfig siteConfig, Compliance compliance, Map map, Map map2, UIConfig uIConfig, Security security, DisplayNameConfig displayNameConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            compliance = siteConfig.compliance;
        }
        if ((i & 2) != 0) {
            map = siteConfig.legal;
        }
        if ((i & 4) != 0) {
            map2 = siteConfig.newsletters;
        }
        if ((i & 8) != 0) {
            uIConfig = siteConfig.uiConfig;
        }
        if ((i & 16) != 0) {
            security = siteConfig.security;
        }
        if ((i & 32) != 0) {
            displayNameConfig = siteConfig.displayName;
        }
        Security security2 = security;
        DisplayNameConfig displayNameConfig2 = displayNameConfig;
        return siteConfig.copy(compliance, map, map2, uIConfig, security2, displayNameConfig2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Compliance getCompliance() {
        return this.compliance;
    }

    @Nullable
    public final Map<AgeBand, Disclosures> component2() {
        return this.legal;
    }

    @Nullable
    public final Map<AgeBand, Map<String, List<NewsletterCampaign>>> component3() {
        return this.newsletters;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UIConfig getUiConfig() {
        return this.uiConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Security getSecurity() {
        return this.security;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DisplayNameConfig getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final SiteConfig copy(@Nullable Compliance compliance, @Nullable Map<AgeBand, Disclosures> legal, @Nullable Map<AgeBand, ? extends Map<String, ? extends List<NewsletterCampaign>>> newsletters, @Nullable UIConfig uiConfig, @Nullable Security security, @Nullable DisplayNameConfig displayName) {
        return new SiteConfig(compliance, legal, newsletters, uiConfig, security, displayName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SiteConfig)) {
            return false;
        }
        SiteConfig siteConfig = (SiteConfig) other;
        return Intrinsics.areEqual(this.compliance, siteConfig.compliance) && Intrinsics.areEqual(this.legal, siteConfig.legal) && Intrinsics.areEqual(this.newsletters, siteConfig.newsletters) && Intrinsics.areEqual(this.uiConfig, siteConfig.uiConfig) && Intrinsics.areEqual(this.security, siteConfig.security) && Intrinsics.areEqual(this.displayName, siteConfig.displayName);
    }

    @Nullable
    public final Compliance getCompliance() {
        return this.compliance;
    }

    @Nullable
    public final DisplayNameConfig getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final Map<AgeBand, Disclosures> getLegal() {
        return this.legal;
    }

    @Nullable
    public final Map<AgeBand, Map<String, List<NewsletterCampaign>>> getNewsletters() {
        return this.newsletters;
    }

    @Nullable
    public final Security getSecurity() {
        return this.security;
    }

    @Nullable
    public final UIConfig getUiConfig() {
        return this.uiConfig;
    }

    public int hashCode() {
        Compliance compliance = this.compliance;
        int iHashCode = (compliance == null ? 0 : compliance.hashCode()) * 31;
        Map<AgeBand, Disclosures> map = this.legal;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<AgeBand, Map<String, List<NewsletterCampaign>>> map2 = this.newsletters;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        UIConfig uIConfig = this.uiConfig;
        int iHashCode4 = (iHashCode3 + (uIConfig == null ? 0 : uIConfig.hashCode())) * 31;
        Security security = this.security;
        int iHashCode5 = (iHashCode4 + (security == null ? 0 : security.hashCode())) * 31;
        DisplayNameConfig displayNameConfig = this.displayName;
        return iHashCode5 + (displayNameConfig != null ? displayNameConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SiteConfig(compliance=" + this.compliance + ", legal=" + this.legal + ", newsletters=" + this.newsletters + ", uiConfig=" + this.uiConfig + ", security=" + this.security + ", displayName=" + this.displayName + ")";
    }

    public /* synthetic */ SiteConfig(Compliance compliance, Map map, Map map2, UIConfig uIConfig, Security security, DisplayNameConfig displayNameConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(compliance, map, map2, uIConfig, security, (i & 32) != 0 ? null : displayNameConfig);
    }
}
