package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateExceptions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeReadingBatteryException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", AnalyticsConstants.EVENT_ID, "", "<init>", "(Ljava/lang/String;)V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeReadingBatteryException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public HawkeyeReadingBatteryException() {
        String str = null;
        this(str, 1, str);
    }

    public /* synthetic */ HawkeyeReadingBatteryException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "UNKNOWN" : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HawkeyeReadingBatteryException(String str) {
        super("There was a problem reading the battery state for the MB+ with id: " + str);
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
    }
}
