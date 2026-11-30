package com.disney.wdpro.dine.mvvm.assistance;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "facilityId", "", "facilityName", "partySize", "", "startDateTime", "Ljava/util/Date;", CBDineDetailConstants.CONFIRMATION_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Date;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getFacilityId", "()Ljava/lang/String;", "getFacilityName", "getPartySize", "()I", "getStartDateTime", "()Ljava/util/Date;", "getConfirmationNumber", "writeToParcel", "", "flags", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCallForAssistanceDineReservation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallForAssistanceDineReservation.kt\ncom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,43:1\n12#2,4:44\n*S KotlinDebug\n*F\n+ 1 CallForAssistanceDineReservation.kt\ncom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation\n*L\n41#1:44,4\n*E\n"})
public final class CallForAssistanceDineReservation implements KParcelable {

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String facilityName;
    private final int partySize;

    @NotNull
    private final Date startDateTime;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<CallForAssistanceDineReservation> CREATOR = new Parcelable.Creator<CallForAssistanceDineReservation>() { // from class: com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceDineReservation$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public CallForAssistanceDineReservation createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new CallForAssistanceDineReservation(source);
        }

        @Override // android.os.Parcelable.Creator
        public CallForAssistanceDineReservation[] newArray(int size) {
            return new CallForAssistanceDineReservation[size];
        }
    };

    public CallForAssistanceDineReservation(@NotNull String str, @NotNull String str2, int i, @NotNull Date date, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(str2, "facilityName");
        Intrinsics.checkNotNullParameter(date, "startDateTime");
        Intrinsics.checkNotNullParameter(str3, CBDineDetailConstants.CONFIRMATION_NUMBER);
        this.facilityId = str;
        this.facilityName = str2;
        this.partySize = i;
        this.startDateTime = date;
        this.confirmationNumber = str3;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.facilityId);
        parcel.writeString(this.facilityName);
        parcel.writeInt(this.partySize);
        parcel.writeSerializable(this.startDateTime);
        parcel.writeString(this.confirmationNumber);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CallForAssistanceDineReservation(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        int i = parcel.readInt();
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.Date");
        Date date = (Date) serializable;
        String string3 = parcel.readString();
        this(str, str2, i, date, string3 == null ? "" : string3);
    }
}
