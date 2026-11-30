package com.disney.wdpro.dine.mvvm.booking.search;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "", "<init>", "()V", "FilterOpen", "FilterClose", "FilterClear", "PassBackPress", "FilterApply", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$FilterApply;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$FilterClear;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$FilterClose;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$FilterOpen;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$PassBackPress;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SearchFilterState {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$FilterApply;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "Lro/q;", "filter", "<init>", "(Lro/q;)V", "Lro/q;", "getFilter", "()Lro/q;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FilterApply extends SearchFilterState {

        @NotNull
        private final ro.q filter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilterApply(@NotNull ro.q qVar) {
            super(null);
            Intrinsics.checkNotNullParameter(qVar, "filter");
            this.filter = qVar;
        }

        @NotNull
        public final ro.q getFilter() {
            return this.filter;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$FilterClear;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FilterClear extends SearchFilterState {

        @NotNull
        public static final FilterClear INSTANCE = new FilterClear();

        private FilterClear() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$FilterClose;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FilterClose extends SearchFilterState {

        @NotNull
        public static final FilterClose INSTANCE = new FilterClose();

        private FilterClose() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$FilterOpen;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FilterOpen extends SearchFilterState {

        @NotNull
        public static final FilterOpen INSTANCE = new FilterOpen();

        private FilterOpen() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState$PassBackPress;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PassBackPress extends SearchFilterState {

        @NotNull
        public static final PassBackPress INSTANCE = new PassBackPress();

        private PassBackPress() {
            super(null);
        }
    }

    public /* synthetic */ SearchFilterState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SearchFilterState() {
    }
}
