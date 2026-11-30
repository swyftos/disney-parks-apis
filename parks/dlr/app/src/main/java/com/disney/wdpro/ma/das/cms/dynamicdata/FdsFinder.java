package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "details", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder$Details;", "errors", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder$Errors;", "<init>", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder$Details;Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder$Errors;)V", "getDetails", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder$Details;", "getErrors", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder$Errors;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Details", "Errors", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FdsFinder implements MagicAccessDocumentValidation {

    @NotNull
    private final Details details;

    @NotNull
    private final Errors errors;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder$Details;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "icon", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", "titleAccessibility", "titleBold", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "subtitle", "subtitleAccessibility", "subtitleBold", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "getIcon", "()Ljava/lang/String;", "getTitle", "getTitleAccessibility", "getTitleBold", "()Z", "getSubtitle", "getSubtitleAccessibility", "getSubtitleBold", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Details {

        @Nullable
        private final String icon;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String subtitleAccessibility;
        private final boolean subtitleBold;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;
        private final boolean titleBold;

        public Details(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable String str4, @Nullable String str5, boolean z2) {
            this.icon = str;
            this.title = str2;
            this.titleAccessibility = str3;
            this.titleBold = z;
            this.subtitle = str4;
            this.subtitleAccessibility = str5;
            this.subtitleBold = z2;
        }

        public static /* synthetic */ Details copy$default(Details details, String str, String str2, String str3, boolean z, String str4, String str5, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = details.icon;
            }
            if ((i & 2) != 0) {
                str2 = details.title;
            }
            if ((i & 4) != 0) {
                str3 = details.titleAccessibility;
            }
            if ((i & 8) != 0) {
                z = details.titleBold;
            }
            if ((i & 16) != 0) {
                str4 = details.subtitle;
            }
            if ((i & 32) != 0) {
                str5 = details.subtitleAccessibility;
            }
            if ((i & 64) != 0) {
                z2 = details.subtitleBold;
            }
            String str6 = str5;
            boolean z3 = z2;
            String str7 = str4;
            String str8 = str3;
            return details.copy(str, str2, str8, z, str7, str6, z3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getTitleBold() {
            return this.titleBold;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getSubtitleBold() {
            return this.subtitleBold;
        }

        @NotNull
        public final Details copy(@Nullable String icon, @Nullable String title, @Nullable String titleAccessibility, boolean titleBold, @Nullable String subtitle, @Nullable String subtitleAccessibility, boolean subtitleBold) {
            return new Details(icon, title, titleAccessibility, titleBold, subtitle, subtitleAccessibility, subtitleBold);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.areEqual(this.icon, details.icon) && Intrinsics.areEqual(this.title, details.title) && Intrinsics.areEqual(this.titleAccessibility, details.titleAccessibility) && this.titleBold == details.titleBold && Intrinsics.areEqual(this.subtitle, details.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, details.subtitleAccessibility) && this.subtitleBold == details.subtitleBold;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        public final boolean getSubtitleBold() {
            return this.subtitleBold;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public final boolean getTitleBold() {
            return this.titleBold;
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.titleAccessibility;
            int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.titleBold)) * 31;
            String str4 = this.subtitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.subtitleAccessibility;
            return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.subtitleBold);
        }

        @NotNull
        public String toString() {
            return "Details(icon=" + this.icon + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", titleBold=" + this.titleBold + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", subtitleBold=" + this.subtitleBold + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder$Errors;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "primaryMessage", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "secondaryMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrimaryMessage", "()Ljava/lang/String;", "getSecondaryMessage", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Errors {

        @Nullable
        private final String primaryMessage;

        @Nullable
        private final String secondaryMessage;

        public Errors(@Nullable String str, @Nullable String str2) {
            this.primaryMessage = str;
            this.secondaryMessage = str2;
        }

        public static /* synthetic */ Errors copy$default(Errors errors, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errors.primaryMessage;
            }
            if ((i & 2) != 0) {
                str2 = errors.secondaryMessage;
            }
            return errors.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrimaryMessage() {
            return this.primaryMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSecondaryMessage() {
            return this.secondaryMessage;
        }

        @NotNull
        public final Errors copy(@Nullable String primaryMessage, @Nullable String secondaryMessage) {
            return new Errors(primaryMessage, secondaryMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Errors)) {
                return false;
            }
            Errors errors = (Errors) other;
            return Intrinsics.areEqual(this.primaryMessage, errors.primaryMessage) && Intrinsics.areEqual(this.secondaryMessage, errors.secondaryMessage);
        }

        @Nullable
        public final String getPrimaryMessage() {
            return this.primaryMessage;
        }

        @Nullable
        public final String getSecondaryMessage() {
            return this.secondaryMessage;
        }

        public int hashCode() {
            String str = this.primaryMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.secondaryMessage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Errors(primaryMessage=" + this.primaryMessage + ", secondaryMessage=" + this.secondaryMessage + ")";
        }
    }

    public FdsFinder(@NotNull Details details, @NotNull Errors errors) {
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(errors, "errors");
        this.details = details;
        this.errors = errors;
    }

    public static /* synthetic */ FdsFinder copy$default(FdsFinder fdsFinder, Details details, Errors errors, int i, Object obj) {
        if ((i & 1) != 0) {
            details = fdsFinder.details;
        }
        if ((i & 2) != 0) {
            errors = fdsFinder.errors;
        }
        return fdsFinder.copy(details, errors);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Errors getErrors() {
        return this.errors;
    }

    @NotNull
    public final FdsFinder copy(@NotNull Details details, @NotNull Errors errors) {
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(errors, "errors");
        return new FdsFinder(details, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FdsFinder)) {
            return false;
        }
        FdsFinder fdsFinder = (FdsFinder) other;
        return Intrinsics.areEqual(this.details, fdsFinder.details) && Intrinsics.areEqual(this.errors, fdsFinder.errors);
    }

    @NotNull
    public final Details getDetails() {
        return this.details;
    }

    @NotNull
    public final Errors getErrors() {
        return this.errors;
    }

    public int hashCode() {
        return (this.details.hashCode() * 31) + this.errors.hashCode();
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String icon = this.details.getIcon();
        if (icon == null || icon.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("icon");
        }
        String title = this.details.getTitle();
        if (title == null || title.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("title");
        }
        String subtitle = this.details.getSubtitle();
        return (subtitle == null || subtitle.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("subtitle") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "FdsFinder(details=" + this.details + ", errors=" + this.errors + ")";
    }
}
