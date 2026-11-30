package com.disney.wdpro.dinecheckin.confirmation;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState;", "", "<init>", "()V", "Initialized", "CancelWalkUp", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState$CancelWalkUp;", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState$Initialized;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CheckInConfirmationState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState$CancelWalkUp;", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState;", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CancelWalkUp extends CheckInConfirmationState {
        public static final int $stable = 0;

        @NotNull
        private final String confirmationNumber;

        @NotNull
        private final String facilityId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancelWalkUp(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
            Intrinsics.checkNotNullParameter(str2, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
            this.facilityId = str;
            this.confirmationNumber = str2;
        }

        @NotNull
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        public final String getFacilityId() {
            return this.facilityId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState$Initialized;", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationModelWrapper;)V", "getModelWrapper", "()Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends CheckInConfirmationState {
        public static final int $stable = 8;

        @NotNull
        private final CheckInConfirmationModelWrapper modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(@NotNull CheckInConfirmationModelWrapper checkInConfirmationModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInConfirmationModelWrapper, "modelWrapper");
            this.modelWrapper = checkInConfirmationModelWrapper;
        }

        @NotNull
        public final CheckInConfirmationModelWrapper getModelWrapper() {
            return this.modelWrapper;
        }
    }

    public /* synthetic */ CheckInConfirmationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CheckInConfirmationState() {
    }
}
