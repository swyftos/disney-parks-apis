package com.disney.wdpro.magicble;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/magicble/Constants;", "", "<init>", "()V", "TAG", "", "MBLE_GEOFENCE_GROUP_ID", "MBLE_GEOFENCE_DEFAULT_LOITERING", "", "MBLE_GEOFENCE_DEFAULT_EXPIRATION_IN_HOURS", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Constants {

    @NotNull
    public static final Constants INSTANCE = new Constants();
    public static final int MBLE_GEOFENCE_DEFAULT_EXPIRATION_IN_HOURS = 4320;
    public static final int MBLE_GEOFENCE_DEFAULT_LOITERING = 30000;

    @NotNull
    public static final String MBLE_GEOFENCE_GROUP_ID = "com.disney.wdpro.magicble.group.id";

    @NotNull
    public static final String TAG = "MbleLib";

    private Constants() {
    }
}
