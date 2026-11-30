package com.disney.wdpro.dine.mvvm.conflict;

import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictResolutionModelWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "", "<init>", "()V", "StartConflictFlow", "DoubleConflictWarning", "DoubleConflictPhoneClicked", "Loading", "CreateDineOrderError", "CreateDineOrderSuccess", "TrackConflictChooseReservation", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$CreateDineOrderError;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$CreateDineOrderSuccess;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$DoubleConflictPhoneClicked;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$DoubleConflictWarning;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$Loading;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$StartConflictFlow;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$TrackConflictChooseReservation;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ConflictResolutionState {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$CreateDineOrderError;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateDineOrderError extends ConflictResolutionState {

        @Nullable
        private final Throwable throwable;

        public CreateDineOrderError(@Nullable Throwable th) {
            super(null);
            this.throwable = th;
        }

        @Nullable
        public final Throwable getThrowable() {
            return this.throwable;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$CreateDineOrderSuccess;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "disableExitAnimation", "", "<init>", "(Z)V", "getDisableExitAnimation", "()Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateDineOrderSuccess extends ConflictResolutionState {
        private final boolean disableExitAnimation;

        public CreateDineOrderSuccess(boolean z) {
            super(null);
            this.disableExitAnimation = z;
        }

        public final boolean getDisableExitAnimation() {
            return this.disableExitAnimation;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$DoubleConflictPhoneClicked;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "assistanceNumber", "", "<init>", "(Ljava/lang/String;)V", "getAssistanceNumber", "()Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DoubleConflictPhoneClicked extends ConflictResolutionState {

        @NotNull
        private final String assistanceNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DoubleConflictPhoneClicked(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "assistanceNumber");
            this.assistanceNumber = str;
        }

        @NotNull
        public final String getAssistanceNumber() {
            return this.assistanceNumber;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$DoubleConflictWarning;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DoubleConflictWarning extends ConflictResolutionState {

        @NotNull
        public static final DoubleConflictWarning INSTANCE = new DoubleConflictWarning();

        private DoubleConflictWarning() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$Loading;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "display", "", "<init>", "(Z)V", "getDisplay", "()Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Loading extends ConflictResolutionState {
        private final boolean display;

        public Loading(boolean z) {
            super(null);
            this.display = z;
        }

        public final boolean getDisplay() {
            return this.display;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$StartConflictFlow;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "conflictResolutionModelWrapper", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionModelWrapper;)V", "getConflictResolutionModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StartConflictFlow extends ConflictResolutionState {

        @NotNull
        private final ConflictResolutionModelWrapper conflictResolutionModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartConflictFlow(@NotNull ConflictResolutionModelWrapper conflictResolutionModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(conflictResolutionModelWrapper, "conflictResolutionModelWrapper");
            this.conflictResolutionModelWrapper = conflictResolutionModelWrapper;
        }

        @NotNull
        public final ConflictResolutionModelWrapper getConflictResolutionModelWrapper() {
            return this.conflictResolutionModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$TrackConflictChooseReservation;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TrackConflictChooseReservation extends ConflictResolutionState {

        @NotNull
        public static final TrackConflictChooseReservation INSTANCE = new TrackConflictChooseReservation();

        private TrackConflictChooseReservation() {
            super(null);
        }
    }

    public /* synthetic */ ConflictResolutionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ConflictResolutionState() {
    }
}
