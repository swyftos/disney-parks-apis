package com.disney.hkdlcore.extensions;

import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.CoreConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lw5/a;", "Lcom/disney/hkdlcore/constants/CoreConstant$BroadcastAction;", "action", C4Constants.LogDomain.DEFAULT, "sendBroadcastAction", "(Lw5/a;Lcom/disney/hkdlcore/constants/CoreConstant$BroadcastAction;)V", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BroadcastKt {
    public static final void sendBroadcastAction(w5.a aVar, CoreConstant.BroadcastAction broadcastAction) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(broadcastAction, "action");
        Intent intentPutExtra = new Intent(CoreConstant.BROADCAST_INTENT_FILTER_ACTION).putExtra(CoreConstant.BROADCAST_ACTION_KEY, broadcastAction);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        aVar.d(intentPutExtra);
    }
}
