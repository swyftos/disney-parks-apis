package com.disney.wdpro.hawkeye.ui.hub.party;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/a;", "Landroidx/lifecycle/r1;", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcv/b;", "selectedProductTypeId", "", "isLinked", "", "s", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcv/b;Z)V", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/a$a;", "_mediaTypeSelectedLiveData", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "r", "()Landroidx/lifecycle/m0;", "mediaTypeSelectedLiveData", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<MAConsumeOnceEvent<MediaTypeSelection>> _mediaTypeSelectedLiveData = new r0<>();

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.party.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/a$a;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcv/b;", "selectedProductTypeId", "", "isLinked", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcv/b;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "a", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcv/b;", "b", "()Lcv/b;", "Z", "c", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MediaTypeSelection {
        public static final int $stable = 8;

        @NotNull
        private final HawkeyeHubGuest guest;
        private final boolean isLinked;

        @NotNull
        private final cv.b selectedProductTypeId;

        public MediaTypeSelection(@NotNull HawkeyeHubGuest hawkeyeHubGuest, @NotNull cv.b bVar, boolean z) {
            Intrinsics.checkNotNullParameter(hawkeyeHubGuest, ParkReservationModuleDTO.GUEST_KEY);
            Intrinsics.checkNotNullParameter(bVar, "selectedProductTypeId");
            this.guest = hawkeyeHubGuest;
            this.selectedProductTypeId = bVar;
            this.isLinked = z;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeHubGuest getGuest() {
            return this.guest;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final cv.b getSelectedProductTypeId() {
            return this.selectedProductTypeId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsLinked() {
            return this.isLinked;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaTypeSelection)) {
                return false;
            }
            MediaTypeSelection mediaTypeSelection = (MediaTypeSelection) other;
            return Intrinsics.areEqual(this.guest, mediaTypeSelection.guest) && this.selectedProductTypeId == mediaTypeSelection.selectedProductTypeId && this.isLinked == mediaTypeSelection.isLinked;
        }

        public int hashCode() {
            return (((this.guest.hashCode() * 31) + this.selectedProductTypeId.hashCode()) * 31) + Boolean.hashCode(this.isLinked);
        }

        @NotNull
        public String toString() {
            return "MediaTypeSelection(guest=" + this.guest + ", selectedProductTypeId=" + this.selectedProductTypeId + ", isLinked=" + this.isLinked + ")";
        }
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<MediaTypeSelection>> r() {
        return this._mediaTypeSelectedLiveData;
    }

    public final void s(@NotNull HawkeyeHubGuest guest, @NotNull cv.b selectedProductTypeId, boolean isLinked) {
        Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
        Intrinsics.checkNotNullParameter(selectedProductTypeId, "selectedProductTypeId");
        this._mediaTypeSelectedLiveData.setValue(new MAConsumeOnceEvent(new MediaTypeSelection(guest, selectedProductTypeId, isLinked)));
    }
}
