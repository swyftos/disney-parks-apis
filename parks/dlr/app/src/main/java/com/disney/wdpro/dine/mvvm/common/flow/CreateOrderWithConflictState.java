package com.disney.wdpro.dine.mvvm.common.flow;

import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "", "<init>", "()V", "Success", "CreateOrderFail", "FetchProfileFail", "Unknown", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState$CreateOrderFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState$FetchProfileFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState$Success;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState$Unknown;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CreateOrderWithConflictState {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState$CreateOrderFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateOrderFail extends CreateOrderWithConflictState {

        @Nullable
        private final Throwable throwable;

        public CreateOrderFail(@Nullable Throwable th) {
            super(null);
            this.throwable = th;
        }

        @Nullable
        public final Throwable getThrowable() {
            return this.throwable;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState$FetchProfileFail;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FetchProfileFail extends CreateOrderWithConflictState {

        @NotNull
        public static final FetchProfileFail INSTANCE = new FetchProfileFail();

        private FetchProfileFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState$Success;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "model", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)V", "getModel", "()Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success extends CreateOrderWithConflictState {

        @NotNull
        private final DineConfirmModel model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull DineConfirmModel dineConfirmModel) {
            super(null);
            Intrinsics.checkNotNullParameter(dineConfirmModel, "model");
            this.model = dineConfirmModel;
        }

        @NotNull
        public final DineConfirmModel getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState$Unknown;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unknown extends CreateOrderWithConflictState {

        @NotNull
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
            super(null);
        }
    }

    public /* synthetic */ CreateOrderWithConflictState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CreateOrderWithConflictState() {
    }
}
