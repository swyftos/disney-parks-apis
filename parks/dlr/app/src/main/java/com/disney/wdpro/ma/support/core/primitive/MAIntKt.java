package com.disney.wdpro.ma.support.core.primitive;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toMAInt", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt;", OppStringUtils.EMPTY_STRING, "ma-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAIntKt {
    @NotNull
    public static final MAInt toMAInt(int i) {
        return i >= 0 ? new MAInt.MANonNegativeInt(i) : new MAInt.MANegativeInt(i);
    }
}
