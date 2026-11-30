package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J\u0018\u0010\t\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEventUtils;", "", "<init>", "()V", "parseParamsToEvent", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "params", "", "", "parseAsPfcOrderActiveEvent", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent$PfcOrderActiveEvent;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDeepLinkEventUtils {
    public static final MyPlanDeepLinkEventUtils INSTANCE = new MyPlanDeepLinkEventUtils();

    private MyPlanDeepLinkEventUtils() {
    }

    private final MyPlanDeepLinkEvent.PfcOrderActiveEvent parseAsPfcOrderActiveEvent(Map<String, String> map) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        String str = map.get("result");
        boolean z = false;
        boolean z2 = (str == null || (intOrNull3 = StringsKt.toIntOrNull(str)) == null || intOrNull3.intValue() != 1) ? false : true;
        String str2 = map.get(HybridActionConstants.ACTION_TOAST);
        boolean z3 = (str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null || intOrNull2.intValue() != 1) ? false : true;
        String str3 = map.get("refresh");
        if (str3 != null && (intOrNull = StringsKt.toIntOrNull(str3)) != null && intOrNull.intValue() == 1) {
            z = true;
        }
        return new MyPlanDeepLinkEvent.PfcOrderActiveEvent(z2, z3, z);
    }

    public final MyPlanDeepLinkEvent parseParamsToEvent(Map<String, String> params) {
        if (params != null && Intrinsics.areEqual(params.get(MyPlanDeepLinkEventConstants.ACTION_KEY), MyPlanDeepLinkEventConstants.PFC_DPA_ACTIVE_ACTION)) {
            return parseAsPfcOrderActiveEvent(params);
        }
        return MyPlanDeepLinkEvent.Undefined.INSTANCE;
    }
}
