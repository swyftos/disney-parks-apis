package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.identity.ClientIdentity;
import p314y0.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        WorkSource workSource = new WorkSource();
        ClientIdentity clientIdentity = null;
        boolean zM = false;
        int iV = 0;
        int iV2 = 0;
        boolean zM2 = false;
        long jX = -1;
        float fR = 0.0f;
        int iV3 = Integer.MAX_VALUE;
        long jX2 = Long.MAX_VALUE;
        long jX3 = Long.MAX_VALUE;
        long jX4 = 0;
        long jX5 = 600000;
        long jX6 = 3600000;
        int iV4 = 102;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    iV4 = SafeParcelReader.v(parcel, iT);
                    break;
                case 2:
                    jX6 = SafeParcelReader.x(parcel, iT);
                    break;
                case 3:
                    jX5 = SafeParcelReader.x(parcel, iT);
                    break;
                case 4:
                case 14:
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
                case 5:
                    jX2 = SafeParcelReader.x(parcel, iT);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iV3 = SafeParcelReader.v(parcel, iT);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    fR = SafeParcelReader.r(parcel, iT);
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    jX4 = SafeParcelReader.x(parcel, iT);
                    break;
                case 9:
                    zM = SafeParcelReader.m(parcel, iT);
                    break;
                case 10:
                    jX3 = SafeParcelReader.x(parcel, iT);
                    break;
                case 11:
                    jX = SafeParcelReader.x(parcel, iT);
                    break;
                case 12:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 13:
                    iV2 = SafeParcelReader.v(parcel, iT);
                    break;
                case 15:
                    zM2 = SafeParcelReader.m(parcel, iT);
                    break;
                case 16:
                    workSource = (WorkSource) SafeParcelReader.e(parcel, iT, WorkSource.CREATOR);
                    break;
                case 17:
                    clientIdentity = (ClientIdentity) SafeParcelReader.e(parcel, iT, ClientIdentity.CREATOR);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new LocationRequest(iV4, jX6, jX5, jX4, jX2, jX3, iV3, fR, zM, jX, iV, iV2, zM2, workSource, clientIdentity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
