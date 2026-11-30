package com.assaabloy.mobilekeys.api.ble;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.ήήςήήςς;
import νεββρλνλοϕγώγθθ.ϖχϖϖχχϖ;
import νεββρλνλοϕγώγθθ.ϖϖχϖχχϖ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class TapOpeningTrigger extends RangeBasedOpeningTrigger {
    private static final Logger LOGGER = LoggerFactory.getLogger(TapOpeningTrigger.class);
    private static final int TIMEOUT = 2000;
    private final Context context;
    private ϖϖχϖχχϖ deviceHelper;
    private boolean hceCapable;
    private boolean nfcEnabled;
    private boolean nfcReceiverRegistered;
    private BroadcastReceiver receiver;

    private class NfcReceiver extends BroadcastReceiver {
        private NfcReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.nfc.action.ADAPTER_STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.nfc.extra.ADAPTER_STATE", 1);
                if (intExtra == 1) {
                    TapOpeningTrigger.this.nfcEnabled = false;
                } else if (intExtra == 3) {
                    TapOpeningTrigger.this.nfcEnabled = true;
                }
            }
        }
    }

    public TapOpeningTrigger(Context context) {
        super(AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME, OpeningType.PROXIMITY, true);
        this.context = context;
    }

    private boolean isNfcPreferredAndEnabled(Reader reader) {
        return this.hceCapable && this.nfcEnabled && reader.isNfcTapPreferred() && ήήςήήςς.Ѽ047CѼ047C047CѼѼ(this.context);
    }

    protected ϖϖχϖχχϖ getDeviceHelper() {
        if (this.deviceHelper == null) {
            this.deviceHelper = new ϖχϖϖχχϖ(this.context);
        }
        return this.deviceHelper;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.RangeBasedOpeningTrigger
    protected boolean isInRange(Reader reader) {
        return reader.isInProximityRange();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onCreate() {
        ϖϖχϖχχϖ deviceHelper = getDeviceHelper();
        boolean z = false;
        boolean z2 = deviceHelper.х0445ххх04450445() && deviceHelper.Њ040A040AЊЊЊЊ();
        this.hceCapable = z2;
        if (z2 && deviceHelper.х0445х0445х04450445()) {
            z = true;
        }
        this.nfcEnabled = z;
        if (this.hceCapable) {
            NfcReceiver nfcReceiver = new NfcReceiver();
            this.receiver = nfcReceiver;
            this.context.registerReceiver(nfcReceiver, new IntentFilter("android.nfc.action.ADAPTER_STATE_CHANGED"));
            this.nfcReceiverRegistered = true;
        }
        Boolean.valueOf(this.hceCapable);
        Boolean.valueOf(this.nfcEnabled);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onDestroy() {
        if (this.nfcReceiverRegistered) {
            this.context.unregisterReceiver(this.receiver);
            this.nfcReceiverRegistered = false;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.RangeBasedOpeningTrigger, com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public OpeningTriggerAction onScanReceived(Reader reader) {
        if (isNfcPreferredAndEnabled(reader)) {
            return OpeningTriggerAction.noOpening();
        }
        return (reader.isEnhancedTapSupported() && getBleScanner().getScanConfiguration().bluetoothMode().peripheral) ? OpeningTriggerAction.noOpening() : super.onScanReceived(reader);
    }
}
