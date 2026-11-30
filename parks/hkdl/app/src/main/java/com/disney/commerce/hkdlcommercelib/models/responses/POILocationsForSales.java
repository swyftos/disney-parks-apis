package com.disney.commerce.hkdlcommercelib.models.responses;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/POILocationsForSales;", "Landroid/os/Parcelable;", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getPoiCode", "()Ljava/lang/String;", "describeContents", C4Constants.LogDomain.DEFAULT, "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class POILocationsForSales implements Parcelable {
    private final String poiCode;
    public static final Parcelable.Creator<POILocationsForSales> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<POILocationsForSales> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final POILocationsForSales createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new POILocationsForSales(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final POILocationsForSales[] newArray(int i) {
            return new POILocationsForSales[i];
        }
    }

    public POILocationsForSales(String str) {
        Intrinsics.checkNotNullParameter(str, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        this.poiCode = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.poiCode);
    }
}
