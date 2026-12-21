package com.go.disney.disneycruise.mble.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConfigValues.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0003\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0005\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\b\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/mble/model/ConfigValues;", "", "", "isConnectedToShipNetwork", "canUseBluetooth", "isMagicBleEnabled", "", "enableMagicBleLaunchCount", "isNotEnabledViaMagicBand", "<init>", "(ZZZIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "getCanUseBluetooth", "I", "getEnableMagicBleLaunchCount", "dcl-mble_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ConfigValues {
    private final boolean canUseBluetooth;
    private final int enableMagicBleLaunchCount;
    private final boolean isConnectedToShipNetwork;
    private final boolean isMagicBleEnabled;
    private final boolean isNotEnabledViaMagicBand;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigValues)) {
            return false;
        }
        ConfigValues configValues = (ConfigValues) other;
        return this.isConnectedToShipNetwork == configValues.isConnectedToShipNetwork && this.canUseBluetooth == configValues.canUseBluetooth && this.isMagicBleEnabled == configValues.isMagicBleEnabled && this.enableMagicBleLaunchCount == configValues.enableMagicBleLaunchCount && this.isNotEnabledViaMagicBand == configValues.isNotEnabledViaMagicBand;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isConnectedToShipNetwork) * 31) + Boolean.hashCode(this.canUseBluetooth)) * 31) + Boolean.hashCode(this.isMagicBleEnabled)) * 31) + Integer.hashCode(this.enableMagicBleLaunchCount)) * 31) + Boolean.hashCode(this.isNotEnabledViaMagicBand);
    }

    public String toString() {
        return "ConfigValues(isConnectedToShipNetwork=" + this.isConnectedToShipNetwork + ", canUseBluetooth=" + this.canUseBluetooth + ", isMagicBleEnabled=" + this.isMagicBleEnabled + ", enableMagicBleLaunchCount=" + this.enableMagicBleLaunchCount + ", isNotEnabledViaMagicBand=" + this.isNotEnabledViaMagicBand + ")";
    }

    public ConfigValues(boolean z, boolean z2, boolean z3, int i, boolean z4) {
        this.isConnectedToShipNetwork = z;
        this.canUseBluetooth = z2;
        this.isMagicBleEnabled = z3;
        this.enableMagicBleLaunchCount = i;
        this.isNotEnabledViaMagicBand = z4;
    }

    public final boolean getCanUseBluetooth() {
        return this.canUseBluetooth;
    }

    /* JADX INFO: renamed from: isMagicBleEnabled, reason: from getter */
    public final boolean getIsMagicBleEnabled() {
        return this.isMagicBleEnabled;
    }

    public final int getEnableMagicBleLaunchCount() {
        return this.enableMagicBleLaunchCount;
    }
}
