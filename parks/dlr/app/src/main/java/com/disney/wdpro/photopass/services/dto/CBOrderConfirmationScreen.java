package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bá\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003Já\u0001\u0010F\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020LHÖ\u0001J\t\u0010M\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001d¨\u0006N"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBOrderConfirmationScreen;", "Ljava/io/Serializable;", "authorizationLabel", "Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;", "confirmationMessage", "confirmationNumber", "creditCardAsset", "", "emailLabel", "endingInLabel", "orderConfirmationCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "orderConfirmationHeader", "orderDateLabel", "paidLabel", "phoneLabel", "rrnLabel", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "subTotalLabel", "taxLabel", "Lcom/disney/wdpro/photopass/services/dto/CBTax;", "totalOrderPriceLabel", "withLabel", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBCta;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTax;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;)V", "getAuthorizationLabel", "()Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;", "getConfirmationMessage", "getConfirmationNumber", "getCreditCardAsset", "()Ljava/lang/String;", "getEmailLabel", "getEndingInLabel", "getOrderConfirmationCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getOrderConfirmationHeader", "getOrderDateLabel", "getPaidLabel", "getPhoneLabel", "getRrnLabel", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getSubTotalLabel", "getTaxLabel", "()Lcom/disney/wdpro/photopass/services/dto/CBTax;", "getTotalOrderPriceLabel", "getWithLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBOrderConfirmationScreen implements Serializable {

    @Nullable
    private final CBTitleMessage authorizationLabel;

    @Nullable
    private final CBTitleMessage confirmationMessage;

    @Nullable
    private final CBTitleMessage confirmationNumber;

    @Nullable
    private final String creditCardAsset;

    @Nullable
    private final CBTitleMessage emailLabel;

    @Nullable
    private final CBTitleMessage endingInLabel;

    @Nullable
    private final CBCta orderConfirmationCTA;

    @Nullable
    private final String orderConfirmationHeader;

    @Nullable
    private final CBTitleMessage orderDateLabel;

    @Nullable
    private final CBTitleMessage paidLabel;

    @Nullable
    private final CBTitleMessage phoneLabel;

    @Nullable
    private final CBTitleMessage rrnLabel;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @Nullable
    private final CBTitleMessage subTotalLabel;

    @Nullable
    private final CBTax taxLabel;

    @Nullable
    private final CBTitleMessage totalOrderPriceLabel;

    @Nullable
    private final CBTitleMessage withLabel;

    @JsonCreator
    public CBOrderConfirmationScreen() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public static /* synthetic */ CBOrderConfirmationScreen copy$default(CBOrderConfirmationScreen cBOrderConfirmationScreen, CBTitleMessage cBTitleMessage, CBTitleMessage cBTitleMessage2, CBTitleMessage cBTitleMessage3, String str, CBTitleMessage cBTitleMessage4, CBTitleMessage cBTitleMessage5, CBCta cBCta, String str2, CBTitleMessage cBTitleMessage6, CBTitleMessage cBTitleMessage7, CBTitleMessage cBTitleMessage8, CBTitleMessage cBTitleMessage9, CBAnalytics cBAnalytics, CBText cBText, CBTitleMessage cBTitleMessage10, CBTax cBTax, CBTitleMessage cBTitleMessage11, CBTitleMessage cBTitleMessage12, int i, Object obj) {
        CBTitleMessage cBTitleMessage13;
        CBTitleMessage cBTitleMessage14;
        CBTitleMessage cBTitleMessage15 = (i & 1) != 0 ? cBOrderConfirmationScreen.authorizationLabel : cBTitleMessage;
        CBTitleMessage cBTitleMessage16 = (i & 2) != 0 ? cBOrderConfirmationScreen.confirmationMessage : cBTitleMessage2;
        CBTitleMessage cBTitleMessage17 = (i & 4) != 0 ? cBOrderConfirmationScreen.confirmationNumber : cBTitleMessage3;
        String str3 = (i & 8) != 0 ? cBOrderConfirmationScreen.creditCardAsset : str;
        CBTitleMessage cBTitleMessage18 = (i & 16) != 0 ? cBOrderConfirmationScreen.emailLabel : cBTitleMessage4;
        CBTitleMessage cBTitleMessage19 = (i & 32) != 0 ? cBOrderConfirmationScreen.endingInLabel : cBTitleMessage5;
        CBCta cBCta2 = (i & 64) != 0 ? cBOrderConfirmationScreen.orderConfirmationCTA : cBCta;
        String str4 = (i & 128) != 0 ? cBOrderConfirmationScreen.orderConfirmationHeader : str2;
        CBTitleMessage cBTitleMessage20 = (i & 256) != 0 ? cBOrderConfirmationScreen.orderDateLabel : cBTitleMessage6;
        CBTitleMessage cBTitleMessage21 = (i & 512) != 0 ? cBOrderConfirmationScreen.paidLabel : cBTitleMessage7;
        CBTitleMessage cBTitleMessage22 = (i & 1024) != 0 ? cBOrderConfirmationScreen.phoneLabel : cBTitleMessage8;
        CBTitleMessage cBTitleMessage23 = (i & 2048) != 0 ? cBOrderConfirmationScreen.rrnLabel : cBTitleMessage9;
        CBAnalytics cBAnalytics2 = (i & 4096) != 0 ? cBOrderConfirmationScreen.screenAnalytics : cBAnalytics;
        CBText cBText2 = (i & 8192) != 0 ? cBOrderConfirmationScreen.screenTitle : cBText;
        CBTitleMessage cBTitleMessage24 = cBTitleMessage15;
        CBTitleMessage cBTitleMessage25 = (i & 16384) != 0 ? cBOrderConfirmationScreen.subTotalLabel : cBTitleMessage10;
        CBTax cBTax2 = (i & 32768) != 0 ? cBOrderConfirmationScreen.taxLabel : cBTax;
        CBTitleMessage cBTitleMessage26 = (i & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? cBOrderConfirmationScreen.totalOrderPriceLabel : cBTitleMessage11;
        if ((i & 131072) != 0) {
            cBTitleMessage14 = cBTitleMessage26;
            cBTitleMessage13 = cBOrderConfirmationScreen.withLabel;
        } else {
            cBTitleMessage13 = cBTitleMessage12;
            cBTitleMessage14 = cBTitleMessage26;
        }
        return cBOrderConfirmationScreen.copy(cBTitleMessage24, cBTitleMessage16, cBTitleMessage17, str3, cBTitleMessage18, cBTitleMessage19, cBCta2, str4, cBTitleMessage20, cBTitleMessage21, cBTitleMessage22, cBTitleMessage23, cBAnalytics2, cBText2, cBTitleMessage25, cBTax2, cBTitleMessage14, cBTitleMessage13);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBTitleMessage getAuthorizationLabel() {
        return this.authorizationLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CBTitleMessage getPaidLabel() {
        return this.paidLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CBTitleMessage getPhoneLabel() {
        return this.phoneLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CBTitleMessage getRrnLabel() {
        return this.rrnLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CBTitleMessage getSubTotalLabel() {
        return this.subTotalLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CBTax getTaxLabel() {
        return this.taxLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CBTitleMessage getTotalOrderPriceLabel() {
        return this.totalOrderPriceLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final CBTitleMessage getWithLabel() {
        return this.withLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBTitleMessage getConfirmationMessage() {
        return this.confirmationMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBTitleMessage getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCreditCardAsset() {
        return this.creditCardAsset;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBTitleMessage getEmailLabel() {
        return this.emailLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBTitleMessage getEndingInLabel() {
        return this.endingInLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBCta getOrderConfirmationCTA() {
        return this.orderConfirmationCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOrderConfirmationHeader() {
        return this.orderConfirmationHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CBTitleMessage getOrderDateLabel() {
        return this.orderDateLabel;
    }

    @NotNull
    public final CBOrderConfirmationScreen copy(@JsonProperty("authorizationLabel") @Nullable CBTitleMessage authorizationLabel, @JsonProperty("confirmationMessage") @Nullable CBTitleMessage confirmationMessage, @JsonProperty("confirmationNumber") @Nullable CBTitleMessage confirmationNumber, @JsonProperty("creditCardAsset") @Nullable String creditCardAsset, @JsonProperty("emailLabel") @Nullable CBTitleMessage emailLabel, @JsonProperty("endingInLabel") @Nullable CBTitleMessage endingInLabel, @JsonProperty("orderConfirmationCTA") @Nullable CBCta orderConfirmationCTA, @JsonProperty("orderConfirmationHeader") @Nullable String orderConfirmationHeader, @JsonProperty("orderDateLabel") @Nullable CBTitleMessage orderDateLabel, @JsonProperty("paidLabel") @Nullable CBTitleMessage paidLabel, @JsonProperty("phoneLabel") @Nullable CBTitleMessage phoneLabel, @JsonProperty("rrnLabel") @Nullable CBTitleMessage rrnLabel, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle, @JsonProperty("subTotalLabel") @Nullable CBTitleMessage subTotalLabel, @JsonProperty("taxLabel") @Nullable CBTax taxLabel, @JsonProperty("totalOrderPriceLabel") @Nullable CBTitleMessage totalOrderPriceLabel, @JsonProperty("withLabel") @Nullable CBTitleMessage withLabel) {
        return new CBOrderConfirmationScreen(authorizationLabel, confirmationMessage, confirmationNumber, creditCardAsset, emailLabel, endingInLabel, orderConfirmationCTA, orderConfirmationHeader, orderDateLabel, paidLabel, phoneLabel, rrnLabel, screenAnalytics, screenTitle, subTotalLabel, taxLabel, totalOrderPriceLabel, withLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBOrderConfirmationScreen)) {
            return false;
        }
        CBOrderConfirmationScreen cBOrderConfirmationScreen = (CBOrderConfirmationScreen) other;
        return Intrinsics.areEqual(this.authorizationLabel, cBOrderConfirmationScreen.authorizationLabel) && Intrinsics.areEqual(this.confirmationMessage, cBOrderConfirmationScreen.confirmationMessage) && Intrinsics.areEqual(this.confirmationNumber, cBOrderConfirmationScreen.confirmationNumber) && Intrinsics.areEqual(this.creditCardAsset, cBOrderConfirmationScreen.creditCardAsset) && Intrinsics.areEqual(this.emailLabel, cBOrderConfirmationScreen.emailLabel) && Intrinsics.areEqual(this.endingInLabel, cBOrderConfirmationScreen.endingInLabel) && Intrinsics.areEqual(this.orderConfirmationCTA, cBOrderConfirmationScreen.orderConfirmationCTA) && Intrinsics.areEqual(this.orderConfirmationHeader, cBOrderConfirmationScreen.orderConfirmationHeader) && Intrinsics.areEqual(this.orderDateLabel, cBOrderConfirmationScreen.orderDateLabel) && Intrinsics.areEqual(this.paidLabel, cBOrderConfirmationScreen.paidLabel) && Intrinsics.areEqual(this.phoneLabel, cBOrderConfirmationScreen.phoneLabel) && Intrinsics.areEqual(this.rrnLabel, cBOrderConfirmationScreen.rrnLabel) && Intrinsics.areEqual(this.screenAnalytics, cBOrderConfirmationScreen.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBOrderConfirmationScreen.screenTitle) && Intrinsics.areEqual(this.subTotalLabel, cBOrderConfirmationScreen.subTotalLabel) && Intrinsics.areEqual(this.taxLabel, cBOrderConfirmationScreen.taxLabel) && Intrinsics.areEqual(this.totalOrderPriceLabel, cBOrderConfirmationScreen.totalOrderPriceLabel) && Intrinsics.areEqual(this.withLabel, cBOrderConfirmationScreen.withLabel);
    }

    @Nullable
    public final CBTitleMessage getAuthorizationLabel() {
        return this.authorizationLabel;
    }

    @Nullable
    public final CBTitleMessage getConfirmationMessage() {
        return this.confirmationMessage;
    }

    @Nullable
    public final CBTitleMessage getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getCreditCardAsset() {
        return this.creditCardAsset;
    }

    @Nullable
    public final CBTitleMessage getEmailLabel() {
        return this.emailLabel;
    }

    @Nullable
    public final CBTitleMessage getEndingInLabel() {
        return this.endingInLabel;
    }

    @Nullable
    public final CBCta getOrderConfirmationCTA() {
        return this.orderConfirmationCTA;
    }

    @Nullable
    public final String getOrderConfirmationHeader() {
        return this.orderConfirmationHeader;
    }

    @Nullable
    public final CBTitleMessage getOrderDateLabel() {
        return this.orderDateLabel;
    }

    @Nullable
    public final CBTitleMessage getPaidLabel() {
        return this.paidLabel;
    }

    @Nullable
    public final CBTitleMessage getPhoneLabel() {
        return this.phoneLabel;
    }

    @Nullable
    public final CBTitleMessage getRrnLabel() {
        return this.rrnLabel;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final CBTitleMessage getSubTotalLabel() {
        return this.subTotalLabel;
    }

    @Nullable
    public final CBTax getTaxLabel() {
        return this.taxLabel;
    }

    @Nullable
    public final CBTitleMessage getTotalOrderPriceLabel() {
        return this.totalOrderPriceLabel;
    }

    @Nullable
    public final CBTitleMessage getWithLabel() {
        return this.withLabel;
    }

    public int hashCode() {
        CBTitleMessage cBTitleMessage = this.authorizationLabel;
        int iHashCode = (cBTitleMessage == null ? 0 : cBTitleMessage.hashCode()) * 31;
        CBTitleMessage cBTitleMessage2 = this.confirmationMessage;
        int iHashCode2 = (iHashCode + (cBTitleMessage2 == null ? 0 : cBTitleMessage2.hashCode())) * 31;
        CBTitleMessage cBTitleMessage3 = this.confirmationNumber;
        int iHashCode3 = (iHashCode2 + (cBTitleMessage3 == null ? 0 : cBTitleMessage3.hashCode())) * 31;
        String str = this.creditCardAsset;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        CBTitleMessage cBTitleMessage4 = this.emailLabel;
        int iHashCode5 = (iHashCode4 + (cBTitleMessage4 == null ? 0 : cBTitleMessage4.hashCode())) * 31;
        CBTitleMessage cBTitleMessage5 = this.endingInLabel;
        int iHashCode6 = (iHashCode5 + (cBTitleMessage5 == null ? 0 : cBTitleMessage5.hashCode())) * 31;
        CBCta cBCta = this.orderConfirmationCTA;
        int iHashCode7 = (iHashCode6 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        String str2 = this.orderConfirmationHeader;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CBTitleMessage cBTitleMessage6 = this.orderDateLabel;
        int iHashCode9 = (iHashCode8 + (cBTitleMessage6 == null ? 0 : cBTitleMessage6.hashCode())) * 31;
        CBTitleMessage cBTitleMessage7 = this.paidLabel;
        int iHashCode10 = (iHashCode9 + (cBTitleMessage7 == null ? 0 : cBTitleMessage7.hashCode())) * 31;
        CBTitleMessage cBTitleMessage8 = this.phoneLabel;
        int iHashCode11 = (iHashCode10 + (cBTitleMessage8 == null ? 0 : cBTitleMessage8.hashCode())) * 31;
        CBTitleMessage cBTitleMessage9 = this.rrnLabel;
        int iHashCode12 = (iHashCode11 + (cBTitleMessage9 == null ? 0 : cBTitleMessage9.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode13 = (iHashCode12 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText = this.screenTitle;
        int iHashCode14 = (iHashCode13 + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBTitleMessage cBTitleMessage10 = this.subTotalLabel;
        int iHashCode15 = (iHashCode14 + (cBTitleMessage10 == null ? 0 : cBTitleMessage10.hashCode())) * 31;
        CBTax cBTax = this.taxLabel;
        int iHashCode16 = (iHashCode15 + (cBTax == null ? 0 : cBTax.hashCode())) * 31;
        CBTitleMessage cBTitleMessage11 = this.totalOrderPriceLabel;
        int iHashCode17 = (iHashCode16 + (cBTitleMessage11 == null ? 0 : cBTitleMessage11.hashCode())) * 31;
        CBTitleMessage cBTitleMessage12 = this.withLabel;
        return iHashCode17 + (cBTitleMessage12 != null ? cBTitleMessage12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBOrderConfirmationScreen(authorizationLabel=" + this.authorizationLabel + ", confirmationMessage=" + this.confirmationMessage + ", confirmationNumber=" + this.confirmationNumber + ", creditCardAsset=" + this.creditCardAsset + ", emailLabel=" + this.emailLabel + ", endingInLabel=" + this.endingInLabel + ", orderConfirmationCTA=" + this.orderConfirmationCTA + ", orderConfirmationHeader=" + this.orderConfirmationHeader + ", orderDateLabel=" + this.orderDateLabel + ", paidLabel=" + this.paidLabel + ", phoneLabel=" + this.phoneLabel + ", rrnLabel=" + this.rrnLabel + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ", subTotalLabel=" + this.subTotalLabel + ", taxLabel=" + this.taxLabel + ", totalOrderPriceLabel=" + this.totalOrderPriceLabel + ", withLabel=" + this.withLabel + ")";
    }

    @JsonCreator
    public CBOrderConfirmationScreen(@JsonProperty("authorizationLabel") @Nullable CBTitleMessage cBTitleMessage, @JsonProperty("confirmationMessage") @Nullable CBTitleMessage cBTitleMessage2, @JsonProperty("confirmationNumber") @Nullable CBTitleMessage cBTitleMessage3, @JsonProperty("creditCardAsset") @Nullable String str, @JsonProperty("emailLabel") @Nullable CBTitleMessage cBTitleMessage4, @JsonProperty("endingInLabel") @Nullable CBTitleMessage cBTitleMessage5, @JsonProperty("orderConfirmationCTA") @Nullable CBCta cBCta, @JsonProperty("orderConfirmationHeader") @Nullable String str2, @JsonProperty("orderDateLabel") @Nullable CBTitleMessage cBTitleMessage6, @JsonProperty("paidLabel") @Nullable CBTitleMessage cBTitleMessage7, @JsonProperty("phoneLabel") @Nullable CBTitleMessage cBTitleMessage8, @JsonProperty("rrnLabel") @Nullable CBTitleMessage cBTitleMessage9, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText, @JsonProperty("subTotalLabel") @Nullable CBTitleMessage cBTitleMessage10, @JsonProperty("taxLabel") @Nullable CBTax cBTax, @JsonProperty("totalOrderPriceLabel") @Nullable CBTitleMessage cBTitleMessage11, @JsonProperty("withLabel") @Nullable CBTitleMessage cBTitleMessage12) {
        this.authorizationLabel = cBTitleMessage;
        this.confirmationMessage = cBTitleMessage2;
        this.confirmationNumber = cBTitleMessage3;
        this.creditCardAsset = str;
        this.emailLabel = cBTitleMessage4;
        this.endingInLabel = cBTitleMessage5;
        this.orderConfirmationCTA = cBCta;
        this.orderConfirmationHeader = str2;
        this.orderDateLabel = cBTitleMessage6;
        this.paidLabel = cBTitleMessage7;
        this.phoneLabel = cBTitleMessage8;
        this.rrnLabel = cBTitleMessage9;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText;
        this.subTotalLabel = cBTitleMessage10;
        this.taxLabel = cBTax;
        this.totalOrderPriceLabel = cBTitleMessage11;
        this.withLabel = cBTitleMessage12;
    }

    public /* synthetic */ CBOrderConfirmationScreen(CBTitleMessage cBTitleMessage, CBTitleMessage cBTitleMessage2, CBTitleMessage cBTitleMessage3, String str, CBTitleMessage cBTitleMessage4, CBTitleMessage cBTitleMessage5, CBCta cBCta, String str2, CBTitleMessage cBTitleMessage6, CBTitleMessage cBTitleMessage7, CBTitleMessage cBTitleMessage8, CBTitleMessage cBTitleMessage9, CBAnalytics cBAnalytics, CBText cBText, CBTitleMessage cBTitleMessage10, CBTax cBTax, CBTitleMessage cBTitleMessage11, CBTitleMessage cBTitleMessage12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBTitleMessage, (i & 2) != 0 ? null : cBTitleMessage2, (i & 4) != 0 ? null : cBTitleMessage3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : cBTitleMessage4, (i & 32) != 0 ? null : cBTitleMessage5, (i & 64) != 0 ? null : cBCta, (i & 128) != 0 ? null : str2, (i & 256) != 0 ? null : cBTitleMessage6, (i & 512) != 0 ? null : cBTitleMessage7, (i & 1024) != 0 ? null : cBTitleMessage8, (i & 2048) != 0 ? null : cBTitleMessage9, (i & 4096) != 0 ? null : cBAnalytics, (i & 8192) != 0 ? null : cBText, (i & 16384) != 0 ? null : cBTitleMessage10, (i & 32768) != 0 ? null : cBTax, (i & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? null : cBTitleMessage11, (i & 131072) != 0 ? null : cBTitleMessage12);
    }
}
