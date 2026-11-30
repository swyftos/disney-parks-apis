package com.disney.wdpro.support.views;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HyperionColor.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionColor;", "", Bus.DEFAULT_IDENTIFIER, "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "disabled", "(III)V", "getActive", "()I", "getDefault", "getDisabled", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HyperionColor {
    private final int active;
    private final int default;
    private final int disabled;

    public HyperionColor() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ HyperionColor copy$default(HyperionColor hyperionColor, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = hyperionColor.default;
        }
        if ((i4 & 2) != 0) {
            i2 = hyperionColor.active;
        }
        if ((i4 & 4) != 0) {
            i3 = hyperionColor.disabled;
        }
        return hyperionColor.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDisabled() {
        return this.disabled;
    }

    public final HyperionColor copy(int i, int active, int disabled) {
        return new HyperionColor(i, active, disabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HyperionColor)) {
            return false;
        }
        HyperionColor hyperionColor = (HyperionColor) other;
        return this.default == hyperionColor.default && this.active == hyperionColor.active && this.disabled == hyperionColor.disabled;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.default) * 31) + Integer.hashCode(this.active)) * 31) + Integer.hashCode(this.disabled);
    }

    public String toString() {
        return "HyperionColor(default=" + this.default + ", active=" + this.active + ", disabled=" + this.disabled + ')';
    }

    public HyperionColor(int i, int i2, int i3) {
        this.default = i;
        this.active = i2;
        this.disabled = i3;
    }

    public /* synthetic */ HyperionColor(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public final int getActive() {
        return this.active;
    }

    public final int getDefault() {
        return this.default;
    }

    public final int getDisabled() {
        return this.disabled;
    }
}
