package com.disney.wdpro.dine.mvvm.booking.search;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState;", "", "<init>", "()V", "Shown", "Hidden", "Selected", "Unselected", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState$Hidden;", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState$Selected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState$Shown;", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState$Unselected;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FilterIndicatorState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState$Hidden;", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hidden extends FilterIndicatorState {

        @NotNull
        public static final Hidden INSTANCE = new Hidden();

        private Hidden() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState$Selected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Selected extends FilterIndicatorState {

        @NotNull
        public static final Selected INSTANCE = new Selected();

        private Selected() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState$Shown;", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Shown extends FilterIndicatorState {

        @NotNull
        public static final Shown INSTANCE = new Shown();

        private Shown() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState$Unselected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unselected extends FilterIndicatorState {

        @NotNull
        public static final Unselected INSTANCE = new Unselected();

        private Unselected() {
            super(null);
        }
    }

    public /* synthetic */ FilterIndicatorState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FilterIndicatorState() {
    }
}
