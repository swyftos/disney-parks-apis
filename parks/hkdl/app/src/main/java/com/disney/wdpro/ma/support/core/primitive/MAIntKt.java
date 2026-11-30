package com.disney.wdpro.ma.support.core.primitive;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toMAInt", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt;", MMEConstants.EMPTY, "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAIntKt {
    public static final MAInt toMAInt(int i) {
        return i >= 0 ? new MAInt.MANonNegativeInt(i) : new MAInt.MANegativeInt(i);
    }
}
