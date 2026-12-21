package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector;

import android.os.Parcel;
import android.os.Parcelable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeHubGuest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002&'B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0013J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "Landroid/os/Parcelable;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeSimpleGuest;", "simpleGuest", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest$HawkeyeMediaLinkStatus;", "mediaLinkStatus", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest$HawkeyeAvailableProductType;", "availableProductTypes", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeSimpleGuest;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest$HawkeyeMediaLinkStatus;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeSimpleGuest;", "getSimpleGuest", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeSimpleGuest;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest$HawkeyeMediaLinkStatus;", "getMediaLinkStatus", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest$HawkeyeMediaLinkStatus;", "Ljava/util/List;", "getAvailableProductTypes", "()Ljava/util/List;", "HawkeyeAvailableProductType", "HawkeyeMediaLinkStatus", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeHubGuest implements Parcelable {
    public static final Parcelable.Creator<HawkeyeHubGuest> CREATOR = new Creator();
    private final List<HawkeyeAvailableProductType> availableProductTypes;
    private final HawkeyeMediaLinkStatus mediaLinkStatus;
    private final HawkeyeSimpleGuest simpleGuest;

    /* JADX INFO: compiled from: HawkeyeHubGuest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Creator implements Parcelable.Creator<HawkeyeHubGuest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeHubGuest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            HawkeyeSimpleGuest hawkeyeSimpleGuestCreateFromParcel = HawkeyeSimpleGuest.CREATOR.createFromParcel(parcel);
            HawkeyeMediaLinkStatus hawkeyeMediaLinkStatusValueOf = HawkeyeMediaLinkStatus.valueOf(parcel.readString());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(HawkeyeAvailableProductType.valueOf(parcel.readString()));
            }
            return new HawkeyeHubGuest(hawkeyeSimpleGuestCreateFromParcel, hawkeyeMediaLinkStatusValueOf, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HawkeyeHubGuest[] newArray(int i) {
            return new HawkeyeHubGuest[i];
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
        if (!(other instanceof HawkeyeHubGuest)) {
            return false;
        }
        HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) other;
        return Intrinsics.areEqual(this.simpleGuest, hawkeyeHubGuest.simpleGuest) && this.mediaLinkStatus == hawkeyeHubGuest.mediaLinkStatus && Intrinsics.areEqual(this.availableProductTypes, hawkeyeHubGuest.availableProductTypes);
    }

    public int hashCode() {
        return (((this.simpleGuest.hashCode() * 31) + this.mediaLinkStatus.hashCode()) * 31) + this.availableProductTypes.hashCode();
    }

    public String toString() {
        return "HawkeyeHubGuest(simpleGuest=" + this.simpleGuest + ", mediaLinkStatus=" + this.mediaLinkStatus + ", availableProductTypes=" + this.availableProductTypes + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.simpleGuest.writeToParcel(dest, flags);
        dest.writeString(this.mediaLinkStatus.name());
        List<HawkeyeAvailableProductType> list = this.availableProductTypes;
        dest.writeInt(list.size());
        Iterator<HawkeyeAvailableProductType> it = list.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next().name());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HawkeyeHubGuest(HawkeyeSimpleGuest hawkeyeSimpleGuest, HawkeyeMediaLinkStatus hawkeyeMediaLinkStatus, List<? extends HawkeyeAvailableProductType> list) {
        Intrinsics.checkNotNullParameter(hawkeyeSimpleGuest, "simpleGuest");
        Intrinsics.checkNotNullParameter(hawkeyeMediaLinkStatus, "mediaLinkStatus");
        Intrinsics.checkNotNullParameter(list, "availableProductTypes");
        this.simpleGuest = hawkeyeSimpleGuest;
        this.mediaLinkStatus = hawkeyeMediaLinkStatus;
        this.availableProductTypes = list;
    }

    public final HawkeyeSimpleGuest getSimpleGuest() {
        return this.simpleGuest;
    }

    /* JADX INFO: compiled from: HawkeyeHubGuest.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest$HawkeyeAvailableProductType;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "MAGIC_BAND_PLUS", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum HawkeyeAvailableProductType {
        MAGIC_BAND_PLUS("BAND_PLUSES");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        HawkeyeAvailableProductType(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: compiled from: HawkeyeHubGuest.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest$HawkeyeMediaLinkStatus;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "VIEW_MAGIC_BAND", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum HawkeyeMediaLinkStatus {
        VIEW_MAGIC_BAND("VIEW_MAGICBAND");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        HawkeyeMediaLinkStatus(String str) {
            this.value = str;
        }
    }
}
