package com.disney.cruise.disneycruise.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BookingOrderBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/cruise/disneycruise/model/BookingOrderBody;", "", "", "sameTravelAgent", "", "numberOfRooms", "", "email", "pin", "termsAgreement", "zipCode", "Lcom/disney/cruise/disneycruise/model/FraudCheckParams;", "fraudCheckParams", "<init>", "(ZILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/cruise/disneycruise/model/FraudCheckParams;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSameTravelAgent", "()Z", "I", "getNumberOfRooms", "Ljava/lang/String;", "getEmail", "getPin", "getTermsAgreement", "getZipCode", "Lcom/disney/cruise/disneycruise/model/FraudCheckParams;", "getFraudCheckParams", "()Lcom/disney/cruise/disneycruise/model/FraudCheckParams;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BookingOrderBody {
    private final String email;
    private final FraudCheckParams fraudCheckParams;
    private final int numberOfRooms;
    private final String pin;
    private final boolean sameTravelAgent;
    private final boolean termsAgreement;
    private final String zipCode;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingOrderBody)) {
            return false;
        }
        BookingOrderBody bookingOrderBody = (BookingOrderBody) other;
        return this.sameTravelAgent == bookingOrderBody.sameTravelAgent && this.numberOfRooms == bookingOrderBody.numberOfRooms && Intrinsics.areEqual(this.email, bookingOrderBody.email) && Intrinsics.areEqual(this.pin, bookingOrderBody.pin) && this.termsAgreement == bookingOrderBody.termsAgreement && Intrinsics.areEqual(this.zipCode, bookingOrderBody.zipCode) && Intrinsics.areEqual(this.fraudCheckParams, bookingOrderBody.fraudCheckParams);
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.sameTravelAgent) * 31) + Integer.hashCode(this.numberOfRooms)) * 31) + this.email.hashCode()) * 31) + this.pin.hashCode()) * 31) + Boolean.hashCode(this.termsAgreement)) * 31) + this.zipCode.hashCode()) * 31) + this.fraudCheckParams.hashCode();
    }

    public String toString() {
        return "BookingOrderBody(sameTravelAgent=" + this.sameTravelAgent + ", numberOfRooms=" + this.numberOfRooms + ", email=" + this.email + ", pin=" + this.pin + ", termsAgreement=" + this.termsAgreement + ", zipCode=" + this.zipCode + ", fraudCheckParams=" + this.fraudCheckParams + ")";
    }

    public BookingOrderBody(boolean z, int i, String str, String str2, boolean z2, String str3, FraudCheckParams fraudCheckParams) {
        Intrinsics.checkNotNullParameter(str, "email");
        Intrinsics.checkNotNullParameter(str2, "pin");
        Intrinsics.checkNotNullParameter(str3, "zipCode");
        Intrinsics.checkNotNullParameter(fraudCheckParams, "fraudCheckParams");
        this.sameTravelAgent = z;
        this.numberOfRooms = i;
        this.email = str;
        this.pin = str2;
        this.termsAgreement = z2;
        this.zipCode = str3;
        this.fraudCheckParams = fraudCheckParams;
    }
}
