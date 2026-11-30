package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "das", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;", "fds", "flex", "individual", "lrt", "other", "rds", "rhb", "<init>", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;)V", "getDas", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;", "getFds", "getFlex", "getIndividual", "getLrt", "getOther", "getRds", "getRhb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ExperienceTypeEntry", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceTypesContent {

    @Nullable
    private final ExperienceTypeEntry das;

    @Nullable
    private final ExperienceTypeEntry fds;

    @Nullable
    private final ExperienceTypeEntry flex;

    @Nullable
    private final ExperienceTypeEntry individual;

    @Nullable
    private final ExperienceTypeEntry lrt;

    @Nullable
    private final ExperienceTypeEntry other;

    @Nullable
    private final ExperienceTypeEntry rds;

    @Nullable
    private final ExperienceTypeEntry rhb;

    public ExperienceTypesContent(@Nullable ExperienceTypeEntry experienceTypeEntry, @Nullable ExperienceTypeEntry experienceTypeEntry2, @Nullable ExperienceTypeEntry experienceTypeEntry3, @Nullable ExperienceTypeEntry experienceTypeEntry4, @Nullable ExperienceTypeEntry experienceTypeEntry5, @Nullable ExperienceTypeEntry experienceTypeEntry6, @Nullable ExperienceTypeEntry experienceTypeEntry7, @Nullable ExperienceTypeEntry experienceTypeEntry8) {
        this.das = experienceTypeEntry;
        this.fds = experienceTypeEntry2;
        this.flex = experienceTypeEntry3;
        this.individual = experienceTypeEntry4;
        this.lrt = experienceTypeEntry5;
        this.other = experienceTypeEntry6;
        this.rds = experienceTypeEntry7;
        this.rhb = experienceTypeEntry8;
    }

    public static /* synthetic */ ExperienceTypesContent copy$default(ExperienceTypesContent experienceTypesContent, ExperienceTypeEntry experienceTypeEntry, ExperienceTypeEntry experienceTypeEntry2, ExperienceTypeEntry experienceTypeEntry3, ExperienceTypeEntry experienceTypeEntry4, ExperienceTypeEntry experienceTypeEntry5, ExperienceTypeEntry experienceTypeEntry6, ExperienceTypeEntry experienceTypeEntry7, ExperienceTypeEntry experienceTypeEntry8, int i, Object obj) {
        if ((i & 1) != 0) {
            experienceTypeEntry = experienceTypesContent.das;
        }
        if ((i & 2) != 0) {
            experienceTypeEntry2 = experienceTypesContent.fds;
        }
        if ((i & 4) != 0) {
            experienceTypeEntry3 = experienceTypesContent.flex;
        }
        if ((i & 8) != 0) {
            experienceTypeEntry4 = experienceTypesContent.individual;
        }
        if ((i & 16) != 0) {
            experienceTypeEntry5 = experienceTypesContent.lrt;
        }
        if ((i & 32) != 0) {
            experienceTypeEntry6 = experienceTypesContent.other;
        }
        if ((i & 64) != 0) {
            experienceTypeEntry7 = experienceTypesContent.rds;
        }
        if ((i & Barcode.ITF) != 0) {
            experienceTypeEntry8 = experienceTypesContent.rhb;
        }
        ExperienceTypeEntry experienceTypeEntry9 = experienceTypeEntry7;
        ExperienceTypeEntry experienceTypeEntry10 = experienceTypeEntry8;
        ExperienceTypeEntry experienceTypeEntry11 = experienceTypeEntry5;
        ExperienceTypeEntry experienceTypeEntry12 = experienceTypeEntry6;
        return experienceTypesContent.copy(experienceTypeEntry, experienceTypeEntry2, experienceTypeEntry3, experienceTypeEntry4, experienceTypeEntry11, experienceTypeEntry12, experienceTypeEntry9, experienceTypeEntry10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExperienceTypeEntry getDas() {
        return this.das;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExperienceTypeEntry getFds() {
        return this.fds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExperienceTypeEntry getFlex() {
        return this.flex;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ExperienceTypeEntry getIndividual() {
        return this.individual;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ExperienceTypeEntry getLrt() {
        return this.lrt;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ExperienceTypeEntry getOther() {
        return this.other;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ExperienceTypeEntry getRds() {
        return this.rds;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ExperienceTypeEntry getRhb() {
        return this.rhb;
    }

    @NotNull
    public final ExperienceTypesContent copy(@Nullable ExperienceTypeEntry das, @Nullable ExperienceTypeEntry fds, @Nullable ExperienceTypeEntry flex, @Nullable ExperienceTypeEntry individual, @Nullable ExperienceTypeEntry lrt, @Nullable ExperienceTypeEntry other, @Nullable ExperienceTypeEntry rds, @Nullable ExperienceTypeEntry rhb) {
        return new ExperienceTypesContent(das, fds, flex, individual, lrt, other, rds, rhb);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceTypesContent)) {
            return false;
        }
        ExperienceTypesContent experienceTypesContent = (ExperienceTypesContent) other;
        return Intrinsics.areEqual(this.das, experienceTypesContent.das) && Intrinsics.areEqual(this.fds, experienceTypesContent.fds) && Intrinsics.areEqual(this.flex, experienceTypesContent.flex) && Intrinsics.areEqual(this.individual, experienceTypesContent.individual) && Intrinsics.areEqual(this.lrt, experienceTypesContent.lrt) && Intrinsics.areEqual(this.other, experienceTypesContent.other) && Intrinsics.areEqual(this.rds, experienceTypesContent.rds) && Intrinsics.areEqual(this.rhb, experienceTypesContent.rhb);
    }

    @Nullable
    public final ExperienceTypeEntry getDas() {
        return this.das;
    }

    @Nullable
    public final ExperienceTypeEntry getFds() {
        return this.fds;
    }

    @Nullable
    public final ExperienceTypeEntry getFlex() {
        return this.flex;
    }

    @Nullable
    public final ExperienceTypeEntry getIndividual() {
        return this.individual;
    }

    @Nullable
    public final ExperienceTypeEntry getLrt() {
        return this.lrt;
    }

    @Nullable
    public final ExperienceTypeEntry getOther() {
        return this.other;
    }

    @Nullable
    public final ExperienceTypeEntry getRds() {
        return this.rds;
    }

    @Nullable
    public final ExperienceTypeEntry getRhb() {
        return this.rhb;
    }

    public int hashCode() {
        ExperienceTypeEntry experienceTypeEntry = this.das;
        int iHashCode = (experienceTypeEntry == null ? 0 : experienceTypeEntry.hashCode()) * 31;
        ExperienceTypeEntry experienceTypeEntry2 = this.fds;
        int iHashCode2 = (iHashCode + (experienceTypeEntry2 == null ? 0 : experienceTypeEntry2.hashCode())) * 31;
        ExperienceTypeEntry experienceTypeEntry3 = this.flex;
        int iHashCode3 = (iHashCode2 + (experienceTypeEntry3 == null ? 0 : experienceTypeEntry3.hashCode())) * 31;
        ExperienceTypeEntry experienceTypeEntry4 = this.individual;
        int iHashCode4 = (iHashCode3 + (experienceTypeEntry4 == null ? 0 : experienceTypeEntry4.hashCode())) * 31;
        ExperienceTypeEntry experienceTypeEntry5 = this.lrt;
        int iHashCode5 = (iHashCode4 + (experienceTypeEntry5 == null ? 0 : experienceTypeEntry5.hashCode())) * 31;
        ExperienceTypeEntry experienceTypeEntry6 = this.other;
        int iHashCode6 = (iHashCode5 + (experienceTypeEntry6 == null ? 0 : experienceTypeEntry6.hashCode())) * 31;
        ExperienceTypeEntry experienceTypeEntry7 = this.rds;
        int iHashCode7 = (iHashCode6 + (experienceTypeEntry7 == null ? 0 : experienceTypeEntry7.hashCode())) * 31;
        ExperienceTypeEntry experienceTypeEntry8 = this.rhb;
        return iHashCode7 + (experienceTypeEntry8 != null ? experienceTypeEntry8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceTypesContent(das=" + this.das + ", fds=" + this.fds + ", flex=" + this.flex + ", individual=" + this.individual + ", lrt=" + this.lrt + ", other=" + this.other + ", rds=" + this.rds + ", rhb=" + this.rhb + ")";
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent$ExperienceTypeEntry;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "experienceTypeTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "experienceTitle", "experienceSubtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExperienceTypeTitle", "()Ljava/lang/String;", "getExperienceTitle", "getExperienceSubtitle", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExperienceTypeEntry {

        @Nullable
        private final String experienceSubtitle;

        @Nullable
        private final String experienceTitle;

        @Nullable
        private final String experienceTypeTitle;

        public ExperienceTypeEntry(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.experienceTypeTitle = str;
            this.experienceTitle = str2;
            this.experienceSubtitle = str3;
        }

        public static /* synthetic */ ExperienceTypeEntry copy$default(ExperienceTypeEntry experienceTypeEntry, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = experienceTypeEntry.experienceTypeTitle;
            }
            if ((i & 2) != 0) {
                str2 = experienceTypeEntry.experienceTitle;
            }
            if ((i & 4) != 0) {
                str3 = experienceTypeEntry.experienceSubtitle;
            }
            return experienceTypeEntry.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExperienceTypeTitle() {
            return this.experienceTypeTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getExperienceTitle() {
            return this.experienceTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExperienceSubtitle() {
            return this.experienceSubtitle;
        }

        @NotNull
        public final ExperienceTypeEntry copy(@Nullable String experienceTypeTitle, @Nullable String experienceTitle, @Nullable String experienceSubtitle) {
            return new ExperienceTypeEntry(experienceTypeTitle, experienceTitle, experienceSubtitle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceTypeEntry)) {
                return false;
            }
            ExperienceTypeEntry experienceTypeEntry = (ExperienceTypeEntry) other;
            return Intrinsics.areEqual(this.experienceTypeTitle, experienceTypeEntry.experienceTypeTitle) && Intrinsics.areEqual(this.experienceTitle, experienceTypeEntry.experienceTitle) && Intrinsics.areEqual(this.experienceSubtitle, experienceTypeEntry.experienceSubtitle);
        }

        @Nullable
        public final String getExperienceSubtitle() {
            return this.experienceSubtitle;
        }

        @Nullable
        public final String getExperienceTitle() {
            return this.experienceTitle;
        }

        @Nullable
        public final String getExperienceTypeTitle() {
            return this.experienceTypeTitle;
        }

        public int hashCode() {
            String str = this.experienceTypeTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.experienceTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.experienceSubtitle;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExperienceTypeEntry(experienceTypeTitle=" + this.experienceTypeTitle + ", experienceTitle=" + this.experienceTitle + ", experienceSubtitle=" + this.experienceSubtitle + ")";
        }

        public /* synthetic */ ExperienceTypeEntry(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }
}
