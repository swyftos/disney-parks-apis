package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.opp.dine.common.adapter.OppDividerDA;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderPromotion;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.PaymentCard;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapper;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapperImpl;
import com.disney.wdpro.opp.dine.review.adapter.BaseLabelAndPriceDA;
import com.disney.wdpro.opp.dine.review.util.OppArrivalWindowTimeInfo;
import com.disney.wdpro.opp.dine.service.model.OppOrderWrapper;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.google.common.base.d;
import com.google.common.base.y;
import com.google.common.collect.g2;
import com.google.common.collect.n1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppOrderUtils {
    private static final String ACTION_PREPARE_ORDER = "PrepareOrder_";
    private static final String EXPIRED = "Expired";
    private static final String ORDERED = "Ordered";
    private static final String ORDER_STATE_BEING_PREPARED = "being";
    private static final String ORDER_STATE_PLACED = "placed";
    private static final String PREPARING = "Preparing";
    private static final String READY = "Ready";
    private static final String TRANSACTION_TYPE_CREDIT = "credit";
    private static final String TRANSACTION_TYPE_SALE = "sale";

    public static String analyticsConvertStringToCamelCaseAndAppendSuffix(String str, String str2) {
        if (y.b(str)) {
            return OppStringUtils.EMPTY_STRING;
        }
        String str3 = d.LOWER_UNDERSCORE.to(d.UPPER_CAMEL, str.replaceAll(OppStringUtils.EMPTY_SPACES_REGEX, "_").toLowerCase());
        if (str2 == null) {
            return str3.replaceAll("[^a-zA-Z0-9À-ú]", OppStringUtils.EMPTY_STRING);
        }
        return str3.replaceAll("[^a-zA-Z0-9À-ú]", OppStringUtils.EMPTY_STRING) + str2;
    }

    public static /* synthetic */ void b(List list, List list2, List list3, TotalWithPayments totalWithPayments) {
        PaymentCard paymentCard = totalWithPayments.getPaymentCard();
        if (paymentCard != null) {
            String token = paymentCard.getToken();
            if (!duplicatedPaymentType(token, list)) {
                list2.add(totalWithPayments);
                list3.add(token);
            } else {
                if (list3.contains(totalWithPayments.getPaymentCard().getToken())) {
                    return;
                }
                TotalWithPayments totalWithPaymentsBuildPaymentTypeWithFixedAmount = buildPaymentTypeWithFixedAmount(totalWithPayments, sumPaymentCardsAmount(getPaymentTypeByTransactionType(token, TRANSACTION_TYPE_SALE, list)) - sumPaymentCardsAmount(getPaymentTypeByTransactionType(token, TRANSACTION_TYPE_CREDIT, list)));
                list3.add(token);
                list2.add(totalWithPaymentsBuildPaymentTypeWithFixedAmount);
            }
        }
    }

    public static OrderArrivalWindowModel buildArrivalWindowModel(OppOrderArrivalWindow oppOrderArrivalWindow, OppTimeFormatter oppTimeFormatter) {
        if (oppOrderArrivalWindow == null) {
            return null;
        }
        String startDateTime = oppOrderArrivalWindow.getStartDateTime();
        String endDateTime = oppOrderArrivalWindow.getEndDateTime();
        String serviceDate = OppDineArrivalWindowOrderUtils.formatServiceDate(startDateTime, oppTimeFormatter);
        String serviceDate2 = OppDineArrivalWindowOrderUtils.formatServiceDate(endDateTime, oppTimeFormatter);
        g2<Long> arrivalWindowTimeRange = OppDineArrivalWindowOrderUtils.getArrivalWindowTimeRange(OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(startDateTime, oppTimeFormatter), OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(endDateTime, oppTimeFormatter), oppOrderArrivalWindow.getEarlyGracePeriod(), oppOrderArrivalWindow.getLateGracePeriod());
        if (arrivalWindowTimeRange != null && arrivalWindowTimeRange.e(Long.valueOf(oppTimeFormatter.getDestinationTimeInMillis()))) {
            serviceDate = oppTimeFormatter.getTextNow();
        }
        if (y.b(serviceDate) || y.b(serviceDate2)) {
            return null;
        }
        return new OrderArrivalWindowModel(serviceDate, serviceDate2, OppDineArrivalWindowOrderUtils.calculateArrivalWindowState(new OppArrivalWindowTimeInfo(startDateTime, endDateTime, oppOrderArrivalWindow.getEarlyGracePeriod(), oppOrderArrivalWindow.getLateGracePeriod()), oppTimeFormatter));
    }

    public static OppOrderWrapper buildOppOrderWrapper(OppOrder oppOrder) {
        if (oppOrder == null) {
            return null;
        }
        return new OppOrderWrapper.Builder().setId(oppOrder.getId()).setOrderNumber(getOrderNumber(oppOrder)).setDateCreated(oppOrder.getDateCreated()).setDateUpdated(oppOrder.getDateUpdated()).setMenuStartTime(oppOrder.getMenuStartTime()).setMenuEndTime(oppOrder.getMenuEndTime()).setOrderState(oppOrder.getOrderState()).setOrderVisibleUntil(oppOrder.getOrderVisibleUntil()).setStandName(oppOrder.getStandName()).setStandLocationLandArea(oppOrder.getStandAncestorLocationLandArea()).setStandLocationParkResort(oppOrder.getStandAncestorLocationParkResort()).setProductAnalyticString(OppAnalyticsHelper.getProductString(oppOrder)).setArrivalWindow(oppOrder.getOppOrderArrivalWindow()).setPrimaryStatus(oppOrder.getPrimaryStatus()).setCallToActionText(oppOrder.getCallToActionText()).build();
    }

    private static TotalWithPayments buildPaymentTypeWithFixedAmount(TotalWithPayments totalWithPayments, int i) {
        return new TotalWithPayments(totalWithPayments.getPaymentType(), totalWithPayments.getTaxAmountInCents(), i, copyPaymentCardWithFixedAmount(totalWithPayments.getPaymentCard(), i));
    }

    public static List<BaseLabelAndPriceDA.Model> buildPromotionsModels(OppOrder oppOrder) {
        return (oppOrder == null || com.disney.wdpro.commons.utils.d.a(oppOrder.getPromotions())) ? Collections.EMPTY_LIST : (List) oppOrder.getPromotions().stream().filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.util.p
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Objects.nonNull((OppOrderPromotion) obj);
            }
        }).filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.util.q
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OppOrderUtils.h((OppOrderPromotion) obj);
            }
        }).map(new Function() { // from class: com.disney.wdpro.opp.dine.util.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return OppOrderUtils.d((OppOrderPromotion) obj);
            }
        }).collect(Collectors.toList());
    }

    public static /* synthetic */ boolean c(TotalWithPayments totalWithPayments) {
        return totalWithPayments.getPaymentCard().getTransactionType() != null;
    }

    private static PaymentCard copyPaymentCardWithFixedAmount(PaymentCard paymentCard, int i) {
        return new PaymentCard(paymentCard.getCardType(), paymentCard.getLastFourDigits(), paymentCard.getCardBrandName(), paymentCard.getExpirationDate(), paymentCard.isApplePay(), i, paymentCard.getToken(), paymentCard.getTransactionType());
    }

    public static /* synthetic */ BaseLabelAndPriceDA.Model d(OppOrderPromotion oppOrderPromotion) {
        return new BaseLabelAndPriceDA.Model(oppOrderPromotion.getName(), oppOrderPromotion.getDiscountAmountInCents());
    }

    private static boolean duplicatedPaymentType(final String str, List<TotalWithPayments> list) {
        return !y.b(str) && list.stream().filter(new s()).filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.util.t
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OppOrderUtils.e((TotalWithPayments) obj);
            }
        }).filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.util.u
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return str.equals(((TotalWithPayments) obj).getPaymentCard().getToken());
            }
        }).count() > 1;
    }

    public static /* synthetic */ boolean e(TotalWithPayments totalWithPayments) {
        return totalWithPayments.getPaymentCard() != null;
    }

    public static boolean equalsOrderState(OppOrder oppOrder, int i) {
        return oppOrder != null && oppOrder.getOrderState() == i;
    }

    public static /* synthetic */ boolean g(String str, String str2, TotalWithPayments totalWithPayments) {
        return str.equals(totalWithPayments.getPaymentCard().getTransactionType()) && str2.equals(totalWithPayments.getPaymentCard().getToken());
    }

    public static String getAnalyticsActionPrepareOrder(OppOrder oppOrder) {
        return oppOrder == null ? ACTION_PREPARE_ORDER : analyticsConvertStringToCamelCaseAndAppendSuffix(oppOrder.getCallToActionText(), null);
    }

    public static String getAnalyticsStatusOfOrder(MyOrderRecyclerModel myOrderRecyclerModel) {
        if (myOrderRecyclerModel == null) {
            return null;
        }
        int state = myOrderRecyclerModel.getState();
        String nonAwAnalyticsStatusOfOrder = getNonAwAnalyticsStatusOfOrder(state);
        if (1 == state && myOrderRecyclerModel.hasArrivalWindow()) {
            OrderArrivalWindowModel arrivalWindowModel = myOrderRecyclerModel.getArrivalWindowModel();
            Objects.requireNonNull(arrivalWindowModel);
            if (arrivalWindowModel.isExpired()) {
                return EXPIRED;
            }
        }
        return nonAwAnalyticsStatusOfOrder;
    }

    public static Date getMealPeriodEndDate(OppOrder oppOrder, x xVar) {
        Date menuStartTimeDateObj;
        Date menuEndTimeDateObj;
        SimpleDateFormat shortTwentyFourHoursTimeFormatterForDestination = OppTimeUtils.getShortTwentyFourHoursTimeFormatterForDestination(xVar);
        try {
            menuStartTimeDateObj = shortTwentyFourHoursTimeFormatterForDestination.parse(oppOrder.getMenuStartTime());
            menuEndTimeDateObj = shortTwentyFourHoursTimeFormatterForDestination.parse(oppOrder.getMenuEndTime());
        } catch (Exception unused) {
            oppOrder.getMenuStartTime();
            oppOrder.getMenuEndTime();
            menuStartTimeDateObj = oppOrder.getMenuStartTimeDateObj();
            menuEndTimeDateObj = oppOrder.getMenuEndTimeDateObj();
        }
        Calendar calendarI = xVar.i();
        Calendar calendarI2 = xVar.i();
        Calendar calendarI3 = xVar.i();
        if (menuStartTimeDateObj != null) {
            calendarI3.setTime(menuStartTimeDateObj);
        }
        if (menuEndTimeDateObj != null) {
            calendarI2.setTime(menuEndTimeDateObj);
        }
        calendarI3.set(1, calendarI.get(1));
        calendarI3.set(2, calendarI.get(2));
        calendarI3.set(5, calendarI.get(5));
        calendarI2.set(calendarI.get(1), calendarI.get(2), calendarI.get(5));
        if (calendarI.before(calendarI3)) {
            calendarI3.add(5, -1);
        }
        if (calendarI2.before(calendarI3)) {
            calendarI2.add(5, 1);
        }
        return calendarI2.getTime();
    }

    private static String getNonAwAnalyticsStatusOfOrder(int i) {
        if (i == 1) {
            return ORDERED;
        }
        if (i != 2) {
            return i != 3 ? OppStringUtils.EMPTY_STRING : READY;
        }
        return PREPARING;
    }

    static Text getOrderCardSubtitle(OppOrderWrapper oppOrderWrapper, OrderArrivalWindowModel orderArrivalWindowModel, OppTimeFormatter oppTimeFormatter, ResourceWrapper resourceWrapper) {
        if (oppOrderWrapper == null) {
            return null;
        }
        if (orderArrivalWindowModel == null) {
            if (y.b(oppOrderWrapper.getMenuEndTime())) {
                return null;
            }
            return resourceWrapper.getOrderCardSubtitleText((String) null, x.g(oppOrderWrapper.getMenuEndTime(), oppTimeFormatter.getShortTwentyFourHoursTimeFormatterForDestination(), oppTimeFormatter.getShortTimeFormatterBasedOnSystemSettingsDestination()));
        }
        if (oppOrderWrapper.getOrderState() == 1) {
            return orderArrivalWindowModel.isExpired() ? resourceWrapper.getArrivalWindowExpiredText() : resourceWrapper.getOrderCardSubtitleText(orderArrivalWindowModel.getStartTime(), orderArrivalWindowModel.getEndTime());
        }
        if (oppOrderWrapper.getOrderState() == 2) {
            return resourceWrapper.getOrderCardSubtitleText(orderArrivalWindowModel.getStartTime(), orderArrivalWindowModel.getEndTime());
        }
        String primaryStatus = oppOrderWrapper.getPrimaryStatus();
        if (primaryStatus == null) {
            return null;
        }
        return new Text(primaryStatus, primaryStatus, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null);
    }

    public static int getOrderGroupType(int i) {
        return (i == 1 || i == 2 || i == 3) ? 0 : 1;
    }

    public static String getOrderNumber(OppOrder oppOrder) {
        OppOrder.SubmissionResult submissionResult = oppOrder.getSubmissionResult();
        return submissionResult == null ? OppStringUtils.EMPTY_STRING : submissionResult.getOrderNumber();
    }

    public static List<Integer> getOrderStatesFromString(String str) {
        if (y.b(str)) {
            return n1.i();
        }
        ArrayList arrayListI = n1.i();
        if (str.contains(ORDER_STATE_PLACED)) {
            arrayListI.add(1);
        }
        if (str.contains(ORDER_STATE_BEING_PREPARED)) {
            arrayListI.add(2);
        }
        return arrayListI;
    }

    private static List<TotalWithPayments> getPaymentTypeByTransactionType(final String str, final String str2, List<TotalWithPayments> list) {
        return y.b(str2) ? new ArrayList() : (List) list.stream().filter(new s()).filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.util.v
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OppOrderUtils.i((TotalWithPayments) obj);
            }
        }).filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.util.w
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OppOrderUtils.c((TotalWithPayments) obj);
            }
        }).filter(new Predicate() { // from class: com.disney.wdpro.opp.dine.util.m
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OppOrderUtils.g(str2, str, (TotalWithPayments) obj);
            }
        }).collect(Collectors.toList());
    }

    public static b getPromotionsSeparator(OppOrder oppOrder) {
        return oppOrder.getOrderState() == 3 ? OppDividerDA.ORDER_DETAIL_RFP : OppDividerDA.ORDER_DETAIL;
    }

    public static /* synthetic */ boolean h(OppOrderPromotion oppOrderPromotion) {
        return oppOrderPromotion.getDiscountAmountInCents() != 0;
    }

    public static List<TotalWithPayments> handlePaymentsWithRefund(final List<TotalWithPayments> list) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        if (com.disney.wdpro.commons.utils.d.a(list)) {
            return list;
        }
        list.forEach(new Consumer() { // from class: com.disney.wdpro.opp.dine.util.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                OppOrderUtils.b(list, arrayList, arrayList2, (TotalWithPayments) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ boolean i(TotalWithPayments totalWithPayments) {
        return totalWithPayments.getPaymentCard() != null;
    }

    public static boolean isArrivalWindowDataInvalid(OppOrderArrivalWindow oppOrderArrivalWindow, OppTimeFormatter oppTimeFormatter) {
        return OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(oppOrderArrivalWindow.getStartDateTime(), oppTimeFormatter) == null || OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(oppOrderArrivalWindow.getEndDateTime(), oppTimeFormatter) == null;
    }

    private static boolean isArrivalWindowInvalid(OppOrderArrivalWindow oppOrderArrivalWindow, OppTimeFormatter oppTimeFormatter) {
        return oppOrderArrivalWindow == null || isArrivalWindowDataInvalid(oppOrderArrivalWindow, oppTimeFormatter);
    }

    public static boolean isOrderInFinalizedState(int i) {
        switch (i) {
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return true;
            case MenuErrorRecyclerModel.MenuErrorType.MENU_GATING /* 5 */:
            default:
                return false;
        }
    }

    public static boolean isOrderNeedsToBeDisplayed(OppOrder oppOrder) {
        return (oppOrder.getOrderVisibleUntil().before(Calendar.getInstance().getTime()) || oppOrder.getOrderState() == -1) ? false : true;
    }

    public static g mapToRecyclerModel(Context context, OppOrderWrapper oppOrderWrapper, OppTimeFormatter oppTimeFormatter) {
        if (oppOrderWrapper == null || oppTimeFormatter == null) {
            return null;
        }
        OppOrder oppOrderBuild = new OppOrder.Builder().setId(oppOrderWrapper.getId()).setCallToActionText(oppOrderWrapper.getCallToActionText()).build();
        OrderArrivalWindowModel orderArrivalWindowModelBuildArrivalWindowModel = buildArrivalWindowModel(oppOrderWrapper.getArrivalWindow(), oppTimeFormatter);
        ResourceWrapperImpl resourceWrapperImpl = new ResourceWrapperImpl(context);
        return new MyOrderRecyclerModel.Builder().setOppOrder(oppOrderBuild).setName(oppOrderWrapper.getStandName()).setLocationLandArea(oppOrderWrapper.getStandLocationLandArea()).setLocationParkResort(oppOrderWrapper.getStandLocationParkResort()).setStatus(oppOrderWrapper.getOrderState(), OppStringUtils.EMPTY_STRING, resourceWrapperImpl.getOrderCardPlacedStatusText()).setDate(oppOrderWrapper.getDateCreated()).setProductAnalyticsString(oppOrderWrapper.getProductAnalyticsString()).setArrivalWindowTimeBrickModel(orderArrivalWindowModelBuildArrivalWindowModel).setCardSubtitle(getOrderCardSubtitle(oppOrderWrapper, orderArrivalWindowModelBuildArrivalWindowModel, oppTimeFormatter, resourceWrapperImpl)).setFromDashboard(true).build();
    }

    public static boolean shouldShowExpandedOrderSummary(int i) {
        return (i == 1 || i == 2 || i == 3) ? false : true;
    }

    private static int sumPaymentCardsAmount(List<TotalWithPayments> list) {
        return ((List) list.stream().map(new Function() { // from class: com.disney.wdpro.opp.dine.util.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((TotalWithPayments) obj).getPaymentCard().getAmountInCents());
            }
        }).collect(Collectors.toList())).stream().mapToInt(new ToIntFunction() { // from class: com.disney.wdpro.opp.dine.util.o
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((Integer) obj).intValue();
            }
        }).sum();
    }
}
