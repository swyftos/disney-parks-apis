package com.disney.hkdluilib.view.scanner;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/hkdluilib/view/scanner/CameraSelfieState;", "", "<init>", "()V", "AvailableToUseCamera", "Disabled", "PermissionDenied", "Lcom/disney/hkdluilib/view/scanner/CameraSelfieState$AvailableToUseCamera;", "Lcom/disney/hkdluilib/view/scanner/CameraSelfieState$Disabled;", "Lcom/disney/hkdluilib/view/scanner/CameraSelfieState$PermissionDenied;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CameraSelfieState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/hkdluilib/view/scanner/CameraSelfieState$AvailableToUseCamera;", "Lcom/disney/hkdluilib/view/scanner/CameraSelfieState;", "cameraHints", "", "retakeLabel", "confirmLabel", "confirmHints", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCameraHints", "()Ljava/lang/String;", "getRetakeLabel", "getConfirmLabel", "getConfirmHints", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AvailableToUseCamera extends CameraSelfieState {
        public static final int $stable = 0;
        private final String cameraHints;
        private final String confirmHints;
        private final String confirmLabel;
        private final String retakeLabel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvailableToUseCamera(String str, String str2, String str3, String str4) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "cameraHints");
            Intrinsics.checkNotNullParameter(str2, "retakeLabel");
            Intrinsics.checkNotNullParameter(str3, "confirmLabel");
            Intrinsics.checkNotNullParameter(str4, "confirmHints");
            this.cameraHints = str;
            this.retakeLabel = str2;
            this.confirmLabel = str3;
            this.confirmHints = str4;
        }

        public static /* synthetic */ AvailableToUseCamera copy$default(AvailableToUseCamera availableToUseCamera, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = availableToUseCamera.cameraHints;
            }
            if ((i & 2) != 0) {
                str2 = availableToUseCamera.retakeLabel;
            }
            if ((i & 4) != 0) {
                str3 = availableToUseCamera.confirmLabel;
            }
            if ((i & 8) != 0) {
                str4 = availableToUseCamera.confirmHints;
            }
            return availableToUseCamera.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCameraHints() {
            return this.cameraHints;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRetakeLabel() {
            return this.retakeLabel;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getConfirmLabel() {
            return this.confirmLabel;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getConfirmHints() {
            return this.confirmHints;
        }

        public final AvailableToUseCamera copy(String cameraHints, String retakeLabel, String confirmLabel, String confirmHints) {
            Intrinsics.checkNotNullParameter(cameraHints, "cameraHints");
            Intrinsics.checkNotNullParameter(retakeLabel, "retakeLabel");
            Intrinsics.checkNotNullParameter(confirmLabel, "confirmLabel");
            Intrinsics.checkNotNullParameter(confirmHints, "confirmHints");
            return new AvailableToUseCamera(cameraHints, retakeLabel, confirmLabel, confirmHints);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvailableToUseCamera)) {
                return false;
            }
            AvailableToUseCamera availableToUseCamera = (AvailableToUseCamera) other;
            return Intrinsics.areEqual(this.cameraHints, availableToUseCamera.cameraHints) && Intrinsics.areEqual(this.retakeLabel, availableToUseCamera.retakeLabel) && Intrinsics.areEqual(this.confirmLabel, availableToUseCamera.confirmLabel) && Intrinsics.areEqual(this.confirmHints, availableToUseCamera.confirmHints);
        }

        public final String getCameraHints() {
            return this.cameraHints;
        }

        public final String getConfirmHints() {
            return this.confirmHints;
        }

        public final String getConfirmLabel() {
            return this.confirmLabel;
        }

        public final String getRetakeLabel() {
            return this.retakeLabel;
        }

        public int hashCode() {
            return (((((this.cameraHints.hashCode() * 31) + this.retakeLabel.hashCode()) * 31) + this.confirmLabel.hashCode()) * 31) + this.confirmHints.hashCode();
        }

        public String toString() {
            return "AvailableToUseCamera(cameraHints=" + this.cameraHints + ", retakeLabel=" + this.retakeLabel + ", confirmLabel=" + this.confirmLabel + ", confirmHints=" + this.confirmHints + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdluilib/view/scanner/CameraSelfieState$Disabled;", "Lcom/disney/hkdluilib/view/scanner/CameraSelfieState;", "disabledLabel", "", "<init>", "(Ljava/lang/String;)V", "getDisabledLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disabled extends CameraSelfieState {
        public static final int $stable = 0;
        private final String disabledLabel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disabled(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "disabledLabel");
            this.disabledLabel = str;
        }

        public static /* synthetic */ Disabled copy$default(Disabled disabled, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = disabled.disabledLabel;
            }
            return disabled.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisabledLabel() {
            return this.disabledLabel;
        }

        public final Disabled copy(String disabledLabel) {
            Intrinsics.checkNotNullParameter(disabledLabel, "disabledLabel");
            return new Disabled(disabledLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disabled) && Intrinsics.areEqual(this.disabledLabel, ((Disabled) other).disabledLabel);
        }

        public final String getDisabledLabel() {
            return this.disabledLabel;
        }

        public int hashCode() {
            return this.disabledLabel.hashCode();
        }

        public String toString() {
            return "Disabled(disabledLabel=" + this.disabledLabel + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/hkdluilib/view/scanner/CameraSelfieState$PermissionDenied;", "Lcom/disney/hkdluilib/view/scanner/CameraSelfieState;", "permissionLabel", "", "buttonLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPermissionLabel", "()Ljava/lang/String;", "getButtonLabel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PermissionDenied extends CameraSelfieState {
        public static final int $stable = 0;
        private final String buttonLabel;
        private final String permissionLabel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PermissionDenied(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "permissionLabel");
            Intrinsics.checkNotNullParameter(str2, "buttonLabel");
            this.permissionLabel = str;
            this.buttonLabel = str2;
        }

        public static /* synthetic */ PermissionDenied copy$default(PermissionDenied permissionDenied, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = permissionDenied.permissionLabel;
            }
            if ((i & 2) != 0) {
                str2 = permissionDenied.buttonLabel;
            }
            return permissionDenied.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPermissionLabel() {
            return this.permissionLabel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getButtonLabel() {
            return this.buttonLabel;
        }

        public final PermissionDenied copy(String permissionLabel, String buttonLabel) {
            Intrinsics.checkNotNullParameter(permissionLabel, "permissionLabel");
            Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
            return new PermissionDenied(permissionLabel, buttonLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PermissionDenied)) {
                return false;
            }
            PermissionDenied permissionDenied = (PermissionDenied) other;
            return Intrinsics.areEqual(this.permissionLabel, permissionDenied.permissionLabel) && Intrinsics.areEqual(this.buttonLabel, permissionDenied.buttonLabel);
        }

        public final String getButtonLabel() {
            return this.buttonLabel;
        }

        public final String getPermissionLabel() {
            return this.permissionLabel;
        }

        public int hashCode() {
            return (this.permissionLabel.hashCode() * 31) + this.buttonLabel.hashCode();
        }

        public String toString() {
            return "PermissionDenied(permissionLabel=" + this.permissionLabel + ", buttonLabel=" + this.buttonLabel + ")";
        }
    }

    public /* synthetic */ CameraSelfieState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CameraSelfieState() {
    }
}
