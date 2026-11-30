package com.braze.requests;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l {
    public static final String b(String str) {
        return "No RequestEndpointDestination found for name: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final m a(final String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
        try {
            return m.valueOf(str);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: rf.l0
                public final Object invoke() {
                    return com.braze.requests.l.b(str);
                }
            }, 4, (Object) null);
            return null;
        }
    }
}
