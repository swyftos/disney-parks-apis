package com.disney.ix.container.unity.core.handler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.ix.container.unity.core.LifecycleEvent;
import com.disney.ix.container.unity.core.client.UnityCommunicator;
import com.disney.ix.core.ext.BundleKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IncomingHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/ix/container/unity/core/handler/IncomingHandler;", "Landroid/os/Handler;", "()V", "handleMessage", "", "msg", "Landroid/os/Message;", "sendLifecycleEvent", "event", "Lcom/disney/ix/container/unity/core/LifecycleEvent;", "(Lcom/disney/ix/container/unity/core/LifecycleEvent;)Lkotlin/Unit;", "sendRequest", Guest.DATA, "", "(Ljava/lang/String;)Lkotlin/Unit;", "Companion", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIncomingHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IncomingHandler.kt\ncom/disney/ix/container/unity/core/handler/IncomingHandler\n+ 2 Bundle.kt\ncom/disney/ix/core/ext/BundleKt\n*L\n1#1,79:1\n24#2:80\n*S KotlinDebug\n*F\n+ 1 IncomingHandler.kt\ncom/disney/ix/container/unity/core/handler/IncomingHandler\n*L\n25#1:80\n*E\n"})
public final class IncomingHandler extends Handler {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: IncomingHandler.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/disney/ix/container/unity/core/handler/IncomingHandler$Companion;", "", "()V", "TAG", "", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public IncomingHandler() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 4) {
            Bundle data = msg.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            Bundle bundle = (Bundle) BundleKt.parcelable(data, "KEY_BUNDLE_DATA", Bundle.class);
            if (bundle != null) {
                String string = bundle.getString("KEY_REQUEST_DATA");
                if (string != null) {
                    sendRequest(string);
                    return;
                }
                String string2 = bundle.getString("KEY_REGISTER_EVENT");
                if (string2 != null) {
                    sendRequest(string2);
                    return;
                }
                String string3 = bundle.getString("KEY_UNREGISTER_EVENT");
                if (string3 != null) {
                    sendRequest(string3);
                    return;
                }
                String string4 = bundle.getString("KEY_LIFECYCLE");
                if (string4 != null) {
                    try {
                        sendLifecycleEvent(LifecycleEvent.valueOf(string4));
                        return;
                    } catch (IllegalArgumentException unused) {
                        LogInstrumentation.e("IncomingHandler", "Invalid value sent for lifecycle");
                        return;
                    }
                }
                LogInstrumentation.e("IncomingHandler", "Unknown data sent to bundle");
            }
            LogInstrumentation.e("IncomingHandler", "No data sent via bundle");
            return;
        }
        super.handleMessage(msg);
    }

    private final Unit sendRequest(String data) {
        Function1<String, Unit> requestHandler = UnityCommunicator.INSTANCE.getRequestHandler();
        if (requestHandler == null) {
            return null;
        }
        requestHandler.invoke(data);
        return Unit.INSTANCE;
    }

    private final Unit sendLifecycleEvent(LifecycleEvent event) {
        Function1<LifecycleEvent, Unit> lifecycleHandler = UnityCommunicator.INSTANCE.getLifecycleHandler();
        if (lifecycleHandler == null) {
            return null;
        }
        lifecycleHandler.invoke(event);
        return Unit.INSTANCE;
    }
}
