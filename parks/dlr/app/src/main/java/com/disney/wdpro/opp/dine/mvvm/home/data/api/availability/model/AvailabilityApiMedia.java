package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "label", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiLabel;", "highlight", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiHighlight;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiLabel;Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiHighlight;)V", "getLabel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiLabel;", "getHighlight", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiHighlight;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvailabilityApiMedia implements OppSerializable {
    public static final int $stable = 0;

    @Nullable
    private final AvailabilityApiHighlight highlight;

    @Nullable
    private final AvailabilityApiLabel label;

    public AvailabilityApiMedia(@Nullable AvailabilityApiLabel availabilityApiLabel, @Nullable AvailabilityApiHighlight availabilityApiHighlight) {
        this.label = availabilityApiLabel;
        this.highlight = availabilityApiHighlight;
    }

    public static /* synthetic */ AvailabilityApiMedia copy$default(AvailabilityApiMedia availabilityApiMedia, AvailabilityApiLabel availabilityApiLabel, AvailabilityApiHighlight availabilityApiHighlight, int i, Object obj) {
        if ((i & 1) != 0) {
            availabilityApiLabel = availabilityApiMedia.label;
        }
        if ((i & 2) != 0) {
            availabilityApiHighlight = availabilityApiMedia.highlight;
        }
        return availabilityApiMedia.copy(availabilityApiLabel, availabilityApiHighlight);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AvailabilityApiLabel getLabel() {
        return this.label;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AvailabilityApiHighlight getHighlight() {
        return this.highlight;
    }

    @NotNull
    public final AvailabilityApiMedia copy(@Nullable AvailabilityApiLabel label, @Nullable AvailabilityApiHighlight highlight) {
        return new AvailabilityApiMedia(label, highlight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityApiMedia)) {
            return false;
        }
        AvailabilityApiMedia availabilityApiMedia = (AvailabilityApiMedia) other;
        return Intrinsics.areEqual(this.label, availabilityApiMedia.label) && Intrinsics.areEqual(this.highlight, availabilityApiMedia.highlight);
    }

    @Nullable
    public final AvailabilityApiHighlight getHighlight() {
        return this.highlight;
    }

    @Nullable
    public final AvailabilityApiLabel getLabel() {
        return this.label;
    }

    public int hashCode() {
        AvailabilityApiLabel availabilityApiLabel = this.label;
        int iHashCode = (availabilityApiLabel == null ? 0 : availabilityApiLabel.hashCode()) * 31;
        AvailabilityApiHighlight availabilityApiHighlight = this.highlight;
        return iHashCode + (availabilityApiHighlight != null ? availabilityApiHighlight.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AvailabilityApiMedia(label=" + this.label + ", highlight=" + this.highlight + ")";
    }
}
