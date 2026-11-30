package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Strings;", "", "carFinder", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ScreenContentNew;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ScreenContentNew;)V", "getCarFinder", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ScreenContentNew;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class Strings {

    @Nullable
    private final ScreenContentNew carFinder;

    /* JADX WARN: Illegal instructions before constructor call */
    public Strings() {
        ScreenContentNew screenContentNew = null;
        this(screenContentNew, 1, screenContentNew);
    }

    public static /* synthetic */ Strings copy$default(Strings strings, ScreenContentNew screenContentNew, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            screenContentNew = strings.getCarFinder();
        }
        return strings.copy(screenContentNew);
    }

    @Nullable
    public final ScreenContentNew component1() {
        return getCarFinder();
    }

    @NotNull
    public final Strings copy(@Nullable ScreenContentNew carFinder) {
        return new Strings(carFinder);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Strings) && Intrinsics.areEqual(getCarFinder(), ((Strings) other).getCarFinder());
    }

    @Nullable
    public ScreenContentNew getCarFinder() {
        return this.carFinder;
    }

    public int hashCode() {
        if (getCarFinder() == null) {
            return 0;
        }
        return getCarFinder().hashCode();
    }

    @NotNull
    public String toString() {
        return "Strings(carFinder=" + getCarFinder() + ")";
    }

    public Strings(@Nullable ScreenContentNew screenContentNew) {
        this.carFinder = screenContentNew;
    }

    public /* synthetic */ Strings(ScreenContentNew screenContentNew, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : screenContentNew);
    }
}
