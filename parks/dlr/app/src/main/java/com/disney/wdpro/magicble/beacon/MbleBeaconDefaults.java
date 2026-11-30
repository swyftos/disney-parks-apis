package com.disney.wdpro.magicble.beacon;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/magicble/beacon/MbleBeaconDefaults;", "", "<init>", "()V", "DEFAULT_RANGING_DURATION", "", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleBeaconDefaults {
    public static final long DEFAULT_RANGING_DURATION = 10000;

    @NotNull
    public static final MbleBeaconDefaults INSTANCE = new MbleBeaconDefaults();

    private MbleBeaconDefaults() {
    }
}
