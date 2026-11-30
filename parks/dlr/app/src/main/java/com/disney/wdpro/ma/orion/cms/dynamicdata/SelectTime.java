package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001=B©\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÉ\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime;", "", "experienceSoldOut", "", "experienceSoldOutAccessibility", "ineligibleGuestDescription", "ineligibleGuestDescriptionAccessibility", "ineligibleGuestSectionTitle", "pageTitle", "reserveATimeTitle", "resortGuestOnlyMessage", "resortGuestOnlyMessageAccessibility", "ineligibleReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime$IneligibleReason;", "searchByHourTitle", "timeOptionsLimitedMessage", "timeOptionsLimitedAccessibility", "continueCTA", "continueCTAAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExperienceSoldOut", "()Ljava/lang/String;", "getExperienceSoldOutAccessibility", "getIneligibleGuestDescription", "getIneligibleGuestDescriptionAccessibility", "getIneligibleGuestSectionTitle", "getPageTitle", "getReserveATimeTitle", "getResortGuestOnlyMessage", "getResortGuestOnlyMessageAccessibility", "getIneligibleReasons", "()Ljava/util/Map;", "getSearchByHourTitle", "getTimeOptionsLimitedMessage", "getTimeOptionsLimitedAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "", "toString", "IneligibleReason", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelectTime {

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final String experienceSoldOut;

    @Nullable
    private final String experienceSoldOutAccessibility;

    @Nullable
    private final String ineligibleGuestDescription;

    @Nullable
    private final String ineligibleGuestDescriptionAccessibility;

    @Nullable
    private final String ineligibleGuestSectionTitle;

    @Nullable
    private final Map<String, IneligibleReason> ineligibleReasons;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String reserveATimeTitle;

    @Nullable
    private final String resortGuestOnlyMessage;

    @Nullable
    private final String resortGuestOnlyMessageAccessibility;

    @Nullable
    private final String searchByHourTitle;

    @Nullable
    private final String timeOptionsLimitedAccessibility;

    @Nullable
    private final String timeOptionsLimitedMessage;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime$IneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "descriptionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IneligibleReason {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        public IneligibleReason(@Nullable String str, @Nullable String str2) {
            this.description = str;
            this.descriptionAccessibility = str2;
        }

        public static /* synthetic */ IneligibleReason copy$default(IneligibleReason ineligibleReason, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ineligibleReason.description;
            }
            if ((i & 2) != 0) {
                str2 = ineligibleReason.descriptionAccessibility;
            }
            return ineligibleReason.copy(str, str2);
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
        public final IneligibleReason copy(@Nullable String description, @Nullable String descriptionAccessibility) {
            return new IneligibleReason(description, descriptionAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IneligibleReason)) {
                return false;
            }
            IneligibleReason ineligibleReason = (IneligibleReason) other;
            return Intrinsics.areEqual(this.description, ineligibleReason.description) && Intrinsics.areEqual(this.descriptionAccessibility, ineligibleReason.descriptionAccessibility);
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
            return "IneligibleReason(description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ")";
        }
    }

    public SelectTime(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Map<String, IneligibleReason> map, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
        this.experienceSoldOut = str;
        this.experienceSoldOutAccessibility = str2;
        this.ineligibleGuestDescription = str3;
        this.ineligibleGuestDescriptionAccessibility = str4;
        this.ineligibleGuestSectionTitle = str5;
        this.pageTitle = str6;
        this.reserveATimeTitle = str7;
        this.resortGuestOnlyMessage = str8;
        this.resortGuestOnlyMessageAccessibility = str9;
        this.ineligibleReasons = map;
        this.searchByHourTitle = str10;
        this.timeOptionsLimitedMessage = str11;
        this.timeOptionsLimitedAccessibility = str12;
        this.continueCTA = str13;
        this.continueCTAAccessibility = str14;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceSoldOut() {
        return this.experienceSoldOut;
    }

    @Nullable
    public final Map<String, IneligibleReason> component10() {
        return this.ineligibleReasons;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSearchByHourTitle() {
        return this.searchByHourTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTimeOptionsLimitedMessage() {
        return this.timeOptionsLimitedMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTimeOptionsLimitedAccessibility() {
        return this.timeOptionsLimitedAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExperienceSoldOutAccessibility() {
        return this.experienceSoldOutAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIneligibleGuestDescription() {
        return this.ineligibleGuestDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIneligibleGuestDescriptionAccessibility() {
        return this.ineligibleGuestDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReserveATimeTitle() {
        return this.reserveATimeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getResortGuestOnlyMessage() {
        return this.resortGuestOnlyMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getResortGuestOnlyMessageAccessibility() {
        return this.resortGuestOnlyMessageAccessibility;
    }

    @NotNull
    public final SelectTime copy(@Nullable String experienceSoldOut, @Nullable String experienceSoldOutAccessibility, @Nullable String ineligibleGuestDescription, @Nullable String ineligibleGuestDescriptionAccessibility, @Nullable String ineligibleGuestSectionTitle, @Nullable String pageTitle, @Nullable String reserveATimeTitle, @Nullable String resortGuestOnlyMessage, @Nullable String resortGuestOnlyMessageAccessibility, @Nullable Map<String, IneligibleReason> ineligibleReasons, @Nullable String searchByHourTitle, @Nullable String timeOptionsLimitedMessage, @Nullable String timeOptionsLimitedAccessibility, @Nullable String continueCTA, @Nullable String continueCTAAccessibility) {
        return new SelectTime(experienceSoldOut, experienceSoldOutAccessibility, ineligibleGuestDescription, ineligibleGuestDescriptionAccessibility, ineligibleGuestSectionTitle, pageTitle, reserveATimeTitle, resortGuestOnlyMessage, resortGuestOnlyMessageAccessibility, ineligibleReasons, searchByHourTitle, timeOptionsLimitedMessage, timeOptionsLimitedAccessibility, continueCTA, continueCTAAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectTime)) {
            return false;
        }
        SelectTime selectTime = (SelectTime) other;
        return Intrinsics.areEqual(this.experienceSoldOut, selectTime.experienceSoldOut) && Intrinsics.areEqual(this.experienceSoldOutAccessibility, selectTime.experienceSoldOutAccessibility) && Intrinsics.areEqual(this.ineligibleGuestDescription, selectTime.ineligibleGuestDescription) && Intrinsics.areEqual(this.ineligibleGuestDescriptionAccessibility, selectTime.ineligibleGuestDescriptionAccessibility) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, selectTime.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.pageTitle, selectTime.pageTitle) && Intrinsics.areEqual(this.reserveATimeTitle, selectTime.reserveATimeTitle) && Intrinsics.areEqual(this.resortGuestOnlyMessage, selectTime.resortGuestOnlyMessage) && Intrinsics.areEqual(this.resortGuestOnlyMessageAccessibility, selectTime.resortGuestOnlyMessageAccessibility) && Intrinsics.areEqual(this.ineligibleReasons, selectTime.ineligibleReasons) && Intrinsics.areEqual(this.searchByHourTitle, selectTime.searchByHourTitle) && Intrinsics.areEqual(this.timeOptionsLimitedMessage, selectTime.timeOptionsLimitedMessage) && Intrinsics.areEqual(this.timeOptionsLimitedAccessibility, selectTime.timeOptionsLimitedAccessibility) && Intrinsics.areEqual(this.continueCTA, selectTime.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, selectTime.continueCTAAccessibility);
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
    public final String getExperienceSoldOut() {
        return this.experienceSoldOut;
    }

    @Nullable
    public final String getExperienceSoldOutAccessibility() {
        return this.experienceSoldOutAccessibility;
    }

    @Nullable
    public final String getIneligibleGuestDescription() {
        return this.ineligibleGuestDescription;
    }

    @Nullable
    public final String getIneligibleGuestDescriptionAccessibility() {
        return this.ineligibleGuestDescriptionAccessibility;
    }

    @Nullable
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Nullable
    public final Map<String, IneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @Nullable
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getReserveATimeTitle() {
        return this.reserveATimeTitle;
    }

    @Nullable
    public final String getResortGuestOnlyMessage() {
        return this.resortGuestOnlyMessage;
    }

    @Nullable
    public final String getResortGuestOnlyMessageAccessibility() {
        return this.resortGuestOnlyMessageAccessibility;
    }

    @Nullable
    public final String getSearchByHourTitle() {
        return this.searchByHourTitle;
    }

    @Nullable
    public final String getTimeOptionsLimitedAccessibility() {
        return this.timeOptionsLimitedAccessibility;
    }

    @Nullable
    public final String getTimeOptionsLimitedMessage() {
        return this.timeOptionsLimitedMessage;
    }

    public int hashCode() {
        String str = this.experienceSoldOut;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.experienceSoldOutAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ineligibleGuestDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ineligibleGuestDescriptionAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ineligibleGuestSectionTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pageTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.reserveATimeTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.resortGuestOnlyMessage;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.resortGuestOnlyMessageAccessibility;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Map<String, IneligibleReason> map = this.ineligibleReasons;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        String str10 = this.searchByHourTitle;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.timeOptionsLimitedMessage;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.timeOptionsLimitedAccessibility;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.continueCTA;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.continueCTAAccessibility;
        return iHashCode14 + (str14 != null ? str14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SelectTime(experienceSoldOut=" + this.experienceSoldOut + ", experienceSoldOutAccessibility=" + this.experienceSoldOutAccessibility + ", ineligibleGuestDescription=" + this.ineligibleGuestDescription + ", ineligibleGuestDescriptionAccessibility=" + this.ineligibleGuestDescriptionAccessibility + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", pageTitle=" + this.pageTitle + ", reserveATimeTitle=" + this.reserveATimeTitle + ", resortGuestOnlyMessage=" + this.resortGuestOnlyMessage + ", resortGuestOnlyMessageAccessibility=" + this.resortGuestOnlyMessageAccessibility + ", ineligibleReasons=" + this.ineligibleReasons + ", searchByHourTitle=" + this.searchByHourTitle + ", timeOptionsLimitedMessage=" + this.timeOptionsLimitedMessage + ", timeOptionsLimitedAccessibility=" + this.timeOptionsLimitedAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ")";
    }
}
