package com.disney.cruise.disneycruise.vmtm;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: MbleCoreTogglesInstance.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/vmtm/MbleCoreTogglesInstance;", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "<init>", "()V", "getRefreshTokenListTimePeriodHours", "", "getUpdateTokenTimePeriodMins", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MbleCoreTogglesInstance implements MbleCoreToggles {
    public int getRefreshTokenListTimePeriodHours() {
        return 0;
    }

    public int getUpdateTokenTimePeriodMins() {
        return 0;
    }

    @Inject
    public MbleCoreTogglesInstance() {
    }
}
