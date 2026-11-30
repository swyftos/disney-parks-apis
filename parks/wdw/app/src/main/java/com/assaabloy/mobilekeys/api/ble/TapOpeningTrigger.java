package com.assaabloy.mobilekeys.api.ble;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.common.c.e.g;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class TapOpeningTrigger extends RangeBasedOpeningTrigger {
    private static final Log4KeysLogger LOGGER;
    private static final int TIMEOUT = 2000;
    private final Context context;
    private com.assaabloy.mobilekeys.api.internal.b.a deviceHelper;
    private boolean hceCapable;
    private boolean nfcEnabled;
    private boolean nfcReceiverRegistered;
    private BroadcastReceiver receiver;

    class NfcReceiver extends BroadcastReceiver {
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

    static {
        Intrinsics.checkNotNullParameter(TapOpeningTrigger.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {TapOpeningTrigger.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(703 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 42 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            LOGGER = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public TapOpeningTrigger(Context context) {
        super(AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME, OpeningType.PROXIMITY, true);
        this.context = context;
    }

    private boolean isNfcPreferredAndEnabled(Reader reader) {
        return this.hceCapable && this.nfcEnabled && reader.isNfcTapPreferred() && g.b(this.context);
    }

    protected com.assaabloy.mobilekeys.api.internal.b.a getDeviceHelper() {
        if (this.deviceHelper == null) {
            this.deviceHelper = new com.assaabloy.mobilekeys.api.internal.b.d(this.context);
        }
        return this.deviceHelper;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.RangeBasedOpeningTrigger
    protected boolean isInRange(Reader reader) {
        return reader.isInProximityRange();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onCreate() {
        com.assaabloy.mobilekeys.api.internal.b.a deviceHelper = getDeviceHelper();
        boolean z = false;
        boolean z2 = deviceHelper.c() && deviceHelper.p();
        this.hceCapable = z2;
        if (z2 && deviceHelper.o()) {
            z = true;
        }
        this.nfcEnabled = z;
        if (this.hceCapable) {
            NfcReceiver nfcReceiver = new NfcReceiver();
            this.receiver = nfcReceiver;
            this.context.registerReceiver(nfcReceiver, new IntentFilter("android.nfc.action.ADAPTER_STATE_CHANGED"));
            this.nfcReceiverRegistered = true;
        }
        LOGGER.debug("NFC settings, capable: {}, enabled: {}", Boolean.valueOf(this.hceCapable), Boolean.valueOf(this.nfcEnabled));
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
        if ((!reader.isEnhancedTapSupported() || getBleScanner() == null || !getBleScanner().getScanConfiguration().bluetoothMode().peripheral) && getBleScanner() != null) {
            return super.onScanReceived(reader);
        }
        return OpeningTriggerAction.noOpening();
    }
}
