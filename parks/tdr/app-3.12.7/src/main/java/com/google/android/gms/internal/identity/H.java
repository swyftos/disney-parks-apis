package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import p314y0.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iC = SafeParcelReader.C(parcel);
        E e10 = null;
        IBinder iBinderU = null;
        IBinder iBinderU2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderU3 = null;
        String strF = null;
        int iV = 1;
        while (parcel.dataPosition() < iC) {
            int iT = SafeParcelReader.t(parcel);
            switch (SafeParcelReader.l(iT)) {
                case 1:
                    iV = SafeParcelReader.v(parcel, iT);
                    break;
                case 2:
                    e10 = (E) SafeParcelReader.e(parcel, iT, E.CREATOR);
                    break;
                case 3:
                    iBinderU = SafeParcelReader.u(parcel, iT);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.e(parcel, iT, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderU2 = SafeParcelReader.u(parcel, iT);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iBinderU3 = SafeParcelReader.u(parcel, iT);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                default:
                    SafeParcelReader.B(parcel, iT);
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    strF = SafeParcelReader.f(parcel, iT);
                    break;
            }
        }
        SafeParcelReader.k(parcel, iC);
        return new G(iV, e10, iBinderU, iBinderU2, pendingIntent, iBinderU3, strF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new G[i10];
    }
}
