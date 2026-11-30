package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.opp.dine.data.services.order.model.i, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b(\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b\f\u0010-R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b1\u0010\u0017R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b2\u0010-R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b3\u0010\u0017R\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b4\u0010-R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b5\u0010\u0017¨\u00066"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/i;", "", "", "swid", "Lcom/disney/wdpro/opp/dine/data/services/order/model/a;", "cart", "Ley/c;", "orderTotalRequestPromo", "appSessionId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/e;", "guestMetadata", "", "isDiningPlanOnly", "", "paymentTypesList", "productType", "paymentMethodsCoverFullBalance", "offerId", "emailVerified", "lastModified", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/a;Ley/c;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/e;ZLjava/util/List;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSwid", "setSwid", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/a;", "getCart", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/a;", "Ley/c;", "getOrderTotalRequestPromo", "()Ley/c;", "getAppSessionId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/e;", "getGuestMetadata", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/e;", "Z", "()Z", "Ljava/util/List;", "getPaymentTypesList", "()Ljava/util/List;", "getProductType", "getPaymentMethodsCoverFullBalance", "getOfferId", "getEmailVerified", "getLastModified", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderTotalRequestWrapper implements Serializable {
    private final String appSessionId;
    private final a cart;
    private final boolean emailVerified;
    private final e guestMetadata;
    private final boolean isDiningPlanOnly;
    private final String lastModified;
    private final String offerId;
    private final ey.c orderTotalRequestPromo;
    private final boolean paymentMethodsCoverFullBalance;
    private final List<String> paymentTypesList;
    private final String productType;
    private String swid;

    public OrderTotalRequestWrapper(String str, a aVar, ey.c cVar, String str2, e eVar, boolean z, List<String> list, String str3, boolean z2, String str4, boolean z3, String str5) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(str3, "productType");
        Intrinsics.checkNotNullParameter(str4, "offerId");
        Intrinsics.checkNotNullParameter(str5, "lastModified");
        this.swid = str;
        this.cart = aVar;
        this.orderTotalRequestPromo = cVar;
        this.appSessionId = str2;
        this.guestMetadata = eVar;
        this.isDiningPlanOnly = z;
        this.paymentTypesList = list;
        this.productType = str3;
        this.paymentMethodsCoverFullBalance = z2;
        this.offerId = str4;
        this.emailVerified = z3;
        this.lastModified = str5;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderTotalRequestWrapper)) {
            return false;
        }
        OrderTotalRequestWrapper orderTotalRequestWrapper = (OrderTotalRequestWrapper) other;
        return Intrinsics.areEqual(this.swid, orderTotalRequestWrapper.swid) && Intrinsics.areEqual(this.cart, orderTotalRequestWrapper.cart) && Intrinsics.areEqual(this.orderTotalRequestPromo, orderTotalRequestWrapper.orderTotalRequestPromo) && Intrinsics.areEqual(this.appSessionId, orderTotalRequestWrapper.appSessionId) && Intrinsics.areEqual(this.guestMetadata, orderTotalRequestWrapper.guestMetadata) && this.isDiningPlanOnly == orderTotalRequestWrapper.isDiningPlanOnly && Intrinsics.areEqual(this.paymentTypesList, orderTotalRequestWrapper.paymentTypesList) && Intrinsics.areEqual(this.productType, orderTotalRequestWrapper.productType) && this.paymentMethodsCoverFullBalance == orderTotalRequestWrapper.paymentMethodsCoverFullBalance && Intrinsics.areEqual(this.offerId, orderTotalRequestWrapper.offerId) && this.emailVerified == orderTotalRequestWrapper.emailVerified && Intrinsics.areEqual(this.lastModified, orderTotalRequestWrapper.lastModified);
    }

    public int hashCode() {
        int iHashCode = this.swid.hashCode() * 31;
        a aVar = this.cart;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        ey.c cVar = this.orderTotalRequestPromo;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        String str = this.appSessionId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        e eVar = this.guestMetadata;
        int iHashCode5 = (((iHashCode4 + (eVar == null ? 0 : eVar.hashCode())) * 31) + Boolean.hashCode(this.isDiningPlanOnly)) * 31;
        List<String> list = this.paymentTypesList;
        return ((((((((((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + this.productType.hashCode()) * 31) + Boolean.hashCode(this.paymentMethodsCoverFullBalance)) * 31) + this.offerId.hashCode()) * 31) + Boolean.hashCode(this.emailVerified)) * 31) + this.lastModified.hashCode();
    }

    public String toString() {
        return "OrderTotalRequestWrapper(swid=" + this.swid + ", cart=" + this.cart + ", orderTotalRequestPromo=" + this.orderTotalRequestPromo + ", appSessionId=" + this.appSessionId + ", guestMetadata=" + this.guestMetadata + ", isDiningPlanOnly=" + this.isDiningPlanOnly + ", paymentTypesList=" + this.paymentTypesList + ", productType=" + this.productType + ", paymentMethodsCoverFullBalance=" + this.paymentMethodsCoverFullBalance + ", offerId=" + this.offerId + ", emailVerified=" + this.emailVerified + ", lastModified=" + this.lastModified + ")";
    }
}
