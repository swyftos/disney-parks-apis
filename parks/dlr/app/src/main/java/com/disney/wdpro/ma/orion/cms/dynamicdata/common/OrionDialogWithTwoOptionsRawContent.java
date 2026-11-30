package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsRawContent;", "", "title", "", "titleAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "continueCTA", "continueCTAAccessibility", "cancelCTA", "cancelCTAAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "getCancelCTA", "getCancelCTAAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDialogWithTwoOptionsRawContent {

    @Nullable
    private final String cancelCTA;

    @Nullable
    private final String cancelCTAAccessibility;

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final String description;

    @Nullable
    private final String descriptionAccessibility;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    public OrionDialogWithTwoOptionsRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.descriptionAccessibility = str4;
        this.continueCTA = str5;
        this.continueCTAAccessibility = str6;
        this.cancelCTA = str7;
        this.cancelCTAAccessibility = str8;
    }

    public static /* synthetic */ OrionDialogWithTwoOptionsRawContent copy$default(OrionDialogWithTwoOptionsRawContent orionDialogWithTwoOptionsRawContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionDialogWithTwoOptionsRawContent.title;
        }
        if ((i & 2) != 0) {
            str2 = orionDialogWithTwoOptionsRawContent.titleAccessibility;
        }
        if ((i & 4) != 0) {
            str3 = orionDialogWithTwoOptionsRawContent.description;
        }
        if ((i & 8) != 0) {
            str4 = orionDialogWithTwoOptionsRawContent.descriptionAccessibility;
        }
        if ((i & 16) != 0) {
            str5 = orionDialogWithTwoOptionsRawContent.continueCTA;
        }
        if ((i & 32) != 0) {
            str6 = orionDialogWithTwoOptionsRawContent.continueCTAAccessibility;
        }
        if ((i & 64) != 0) {
            str7 = orionDialogWithTwoOptionsRawContent.cancelCTA;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str8 = orionDialogWithTwoOptionsRawContent.cancelCTAAccessibility;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return orionDialogWithTwoOptionsRawContent.copy(str, str2, str3, str4, str11, str12, str9, str10);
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
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCancelCTA() {
        return this.cancelCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCancelCTAAccessibility() {
        return this.cancelCTAAccessibility;
    }

    @NotNull
    public final OrionDialogWithTwoOptionsRawContent copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String continueCTA, @Nullable String continueCTAAccessibility, @Nullable String cancelCTA, @Nullable String cancelCTAAccessibility) {
        return new OrionDialogWithTwoOptionsRawContent(title, titleAccessibility, description, descriptionAccessibility, continueCTA, continueCTAAccessibility, cancelCTA, cancelCTAAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDialogWithTwoOptionsRawContent)) {
            return false;
        }
        OrionDialogWithTwoOptionsRawContent orionDialogWithTwoOptionsRawContent = (OrionDialogWithTwoOptionsRawContent) other;
        return Intrinsics.areEqual(this.title, orionDialogWithTwoOptionsRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionDialogWithTwoOptionsRawContent.titleAccessibility) && Intrinsics.areEqual(this.description, orionDialogWithTwoOptionsRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionDialogWithTwoOptionsRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.continueCTA, orionDialogWithTwoOptionsRawContent.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, orionDialogWithTwoOptionsRawContent.continueCTAAccessibility) && Intrinsics.areEqual(this.cancelCTA, orionDialogWithTwoOptionsRawContent.cancelCTA) && Intrinsics.areEqual(this.cancelCTAAccessibility, orionDialogWithTwoOptionsRawContent.cancelCTAAccessibility);
    }

    @Nullable
    public final String getCancelCTA() {
        return this.cancelCTA;
    }

    @Nullable
    public final String getCancelCTAAccessibility() {
        return this.cancelCTAAccessibility;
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
        String str5 = this.continueCTA;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.continueCTAAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cancelCTA;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cancelCTAAccessibility;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionDialogWithTwoOptionsRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ", cancelCTA=" + this.cancelCTA + ", cancelCTAAccessibility=" + this.cancelCTAAccessibility + ")";
    }
}
