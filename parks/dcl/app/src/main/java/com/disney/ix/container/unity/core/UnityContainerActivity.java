package com.disney.ix.container.unity.core;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.ix.container.unity.core.handler.OutgoingHandler;
import com.disney.ix.container.unity.core.service.UnityService;
import com.disney.ix.core.ext.ActivityKt;
import com.twilio.voice.EventGroupType;
import com.unity3d.player.UnityPlayerActivity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnityContainerActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\b\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001/B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0014J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0014J\b\u0010\u001d\u001a\u00020\u0013H\u0014J\u0012\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001e\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010%H\u0017J2\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\b\u0010'\u001a\u0004\u0018\u00010(H\u0017J\u0010\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020+H\u0002J\u0018\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001aH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/ix/container/unity/core/UnityContainerActivity;", "Lcom/unity3d/player/UnityPlayerActivity;", "Lcom/disney/ix/container/unity/core/InteropEventListener;", "Landroid/nfc/NfcAdapter$ReaderCallback;", "()V", "broadcastReceiver", "Landroid/content/BroadcastReceiver;", EventGroupType.CONNECTION_EVENT_GROUP, "com/disney/ix/container/unity/core/UnityContainerActivity$connection$1", "Lcom/disney/ix/container/unity/core/UnityContainerActivity$connection$1;", "interopManager", "Lcom/disney/ix/container/unity/core/UnityInteropManager;", "kotlin.jvm.PlatformType", "isBound", "", "receiver", "Landroid/os/Messenger;", "sender", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onRegisterEvent", "message", "", "onRequest", "onResume", "onStart", "onTagDiscovered", "tag", "Landroid/nfc/Tag;", "onUnregisterEvent", "registerReceiver", "Landroid/content/Intent;", C4Replicator.REPLICATOR_OPTION_FILTER, "Landroid/content/IntentFilter;", "broadcastPermission", "scheduler", "Landroid/os/Handler;", "sendLifecycleEvent", "event", "Lcom/disney/ix/container/unity/core/LifecycleEvent;", "sendPlatformMessage", "key", "data", "Companion", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UnityContainerActivity extends UnityPlayerActivity implements InteropEventListener, NfcAdapter.ReaderCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BroadcastReceiver broadcastReceiver;
    private final UnityContainerActivity$connection$1 connection;
    private final UnityInteropManager interopManager;
    private boolean isBound;
    private final Messenger receiver;
    private Messenger sender;

    @Override // android.nfc.NfcAdapter.ReaderCallback
    public void onTagDiscovered(Tag tag) {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.disney.ix.container.unity.core.UnityContainerActivity$connection$1] */
    public UnityContainerActivity() {
        UnityInteropManager interopManager = UnityInteropManager.getInstance();
        this.interopManager = interopManager;
        Intrinsics.checkNotNullExpressionValue(interopManager, "interopManager");
        this.receiver = new Messenger(new OutgoingHandler(interopManager));
        this.connection = new ServiceConnection() { // from class: com.disney.ix.container.unity.core.UnityContainerActivity$connection$1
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
        this.broadcastReceiver = new BroadcastReceiver() { // from class: com.disney.ix.container.unity.core.UnityContainerActivity$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context arg, Intent intent) {
                Intrinsics.checkNotNullParameter(arg, "arg");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("KEY_FINISH_UNITY", intent.getAction())) {
                    this.this$0.finish();
                }
            }
        };
    }

    /* JADX INFO: compiled from: UnityContainerActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/ix/container/unity/core/UnityContainerActivity$Companion;", "", "()V", "KEY_GAME", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Landroid/content/Intent;", "ctx", "Landroid/content/Context;", "game", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent create(Context ctx, String game) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(game, "game");
            Intent intent = new Intent(ctx, (Class<?>) UnityContainerActivity.class);
            intent.putExtra("KEY_GAME", game);
            return intent;
        }
    }

    @Override // com.unity3d.player.UnityPlayerActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (!this.isBound) {
            this.isBound = bindService(new Intent(this, (Class<?>) UnityService.class), this.connection, 1);
            ActivityKt.registerReceiverCompat(this, this.broadcastReceiver, new IntentFilter("KEY_FINISH_UNITY"), 2);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(getApplicationContext());
            Unit unit = null;
            if (defaultAdapter != null) {
                Intrinsics.checkNotNull(defaultAdapter);
                defaultAdapter.enableReaderMode(this, this, 1, null);
                unit = Unit.INSTANCE;
            }
            Result.m7411constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.unity3d.player.UnityPlayerActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.interopManager.setGame(getIntent().getStringExtra("KEY_GAME"));
        this.interopManager.addInteropListener(this);
    }

    @Override // com.disney.ix.container.unity.core.InteropEventListener
    public void onRequest(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        sendPlatformMessage("KEY_REQUEST_DATA", message);
    }

    @Override // com.disney.ix.container.unity.core.InteropEventListener
    public void onRegisterEvent(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        sendPlatformMessage("KEY_REGISTER_EVENT", message);
    }

    @Override // com.disney.ix.container.unity.core.InteropEventListener
    public void onUnregisterEvent(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        sendPlatformMessage("KEY_UNREGISTER_EVENT", message);
    }

    private final void sendLifecycleEvent(LifecycleEvent event) {
        sendPlatformMessage("KEY_LIFECYCLE", event.name());
    }

    private final void sendPlatformMessage(String key, String data) {
        if (this.isBound) {
            Message messageObtain = Message.obtain((Handler) null, 4);
            Bundle bundle = new Bundle();
            bundle.putString(key, data);
            messageObtain.getData().putParcelable("KEY_BUNDLE_DATA", bundle);
            try {
                Messenger messenger = this.sender;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.unity3d.player.UnityPlayerActivity, android.app.Activity
    protected void onPause() {
        Unit unit;
        super.onPause();
        sendLifecycleEvent(LifecycleEvent.Paused);
        try {
            Result.Companion companion = Result.INSTANCE;
            NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(getApplicationContext());
            if (defaultAdapter != null) {
                Intrinsics.checkNotNull(defaultAdapter);
                defaultAdapter.disableReaderMode(this);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m7411constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.unity3d.player.UnityPlayerActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        sendLifecycleEvent(LifecycleEvent.Resumed);
    }

    @Override // com.unity3d.player.UnityPlayerActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.sender != null) {
            try {
                Message messageObtain = Message.obtain((Handler) null, 2);
                messageObtain.replyTo = this.receiver;
                Messenger messenger = this.sender;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
            } catch (RemoteException unused) {
            }
        }
        unbindService(this.connection);
        this.isBound = false;
        this.interopManager.setGame(null);
        this.interopManager.removeInteropListener(this);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @SuppressLint({"UnspecifiedRegisterReceiverFlag"})
    public Intent registerReceiver(BroadcastReceiver receiver, IntentFilter filter) {
        if (Build.VERSION.SDK_INT >= 33) {
            return registerReceiver(receiver, filter, 2);
        }
        return super.registerReceiver(receiver, filter);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @SuppressLint({"UnspecifiedRegisterReceiverFlag"})
    public Intent registerReceiver(BroadcastReceiver receiver, IntentFilter filter, String broadcastPermission, Handler scheduler) {
        if (Build.VERSION.SDK_INT >= 33) {
            return registerReceiver(receiver, filter, broadcastPermission, scheduler, 2);
        }
        return super.registerReceiver(receiver, filter, broadcastPermission, scheduler);
    }
}
