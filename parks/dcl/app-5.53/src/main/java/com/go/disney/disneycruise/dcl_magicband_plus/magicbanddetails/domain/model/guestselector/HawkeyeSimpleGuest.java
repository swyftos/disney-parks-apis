package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector;

import android.os.Parcel;
import android.os.Parcelable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeSimpleGuest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeSimpleGuest;", "Landroid/os/Parcelable;", "", AnalyticsConstants.EVENT_ID, AppMeasurementSdk.ConditionalUserProperty.NAME, "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeAccountType;", "guestType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeAccountType;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getName", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeAccountType;", "getGuestType", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeAccountType;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeSimpleGuest implements Parcelable {
    public static final Parcelable.Creator<HawkeyeSimpleGuest> CREATOR = new Creator();
    private final HawkeyeAccountType guestType;
    private final String id;
    private final String name;

    /* JADX INFO: compiled from: HawkeyeSimpleGuest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Creator implements Parcelable.Creator<HawkeyeSimpleGuest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeSimpleGuest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeSimpleGuest(parcel.readString(), parcel.readString(), HawkeyeAccountType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeSimpleGuest[] newArray(int i) {
            return new HawkeyeSimpleGuest[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeSimpleGuest)) {
            return false;
        }
        HawkeyeSimpleGuest hawkeyeSimpleGuest = (HawkeyeSimpleGuest) other;
        return Intrinsics.areEqual(this.id, hawkeyeSimpleGuest.id) && Intrinsics.areEqual(this.name, hawkeyeSimpleGuest.name) && this.guestType == hawkeyeSimpleGuest.guestType;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.guestType.hashCode();
    }

    public String toString() {
        return "HawkeyeSimpleGuest(id=" + this.id + ", name=" + this.name + ", guestType=" + this.guestType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.guestType.name());
    }

    public HawkeyeSimpleGuest(String str, String str2, HawkeyeAccountType hawkeyeAccountType) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(str2, AppMeasurementSdk.ConditionalUserProperty.NAME);
        Intrinsics.checkNotNullParameter(hawkeyeAccountType, "guestType");
        this.id = str;
        this.name = str2;
        this.guestType = hawkeyeAccountType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }
}
