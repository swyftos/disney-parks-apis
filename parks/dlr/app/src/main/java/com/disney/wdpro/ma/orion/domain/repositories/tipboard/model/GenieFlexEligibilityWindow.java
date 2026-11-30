package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityWindow;", "", "time", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime;", EADetailsManagerImpl.GUEST_IDS, "", "", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime;Ljava/util/List;)V", "getTime", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime;", "getGuestIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GenieFlexEligibilityWindow {

    @NotNull
    private final List<String> guestIds;

    @Nullable
    private final GenieFlexEligibilityTime time;

    public GenieFlexEligibilityWindow(@Nullable GenieFlexEligibilityTime genieFlexEligibilityTime, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, EADetailsManagerImpl.GUEST_IDS);
        this.time = genieFlexEligibilityTime;
        this.guestIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenieFlexEligibilityWindow copy$default(GenieFlexEligibilityWindow genieFlexEligibilityWindow, GenieFlexEligibilityTime genieFlexEligibilityTime, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            genieFlexEligibilityTime = genieFlexEligibilityWindow.time;
        }
        if ((i & 2) != 0) {
            list = genieFlexEligibilityWindow.guestIds;
        }
        return genieFlexEligibilityWindow.copy(genieFlexEligibilityTime, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GenieFlexEligibilityTime getTime() {
        return this.time;
    }

    @NotNull
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    public final GenieFlexEligibilityWindow copy(@Nullable GenieFlexEligibilityTime time, @NotNull List<String> guestIds) {
        Intrinsics.checkNotNullParameter(guestIds, EADetailsManagerImpl.GUEST_IDS);
        return new GenieFlexEligibilityWindow(time, guestIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenieFlexEligibilityWindow)) {
            return false;
        }
        GenieFlexEligibilityWindow genieFlexEligibilityWindow = (GenieFlexEligibilityWindow) other;
        return Intrinsics.areEqual(this.time, genieFlexEligibilityWindow.time) && Intrinsics.areEqual(this.guestIds, genieFlexEligibilityWindow.guestIds);
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final GenieFlexEligibilityTime getTime() {
        return this.time;
    }

    public int hashCode() {
        GenieFlexEligibilityTime genieFlexEligibilityTime = this.time;
        return ((genieFlexEligibilityTime == null ? 0 : genieFlexEligibilityTime.hashCode()) * 31) + this.guestIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "GenieFlexEligibilityWindow(time=" + this.time + ", guestIds=" + this.guestIds + ")";
    }
}
