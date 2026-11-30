package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\t\"\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/WebPaymentMessage;", "Ljava/io/Serializable;", WebPaymentActivity.INTENT_KEY_ORDER_ID, C4Constants.LogDomain.DEFAULT, "orderCode", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getOrderCode", "getStatus", "setStatus", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class WebPaymentMessage implements Serializable {
    public static final int $stable = 8;
    private final String orderCode;
    private final String orderId;
    private String status;

    public WebPaymentMessage(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(str2, "orderCode");
        Intrinsics.checkNotNullParameter(str3, "status");
        this.orderId = str;
        this.orderCode = str2;
        this.status = str3;
    }

    public static /* synthetic */ WebPaymentMessage copy$default(WebPaymentMessage webPaymentMessage, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webPaymentMessage.orderId;
        }
        if ((i & 2) != 0) {
            str2 = webPaymentMessage.orderCode;
        }
        if ((i & 4) != 0) {
            str3 = webPaymentMessage.status;
        }
        return webPaymentMessage.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderCode() {
        return this.orderCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final WebPaymentMessage copy(String orderId, String orderCode, String status) {
        Intrinsics.checkNotNullParameter(orderId, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(orderCode, "orderCode");
        Intrinsics.checkNotNullParameter(status, "status");
        return new WebPaymentMessage(orderId, orderCode, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebPaymentMessage)) {
            return false;
        }
        WebPaymentMessage webPaymentMessage = (WebPaymentMessage) other;
        return Intrinsics.areEqual(this.orderId, webPaymentMessage.orderId) && Intrinsics.areEqual(this.orderCode, webPaymentMessage.orderCode) && Intrinsics.areEqual(this.status, webPaymentMessage.status);
    }

    public final String getOrderCode() {
        return this.orderCode;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((this.orderId.hashCode() * 31) + this.orderCode.hashCode()) * 31) + this.status.hashCode();
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public String toString() {
        return "WebPaymentMessage(orderId=" + this.orderId + ", orderCode=" + this.orderCode + ", status=" + this.status + ")";
    }
}
