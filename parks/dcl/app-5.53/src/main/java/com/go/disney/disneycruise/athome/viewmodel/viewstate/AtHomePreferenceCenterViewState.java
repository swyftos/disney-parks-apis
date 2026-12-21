package com.go.disney.disneycruise.athome.viewmodel.viewstate;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomePreferenceCenterViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState;", "", "<init>", "()V", "ToggleStateError", "UMSubscriptionStateIsLoading", "UMSubscriptionStateLoaded", "UMSubscriptionStateChanged", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$ToggleStateError;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateChanged;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateIsLoading;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateLoaded;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class AtHomePreferenceCenterViewState {
    public static final int $stable = 0;

    public /* synthetic */ AtHomePreferenceCenterViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AtHomePreferenceCenterViewState() {
    }

    /* JADX INFO: compiled from: AtHomePreferenceCenterViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$ToggleStateError;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState;", "withRetry", "", "views", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(ZLjava/util/List;)V", "getWithRetry", "()Z", "getViews", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class ToggleStateError extends AtHomePreferenceCenterViewState {
        public static final int $stable = 8;
        private final List<RecyclerViewType> views;
        private final boolean withRetry;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ToggleStateError copy$default(ToggleStateError toggleStateError, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = toggleStateError.withRetry;
            }
            if ((i & 2) != 0) {
                list = toggleStateError.views;
            }
            return toggleStateError.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getWithRetry() {
            return this.withRetry;
        }

        public final List<RecyclerViewType> component2() {
            return this.views;
        }

        public final ToggleStateError copy(boolean withRetry, List<? extends RecyclerViewType> views) {
            Intrinsics.checkNotNullParameter(views, "views");
            return new ToggleStateError(withRetry, views);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleStateError)) {
                return false;
            }
            ToggleStateError toggleStateError = (ToggleStateError) other;
            return this.withRetry == toggleStateError.withRetry && Intrinsics.areEqual(this.views, toggleStateError.views);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.withRetry) * 31) + this.views.hashCode();
        }

        public String toString() {
            return "ToggleStateError(withRetry=" + this.withRetry + ", views=" + this.views + ")";
        }

        public final boolean getWithRetry() {
            return this.withRetry;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleStateError(boolean z, List<? extends RecyclerViewType> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "views");
            this.withRetry = z;
            this.views = list;
        }

        public final List<RecyclerViewType> getViews() {
            return this.views;
        }
    }

    /* JADX INFO: compiled from: AtHomePreferenceCenterViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateIsLoading;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState;", "views", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Ljava/util/List;)V", "getViews", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class UMSubscriptionStateIsLoading extends AtHomePreferenceCenterViewState {
        public static final int $stable = 8;
        private final List<RecyclerViewType> views;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UMSubscriptionStateIsLoading copy$default(UMSubscriptionStateIsLoading uMSubscriptionStateIsLoading, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = uMSubscriptionStateIsLoading.views;
            }
            return uMSubscriptionStateIsLoading.copy(list);
        }

        public final List<RecyclerViewType> component1() {
            return this.views;
        }

        public final UMSubscriptionStateIsLoading copy(List<? extends RecyclerViewType> views) {
            Intrinsics.checkNotNullParameter(views, "views");
            return new UMSubscriptionStateIsLoading(views);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UMSubscriptionStateIsLoading) && Intrinsics.areEqual(this.views, ((UMSubscriptionStateIsLoading) other).views);
        }

        public int hashCode() {
            return this.views.hashCode();
        }

        public String toString() {
            return "UMSubscriptionStateIsLoading(views=" + this.views + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UMSubscriptionStateIsLoading(List<? extends RecyclerViewType> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "views");
            this.views = list;
        }

        public final List<RecyclerViewType> getViews() {
            return this.views;
        }
    }

    /* JADX INFO: compiled from: AtHomePreferenceCenterViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateLoaded;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState;", "views", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Ljava/util/List;)V", "getViews", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class UMSubscriptionStateLoaded extends AtHomePreferenceCenterViewState {
        public static final int $stable = 8;
        private final List<RecyclerViewType> views;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UMSubscriptionStateLoaded copy$default(UMSubscriptionStateLoaded uMSubscriptionStateLoaded, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = uMSubscriptionStateLoaded.views;
            }
            return uMSubscriptionStateLoaded.copy(list);
        }

        public final List<RecyclerViewType> component1() {
            return this.views;
        }

        public final UMSubscriptionStateLoaded copy(List<? extends RecyclerViewType> views) {
            Intrinsics.checkNotNullParameter(views, "views");
            return new UMSubscriptionStateLoaded(views);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UMSubscriptionStateLoaded) && Intrinsics.areEqual(this.views, ((UMSubscriptionStateLoaded) other).views);
        }

        public int hashCode() {
            return this.views.hashCode();
        }

        public String toString() {
            return "UMSubscriptionStateLoaded(views=" + this.views + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UMSubscriptionStateLoaded(List<? extends RecyclerViewType> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "views");
            this.views = list;
        }

        public final List<RecyclerViewType> getViews() {
            return this.views;
        }
    }

    /* JADX INFO: compiled from: AtHomePreferenceCenterViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateChanged;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState;", "views", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Ljava/util/List;)V", "getViews", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class UMSubscriptionStateChanged extends AtHomePreferenceCenterViewState {
        public static final int $stable = 8;
        private final List<RecyclerViewType> views;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UMSubscriptionStateChanged copy$default(UMSubscriptionStateChanged uMSubscriptionStateChanged, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = uMSubscriptionStateChanged.views;
            }
            return uMSubscriptionStateChanged.copy(list);
        }

        public final List<RecyclerViewType> component1() {
            return this.views;
        }

        public final UMSubscriptionStateChanged copy(List<? extends RecyclerViewType> views) {
            Intrinsics.checkNotNullParameter(views, "views");
            return new UMSubscriptionStateChanged(views);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UMSubscriptionStateChanged) && Intrinsics.areEqual(this.views, ((UMSubscriptionStateChanged) other).views);
        }

        public int hashCode() {
            return this.views.hashCode();
        }

        public String toString() {
            return "UMSubscriptionStateChanged(views=" + this.views + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UMSubscriptionStateChanged(List<? extends RecyclerViewType> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "views");
            this.views = list;
        }

        public final List<RecyclerViewType> getViews() {
            return this.views;
        }
    }
}
