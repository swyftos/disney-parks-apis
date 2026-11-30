package com.disney.wdpro.opp.dine.mvvm.home.data.db.entities;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "label", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityLabel;", "highlight", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityHighlight;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityLabel;Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityHighlight;)V", "getLabel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityLabel;", "getHighlight", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityHighlight;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DBAvailabilityMedia {
    public static final int $stable = 0;

    @NotNull
    private final DBAvailabilityHighlight highlight;

    @NotNull
    private final DBAvailabilityLabel label;

    /* JADX WARN: Multi-variable type inference failed */
    public DBAvailabilityMedia() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ DBAvailabilityMedia copy$default(DBAvailabilityMedia dBAvailabilityMedia, DBAvailabilityLabel dBAvailabilityLabel, DBAvailabilityHighlight dBAvailabilityHighlight, int i, Object obj) {
        if ((i & 1) != 0) {
            dBAvailabilityLabel = dBAvailabilityMedia.label;
        }
        if ((i & 2) != 0) {
            dBAvailabilityHighlight = dBAvailabilityMedia.highlight;
        }
        return dBAvailabilityMedia.copy(dBAvailabilityLabel, dBAvailabilityHighlight);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DBAvailabilityLabel getLabel() {
        return this.label;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DBAvailabilityHighlight getHighlight() {
        return this.highlight;
    }

    @NotNull
    public final DBAvailabilityMedia copy(@NotNull DBAvailabilityLabel label, @NotNull DBAvailabilityHighlight highlight) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(highlight, "highlight");
        return new DBAvailabilityMedia(label, highlight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBAvailabilityMedia)) {
            return false;
        }
        DBAvailabilityMedia dBAvailabilityMedia = (DBAvailabilityMedia) other;
        return Intrinsics.areEqual(this.label, dBAvailabilityMedia.label) && Intrinsics.areEqual(this.highlight, dBAvailabilityMedia.highlight);
    }

    @NotNull
    public final DBAvailabilityHighlight getHighlight() {
        return this.highlight;
    }

    @NotNull
    public final DBAvailabilityLabel getLabel() {
        return this.label;
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.highlight.hashCode();
    }

    @NotNull
    public String toString() {
        return "DBAvailabilityMedia(label=" + this.label + ", highlight=" + this.highlight + ")";
    }

    public DBAvailabilityMedia(@NotNull DBAvailabilityLabel dBAvailabilityLabel, @NotNull DBAvailabilityHighlight dBAvailabilityHighlight) {
        Intrinsics.checkNotNullParameter(dBAvailabilityLabel, "label");
        Intrinsics.checkNotNullParameter(dBAvailabilityHighlight, "highlight");
        this.label = dBAvailabilityLabel;
        this.highlight = dBAvailabilityHighlight;
    }

    public /* synthetic */ DBAvailabilityMedia(DBAvailabilityLabel dBAvailabilityLabel, DBAvailabilityHighlight dBAvailabilityHighlight, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new DBAvailabilityLabel(null, null, null, null, 15, null) : dBAvailabilityLabel, (i & 2) != 0 ? new DBAvailabilityHighlight(null, 1, null) : dBAvailabilityHighlight);
    }
}
