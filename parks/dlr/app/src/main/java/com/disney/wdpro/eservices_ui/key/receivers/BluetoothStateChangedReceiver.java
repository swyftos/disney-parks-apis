package com.disney.wdpro.eservices_ui.key.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.commons.di.b;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\n\u000bB\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/receivers/BluetoothStateChangedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "BluetoothTurnedOffEvent", "BluetoothTurnedOnEvent", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothStateChangedReceiver extends BroadcastReceiver {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/receivers/BluetoothStateChangedReceiver$BluetoothTurnedOffEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BluetoothTurnedOffEvent {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/receivers/BluetoothStateChangedReceiver$BluetoothTurnedOnEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BluetoothTurnedOnEvent {
    }

    @Inject
    public BluetoothStateChangedReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        b applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        StickyEventBus stickyEventBus = applicationContext.u().getStickyEventBus();
        if (Intrinsics.areEqual(BluetoothController.BLUETOOTH_STATE_CHANGED, intent.getAction())) {
            int intExtra = intent.getIntExtra(BluetoothController.EXTRA_STATE, BluetoothController.ERROR);
            if (intExtra == 10) {
                stickyEventBus.post(new BluetoothTurnedOffEvent());
            } else {
                if (intExtra != 12) {
                    return;
                }
                stickyEventBus.post(new BluetoothTurnedOnEvent());
            }
        }
    }
}
