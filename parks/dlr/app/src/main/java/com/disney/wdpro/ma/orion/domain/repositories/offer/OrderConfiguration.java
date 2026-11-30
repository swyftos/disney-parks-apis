package com.disney.wdpro.ma.orion.domain.repositories.offer;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrderConfiguration;", "Landroid/os/Parcelable;", "ea", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/EAOrderConfig;", "gp", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/GPOrderConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/EAOrderConfig;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/GPOrderConfig;)V", "getEa", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/EAOrderConfig;", "getGp", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/GPOrderConfig;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderConfiguration implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrderConfiguration> CREATOR = new Creator();

    @Nullable
    private final EAOrderConfig ea;

    @Nullable
    private final GPOrderConfig gp;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrderConfiguration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderConfiguration createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrderConfiguration(parcel.readInt() == 0 ? null : EAOrderConfig.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? GPOrderConfig.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderConfiguration[] newArray(int i) {
            return new OrderConfiguration[i];
        }
    }

    public OrderConfiguration(@Nullable EAOrderConfig eAOrderConfig, @Nullable GPOrderConfig gPOrderConfig) {
        this.ea = eAOrderConfig;
        this.gp = gPOrderConfig;
    }

    public static /* synthetic */ OrderConfiguration copy$default(OrderConfiguration orderConfiguration, EAOrderConfig eAOrderConfig, GPOrderConfig gPOrderConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            eAOrderConfig = orderConfiguration.ea;
        }
        if ((i & 2) != 0) {
            gPOrderConfig = orderConfiguration.gp;
        }
        return orderConfiguration.copy(eAOrderConfig, gPOrderConfig);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EAOrderConfig getEa() {
        return this.ea;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GPOrderConfig getGp() {
        return this.gp;
    }

    @NotNull
    public final OrderConfiguration copy(@Nullable EAOrderConfig ea, @Nullable GPOrderConfig gp) {
        return new OrderConfiguration(ea, gp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderConfiguration)) {
            return false;
        }
        OrderConfiguration orderConfiguration = (OrderConfiguration) other;
        return Intrinsics.areEqual(this.ea, orderConfiguration.ea) && Intrinsics.areEqual(this.gp, orderConfiguration.gp);
    }

    @Nullable
    public final EAOrderConfig getEa() {
        return this.ea;
    }

    @Nullable
    public final GPOrderConfig getGp() {
        return this.gp;
    }

    public int hashCode() {
        EAOrderConfig eAOrderConfig = this.ea;
        int iHashCode = (eAOrderConfig == null ? 0 : eAOrderConfig.hashCode()) * 31;
        GPOrderConfig gPOrderConfig = this.gp;
        return iHashCode + (gPOrderConfig != null ? gPOrderConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderConfiguration(ea=" + this.ea + ", gp=" + this.gp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EAOrderConfig eAOrderConfig = this.ea;
        if (eAOrderConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            eAOrderConfig.writeToParcel(dest, flags);
        }
        GPOrderConfig gPOrderConfig = this.gp;
        if (gPOrderConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gPOrderConfig.writeToParcel(dest, flags);
        }
    }
}
