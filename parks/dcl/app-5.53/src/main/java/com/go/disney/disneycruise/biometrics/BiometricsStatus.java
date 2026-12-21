package com.go.disney.disneycruise.biometrics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: BiometricsStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/biometrics/BiometricsStatus;", "", "<init>", "(Ljava/lang/String;I)V", "CAN_AUTHENTICATE", "ERROR_NO_HARDWARE", "ERROR_HW_UNAVAILABLE", "ERROR_NONE_ENROLLED", "ERROR_SECURITY_UPDATE_REQUIRED", "ERROR_UNSUPPORTED", "STATUS_UNKNOWN", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public enum BiometricsStatus {
    CAN_AUTHENTICATE,
    ERROR_NO_HARDWARE,
    ERROR_HW_UNAVAILABLE,
    ERROR_NONE_ENROLLED,
    ERROR_SECURITY_UPDATE_REQUIRED,
    ERROR_UNSUPPORTED,
    STATUS_UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
}
