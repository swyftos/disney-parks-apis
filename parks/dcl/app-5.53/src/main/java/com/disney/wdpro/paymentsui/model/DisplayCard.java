package com.disney.wdpro.paymentsui.model;

import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import java.io.Serializable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b\t\u0010,R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b\n\u0010,R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010+\u001a\u0004\b-\u0010,\"\u0004\b.\u0010/R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010#\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b3\u0010\u001bR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00104\u001a\u0004\b9\u00106\"\u0004\b:\u00108R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010+\u001a\u0004\b\u0014\u0010,\"\u0004\bE\u0010/R\"\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010+\u001a\u0004\bF\u0010,\"\u0004\bG\u0010/R\"\u0010\u0016\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010+\u001a\u0004\b\u0016\u0010,\"\u0004\bH\u0010/R\"\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010+\u001a\u0004\b\u0017\u0010,\"\u0004\bI\u0010/¨\u0006J"}, d2 = {"Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Ljava/io/Serializable;", "", "displayNumber", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "Lcom/disney/wdpro/payments/models/CardDetails;", "details", "", "isDisneyVisa", "isCardOnFile", "validated", "phoneCountry", "cardArtName", "", "balance", "appliedAmount", "", "localEditCardTimeStamp", "creditLimit", "isLocked", "touched", "isSelected", "isDeclined", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;Lcom/disney/wdpro/payments/models/CardDetails;ZZZLjava/lang/String;Ljava/lang/String;DDJLjava/lang/Double;ZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayNumber", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "getIssuer", "()Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "Lcom/disney/wdpro/payments/models/CardDetails;", "getDetails", "()Lcom/disney/wdpro/payments/models/CardDetails;", "Z", "()Z", "getValidated", "setValidated", "(Z)V", "getPhoneCountry", "setPhoneCountry", "(Ljava/lang/String;)V", "getCardArtName", "D", "getBalance", "()D", "setBalance", "(D)V", "getAppliedAmount", "setAppliedAmount", "J", "getLocalEditCardTimeStamp", "()J", "setLocalEditCardTimeStamp", "(J)V", "Ljava/lang/Double;", "getCreditLimit", "()Ljava/lang/Double;", "setCreditLimit", "(Ljava/lang/Double;)V", "setLocked", "getTouched", "setTouched", "setSelected", "setDeclined", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DisplayCard implements Serializable {
    private double appliedAmount;
    private double balance;
    private final String cardArtName;
    private Double creditLimit;
    private final CardDetails details;
    private final String displayNumber;
    private final boolean isCardOnFile;
    private boolean isDeclined;
    private final boolean isDisneyVisa;
    private boolean isLocked;
    private boolean isSelected;
    private final IssuerNameEnum issuer;
    private long localEditCardTimeStamp;
    private String phoneCountry;
    private boolean touched;
    private boolean validated;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayCard)) {
            return false;
        }
        DisplayCard displayCard = (DisplayCard) other;
        return Intrinsics.areEqual(this.displayNumber, displayCard.displayNumber) && this.issuer == displayCard.issuer && Intrinsics.areEqual(this.details, displayCard.details) && this.isDisneyVisa == displayCard.isDisneyVisa && this.isCardOnFile == displayCard.isCardOnFile && this.validated == displayCard.validated && Intrinsics.areEqual(this.phoneCountry, displayCard.phoneCountry) && Intrinsics.areEqual(this.cardArtName, displayCard.cardArtName) && Double.compare(this.balance, displayCard.balance) == 0 && Double.compare(this.appliedAmount, displayCard.appliedAmount) == 0 && this.localEditCardTimeStamp == displayCard.localEditCardTimeStamp && Intrinsics.areEqual((Object) this.creditLimit, (Object) displayCard.creditLimit) && this.isLocked == displayCard.isLocked && this.touched == displayCard.touched && this.isSelected == displayCard.isSelected && this.isDeclined == displayCard.isDeclined;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = this.displayNumber.hashCode() * 31;
        IssuerNameEnum issuerNameEnum = this.issuer;
        int iHashCode2 = (((iHashCode + (issuerNameEnum == null ? 0 : issuerNameEnum.hashCode())) * 31) + this.details.hashCode()) * 31;
        boolean z = this.isDisneyVisa;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode2 + r1) * 31;
        boolean z2 = this.isCardOnFile;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.validated;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int iHashCode3 = (((i2 + r3) * 31) + this.phoneCountry.hashCode()) * 31;
        String str = this.cardArtName;
        int iHashCode4 = (((((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + Double.hashCode(this.balance)) * 31) + Double.hashCode(this.appliedAmount)) * 31) + Long.hashCode(this.localEditCardTimeStamp)) * 31;
        Double d = this.creditLimit;
        int iHashCode5 = (iHashCode4 + (d != null ? d.hashCode() : 0)) * 31;
        boolean z4 = this.isLocked;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int i3 = (iHashCode5 + r4) * 31;
        boolean z5 = this.touched;
        ?? r5 = z5;
        if (z5) {
            r5 = 1;
        }
        int i4 = (i3 + r5) * 31;
        boolean z6 = this.isSelected;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i5 = (i4 + r6) * 31;
        boolean z7 = this.isDeclined;
        return i5 + (z7 ? 1 : z7);
    }

    public String toString() {
        return "DisplayCard(displayNumber=" + this.displayNumber + ", issuer=" + this.issuer + ", details=" + this.details + ", isDisneyVisa=" + this.isDisneyVisa + ", isCardOnFile=" + this.isCardOnFile + ", validated=" + this.validated + ", phoneCountry=" + this.phoneCountry + ", cardArtName=" + this.cardArtName + ", balance=" + this.balance + ", appliedAmount=" + this.appliedAmount + ", localEditCardTimeStamp=" + this.localEditCardTimeStamp + ", creditLimit=" + this.creditLimit + ", isLocked=" + this.isLocked + ", touched=" + this.touched + ", isSelected=" + this.isSelected + ", isDeclined=" + this.isDeclined + ')';
    }

    public DisplayCard(String displayNumber, IssuerNameEnum issuerNameEnum, CardDetails details, boolean z, boolean z2, boolean z3, String phoneCountry, String str, double d, double d2, long j, Double d3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(displayNumber, "displayNumber");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(phoneCountry, "phoneCountry");
        this.displayNumber = displayNumber;
        this.issuer = issuerNameEnum;
        this.details = details;
        this.isDisneyVisa = z;
        this.isCardOnFile = z2;
        this.validated = z3;
        this.phoneCountry = phoneCountry;
        this.cardArtName = str;
        this.balance = d;
        this.appliedAmount = d2;
        this.localEditCardTimeStamp = j;
        this.creditLimit = d3;
        this.isLocked = z4;
        this.touched = z5;
        this.isSelected = z6;
        this.isDeclined = z7;
    }

    public final String getDisplayNumber() {
        return this.displayNumber;
    }

    public final IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    public final CardDetails getDetails() {
        return this.details;
    }

    /* JADX INFO: renamed from: isDisneyVisa, reason: from getter */
    public final boolean getIsDisneyVisa() {
        return this.isDisneyVisa;
    }

    /* JADX INFO: renamed from: isCardOnFile, reason: from getter */
    public final boolean getIsCardOnFile() {
        return this.isCardOnFile;
    }

    public final boolean getValidated() {
        return this.validated;
    }

    public final void setValidated(boolean z) {
        this.validated = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DisplayCard(String str, IssuerNameEnum issuerNameEnum, CardDetails cardDetails, boolean z, boolean z2, boolean z3, String str2, String str3, double d, double d2, long j, Double d3, boolean z4, boolean z5, boolean z6, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        boolean z8 = (i & 8) != 0 ? false : z;
        boolean z9 = (i & 16) != 0 ? false : z2;
        boolean z10 = (i & 32) != 0 ? false : z3;
        if ((i & 64) != 0) {
            String country = Locale.US.getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "US.country");
            str4 = country;
        } else {
            str4 = str2;
        }
        this(str, issuerNameEnum, cardDetails, z8, z9, z10, str4, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? 0.0d : d, (i & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 0.0d : d2, (i & 1024) != 0 ? 0L : j, (i & 2048) != 0 ? null : d3, (i & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? false : z4, (i & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? false : z5, (i & 16384) != 0 ? false : z6, (i & 32768) != 0 ? false : z7);
    }

    public final String getPhoneCountry() {
        return this.phoneCountry;
    }

    public final void setPhoneCountry(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phoneCountry = str;
    }

    public final String getCardArtName() {
        return this.cardArtName;
    }

    public final double getBalance() {
        return this.balance;
    }

    public final double getAppliedAmount() {
        return this.appliedAmount;
    }

    public final void setAppliedAmount(double d) {
        this.appliedAmount = d;
    }

    public final long getLocalEditCardTimeStamp() {
        return this.localEditCardTimeStamp;
    }

    public final Double getCreditLimit() {
        return this.creditLimit;
    }

    /* JADX INFO: renamed from: isLocked, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    public final void setLocked(boolean z) {
        this.isLocked = z;
    }

    public final boolean getTouched() {
        return this.touched;
    }

    public final void setTouched(boolean z) {
        this.touched = z;
    }

    /* JADX INFO: renamed from: isDeclined, reason: from getter */
    public final boolean getIsDeclined() {
        return this.isDeclined;
    }

    public final void setDeclined(boolean z) {
        this.isDeclined = z;
    }
}
