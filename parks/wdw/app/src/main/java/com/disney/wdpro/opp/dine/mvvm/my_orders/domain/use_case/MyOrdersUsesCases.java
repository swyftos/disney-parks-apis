package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/MyOrdersUsesCases;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "jwtUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/GetJwtUseCase;", "vnManagerUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCase;", "processOrdersUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCase;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/GetJwtUseCase;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCase;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCase;)V", "getJwtUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/GetJwtUseCase;", "getVnManagerUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/VnManagerUseCase;", "getProcessOrdersUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/ProcessMyOrdersUseCase;", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MyOrdersUsesCases {
    public static final int $stable = 8;

    @NotNull
    private final GetJwtUseCase jwtUseCase;

    @NotNull
    private final ProcessMyOrdersUseCase processOrdersUseCase;

    @NotNull
    private final VnManagerUseCase vnManagerUseCase;

    public MyOrdersUsesCases(@NotNull GetJwtUseCase getJwtUseCase, @NotNull VnManagerUseCase vnManagerUseCase, @NotNull ProcessMyOrdersUseCase processMyOrdersUseCase) {
        Intrinsics.checkNotNullParameter(getJwtUseCase, "jwtUseCase");
        Intrinsics.checkNotNullParameter(vnManagerUseCase, "vnManagerUseCase");
        Intrinsics.checkNotNullParameter(processMyOrdersUseCase, "processOrdersUseCase");
        this.jwtUseCase = getJwtUseCase;
        this.vnManagerUseCase = vnManagerUseCase;
        this.processOrdersUseCase = processMyOrdersUseCase;
    }

    public static /* synthetic */ MyOrdersUsesCases copy$default(MyOrdersUsesCases myOrdersUsesCases, GetJwtUseCase getJwtUseCase, VnManagerUseCase vnManagerUseCase, ProcessMyOrdersUseCase processMyOrdersUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            getJwtUseCase = myOrdersUsesCases.jwtUseCase;
        }
        if ((i & 2) != 0) {
            vnManagerUseCase = myOrdersUsesCases.vnManagerUseCase;
        }
        if ((i & 4) != 0) {
            processMyOrdersUseCase = myOrdersUsesCases.processOrdersUseCase;
        }
        return myOrdersUsesCases.copy(getJwtUseCase, vnManagerUseCase, processMyOrdersUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetJwtUseCase getJwtUseCase() {
        return this.jwtUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VnManagerUseCase getVnManagerUseCase() {
        return this.vnManagerUseCase;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProcessMyOrdersUseCase getProcessOrdersUseCase() {
        return this.processOrdersUseCase;
    }

    @NotNull
    public final MyOrdersUsesCases copy(@NotNull GetJwtUseCase jwtUseCase, @NotNull VnManagerUseCase vnManagerUseCase, @NotNull ProcessMyOrdersUseCase processOrdersUseCase) {
        Intrinsics.checkNotNullParameter(jwtUseCase, "jwtUseCase");
        Intrinsics.checkNotNullParameter(vnManagerUseCase, "vnManagerUseCase");
        Intrinsics.checkNotNullParameter(processOrdersUseCase, "processOrdersUseCase");
        return new MyOrdersUsesCases(jwtUseCase, vnManagerUseCase, processOrdersUseCase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyOrdersUsesCases)) {
            return false;
        }
        MyOrdersUsesCases myOrdersUsesCases = (MyOrdersUsesCases) other;
        return Intrinsics.areEqual(this.jwtUseCase, myOrdersUsesCases.jwtUseCase) && Intrinsics.areEqual(this.vnManagerUseCase, myOrdersUsesCases.vnManagerUseCase) && Intrinsics.areEqual(this.processOrdersUseCase, myOrdersUsesCases.processOrdersUseCase);
    }

    @NotNull
    public final GetJwtUseCase getJwtUseCase() {
        return this.jwtUseCase;
    }

    @NotNull
    public final ProcessMyOrdersUseCase getProcessOrdersUseCase() {
        return this.processOrdersUseCase;
    }

    @NotNull
    public final VnManagerUseCase getVnManagerUseCase() {
        return this.vnManagerUseCase;
    }

    public int hashCode() {
        return (((this.jwtUseCase.hashCode() * 31) + this.vnManagerUseCase.hashCode()) * 31) + this.processOrdersUseCase.hashCode();
    }

    @NotNull
    public String toString() {
        return "MyOrdersUsesCases(jwtUseCase=" + this.jwtUseCase + ", vnManagerUseCase=" + this.vnManagerUseCase + ", processOrdersUseCase=" + this.processOrdersUseCase + ")";
    }
}
