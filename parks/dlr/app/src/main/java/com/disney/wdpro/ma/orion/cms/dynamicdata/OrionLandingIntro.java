package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00019B\u0085\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010#\u001a\u00020$H\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009f\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015¨\u0006:"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "contentVersion", "", "pageTitle", "pageTitleAccessibility", "heroImg", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "bulletItems", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "disclaimer", "disclaimerAccessibility", "helpLink", "helpLinkAccessibility", "helpLinkUri", "continueCTA", "continueCTAAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContentVersion", "()Ljava/lang/String;", "getPageTitle", "getPageTitleAccessibility", "getHeroImg", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "getBulletItems", "()Ljava/util/List;", "getDisclaimer", "getDisclaimerAccessibility", "getHelpLink", "getHelpLinkAccessibility", "getHelpLinkUri", "getContinueCTA", "getContinueCTAAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "HeroImage", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionLandingIntro implements MagicAccessDocumentValidation {

    @Nullable
    private final List<OrionCmsTextWithIcon> bulletItems;

    @Nullable
    private final String contentVersion;

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final String disclaimer;

    @Nullable
    private final String disclaimerAccessibility;

    @Nullable
    private final String helpLink;

    @Nullable
    private final String helpLinkAccessibility;

    @Nullable
    private final String helpLinkUri;

    @Nullable
    private final HeroImage heroImg;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "", "assetId", "", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HeroImage {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String assetId;

        public HeroImage(@Nullable String str, @Nullable String str2) {
            this.assetId = str;
            this.accessibility = str2;
        }

        public static /* synthetic */ HeroImage copy$default(HeroImage heroImage, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = heroImage.assetId;
            }
            if ((i & 2) != 0) {
                str2 = heroImage.accessibility;
            }
            return heroImage.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final HeroImage copy(@Nullable String assetId, @Nullable String accessibility) {
            return new HeroImage(assetId, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeroImage)) {
                return false;
            }
            HeroImage heroImage = (HeroImage) other;
            return Intrinsics.areEqual(this.assetId, heroImage.assetId) && Intrinsics.areEqual(this.accessibility, heroImage.accessibility);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HeroImage(assetId=" + this.assetId + ", accessibility=" + this.accessibility + ")";
        }
    }

    public OrionLandingIntro(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable HeroImage heroImage, @Nullable List<OrionCmsTextWithIcon> list, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this.contentVersion = str;
        this.pageTitle = str2;
        this.pageTitleAccessibility = str3;
        this.heroImg = heroImage;
        this.bulletItems = list;
        this.disclaimer = str4;
        this.disclaimerAccessibility = str5;
        this.helpLink = str6;
        this.helpLinkAccessibility = str7;
        this.helpLinkUri = str8;
        this.continueCTA = str9;
        this.continueCTAAccessibility = str10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionLandingIntro copy$default(OrionLandingIntro orionLandingIntro, String str, String str2, String str3, HeroImage heroImage, List list, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionLandingIntro.contentVersion;
        }
        if ((i & 2) != 0) {
            str2 = orionLandingIntro.pageTitle;
        }
        if ((i & 4) != 0) {
            str3 = orionLandingIntro.pageTitleAccessibility;
        }
        if ((i & 8) != 0) {
            heroImage = orionLandingIntro.heroImg;
        }
        if ((i & 16) != 0) {
            list = orionLandingIntro.bulletItems;
        }
        if ((i & 32) != 0) {
            str4 = orionLandingIntro.disclaimer;
        }
        if ((i & 64) != 0) {
            str5 = orionLandingIntro.disclaimerAccessibility;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str6 = orionLandingIntro.helpLink;
        }
        if ((i & 256) != 0) {
            str7 = orionLandingIntro.helpLinkAccessibility;
        }
        if ((i & 512) != 0) {
            str8 = orionLandingIntro.helpLinkUri;
        }
        if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
            str9 = orionLandingIntro.continueCTA;
        }
        if ((i & 2048) != 0) {
            str10 = orionLandingIntro.continueCTAAccessibility;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        List list2 = list;
        String str17 = str4;
        return orionLandingIntro.copy(str, str2, str3, heroImage, list2, str17, str15, str16, str13, str14, str11, str12);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getHelpLinkUri() {
        return this.helpLinkUri;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HeroImage getHeroImg() {
        return this.heroImg;
    }

    @Nullable
    public final List<OrionCmsTextWithIcon> component5() {
        return this.bulletItems;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisclaimerAccessibility() {
        return this.disclaimerAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHelpLink() {
        return this.helpLink;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getHelpLinkAccessibility() {
        return this.helpLinkAccessibility;
    }

    @NotNull
    public final OrionLandingIntro copy(@Nullable String contentVersion, @Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable HeroImage heroImg, @Nullable List<OrionCmsTextWithIcon> bulletItems, @Nullable String disclaimer, @Nullable String disclaimerAccessibility, @Nullable String helpLink, @Nullable String helpLinkAccessibility, @Nullable String helpLinkUri, @Nullable String continueCTA, @Nullable String continueCTAAccessibility) {
        return new OrionLandingIntro(contentVersion, pageTitle, pageTitleAccessibility, heroImg, bulletItems, disclaimer, disclaimerAccessibility, helpLink, helpLinkAccessibility, helpLinkUri, continueCTA, continueCTAAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionLandingIntro)) {
            return false;
        }
        OrionLandingIntro orionLandingIntro = (OrionLandingIntro) other;
        return Intrinsics.areEqual(this.contentVersion, orionLandingIntro.contentVersion) && Intrinsics.areEqual(this.pageTitle, orionLandingIntro.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, orionLandingIntro.pageTitleAccessibility) && Intrinsics.areEqual(this.heroImg, orionLandingIntro.heroImg) && Intrinsics.areEqual(this.bulletItems, orionLandingIntro.bulletItems) && Intrinsics.areEqual(this.disclaimer, orionLandingIntro.disclaimer) && Intrinsics.areEqual(this.disclaimerAccessibility, orionLandingIntro.disclaimerAccessibility) && Intrinsics.areEqual(this.helpLink, orionLandingIntro.helpLink) && Intrinsics.areEqual(this.helpLinkAccessibility, orionLandingIntro.helpLinkAccessibility) && Intrinsics.areEqual(this.helpLinkUri, orionLandingIntro.helpLinkUri) && Intrinsics.areEqual(this.continueCTA, orionLandingIntro.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, orionLandingIntro.continueCTAAccessibility);
    }

    @Nullable
    public final List<OrionCmsTextWithIcon> getBulletItems() {
        return this.bulletItems;
    }

    @Nullable
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @Nullable
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    public final String getDisclaimerAccessibility() {
        return this.disclaimerAccessibility;
    }

    @Nullable
    public final String getHelpLink() {
        return this.helpLink;
    }

    @Nullable
    public final String getHelpLinkAccessibility() {
        return this.helpLinkAccessibility;
    }

    @Nullable
    public final String getHelpLinkUri() {
        return this.helpLinkUri;
    }

    @Nullable
    public final HeroImage getHeroImg() {
        return this.heroImg;
    }

    @Nullable
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    public int hashCode() {
        String str = this.contentVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageTitleAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        HeroImage heroImage = this.heroImg;
        int iHashCode4 = (iHashCode3 + (heroImage == null ? 0 : heroImage.hashCode())) * 31;
        List<OrionCmsTextWithIcon> list = this.bulletItems;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.disclaimer;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.disclaimerAccessibility;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.helpLink;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.helpLinkAccessibility;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.helpLinkUri;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.continueCTA;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.continueCTAAccessibility;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.disclaimer;
        MagicAccessDocumentValidation.ValidationResult.Successful failed = (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("disclaimer") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
        String str2 = this.helpLink;
        MagicAccessDocumentValidation.ValidationResult.Successful failed2 = (str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("helpLink") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
        String str3 = this.helpLinkUri;
        return failed.plus((str3 == null || str3.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("helpLinkUri") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE).plus(failed2);
    }

    @NotNull
    public String toString() {
        return "OrionLandingIntro(contentVersion=" + this.contentVersion + ", pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", heroImg=" + this.heroImg + ", bulletItems=" + this.bulletItems + ", disclaimer=" + this.disclaimer + ", disclaimerAccessibility=" + this.disclaimerAccessibility + ", helpLink=" + this.helpLink + ", helpLinkAccessibility=" + this.helpLinkAccessibility + ", helpLinkUri=" + this.helpLinkUri + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ")";
    }
}
