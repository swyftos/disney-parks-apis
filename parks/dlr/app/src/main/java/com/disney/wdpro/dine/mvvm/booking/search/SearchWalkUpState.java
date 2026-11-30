package com.disney.wdpro.dine.mvvm.booking.search;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState;", "", "<init>", "()V", "InputWidgetsEnabled", "InputWidgetsDisabled", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState$InputWidgetsDisabled;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState$InputWidgetsEnabled;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SearchWalkUpState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState$InputWidgetsDisabled;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InputWidgetsDisabled extends SearchWalkUpState {

        @NotNull
        public static final InputWidgetsDisabled INSTANCE = new InputWidgetsDisabled();

        private InputWidgetsDisabled() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState$InputWidgetsEnabled;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InputWidgetsEnabled extends SearchWalkUpState {

        @NotNull
        public static final InputWidgetsEnabled INSTANCE = new InputWidgetsEnabled();

        private InputWidgetsEnabled() {
            super(null);
        }
    }

    public /* synthetic */ SearchWalkUpState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SearchWalkUpState() {
    }
}
