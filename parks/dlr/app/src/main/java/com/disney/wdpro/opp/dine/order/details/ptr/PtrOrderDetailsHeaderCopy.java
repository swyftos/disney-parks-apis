package com.disney.wdpro.opp.dine.order.details.ptr;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeaderCopy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "pullToRefreshMessage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "pullToRefreshLastUpdate", "Lkotlin/Function1;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getPullToRefreshMessage", "()Ljava/lang/String;", "getPullToRefreshLastUpdate", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PtrOrderDetailsHeaderCopy {
    public static final int $stable = 0;

    @NotNull
    private final Function1<String, String> pullToRefreshLastUpdate;

    @NotNull
    private final String pullToRefreshMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public PtrOrderDetailsHeaderCopy(@NotNull String str, @NotNull Function1<? super String, String> function1) {
        Intrinsics.checkNotNullParameter(str, "pullToRefreshMessage");
        Intrinsics.checkNotNullParameter(function1, "pullToRefreshLastUpdate");
        this.pullToRefreshMessage = str;
        this.pullToRefreshLastUpdate = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PtrOrderDetailsHeaderCopy copy$default(PtrOrderDetailsHeaderCopy ptrOrderDetailsHeaderCopy, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ptrOrderDetailsHeaderCopy.pullToRefreshMessage;
        }
        if ((i & 2) != 0) {
            function1 = ptrOrderDetailsHeaderCopy.pullToRefreshLastUpdate;
        }
        return ptrOrderDetailsHeaderCopy.copy(str, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPullToRefreshMessage() {
        return this.pullToRefreshMessage;
    }

    @NotNull
    public final Function1<String, String> component2() {
        return this.pullToRefreshLastUpdate;
    }

    @NotNull
    public final PtrOrderDetailsHeaderCopy copy(@NotNull String pullToRefreshMessage, @NotNull Function1<? super String, String> pullToRefreshLastUpdate) {
        Intrinsics.checkNotNullParameter(pullToRefreshMessage, "pullToRefreshMessage");
        Intrinsics.checkNotNullParameter(pullToRefreshLastUpdate, "pullToRefreshLastUpdate");
        return new PtrOrderDetailsHeaderCopy(pullToRefreshMessage, pullToRefreshLastUpdate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PtrOrderDetailsHeaderCopy)) {
            return false;
        }
        PtrOrderDetailsHeaderCopy ptrOrderDetailsHeaderCopy = (PtrOrderDetailsHeaderCopy) other;
        return Intrinsics.areEqual(this.pullToRefreshMessage, ptrOrderDetailsHeaderCopy.pullToRefreshMessage) && Intrinsics.areEqual(this.pullToRefreshLastUpdate, ptrOrderDetailsHeaderCopy.pullToRefreshLastUpdate);
    }

    @NotNull
    public final Function1<String, String> getPullToRefreshLastUpdate() {
        return this.pullToRefreshLastUpdate;
    }

    @NotNull
    public final String getPullToRefreshMessage() {
        return this.pullToRefreshMessage;
    }

    public int hashCode() {
        return (this.pullToRefreshMessage.hashCode() * 31) + this.pullToRefreshLastUpdate.hashCode();
    }

    @NotNull
    public String toString() {
        return "PtrOrderDetailsHeaderCopy(pullToRefreshMessage=" + this.pullToRefreshMessage + ", pullToRefreshLastUpdate=" + this.pullToRefreshLastUpdate + ")";
    }
}
