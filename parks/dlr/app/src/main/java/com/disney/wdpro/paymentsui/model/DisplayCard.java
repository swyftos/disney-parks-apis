package com.disney.wdpro.paymentsui.model;

import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import java.io.Serializable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\bQ\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010K\u001a\u00020\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0007HÆ\u0003J\t\u0010N\u001a\u00020\tHÆ\u0003J\t\u0010O\u001a\u00020\tHÆ\u0003J\t\u0010P\u001a\u00020\tHÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u000fHÆ\u0003J\t\u0010T\u001a\u00020\u000fHÆ\u0003J\t\u0010U\u001a\u00020\u0012HÆ\u0003J\u0010\u0010V\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00108J\t\u0010W\u001a\u00020\tHÆ\u0003J\t\u0010X\u001a\u00020\tHÆ\u0003J\t\u0010Y\u001a\u00020\tHÆ\u0003J\t\u0010Z\u001a\u00020\tHÆ\u0003J\t\u0010[\u001a\u00020\u000fHÆ\u0003J\t\u0010\\\u001a\u00020\tHÆ\u0003J\t\u0010]\u001a\u00020\tHÆ\u0003J\t\u0010^\u001a\u00020\tHÆ\u0003J\t\u0010_\u001a\u00020\tHÆ\u0003Jæ\u0001\u0010`\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010aJ\u0013\u0010b\u001a\u00020\t2\b\u0010c\u001a\u0004\u0018\u00010dHÖ\u0003J\t\u0010e\u001a\u00020fHÖ\u0001J\t\u0010g\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010%R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010%R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010%\"\u0004\b'\u0010(R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010+R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010%\"\u0004\b<\u0010(R\u001a\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010%\"\u0004\b>\u0010(R\u001a\u0010\u0016\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010%\"\u0004\b?\u0010(R\u001a\u0010\u0017\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010%\"\u0004\b@\u0010(R\u001a\u0010\u0018\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010.\"\u0004\bB\u00100R\u001a\u0010\u0019\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010%\"\u0004\bD\u0010(R\u001a\u0010\u001a\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010%\"\u0004\bF\u0010(R\u001a\u0010\u001b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010%\"\u0004\bH\u0010(R\u001a\u0010\u001c\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010%\"\u0004\bJ\u0010(¨\u0006h"}, d2 = {"Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Ljava/io/Serializable;", "displayNumber", "", "issuer", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "details", "Lcom/disney/wdpro/payments/models/CardDetails;", "isDisneyVisa", "", "isCardOnFile", "validated", "phoneCountry", "cardArtName", "balance", "", "appliedAmount", "localEditCardTimeStamp", "", "creditLimit", "isLocked", "touched", "isSelected", "isDeclined", "originalAmountOnCard", "wasRemoved", "adjustingBalance", "shouldEnable", "applyAmount", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;Lcom/disney/wdpro/payments/models/CardDetails;ZZZLjava/lang/String;Ljava/lang/String;DDJLjava/lang/Double;ZZZZDZZZZ)V", "getDisplayNumber", "()Ljava/lang/String;", "getIssuer", "()Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "getDetails", "()Lcom/disney/wdpro/payments/models/CardDetails;", "()Z", "getValidated", "setValidated", "(Z)V", "getPhoneCountry", "setPhoneCountry", "(Ljava/lang/String;)V", "getCardArtName", "getBalance", "()D", "setBalance", "(D)V", "getAppliedAmount", "setAppliedAmount", "getLocalEditCardTimeStamp", "()J", "setLocalEditCardTimeStamp", "(J)V", "getCreditLimit", "()Ljava/lang/Double;", "setCreditLimit", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "setLocked", "getTouched", "setTouched", "setSelected", "setDeclined", "getOriginalAmountOnCard", "setOriginalAmountOnCard", "getWasRemoved", "setWasRemoved", "getAdjustingBalance", "setAdjustingBalance", "getShouldEnable", "setShouldEnable", "getApplyAmount", "setApplyAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;Lcom/disney/wdpro/payments/models/CardDetails;ZZZLjava/lang/String;Ljava/lang/String;DDJLjava/lang/Double;ZZZZDZZZZ)Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "equals", "other", "", "hashCode", "", "toString", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DisplayCard implements Serializable {
    private boolean adjustingBalance;
    private double appliedAmount;
    private boolean applyAmount;
    private double balance;

    @Nullable
    private final String cardArtName;

    @Nullable
    private Double creditLimit;

    @NotNull
    private final CardDetails details;

    @NotNull
    private final String displayNumber;
    private final boolean isCardOnFile;
    private boolean isDeclined;
    private final boolean isDisneyVisa;
    private boolean isLocked;
    private boolean isSelected;

    @Nullable
    private final IssuerNameEnum issuer;
    private long localEditCardTimeStamp;
    private double originalAmountOnCard;

    @NotNull
    private String phoneCountry;
    private boolean shouldEnable;
    private boolean touched;
    private boolean validated;
    private boolean wasRemoved;

    public DisplayCard(@NotNull String str, @Nullable IssuerNameEnum issuerNameEnum, @NotNull CardDetails cardDetails, boolean z, boolean z2, boolean z3, @NotNull String str2, @Nullable String str3, double d, double d2, long j, @Nullable Double d3, boolean z4, boolean z5, boolean z6, boolean z7, double d4, boolean z8, boolean z9, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(str, "displayNumber");
        Intrinsics.checkNotNullParameter(cardDetails, "details");
        Intrinsics.checkNotNullParameter(str2, "phoneCountry");
        this.displayNumber = str;
        this.issuer = issuerNameEnum;
        this.details = cardDetails;
        this.isDisneyVisa = z;
        this.isCardOnFile = z2;
        this.validated = z3;
        this.phoneCountry = str2;
        this.cardArtName = str3;
        this.balance = d;
        this.appliedAmount = d2;
        this.localEditCardTimeStamp = j;
        this.creditLimit = d3;
        this.isLocked = z4;
        this.touched = z5;
        this.isSelected = z6;
        this.isDeclined = z7;
        this.originalAmountOnCard = d4;
        this.wasRemoved = z8;
        this.adjustingBalance = z9;
        this.shouldEnable = z10;
        this.applyAmount = z11;
    }

    public static /* synthetic */ DisplayCard copy$default(DisplayCard displayCard, String str, IssuerNameEnum issuerNameEnum, CardDetails cardDetails, boolean z, boolean z2, boolean z3, String str2, String str3, double d, double d2, long j, Double d3, boolean z4, boolean z5, boolean z6, boolean z7, double d4, boolean z8, boolean z9, boolean z10, boolean z11, int i, Object obj) {
        boolean z12;
        boolean z13;
        String str4 = (i & 1) != 0 ? displayCard.displayNumber : str;
        IssuerNameEnum issuerNameEnum2 = (i & 2) != 0 ? displayCard.issuer : issuerNameEnum;
        CardDetails cardDetails2 = (i & 4) != 0 ? displayCard.details : cardDetails;
        boolean z14 = (i & 8) != 0 ? displayCard.isDisneyVisa : z;
        boolean z15 = (i & 16) != 0 ? displayCard.isCardOnFile : z2;
        boolean z16 = (i & 32) != 0 ? displayCard.validated : z3;
        String str5 = (i & 64) != 0 ? displayCard.phoneCountry : str2;
        String str6 = (i & 128) != 0 ? displayCard.cardArtName : str3;
        double d5 = (i & 256) != 0 ? displayCard.balance : d;
        double d6 = (i & 512) != 0 ? displayCard.appliedAmount : d2;
        long j2 = (i & 1024) != 0 ? displayCard.localEditCardTimeStamp : j;
        String str7 = str4;
        Double d7 = (i & 2048) != 0 ? displayCard.creditLimit : d3;
        boolean z17 = (i & 4096) != 0 ? displayCard.isLocked : z4;
        boolean z18 = (i & 8192) != 0 ? displayCard.touched : z5;
        boolean z19 = (i & 16384) != 0 ? displayCard.isSelected : z6;
        boolean z20 = (i & 32768) != 0 ? displayCard.isDeclined : z7;
        boolean z21 = z19;
        double d8 = (i & 65536) != 0 ? displayCard.originalAmountOnCard : d4;
        boolean z22 = (i & 131072) != 0 ? displayCard.wasRemoved : z8;
        boolean z23 = (i & 262144) != 0 ? displayCard.adjustingBalance : z9;
        boolean z24 = z22;
        boolean z25 = (i & 524288) != 0 ? displayCard.shouldEnable : z10;
        if ((i & 1048576) != 0) {
            z13 = z25;
            z12 = displayCard.applyAmount;
        } else {
            z12 = z11;
            z13 = z25;
        }
        return displayCard.copy(str7, issuerNameEnum2, cardDetails2, z14, z15, z16, str5, str6, d5, d6, j2, d7, z17, z18, z21, z20, d8, z24, z23, z13, z12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayNumber() {
        return this.displayNumber;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getAppliedAmount() {
        return this.appliedAmount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getLocalEditCardTimeStamp() {
        return this.localEditCardTimeStamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getCreditLimit() {
        return this.creditLimit;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getTouched() {
        return this.touched;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsDeclined() {
        return this.isDeclined;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final double getOriginalAmountOnCard() {
        return this.originalAmountOnCard;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getWasRemoved() {
        return this.wasRemoved;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getAdjustingBalance() {
        return this.adjustingBalance;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getShouldEnable() {
        return this.shouldEnable;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getApplyAmount() {
        return this.applyAmount;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CardDetails getDetails() {
        return this.details;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDisneyVisa() {
        return this.isDisneyVisa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCardOnFile() {
        return this.isCardOnFile;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getValidated() {
        return this.validated;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPhoneCountry() {
        return this.phoneCountry;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCardArtName() {
        return this.cardArtName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getBalance() {
        return this.balance;
    }

    @NotNull
    public final DisplayCard copy(@NotNull String displayNumber, @Nullable IssuerNameEnum issuer, @NotNull CardDetails details, boolean isDisneyVisa, boolean isCardOnFile, boolean validated, @NotNull String phoneCountry, @Nullable String cardArtName, double balance, double appliedAmount, long localEditCardTimeStamp, @Nullable Double creditLimit, boolean isLocked, boolean touched, boolean isSelected, boolean isDeclined, double originalAmountOnCard, boolean wasRemoved, boolean adjustingBalance, boolean shouldEnable, boolean applyAmount) {
        Intrinsics.checkNotNullParameter(displayNumber, "displayNumber");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(phoneCountry, "phoneCountry");
        return new DisplayCard(displayNumber, issuer, details, isDisneyVisa, isCardOnFile, validated, phoneCountry, cardArtName, balance, appliedAmount, localEditCardTimeStamp, creditLimit, isLocked, touched, isSelected, isDeclined, originalAmountOnCard, wasRemoved, adjustingBalance, shouldEnable, applyAmount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayCard)) {
            return false;
        }
        DisplayCard displayCard = (DisplayCard) other;
        return Intrinsics.areEqual(this.displayNumber, displayCard.displayNumber) && this.issuer == displayCard.issuer && Intrinsics.areEqual(this.details, displayCard.details) && this.isDisneyVisa == displayCard.isDisneyVisa && this.isCardOnFile == displayCard.isCardOnFile && this.validated == displayCard.validated && Intrinsics.areEqual(this.phoneCountry, displayCard.phoneCountry) && Intrinsics.areEqual(this.cardArtName, displayCard.cardArtName) && Double.compare(this.balance, displayCard.balance) == 0 && Double.compare(this.appliedAmount, displayCard.appliedAmount) == 0 && this.localEditCardTimeStamp == displayCard.localEditCardTimeStamp && Intrinsics.areEqual(this.creditLimit, displayCard.creditLimit) && this.isLocked == displayCard.isLocked && this.touched == displayCard.touched && this.isSelected == displayCard.isSelected && this.isDeclined == displayCard.isDeclined && Double.compare(this.originalAmountOnCard, displayCard.originalAmountOnCard) == 0 && this.wasRemoved == displayCard.wasRemoved && this.adjustingBalance == displayCard.adjustingBalance && this.shouldEnable == displayCard.shouldEnable && this.applyAmount == displayCard.applyAmount;
    }

    public final boolean getAdjustingBalance() {
        return this.adjustingBalance;
    }

    public final double getAppliedAmount() {
        return this.appliedAmount;
    }

    public final boolean getApplyAmount() {
        return this.applyAmount;
    }

    public final double getBalance() {
        return this.balance;
    }

    @Nullable
    public final String getCardArtName() {
        return this.cardArtName;
    }

    @Nullable
    public final Double getCreditLimit() {
        return this.creditLimit;
    }

    @NotNull
    public final CardDetails getDetails() {
        return this.details;
    }

    @NotNull
    public final String getDisplayNumber() {
        return this.displayNumber;
    }

    @Nullable
    public final IssuerNameEnum getIssuer() {
        return this.issuer;
    }

    public final long getLocalEditCardTimeStamp() {
        return this.localEditCardTimeStamp;
    }

    public final double getOriginalAmountOnCard() {
        return this.originalAmountOnCard;
    }

    @NotNull
    public final String getPhoneCountry() {
        return this.phoneCountry;
    }

    public final boolean getShouldEnable() {
        return this.shouldEnable;
    }

    public final boolean getTouched() {
        return this.touched;
    }

    public final boolean getValidated() {
        return this.validated;
    }

    public final boolean getWasRemoved() {
        return this.wasRemoved;
    }

    public int hashCode() {
        int iHashCode = this.displayNumber.hashCode() * 31;
        IssuerNameEnum issuerNameEnum = this.issuer;
        int iHashCode2 = (((((((((((iHashCode + (issuerNameEnum == null ? 0 : issuerNameEnum.hashCode())) * 31) + this.details.hashCode()) * 31) + Boolean.hashCode(this.isDisneyVisa)) * 31) + Boolean.hashCode(this.isCardOnFile)) * 31) + Boolean.hashCode(this.validated)) * 31) + this.phoneCountry.hashCode()) * 31;
        String str = this.cardArtName;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Double.hashCode(this.balance)) * 31) + Double.hashCode(this.appliedAmount)) * 31) + Long.hashCode(this.localEditCardTimeStamp)) * 31;
        Double d = this.creditLimit;
        return ((((((((((((((((((iHashCode3 + (d != null ? d.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLocked)) * 31) + Boolean.hashCode(this.touched)) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isDeclined)) * 31) + Double.hashCode(this.originalAmountOnCard)) * 31) + Boolean.hashCode(this.wasRemoved)) * 31) + Boolean.hashCode(this.adjustingBalance)) * 31) + Boolean.hashCode(this.shouldEnable)) * 31) + Boolean.hashCode(this.applyAmount);
    }

    public final boolean isCardOnFile() {
        return this.isCardOnFile;
    }

    public final boolean isDeclined() {
        return this.isDeclined;
    }

    public final boolean isDisneyVisa() {
        return this.isDisneyVisa;
    }

    public final boolean isLocked() {
        return this.isLocked;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setAdjustingBalance(boolean z) {
        this.adjustingBalance = z;
    }

    public final void setAppliedAmount(double d) {
        this.appliedAmount = d;
    }

    public final void setApplyAmount(boolean z) {
        this.applyAmount = z;
    }

    public final void setBalance(double d) {
        this.balance = d;
    }

    public final void setCreditLimit(@Nullable Double d) {
        this.creditLimit = d;
    }

    public final void setDeclined(boolean z) {
        this.isDeclined = z;
    }

    public final void setLocalEditCardTimeStamp(long j) {
        this.localEditCardTimeStamp = j;
    }

    public final void setLocked(boolean z) {
        this.isLocked = z;
    }

    public final void setOriginalAmountOnCard(double d) {
        this.originalAmountOnCard = d;
    }

    public final void setPhoneCountry(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phoneCountry = str;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setShouldEnable(boolean z) {
        this.shouldEnable = z;
    }

    public final void setTouched(boolean z) {
        this.touched = z;
    }

    public final void setValidated(boolean z) {
        this.validated = z;
    }

    public final void setWasRemoved(boolean z) {
        this.wasRemoved = z;
    }

    @NotNull
    public String toString() {
        return "DisplayCard(displayNumber=" + this.displayNumber + ", issuer=" + this.issuer + ", details=" + this.details + ", isDisneyVisa=" + this.isDisneyVisa + ", isCardOnFile=" + this.isCardOnFile + ", validated=" + this.validated + ", phoneCountry=" + this.phoneCountry + ", cardArtName=" + this.cardArtName + ", balance=" + this.balance + ", appliedAmount=" + this.appliedAmount + ", localEditCardTimeStamp=" + this.localEditCardTimeStamp + ", creditLimit=" + this.creditLimit + ", isLocked=" + this.isLocked + ", touched=" + this.touched + ", isSelected=" + this.isSelected + ", isDeclined=" + this.isDeclined + ", originalAmountOnCard=" + this.originalAmountOnCard + ", wasRemoved=" + this.wasRemoved + ", adjustingBalance=" + this.adjustingBalance + ", shouldEnable=" + this.shouldEnable + ", applyAmount=" + this.applyAmount + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DisplayCard(String str, IssuerNameEnum issuerNameEnum, CardDetails cardDetails, boolean z, boolean z2, boolean z3, String str2, String str3, double d, double d2, long j, Double d3, boolean z4, boolean z5, boolean z6, boolean z7, double d4, boolean z8, boolean z9, boolean z10, boolean z11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        boolean z12 = (i & 8) != 0 ? false : z;
        boolean z13 = (i & 16) != 0 ? false : z2;
        boolean z14 = (i & 32) != 0 ? false : z3;
        if ((i & 64) != 0) {
            String country = Locale.US.getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
            str4 = country;
        } else {
            str4 = str2;
        }
        this(str, issuerNameEnum, cardDetails, z12, z13, z14, str4, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? 0.0d : d, (i & 512) != 0 ? 0.0d : d2, (i & 1024) != 0 ? 0L : j, (i & 2048) != 0 ? null : d3, (i & 4096) != 0 ? false : z4, (i & 8192) != 0 ? false : z5, (i & 16384) != 0 ? false : z6, (32768 & i) != 0 ? false : z7, (65536 & i) != 0 ? 0.0d : d4, (131072 & i) != 0 ? false : z8, (262144 & i) != 0 ? false : z9, (524288 & i) != 0 ? false : z10, (i & 1048576) != 0 ? true : z11);
    }
}
