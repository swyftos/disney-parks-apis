package com.disney.wdpro.tangram.config.viewModel;

import com.baidu.mapapi.search.route.v2.drive.DriveRouteConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/tangram/config/viewModel/JobStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NO_ENQUEUED", DriveRouteConstant.ErrorMsg.SUCCESS, "FAIL", "CANCELED", "RUNNING", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum JobStatus {
    NO_ENQUEUED,
    SUCCESS,
    FAIL,
    CANCELED,
    RUNNING;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
