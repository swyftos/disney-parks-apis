package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001fBM\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderCardRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_ID, "name", "locationLandArea", "locationParkResort", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "state", "primaryStatus", "productAnalyticsString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getViewType", "()I", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "obj", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "hashCode", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "getName", "getLocationLandArea", "getLocationParkResort", "I", "getState", "getPrimaryStatus", "getProductAnalyticsString", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class OrderCardRecyclerModel implements g {
    public static final int $stable = 0;

    @Nullable
    private final String locationLandArea;

    @Nullable
    private final String locationParkResort;

    @Nullable
    private final String name;

    @Nullable
    private final String orderId;

    @Nullable
    private final String primaryStatus;

    @Nullable
    private final String productAnalyticsString;
    private final int state;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderCardRecyclerModel$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", WasabiAnalyticsHelper.KEY_ORDER_ID, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", "locationLandArea", "locationParkResort", "state", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getState$annotations", "primaryStatus", "productAnalyticsString", "setOrderId", "setName", "setLocationLandArea", "setLocationParkResort", "setState", "setPrimaryStatus", "setProductAnalyticsString", "build", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderCardRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private String locationLandArea;

        @Nullable
        private String locationParkResort;

        @Nullable
        private String name;

        @Nullable
        private String orderId;

        @Nullable
        private String primaryStatus;

        @Nullable
        private String productAnalyticsString;
        private int state;

        private static /* synthetic */ void getState$annotations() {
        }

        @NotNull
        public final OrderCardRecyclerModel build() {
            return new OrderCardRecyclerModel(this.orderId, this.name, this.locationLandArea, this.locationParkResort, this.state, this.primaryStatus, this.productAnalyticsString);
        }

        @NotNull
        public final Builder setLocationLandArea(@Nullable String locationLandArea) {
            this.locationLandArea = locationLandArea;
            return this;
        }

        @NotNull
        public final Builder setLocationParkResort(@Nullable String locationParkResort) {
            this.locationParkResort = locationParkResort;
            return this;
        }

        @NotNull
        public final Builder setName(@Nullable String name) {
            this.name = name;
            return this;
        }

        @NotNull
        public final Builder setOrderId(@Nullable String orderId) {
            this.orderId = orderId;
            return this;
        }

        @NotNull
        public final Builder setPrimaryStatus(@Nullable String primaryStatus) {
            this.primaryStatus = primaryStatus;
            return this;
        }

        @NotNull
        public final Builder setProductAnalyticsString(@Nullable String productAnalyticsString) {
            this.productAnalyticsString = productAnalyticsString;
            return this;
        }

        @NotNull
        public final Builder setState(int state) {
            this.state = state;
            return this;
        }
    }

    protected OrderCardRecyclerModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, @Nullable String str5, @Nullable String str6) {
        this.orderId = str;
        this.name = str2;
        this.locationLandArea = str3;
        this.locationParkResort = str4;
        this.state = i;
        this.primaryStatus = str5;
        this.productAnalyticsString = str6;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(getClass(), obj.getClass())) {
            OrderCardRecyclerModel orderCardRecyclerModel = (OrderCardRecyclerModel) obj;
            if (this.state == orderCardRecyclerModel.state && Intrinsics.areEqual(this.orderId, orderCardRecyclerModel.orderId) && Intrinsics.areEqual(this.name, orderCardRecyclerModel.name) && Intrinsics.areEqual(this.locationLandArea, orderCardRecyclerModel.locationLandArea) && Intrinsics.areEqual(this.locationParkResort, orderCardRecyclerModel.locationParkResort)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String getLocationLandArea() {
        return this.locationLandArea;
    }

    @Nullable
    public final String getLocationParkResort() {
        return this.locationParkResort;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getPrimaryStatus() {
        return this.primaryStatus;
    }

    @Nullable
    public final String getProductAnalyticsString() {
        return this.productAnalyticsString;
    }

    public final int getState() {
        return this.state;
    }

    public int getViewType() {
        return 2500;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.locationLandArea;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.locationParkResort;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.state) * 31;
        String str5 = this.primaryStatus;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
