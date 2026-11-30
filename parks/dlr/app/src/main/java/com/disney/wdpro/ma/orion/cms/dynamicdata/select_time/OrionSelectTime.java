package com.disney.wdpro.ma.orion.cms.dynamicdata.select_time;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00012Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u0017\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J{\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime;", "", "title", "", "searchByHourTitle", "reserveATimeTitle", "timeOptionsLimitedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "resortGuestOnlyMessage", "ineligibleReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime$OrionIneligibleReason;", "ineligibleGuestSectionTitle", "ineligibleGuestDescription", "experienceSoldOut", "continueCta", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Ljava/util/Map;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Ljava/lang/String;", "getSearchByHourTitle", "getReserveATimeTitle", "getTimeOptionsLimitedError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getResortGuestOnlyMessage", "getIneligibleReasons", "()Ljava/util/Map;", "getIneligibleGuestSectionTitle", "getIneligibleGuestDescription", "getExperienceSoldOut", "getContinueCta", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionIneligibleReason", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectTime {

    @NotNull
    private final TextWithAccessibility continueCta;

    @NotNull
    private final OrionTextWithIcon experienceSoldOut;

    @NotNull
    private final OrionTextWithIcon ineligibleGuestDescription;

    @NotNull
    private final String ineligibleGuestSectionTitle;

    @Nullable
    private final Map<String, OrionIneligibleReason> ineligibleReasons;

    @NotNull
    private final String reserveATimeTitle;

    @NotNull
    private final OrionTextWithIcon resortGuestOnlyMessage;

    @NotNull
    private final String searchByHourTitle;

    @NotNull
    private final OrionTextWithIcon timeOptionsLimitedError;

    @NotNull
    private final String title;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime$OrionIneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "descriptionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionIneligibleReason {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        public OrionIneligibleReason(@Nullable String str, @Nullable String str2) {
            this.description = str;
            this.descriptionAccessibility = str2;
        }

        public static /* synthetic */ OrionIneligibleReason copy$default(OrionIneligibleReason orionIneligibleReason, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionIneligibleReason.description;
            }
            if ((i & 2) != 0) {
                str2 = orionIneligibleReason.descriptionAccessibility;
            }
            return orionIneligibleReason.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @NotNull
        public final OrionIneligibleReason copy(@Nullable String description, @Nullable String descriptionAccessibility) {
            return new OrionIneligibleReason(description, descriptionAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionIneligibleReason)) {
                return false;
            }
            OrionIneligibleReason orionIneligibleReason = (OrionIneligibleReason) other;
            return Intrinsics.areEqual(this.description, orionIneligibleReason.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionIneligibleReason.descriptionAccessibility);
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.descriptionAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionIneligibleReason(description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ")";
        }
    }

    public OrionSelectTime(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull OrionTextWithIcon orionTextWithIcon2, @Nullable Map<String, OrionIneligibleReason> map, @NotNull String str4, @NotNull OrionTextWithIcon orionTextWithIcon3, @NotNull OrionTextWithIcon orionTextWithIcon4, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "searchByHourTitle");
        Intrinsics.checkNotNullParameter(str3, "reserveATimeTitle");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "timeOptionsLimitedError");
        Intrinsics.checkNotNullParameter(orionTextWithIcon2, "resortGuestOnlyMessage");
        Intrinsics.checkNotNullParameter(str4, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(orionTextWithIcon3, "ineligibleGuestDescription");
        Intrinsics.checkNotNullParameter(orionTextWithIcon4, "experienceSoldOut");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "continueCta");
        this.title = str;
        this.searchByHourTitle = str2;
        this.reserveATimeTitle = str3;
        this.timeOptionsLimitedError = orionTextWithIcon;
        this.resortGuestOnlyMessage = orionTextWithIcon2;
        this.ineligibleReasons = map;
        this.ineligibleGuestSectionTitle = str4;
        this.ineligibleGuestDescription = orionTextWithIcon3;
        this.experienceSoldOut = orionTextWithIcon4;
        this.continueCta = textWithAccessibility;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionSelectTime copy$default(OrionSelectTime orionSelectTime, String str, String str2, String str3, OrionTextWithIcon orionTextWithIcon, OrionTextWithIcon orionTextWithIcon2, Map map, String str4, OrionTextWithIcon orionTextWithIcon3, OrionTextWithIcon orionTextWithIcon4, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionSelectTime.title;
        }
        if ((i & 2) != 0) {
            str2 = orionSelectTime.searchByHourTitle;
        }
        if ((i & 4) != 0) {
            str3 = orionSelectTime.reserveATimeTitle;
        }
        if ((i & 8) != 0) {
            orionTextWithIcon = orionSelectTime.timeOptionsLimitedError;
        }
        if ((i & 16) != 0) {
            orionTextWithIcon2 = orionSelectTime.resortGuestOnlyMessage;
        }
        if ((i & 32) != 0) {
            map = orionSelectTime.ineligibleReasons;
        }
        if ((i & 64) != 0) {
            str4 = orionSelectTime.ineligibleGuestSectionTitle;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            orionTextWithIcon3 = orionSelectTime.ineligibleGuestDescription;
        }
        if ((i & 256) != 0) {
            orionTextWithIcon4 = orionSelectTime.experienceSoldOut;
        }
        if ((i & 512) != 0) {
            textWithAccessibility = orionSelectTime.continueCta;
        }
        OrionTextWithIcon orionTextWithIcon5 = orionTextWithIcon4;
        TextWithAccessibility textWithAccessibility2 = textWithAccessibility;
        String str5 = str4;
        OrionTextWithIcon orionTextWithIcon6 = orionTextWithIcon3;
        OrionTextWithIcon orionTextWithIcon7 = orionTextWithIcon2;
        Map map2 = map;
        return orionSelectTime.copy(str, str2, str3, orionTextWithIcon, orionTextWithIcon7, map2, str5, orionTextWithIcon6, orionTextWithIcon5, textWithAccessibility2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchByHourTitle() {
        return this.searchByHourTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReserveATimeTitle() {
        return this.reserveATimeTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionTextWithIcon getTimeOptionsLimitedError() {
        return this.timeOptionsLimitedError;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionTextWithIcon getResortGuestOnlyMessage() {
        return this.resortGuestOnlyMessage;
    }

    @Nullable
    public final Map<String, OrionIneligibleReason> component6() {
        return this.ineligibleReasons;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionTextWithIcon getIneligibleGuestDescription() {
        return this.ineligibleGuestDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionTextWithIcon getExperienceSoldOut() {
        return this.experienceSoldOut;
    }

    @NotNull
    public final OrionSelectTime copy(@NotNull String title, @NotNull String searchByHourTitle, @NotNull String reserveATimeTitle, @NotNull OrionTextWithIcon timeOptionsLimitedError, @NotNull OrionTextWithIcon resortGuestOnlyMessage, @Nullable Map<String, OrionIneligibleReason> ineligibleReasons, @NotNull String ineligibleGuestSectionTitle, @NotNull OrionTextWithIcon ineligibleGuestDescription, @NotNull OrionTextWithIcon experienceSoldOut, @NotNull TextWithAccessibility continueCta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(searchByHourTitle, "searchByHourTitle");
        Intrinsics.checkNotNullParameter(reserveATimeTitle, "reserveATimeTitle");
        Intrinsics.checkNotNullParameter(timeOptionsLimitedError, "timeOptionsLimitedError");
        Intrinsics.checkNotNullParameter(resortGuestOnlyMessage, "resortGuestOnlyMessage");
        Intrinsics.checkNotNullParameter(ineligibleGuestSectionTitle, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(ineligibleGuestDescription, "ineligibleGuestDescription");
        Intrinsics.checkNotNullParameter(experienceSoldOut, "experienceSoldOut");
        Intrinsics.checkNotNullParameter(continueCta, "continueCta");
        return new OrionSelectTime(title, searchByHourTitle, reserveATimeTitle, timeOptionsLimitedError, resortGuestOnlyMessage, ineligibleReasons, ineligibleGuestSectionTitle, ineligibleGuestDescription, experienceSoldOut, continueCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectTime)) {
            return false;
        }
        OrionSelectTime orionSelectTime = (OrionSelectTime) other;
        return Intrinsics.areEqual(this.title, orionSelectTime.title) && Intrinsics.areEqual(this.searchByHourTitle, orionSelectTime.searchByHourTitle) && Intrinsics.areEqual(this.reserveATimeTitle, orionSelectTime.reserveATimeTitle) && Intrinsics.areEqual(this.timeOptionsLimitedError, orionSelectTime.timeOptionsLimitedError) && Intrinsics.areEqual(this.resortGuestOnlyMessage, orionSelectTime.resortGuestOnlyMessage) && Intrinsics.areEqual(this.ineligibleReasons, orionSelectTime.ineligibleReasons) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, orionSelectTime.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.ineligibleGuestDescription, orionSelectTime.ineligibleGuestDescription) && Intrinsics.areEqual(this.experienceSoldOut, orionSelectTime.experienceSoldOut) && Intrinsics.areEqual(this.continueCta, orionSelectTime.continueCta);
    }

    @NotNull
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final OrionTextWithIcon getExperienceSoldOut() {
        return this.experienceSoldOut;
    }

    @NotNull
    public final OrionTextWithIcon getIneligibleGuestDescription() {
        return this.ineligibleGuestDescription;
    }

    @NotNull
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Nullable
    public final Map<String, OrionIneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @NotNull
    public final String getReserveATimeTitle() {
        return this.reserveATimeTitle;
    }

    @NotNull
    public final OrionTextWithIcon getResortGuestOnlyMessage() {
        return this.resortGuestOnlyMessage;
    }

    @NotNull
    public final String getSearchByHourTitle() {
        return this.searchByHourTitle;
    }

    @NotNull
    public final OrionTextWithIcon getTimeOptionsLimitedError() {
        return this.timeOptionsLimitedError;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.title.hashCode() * 31) + this.searchByHourTitle.hashCode()) * 31) + this.reserveATimeTitle.hashCode()) * 31) + this.timeOptionsLimitedError.hashCode()) * 31) + this.resortGuestOnlyMessage.hashCode()) * 31;
        Map<String, OrionIneligibleReason> map = this.ineligibleReasons;
        return ((((((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.ineligibleGuestSectionTitle.hashCode()) * 31) + this.ineligibleGuestDescription.hashCode()) * 31) + this.experienceSoldOut.hashCode()) * 31) + this.continueCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectTime(title=" + this.title + ", searchByHourTitle=" + this.searchByHourTitle + ", reserveATimeTitle=" + this.reserveATimeTitle + ", timeOptionsLimitedError=" + this.timeOptionsLimitedError + ", resortGuestOnlyMessage=" + this.resortGuestOnlyMessage + ", ineligibleReasons=" + this.ineligibleReasons + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", ineligibleGuestDescription=" + this.ineligibleGuestDescription + ", experienceSoldOut=" + this.experienceSoldOut + ", continueCta=" + this.continueCta + ")";
    }
}
