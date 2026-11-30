package com.disney.wdpro.dine.mvvm.booking.search;

import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState;", "", "<init>", "()V", "LoadingState", "ResultCardSelected", "Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState$LoadingState;", "Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState$ResultCardSelected;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class WalkUpState {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState$LoadingState;", "Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState;", "isEnableInputWidgets", "", "<init>", "(Z)V", "()Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingState extends WalkUpState {
        private final boolean isEnableInputWidgets;

        public LoadingState(boolean z) {
            super(null);
            this.isEnableInputWidgets = z;
        }

        /* JADX INFO: renamed from: isEnableInputWidgets, reason: from getter */
        public final boolean getIsEnableInputWidgets() {
            return this.isEnableInputWidgets;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState$ResultCardSelected;", "Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState;", "walkUpSearchResult", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "getWalkUpSearchResult", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResultCardSelected extends WalkUpState {

        @NotNull
        private final WalkUpSearchResultDA.Model walkUpSearchResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResultCardSelected(@NotNull WalkUpSearchResultDA.Model model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "walkUpSearchResult");
            this.walkUpSearchResult = model;
        }

        @NotNull
        public final WalkUpSearchResultDA.Model getWalkUpSearchResult() {
            return this.walkUpSearchResult;
        }
    }

    public /* synthetic */ WalkUpState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WalkUpState() {
    }
}
