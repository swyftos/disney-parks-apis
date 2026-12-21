package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: renamed from: com.google.android.gms.cloudmessaging.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2565d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            if (SafeParcelReader.l(iT) != 1) {
                SafeParcelReader.B(parcel, iT);
            } else {
                intent = (Intent) SafeParcelReader.e(parcel, iT, Intent.CREATOR);
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new C2562a(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2562a[i10];
    }
}
