package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\"\u001a\u00020#H\u0016J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J±\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006:"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionEligibleExperiencesDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "title", "", "titleAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "loaderTitle", "loaderTitleAccessibility", "errorTitle", "errorTitleAccessibility", "errorDescription", "errorDescriptionAccessibility", "retryButtonTitle", "retryButtonTitleAccessibility", "closeButtonTitle", "closeButtonTitleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getLoaderTitle", "getLoaderTitleAccessibility", "getErrorTitle", "getErrorTitleAccessibility", "getErrorDescription", "getErrorDescriptionAccessibility", "getRetryButtonTitle", "getRetryButtonTitleAccessibility", "getCloseButtonTitle", "getCloseButtonTitleAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionEligibleExperiencesDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final String closeButtonTitle;

    @Nullable
    private final String closeButtonTitleAccessibility;

    @Nullable
    private final String description;

    @Nullable
    private final String descriptionAccessibility;

    @Nullable
    private final String errorDescription;

    @Nullable
    private final String errorDescriptionAccessibility;

    @Nullable
    private final String errorTitle;

    @Nullable
    private final String errorTitleAccessibility;

    @Nullable
    private final String loaderTitle;

    @Nullable
    private final String loaderTitleAccessibility;

    @Nullable
    private final String retryButtonTitle;

    @Nullable
    private final String retryButtonTitleAccessibility;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    public OrionEligibleExperiencesDocument(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.descriptionAccessibility = str4;
        this.loaderTitle = str5;
        this.loaderTitleAccessibility = str6;
        this.errorTitle = str7;
        this.errorTitleAccessibility = str8;
        this.errorDescription = str9;
        this.errorDescriptionAccessibility = str10;
        this.retryButtonTitle = str11;
        this.retryButtonTitleAccessibility = str12;
        this.closeButtonTitle = str13;
        this.closeButtonTitleAccessibility = str14;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getErrorDescriptionAccessibility() {
        return this.errorDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRetryButtonTitle() {
        return this.retryButtonTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRetryButtonTitleAccessibility() {
        return this.retryButtonTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCloseButtonTitle() {
        return this.closeButtonTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCloseButtonTitleAccessibility() {
        return this.closeButtonTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescriptionAccessibility() {
        return this.descriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLoaderTitle() {
        return this.loaderTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLoaderTitleAccessibility() {
        return this.loaderTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getErrorTitleAccessibility() {
        return this.errorTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    @NotNull
    public final OrionEligibleExperiencesDocument copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String loaderTitle, @Nullable String loaderTitleAccessibility, @Nullable String errorTitle, @Nullable String errorTitleAccessibility, @Nullable String errorDescription, @Nullable String errorDescriptionAccessibility, @Nullable String retryButtonTitle, @Nullable String retryButtonTitleAccessibility, @Nullable String closeButtonTitle, @Nullable String closeButtonTitleAccessibility) {
        return new OrionEligibleExperiencesDocument(title, titleAccessibility, description, descriptionAccessibility, loaderTitle, loaderTitleAccessibility, errorTitle, errorTitleAccessibility, errorDescription, errorDescriptionAccessibility, retryButtonTitle, retryButtonTitleAccessibility, closeButtonTitle, closeButtonTitleAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionEligibleExperiencesDocument)) {
            return false;
        }
        OrionEligibleExperiencesDocument orionEligibleExperiencesDocument = (OrionEligibleExperiencesDocument) other;
        return Intrinsics.areEqual(this.title, orionEligibleExperiencesDocument.title) && Intrinsics.areEqual(this.titleAccessibility, orionEligibleExperiencesDocument.titleAccessibility) && Intrinsics.areEqual(this.description, orionEligibleExperiencesDocument.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionEligibleExperiencesDocument.descriptionAccessibility) && Intrinsics.areEqual(this.loaderTitle, orionEligibleExperiencesDocument.loaderTitle) && Intrinsics.areEqual(this.loaderTitleAccessibility, orionEligibleExperiencesDocument.loaderTitleAccessibility) && Intrinsics.areEqual(this.errorTitle, orionEligibleExperiencesDocument.errorTitle) && Intrinsics.areEqual(this.errorTitleAccessibility, orionEligibleExperiencesDocument.errorTitleAccessibility) && Intrinsics.areEqual(this.errorDescription, orionEligibleExperiencesDocument.errorDescription) && Intrinsics.areEqual(this.errorDescriptionAccessibility, orionEligibleExperiencesDocument.errorDescriptionAccessibility) && Intrinsics.areEqual(this.retryButtonTitle, orionEligibleExperiencesDocument.retryButtonTitle) && Intrinsics.areEqual(this.retryButtonTitleAccessibility, orionEligibleExperiencesDocument.retryButtonTitleAccessibility) && Intrinsics.areEqual(this.closeButtonTitle, orionEligibleExperiencesDocument.closeButtonTitle) && Intrinsics.areEqual(this.closeButtonTitleAccessibility, orionEligibleExperiencesDocument.closeButtonTitleAccessibility);
    }

    @Nullable
    public final String getCloseButtonTitle() {
        return this.closeButtonTitle;
    }

    @Nullable
    public final String getCloseButtonTitleAccessibility() {
        return this.closeButtonTitleAccessibility;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getDescriptionAccessibility() {
        return this.descriptionAccessibility;
    }

    @Nullable
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    @Nullable
    public final String getErrorDescriptionAccessibility() {
        return this.errorDescriptionAccessibility;
    }

    @Nullable
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @Nullable
    public final String getErrorTitleAccessibility() {
        return this.errorTitleAccessibility;
    }

    @Nullable
    public final String getLoaderTitle() {
        return this.loaderTitle;
    }

    @Nullable
    public final String getLoaderTitleAccessibility() {
        return this.loaderTitleAccessibility;
    }

    @Nullable
    public final String getRetryButtonTitle() {
        return this.retryButtonTitle;
    }

    @Nullable
    public final String getRetryButtonTitleAccessibility() {
        return this.retryButtonTitleAccessibility;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.descriptionAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.loaderTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.loaderTitleAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.errorTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.errorTitleAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.errorDescription;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.errorDescriptionAccessibility;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.retryButtonTitle;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.retryButtonTitleAccessibility;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.closeButtonTitle;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.closeButtonTitleAccessibility;
        return iHashCode13 + (str14 != null ? str14.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.title;
        return (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("title") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "OrionEligibleExperiencesDocument(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", loaderTitle=" + this.loaderTitle + ", loaderTitleAccessibility=" + this.loaderTitleAccessibility + ", errorTitle=" + this.errorTitle + ", errorTitleAccessibility=" + this.errorTitleAccessibility + ", errorDescription=" + this.errorDescription + ", errorDescriptionAccessibility=" + this.errorDescriptionAccessibility + ", retryButtonTitle=" + this.retryButtonTitle + ", retryButtonTitleAccessibility=" + this.retryButtonTitleAccessibility + ", closeButtonTitle=" + this.closeButtonTitle + ", closeButtonTitleAccessibility=" + this.closeButtonTitleAccessibility + ")";
    }
}
