package com.disney.wdpro.ma.orion.domain.repositories.offer;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/BasketWrapper;", "Landroid/os/Parcelable;", "commerceInput", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/CommerceInput;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/CommerceInput;)V", "getCommerceInput", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/CommerceInput;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BasketWrapper implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BasketWrapper> CREATOR = new Creator();

    @NotNull
    private final CommerceInput commerceInput;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BasketWrapper> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasketWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BasketWrapper(CommerceInput.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasketWrapper[] newArray(int i) {
            return new BasketWrapper[i];
        }
    }

    public BasketWrapper(@NotNull CommerceInput commerceInput) {
        Intrinsics.checkNotNullParameter(commerceInput, "commerceInput");
        this.commerceInput = commerceInput;
    }

    public static /* synthetic */ BasketWrapper copy$default(BasketWrapper basketWrapper, CommerceInput commerceInput, int i, Object obj) {
        if ((i & 1) != 0) {
            commerceInput = basketWrapper.commerceInput;
        }
        return basketWrapper.copy(commerceInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    @NotNull
    public final BasketWrapper copy(@NotNull CommerceInput commerceInput) {
        Intrinsics.checkNotNullParameter(commerceInput, "commerceInput");
        return new BasketWrapper(commerceInput);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BasketWrapper) && Intrinsics.areEqual(this.commerceInput, ((BasketWrapper) other).commerceInput);
    }

    @NotNull
    public final CommerceInput getCommerceInput() {
        return this.commerceInput;
    }

    public int hashCode() {
        return this.commerceInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "BasketWrapper(commerceInput=" + this.commerceInput + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.commerceInput.writeToParcel(dest, flags);
    }
}
