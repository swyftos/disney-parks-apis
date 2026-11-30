package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubMenuItem;", "", CBSpecialEventsConstants.ICON, "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;)V", "getIcon", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HubMenuItem {
    public static final int $stable = 8;

    @NotNull
    private final ImageDefinition icon;

    @NotNull
    private final CTA moduleCta;

    @JsonCreator
    public HubMenuItem(@JsonProperty(CBSpecialEventsConstants.ICON) @NotNull ImageDefinition imageDefinition, @JsonProperty("moduleCta") @NotNull CTA cta) {
        Intrinsics.checkNotNullParameter(imageDefinition, CBSpecialEventsConstants.ICON);
        Intrinsics.checkNotNullParameter(cta, "moduleCta");
        this.icon = imageDefinition;
        this.moduleCta = cta;
    }

    public static /* synthetic */ HubMenuItem copy$default(HubMenuItem hubMenuItem, ImageDefinition imageDefinition, CTA cta, int i, Object obj) {
        if ((i & 1) != 0) {
            imageDefinition = hubMenuItem.icon;
        }
        if ((i & 2) != 0) {
            cta = hubMenuItem.moduleCta;
        }
        return hubMenuItem.copy(imageDefinition, cta);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageDefinition getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @NotNull
    public final HubMenuItem copy(@JsonProperty(CBSpecialEventsConstants.ICON) @NotNull ImageDefinition icon, @JsonProperty("moduleCta") @NotNull CTA moduleCta) {
        Intrinsics.checkNotNullParameter(icon, CBSpecialEventsConstants.ICON);
        Intrinsics.checkNotNullParameter(moduleCta, "moduleCta");
        return new HubMenuItem(icon, moduleCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubMenuItem)) {
            return false;
        }
        HubMenuItem hubMenuItem = (HubMenuItem) other;
        return Intrinsics.areEqual(this.icon, hubMenuItem.icon) && Intrinsics.areEqual(this.moduleCta, hubMenuItem.moduleCta);
    }

    @NotNull
    public final ImageDefinition getIcon() {
        return this.icon;
    }

    @NotNull
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    public int hashCode() {
        return (this.icon.hashCode() * 31) + this.moduleCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "HubMenuItem(icon=" + this.icon + ", moduleCta=" + this.moduleCta + ")";
    }
}
