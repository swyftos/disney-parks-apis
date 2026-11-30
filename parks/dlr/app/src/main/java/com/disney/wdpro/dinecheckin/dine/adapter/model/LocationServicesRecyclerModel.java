package com.disney.wdpro.dinecheckin.dine.adapter.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J8\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000eR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "subtitle", "", "focusOnAccessibility", "matchParent", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "Z", "getFocusOnAccessibility", "setFocusOnAccessibility", "(Z)V", "getMatchParent", "setMatchParent", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationServicesRecyclerModel implements g {
    public static final int $stable = 8;
    private boolean focusOnAccessibility;
    private boolean matchParent;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public LocationServicesRecyclerModel(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        this.title = str;
        this.subtitle = str2;
        this.focusOnAccessibility = z;
        this.matchParent = z2;
    }

    public static /* synthetic */ LocationServicesRecyclerModel copy$default(LocationServicesRecyclerModel locationServicesRecyclerModel, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = locationServicesRecyclerModel.title;
        }
        if ((i & 2) != 0) {
            str2 = locationServicesRecyclerModel.subtitle;
        }
        if ((i & 4) != 0) {
            z = locationServicesRecyclerModel.focusOnAccessibility;
        }
        if ((i & 8) != 0) {
            z2 = locationServicesRecyclerModel.matchParent;
        }
        return locationServicesRecyclerModel.copy(str, str2, z, z2);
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

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMatchParent() {
        return this.matchParent;
    }

    @NotNull
    public final LocationServicesRecyclerModel copy(@NotNull String title, @NotNull String subtitle, boolean focusOnAccessibility, boolean matchParent) {
        Intrinsics.checkNotNullParameter(title, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new LocationServicesRecyclerModel(title, subtitle, focusOnAccessibility, matchParent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationServicesRecyclerModel)) {
            return false;
        }
        LocationServicesRecyclerModel locationServicesRecyclerModel = (LocationServicesRecyclerModel) other;
        return Intrinsics.areEqual(this.title, locationServicesRecyclerModel.title) && Intrinsics.areEqual(this.subtitle, locationServicesRecyclerModel.subtitle) && this.focusOnAccessibility == locationServicesRecyclerModel.focusOnAccessibility && this.matchParent == locationServicesRecyclerModel.matchParent;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    public final boolean getMatchParent() {
        return this.matchParent;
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
        return 2001;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.focusOnAccessibility)) * 31) + Boolean.hashCode(this.matchParent);
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    public final void setMatchParent(boolean z) {
        this.matchParent = z;
    }

    @NotNull
    public String toString() {
        return "LocationServicesRecyclerModel(title=" + this.title + ", subtitle=" + this.subtitle + ", focusOnAccessibility=" + this.focusOnAccessibility + ", matchParent=" + this.matchParent + ")";
    }

    public /* synthetic */ LocationServicesRecyclerModel(String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }
}
