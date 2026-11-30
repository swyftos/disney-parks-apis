package com.disney.wdpro.dinecheckin.dine.adapter.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J`\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0010J\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b\b\u0010\u0017R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010(\u001a\u0004\b\t\u0010\u0017\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010*R\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010(\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010*¨\u0006/"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "subtitle", "preciseTitle", "preciseSubtitle", "", "isPreciseLocationEnabled", "isCourseLocationEnabled", "focusOnAccessibility", "matchParent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "getPreciseTitle", "getPreciseSubtitle", "Z", "setCourseLocationEnabled", "(Z)V", "getFocusOnAccessibility", "setFocusOnAccessibility", "getMatchParent", "setMatchParent", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PreciseLocationServicesRecyclerModel implements g {
    public static final int $stable = 8;
    private boolean focusOnAccessibility;
    private boolean isCourseLocationEnabled;
    private final boolean isPreciseLocationEnabled;
    private boolean matchParent;

    @NotNull
    private final String preciseSubtitle;

    @NotNull
    private final String preciseTitle;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public PreciseLocationServicesRecyclerModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(str3, "preciseTitle");
        Intrinsics.checkNotNullParameter(str4, "preciseSubtitle");
        this.title = str;
        this.subtitle = str2;
        this.preciseTitle = str3;
        this.preciseSubtitle = str4;
        this.isPreciseLocationEnabled = z;
        this.isCourseLocationEnabled = z2;
        this.focusOnAccessibility = z3;
        this.matchParent = z4;
    }

    public static /* synthetic */ PreciseLocationServicesRecyclerModel copy$default(PreciseLocationServicesRecyclerModel preciseLocationServicesRecyclerModel, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preciseLocationServicesRecyclerModel.title;
        }
        if ((i & 2) != 0) {
            str2 = preciseLocationServicesRecyclerModel.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = preciseLocationServicesRecyclerModel.preciseTitle;
        }
        if ((i & 8) != 0) {
            str4 = preciseLocationServicesRecyclerModel.preciseSubtitle;
        }
        if ((i & 16) != 0) {
            z = preciseLocationServicesRecyclerModel.isPreciseLocationEnabled;
        }
        if ((i & 32) != 0) {
            z2 = preciseLocationServicesRecyclerModel.isCourseLocationEnabled;
        }
        if ((i & 64) != 0) {
            z3 = preciseLocationServicesRecyclerModel.focusOnAccessibility;
        }
        if ((i & 128) != 0) {
            z4 = preciseLocationServicesRecyclerModel.matchParent;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z;
        boolean z8 = z2;
        return preciseLocationServicesRecyclerModel.copy(str, str2, str3, str4, z7, z8, z5, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreciseTitle() {
        return this.preciseTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPreciseSubtitle() {
        return this.preciseSubtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsPreciseLocationEnabled() {
        return this.isPreciseLocationEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsCourseLocationEnabled() {
        return this.isCourseLocationEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getMatchParent() {
        return this.matchParent;
    }

    @NotNull
    public final PreciseLocationServicesRecyclerModel copy(@NotNull String title, @NotNull String subtitle, @NotNull String preciseTitle, @NotNull String preciseSubtitle, boolean isPreciseLocationEnabled, boolean isCourseLocationEnabled, boolean focusOnAccessibility, boolean matchParent) {
        Intrinsics.checkNotNullParameter(title, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(preciseTitle, "preciseTitle");
        Intrinsics.checkNotNullParameter(preciseSubtitle, "preciseSubtitle");
        return new PreciseLocationServicesRecyclerModel(title, subtitle, preciseTitle, preciseSubtitle, isPreciseLocationEnabled, isCourseLocationEnabled, focusOnAccessibility, matchParent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreciseLocationServicesRecyclerModel)) {
            return false;
        }
        PreciseLocationServicesRecyclerModel preciseLocationServicesRecyclerModel = (PreciseLocationServicesRecyclerModel) other;
        return Intrinsics.areEqual(this.title, preciseLocationServicesRecyclerModel.title) && Intrinsics.areEqual(this.subtitle, preciseLocationServicesRecyclerModel.subtitle) && Intrinsics.areEqual(this.preciseTitle, preciseLocationServicesRecyclerModel.preciseTitle) && Intrinsics.areEqual(this.preciseSubtitle, preciseLocationServicesRecyclerModel.preciseSubtitle) && this.isPreciseLocationEnabled == preciseLocationServicesRecyclerModel.isPreciseLocationEnabled && this.isCourseLocationEnabled == preciseLocationServicesRecyclerModel.isCourseLocationEnabled && this.focusOnAccessibility == preciseLocationServicesRecyclerModel.focusOnAccessibility && this.matchParent == preciseLocationServicesRecyclerModel.matchParent;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    public final boolean getMatchParent() {
        return this.matchParent;
    }

    @NotNull
    public final String getPreciseSubtitle() {
        return this.preciseSubtitle;
    }

    @NotNull
    public final String getPreciseTitle() {
        return this.preciseTitle;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return 2008;
    }

    public int hashCode() {
        return (((((((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.preciseTitle.hashCode()) * 31) + this.preciseSubtitle.hashCode()) * 31) + Boolean.hashCode(this.isPreciseLocationEnabled)) * 31) + Boolean.hashCode(this.isCourseLocationEnabled)) * 31) + Boolean.hashCode(this.focusOnAccessibility)) * 31) + Boolean.hashCode(this.matchParent);
    }

    public final boolean isCourseLocationEnabled() {
        return this.isCourseLocationEnabled;
    }

    public final boolean isPreciseLocationEnabled() {
        return this.isPreciseLocationEnabled;
    }

    public final void setCourseLocationEnabled(boolean z) {
        this.isCourseLocationEnabled = z;
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    public final void setMatchParent(boolean z) {
        this.matchParent = z;
    }

    @NotNull
    public String toString() {
        return "PreciseLocationServicesRecyclerModel(title=" + this.title + ", subtitle=" + this.subtitle + ", preciseTitle=" + this.preciseTitle + ", preciseSubtitle=" + this.preciseSubtitle + ", isPreciseLocationEnabled=" + this.isPreciseLocationEnabled + ", isCourseLocationEnabled=" + this.isCourseLocationEnabled + ", focusOnAccessibility=" + this.focusOnAccessibility + ", matchParent=" + this.matchParent + ")";
    }

    public /* synthetic */ PreciseLocationServicesRecyclerModel(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, z, z2, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? false : z4);
    }
}
