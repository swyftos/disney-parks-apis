package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubMenuItem;", "", "icon", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;)V", "getIcon", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubMenuItem {
    private final ImageDefinition icon;
    private final CTA moduleCta;

    public static /* synthetic */ HubMenuItem copy$default(HubMenuItem hubMenuItem, ImageDefinition imageDefinition, CTA cta, int i, Object obj) {
        if ((i & 1) != 0) {
            imageDefinition = hubMenuItem.icon;
        }
        if ((i & 2) != 0) {
            cta = hubMenuItem.moduleCta;
        }
        return hubMenuItem.copy(imageDefinition, cta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageDefinition getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    public final HubMenuItem copy(ImageDefinition icon, CTA moduleCta) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(moduleCta, "moduleCta");
        return new HubMenuItem(icon, moduleCta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubMenuItem)) {
            return false;
        }
        HubMenuItem hubMenuItem = (HubMenuItem) other;
        return Intrinsics.areEqual(this.icon, hubMenuItem.icon) && Intrinsics.areEqual(this.moduleCta, hubMenuItem.moduleCta);
    }

    public int hashCode() {
        return (this.icon.hashCode() * 31) + this.moduleCta.hashCode();
    }

    public String toString() {
        return "HubMenuItem(icon=" + this.icon + ", moduleCta=" + this.moduleCta + ')';
    }

    public HubMenuItem(ImageDefinition imageDefinition, CTA cta) {
        Intrinsics.checkNotNullParameter(imageDefinition, "icon");
        Intrinsics.checkNotNullParameter(cta, "moduleCta");
        this.icon = imageDefinition;
        this.moduleCta = cta;
    }

    public final ImageDefinition getIcon() {
        return this.icon;
    }

    public final CTA getModuleCta() {
        return this.moduleCta;
    }
}
