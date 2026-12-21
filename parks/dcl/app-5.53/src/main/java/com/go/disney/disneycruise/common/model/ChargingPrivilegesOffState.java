package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentInformationCardViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bg\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u001bR$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u001bR$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0018\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u001bR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010\u001bR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u001b¨\u0006*"}, d2 = {"Lcom/go/disney/disneycruise/common/model/ChargingPrivilegesOffState;", "Lcom/go/disney/disneycruise/common/model/PaymentInformationCardViewState;", "Ljava/io/Serializable;", "", "mediaUrl", AppMeasurementSdk.ConditionalUserProperty.NAME, "paymentValue", "paymentValueAccessibility", "expirationDate", "expirationDateAccessibility", "paidBy", "paidByContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMediaUrl", "setMediaUrl", "(Ljava/lang/String;)V", "getName", "setName", "getPaymentValue", "setPaymentValue", "getPaymentValueAccessibility", "setPaymentValueAccessibility", "getExpirationDate", "setExpirationDate", "getExpirationDateAccessibility", "setExpirationDateAccessibility", "getPaidBy", "setPaidBy", "getPaidByContentDescription", "setPaidByContentDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ChargingPrivilegesOffState extends PaymentInformationCardViewState implements Serializable {
    private String expirationDate;
    private String expirationDateAccessibility;
    private String mediaUrl;
    private String name;
    private String paidBy;
    private String paidByContentDescription;
    private String paymentValue;
    private String paymentValueAccessibility;

    public ChargingPrivilegesOffState() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargingPrivilegesOffState)) {
            return false;
        }
        ChargingPrivilegesOffState chargingPrivilegesOffState = (ChargingPrivilegesOffState) other;
        return Intrinsics.areEqual(this.mediaUrl, chargingPrivilegesOffState.mediaUrl) && Intrinsics.areEqual(this.name, chargingPrivilegesOffState.name) && Intrinsics.areEqual(this.paymentValue, chargingPrivilegesOffState.paymentValue) && Intrinsics.areEqual(this.paymentValueAccessibility, chargingPrivilegesOffState.paymentValueAccessibility) && Intrinsics.areEqual(this.expirationDate, chargingPrivilegesOffState.expirationDate) && Intrinsics.areEqual(this.expirationDateAccessibility, chargingPrivilegesOffState.expirationDateAccessibility) && Intrinsics.areEqual(this.paidBy, chargingPrivilegesOffState.paidBy) && Intrinsics.areEqual(this.paidByContentDescription, chargingPrivilegesOffState.paidByContentDescription);
    }

    public int hashCode() {
        String str = this.mediaUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentValue;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentValueAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.expirationDate;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.expirationDateAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.paidBy;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.paidByContentDescription;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "ChargingPrivilegesOffState(mediaUrl=" + this.mediaUrl + ", name=" + this.name + ", paymentValue=" + this.paymentValue + ", paymentValueAccessibility=" + this.paymentValueAccessibility + ", expirationDate=" + this.expirationDate + ", expirationDateAccessibility=" + this.expirationDateAccessibility + ", paidBy=" + this.paidBy + ", paidByContentDescription=" + this.paidByContentDescription + ')';
    }

    public /* synthetic */ ChargingPrivilegesOffState(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8);
    }

    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPaymentValue() {
        return this.paymentValue;
    }

    public final String getPaymentValueAccessibility() {
        return this.paymentValueAccessibility;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final String getExpirationDateAccessibility() {
        return this.expirationDateAccessibility;
    }

    public final String getPaidBy() {
        return this.paidBy;
    }

    public final String getPaidByContentDescription() {
        return this.paidByContentDescription;
    }

    public ChargingPrivilegesOffState(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        super(null);
        this.mediaUrl = str;
        this.name = str2;
        this.paymentValue = str3;
        this.paymentValueAccessibility = str4;
        this.expirationDate = str5;
        this.expirationDateAccessibility = str6;
        this.paidBy = str7;
        this.paidByContentDescription = str8;
    }
}
