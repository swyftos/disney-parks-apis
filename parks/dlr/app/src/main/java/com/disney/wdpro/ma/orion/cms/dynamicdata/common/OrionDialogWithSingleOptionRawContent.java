package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;", "", "title", "", "titleAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "cta", "ctaAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getCta", "getCtaAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDialogWithSingleOptionRawContent {

    @Nullable
    private final String cta;

    @Nullable
    private final String ctaAccessibility;

    @Nullable
    private final String description;

    @Nullable
    private final String descriptionAccessibility;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    public OrionDialogWithSingleOptionRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.descriptionAccessibility = str4;
        this.cta = str5;
        this.ctaAccessibility = str6;
    }

    public static /* synthetic */ OrionDialogWithSingleOptionRawContent copy$default(OrionDialogWithSingleOptionRawContent orionDialogWithSingleOptionRawContent, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionDialogWithSingleOptionRawContent.title;
        }
        if ((i & 2) != 0) {
            str2 = orionDialogWithSingleOptionRawContent.titleAccessibility;
        }
        if ((i & 4) != 0) {
            str3 = orionDialogWithSingleOptionRawContent.description;
        }
        if ((i & 8) != 0) {
            str4 = orionDialogWithSingleOptionRawContent.descriptionAccessibility;
        }
        if ((i & 16) != 0) {
            str5 = orionDialogWithSingleOptionRawContent.cta;
        }
        if ((i & 32) != 0) {
            str6 = orionDialogWithSingleOptionRawContent.ctaAccessibility;
        }
        String str7 = str5;
        String str8 = str6;
        return orionDialogWithSingleOptionRawContent.copy(str, str2, str3, str4, str7, str8);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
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
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCtaAccessibility() {
        return this.ctaAccessibility;
    }

    @NotNull
    public final OrionDialogWithSingleOptionRawContent copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String cta, @Nullable String ctaAccessibility) {
        return new OrionDialogWithSingleOptionRawContent(title, titleAccessibility, description, descriptionAccessibility, cta, ctaAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDialogWithSingleOptionRawContent)) {
            return false;
        }
        OrionDialogWithSingleOptionRawContent orionDialogWithSingleOptionRawContent = (OrionDialogWithSingleOptionRawContent) other;
        return Intrinsics.areEqual(this.title, orionDialogWithSingleOptionRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionDialogWithSingleOptionRawContent.titleAccessibility) && Intrinsics.areEqual(this.description, orionDialogWithSingleOptionRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionDialogWithSingleOptionRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.cta, orionDialogWithSingleOptionRawContent.cta) && Intrinsics.areEqual(this.ctaAccessibility, orionDialogWithSingleOptionRawContent.ctaAccessibility);
    }

    @Nullable
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    public final String getCtaAccessibility() {
        return this.ctaAccessibility;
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
        String str5 = this.cta;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ctaAccessibility;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionDialogWithSingleOptionRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", cta=" + this.cta + ", ctaAccessibility=" + this.ctaAccessibility + ")";
    }
}
