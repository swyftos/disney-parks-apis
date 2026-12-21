package com.disney.ix.container.unity.core.handler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.container.unity.core.UnityInteropManager;
import com.disney.ix.core.ext.BundleKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OutgoingHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/ix/container/unity/core/handler/OutgoingHandler;", "Landroid/os/Handler;", "interopManager", "Lcom/disney/ix/container/unity/core/UnityInteropManager;", "(Lcom/disney/ix/container/unity/core/UnityInteropManager;)V", "handleMessage", "", "msg", "Landroid/os/Message;", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOutgoingHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutgoingHandler.kt\ncom/disney/ix/container/unity/core/handler/OutgoingHandler\n+ 2 Bundle.kt\ncom/disney/ix/core/ext/BundleKt\n*L\n1#1,38:1\n24#2:39\n*S KotlinDebug\n*F\n+ 1 OutgoingHandler.kt\ncom/disney/ix/container/unity/core/handler/OutgoingHandler\n*L\n19#1:39\n*E\n"})
public final class OutgoingHandler extends Handler {
    private final UnityInteropManager interopManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutgoingHandler(UnityInteropManager unityInteropManager) {
        super(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(unityInteropManager, "interopManager");
        this.interopManager = unityInteropManager;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 3) {
            Bundle data = msg.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            Bundle bundle = (Bundle) BundleKt.parcelable(data, "KEY_BUNDLE_DATA", Bundle.class);
            if (bundle == null) {
                return;
            }
            String string = bundle.getString("KEY_RESPONSE_DATA", null);
            if (string != null) {
                this.interopManager.sendRequestResponse(string);
                return;
            }
            String string2 = bundle.getString("KEY_EVENT_DATA", null);
            if (string2 != null) {
                this.interopManager.sendEventResponse(string2);
                return;
            }
            return;
        }
        super.handleMessage(msg);
    }
}
