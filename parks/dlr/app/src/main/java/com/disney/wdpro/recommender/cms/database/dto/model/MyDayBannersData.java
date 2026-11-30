package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderCTAData;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderIconData;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderImageData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\r\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData;", "", "<init>", "()V", "multiPass", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$MultiPass;", "getMultiPass", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$MultiPass;", "cta", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTAData;", "getCta", "()Ljava/util/Map;", "premier", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPass;", "getPremier", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPass;", "MultiPass", "PremierPass", "LLBundleBannerDetailsData", "PremierPassBannerDetailsData", "BackgroundPremierPass", "PremierPassCTA", "PremierPassCTADetails", "Heading", "CTAData", "CTADetailsData", "IconData", "TextWithAccessibility", "CtaWithAccessibility", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class MyDayBannersData {

    @NotNull
    private final Map<String, CTAData> cta = MapsKt.emptyMap();

    @Nullable
    private final MultiPass multiPass;

    @Nullable
    private final PremierPass premier;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$BackgroundPremierPass;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BackgroundPremierPass {

        @Nullable
        private final String url;

        /* JADX WARN: Illegal instructions before constructor call */
        public BackgroundPremierPass() {
            String str = null;
            this(str, 1, str);
        }

        public static /* synthetic */ BackgroundPremierPass copy$default(BackgroundPremierPass backgroundPremierPass, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = backgroundPremierPass.url;
            }
            return backgroundPremierPass.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final BackgroundPremierPass copy(@Nullable String url) {
            return new BackgroundPremierPass(url);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BackgroundPremierPass) && Intrinsics.areEqual(this.url, ((BackgroundPremierPass) other).url);
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.url;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackgroundPremierPass(url=" + this.url + ")";
        }

        public BackgroundPremierPass(@Nullable String str) {
            this.url = str;
        }

        public /* synthetic */ BackgroundPremierPass(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTAData;", "", "cta", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTADetailsData;", "icon", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$IconData;", "title", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTADetailsData;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$IconData;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;)V", "getCta", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTADetailsData;", "getIcon", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$IconData;", "getTitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CTAData {

        @Nullable
        private final CTADetailsData cta;

        @Nullable
        private final IconData icon;

        @Nullable
        private final TextWithAccessibility title;

        public CTAData() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ CTAData copy$default(CTAData cTAData, CTADetailsData cTADetailsData, IconData iconData, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                cTADetailsData = cTAData.cta;
            }
            if ((i & 2) != 0) {
                iconData = cTAData.icon;
            }
            if ((i & 4) != 0) {
                textWithAccessibility = cTAData.title;
            }
            return cTAData.copy(cTADetailsData, iconData, textWithAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CTADetailsData getCta() {
            return this.cta;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final IconData getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final CTAData copy(@Nullable CTADetailsData cta, @Nullable IconData icon, @Nullable TextWithAccessibility title) {
            return new CTAData(cta, icon, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CTAData)) {
                return false;
            }
            CTAData cTAData = (CTAData) other;
            return Intrinsics.areEqual(this.cta, cTAData.cta) && Intrinsics.areEqual(this.icon, cTAData.icon) && Intrinsics.areEqual(this.title, cTAData.title);
        }

        @Nullable
        public final CTADetailsData getCta() {
            return this.cta;
        }

        @Nullable
        public final IconData getIcon() {
            return this.icon;
        }

        @Nullable
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            CTADetailsData cTADetailsData = this.cta;
            int iHashCode = (cTADetailsData == null ? 0 : cTADetailsData.hashCode()) * 31;
            IconData iconData = this.icon;
            int iHashCode2 = (iHashCode + (iconData == null ? 0 : iconData.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility = this.title;
            return iHashCode2 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CTAData(cta=" + this.cta + ", icon=" + this.icon + ", title=" + this.title + ")";
        }

        public CTAData(@Nullable CTADetailsData cTADetailsData, @Nullable IconData iconData, @Nullable TextWithAccessibility textWithAccessibility) {
            this.cta = cTADetailsData;
            this.icon = iconData;
            this.title = textWithAccessibility;
        }

        public /* synthetic */ CTAData(CTADetailsData cTADetailsData, IconData iconData, TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : cTADetailsData, (i & 2) != 0 ? null : iconData, (i & 4) != 0 ? null : textWithAccessibility);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTADetailsData;", "", "deepLink", "", "<init>", "(Ljava/lang/String;)V", "getDeepLink", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CTADetailsData {

        @Nullable
        private final String deepLink;

        /* JADX WARN: Illegal instructions before constructor call */
        public CTADetailsData() {
            String str = null;
            this(str, 1, str);
        }

        public static /* synthetic */ CTADetailsData copy$default(CTADetailsData cTADetailsData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cTADetailsData.deepLink;
            }
            return cTADetailsData.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final CTADetailsData copy(@Nullable String deepLink) {
            return new CTADetailsData(deepLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CTADetailsData) && Intrinsics.areEqual(this.deepLink, ((CTADetailsData) other).deepLink);
        }

        @Nullable
        public final String getDeepLink() {
            return this.deepLink;
        }

        public int hashCode() {
            String str = this.deepLink;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "CTADetailsData(deepLink=" + this.deepLink + ")";
        }

        public CTADetailsData(@Nullable String str) {
            this.deepLink = str;
        }

        public /* synthetic */ CTADetailsData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CtaWithAccessibility;", "", "accessibility", "", RecommenderThemerConstants.TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CtaWithAccessibility {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String text;

        /* JADX WARN: Illegal instructions before constructor call */
        public CtaWithAccessibility() {
            String str = null;
            this(str, str, 3, str);
        }

        public static /* synthetic */ CtaWithAccessibility copy$default(CtaWithAccessibility ctaWithAccessibility, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ctaWithAccessibility.accessibility;
            }
            if ((i & 2) != 0) {
                str2 = ctaWithAccessibility.text;
            }
            return ctaWithAccessibility.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final CtaWithAccessibility copy(@Nullable String accessibility, @Nullable String text) {
            return new CtaWithAccessibility(accessibility, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CtaWithAccessibility)) {
                return false;
            }
            CtaWithAccessibility ctaWithAccessibility = (CtaWithAccessibility) other;
            return Intrinsics.areEqual(this.accessibility, ctaWithAccessibility.accessibility) && Intrinsics.areEqual(this.text, ctaWithAccessibility.text);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CtaWithAccessibility(accessibility=" + this.accessibility + ", text=" + this.text + ")";
        }

        public CtaWithAccessibility(@Nullable String str, @Nullable String str2) {
            this.accessibility = str;
            this.text = str2;
        }

        public /* synthetic */ CtaWithAccessibility(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;", "", RecommenderThemerConstants.NAME, "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;)V", "getName", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Heading {

        @Nullable
        private final TextWithAccessibility name;

        /* JADX WARN: Illegal instructions before constructor call */
        public Heading() {
            TextWithAccessibility textWithAccessibility = null;
            this(textWithAccessibility, 1, textWithAccessibility);
        }

        public static /* synthetic */ Heading copy$default(Heading heading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = heading.name;
            }
            return heading.copy(textWithAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getName() {
            return this.name;
        }

        @NotNull
        public final Heading copy(@Nullable TextWithAccessibility name) {
            return new Heading(name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Heading) && Intrinsics.areEqual(this.name, ((Heading) other).name);
        }

        @Nullable
        public final TextWithAccessibility getName() {
            return this.name;
        }

        public int hashCode() {
            TextWithAccessibility textWithAccessibility = this.name;
            if (textWithAccessibility == null) {
                return 0;
            }
            return textWithAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(name=" + this.name + ")";
        }

        public Heading(@Nullable TextWithAccessibility textWithAccessibility) {
            this.name = textWithAccessibility;
        }

        public /* synthetic */ Heading(TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : textWithAccessibility);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$IconData;", "", "hexCharacter", "", "<init>", "(Ljava/lang/String;)V", "getHexCharacter", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IconData {

        @NotNull
        private final String hexCharacter;

        public IconData(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "hexCharacter");
            this.hexCharacter = str;
        }

        public static /* synthetic */ IconData copy$default(IconData iconData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = iconData.hexCharacter;
            }
            return iconData.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHexCharacter() {
            return this.hexCharacter;
        }

        @NotNull
        public final IconData copy(@NotNull String hexCharacter) {
            Intrinsics.checkNotNullParameter(hexCharacter, "hexCharacter");
            return new IconData(hexCharacter);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IconData) && Intrinsics.areEqual(this.hexCharacter, ((IconData) other).hexCharacter);
        }

        @NotNull
        public final String getHexCharacter() {
            return this.hexCharacter;
        }

        public int hashCode() {
            return this.hexCharacter.hashCode();
        }

        @NotNull
        public String toString() {
            return "IconData(hexCharacter=" + this.hexCharacter + ")";
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u00011Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ju\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e¨\u00062"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;", "", "icon", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderIconData;", "image", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderImageData;", "subtitle", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "title", "preArrivalCta", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderCTAData;", "dayOfCta", "cta", RecommenderConstants.DASHBOARD_PRE_ARRIVAL, "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData$RecommenderMyDayBannersTitle;", "dayOf", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderIconData;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderImageData;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderCTAData;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderCTAData;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderCTAData;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData$RecommenderMyDayBannersTitle;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData$RecommenderMyDayBannersTitle;)V", "getIcon", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderIconData;", "getImage", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderImageData;", "getSubtitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "getTitle", "getPreArrivalCta", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderCTAData;", "getDayOfCta", "getCta", "getPreArrival", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData$RecommenderMyDayBannersTitle;", "getDayOf", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RecommenderMyDayBannersTitle", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LLBundleBannerDetailsData {

        @Nullable
        private final RecommenderCTAData cta;

        @Nullable
        private final RecommenderMyDayBannersTitle dayOf;

        @Nullable
        private final RecommenderCTAData dayOfCta;

        @Nullable
        private final RecommenderIconData icon;

        @Nullable
        private final RecommenderImageData image;

        @Nullable
        private final RecommenderMyDayBannersTitle preArrival;

        @Nullable
        private final RecommenderCTAData preArrivalCta;

        @Nullable
        private final TextWithAccessibility subtitle;

        @Nullable
        private final TextWithAccessibility title;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData$RecommenderMyDayBannersTitle;", "", "title", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "cta", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CtaWithAccessibility;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CtaWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "getCta", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CtaWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class RecommenderMyDayBannersTitle {

            @Nullable
            private final CtaWithAccessibility cta;

            @Nullable
            private final TextWithAccessibility title;

            /* JADX WARN: Multi-variable type inference failed */
            public RecommenderMyDayBannersTitle() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ RecommenderMyDayBannersTitle copy$default(RecommenderMyDayBannersTitle recommenderMyDayBannersTitle, TextWithAccessibility textWithAccessibility, CtaWithAccessibility ctaWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = recommenderMyDayBannersTitle.title;
                }
                if ((i & 2) != 0) {
                    ctaWithAccessibility = recommenderMyDayBannersTitle.cta;
                }
                return recommenderMyDayBannersTitle.copy(textWithAccessibility, ctaWithAccessibility);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final CtaWithAccessibility getCta() {
                return this.cta;
            }

            @NotNull
            public final RecommenderMyDayBannersTitle copy(@Nullable TextWithAccessibility title, @Nullable CtaWithAccessibility cta) {
                return new RecommenderMyDayBannersTitle(title, cta);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RecommenderMyDayBannersTitle)) {
                    return false;
                }
                RecommenderMyDayBannersTitle recommenderMyDayBannersTitle = (RecommenderMyDayBannersTitle) other;
                return Intrinsics.areEqual(this.title, recommenderMyDayBannersTitle.title) && Intrinsics.areEqual(this.cta, recommenderMyDayBannersTitle.cta);
            }

            @Nullable
            public final CtaWithAccessibility getCta() {
                return this.cta;
            }

            @Nullable
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                TextWithAccessibility textWithAccessibility = this.title;
                int iHashCode = (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode()) * 31;
                CtaWithAccessibility ctaWithAccessibility = this.cta;
                return iHashCode + (ctaWithAccessibility != null ? ctaWithAccessibility.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "RecommenderMyDayBannersTitle(title=" + this.title + ", cta=" + this.cta + ")";
            }

            public RecommenderMyDayBannersTitle(@Nullable TextWithAccessibility textWithAccessibility, @Nullable CtaWithAccessibility ctaWithAccessibility) {
                this.title = textWithAccessibility;
                this.cta = ctaWithAccessibility;
            }

            public /* synthetic */ RecommenderMyDayBannersTitle(TextWithAccessibility textWithAccessibility, CtaWithAccessibility ctaWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : textWithAccessibility, (i & 2) != 0 ? null : ctaWithAccessibility);
            }
        }

        public LLBundleBannerDetailsData() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        public static /* synthetic */ LLBundleBannerDetailsData copy$default(LLBundleBannerDetailsData lLBundleBannerDetailsData, RecommenderIconData recommenderIconData, RecommenderImageData recommenderImageData, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, RecommenderCTAData recommenderCTAData, RecommenderCTAData recommenderCTAData2, RecommenderCTAData recommenderCTAData3, RecommenderMyDayBannersTitle recommenderMyDayBannersTitle, RecommenderMyDayBannersTitle recommenderMyDayBannersTitle2, int i, Object obj) {
            if ((i & 1) != 0) {
                recommenderIconData = lLBundleBannerDetailsData.icon;
            }
            if ((i & 2) != 0) {
                recommenderImageData = lLBundleBannerDetailsData.image;
            }
            if ((i & 4) != 0) {
                textWithAccessibility = lLBundleBannerDetailsData.subtitle;
            }
            if ((i & 8) != 0) {
                textWithAccessibility2 = lLBundleBannerDetailsData.title;
            }
            if ((i & 16) != 0) {
                recommenderCTAData = lLBundleBannerDetailsData.preArrivalCta;
            }
            if ((i & 32) != 0) {
                recommenderCTAData2 = lLBundleBannerDetailsData.dayOfCta;
            }
            if ((i & 64) != 0) {
                recommenderCTAData3 = lLBundleBannerDetailsData.cta;
            }
            if ((i & 128) != 0) {
                recommenderMyDayBannersTitle = lLBundleBannerDetailsData.preArrival;
            }
            if ((i & 256) != 0) {
                recommenderMyDayBannersTitle2 = lLBundleBannerDetailsData.dayOf;
            }
            RecommenderMyDayBannersTitle recommenderMyDayBannersTitle3 = recommenderMyDayBannersTitle;
            RecommenderMyDayBannersTitle recommenderMyDayBannersTitle4 = recommenderMyDayBannersTitle2;
            RecommenderCTAData recommenderCTAData4 = recommenderCTAData2;
            RecommenderCTAData recommenderCTAData5 = recommenderCTAData3;
            RecommenderCTAData recommenderCTAData6 = recommenderCTAData;
            TextWithAccessibility textWithAccessibility3 = textWithAccessibility;
            return lLBundleBannerDetailsData.copy(recommenderIconData, recommenderImageData, textWithAccessibility3, textWithAccessibility2, recommenderCTAData6, recommenderCTAData4, recommenderCTAData5, recommenderMyDayBannersTitle3, recommenderMyDayBannersTitle4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecommenderIconData getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RecommenderImageData getImage() {
            return this.image;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final RecommenderCTAData getPreArrivalCta() {
            return this.preArrivalCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final RecommenderCTAData getDayOfCta() {
            return this.dayOfCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final RecommenderCTAData getCta() {
            return this.cta;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final RecommenderMyDayBannersTitle getPreArrival() {
            return this.preArrival;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final RecommenderMyDayBannersTitle getDayOf() {
            return this.dayOf;
        }

        @NotNull
        public final LLBundleBannerDetailsData copy(@Nullable RecommenderIconData icon, @Nullable RecommenderImageData image, @Nullable TextWithAccessibility subtitle, @Nullable TextWithAccessibility title, @Nullable RecommenderCTAData preArrivalCta, @Nullable RecommenderCTAData dayOfCta, @Nullable RecommenderCTAData cta, @Nullable RecommenderMyDayBannersTitle preArrival, @Nullable RecommenderMyDayBannersTitle dayOf) {
            return new LLBundleBannerDetailsData(icon, image, subtitle, title, preArrivalCta, dayOfCta, cta, preArrival, dayOf);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LLBundleBannerDetailsData)) {
                return false;
            }
            LLBundleBannerDetailsData lLBundleBannerDetailsData = (LLBundleBannerDetailsData) other;
            return Intrinsics.areEqual(this.icon, lLBundleBannerDetailsData.icon) && Intrinsics.areEqual(this.image, lLBundleBannerDetailsData.image) && Intrinsics.areEqual(this.subtitle, lLBundleBannerDetailsData.subtitle) && Intrinsics.areEqual(this.title, lLBundleBannerDetailsData.title) && Intrinsics.areEqual(this.preArrivalCta, lLBundleBannerDetailsData.preArrivalCta) && Intrinsics.areEqual(this.dayOfCta, lLBundleBannerDetailsData.dayOfCta) && Intrinsics.areEqual(this.cta, lLBundleBannerDetailsData.cta) && Intrinsics.areEqual(this.preArrival, lLBundleBannerDetailsData.preArrival) && Intrinsics.areEqual(this.dayOf, lLBundleBannerDetailsData.dayOf);
        }

        @Nullable
        public final RecommenderCTAData getCta() {
            return this.cta;
        }

        @Nullable
        public final RecommenderMyDayBannersTitle getDayOf() {
            return this.dayOf;
        }

        @Nullable
        public final RecommenderCTAData getDayOfCta() {
            return this.dayOfCta;
        }

        @Nullable
        public final RecommenderIconData getIcon() {
            return this.icon;
        }

        @Nullable
        public final RecommenderImageData getImage() {
            return this.image;
        }

        @Nullable
        public final RecommenderMyDayBannersTitle getPreArrival() {
            return this.preArrival;
        }

        @Nullable
        public final RecommenderCTAData getPreArrivalCta() {
            return this.preArrivalCta;
        }

        @Nullable
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            RecommenderIconData recommenderIconData = this.icon;
            int iHashCode = (recommenderIconData == null ? 0 : recommenderIconData.hashCode()) * 31;
            RecommenderImageData recommenderImageData = this.image;
            int iHashCode2 = (iHashCode + (recommenderImageData == null ? 0 : recommenderImageData.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility = this.subtitle;
            int iHashCode3 = (iHashCode2 + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility2 = this.title;
            int iHashCode4 = (iHashCode3 + (textWithAccessibility2 == null ? 0 : textWithAccessibility2.hashCode())) * 31;
            RecommenderCTAData recommenderCTAData = this.preArrivalCta;
            int iHashCode5 = (iHashCode4 + (recommenderCTAData == null ? 0 : recommenderCTAData.hashCode())) * 31;
            RecommenderCTAData recommenderCTAData2 = this.dayOfCta;
            int iHashCode6 = (iHashCode5 + (recommenderCTAData2 == null ? 0 : recommenderCTAData2.hashCode())) * 31;
            RecommenderCTAData recommenderCTAData3 = this.cta;
            int iHashCode7 = (iHashCode6 + (recommenderCTAData3 == null ? 0 : recommenderCTAData3.hashCode())) * 31;
            RecommenderMyDayBannersTitle recommenderMyDayBannersTitle = this.preArrival;
            int iHashCode8 = (iHashCode7 + (recommenderMyDayBannersTitle == null ? 0 : recommenderMyDayBannersTitle.hashCode())) * 31;
            RecommenderMyDayBannersTitle recommenderMyDayBannersTitle2 = this.dayOf;
            return iHashCode8 + (recommenderMyDayBannersTitle2 != null ? recommenderMyDayBannersTitle2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LLBundleBannerDetailsData(icon=" + this.icon + ", image=" + this.image + ", subtitle=" + this.subtitle + ", title=" + this.title + ", preArrivalCta=" + this.preArrivalCta + ", dayOfCta=" + this.dayOfCta + ", cta=" + this.cta + ", preArrival=" + this.preArrival + ", dayOf=" + this.dayOf + ")";
        }

        public LLBundleBannerDetailsData(@Nullable RecommenderIconData recommenderIconData, @Nullable RecommenderImageData recommenderImageData, @Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @Nullable RecommenderCTAData recommenderCTAData, @Nullable RecommenderCTAData recommenderCTAData2, @Nullable RecommenderCTAData recommenderCTAData3, @Nullable RecommenderMyDayBannersTitle recommenderMyDayBannersTitle, @Nullable RecommenderMyDayBannersTitle recommenderMyDayBannersTitle2) {
            this.icon = recommenderIconData;
            this.image = recommenderImageData;
            this.subtitle = textWithAccessibility;
            this.title = textWithAccessibility2;
            this.preArrivalCta = recommenderCTAData;
            this.dayOfCta = recommenderCTAData2;
            this.cta = recommenderCTAData3;
            this.preArrival = recommenderMyDayBannersTitle;
            this.dayOf = recommenderMyDayBannersTitle2;
        }

        public /* synthetic */ LLBundleBannerDetailsData(RecommenderIconData recommenderIconData, RecommenderImageData recommenderImageData, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, RecommenderCTAData recommenderCTAData, RecommenderCTAData recommenderCTAData2, RecommenderCTAData recommenderCTAData3, RecommenderMyDayBannersTitle recommenderMyDayBannersTitle, RecommenderMyDayBannersTitle recommenderMyDayBannersTitle2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : recommenderIconData, (i & 2) != 0 ? null : recommenderImageData, (i & 4) != 0 ? null : textWithAccessibility, (i & 8) != 0 ? null : textWithAccessibility2, (i & 16) != 0 ? null : recommenderCTAData, (i & 32) != 0 ? null : recommenderCTAData2, (i & 64) != 0 ? null : recommenderCTAData3, (i & 128) != 0 ? null : recommenderMyDayBannersTitle, (i & 256) != 0 ? null : recommenderMyDayBannersTitle2);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012$\b\u0002\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003HÆ\u0003J%\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J%\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003HÆ\u0003J\u009d\u0001\u0010\u001a\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u00032$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032$\b\u0002\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR-\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR-\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$MultiPass;", "", "banner", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/BannerItem;", "halfStack", "heading", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;", "cta", "bannerHeader", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;Ljava/util/Map;Ljava/util/Map;)V", "getBanner", "()Ljava/util/Map;", "getHalfStack", "getHeading", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;", "getCta", "getBannerHeader", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MultiPass {

        @NotNull
        private final Map<String, Map<String, LLBundleBannerDetailsData>> banner;

        @NotNull
        private final Map<String, Map<String, LLBundleBannerDetailsData>> bannerHeader;

        @NotNull
        private final Map<String, LLBundleBannerDetailsData> cta;

        @NotNull
        private final Map<String, Map<String, LLBundleBannerDetailsData>> halfStack;

        @Nullable
        private final Heading heading;

        public MultiPass() {
            this(null, null, null, null, null, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MultiPass copy$default(MultiPass multiPass, Map map, Map map2, Heading heading, Map map3, Map map4, int i, Object obj) {
            if ((i & 1) != 0) {
                map = multiPass.banner;
            }
            if ((i & 2) != 0) {
                map2 = multiPass.halfStack;
            }
            if ((i & 4) != 0) {
                heading = multiPass.heading;
            }
            if ((i & 8) != 0) {
                map3 = multiPass.cta;
            }
            if ((i & 16) != 0) {
                map4 = multiPass.bannerHeader;
            }
            Map map5 = map4;
            Heading heading2 = heading;
            return multiPass.copy(map, map2, heading2, map3, map5);
        }

        @NotNull
        public final Map<String, Map<String, LLBundleBannerDetailsData>> component1() {
            return this.banner;
        }

        @NotNull
        public final Map<String, Map<String, LLBundleBannerDetailsData>> component2() {
            return this.halfStack;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        @NotNull
        public final Map<String, LLBundleBannerDetailsData> component4() {
            return this.cta;
        }

        @NotNull
        public final Map<String, Map<String, LLBundleBannerDetailsData>> component5() {
            return this.bannerHeader;
        }

        @NotNull
        public final MultiPass copy(@NotNull Map<String, ? extends Map<String, LLBundleBannerDetailsData>> banner, @NotNull Map<String, ? extends Map<String, LLBundleBannerDetailsData>> halfStack, @Nullable Heading heading, @NotNull Map<String, LLBundleBannerDetailsData> cta, @NotNull Map<String, ? extends Map<String, LLBundleBannerDetailsData>> bannerHeader) {
            Intrinsics.checkNotNullParameter(banner, "banner");
            Intrinsics.checkNotNullParameter(halfStack, "halfStack");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(bannerHeader, "bannerHeader");
            return new MultiPass(banner, halfStack, heading, cta, bannerHeader);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiPass)) {
                return false;
            }
            MultiPass multiPass = (MultiPass) other;
            return Intrinsics.areEqual(this.banner, multiPass.banner) && Intrinsics.areEqual(this.halfStack, multiPass.halfStack) && Intrinsics.areEqual(this.heading, multiPass.heading) && Intrinsics.areEqual(this.cta, multiPass.cta) && Intrinsics.areEqual(this.bannerHeader, multiPass.bannerHeader);
        }

        @NotNull
        public final Map<String, Map<String, LLBundleBannerDetailsData>> getBanner() {
            return this.banner;
        }

        @NotNull
        public final Map<String, Map<String, LLBundleBannerDetailsData>> getBannerHeader() {
            return this.bannerHeader;
        }

        @NotNull
        public final Map<String, LLBundleBannerDetailsData> getCta() {
            return this.cta;
        }

        @NotNull
        public final Map<String, Map<String, LLBundleBannerDetailsData>> getHalfStack() {
            return this.halfStack;
        }

        @Nullable
        public final Heading getHeading() {
            return this.heading;
        }

        public int hashCode() {
            int iHashCode = ((this.banner.hashCode() * 31) + this.halfStack.hashCode()) * 31;
            Heading heading = this.heading;
            return ((((iHashCode + (heading == null ? 0 : heading.hashCode())) * 31) + this.cta.hashCode()) * 31) + this.bannerHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiPass(banner=" + this.banner + ", halfStack=" + this.halfStack + ", heading=" + this.heading + ", cta=" + this.cta + ", bannerHeader=" + this.bannerHeader + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public MultiPass(@NotNull Map<String, ? extends Map<String, LLBundleBannerDetailsData>> map, @NotNull Map<String, ? extends Map<String, LLBundleBannerDetailsData>> map2, @Nullable Heading heading, @NotNull Map<String, LLBundleBannerDetailsData> map3, @NotNull Map<String, ? extends Map<String, LLBundleBannerDetailsData>> map4) {
            Intrinsics.checkNotNullParameter(map, "banner");
            Intrinsics.checkNotNullParameter(map2, "halfStack");
            Intrinsics.checkNotNullParameter(map3, "cta");
            Intrinsics.checkNotNullParameter(map4, "bannerHeader");
            this.banner = map;
            this.halfStack = map2;
            this.heading = heading;
            this.cta = map3;
            this.bannerHeader = map4;
        }

        public /* synthetic */ MultiPass(Map map, Map map2, Heading heading, Map map3, Map map4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? MapsKt.emptyMap() : map2, (i & 4) != 0 ? null : heading, (i & 8) != 0 ? MapsKt.emptyMap() : map3, (i & 16) != 0 ? MapsKt.emptyMap() : map4);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPass;", "", "banner", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassBannerDetailsData;", "cta", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;", "heading", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;)V", "getBanner", "()Ljava/util/Map;", "getCta", "getHeading", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PremierPass {

        @NotNull
        private final Map<String, PremierPassBannerDetailsData> banner;

        @NotNull
        private final Map<String, LLBundleBannerDetailsData> cta;

        @Nullable
        private final Heading heading;

        public PremierPass() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PremierPass copy$default(PremierPass premierPass, Map map, Map map2, Heading heading, int i, Object obj) {
            if ((i & 1) != 0) {
                map = premierPass.banner;
            }
            if ((i & 2) != 0) {
                map2 = premierPass.cta;
            }
            if ((i & 4) != 0) {
                heading = premierPass.heading;
            }
            return premierPass.copy(map, map2, heading);
        }

        @NotNull
        public final Map<String, PremierPassBannerDetailsData> component1() {
            return this.banner;
        }

        @NotNull
        public final Map<String, LLBundleBannerDetailsData> component2() {
            return this.cta;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        @NotNull
        public final PremierPass copy(@NotNull Map<String, PremierPassBannerDetailsData> banner, @NotNull Map<String, LLBundleBannerDetailsData> cta, @Nullable Heading heading) {
            Intrinsics.checkNotNullParameter(banner, "banner");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new PremierPass(banner, cta, heading);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierPass)) {
                return false;
            }
            PremierPass premierPass = (PremierPass) other;
            return Intrinsics.areEqual(this.banner, premierPass.banner) && Intrinsics.areEqual(this.cta, premierPass.cta) && Intrinsics.areEqual(this.heading, premierPass.heading);
        }

        @NotNull
        public final Map<String, PremierPassBannerDetailsData> getBanner() {
            return this.banner;
        }

        @NotNull
        public final Map<String, LLBundleBannerDetailsData> getCta() {
            return this.cta;
        }

        @Nullable
        public final Heading getHeading() {
            return this.heading;
        }

        public int hashCode() {
            int iHashCode = ((this.banner.hashCode() * 31) + this.cta.hashCode()) * 31;
            Heading heading = this.heading;
            return iHashCode + (heading == null ? 0 : heading.hashCode());
        }

        @NotNull
        public String toString() {
            return "PremierPass(banner=" + this.banner + ", cta=" + this.cta + ", heading=" + this.heading + ")";
        }

        public PremierPass(@NotNull Map<String, PremierPassBannerDetailsData> map, @NotNull Map<String, LLBundleBannerDetailsData> map2, @Nullable Heading heading) {
            Intrinsics.checkNotNullParameter(map, "banner");
            Intrinsics.checkNotNullParameter(map2, "cta");
            this.banner = map;
            this.cta = map2;
            this.heading = heading;
        }

        public /* synthetic */ PremierPass(Map map, Map map2, Heading heading, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? MapsKt.emptyMap() : map2, (i & 4) != 0 ? null : heading);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003Ju\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001e¨\u00062"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassBannerDetailsData;", "", "backgroundImage", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$BackgroundPremierPass;", "dayOfCta", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTA;", "gradientColor", "", "icon", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderIconData;", "image", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderImageData;", "note", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "preArrivalCta", "subtitle", "title", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$BackgroundPremierPass;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTA;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderIconData;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderImageData;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTA;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;)V", "getBackgroundImage", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$BackgroundPremierPass;", "getDayOfCta", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTA;", "getGradientColor", "()Ljava/lang/String;", "getIcon", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderIconData;", "getImage", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderImageData;", "getNote", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "getPreArrivalCta", "getSubtitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PremierPassBannerDetailsData {

        @Nullable
        private final BackgroundPremierPass backgroundImage;

        @Nullable
        private final PremierPassCTA dayOfCta;

        @Nullable
        private final String gradientColor;

        @Nullable
        private final RecommenderIconData icon;

        @Nullable
        private final RecommenderImageData image;

        @Nullable
        private final TextWithAccessibility note;

        @Nullable
        private final PremierPassCTA preArrivalCta;

        @Nullable
        private final TextWithAccessibility subtitle;

        @Nullable
        private final TextWithAccessibility title;

        public PremierPassBannerDetailsData() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        public static /* synthetic */ PremierPassBannerDetailsData copy$default(PremierPassBannerDetailsData premierPassBannerDetailsData, BackgroundPremierPass backgroundPremierPass, PremierPassCTA premierPassCTA, String str, RecommenderIconData recommenderIconData, RecommenderImageData recommenderImageData, TextWithAccessibility textWithAccessibility, PremierPassCTA premierPassCTA2, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                backgroundPremierPass = premierPassBannerDetailsData.backgroundImage;
            }
            if ((i & 2) != 0) {
                premierPassCTA = premierPassBannerDetailsData.dayOfCta;
            }
            if ((i & 4) != 0) {
                str = premierPassBannerDetailsData.gradientColor;
            }
            if ((i & 8) != 0) {
                recommenderIconData = premierPassBannerDetailsData.icon;
            }
            if ((i & 16) != 0) {
                recommenderImageData = premierPassBannerDetailsData.image;
            }
            if ((i & 32) != 0) {
                textWithAccessibility = premierPassBannerDetailsData.note;
            }
            if ((i & 64) != 0) {
                premierPassCTA2 = premierPassBannerDetailsData.preArrivalCta;
            }
            if ((i & 128) != 0) {
                textWithAccessibility2 = premierPassBannerDetailsData.subtitle;
            }
            if ((i & 256) != 0) {
                textWithAccessibility3 = premierPassBannerDetailsData.title;
            }
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility2;
            TextWithAccessibility textWithAccessibility5 = textWithAccessibility3;
            TextWithAccessibility textWithAccessibility6 = textWithAccessibility;
            PremierPassCTA premierPassCTA3 = premierPassCTA2;
            RecommenderImageData recommenderImageData2 = recommenderImageData;
            String str2 = str;
            return premierPassBannerDetailsData.copy(backgroundPremierPass, premierPassCTA, str2, recommenderIconData, recommenderImageData2, textWithAccessibility6, premierPassCTA3, textWithAccessibility4, textWithAccessibility5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BackgroundPremierPass getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PremierPassCTA getDayOfCta() {
            return this.dayOfCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGradientColor() {
            return this.gradientColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final RecommenderIconData getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final RecommenderImageData getImage() {
            return this.image;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getNote() {
            return this.note;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final PremierPassCTA getPreArrivalCta() {
            return this.preArrivalCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final PremierPassBannerDetailsData copy(@Nullable BackgroundPremierPass backgroundImage, @Nullable PremierPassCTA dayOfCta, @Nullable String gradientColor, @Nullable RecommenderIconData icon, @Nullable RecommenderImageData image, @Nullable TextWithAccessibility note, @Nullable PremierPassCTA preArrivalCta, @Nullable TextWithAccessibility subtitle, @Nullable TextWithAccessibility title) {
            return new PremierPassBannerDetailsData(backgroundImage, dayOfCta, gradientColor, icon, image, note, preArrivalCta, subtitle, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierPassBannerDetailsData)) {
                return false;
            }
            PremierPassBannerDetailsData premierPassBannerDetailsData = (PremierPassBannerDetailsData) other;
            return Intrinsics.areEqual(this.backgroundImage, premierPassBannerDetailsData.backgroundImage) && Intrinsics.areEqual(this.dayOfCta, premierPassBannerDetailsData.dayOfCta) && Intrinsics.areEqual(this.gradientColor, premierPassBannerDetailsData.gradientColor) && Intrinsics.areEqual(this.icon, premierPassBannerDetailsData.icon) && Intrinsics.areEqual(this.image, premierPassBannerDetailsData.image) && Intrinsics.areEqual(this.note, premierPassBannerDetailsData.note) && Intrinsics.areEqual(this.preArrivalCta, premierPassBannerDetailsData.preArrivalCta) && Intrinsics.areEqual(this.subtitle, premierPassBannerDetailsData.subtitle) && Intrinsics.areEqual(this.title, premierPassBannerDetailsData.title);
        }

        @Nullable
        public final BackgroundPremierPass getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        public final PremierPassCTA getDayOfCta() {
            return this.dayOfCta;
        }

        @Nullable
        public final String getGradientColor() {
            return this.gradientColor;
        }

        @Nullable
        public final RecommenderIconData getIcon() {
            return this.icon;
        }

        @Nullable
        public final RecommenderImageData getImage() {
            return this.image;
        }

        @Nullable
        public final TextWithAccessibility getNote() {
            return this.note;
        }

        @Nullable
        public final PremierPassCTA getPreArrivalCta() {
            return this.preArrivalCta;
        }

        @Nullable
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            BackgroundPremierPass backgroundPremierPass = this.backgroundImage;
            int iHashCode = (backgroundPremierPass == null ? 0 : backgroundPremierPass.hashCode()) * 31;
            PremierPassCTA premierPassCTA = this.dayOfCta;
            int iHashCode2 = (iHashCode + (premierPassCTA == null ? 0 : premierPassCTA.hashCode())) * 31;
            String str = this.gradientColor;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            RecommenderIconData recommenderIconData = this.icon;
            int iHashCode4 = (iHashCode3 + (recommenderIconData == null ? 0 : recommenderIconData.hashCode())) * 31;
            RecommenderImageData recommenderImageData = this.image;
            int iHashCode5 = (iHashCode4 + (recommenderImageData == null ? 0 : recommenderImageData.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility = this.note;
            int iHashCode6 = (iHashCode5 + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
            PremierPassCTA premierPassCTA2 = this.preArrivalCta;
            int iHashCode7 = (iHashCode6 + (premierPassCTA2 == null ? 0 : premierPassCTA2.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility2 = this.subtitle;
            int iHashCode8 = (iHashCode7 + (textWithAccessibility2 == null ? 0 : textWithAccessibility2.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility3 = this.title;
            return iHashCode8 + (textWithAccessibility3 != null ? textWithAccessibility3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PremierPassBannerDetailsData(backgroundImage=" + this.backgroundImage + ", dayOfCta=" + this.dayOfCta + ", gradientColor=" + this.gradientColor + ", icon=" + this.icon + ", image=" + this.image + ", note=" + this.note + ", preArrivalCta=" + this.preArrivalCta + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
        }

        public PremierPassBannerDetailsData(@Nullable BackgroundPremierPass backgroundPremierPass, @Nullable PremierPassCTA premierPassCTA, @Nullable String str, @Nullable RecommenderIconData recommenderIconData, @Nullable RecommenderImageData recommenderImageData, @Nullable TextWithAccessibility textWithAccessibility, @Nullable PremierPassCTA premierPassCTA2, @Nullable TextWithAccessibility textWithAccessibility2, @Nullable TextWithAccessibility textWithAccessibility3) {
            this.backgroundImage = backgroundPremierPass;
            this.dayOfCta = premierPassCTA;
            this.gradientColor = str;
            this.icon = recommenderIconData;
            this.image = recommenderImageData;
            this.note = textWithAccessibility;
            this.preArrivalCta = premierPassCTA2;
            this.subtitle = textWithAccessibility2;
            this.title = textWithAccessibility3;
        }

        public /* synthetic */ PremierPassBannerDetailsData(BackgroundPremierPass backgroundPremierPass, PremierPassCTA premierPassCTA, String str, RecommenderIconData recommenderIconData, RecommenderImageData recommenderImageData, TextWithAccessibility textWithAccessibility, PremierPassCTA premierPassCTA2, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : backgroundPremierPass, (i & 2) != 0 ? null : premierPassCTA, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : recommenderIconData, (i & 16) != 0 ? null : recommenderImageData, (i & 32) != 0 ? null : textWithAccessibility, (i & 64) != 0 ? null : premierPassCTA2, (i & 128) != 0 ? null : textWithAccessibility2, (i & 256) != 0 ? null : textWithAccessibility3);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTA;", "", "primaryCta", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTADetails;", "secondaryCta", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTADetails;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTADetails;)V", "getPrimaryCta", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTADetails;", "getSecondaryCta", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PremierPassCTA {

        @Nullable
        private final PremierPassCTADetails primaryCta;

        @Nullable
        private final PremierPassCTADetails secondaryCta;

        /* JADX WARN: Illegal instructions before constructor call */
        public PremierPassCTA() {
            PremierPassCTADetails premierPassCTADetails = null;
            this(premierPassCTADetails, premierPassCTADetails, 3, premierPassCTADetails);
        }

        public static /* synthetic */ PremierPassCTA copy$default(PremierPassCTA premierPassCTA, PremierPassCTADetails premierPassCTADetails, PremierPassCTADetails premierPassCTADetails2, int i, Object obj) {
            if ((i & 1) != 0) {
                premierPassCTADetails = premierPassCTA.primaryCta;
            }
            if ((i & 2) != 0) {
                premierPassCTADetails2 = premierPassCTA.secondaryCta;
            }
            return premierPassCTA.copy(premierPassCTADetails, premierPassCTADetails2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PremierPassCTADetails getPrimaryCta() {
            return this.primaryCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PremierPassCTADetails getSecondaryCta() {
            return this.secondaryCta;
        }

        @NotNull
        public final PremierPassCTA copy(@Nullable PremierPassCTADetails primaryCta, @Nullable PremierPassCTADetails secondaryCta) {
            return new PremierPassCTA(primaryCta, secondaryCta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierPassCTA)) {
                return false;
            }
            PremierPassCTA premierPassCTA = (PremierPassCTA) other;
            return Intrinsics.areEqual(this.primaryCta, premierPassCTA.primaryCta) && Intrinsics.areEqual(this.secondaryCta, premierPassCTA.secondaryCta);
        }

        @Nullable
        public final PremierPassCTADetails getPrimaryCta() {
            return this.primaryCta;
        }

        @Nullable
        public final PremierPassCTADetails getSecondaryCta() {
            return this.secondaryCta;
        }

        public int hashCode() {
            PremierPassCTADetails premierPassCTADetails = this.primaryCta;
            int iHashCode = (premierPassCTADetails == null ? 0 : premierPassCTADetails.hashCode()) * 31;
            PremierPassCTADetails premierPassCTADetails2 = this.secondaryCta;
            return iHashCode + (premierPassCTADetails2 != null ? premierPassCTADetails2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PremierPassCTA(primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ")";
        }

        public PremierPassCTA(@Nullable PremierPassCTADetails premierPassCTADetails, @Nullable PremierPassCTADetails premierPassCTADetails2) {
            this.primaryCta = premierPassCTADetails;
            this.secondaryCta = premierPassCTADetails2;
        }

        public /* synthetic */ PremierPassCTA(PremierPassCTADetails premierPassCTADetails, PremierPassCTADetails premierPassCTADetails2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : premierPassCTADetails, (i & 2) != 0 ? null : premierPassCTADetails2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$PremierPassCTADetails;", "", "accessibility", "", "deepLink", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getDeepLink", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PremierPassCTADetails {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String deepLink;

        @Nullable
        private final String title;

        public PremierPassCTADetails() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ PremierPassCTADetails copy$default(PremierPassCTADetails premierPassCTADetails, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = premierPassCTADetails.accessibility;
            }
            if ((i & 2) != 0) {
                str2 = premierPassCTADetails.deepLink;
            }
            if ((i & 4) != 0) {
                str3 = premierPassCTADetails.title;
            }
            return premierPassCTADetails.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeepLink() {
            return this.deepLink;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final PremierPassCTADetails copy(@Nullable String accessibility, @Nullable String deepLink, @Nullable String title) {
            return new PremierPassCTADetails(accessibility, deepLink, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierPassCTADetails)) {
                return false;
            }
            PremierPassCTADetails premierPassCTADetails = (PremierPassCTADetails) other;
            return Intrinsics.areEqual(this.accessibility, premierPassCTADetails.accessibility) && Intrinsics.areEqual(this.deepLink, premierPassCTADetails.deepLink) && Intrinsics.areEqual(this.title, premierPassCTADetails.title);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getDeepLink() {
            return this.deepLink;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.deepLink;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PremierPassCTADetails(accessibility=" + this.accessibility + ", deepLink=" + this.deepLink + ", title=" + this.title + ")";
        }

        public PremierPassCTADetails(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.accessibility = str;
            this.deepLink = str2;
            this.title = str3;
        }

        public /* synthetic */ PremierPassCTADetails(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$TextWithAccessibility;", "", "accessibility", "", RecommenderThemerConstants.TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextWithAccessibility {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String text;

        /* JADX WARN: Illegal instructions before constructor call */
        public TextWithAccessibility() {
            String str = null;
            this(str, str, 3, str);
        }

        public static /* synthetic */ TextWithAccessibility copy$default(TextWithAccessibility textWithAccessibility, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = textWithAccessibility.accessibility;
            }
            if ((i & 2) != 0) {
                str2 = textWithAccessibility.text;
            }
            return textWithAccessibility.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final TextWithAccessibility copy(@Nullable String accessibility, @Nullable String text) {
            return new TextWithAccessibility(accessibility, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextWithAccessibility)) {
                return false;
            }
            TextWithAccessibility textWithAccessibility = (TextWithAccessibility) other;
            return Intrinsics.areEqual(this.accessibility, textWithAccessibility.accessibility) && Intrinsics.areEqual(this.text, textWithAccessibility.text);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TextWithAccessibility(accessibility=" + this.accessibility + ", text=" + this.text + ")";
        }

        public TextWithAccessibility(@Nullable String str, @Nullable String str2) {
            this.accessibility = str;
            this.text = str2;
        }

        public /* synthetic */ TextWithAccessibility(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    @NotNull
    public final Map<String, CTAData> getCta() {
        return this.cta;
    }

    @Nullable
    public final MultiPass getMultiPass() {
        return this.multiPass;
    }

    @Nullable
    public final PremierPass getPremier() {
        return this.premier;
    }
}
