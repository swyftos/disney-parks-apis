package com.disney.wdpro.dine.mvvm.common;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "Landroid/os/Parcelable;", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KParcelable extends Parcelable {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int describeContents(@NotNull KParcelable kParcelable) {
            return KParcelable.super.describeContents();
        }
    }

    @Override // android.os.Parcelable
    default int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    void writeToParcel(@NotNull Parcel parcel, int flags);
}
