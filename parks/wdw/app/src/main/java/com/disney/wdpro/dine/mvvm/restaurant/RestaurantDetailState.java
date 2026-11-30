package com.disney.wdpro.dine.mvvm.restaurant;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "", "<init>", "()V", "InitialLoading", "DetailsLoaded", "DetailsLoadFailure", "ResultTimeSelected", "CreateOrderSuccess", "ShowMenuHeader", "ServiceError", "ShowWalkUpDetails", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$CreateOrderSuccess;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$DetailsLoadFailure;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$DetailsLoaded;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$InitialLoading;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$ResultTimeSelected;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$ServiceError;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$ShowMenuHeader;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$ShowWalkUpDetails;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RestaurantDetailState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$CreateOrderSuccess;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateOrderSuccess extends RestaurantDetailState {

        @NotNull
        public static final CreateOrderSuccess INSTANCE = new CreateOrderSuccess();

        private CreateOrderSuccess() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$DetailsLoadFailure;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DetailsLoadFailure extends RestaurantDetailState {

        @NotNull
        public static final DetailsLoadFailure INSTANCE = new DetailsLoadFailure();

        private DetailsLoadFailure() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$DetailsLoaded;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "restaurantDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;)V", "getRestaurantDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DetailsLoaded extends RestaurantDetailState {

        @NotNull
        private final RestaurantDetailModelWrapper restaurantDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DetailsLoaded(@NotNull RestaurantDetailModelWrapper restaurantDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(restaurantDetailModelWrapper, "restaurantDetailModelWrapper");
            this.restaurantDetailModelWrapper = restaurantDetailModelWrapper;
        }

        @NotNull
        public final RestaurantDetailModelWrapper getRestaurantDetailModelWrapper() {
            return this.restaurantDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$InitialLoading;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InitialLoading extends RestaurantDetailState {

        @NotNull
        public static final InitialLoading INSTANCE = new InitialLoading();

        private InitialLoading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$ResultTimeSelected;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResultTimeSelected extends RestaurantDetailState {

        @NotNull
        public static final ResultTimeSelected INSTANCE = new ResultTimeSelected();

        private ResultTimeSelected() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$ServiceError;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", PassesResourceConstants.AddGuestsConstants.ERROR_TITLE, "", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ServiceError extends RestaurantDetailState {

        @NotNull
        private final String errorMessage;

        @Nullable
        private final String errorTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServiceError(@Nullable String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, "errorMessage");
            this.errorTitle = str;
            this.errorMessage = str2;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Nullable
        public final String getErrorTitle() {
            return this.errorTitle;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$ShowMenuHeader;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowMenuHeader extends RestaurantDetailState {

        @NotNull
        public static final ShowMenuHeader INSTANCE = new ShowMenuHeader();

        private ShowMenuHeader() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$ShowWalkUpDetails;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "walkUpSearchResult", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "getWalkUpSearchResult", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowWalkUpDetails extends RestaurantDetailState {

        @NotNull
        private final WalkUpSearchResultDA.Model walkUpSearchResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowWalkUpDetails(@NotNull WalkUpSearchResultDA.Model model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "walkUpSearchResult");
            this.walkUpSearchResult = model;
        }

        @NotNull
        public final WalkUpSearchResultDA.Model getWalkUpSearchResult() {
            return this.walkUpSearchResult;
        }
    }

    public /* synthetic */ RestaurantDetailState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RestaurantDetailState() {
    }
}
