package com.disney.wdpro.opp.dine.mvvm.router.data.api.entity;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001c\u0012\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u0019\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010'\u001a\u0004\u0018\u00010(\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b*\u0010+J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010V\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010W\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010g\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0019HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010i\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010EJ\u0010\u0010j\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010HJ\u0010\u0010k\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010EJ\u0010\u0010l\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010EJ\u0013\u0010m\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u0019HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010$HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010p\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010q\u001a\u0004\u0018\u00010(HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0092\u0003\u0010s\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001c2\u0012\b\u0002\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u00192\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010tJ\u0013\u0010u\u001a\u00020\u00062\b\u0010v\u001a\u0004\u0018\u00010wHÖ\u0003J\t\u0010x\u001a\u00020yHÖ\u0001J\t\u0010z\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00100\u001a\u0004\b\u0005\u0010/R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00100\u001a\u0004\b\u0007\u0010/R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010-R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010-R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010-R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00100\u001a\u0004\b8\u0010/R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010-R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010-R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010-R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010-R\u001b\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010F\u001a\u0004\bD\u0010ER\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\n\n\u0002\u0010I\u001a\u0004\bG\u0010HR\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010F\u001a\u0004\bJ\u0010ER\u0015\u0010 \u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010F\u001a\u0004\bK\u0010ER\u001b\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bL\u0010BR\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010-R\u0015\u0010&\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00100\u001a\u0004\bP\u0010/R\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010-¨\u0006{"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/Order;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "ctaText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_ID, "isModifiable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isOrderCancellable", "dateCreated", "dateUpdated", "email", "orderType", "orderVisibleUntil", "packagingCopy", "packagingDisplayName", "packagingEnabled", "productType", "serviceType", "serviceTypeDisplayName", "facility", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/Facility;", WasabiAnalyticsHelper.KEY_ORDER_STATE, "orderStateDescription", "orderStateDisplayName", "orderStateImage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "orderStateInstructions", "subtotal", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "taxAmount", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "tip", "totalPrice", "totalsWithPayments", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/TotalsWithPayment;", "arrivalWindow", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/ArrivalWindow;", "userName", "taxInclusive", "orderSubmissionResult", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/OrderSubmissionResult;", "fulfillmentDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/Facility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/ArrivalWindow;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/OrderSubmissionResult;Ljava/lang/String;)V", "getCtaText", "()Ljava/lang/String;", "getOrderId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDateCreated", "getDateUpdated", "getEmail", "getOrderType", "getOrderVisibleUntil", "getPackagingCopy", "getPackagingDisplayName", "getPackagingEnabled", "getProductType", "getServiceType", "getServiceTypeDisplayName", "getFacility", "()Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/Facility;", "getOrderState", "getOrderStateDescription", "getOrderStateDisplayName", "getOrderStateImage", "()Ljava/util/List;", "getOrderStateInstructions", "getSubtotal", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTaxAmount", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTip", "getTotalPrice", "getTotalsWithPayments", "getArrivalWindow", "()Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/ArrivalWindow;", "getUserName", "getTaxInclusive", "getOrderSubmissionResult", "()Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/OrderSubmissionResult;", "getFulfillmentDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/Facility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/ArrivalWindow;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/OrderSubmissionResult;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/Order;", "equals", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Order implements OppSerializable {
    public static final int $stable = 8;

    @Nullable
    private final ArrivalWindow arrivalWindow;

    @Nullable
    private final String ctaText;

    @Nullable
    private final String dateCreated;

    @Nullable
    private final String dateUpdated;

    @Nullable
    private final String email;

    @Nullable
    private final Facility facility;

    @Nullable
    private final String fulfillmentDate;

    @Nullable
    private final Boolean isModifiable;

    @Nullable
    private final Boolean isOrderCancellable;

    @Nullable
    private final String orderId;

    @Nullable
    private final String orderState;

    @Nullable
    private final String orderStateDescription;

    @Nullable
    private final String orderStateDisplayName;

    @Nullable
    private final List<String> orderStateImage;

    @Nullable
    private final String orderStateInstructions;

    @Nullable
    private final OrderSubmissionResult orderSubmissionResult;

    @Nullable
    private final String orderType;

    @Nullable
    private final String orderVisibleUntil;

    @Nullable
    private final String packagingCopy;

    @Nullable
    private final String packagingDisplayName;

    @Nullable
    private final Boolean packagingEnabled;

    @Nullable
    private final String productType;

    @Nullable
    private final String serviceType;

    @Nullable
    private final String serviceTypeDisplayName;

    @Nullable
    private final Double subtotal;

    @Nullable
    private final Long taxAmount;

    @Nullable
    private final Boolean taxInclusive;

    @Nullable
    private final Double tip;

    @Nullable
    private final Double totalPrice;

    @Nullable
    private final List<TotalsWithPayment> totalsWithPayments;

    @Nullable
    private final String userName;

    public Order(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Boolean bool3, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Facility facility, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable List<String> list, @Nullable String str16, @Nullable Double d, @Nullable Long l, @Nullable Double d2, @Nullable Double d3, @Nullable List<TotalsWithPayment> list2, @Nullable ArrivalWindow arrivalWindow, @Nullable String str17, @Nullable Boolean bool4, @Nullable OrderSubmissionResult orderSubmissionResult, @Nullable String str18) {
        this.ctaText = str;
        this.orderId = str2;
        this.isModifiable = bool;
        this.isOrderCancellable = bool2;
        this.dateCreated = str3;
        this.dateUpdated = str4;
        this.email = str5;
        this.orderType = str6;
        this.orderVisibleUntil = str7;
        this.packagingCopy = str8;
        this.packagingDisplayName = str9;
        this.packagingEnabled = bool3;
        this.productType = str10;
        this.serviceType = str11;
        this.serviceTypeDisplayName = str12;
        this.facility = facility;
        this.orderState = str13;
        this.orderStateDescription = str14;
        this.orderStateDisplayName = str15;
        this.orderStateImage = list;
        this.orderStateInstructions = str16;
        this.subtotal = d;
        this.taxAmount = l;
        this.tip = d2;
        this.totalPrice = d3;
        this.totalsWithPayments = list2;
        this.arrivalWindow = arrivalWindow;
        this.userName = str17;
        this.taxInclusive = bool4;
        this.orderSubmissionResult = orderSubmissionResult;
        this.fulfillmentDate = str18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Order copy$default(Order order, String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool3, String str10, String str11, String str12, Facility facility, String str13, String str14, String str15, List list, String str16, Double d, Long l, Double d2, Double d3, List list2, ArrivalWindow arrivalWindow, String str17, Boolean bool4, OrderSubmissionResult orderSubmissionResult, String str18, int i, Object obj) {
        String str19;
        OrderSubmissionResult orderSubmissionResult2;
        String str20 = (i & 1) != 0 ? order.ctaText : str;
        String str21 = (i & 2) != 0 ? order.orderId : str2;
        Boolean bool5 = (i & 4) != 0 ? order.isModifiable : bool;
        Boolean bool6 = (i & 8) != 0 ? order.isOrderCancellable : bool2;
        String str22 = (i & 16) != 0 ? order.dateCreated : str3;
        String str23 = (i & 32) != 0 ? order.dateUpdated : str4;
        String str24 = (i & 64) != 0 ? order.email : str5;
        String str25 = (i & 128) != 0 ? order.orderType : str6;
        String str26 = (i & 256) != 0 ? order.orderVisibleUntil : str7;
        String str27 = (i & 512) != 0 ? order.packagingCopy : str8;
        String str28 = (i & 1024) != 0 ? order.packagingDisplayName : str9;
        Boolean bool7 = (i & 2048) != 0 ? order.packagingEnabled : bool3;
        String str29 = (i & 4096) != 0 ? order.productType : str10;
        String str30 = (i & 8192) != 0 ? order.serviceType : str11;
        String str31 = str20;
        String str32 = (i & 16384) != 0 ? order.serviceTypeDisplayName : str12;
        Facility facility2 = (i & 32768) != 0 ? order.facility : facility;
        String str33 = (i & 65536) != 0 ? order.orderState : str13;
        String str34 = (i & 131072) != 0 ? order.orderStateDescription : str14;
        String str35 = (i & 262144) != 0 ? order.orderStateDisplayName : str15;
        List list3 = (i & 524288) != 0 ? order.orderStateImage : list;
        String str36 = (i & 1048576) != 0 ? order.orderStateInstructions : str16;
        Double d4 = (i & 2097152) != 0 ? order.subtotal : d;
        Long l2 = (i & 4194304) != 0 ? order.taxAmount : l;
        Double d5 = (i & 8388608) != 0 ? order.tip : d2;
        Double d6 = (i & 16777216) != 0 ? order.totalPrice : d3;
        List list4 = (i & 33554432) != 0 ? order.totalsWithPayments : list2;
        ArrivalWindow arrivalWindow2 = (i & 67108864) != 0 ? order.arrivalWindow : arrivalWindow;
        String str37 = (i & 134217728) != 0 ? order.userName : str17;
        Boolean bool8 = (i & 268435456) != 0 ? order.taxInclusive : bool4;
        OrderSubmissionResult orderSubmissionResult3 = (i & 536870912) != 0 ? order.orderSubmissionResult : orderSubmissionResult;
        if ((i & 1073741824) != 0) {
            orderSubmissionResult2 = orderSubmissionResult3;
            str19 = order.fulfillmentDate;
        } else {
            str19 = str18;
            orderSubmissionResult2 = orderSubmissionResult3;
        }
        return order.copy(str31, str21, bool5, bool6, str22, str23, str24, str25, str26, str27, str28, bool7, str29, str30, str32, facility2, str33, str34, str35, list3, str36, d4, l2, d5, d6, list4, arrivalWindow2, str37, bool8, orderSubmissionResult2, str19);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPackagingCopy() {
        return this.packagingCopy;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPackagingDisplayName() {
        return this.packagingDisplayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getPackagingEnabled() {
        return this.packagingEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getServiceType() {
        return this.serviceType;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getServiceTypeDisplayName() {
        return this.serviceTypeDisplayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Facility getFacility() {
        return this.facility;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOrderState() {
        return this.orderState;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getOrderStateDescription() {
        return this.orderStateDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getOrderStateDisplayName() {
        return this.orderStateDisplayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final List<String> component20() {
        return this.orderStateImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getOrderStateInstructions() {
        return this.orderStateInstructions;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Double getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Long getTaxAmount() {
        return this.taxAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Double getTip() {
        return this.tip;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    public final List<TotalsWithPayment> component26() {
        return this.totalsWithPayments;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final ArrivalWindow getArrivalWindow() {
        return this.arrivalWindow;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getTaxInclusive() {
        return this.taxInclusive;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsModifiable() {
        return this.isModifiable;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final OrderSubmissionResult getOrderSubmissionResult() {
        return this.orderSubmissionResult;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getFulfillmentDate() {
        return this.fulfillmentDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsOrderCancellable() {
        return this.isOrderCancellable;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDateCreated() {
        return this.dateCreated;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDateUpdated() {
        return this.dateUpdated;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOrderVisibleUntil() {
        return this.orderVisibleUntil;
    }

    @NotNull
    public final Order copy(@Nullable String ctaText, @Nullable String orderId, @Nullable Boolean isModifiable, @Nullable Boolean isOrderCancellable, @Nullable String dateCreated, @Nullable String dateUpdated, @Nullable String email, @Nullable String orderType, @Nullable String orderVisibleUntil, @Nullable String packagingCopy, @Nullable String packagingDisplayName, @Nullable Boolean packagingEnabled, @Nullable String productType, @Nullable String serviceType, @Nullable String serviceTypeDisplayName, @Nullable Facility facility, @Nullable String orderState, @Nullable String orderStateDescription, @Nullable String orderStateDisplayName, @Nullable List<String> orderStateImage, @Nullable String orderStateInstructions, @Nullable Double subtotal, @Nullable Long taxAmount, @Nullable Double tip, @Nullable Double totalPrice, @Nullable List<TotalsWithPayment> totalsWithPayments, @Nullable ArrivalWindow arrivalWindow, @Nullable String userName, @Nullable Boolean taxInclusive, @Nullable OrderSubmissionResult orderSubmissionResult, @Nullable String fulfillmentDate) {
        return new Order(ctaText, orderId, isModifiable, isOrderCancellable, dateCreated, dateUpdated, email, orderType, orderVisibleUntil, packagingCopy, packagingDisplayName, packagingEnabled, productType, serviceType, serviceTypeDisplayName, facility, orderState, orderStateDescription, orderStateDisplayName, orderStateImage, orderStateInstructions, subtotal, taxAmount, tip, totalPrice, totalsWithPayments, arrivalWindow, userName, taxInclusive, orderSubmissionResult, fulfillmentDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Order)) {
            return false;
        }
        Order order = (Order) other;
        return Intrinsics.areEqual(this.ctaText, order.ctaText) && Intrinsics.areEqual(this.orderId, order.orderId) && Intrinsics.areEqual(this.isModifiable, order.isModifiable) && Intrinsics.areEqual(this.isOrderCancellable, order.isOrderCancellable) && Intrinsics.areEqual(this.dateCreated, order.dateCreated) && Intrinsics.areEqual(this.dateUpdated, order.dateUpdated) && Intrinsics.areEqual(this.email, order.email) && Intrinsics.areEqual(this.orderType, order.orderType) && Intrinsics.areEqual(this.orderVisibleUntil, order.orderVisibleUntil) && Intrinsics.areEqual(this.packagingCopy, order.packagingCopy) && Intrinsics.areEqual(this.packagingDisplayName, order.packagingDisplayName) && Intrinsics.areEqual(this.packagingEnabled, order.packagingEnabled) && Intrinsics.areEqual(this.productType, order.productType) && Intrinsics.areEqual(this.serviceType, order.serviceType) && Intrinsics.areEqual(this.serviceTypeDisplayName, order.serviceTypeDisplayName) && Intrinsics.areEqual(this.facility, order.facility) && Intrinsics.areEqual(this.orderState, order.orderState) && Intrinsics.areEqual(this.orderStateDescription, order.orderStateDescription) && Intrinsics.areEqual(this.orderStateDisplayName, order.orderStateDisplayName) && Intrinsics.areEqual(this.orderStateImage, order.orderStateImage) && Intrinsics.areEqual(this.orderStateInstructions, order.orderStateInstructions) && Intrinsics.areEqual(this.subtotal, order.subtotal) && Intrinsics.areEqual(this.taxAmount, order.taxAmount) && Intrinsics.areEqual(this.tip, order.tip) && Intrinsics.areEqual(this.totalPrice, order.totalPrice) && Intrinsics.areEqual(this.totalsWithPayments, order.totalsWithPayments) && Intrinsics.areEqual(this.arrivalWindow, order.arrivalWindow) && Intrinsics.areEqual(this.userName, order.userName) && Intrinsics.areEqual(this.taxInclusive, order.taxInclusive) && Intrinsics.areEqual(this.orderSubmissionResult, order.orderSubmissionResult) && Intrinsics.areEqual(this.fulfillmentDate, order.fulfillmentDate);
    }

    @Nullable
    public final ArrivalWindow getArrivalWindow() {
        return this.arrivalWindow;
    }

    @Nullable
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    public final String getDateCreated() {
        return this.dateCreated;
    }

    @Nullable
    public final String getDateUpdated() {
        return this.dateUpdated;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final Facility getFacility() {
        return this.facility;
    }

    @Nullable
    public final String getFulfillmentDate() {
        return this.fulfillmentDate;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getOrderState() {
        return this.orderState;
    }

    @Nullable
    public final String getOrderStateDescription() {
        return this.orderStateDescription;
    }

    @Nullable
    public final String getOrderStateDisplayName() {
        return this.orderStateDisplayName;
    }

    @Nullable
    public final List<String> getOrderStateImage() {
        return this.orderStateImage;
    }

    @Nullable
    public final String getOrderStateInstructions() {
        return this.orderStateInstructions;
    }

    @Nullable
    public final OrderSubmissionResult getOrderSubmissionResult() {
        return this.orderSubmissionResult;
    }

    @Nullable
    public final String getOrderType() {
        return this.orderType;
    }

    @Nullable
    public final String getOrderVisibleUntil() {
        return this.orderVisibleUntil;
    }

    @Nullable
    public final String getPackagingCopy() {
        return this.packagingCopy;
    }

    @Nullable
    public final String getPackagingDisplayName() {
        return this.packagingDisplayName;
    }

    @Nullable
    public final Boolean getPackagingEnabled() {
        return this.packagingEnabled;
    }

    @Nullable
    public final String getProductType() {
        return this.productType;
    }

    @Nullable
    public final String getServiceType() {
        return this.serviceType;
    }

    @Nullable
    public final String getServiceTypeDisplayName() {
        return this.serviceTypeDisplayName;
    }

    @Nullable
    public final Double getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final Long getTaxAmount() {
        return this.taxAmount;
    }

    @Nullable
    public final Boolean getTaxInclusive() {
        return this.taxInclusive;
    }

    @Nullable
    public final Double getTip() {
        return this.tip;
    }

    @Nullable
    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    public final List<TotalsWithPayment> getTotalsWithPayments() {
        return this.totalsWithPayments;
    }

    @Nullable
    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        String str = this.ctaText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isModifiable;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isOrderCancellable;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.dateCreated;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dateUpdated;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.email;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.orderType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.orderVisibleUntil;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.packagingCopy;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.packagingDisplayName;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool3 = this.packagingEnabled;
        int iHashCode12 = (iHashCode11 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str10 = this.productType;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.serviceType;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.serviceTypeDisplayName;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Facility facility = this.facility;
        int iHashCode16 = (iHashCode15 + (facility == null ? 0 : facility.hashCode())) * 31;
        String str13 = this.orderState;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.orderStateDescription;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.orderStateDisplayName;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        List<String> list = this.orderStateImage;
        int iHashCode20 = (iHashCode19 + (list == null ? 0 : list.hashCode())) * 31;
        String str16 = this.orderStateInstructions;
        int iHashCode21 = (iHashCode20 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Double d = this.subtotal;
        int iHashCode22 = (iHashCode21 + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.taxAmount;
        int iHashCode23 = (iHashCode22 + (l == null ? 0 : l.hashCode())) * 31;
        Double d2 = this.tip;
        int iHashCode24 = (iHashCode23 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.totalPrice;
        int iHashCode25 = (iHashCode24 + (d3 == null ? 0 : d3.hashCode())) * 31;
        List<TotalsWithPayment> list2 = this.totalsWithPayments;
        int iHashCode26 = (iHashCode25 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ArrivalWindow arrivalWindow = this.arrivalWindow;
        int iHashCode27 = (iHashCode26 + (arrivalWindow == null ? 0 : arrivalWindow.hashCode())) * 31;
        String str17 = this.userName;
        int iHashCode28 = (iHashCode27 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool4 = this.taxInclusive;
        int iHashCode29 = (iHashCode28 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        OrderSubmissionResult orderSubmissionResult = this.orderSubmissionResult;
        int iHashCode30 = (iHashCode29 + (orderSubmissionResult == null ? 0 : orderSubmissionResult.hashCode())) * 31;
        String str18 = this.fulfillmentDate;
        return iHashCode30 + (str18 != null ? str18.hashCode() : 0);
    }

    @Nullable
    public final Boolean isModifiable() {
        return this.isModifiable;
    }

    @Nullable
    public final Boolean isOrderCancellable() {
        return this.isOrderCancellable;
    }

    @NotNull
    public String toString() {
        return "Order(ctaText=" + this.ctaText + ", orderId=" + this.orderId + ", isModifiable=" + this.isModifiable + ", isOrderCancellable=" + this.isOrderCancellable + ", dateCreated=" + this.dateCreated + ", dateUpdated=" + this.dateUpdated + ", email=" + this.email + ", orderType=" + this.orderType + ", orderVisibleUntil=" + this.orderVisibleUntil + ", packagingCopy=" + this.packagingCopy + ", packagingDisplayName=" + this.packagingDisplayName + ", packagingEnabled=" + this.packagingEnabled + ", productType=" + this.productType + ", serviceType=" + this.serviceType + ", serviceTypeDisplayName=" + this.serviceTypeDisplayName + ", facility=" + this.facility + ", orderState=" + this.orderState + ", orderStateDescription=" + this.orderStateDescription + ", orderStateDisplayName=" + this.orderStateDisplayName + ", orderStateImage=" + this.orderStateImage + ", orderStateInstructions=" + this.orderStateInstructions + ", subtotal=" + this.subtotal + ", taxAmount=" + this.taxAmount + ", tip=" + this.tip + ", totalPrice=" + this.totalPrice + ", totalsWithPayments=" + this.totalsWithPayments + ", arrivalWindow=" + this.arrivalWindow + ", userName=" + this.userName + ", taxInclusive=" + this.taxInclusive + ", orderSubmissionResult=" + this.orderSubmissionResult + ", fulfillmentDate=" + this.fulfillmentDate + ")";
    }
}
