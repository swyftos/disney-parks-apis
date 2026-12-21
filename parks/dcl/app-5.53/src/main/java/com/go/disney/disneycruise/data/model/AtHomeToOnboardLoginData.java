package com.go.disney.disneycruise.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeToOnboardLoginData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "", "", "firstName", "lastName", "dateOfBirth", "stateroom", "voyageNumber", "shipName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFirstName", "getLastName", "getDateOfBirth", "getStateroom", "getVoyageNumber", "getShipName", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AtHomeToOnboardLoginData {
    private final String dateOfBirth;
    private final String firstName;
    private final String lastName;
    private final String shipName;
    private final String stateroom;
    private final String voyageNumber;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AtHomeToOnboardLoginData)) {
            return false;
        }
        AtHomeToOnboardLoginData atHomeToOnboardLoginData = (AtHomeToOnboardLoginData) other;
        return Intrinsics.areEqual(this.firstName, atHomeToOnboardLoginData.firstName) && Intrinsics.areEqual(this.lastName, atHomeToOnboardLoginData.lastName) && Intrinsics.areEqual(this.dateOfBirth, atHomeToOnboardLoginData.dateOfBirth) && Intrinsics.areEqual(this.stateroom, atHomeToOnboardLoginData.stateroom) && Intrinsics.areEqual(this.voyageNumber, atHomeToOnboardLoginData.voyageNumber) && Intrinsics.areEqual(this.shipName, atHomeToOnboardLoginData.shipName);
    }

    public int hashCode() {
        return (((((((((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.dateOfBirth.hashCode()) * 31) + this.stateroom.hashCode()) * 31) + this.voyageNumber.hashCode()) * 31) + this.shipName.hashCode();
    }

    public String toString() {
        return "AtHomeToOnboardLoginData(firstName=" + this.firstName + ", lastName=" + this.lastName + ", dateOfBirth=" + this.dateOfBirth + ", stateroom=" + this.stateroom + ", voyageNumber=" + this.voyageNumber + ", shipName=" + this.shipName + ')';
    }

    public AtHomeToOnboardLoginData(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "firstName");
        Intrinsics.checkNotNullParameter(str2, "lastName");
        Intrinsics.checkNotNullParameter(str3, "dateOfBirth");
        Intrinsics.checkNotNullParameter(str4, "stateroom");
        Intrinsics.checkNotNullParameter(str5, "voyageNumber");
        Intrinsics.checkNotNullParameter(str6, "shipName");
        this.firstName = str;
        this.lastName = str2;
        this.dateOfBirth = str3;
        this.stateroom = str4;
        this.voyageNumber = str5;
        this.shipName = str6;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getStateroom() {
        return this.stateroom;
    }

    public final String getVoyageNumber() {
        return this.voyageNumber;
    }

    public final String getShipName() {
        return this.shipName;
    }
}
