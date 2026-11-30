package com.disney.wdpro.tangram.config.model;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"isShowNow", "", "Lcom/disney/wdpro/tangram/config/model/ShowStatus;", "tangram_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BaseDataKt {
    public static final boolean isShowNow(ShowStatus showStatus) {
        if (showStatus == null) {
            return true;
        }
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        return showStatus.withinRange(localDateTimeNow);
    }
}
