package org.altbeacon.bluetooth;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.TaskStackBuilder;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.api.common.CarrierType;
import java.util.List;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: classes7.dex */
public class BluetoothMedic {
    private static final String TAG = "BluetoothMedic";
    private static BluetoothMedic sInstance;
    private BluetoothAdapter mAdapter;
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private int mTestType = 0;
    private Boolean mTransmitterTestResult = null;
    private Boolean mScanTestResult = null;
    private boolean mNotificationsEnabled = false;
    private boolean mNotificationChannelCreated = false;
    private int mNotificationIcon = 0;
    private long mLastBluetoothPowerCycleTime = 0;
    private boolean powerCycleOnFailureEnabled = false;
    private Context mContext = null;
    private BroadcastReceiver mBluetoothEventReceiver = new BroadcastReceiver() { // from class: org.altbeacon.bluetooth.BluetoothMedic.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            LogManager.d(BluetoothMedic.TAG, "Broadcast notification received.", new Object[0]);
            String action = intent.getAction();
            if (action != null) {
                if (action.equalsIgnoreCase("onScanFailed")) {
                    if (intent.getIntExtra(AnalyticsConstants.WEB_FLOW_ERROR_CODE, -1) == 2) {
                        BluetoothMedic.this.sendScreenNotification("scan failed", "Power cycling bluetooth");
                        LogManager.d(BluetoothMedic.TAG, "Detected a SCAN_FAILED_APPLICATION_REGISTRATION_FAILED.  We need to cycle bluetooth to recover", new Object[0]);
                        if (BluetoothMedic.this.cycleBluetoothIfNotTooSoon()) {
                            return;
                        }
                        BluetoothMedic.this.sendScreenNotification("scan failed", "Cannot power cycle bluetooth again");
                        return;
                    }
                    return;
                }
                if (!action.equalsIgnoreCase("onStartFailed")) {
                    LogManager.d(BluetoothMedic.TAG, "Unknown event.", new Object[0]);
                } else if (intent.getIntExtra(AnalyticsConstants.WEB_FLOW_ERROR_CODE, -1) == 4) {
                    BluetoothMedic.this.sendScreenNotification("advertising failed", "Expected failure.  Power cycling.");
                    if (BluetoothMedic.this.cycleBluetoothIfNotTooSoon()) {
                        return;
                    }
                    BluetoothMedic.this.sendScreenNotification("advertising failed", "Cannot power cycle bluetooth again");
                }
            }
        }
    };

    public void processMedicAction(String str, int i) {
        if (this.powerCycleOnFailureEnabled) {
            if (str.equalsIgnoreCase("onScanFailed")) {
                if (i == 2) {
                    LogManager.i(TAG, "Detected a SCAN_FAILED_APPLICATION_REGISTRATION_FAILED.  We need to cycle bluetooth to recover", new Object[0]);
                    sendScreenNotification("scan failed", "Power cycling bluetooth");
                    if (cycleBluetoothIfNotTooSoon()) {
                        return;
                    }
                    sendScreenNotification("scan failed", "Cannot power cycle bluetooth again");
                    return;
                }
                return;
            }
            if (!str.equalsIgnoreCase("onStartFailed")) {
                LogManager.d(TAG, "Unknown event.", new Object[0]);
                return;
            }
            if (i == 4) {
                LogManager.i(TAG, "advertising failed: Expected failure.  Power cycling.", new Object[0]);
                sendScreenNotification("advertising failed", "Expected failure.  Power cycling.");
                if (cycleBluetoothIfNotTooSoon()) {
                    return;
                }
                sendScreenNotification("advertising failed", "Cannot power cycle bluetooth again");
            }
        }
    }

    public static BluetoothMedic getInstance() {
        if (sInstance == null) {
            sInstance = new BluetoothMedic();
        }
        return sInstance;
    }

    private BluetoothMedic() {
    }

    private void initializeWithContext(Context context) {
        if (this.mAdapter == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(CarrierType.BLUETOOTH);
            if (bluetoothManager == null) {
                throw new NullPointerException("Cannot get BluetoothManager");
            }
            this.mAdapter = bluetoothManager.getAdapter();
        }
    }

    public boolean runScanTest(Context context) {
        initializeWithContext(context);
        this.mScanTestResult = null;
        String str = TAG;
        LogManager.i(str, "Starting scan test", new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothAdapter bluetoothAdapter = this.mAdapter;
        if (bluetoothAdapter != null) {
            final BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
            ScanCallback scanCallback = new ScanCallback() { // from class: org.altbeacon.bluetooth.BluetoothMedic.2
                @Override // android.bluetooth.le.ScanCallback
                public void onScanResult(int i, ScanResult scanResult) {
                    super.onScanResult(i, scanResult);
                    BluetoothMedic.this.mScanTestResult = Boolean.TRUE;
                    LogManager.i(BluetoothMedic.TAG, "Scan test succeeded", new Object[0]);
                    try {
                        bluetoothLeScanner.stopScan(this);
                    } catch (IllegalStateException unused) {
                    }
                }

                @Override // android.bluetooth.le.ScanCallback
                public void onBatchScanResults(List<ScanResult> list) {
                    super.onBatchScanResults(list);
                }

                @Override // android.bluetooth.le.ScanCallback
                public void onScanFailed(int i) {
                    super.onScanFailed(i);
                    LogManager.d(BluetoothMedic.TAG, "Sending onScanFailed event", new Object[0]);
                    BluetoothMedic.this.processMedicAction("onScanFailed", i);
                    if (i == 2) {
                        LogManager.w(BluetoothMedic.TAG, "Scan test failed in a way we consider a failure", new Object[0]);
                        BluetoothMedic.this.sendScreenNotification("scan failed", "bluetooth not ok");
                        BluetoothMedic.this.mScanTestResult = Boolean.FALSE;
                        return;
                    }
                    LogManager.i(BluetoothMedic.TAG, "Scan test failed in a way we do not consider a failure", new Object[0]);
                    BluetoothMedic.this.mScanTestResult = Boolean.TRUE;
                }
            };
            if (bluetoothLeScanner != null) {
                try {
                    bluetoothLeScanner.startScan(scanCallback);
                    while (this.mScanTestResult == null) {
                        LogManager.d(TAG, "Waiting for scan test to complete...", new Object[0]);
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        if (System.currentTimeMillis() - jCurrentTimeMillis > ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS) {
                            LogManager.d(TAG, "Timeout running scan test", new Object[0]);
                            break;
                        }
                    }
                    bluetoothLeScanner.stopScan(scanCallback);
                } catch (IllegalStateException unused2) {
                    LogManager.d(TAG, "Bluetooth is off.  Cannot run scan test.", new Object[0]);
                } catch (NullPointerException e) {
                    LogManager.e(TAG, "NullPointerException. Cannot run scan test.", e);
                }
            } else {
                LogManager.d(str, "Cannot get scanner", new Object[0]);
            }
        }
        LogManager.d(TAG, "scan test complete", new Object[0]);
        Boolean bool = this.mScanTestResult;
        return bool == null || bool.booleanValue();
    }

    public boolean runTransmitterTest(Context context) {
        initializeWithContext(context);
        this.mTransmitterTestResult = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BluetoothAdapter bluetoothAdapter = this.mAdapter;
        if (bluetoothAdapter != null) {
            final BluetoothLeAdvertiser advertiserSafely = getAdvertiserSafely(bluetoothAdapter);
            if (advertiserSafely != null) {
                AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(0).build();
                AdvertiseData advertiseDataBuild = new AdvertiseData.Builder().addManufacturerData(0, new byte[]{0}).build();
                LogManager.i(TAG, "Starting transmitter test", new Object[0]);
                advertiserSafely.startAdvertising(advertiseSettingsBuild, advertiseDataBuild, new AdvertiseCallback() { // from class: org.altbeacon.bluetooth.BluetoothMedic.3
                    @Override // android.bluetooth.le.AdvertiseCallback
                    public void onStartSuccess(AdvertiseSettings advertiseSettings) {
                        super.onStartSuccess(advertiseSettings);
                        LogManager.i(BluetoothMedic.TAG, "Transmitter test succeeded", new Object[0]);
                        advertiserSafely.stopAdvertising(this);
                        BluetoothMedic.this.mTransmitterTestResult = Boolean.TRUE;
                    }

                    @Override // android.bluetooth.le.AdvertiseCallback
                    public void onStartFailure(int i) {
                        super.onStartFailure(i);
                        LogManager.d(BluetoothMedic.TAG, "Sending onStartFailure event", new Object[0]);
                        BluetoothMedic.this.processMedicAction("onStartFailed", i);
                        if (i == 4) {
                            BluetoothMedic.this.mTransmitterTestResult = Boolean.FALSE;
                            LogManager.w(BluetoothMedic.TAG, "Transmitter test failed in a way we consider a test failure", new Object[0]);
                        } else {
                            BluetoothMedic.this.mTransmitterTestResult = Boolean.TRUE;
                            LogManager.i(BluetoothMedic.TAG, "Transmitter test failed, but not in a way we consider a test failure", new Object[0]);
                        }
                    }
                });
            } else {
                LogManager.d(TAG, "Cannot get advertiser", new Object[0]);
            }
            while (this.mTransmitterTestResult == null) {
                LogManager.d(TAG, "Waiting for transmitter test to complete...", new Object[0]);
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS) {
                    LogManager.d(TAG, "Timeout running transmitter test", new Object[0]);
                    break;
                }
            }
        }
        LogManager.d(TAG, "transmitter test complete", new Object[0]);
        Boolean bool = this.mTransmitterTestResult;
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cycleBluetoothIfNotTooSoon() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mLastBluetoothPowerCycleTime;
        if (jCurrentTimeMillis < 60000) {
            LogManager.d(TAG, "Not cycling bluetooth because we just did so " + jCurrentTimeMillis + " milliseconds ago.", new Object[0]);
            return false;
        }
        this.mLastBluetoothPowerCycleTime = System.currentTimeMillis();
        LogManager.d(TAG, "Power cycling bluetooth", new Object[0]);
        cycleBluetooth();
        return true;
    }

    private void cycleBluetooth() {
        String str = TAG;
        LogManager.d(str, "Power cycling bluetooth", new Object[0]);
        LogManager.d(str, "Turning Bluetooth off.", new Object[0]);
        BluetoothAdapter bluetoothAdapter = this.mAdapter;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.disable();
            this.mHandler.postDelayed(new Runnable() { // from class: org.altbeacon.bluetooth.BluetoothMedic.4
                @Override // java.lang.Runnable
                public void run() {
                    LogManager.d(BluetoothMedic.TAG, "Turning Bluetooth back on.", new Object[0]);
                    if (BluetoothMedic.this.mAdapter != null) {
                        BluetoothMedic.this.mAdapter.enable();
                    }
                }
            }, 1000L);
        } else {
            LogManager.w(str, "Cannot cycle bluetooth.  Manager is null.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendScreenNotification(String str, String str2) {
        Context context = this.mContext;
        if (context == null) {
            LogManager.e(TAG, "congtext is unexpectedly null", new Object[0]);
            return;
        }
        initializeWithContext(context);
        if (this.mNotificationsEnabled) {
            if (!this.mNotificationChannelCreated) {
                createNotificationChannel(context, "err");
            }
            NotificationCompat.Builder contentText = new NotificationCompat.Builder(context, "err").setContentTitle("BluetoothMedic: " + str).setSmallIcon(this.mNotificationIcon).setVibrate(new long[]{200, 100, 200}).setContentText(str2);
            TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(context);
            taskStackBuilderCreate.addNextIntent(new Intent("NoOperation"));
            contentText.setContentIntent(taskStackBuilderCreate.getPendingIntent(0, 201326592));
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.notify(1, contentText.build());
            }
        }
    }

    private void createNotificationChannel(Context context, String str) {
        NotificationChannel notificationChannel = new NotificationChannel(str, "Errors", 3);
        notificationChannel.setDescription("Scan errors");
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        this.mNotificationChannelCreated = true;
    }

    private BluetoothLeAdvertiser getAdvertiserSafely(BluetoothAdapter bluetoothAdapter) {
        try {
            return bluetoothAdapter.getBluetoothLeAdvertiser();
        } catch (Exception e) {
            LogManager.w(TAG, "Cannot get bluetoothLeAdvertiser", e);
            return null;
        }
    }
}
