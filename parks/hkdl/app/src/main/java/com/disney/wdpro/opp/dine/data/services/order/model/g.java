package com.disney.wdpro.opp.dine.data.services.order.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements Serializable {
    private static final long serialVersionUID = 1;
    private String callToActionText;
    private final Date dateCreated;
    private final Date dateUpdated;
    private int discountAmountIntCents;
    private final List<Object> entitlementCostList;
    private final String facilityId;
    private final String id;
    private final boolean isOrderCancellable;
    private final boolean isOrderModifiable;
    private String mealPeriodType;
    private final String menuEndTime;
    private final Date menuEndTimeDateObj;
    private final String menuStartTime;
    private final Date menuStartTimeDateObj;
    private final h oppOrderArrivalWindow;
    private final ArrayList<Object> orderProductList;
    private final int orderState;
    private final Date orderVisibleUntil;
    private String packagingOption;
    private List<dy.d> paymentsList;
    private final String primaryStatus;
    private final List<Object> promotions;
    private final String secondaryStatus;
    private final String serviceTypeDisplayName;
    private final String serviceTypeName;
    private List<Object> specialEventHourList;
    private final String standAncestorLocationLandArea;
    private final String standAncestorLocationParkResort;
    private final String standName;
    private final boolean submittable;
    private final int taxAmount;
    private boolean taxInclusive;
    private final int totalChargedToCreditCard;
    private final int totalPrice;
    private final String userId;
    private String windowName;

    public static class a implements Serializable {
        private static final long serialVersionUID = 1;
    }

    public String a() {
        return this.callToActionText;
    }

    public h b() {
        return this.oppOrderArrivalWindow;
    }

    public int c() {
        return this.orderState;
    }

    public String d() {
        return this.secondaryStatus;
    }

    public a e() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OppOrder{");
        sb.append("id='");
        sb.append(this.id);
        sb.append('\'');
        sb.append(", userId='");
        sb.append(this.userId);
        sb.append('\'');
        sb.append(", dateCreated=");
        sb.append(this.dateCreated);
        sb.append(", dateUpdated=");
        sb.append(this.dateUpdated);
        sb.append(", facilityId='");
        sb.append(this.facilityId);
        sb.append('\'');
        sb.append(", standName='");
        sb.append(this.standName);
        sb.append('\'');
        sb.append(", standAncestorLocationParkResort='");
        sb.append(this.standAncestorLocationParkResort);
        sb.append('\'');
        sb.append(", standAncestorLocationLandArea='");
        sb.append(this.standAncestorLocationLandArea);
        sb.append('\'');
        sb.append(", menuStartTime='");
        sb.append(this.menuStartTime);
        sb.append('\'');
        sb.append(", menuEndTime='");
        sb.append(this.menuEndTime);
        sb.append('\'');
        sb.append(", menuStartTimeDateObj=");
        sb.append(this.menuStartTimeDateObj);
        sb.append(", menuEndTimeDateObj=");
        sb.append(this.menuEndTimeDateObj);
        sb.append(", totalPrice=");
        sb.append(this.totalPrice);
        sb.append(", taxAmount=");
        sb.append(this.taxAmount);
        sb.append(", totalChargedToCreditCard=");
        sb.append(this.totalChargedToCreditCard);
        sb.append(", orderState=");
        sb.append(this.orderState);
        sb.append(", primaryStatus='");
        sb.append(this.primaryStatus);
        sb.append('\'');
        sb.append(", secondaryStatus='");
        sb.append(this.secondaryStatus);
        sb.append('\'');
        sb.append(", submissionResult=");
        sb.append((Object) null);
        sb.append(", orderProductList=");
        sb.append(this.orderProductList);
        if (this.orderProductList != null) {
            sb.append(", products quantity=");
            sb.append(this.orderProductList.size());
        }
        sb.append(", orderVisibleUntil=");
        sb.append(this.orderVisibleUntil);
        sb.append(", isOrderCancellable=");
        sb.append(this.isOrderCancellable);
        sb.append(", isOrderModifiable=");
        sb.append(this.isOrderModifiable);
        sb.append(", submittable=");
        sb.append(this.submittable);
        sb.append(", serviceTypeName='");
        sb.append(this.serviceTypeName);
        sb.append('\'');
        sb.append(", serviceTypeDisplayName='");
        sb.append(this.serviceTypeDisplayName);
        sb.append('\'');
        sb.append(", entitlementCostList=");
        sb.append(this.entitlementCostList);
        sb.append(", oppOrderArrivalWindow=");
        sb.append(this.oppOrderArrivalWindow);
        sb.append(", promotions=");
        sb.append(this.promotions);
        sb.append(", discountAmountIntCents=");
        sb.append(this.discountAmountIntCents);
        sb.append(", specialEventHourList=");
        sb.append(this.specialEventHourList);
        sb.append(", callToActionText='");
        sb.append(this.callToActionText);
        sb.append('\'');
        sb.append(", packagingOption='");
        sb.append(this.packagingOption);
        sb.append('\'');
        sb.append(", paymentsList=");
        sb.append(this.paymentsList);
        sb.append(", mealPeriodType='");
        sb.append(this.mealPeriodType);
        sb.append('\'');
        sb.append(", taxInclusive=");
        sb.append(this.taxInclusive);
        sb.append('\'');
        sb.append(", windowName=");
        sb.append(this.windowName);
        sb.append('}');
        return sb.toString();
    }
}
