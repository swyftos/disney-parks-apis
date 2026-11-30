package com.disney.wdpro.ma.orion.ui.purchase.individual;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "onPaymentFailed", "onPaymentFailureRefreshHandled", "", "shouldRefreshScreen", "()Z", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel$IndividualPurchaseUiState;", "_state", "Landroidx/lifecycle/r0;", "shouldRefresh", "Z", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "IndividualPurchaseUiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectTimePaymentFailureScreenRefreshViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<IndividualPurchaseUiState> _state = new r0<>();
    private boolean shouldRefresh;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel$IndividualPurchaseUiState;", "", "<init>", "()V", "PurchaseFailed", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel$IndividualPurchaseUiState$PurchaseFailed;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class IndividualPurchaseUiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel$IndividualPurchaseUiState$PurchaseFailed;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel$IndividualPurchaseUiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PurchaseFailed extends IndividualPurchaseUiState {
            public static final int $stable = 0;

            @NotNull
            public static final PurchaseFailed INSTANCE = new PurchaseFailed();

            private PurchaseFailed() {
                super(null);
            }
        }

        public /* synthetic */ IndividualPurchaseUiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private IndividualPurchaseUiState() {
        }
    }

    @Inject
    public OrionSelectTimePaymentFailureScreenRefreshViewModel() {
    }

    @NotNull
    public final m0<IndividualPurchaseUiState> getState() {
        return this._state;
    }

    public final void onPaymentFailed() {
        this.shouldRefresh = true;
        this._state.setValue(IndividualPurchaseUiState.PurchaseFailed.INSTANCE);
    }

    public final void onPaymentFailureRefreshHandled() {
        this.shouldRefresh = false;
    }

    /* JADX INFO: renamed from: shouldRefreshScreen, reason: from getter */
    public final boolean getShouldRefresh() {
        return this.shouldRefresh;
    }
}
