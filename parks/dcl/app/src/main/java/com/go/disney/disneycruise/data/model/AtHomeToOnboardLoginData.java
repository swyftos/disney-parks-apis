package com.go.disney.disneycruise.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeToOnboardLoginData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "", "", "firstName", "lastName", "dateOfBirth", "stateroom", "voyageNumber", "shipName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFirstName", "getLastName", "getDateOfBirth", "getStateroom", "getVoyageNumber", "getShipName", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public AtHomeToOnboardLoginData(String firstName, String lastName, String dateOfBirth, String stateroom, String voyageNumber, String shipName) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        Intrinsics.checkNotNullParameter(stateroom, "stateroom");
        Intrinsics.checkNotNullParameter(voyageNumber, "voyageNumber");
        Intrinsics.checkNotNullParameter(shipName, "shipName");
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.stateroom = stateroom;
        this.voyageNumber = voyageNumber;
        this.shipName = shipName;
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
