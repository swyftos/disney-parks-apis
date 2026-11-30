package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/HourSegmentGroup;", "", "hourSegmentWindow", "Lcom/disney/wdpro/ma/orion/services/ea/models/HourSegmentWindow;", "inventorySlotsAvailability", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/InventorySlotAvailability;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/HourSegmentWindow;Ljava/util/List;)V", "getHourSegmentWindow", "()Lcom/disney/wdpro/ma/orion/services/ea/models/HourSegmentWindow;", "getInventorySlotsAvailability", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HourSegmentGroup {

    @NotNull
    private final HourSegmentWindow hourSegmentWindow;

    @NotNull
    private final List<InventorySlotAvailability> inventorySlotsAvailability;

    public HourSegmentGroup(@NotNull HourSegmentWindow hourSegmentWindow, @NotNull List<InventorySlotAvailability> list) {
        Intrinsics.checkNotNullParameter(hourSegmentWindow, "hourSegmentWindow");
        Intrinsics.checkNotNullParameter(list, "inventorySlotsAvailability");
        this.hourSegmentWindow = hourSegmentWindow;
        this.inventorySlotsAvailability = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HourSegmentGroup copy$default(HourSegmentGroup hourSegmentGroup, HourSegmentWindow hourSegmentWindow, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            hourSegmentWindow = hourSegmentGroup.hourSegmentWindow;
        }
        if ((i & 2) != 0) {
            list = hourSegmentGroup.inventorySlotsAvailability;
        }
        return hourSegmentGroup.copy(hourSegmentWindow, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HourSegmentWindow getHourSegmentWindow() {
        return this.hourSegmentWindow;
    }

    @NotNull
    public final List<InventorySlotAvailability> component2() {
        return this.inventorySlotsAvailability;
    }

    @NotNull
    public final HourSegmentGroup copy(@NotNull HourSegmentWindow hourSegmentWindow, @NotNull List<InventorySlotAvailability> inventorySlotsAvailability) {
        Intrinsics.checkNotNullParameter(hourSegmentWindow, "hourSegmentWindow");
        Intrinsics.checkNotNullParameter(inventorySlotsAvailability, "inventorySlotsAvailability");
        return new HourSegmentGroup(hourSegmentWindow, inventorySlotsAvailability);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HourSegmentGroup)) {
            return false;
        }
        HourSegmentGroup hourSegmentGroup = (HourSegmentGroup) other;
        return Intrinsics.areEqual(this.hourSegmentWindow, hourSegmentGroup.hourSegmentWindow) && Intrinsics.areEqual(this.inventorySlotsAvailability, hourSegmentGroup.inventorySlotsAvailability);
    }

    @NotNull
    public final HourSegmentWindow getHourSegmentWindow() {
        return this.hourSegmentWindow;
    }

    @NotNull
    public final List<InventorySlotAvailability> getInventorySlotsAvailability() {
        return this.inventorySlotsAvailability;
    }

    public int hashCode() {
        return (this.hourSegmentWindow.hashCode() * 31) + this.inventorySlotsAvailability.hashCode();
    }

    @NotNull
    public String toString() {
        return "HourSegmentGroup(hourSegmentWindow=" + this.hourSegmentWindow + ", inventorySlotsAvailability=" + this.inventorySlotsAvailability + ")";
    }
}
