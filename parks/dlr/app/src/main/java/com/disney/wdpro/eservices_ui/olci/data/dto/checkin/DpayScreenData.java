package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardDetailView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.domain.PaymentSession;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017JJ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/DpayScreenData;", "", "paymentSession", "Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;", "paymentStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardDetailView;", "paymentScreenErrors", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "exceptionDesc", "", "haveSettlementMethod", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardDetailView;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;Ljava/lang/String;Ljava/lang/Boolean;)V", "getPaymentSession", "()Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;", "getPaymentStaticContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardDetailView;", "getPaymentScreenErrors", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "getExceptionDesc", "()Ljava/lang/String;", "getHaveSettlementMethod", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardDetailView;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/DpayScreenData;", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DpayScreenData {
    public static final int $stable = 0;

    @Nullable
    private final String exceptionDesc;

    @Nullable
    private final Boolean haveSettlementMethod;

    @Nullable
    private final ErrorScreen paymentScreenErrors;

    @Nullable
    private final PaymentSession paymentSession;

    @Nullable
    private final CreditCardDetailView paymentStaticContent;

    public DpayScreenData() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ DpayScreenData copy$default(DpayScreenData dpayScreenData, PaymentSession paymentSession, CreditCardDetailView creditCardDetailView, ErrorScreen errorScreen, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentSession = dpayScreenData.paymentSession;
        }
        if ((i & 2) != 0) {
            creditCardDetailView = dpayScreenData.paymentStaticContent;
        }
        if ((i & 4) != 0) {
            errorScreen = dpayScreenData.paymentScreenErrors;
        }
        if ((i & 8) != 0) {
            str = dpayScreenData.exceptionDesc;
        }
        if ((i & 16) != 0) {
            bool = dpayScreenData.haveSettlementMethod;
        }
        Boolean bool2 = bool;
        ErrorScreen errorScreen2 = errorScreen;
        return dpayScreenData.copy(paymentSession, creditCardDetailView, errorScreen2, str, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CreditCardDetailView getPaymentStaticContent() {
        return this.paymentStaticContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ErrorScreen getPaymentScreenErrors() {
        return this.paymentScreenErrors;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExceptionDesc() {
        return this.exceptionDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getHaveSettlementMethod() {
        return this.haveSettlementMethod;
    }

    @NotNull
    public final DpayScreenData copy(@Nullable PaymentSession paymentSession, @Nullable CreditCardDetailView paymentStaticContent, @Nullable ErrorScreen paymentScreenErrors, @Nullable String exceptionDesc, @Nullable Boolean haveSettlementMethod) {
        return new DpayScreenData(paymentSession, paymentStaticContent, paymentScreenErrors, exceptionDesc, haveSettlementMethod);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DpayScreenData)) {
            return false;
        }
        DpayScreenData dpayScreenData = (DpayScreenData) other;
        return Intrinsics.areEqual(this.paymentSession, dpayScreenData.paymentSession) && Intrinsics.areEqual(this.paymentStaticContent, dpayScreenData.paymentStaticContent) && Intrinsics.areEqual(this.paymentScreenErrors, dpayScreenData.paymentScreenErrors) && Intrinsics.areEqual(this.exceptionDesc, dpayScreenData.exceptionDesc) && Intrinsics.areEqual(this.haveSettlementMethod, dpayScreenData.haveSettlementMethod);
    }

    @Nullable
    public final String getExceptionDesc() {
        return this.exceptionDesc;
    }

    @Nullable
    public final Boolean getHaveSettlementMethod() {
        return this.haveSettlementMethod;
    }

    @Nullable
    public final ErrorScreen getPaymentScreenErrors() {
        return this.paymentScreenErrors;
    }

    @Nullable
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    @Nullable
    public final CreditCardDetailView getPaymentStaticContent() {
        return this.paymentStaticContent;
    }

    public int hashCode() {
        PaymentSession paymentSession = this.paymentSession;
        int iHashCode = (paymentSession == null ? 0 : paymentSession.hashCode()) * 31;
        CreditCardDetailView creditCardDetailView = this.paymentStaticContent;
        int iHashCode2 = (iHashCode + (creditCardDetailView == null ? 0 : creditCardDetailView.hashCode())) * 31;
        ErrorScreen errorScreen = this.paymentScreenErrors;
        int iHashCode3 = (iHashCode2 + (errorScreen == null ? 0 : errorScreen.hashCode())) * 31;
        String str = this.exceptionDesc;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.haveSettlementMethod;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DpayScreenData(paymentSession=" + this.paymentSession + ", paymentStaticContent=" + this.paymentStaticContent + ", paymentScreenErrors=" + this.paymentScreenErrors + ", exceptionDesc=" + this.exceptionDesc + ", haveSettlementMethod=" + this.haveSettlementMethod + ")";
    }

    public DpayScreenData(@Nullable PaymentSession paymentSession, @Nullable CreditCardDetailView creditCardDetailView, @Nullable ErrorScreen errorScreen, @Nullable String str, @Nullable Boolean bool) {
        this.paymentSession = paymentSession;
        this.paymentStaticContent = creditCardDetailView;
        this.paymentScreenErrors = errorScreen;
        this.exceptionDesc = str;
        this.haveSettlementMethod = bool;
    }

    public /* synthetic */ DpayScreenData(PaymentSession paymentSession, CreditCardDetailView creditCardDetailView, ErrorScreen errorScreen, String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : paymentSession, (i & 2) != 0 ? null : creditCardDetailView, (i & 4) != 0 ? null : errorScreen, (i & 8) != 0 ? null : str, (i & 16) != 0 ? Boolean.FALSE : bool);
    }
}
