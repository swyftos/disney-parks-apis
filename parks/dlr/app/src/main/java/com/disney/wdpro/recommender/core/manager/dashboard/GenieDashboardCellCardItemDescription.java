package com.disney.wdpro.recommender.core.manager.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieDashboardCellCardItemDescription;", "", "title", "", "subtitle", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GenieDashboardCellCardItemDescription {
    public static final int $stable = 0;

    @Nullable
    private final String accessibility;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    public GenieDashboardCellCardItemDescription() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GenieDashboardCellCardItemDescription copy$default(GenieDashboardCellCardItemDescription genieDashboardCellCardItemDescription, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = genieDashboardCellCardItemDescription.title;
        }
        if ((i & 2) != 0) {
            str2 = genieDashboardCellCardItemDescription.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = genieDashboardCellCardItemDescription.accessibility;
        }
        return genieDashboardCellCardItemDescription.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final GenieDashboardCellCardItemDescription copy(@Nullable String title, @Nullable String subtitle, @Nullable String accessibility) {
        return new GenieDashboardCellCardItemDescription(title, subtitle, accessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenieDashboardCellCardItemDescription)) {
            return false;
        }
        GenieDashboardCellCardItemDescription genieDashboardCellCardItemDescription = (GenieDashboardCellCardItemDescription) other;
        return Intrinsics.areEqual(this.title, genieDashboardCellCardItemDescription.title) && Intrinsics.areEqual(this.subtitle, genieDashboardCellCardItemDescription.subtitle) && Intrinsics.areEqual(this.accessibility, genieDashboardCellCardItemDescription.accessibility);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibility;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GenieDashboardCellCardItemDescription(title=" + this.title + ", subtitle=" + this.subtitle + ", accessibility=" + this.accessibility + ")";
    }

    public GenieDashboardCellCardItemDescription(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.title = str;
        this.subtitle = str2;
        this.accessibility = str3;
    }

    public /* synthetic */ GenieDashboardCellCardItemDescription(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
