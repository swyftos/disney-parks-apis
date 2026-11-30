package com.disney.wdpro.dine.mvvm.booking.search;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.dine.mvvm.booking.adapter.KTimeSliderItem;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardRecyclerModel;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0015\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0015\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-¨\u0006."}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "", "<init>", "()V", "LoadingQueueIt", "QueueItComplete", "LoadingMain", "StartSearch", "PartySizeSelected", "PartySizeChangedPreSearch", "DateSelected", "LoadingResults", "AvailabilityError", "NoAvailabilityFound", "NoSchedulesFound", "AvailabilitySuccess", "FilteredResults", "FilteredResultsEmpty", "ResultTimeSelected", "FetchProfileFail", "CreateDineOrderSuccess", "ServiceError", "ShowWalkUpList", "HideWalkUpList", "DeepLinkError", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$AvailabilityError;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$AvailabilitySuccess;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$CreateDineOrderSuccess;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$DateSelected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$DeepLinkError;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$FetchProfileFail;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$FilteredResults;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$FilteredResultsEmpty;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$HideWalkUpList;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$LoadingMain;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$LoadingQueueIt;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$LoadingResults;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$NoAvailabilityFound;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$NoSchedulesFound;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$PartySizeChangedPreSearch;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$PartySizeSelected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$QueueItComplete;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$ResultTimeSelected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$ServiceError;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$ShowWalkUpList;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$StartSearch;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SearchState {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$AvailabilityError;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "errorMessage", "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AvailabilityError extends SearchState {

        @NotNull
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvailabilityError(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "errorMessage");
            this.errorMessage = str;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$AvailabilitySuccess;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "titleHeader", "", "results", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitleHeader", "()Ljava/lang/String;", "getResults", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AvailabilitySuccess extends SearchState {

        @NotNull
        private final List<SearchResultCardRecyclerModel> results;

        @NotNull
        private final String titleHeader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvailabilitySuccess(@NotNull String str, @NotNull List<SearchResultCardRecyclerModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "titleHeader");
            Intrinsics.checkNotNullParameter(list, "results");
            this.titleHeader = str;
            this.results = list;
        }

        @NotNull
        public final List<SearchResultCardRecyclerModel> getResults() {
            return this.results;
        }

        @NotNull
        public final String getTitleHeader() {
            return this.titleHeader;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$CreateDineOrderSuccess;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateDineOrderSuccess extends SearchState {

        @NotNull
        public static final CreateDineOrderSuccess INSTANCE = new CreateDineOrderSuccess();

        private CreateDineOrderSuccess() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$DateSelected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "selectedCalendar", "Ljava/util/Calendar;", "dineTimeList", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;", "showAvailableTimesScreen", "", "showDinnerShowOptions", "<init>", "(Ljava/util/Calendar;Ljava/util/List;ZZ)V", "getSelectedCalendar", "()Ljava/util/Calendar;", "getDineTimeList", "()Ljava/util/List;", "getShowAvailableTimesScreen", "()Z", "getShowDinnerShowOptions", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DateSelected extends SearchState {

        @NotNull
        private final List<KTimeSliderItem> dineTimeList;

        @NotNull
        private final Calendar selectedCalendar;
        private final boolean showAvailableTimesScreen;
        private final boolean showDinnerShowOptions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DateSelected(@NotNull Calendar calendar, @NotNull List<KTimeSliderItem> list, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(calendar, "selectedCalendar");
            Intrinsics.checkNotNullParameter(list, "dineTimeList");
            this.selectedCalendar = calendar;
            this.dineTimeList = list;
            this.showAvailableTimesScreen = z;
            this.showDinnerShowOptions = z2;
        }

        @NotNull
        public final List<KTimeSliderItem> getDineTimeList() {
            return this.dineTimeList;
        }

        @NotNull
        public final Calendar getSelectedCalendar() {
            return this.selectedCalendar;
        }

        public final boolean getShowAvailableTimesScreen() {
            return this.showAvailableTimesScreen;
        }

        public final boolean getShowDinnerShowOptions() {
            return this.showDinnerShowOptions;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$DeepLinkError;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "errorMessage", "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeepLinkError extends SearchState {

        @NotNull
        private final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeepLinkError(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "errorMessage");
            this.errorMessage = str;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$FetchProfileFail;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchProfileFail extends SearchState {

        @NotNull
        public static final FetchProfileFail INSTANCE = new FetchProfileFail();

        private FetchProfileFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$FilteredResults;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "titleHeader", "", "results", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "isFiltered", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getTitleHeader", "()Ljava/lang/String;", "getResults", "()Ljava/util/List;", "()Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FilteredResults extends SearchState {
        private final boolean isFiltered;

        @NotNull
        private final List<SearchResultCardRecyclerModel> results;

        @NotNull
        private final String titleHeader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilteredResults(@NotNull String str, @NotNull List<SearchResultCardRecyclerModel> list, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "titleHeader");
            Intrinsics.checkNotNullParameter(list, "results");
            this.titleHeader = str;
            this.results = list;
            this.isFiltered = z;
        }

        @NotNull
        public final List<SearchResultCardRecyclerModel> getResults() {
            return this.results;
        }

        @NotNull
        public final String getTitleHeader() {
            return this.titleHeader;
        }

        /* JADX INFO: renamed from: isFiltered, reason: from getter */
        public final boolean getIsFiltered() {
            return this.isFiltered;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$FilteredResultsEmpty;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", com.disney.wdpro.android.mdx.views.c.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FilteredResultsEmpty extends SearchState {

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilteredResultsEmpty(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, com.disney.wdpro.android.mdx.views.c.MESSAGE);
            this.message = str;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$HideWalkUpList;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideWalkUpList extends SearchState {

        @NotNull
        public static final HideWalkUpList INSTANCE = new HideWalkUpList();

        private HideWalkUpList() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$LoadingMain;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingMain extends SearchState {

        @NotNull
        public static final LoadingMain INSTANCE = new LoadingMain();

        private LoadingMain() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$LoadingQueueIt;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingQueueIt extends SearchState {

        @NotNull
        public static final LoadingQueueIt INSTANCE = new LoadingQueueIt();

        private LoadingQueueIt() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$LoadingResults;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "fetchingAvailabilityInfo", "Lcom/disney/wdpro/dine/mvvm/booking/search/FetchingAvailabilityInfo;", "showAvailableTimesScreen", "", "showDinnerShowOptions", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/search/FetchingAvailabilityInfo;ZZ)V", "getFetchingAvailabilityInfo", "()Lcom/disney/wdpro/dine/mvvm/booking/search/FetchingAvailabilityInfo;", "getShowAvailableTimesScreen", "()Z", "getShowDinnerShowOptions", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingResults extends SearchState {

        @NotNull
        private final FetchingAvailabilityInfo fetchingAvailabilityInfo;
        private final boolean showAvailableTimesScreen;
        private final boolean showDinnerShowOptions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingResults(@NotNull FetchingAvailabilityInfo fetchingAvailabilityInfo, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(fetchingAvailabilityInfo, "fetchingAvailabilityInfo");
            this.fetchingAvailabilityInfo = fetchingAvailabilityInfo;
            this.showAvailableTimesScreen = z;
            this.showDinnerShowOptions = z2;
        }

        @NotNull
        public final FetchingAvailabilityInfo getFetchingAvailabilityInfo() {
            return this.fetchingAvailabilityInfo;
        }

        public final boolean getShowAvailableTimesScreen() {
            return this.showAvailableTimesScreen;
        }

        public final boolean getShowDinnerShowOptions() {
            return this.showDinnerShowOptions;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$NoAvailabilityFound;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "noAvailabilityMessage", "", "<init>", "(Ljava/lang/String;)V", "getNoAvailabilityMessage", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoAvailabilityFound extends SearchState {

        @NotNull
        private final String noAvailabilityMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoAvailabilityFound(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "noAvailabilityMessage");
            this.noAvailabilityMessage = str;
        }

        @NotNull
        public final String getNoAvailabilityMessage() {
            return this.noAvailabilityMessage;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$NoSchedulesFound;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "noSchedulesMessage", "", "<init>", "(Ljava/lang/String;)V", "getNoSchedulesMessage", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoSchedulesFound extends SearchState {

        @NotNull
        private final String noSchedulesMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoSchedulesFound(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "noSchedulesMessage");
            this.noSchedulesMessage = str;
        }

        @NotNull
        public final String getNoSchedulesMessage() {
            return this.noSchedulesMessage;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$PartySizeChangedPreSearch;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PartySizeChangedPreSearch extends SearchState {

        @NotNull
        public static final PartySizeChangedPreSearch INSTANCE = new PartySizeChangedPreSearch();

        private PartySizeChangedPreSearch() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$PartySizeSelected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "partySize", "", "<init>", "(I)V", "getPartySize", "()I", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PartySizeSelected extends SearchState {
        private final int partySize;

        public PartySizeSelected(int i) {
            super(null);
            this.partySize = i;
        }

        public final int getPartySize() {
            return this.partySize;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$QueueItComplete;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class QueueItComplete extends SearchState {

        @NotNull
        public static final QueueItComplete INSTANCE = new QueueItComplete();

        private QueueItComplete() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$ResultTimeSelected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResultTimeSelected extends SearchState {

        @NotNull
        public static final ResultTimeSelected INSTANCE = new ResultTimeSelected();

        private ResultTimeSelected() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$ServiceError;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", PassesResourceConstants.AddGuestsConstants.ERROR_TITLE, "", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ServiceError extends SearchState {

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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$ShowWalkUpList;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "partySize", "", "<init>", "(I)V", "getPartySize", "()I", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowWalkUpList extends SearchState {
        private final int partySize;

        public ShowWalkUpList(int i) {
            super(null);
            this.partySize = i;
        }

        public final int getPartySize() {
            return this.partySize;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$StartSearch;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "Lcom/disney/wdpro/support/calendar/configurations/e;", "calendarConfiguration", "", "showAvailableTimesScreen", "showDinnerShowOptions", "<init>", "(Lcom/disney/wdpro/support/calendar/configurations/e;ZZ)V", "Lcom/disney/wdpro/support/calendar/configurations/e;", "getCalendarConfiguration", "()Lcom/disney/wdpro/support/calendar/configurations/e;", "Z", "getShowAvailableTimesScreen", "()Z", "getShowDinnerShowOptions", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StartSearch extends SearchState {

        @NotNull
        private final com.disney.wdpro.support.calendar.configurations.e calendarConfiguration;
        private final boolean showAvailableTimesScreen;
        private final boolean showDinnerShowOptions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartSearch(@NotNull com.disney.wdpro.support.calendar.configurations.e eVar, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(eVar, "calendarConfiguration");
            this.calendarConfiguration = eVar;
            this.showAvailableTimesScreen = z;
            this.showDinnerShowOptions = z2;
        }

        @NotNull
        public final com.disney.wdpro.support.calendar.configurations.e getCalendarConfiguration() {
            return this.calendarConfiguration;
        }

        public final boolean getShowAvailableTimesScreen() {
            return this.showAvailableTimesScreen;
        }

        public final boolean getShowDinnerShowOptions() {
            return this.showDinnerShowOptions;
        }
    }

    public /* synthetic */ SearchState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SearchState() {
    }
}
