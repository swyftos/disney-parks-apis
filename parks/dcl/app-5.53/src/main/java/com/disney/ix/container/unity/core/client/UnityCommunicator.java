package com.disney.ix.container.unity.core.client;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.ix.container.unity.core.LifecycleEvent;
import com.disney.ix.container.unity.core.handler.IncomingHandler;
import com.disney.ix.container.unity.core.service.UnityService;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnityCommunicator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J)\u0010\u0013\u001a\u00020\u000e2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000e0\u0015J)\u0010\u0019\u001a\u00020\u000e2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u000e0\u0015J\u0006\u0010\u001c\u001a\u00020\u000eR\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/ix/container/unity/core/client/UnityCommunicator;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "connection", "com/disney/ix/container/unity/core/client/UnityCommunicator$connection$1", "Lcom/disney/ix/container/unity/core/client/UnityCommunicator$connection$1;", "isBound", "", "receiver", "Landroid/os/Messenger;", "sender", "register", "", "sendEvent", "payload", "", "sendResponse", "setIncomingRequestHandler", "handler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", Guest.DATA, "setLifecycleHandler", "Lcom/disney/ix/container/unity/core/LifecycleEvent;", "event", "unregister", "Companion", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class UnityCommunicator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static Function1<? super LifecycleEvent, Unit> lifecycleHandler;
    private static Function1<? super String, Unit> requestHandler;
    private final UnityCommunicator$connection$1 connection;
    private final Context context;
    private boolean isBound;
    private final Messenger receiver;
    private Messenger sender;

    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.ix.container.unity.core.client.UnityCommunicator$connection$1] */
    public UnityCommunicator(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.receiver = new Messenger(new IncomingHandler());
        this.connection = new ServiceConnection() { // from class: com.disney.ix.container.unity.core.client.UnityCommunicator$connection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName className, IBinder service) {
                Intrinsics.checkNotNullParameter(className, "className");
                Intrinsics.checkNotNullParameter(service, "service");
                this.this$0.sender = new Messenger(service);
                try {
                    Message messageObtain = Message.obtain((Handler) null, 1);
                    messageObtain.replyTo = this.this$0.receiver;
                    Messenger messenger = this.this$0.sender;
                    if (messenger != null) {
                        messenger.send(messageObtain);
                    }
                } catch (RemoteException unused) {
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName className) {
                Intrinsics.checkNotNullParameter(className, "className");
                this.this$0.sender = null;
            }
        };
    }

    /* JADX INFO: compiled from: UnityCommunicator.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/disney/ix/container/unity/core/client/UnityCommunicator$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "", "", "requestHandler", "Lkotlin/jvm/functions/Function1;", "getRequestHandler", "()Lkotlin/jvm/functions/Function1;", "setRequestHandler", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/ix/container/unity/core/LifecycleEvent;", "lifecycleHandler", "getLifecycleHandler", "setLifecycleHandler", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Function1<String, Unit> getRequestHandler() {
            return UnityCommunicator.requestHandler;
        }

        public final Function1<LifecycleEvent, Unit> getLifecycleHandler() {
            return UnityCommunicator.lifecycleHandler;
        }
    }

    public final void setIncomingRequestHandler(Function1<? super String, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        requestHandler = handler;
    }

    public final void setLifecycleHandler(Function1<? super LifecycleEvent, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        lifecycleHandler = handler;
    }

    public final void sendResponse(String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.isBound) {
            Message messageObtain = Message.obtain((Handler) null, 3);
            Bundle bundle = new Bundle();
            bundle.putString("KEY_RESPONSE_DATA", payload);
            messageObtain.getData().putParcelable("KEY_BUNDLE_DATA", bundle);
            try {
                Messenger messenger = this.sender;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
            } catch (Exception e) {
                LogInstrumentation.e("UnityClient", "Unable to send message. " + e.getLocalizedMessage());
            }
        }
    }

    public final void sendEvent(String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.isBound) {
            Message messageObtain = Message.obtain((Handler) null, 3);
            Bundle bundle = new Bundle();
            bundle.putString("KEY_EVENT_DATA", payload);
            messageObtain.getData().putParcelable("KEY_BUNDLE_DATA", bundle);
            try {
                Messenger messenger = this.sender;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
            } catch (Exception e) {
                LogInstrumentation.e("UnityClient", "Unable to send message. " + e.getLocalizedMessage());
            }
        }
    }

    public final void register() {
        this.isBound = this.context.bindService(new Intent(this.context, (Class<?>) UnityService.class), this.connection, 1);
    }

    public final void unregister() {
        Messenger messenger = this.sender;
        if (messenger != null) {
            try {
                Message messageObtain = Message.obtain((Handler) null, 2);
                messageObtain.replyTo = this.receiver;
                messenger.send(messageObtain);
            } catch (RemoteException unused) {
            }
        }
        this.context.unbindService(this.connection);
        this.isBound = false;
        requestHandler = null;
    }
}
