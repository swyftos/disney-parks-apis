package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/PaymentMsg;", "Ljava/io/Serializable;", "alertMsg", "", "countDownMsg", "oneTimePayment", "installments", "confirmAndPay", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlertMsg", "()Ljava/lang/String;", "getCountDownMsg", "getOneTimePayment", "getInstallments", "getConfirmAndPay", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PaymentMsg implements Serializable {
    private final String alertMsg;
    private final String confirmAndPay;
    private final String countDownMsg;
    private final String installments;
    private final String oneTimePayment;

    public PaymentMsg(String str, String str2, String str3, String str4, String str5) {
        this.alertMsg = str;
        this.countDownMsg = str2;
        this.oneTimePayment = str3;
        this.installments = str4;
        this.confirmAndPay = str5;
    }

    public static /* synthetic */ PaymentMsg copy$default(PaymentMsg paymentMsg, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentMsg.alertMsg;
        }
        if ((i & 2) != 0) {
            str2 = paymentMsg.countDownMsg;
        }
        if ((i & 4) != 0) {
            str3 = paymentMsg.oneTimePayment;
        }
        if ((i & 8) != 0) {
            str4 = paymentMsg.installments;
        }
        if ((i & 16) != 0) {
            str5 = paymentMsg.confirmAndPay;
        }
        String str6 = str5;
        String str7 = str3;
        return paymentMsg.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlertMsg() {
        return this.alertMsg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountDownMsg() {
        return this.countDownMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOneTimePayment() {
        return this.oneTimePayment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInstallments() {
        return this.installments;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConfirmAndPay() {
        return this.confirmAndPay;
    }

    public final PaymentMsg copy(String alertMsg, String countDownMsg, String oneTimePayment, String installments, String confirmAndPay) {
        return new PaymentMsg(alertMsg, countDownMsg, oneTimePayment, installments, confirmAndPay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMsg)) {
            return false;
        }
        PaymentMsg paymentMsg = (PaymentMsg) other;
        return Intrinsics.areEqual(this.alertMsg, paymentMsg.alertMsg) && Intrinsics.areEqual(this.countDownMsg, paymentMsg.countDownMsg) && Intrinsics.areEqual(this.oneTimePayment, paymentMsg.oneTimePayment) && Intrinsics.areEqual(this.installments, paymentMsg.installments) && Intrinsics.areEqual(this.confirmAndPay, paymentMsg.confirmAndPay);
    }

    public final String getAlertMsg() {
        return this.alertMsg;
    }

    public final String getConfirmAndPay() {
        return this.confirmAndPay;
    }

    public final String getCountDownMsg() {
        return this.countDownMsg;
    }

    public final String getInstallments() {
        return this.installments;
    }

    public final String getOneTimePayment() {
        return this.oneTimePayment;
    }

    public int hashCode() {
        String str = this.alertMsg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.countDownMsg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.oneTimePayment;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.installments;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.confirmAndPay;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "PaymentMsg(alertMsg=" + this.alertMsg + ", countDownMsg=" + this.countDownMsg + ", oneTimePayment=" + this.oneTimePayment + ", installments=" + this.installments + ", confirmAndPay=" + this.confirmAndPay + ")";
    }
}
