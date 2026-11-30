package com.adobe.marketing.mobile.assurance.internal.ui.pin;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinScreenState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenState;", "", "pin", "", "connectionState", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;)V", "getConnectionState", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "getPin", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class PinScreenState {
    private final ConnectionState connectionState;
    private final String pin;

    /* JADX WARN: Multi-variable type inference failed */
    public PinScreenState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PinScreenState copy$default(PinScreenState pinScreenState, String str, ConnectionState connectionState, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pinScreenState.pin;
        }
        if ((i & 2) != 0) {
            connectionState = pinScreenState.connectionState;
        }
        return pinScreenState.copy(str, connectionState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ConnectionState getConnectionState() {
        return this.connectionState;
    }

    public final PinScreenState copy(String pin, ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        return new PinScreenState(pin, connectionState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinScreenState)) {
            return false;
        }
        PinScreenState pinScreenState = (PinScreenState) other;
        return Intrinsics.areEqual(this.pin, pinScreenState.pin) && Intrinsics.areEqual(this.connectionState, pinScreenState.connectionState);
    }

    public int hashCode() {
        return (this.pin.hashCode() * 31) + this.connectionState.hashCode();
    }

    public String toString() {
        return "PinScreenState(pin=" + this.pin + ", connectionState=" + this.connectionState + ')';
    }

    public PinScreenState(String str, ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(str, "pin");
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        this.pin = str;
        this.connectionState = connectionState;
    }

    public /* synthetic */ PinScreenState(String str, ConnectionState.Disconnected disconnected, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new ConnectionState.Disconnected(null) : disconnected);
    }

    public final String getPin() {
        return this.pin;
    }

    public final ConnectionState getConnectionState() {
        return this.connectionState;
    }
}
