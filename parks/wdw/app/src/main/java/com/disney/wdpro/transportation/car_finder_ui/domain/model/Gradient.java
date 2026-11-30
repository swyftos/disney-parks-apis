package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/Gradient;", "", "darkerColor", "", "lighterColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDarkerColor", "()Ljava/lang/String;", "getLighterColor", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class Gradient {

    @NotNull
    private final String darkerColor;

    @NotNull
    private final String lighterColor;

    public Gradient(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "darkerColor");
        Intrinsics.checkNotNullParameter(str2, "lighterColor");
        this.darkerColor = str;
        this.lighterColor = str2;
    }

    public static /* synthetic */ Gradient copy$default(Gradient gradient, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = gradient.getDarkerColor();
        }
        if ((i & 2) != 0) {
            str2 = gradient.getLighterColor();
        }
        return gradient.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return getDarkerColor();
    }

    @NotNull
    public final String component2() {
        return getLighterColor();
    }

    @NotNull
    public final Gradient copy(@NotNull String darkerColor, @NotNull String lighterColor) {
        Intrinsics.checkNotNullParameter(darkerColor, "darkerColor");
        Intrinsics.checkNotNullParameter(lighterColor, "lighterColor");
        return new Gradient(darkerColor, lighterColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gradient)) {
            return false;
        }
        Gradient gradient = (Gradient) other;
        return Intrinsics.areEqual(getDarkerColor(), gradient.getDarkerColor()) && Intrinsics.areEqual(getLighterColor(), gradient.getLighterColor());
    }

    @NotNull
    public String getDarkerColor() {
        return this.darkerColor;
    }

    @NotNull
    public String getLighterColor() {
        return this.lighterColor;
    }

    public int hashCode() {
        return (getDarkerColor().hashCode() * 31) + getLighterColor().hashCode();
    }

    @NotNull
    public String toString() {
        return "Gradient(darkerColor=" + getDarkerColor() + ", lighterColor=" + getLighterColor() + ")";
    }
}
