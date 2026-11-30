package com.disney.wdpro.ma.orion.services.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/Park;", "", "id", "", "selected", "", "onboarded", "<init>", "(Ljava/lang/String;ZZ)V", "getId", "()Ljava/lang/String;", "getSelected", "()Z", "getOnboarded", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Park {

    @NotNull
    private final String id;
    private final boolean onboarded;
    private final boolean selected;

    public Park(@NotNull String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.selected = z;
        this.onboarded = z2;
    }

    public static /* synthetic */ Park copy$default(Park park, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = park.id;
        }
        if ((i & 2) != 0) {
            z = park.selected;
        }
        if ((i & 4) != 0) {
            z2 = park.onboarded;
        }
        return park.copy(str, z, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getOnboarded() {
        return this.onboarded;
    }

    @NotNull
    public final Park copy(@NotNull String id, boolean selected, boolean onboarded) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new Park(id, selected, onboarded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Park)) {
            return false;
        }
        Park park = (Park) other;
        return Intrinsics.areEqual(this.id, park.id) && this.selected == park.selected && this.onboarded == park.onboarded;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getOnboarded() {
        return this.onboarded;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.onboarded);
    }

    @NotNull
    public String toString() {
        return "Park(id=" + this.id + ", selected=" + this.selected + ", onboarded=" + this.onboarded + ")";
    }
}
