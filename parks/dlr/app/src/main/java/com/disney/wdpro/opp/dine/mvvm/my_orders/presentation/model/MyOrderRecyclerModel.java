package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model;

import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardDefaultDA;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardWithStatusAndBarDA;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.RemoteAutoVendedSettings;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.support.dashboard.Text;
import com.google.common.base.y;
import java.util.Comparator;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 42\u00020\u0001:\u000234B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010+\u001a\u00020,H\u0016J\u0006\u0010-\u001a\u00020\u000fJ\u0006\u0010.\u001a\u00020\u000fJ\u0013\u0010/\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u000101H\u0096\u0002J\b\u00102\u001a\u00020,H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u001a\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR\u0011\u0010)\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001b¨\u00065"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderCardRecyclerModel;", "builder", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel$Builder;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel$Builder;)V", "secondaryStatus", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getSecondaryStatus", "()Ljava/lang/String;", "date", "Ljava/util/Date;", "getDate", "()Ljava/util/Date;", "showMainButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "arrivalWindowModel", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "getArrivalWindowModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "dateWithFormat", "getDateWithFormat", "isShowAnimation", "()Z", "setShowAnimation", "(Z)V", "isFromDashboard", "cardSubtitle", "Lcom/disney/wdpro/support/dashboard/Text;", "getCardSubtitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "copyModel", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;", "getCopyModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;", "mainButtonCtaDisplayText", "getMainButtonCtaDisplayText", "hideStatusProgressBar", "getHideStatusProgressBar", "getViewType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hasToShowButton", "hasArrivalWindow", "equals", "obj", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "Builder", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyOrderRecyclerModel extends OrderCardRecyclerModel {

    @Nullable
    private final OrderArrivalWindowModel arrivalWindowModel;

    @Nullable
    private final Text cardSubtitle;

    @Nullable
    private final MyOrderRecyclerCopyModel copyModel;

    @Nullable
    private final Date date;

    @Nullable
    private final String dateWithFormat;
    private final boolean hideStatusProgressBar;
    private final boolean isFromDashboard;
    private boolean isShowAnimation;

    @Nullable
    private final String mainButtonCtaDisplayText;

    @Nullable
    private final OppOrder oppOrder;

    @Nullable
    private final String secondaryStatus;
    private final boolean showMainButton;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00108\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u00109\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010:\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\"\u0010;\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u000e\u0010<\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018J\u0010\u0010=\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u0010>\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eJ\u000e\u0010?\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\"J\u0010\u0010A\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010(J\u0010\u0010B\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0010\u0010C\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010,J\u0010\u0010D\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u000100J\u0010\u0010E\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0005J\u000e\u0010F\u001a\u00020\u00002\u0006\u00106\u001a\u00020\"J\u0006\u0010G\u001a\u00020HR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\bR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\bR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR\"\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\bR\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010#\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\"\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\u0004\u001a\u0004\u0018\u00010(@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\"\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\u0004\u001a\u0004\u0018\u00010,@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\"\u00101\u001a\u0004\u0018\u0001002\b\u0010\u0004\u001a\u0004\u0018\u000100@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\"\u00104\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\bR\u001e\u00106\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%¨\u0006I"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", "getName", "()Ljava/lang/String;", "locationLandArea", "getLocationLandArea", "locationParkResort", "getLocationParkResort", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "state", "getState$annotations", "getState", "()I", "analyticsString", "getAnalyticsString", "primaryStatus", "getPrimaryStatus", "secondaryStatus", "getSecondaryStatus", "Ljava/util/Date;", "date", "getDate", "()Ljava/util/Date;", "formattedDate", "getFormattedDate", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "showAnimation", "getShowAnimation", "()Z", "fromDashboard", "getFromDashboard", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "arrivalWindowModel", "getArrivalWindowModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "Lcom/disney/wdpro/support/dashboard/Text;", "cardSubtitle", "getCardSubtitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;", "copyModel", "getCopyModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerCopyModel;", "mainButtonCtaDisplayText", "getMainButtonCtaDisplayText", "hideStatusProgressBar", "getHideStatusProgressBar", "setName", "setLocationLandArea", "setLocationParkResort", "setStatus", "setDate", "setFormattedDate", "setOppOrder", "setShowAnimation", "setFromDashboard", "setArrivalWindowTimeBrickModel", "setProductAnalyticsString", "setCardSubtitle", "setCopyModel", "setMainButtonCtaDisplayText", "setHideStatusProgressBar", "build", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private String analyticsString;

        @Nullable
        private OrderArrivalWindowModel arrivalWindowModel;

        @Nullable
        private Text cardSubtitle;

        @Nullable
        private MyOrderRecyclerCopyModel copyModel;

        @Nullable
        private Date date;

        @Nullable
        private String formattedDate;
        private boolean fromDashboard;
        private boolean hideStatusProgressBar;

        @Nullable
        private String locationLandArea;

        @Nullable
        private String locationParkResort;

        @Nullable
        private String mainButtonCtaDisplayText;

        @Nullable
        private String name;

        @Nullable
        private OppOrder oppOrder;

        @Nullable
        private String primaryStatus;

        @Nullable
        private String secondaryStatus;
        private boolean showAnimation;
        private int state;

        public static /* synthetic */ void getState$annotations() {
        }

        @NotNull
        public final MyOrderRecyclerModel build() {
            return new MyOrderRecyclerModel(this, null);
        }

        @Nullable
        public final String getAnalyticsString() {
            return this.analyticsString;
        }

        @Nullable
        public final OrderArrivalWindowModel getArrivalWindowModel() {
            return this.arrivalWindowModel;
        }

        @Nullable
        public final Text getCardSubtitle() {
            return this.cardSubtitle;
        }

        @Nullable
        public final MyOrderRecyclerCopyModel getCopyModel() {
            return this.copyModel;
        }

        @Nullable
        public final Date getDate() {
            return this.date;
        }

        @Nullable
        public final String getFormattedDate() {
            return this.formattedDate;
        }

        public final boolean getFromDashboard() {
            return this.fromDashboard;
        }

        public final boolean getHideStatusProgressBar() {
            return this.hideStatusProgressBar;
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
        public final String getMainButtonCtaDisplayText() {
            return this.mainButtonCtaDisplayText;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final OppOrder getOppOrder() {
            return this.oppOrder;
        }

        @Nullable
        public final String getPrimaryStatus() {
            return this.primaryStatus;
        }

        @Nullable
        public final String getSecondaryStatus() {
            return this.secondaryStatus;
        }

        public final boolean getShowAnimation() {
            return this.showAnimation;
        }

        public final int getState() {
            return this.state;
        }

        @NotNull
        public final Builder setArrivalWindowTimeBrickModel(@Nullable OrderArrivalWindowModel arrivalWindowModel) {
            this.arrivalWindowModel = arrivalWindowModel;
            return this;
        }

        @NotNull
        public final Builder setCardSubtitle(@Nullable Text cardSubtitle) {
            this.cardSubtitle = cardSubtitle;
            return this;
        }

        @NotNull
        public final Builder setCopyModel(@Nullable MyOrderRecyclerCopyModel copyModel) {
            this.copyModel = copyModel;
            return this;
        }

        @NotNull
        public final Builder setDate(@NotNull Date date) {
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
            return this;
        }

        @NotNull
        public final Builder setFormattedDate(@Nullable String formattedDate) {
            this.formattedDate = formattedDate;
            return this;
        }

        @NotNull
        public final Builder setFromDashboard(boolean fromDashboard) {
            this.fromDashboard = fromDashboard;
            return this;
        }

        @NotNull
        public final Builder setHideStatusProgressBar(boolean hideStatusProgressBar) {
            this.hideStatusProgressBar = hideStatusProgressBar;
            return this;
        }

        @NotNull
        public final Builder setLocationLandArea(@Nullable String locationLandArea) {
            this.locationLandArea = y.e(locationLandArea);
            return this;
        }

        @NotNull
        public final Builder setLocationParkResort(@Nullable String locationParkResort) {
            this.locationParkResort = y.e(locationParkResort);
            return this;
        }

        @NotNull
        public final Builder setMainButtonCtaDisplayText(@Nullable String mainButtonCtaDisplayText) {
            this.mainButtonCtaDisplayText = mainButtonCtaDisplayText;
            return this;
        }

        @NotNull
        public final Builder setName(@Nullable String name) {
            this.name = y.e(name);
            return this;
        }

        @NotNull
        public final Builder setOppOrder(@Nullable OppOrder oppOrder) {
            this.oppOrder = oppOrder;
            return this;
        }

        @NotNull
        public final Builder setProductAnalyticsString(@Nullable String analyticsString) {
            this.analyticsString = analyticsString;
            return this;
        }

        @NotNull
        public final Builder setShowAnimation(boolean showAnimation) {
            this.showAnimation = showAnimation;
            return this;
        }

        @NotNull
        public final Builder setStatus(int state, @Nullable String primaryStatus, @Nullable String secondaryStatus) {
            this.state = state;
            this.primaryStatus = primaryStatus;
            this.secondaryStatus = secondaryStatus;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "descendingSortByDate", "Ljava/util/Comparator;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "Lkotlin/Comparator;", "getDescendingSortByDate", "()Ljava/util/Comparator;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int _get_descendingSortByDate_$lambda$0(MyOrderRecyclerModel myOrderRecyclerModel, MyOrderRecyclerModel myOrderRecyclerModel2) {
            Date date = myOrderRecyclerModel2.getDate();
            Intrinsics.checkNotNull(date);
            return date.compareTo(myOrderRecyclerModel.getDate());
        }

        @NotNull
        public final Comparator<MyOrderRecyclerModel> getDescendingSortByDate() {
            return new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return MyOrderRecyclerModel.Companion._get_descendingSortByDate_$lambda$0((MyOrderRecyclerModel) obj, (MyOrderRecyclerModel) obj2);
                }
            };
        }

        private Companion() {
        }
    }

    public /* synthetic */ MyOrderRecyclerModel(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderCardRecyclerModel
    public boolean equals(@Nullable Object obj) {
        if (obj != null && Intrinsics.areEqual(MyOrderRecyclerModel.class, obj.getClass()) && super.equals(obj)) {
            return Intrinsics.areEqual(this.arrivalWindowModel, ((MyOrderRecyclerModel) obj).arrivalWindowModel);
        }
        return false;
    }

    @Nullable
    public final OrderArrivalWindowModel getArrivalWindowModel() {
        return this.arrivalWindowModel;
    }

    @Nullable
    public final Text getCardSubtitle() {
        return this.cardSubtitle;
    }

    @Nullable
    public final MyOrderRecyclerCopyModel getCopyModel() {
        return this.copyModel;
    }

    @Nullable
    public final Date getDate() {
        return this.date;
    }

    @Nullable
    public final String getDateWithFormat() {
        return this.dateWithFormat;
    }

    public final boolean getHideStatusProgressBar() {
        return this.hideStatusProgressBar;
    }

    @Nullable
    public final String getMainButtonCtaDisplayText() {
        return this.mainButtonCtaDisplayText;
    }

    @Nullable
    public final OppOrder getOppOrder() {
        return this.oppOrder;
    }

    @Nullable
    public final String getSecondaryStatus() {
        return this.secondaryStatus;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderCardRecyclerModel
    public int getViewType() {
        switch (getState()) {
            case 1:
            case 2:
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
                return MyOrdersCardWithStatusAndBarDA.VIEW_TYPE;
            case 4:
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
            case 7:
            case 8:
            case 9:
            case RemoteAutoVendedSettings.DEFAULT_MAX_RETRIES /* 10 */:
            case 11:
            default:
                return MyOrdersCardDefaultDA.VIEW_TYPE;
        }
    }

    public final boolean hasArrivalWindow() {
        return this.arrivalWindowModel != null;
    }

    /* JADX INFO: renamed from: hasToShowButton, reason: from getter */
    public final boolean getShowMainButton() {
        return this.showMainButton;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderCardRecyclerModel
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        OrderArrivalWindowModel orderArrivalWindowModel = this.arrivalWindowModel;
        return iHashCode + (orderArrivalWindowModel != null ? orderArrivalWindowModel.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isFromDashboard, reason: from getter */
    public final boolean getIsFromDashboard() {
        return this.isFromDashboard;
    }

    /* JADX INFO: renamed from: isShowAnimation, reason: from getter */
    public final boolean getIsShowAnimation() {
        return this.isShowAnimation;
    }

    public final void setShowAnimation(boolean z) {
        this.isShowAnimation = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private MyOrderRecyclerModel(Builder builder) {
        OppOrder oppOrder = builder.getOppOrder();
        super(oppOrder != null ? oppOrder.getId() : null, builder.getName(), builder.getLocationLandArea(), builder.getLocationParkResort(), builder.getState(), builder.getPrimaryStatus(), builder.getAnalyticsString());
        this.secondaryStatus = builder.getSecondaryStatus();
        this.date = builder.getDate();
        this.oppOrder = builder.getOppOrder();
        this.arrivalWindowModel = builder.getArrivalWindowModel();
        this.isShowAnimation = builder.getShowAnimation();
        boolean fromDashboard = builder.getFromDashboard();
        this.isFromDashboard = fromDashboard;
        boolean z = true;
        if (1 != getState() && 2 != getState() && !fromDashboard) {
            z = false;
        }
        this.showMainButton = z;
        this.dateWithFormat = builder.getFormattedDate();
        this.cardSubtitle = builder.getCardSubtitle();
        this.copyModel = builder.getCopyModel();
        this.mainButtonCtaDisplayText = builder.getMainButtonCtaDisplayText();
        this.hideStatusProgressBar = builder.getHideStatusProgressBar();
    }
}
