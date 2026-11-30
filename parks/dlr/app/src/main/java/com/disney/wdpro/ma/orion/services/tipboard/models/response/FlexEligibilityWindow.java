package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityWindow;", "", "time", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime;", "guestIds", "", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime;Ljava/util/List;)V", "getTime", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime;", "getGuestIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FlexEligibilityWindow {

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final FlexEligibilityTime time;

    public FlexEligibilityWindow(@Nullable FlexEligibilityTime flexEligibilityTime, @Nullable List<String> list) {
        this.time = flexEligibilityTime;
        this.guestIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlexEligibilityWindow copy$default(FlexEligibilityWindow flexEligibilityWindow, FlexEligibilityTime flexEligibilityTime, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            flexEligibilityTime = flexEligibilityWindow.time;
        }
        if ((i & 2) != 0) {
            list = flexEligibilityWindow.guestIds;
        }
        return flexEligibilityWindow.copy(flexEligibilityTime, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FlexEligibilityTime getTime() {
        return this.time;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    public final FlexEligibilityWindow copy(@Nullable FlexEligibilityTime time, @Nullable List<String> guestIds) {
        return new FlexEligibilityWindow(time, guestIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexEligibilityWindow)) {
            return false;
        }
        FlexEligibilityWindow flexEligibilityWindow = (FlexEligibilityWindow) other;
        return Intrinsics.areEqual(this.time, flexEligibilityWindow.time) && Intrinsics.areEqual(this.guestIds, flexEligibilityWindow.guestIds);
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final FlexEligibilityTime getTime() {
        return this.time;
    }

    public int hashCode() {
        FlexEligibilityTime flexEligibilityTime = this.time;
        int iHashCode = (flexEligibilityTime == null ? 0 : flexEligibilityTime.hashCode()) * 31;
        List<String> list = this.guestIds;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlexEligibilityWindow(time=" + this.time + ", guestIds=" + this.guestIds + ")";
    }
}
