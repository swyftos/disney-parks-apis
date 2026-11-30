package com.disney.wdpro.digital_key_core.domain;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.di.DigitalKeyDaggerWrapper;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothStateChangeReceiver.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\t\nB\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/BluetoothStateChangeReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "BluetoothTurnedOffEvent", "BluetoothTurnedOnEvent", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class BluetoothStateChangeReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: BluetoothStateChangeReceiver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/BluetoothStateChangeReceiver$BluetoothTurnedOffEvent;", "", "()V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class BluetoothTurnedOffEvent {
    }

    /* JADX INFO: compiled from: BluetoothStateChangeReceiver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/BluetoothStateChangeReceiver$BluetoothTurnedOnEvent;", "", "()V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class BluetoothTurnedOnEvent {
    }

    @Inject
    public BluetoothStateChangeReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        StickyEventBus stickyEventBus = DigitalKeyDaggerWrapper.getKeyCommonsComponent().getStickyEventBus();
        if (Intrinsics.areEqual(BluetoothController.BLUETOOTH_STATE_CHANGED, intent != null ? intent.getAction() : null)) {
            int intExtra = intent.getIntExtra(BluetoothController.EXTRA_STATE, Integer.MIN_VALUE);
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
