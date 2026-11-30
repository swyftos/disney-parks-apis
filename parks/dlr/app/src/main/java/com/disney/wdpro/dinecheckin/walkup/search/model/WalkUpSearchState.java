package com.disney.wdpro.dinecheckin.walkup.search.model;

import com.disney.wdpro.dinecheckin.dine.adapter.model.LandingMessageRecyclerModel;
import com.disney.wdpro.dinecheckin.dine.adapter.model.PreciseLocationServicesRecyclerModel;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.LoaderMessageDA;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "", "<init>", "()V", "RequestLocationPermission", "OpenAppSettings", "LoadingResults", "PreciseLocationServices", "WalkUpListUnavailable", "AvailabilitySuccess", "ResultCardSelected", "JoinWalkUpListSelected", "NavigateToLogin", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$AvailabilitySuccess;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$JoinWalkUpListSelected;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$LoadingResults;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$NavigateToLogin;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$OpenAppSettings;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$PreciseLocationServices;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$RequestLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$ResultCardSelected;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$WalkUpListUnavailable;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class WalkUpSearchState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$AvailabilitySuccess;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "titleHeader", "", "headerRestaurantsNearMe", "headerOtherLocations", "resultsNearMe", "", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "resultsOtherLocations", "noNearRestaurants", "noOtherRestaurants", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitleHeader", "()Ljava/lang/String;", "getHeaderRestaurantsNearMe", "getHeaderOtherLocations", "getResultsNearMe", "()Ljava/util/List;", "getResultsOtherLocations", "getNoNearRestaurants", "getNoOtherRestaurants", "getDisclaimer", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AvailabilitySuccess extends WalkUpSearchState {
        public static final int $stable = 8;

        @NotNull
        private final String disclaimer;

        @NotNull
        private final String headerOtherLocations;

        @NotNull
        private final String headerRestaurantsNearMe;

        @NotNull
        private final String noNearRestaurants;

        @NotNull
        private final String noOtherRestaurants;

        @NotNull
        private final List<WalkUpSearchResultDA.Model> resultsNearMe;

        @NotNull
        private final List<WalkUpSearchResultDA.Model> resultsOtherLocations;

        @NotNull
        private final String titleHeader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvailabilitySuccess(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<WalkUpSearchResultDA.Model> list, @NotNull List<WalkUpSearchResultDA.Model> list2, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "titleHeader");
            Intrinsics.checkNotNullParameter(str2, "headerRestaurantsNearMe");
            Intrinsics.checkNotNullParameter(str3, "headerOtherLocations");
            Intrinsics.checkNotNullParameter(list, "resultsNearMe");
            Intrinsics.checkNotNullParameter(list2, "resultsOtherLocations");
            Intrinsics.checkNotNullParameter(str4, "noNearRestaurants");
            Intrinsics.checkNotNullParameter(str5, "noOtherRestaurants");
            Intrinsics.checkNotNullParameter(str6, "disclaimer");
            this.titleHeader = str;
            this.headerRestaurantsNearMe = str2;
            this.headerOtherLocations = str3;
            this.resultsNearMe = list;
            this.resultsOtherLocations = list2;
            this.noNearRestaurants = str4;
            this.noOtherRestaurants = str5;
            this.disclaimer = str6;
        }

        @NotNull
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        @NotNull
        public final String getHeaderOtherLocations() {
            return this.headerOtherLocations;
        }

        @NotNull
        public final String getHeaderRestaurantsNearMe() {
            return this.headerRestaurantsNearMe;
        }

        @NotNull
        public final String getNoNearRestaurants() {
            return this.noNearRestaurants;
        }

        @NotNull
        public final String getNoOtherRestaurants() {
            return this.noOtherRestaurants;
        }

        @NotNull
        public final List<WalkUpSearchResultDA.Model> getResultsNearMe() {
            return this.resultsNearMe;
        }

        @NotNull
        public final List<WalkUpSearchResultDA.Model> getResultsOtherLocations() {
            return this.resultsOtherLocations;
        }

        @NotNull
        public final String getTitleHeader() {
            return this.titleHeader;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$JoinWalkUpListSelected;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "item", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "getItem", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JoinWalkUpListSelected extends WalkUpSearchState {
        public static final int $stable = 8;

        @NotNull
        private final WalkUpSearchResultDA.Model item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JoinWalkUpListSelected(@NotNull WalkUpSearchResultDA.Model model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "item");
            this.item = model;
        }

        @NotNull
        public final WalkUpSearchResultDA.Model getItem() {
            return this.item;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$LoadingResults;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "loaderMessageModel", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA$Model;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA$Model;)V", "getLoaderMessageModel", "()Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingResults extends WalkUpSearchState {
        public static final int $stable = 0;

        @NotNull
        private final LoaderMessageDA.Model loaderMessageModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingResults(@NotNull LoaderMessageDA.Model model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "loaderMessageModel");
            this.loaderMessageModel = model;
        }

        @NotNull
        public final LoaderMessageDA.Model getLoaderMessageModel() {
            return this.loaderMessageModel;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$NavigateToLogin;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "isLocationPermissionGranted", "", "isCourseLocationPermissionGranted", "partySize", "", "<init>", "(ZZLjava/lang/Integer;)V", "()Z", "getPartySize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToLogin extends WalkUpSearchState {
        public static final int $stable = 0;
        private final boolean isCourseLocationPermissionGranted;
        private final boolean isLocationPermissionGranted;

        @Nullable
        private final Integer partySize;

        public NavigateToLogin(boolean z, boolean z2, @Nullable Integer num) {
            super(null);
            this.isLocationPermissionGranted = z;
            this.isCourseLocationPermissionGranted = z2;
            this.partySize = num;
        }

        @Nullable
        public final Integer getPartySize() {
            return this.partySize;
        }

        /* JADX INFO: renamed from: isCourseLocationPermissionGranted, reason: from getter */
        public final boolean getIsCourseLocationPermissionGranted() {
            return this.isCourseLocationPermissionGranted;
        }

        /* JADX INFO: renamed from: isLocationPermissionGranted, reason: from getter */
        public final boolean getIsLocationPermissionGranted() {
            return this.isLocationPermissionGranted;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$OpenAppSettings;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OpenAppSettings extends WalkUpSearchState {
        public static final int $stable = 0;

        @NotNull
        public static final OpenAppSettings INSTANCE = new OpenAppSettings();

        private OpenAppSettings() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$PreciseLocationServices;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "preciseLocationServicesRecyclerModel", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;)V", "getPreciseLocationServicesRecyclerModel", "()Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PreciseLocationServices extends WalkUpSearchState {
        public static final int $stable = 8;

        @NotNull
        private final PreciseLocationServicesRecyclerModel preciseLocationServicesRecyclerModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreciseLocationServices(@NotNull PreciseLocationServicesRecyclerModel preciseLocationServicesRecyclerModel) {
            super(null);
            Intrinsics.checkNotNullParameter(preciseLocationServicesRecyclerModel, "preciseLocationServicesRecyclerModel");
            this.preciseLocationServicesRecyclerModel = preciseLocationServicesRecyclerModel;
        }

        @NotNull
        public final PreciseLocationServicesRecyclerModel getPreciseLocationServicesRecyclerModel() {
            return this.preciseLocationServicesRecyclerModel;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$RequestLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RequestLocationPermission extends WalkUpSearchState {
        public static final int $stable = 0;

        @NotNull
        public static final RequestLocationPermission INSTANCE = new RequestLocationPermission();

        private RequestLocationPermission() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$ResultCardSelected;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "item", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "getItem", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResultCardSelected extends WalkUpSearchState {
        public static final int $stable = 8;

        @NotNull
        private final WalkUpSearchResultDA.Model item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResultCardSelected(@NotNull WalkUpSearchResultDA.Model model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "item");
            this.item = model;
        }

        @NotNull
        public final WalkUpSearchResultDA.Model getItem() {
            return this.item;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState$WalkUpListUnavailable;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "landingMessageRecyclerModel", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;)V", "getLandingMessageRecyclerModel", "()Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WalkUpListUnavailable extends WalkUpSearchState {
        public static final int $stable = 8;

        @NotNull
        private final LandingMessageRecyclerModel landingMessageRecyclerModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WalkUpListUnavailable(@NotNull LandingMessageRecyclerModel landingMessageRecyclerModel) {
            super(null);
            Intrinsics.checkNotNullParameter(landingMessageRecyclerModel, "landingMessageRecyclerModel");
            this.landingMessageRecyclerModel = landingMessageRecyclerModel;
        }

        @NotNull
        public final LandingMessageRecyclerModel getLandingMessageRecyclerModel() {
            return this.landingMessageRecyclerModel;
        }
    }

    public /* synthetic */ WalkUpSearchState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WalkUpSearchState() {
    }
}
