package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003Já\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020CHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Confirm;", "", "anotherDayButton", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "auth", "confirmationNumber", "contactUs", "emailConfirmation", "emailTitle", "heading", "orderDate", "paidWith", "partyTitle", "phoneTitle", "redeemTimeText", "rrn", "showtimeStart", "subtotal", "tax", "totalPrice", "validOn", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;)V", "getAnotherDayButton", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "getAuth", "getConfirmationNumber", "getContactUs", "getEmailConfirmation", "getEmailTitle", "getHeading", "getOrderDate", "getPaidWith", "getPartyTitle", "getPhoneTitle", "getRedeemTimeText", "getRrn", "getShowtimeStart", "getSubtotal", "getTax", "getTotalPrice", "getValidOn", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Confirm {

    @Nullable
    private final Container anotherDayButton;

    @Nullable
    private final Container auth;

    @Nullable
    private final Container confirmationNumber;

    @Nullable
    private final Container contactUs;

    @Nullable
    private final Container emailConfirmation;

    @Nullable
    private final Container emailTitle;

    @Nullable
    private final Container heading;

    @Nullable
    private final Container orderDate;

    @Nullable
    private final Container paidWith;

    @Nullable
    private final Container partyTitle;

    @Nullable
    private final Container phoneTitle;

    @Nullable
    private final Container redeemTimeText;

    @Nullable
    private final Container rrn;

    @Nullable
    private final Container showtimeStart;

    @Nullable
    private final Container subtotal;

    @Nullable
    private final Container tax;

    @Nullable
    private final Container totalPrice;

    @Nullable
    private final Container validOn;

    public Confirm(@Nullable Container container, @Nullable Container container2, @Nullable Container container3, @Nullable Container container4, @Nullable Container container5, @Nullable Container container6, @Nullable Container container7, @Nullable Container container8, @Nullable Container container9, @Nullable Container container10, @Nullable Container container11, @Nullable Container container12, @Nullable Container container13, @Nullable Container container14, @Nullable Container container15, @Nullable Container container16, @Nullable Container container17, @Nullable Container container18) {
        this.anotherDayButton = container;
        this.auth = container2;
        this.confirmationNumber = container3;
        this.contactUs = container4;
        this.emailConfirmation = container5;
        this.emailTitle = container6;
        this.heading = container7;
        this.orderDate = container8;
        this.paidWith = container9;
        this.partyTitle = container10;
        this.phoneTitle = container11;
        this.redeemTimeText = container12;
        this.rrn = container13;
        this.showtimeStart = container14;
        this.subtotal = container15;
        this.tax = container16;
        this.totalPrice = container17;
        this.validOn = container18;
    }

    public static /* synthetic */ Confirm copy$default(Confirm confirm, Container container, Container container2, Container container3, Container container4, Container container5, Container container6, Container container7, Container container8, Container container9, Container container10, Container container11, Container container12, Container container13, Container container14, Container container15, Container container16, Container container17, Container container18, int i, Object obj) {
        Container container19;
        Container container20;
        Container container21 = (i & 1) != 0 ? confirm.anotherDayButton : container;
        Container container22 = (i & 2) != 0 ? confirm.auth : container2;
        Container container23 = (i & 4) != 0 ? confirm.confirmationNumber : container3;
        Container container24 = (i & 8) != 0 ? confirm.contactUs : container4;
        Container container25 = (i & 16) != 0 ? confirm.emailConfirmation : container5;
        Container container26 = (i & 32) != 0 ? confirm.emailTitle : container6;
        Container container27 = (i & 64) != 0 ? confirm.heading : container7;
        Container container28 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? confirm.orderDate : container8;
        Container container29 = (i & 256) != 0 ? confirm.paidWith : container9;
        Container container30 = (i & 512) != 0 ? confirm.partyTitle : container10;
        Container container31 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? confirm.phoneTitle : container11;
        Container container32 = (i & 2048) != 0 ? confirm.redeemTimeText : container12;
        Container container33 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? confirm.rrn : container13;
        Container container34 = (i & 8192) != 0 ? confirm.showtimeStart : container14;
        Container container35 = container21;
        Container container36 = (i & 16384) != 0 ? confirm.subtotal : container15;
        Container container37 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? confirm.tax : container16;
        Container container38 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? confirm.totalPrice : container17;
        if ((i & 131072) != 0) {
            container20 = container38;
            container19 = confirm.validOn;
        } else {
            container19 = container18;
            container20 = container38;
        }
        return confirm.copy(container35, container22, container23, container24, container25, container26, container27, container28, container29, container30, container31, container32, container33, container34, container36, container37, container20, container19);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Container getAnotherDayButton() {
        return this.anotherDayButton;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Container getPartyTitle() {
        return this.partyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Container getPhoneTitle() {
        return this.phoneTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Container getRedeemTimeText() {
        return this.redeemTimeText;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Container getRrn() {
        return this.rrn;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Container getShowtimeStart() {
        return this.showtimeStart;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Container getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Container getTax() {
        return this.tax;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Container getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Container getValidOn() {
        return this.validOn;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Container getAuth() {
        return this.auth;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Container getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Container getContactUs() {
        return this.contactUs;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Container getEmailConfirmation() {
        return this.emailConfirmation;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Container getEmailTitle() {
        return this.emailTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Container getHeading() {
        return this.heading;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Container getOrderDate() {
        return this.orderDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Container getPaidWith() {
        return this.paidWith;
    }

    @NotNull
    public final Confirm copy(@Nullable Container anotherDayButton, @Nullable Container auth, @Nullable Container confirmationNumber, @Nullable Container contactUs, @Nullable Container emailConfirmation, @Nullable Container emailTitle, @Nullable Container heading, @Nullable Container orderDate, @Nullable Container paidWith, @Nullable Container partyTitle, @Nullable Container phoneTitle, @Nullable Container redeemTimeText, @Nullable Container rrn, @Nullable Container showtimeStart, @Nullable Container subtotal, @Nullable Container tax, @Nullable Container totalPrice, @Nullable Container validOn) {
        return new Confirm(anotherDayButton, auth, confirmationNumber, contactUs, emailConfirmation, emailTitle, heading, orderDate, paidWith, partyTitle, phoneTitle, redeemTimeText, rrn, showtimeStart, subtotal, tax, totalPrice, validOn);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Confirm)) {
            return false;
        }
        Confirm confirm = (Confirm) other;
        return Intrinsics.areEqual(this.anotherDayButton, confirm.anotherDayButton) && Intrinsics.areEqual(this.auth, confirm.auth) && Intrinsics.areEqual(this.confirmationNumber, confirm.confirmationNumber) && Intrinsics.areEqual(this.contactUs, confirm.contactUs) && Intrinsics.areEqual(this.emailConfirmation, confirm.emailConfirmation) && Intrinsics.areEqual(this.emailTitle, confirm.emailTitle) && Intrinsics.areEqual(this.heading, confirm.heading) && Intrinsics.areEqual(this.orderDate, confirm.orderDate) && Intrinsics.areEqual(this.paidWith, confirm.paidWith) && Intrinsics.areEqual(this.partyTitle, confirm.partyTitle) && Intrinsics.areEqual(this.phoneTitle, confirm.phoneTitle) && Intrinsics.areEqual(this.redeemTimeText, confirm.redeemTimeText) && Intrinsics.areEqual(this.rrn, confirm.rrn) && Intrinsics.areEqual(this.showtimeStart, confirm.showtimeStart) && Intrinsics.areEqual(this.subtotal, confirm.subtotal) && Intrinsics.areEqual(this.tax, confirm.tax) && Intrinsics.areEqual(this.totalPrice, confirm.totalPrice) && Intrinsics.areEqual(this.validOn, confirm.validOn);
    }

    @Nullable
    public final Container getAnotherDayButton() {
        return this.anotherDayButton;
    }

    @Nullable
    public final Container getAuth() {
        return this.auth;
    }

    @Nullable
    public final Container getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final Container getContactUs() {
        return this.contactUs;
    }

    @Nullable
    public final Container getEmailConfirmation() {
        return this.emailConfirmation;
    }

    @Nullable
    public final Container getEmailTitle() {
        return this.emailTitle;
    }

    @Nullable
    public final Container getHeading() {
        return this.heading;
    }

    @Nullable
    public final Container getOrderDate() {
        return this.orderDate;
    }

    @Nullable
    public final Container getPaidWith() {
        return this.paidWith;
    }

    @Nullable
    public final Container getPartyTitle() {
        return this.partyTitle;
    }

    @Nullable
    public final Container getPhoneTitle() {
        return this.phoneTitle;
    }

    @Nullable
    public final Container getRedeemTimeText() {
        return this.redeemTimeText;
    }

    @Nullable
    public final Container getRrn() {
        return this.rrn;
    }

    @Nullable
    public final Container getShowtimeStart() {
        return this.showtimeStart;
    }

    @Nullable
    public final Container getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final Container getTax() {
        return this.tax;
    }

    @Nullable
    public final Container getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    public final Container getValidOn() {
        return this.validOn;
    }

    public int hashCode() {
        Container container = this.anotherDayButton;
        int iHashCode = (container == null ? 0 : container.hashCode()) * 31;
        Container container2 = this.auth;
        int iHashCode2 = (iHashCode + (container2 == null ? 0 : container2.hashCode())) * 31;
        Container container3 = this.confirmationNumber;
        int iHashCode3 = (iHashCode2 + (container3 == null ? 0 : container3.hashCode())) * 31;
        Container container4 = this.contactUs;
        int iHashCode4 = (iHashCode3 + (container4 == null ? 0 : container4.hashCode())) * 31;
        Container container5 = this.emailConfirmation;
        int iHashCode5 = (iHashCode4 + (container5 == null ? 0 : container5.hashCode())) * 31;
        Container container6 = this.emailTitle;
        int iHashCode6 = (iHashCode5 + (container6 == null ? 0 : container6.hashCode())) * 31;
        Container container7 = this.heading;
        int iHashCode7 = (iHashCode6 + (container7 == null ? 0 : container7.hashCode())) * 31;
        Container container8 = this.orderDate;
        int iHashCode8 = (iHashCode7 + (container8 == null ? 0 : container8.hashCode())) * 31;
        Container container9 = this.paidWith;
        int iHashCode9 = (iHashCode8 + (container9 == null ? 0 : container9.hashCode())) * 31;
        Container container10 = this.partyTitle;
        int iHashCode10 = (iHashCode9 + (container10 == null ? 0 : container10.hashCode())) * 31;
        Container container11 = this.phoneTitle;
        int iHashCode11 = (iHashCode10 + (container11 == null ? 0 : container11.hashCode())) * 31;
        Container container12 = this.redeemTimeText;
        int iHashCode12 = (iHashCode11 + (container12 == null ? 0 : container12.hashCode())) * 31;
        Container container13 = this.rrn;
        int iHashCode13 = (iHashCode12 + (container13 == null ? 0 : container13.hashCode())) * 31;
        Container container14 = this.showtimeStart;
        int iHashCode14 = (iHashCode13 + (container14 == null ? 0 : container14.hashCode())) * 31;
        Container container15 = this.subtotal;
        int iHashCode15 = (iHashCode14 + (container15 == null ? 0 : container15.hashCode())) * 31;
        Container container16 = this.tax;
        int iHashCode16 = (iHashCode15 + (container16 == null ? 0 : container16.hashCode())) * 31;
        Container container17 = this.totalPrice;
        int iHashCode17 = (iHashCode16 + (container17 == null ? 0 : container17.hashCode())) * 31;
        Container container18 = this.validOn;
        return iHashCode17 + (container18 != null ? container18.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Confirm(anotherDayButton=" + this.anotherDayButton + ", auth=" + this.auth + ", confirmationNumber=" + this.confirmationNumber + ", contactUs=" + this.contactUs + ", emailConfirmation=" + this.emailConfirmation + ", emailTitle=" + this.emailTitle + ", heading=" + this.heading + ", orderDate=" + this.orderDate + ", paidWith=" + this.paidWith + ", partyTitle=" + this.partyTitle + ", phoneTitle=" + this.phoneTitle + ", redeemTimeText=" + this.redeemTimeText + ", rrn=" + this.rrn + ", showtimeStart=" + this.showtimeStart + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", totalPrice=" + this.totalPrice + ", validOn=" + this.validOn + ")";
    }
}
