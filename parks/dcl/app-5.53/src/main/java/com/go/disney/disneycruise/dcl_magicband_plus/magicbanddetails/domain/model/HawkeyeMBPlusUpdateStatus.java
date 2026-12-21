package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model;

import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMBPlusUpdateStatus;", "", "<init>", "(Ljava/lang/String;I)V", "UPDATE_NEEDED", "ALREADY_UP_TO_DATE", "UNKNOWN", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public enum HawkeyeMBPlusUpdateStatus {
    UPDATE_NEEDED,
    ALREADY_UP_TO_DATE,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: HawkeyeMbpWithPhysicalDevice.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMBPlusUpdateStatus$Companion;", "", "<init>", "()V", "getUpdatedStatus", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMBPlusUpdateStatus;", "mbp", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "device", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Versions;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HawkeyeMBPlusUpdateStatus getUpdatedStatus(HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo mbp, HawkeyeDevice.Versions device) {
            HawkeyeMBPlusUpdateStatus hawkeyeMBPlusUpdateStatus;
            Intrinsics.checkNotNullParameter(mbp, "mbp");
            if (device != null) {
                if (Intrinsics.areEqual(mbp.getFirmwareData().getMostRecentVersion(), device.getFirmwareVersion()) && Intrinsics.areEqual(mbp.getAssetData().getMostRecentVersion(), device.getAssetLibraryVersion())) {
                    hawkeyeMBPlusUpdateStatus = HawkeyeMBPlusUpdateStatus.ALREADY_UP_TO_DATE;
                } else {
                    hawkeyeMBPlusUpdateStatus = HawkeyeMBPlusUpdateStatus.UPDATE_NEEDED;
                }
                if (hawkeyeMBPlusUpdateStatus != null) {
                    return hawkeyeMBPlusUpdateStatus;
                }
            }
            return HawkeyeMBPlusUpdateStatus.UNKNOWN;
        }
    }
}
