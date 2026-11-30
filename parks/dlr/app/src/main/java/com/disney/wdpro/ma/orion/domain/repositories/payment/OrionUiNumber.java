package com.disney.wdpro.ma.orion.domain.repositories.payment;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionUiNumber;", "Landroid/os/Parcelable;", "rawValue", "", "displayValue", "", "<init>", "(FLjava/lang/String;)V", "getRawValue", "()F", "getDisplayValue", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionUiNumber implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionUiNumber> CREATOR = new Creator();

    @NotNull
    private final String displayValue;
    private final float rawValue;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionUiNumber> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionUiNumber createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionUiNumber(parcel.readFloat(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionUiNumber[] newArray(int i) {
            return new OrionUiNumber[i];
        }
    }

    public OrionUiNumber(float f, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "displayValue");
        this.rawValue = f;
        this.displayValue = str;
    }

    public static /* synthetic */ OrionUiNumber copy$default(OrionUiNumber orionUiNumber, float f, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            f = orionUiNumber.rawValue;
        }
        if ((i & 2) != 0) {
            str = orionUiNumber.displayValue;
        }
        return orionUiNumber.copy(f, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getRawValue() {
        return this.rawValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayValue() {
        return this.displayValue;
    }

    @NotNull
    public final OrionUiNumber copy(float rawValue, @NotNull String displayValue) {
        Intrinsics.checkNotNullParameter(displayValue, "displayValue");
        return new OrionUiNumber(rawValue, displayValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionUiNumber)) {
            return false;
        }
        OrionUiNumber orionUiNumber = (OrionUiNumber) other;
        return Float.compare(this.rawValue, orionUiNumber.rawValue) == 0 && Intrinsics.areEqual(this.displayValue, orionUiNumber.displayValue);
    }

    @NotNull
    public final String getDisplayValue() {
        return this.displayValue;
    }

    public final float getRawValue() {
        return this.rawValue;
    }

    public int hashCode() {
        return (Float.hashCode(this.rawValue) * 31) + this.displayValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionUiNumber(rawValue=" + this.rawValue + ", displayValue=" + this.displayValue + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.rawValue);
        dest.writeString(this.displayValue);
    }
}
