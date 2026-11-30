package com.adobe.marketing.mobile.assurance.internal.ui.pin;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinScreenViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "", "()V", "Cancel", "Connect", "Delete", "Number", "Retry", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Cancel;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Connect;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Delete;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Number;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Retry;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class PinScreenAction {
    public /* synthetic */ PinScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PinScreenAction() {
    }

    /* JADX INFO: compiled from: PinScreenViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Number;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "number", "", "(Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Number extends PinScreenAction {
        public static final int $stable = 0;
        private final String number;

        public static /* synthetic */ Number copy$default(Number number, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = number.number;
            }
            return number.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        public final Number copy(String number) {
            Intrinsics.checkNotNullParameter(number, "number");
            return new Number(number);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Number) && Intrinsics.areEqual(this.number, ((Number) other).number);
        }

        public int hashCode() {
            return this.number.hashCode();
        }

        public String toString() {
            return "Number(number=" + this.number + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Number(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "number");
            this.number = str;
        }

        public final String getNumber() {
            return this.number;
        }
    }

    /* JADX INFO: compiled from: PinScreenViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Delete;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Delete extends PinScreenAction {
        public static final int $stable = 0;
        public static final Delete INSTANCE = new Delete();

        private Delete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PinScreenViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Cancel;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Cancel extends PinScreenAction {
        public static final int $stable = 0;
        public static final Cancel INSTANCE = new Cancel();

        private Cancel() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PinScreenViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Retry;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Retry extends PinScreenAction {
        public static final int $stable = 0;
        public static final Retry INSTANCE = new Retry();

        private Retry() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PinScreenViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction$Connect;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "number", "", "(Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Connect extends PinScreenAction {
        public static final int $stable = 0;
        private final String number;

        public static /* synthetic */ Connect copy$default(Connect connect, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = connect.number;
            }
            return connect.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        public final Connect copy(String number) {
            Intrinsics.checkNotNullParameter(number, "number");
            return new Connect(number);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connect) && Intrinsics.areEqual(this.number, ((Connect) other).number);
        }

        public int hashCode() {
            return this.number.hashCode();
        }

        public String toString() {
            return "Connect(number=" + this.number + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connect(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "number");
            this.number = str;
        }

        public final String getNumber() {
            return this.number;
        }
    }
}
