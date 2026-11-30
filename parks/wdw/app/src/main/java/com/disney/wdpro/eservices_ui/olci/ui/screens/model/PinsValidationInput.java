package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", "", "<init>", "()V", "ErrorPin", "SuccessPin", "Default", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput$Default;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput$ErrorPin;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput$SuccessPin;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PinsValidationInput {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput$Default;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends PinsValidationInput {
        public static final int $stable = 0;

        @NotNull
        public static final Default INSTANCE = new Default();

        private Default() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput$ErrorPin;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", CallDialogFragment.MESSAGE_ARGS, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorPin extends PinsValidationInput {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorPin(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CallDialogFragment.MESSAGE_ARGS);
            this.message = str;
        }

        public static /* synthetic */ ErrorPin copy$default(ErrorPin errorPin, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorPin.message;
            }
            return errorPin.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final ErrorPin copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, CallDialogFragment.MESSAGE_ARGS);
            return new ErrorPin(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorPin) && Intrinsics.areEqual(this.message, ((ErrorPin) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorPin(message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput$SuccessPin;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", CallDialogFragment.MESSAGE_ARGS, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SuccessPin extends PinsValidationInput {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuccessPin(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CallDialogFragment.MESSAGE_ARGS);
            this.message = str;
        }

        public static /* synthetic */ SuccessPin copy$default(SuccessPin successPin, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = successPin.message;
            }
            return successPin.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final SuccessPin copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, CallDialogFragment.MESSAGE_ARGS);
            return new SuccessPin(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SuccessPin) && Intrinsics.areEqual(this.message, ((SuccessPin) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuccessPin(message=" + this.message + ")";
        }
    }

    public /* synthetic */ PinsValidationInput(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PinsValidationInput() {
    }
}
