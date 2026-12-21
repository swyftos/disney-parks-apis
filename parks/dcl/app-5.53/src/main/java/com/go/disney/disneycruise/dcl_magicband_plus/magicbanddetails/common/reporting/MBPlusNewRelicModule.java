package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.stats.CodePackage;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NewRelicConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/MBPlusNewRelicModule;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PAIRING", "REPAIRING", "MB_GUIDE", CodePackage.OTA, "SETTINGS", "BAND_CONNECTED", "HAWKEYE_MANAGE", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public enum MBPlusNewRelicModule {
    PAIRING("Hawkeye_Pairing"),
    REPAIRING("Hawkeye_Re_Pairing"),
    MB_GUIDE("Hawkeye_Guide"),
    OTA("Hawkeye_OTA"),
    SETTINGS("Hawkeye_Settings"),
    BAND_CONNECTED("Hawkeye_Connections"),
    HAWKEYE_MANAGE("Hawkeye_Manage");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    MBPlusNewRelicModule(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
