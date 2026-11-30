package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateState;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "DOWNLOADING_FIRMWARE", "INSTALLING_ASSETS", "UPLOADING_FIRMWARE", "APPLYING_FIRMWARE", "RECONNECTING", "SUCCESS", AnalyticsConstants.ACCOUNT_ACTIVITY_FAILURE_STATE, "DOWNLOAD_FAILURE", "RECONNECTION_FAILURE", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum HawkeyeFirmwareAndAssetUpdateState {
    NOT_STARTED,
    DOWNLOADING_FIRMWARE,
    INSTALLING_ASSETS,
    UPLOADING_FIRMWARE,
    APPLYING_FIRMWARE,
    RECONNECTING,
    SUCCESS,
    FAILURE,
    DOWNLOAD_FAILURE,
    RECONNECTION_FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
}
