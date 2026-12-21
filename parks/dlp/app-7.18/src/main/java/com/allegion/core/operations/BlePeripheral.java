package com.allegion.core.operations;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.allegion.core.exception.BleException;
import com.allegion.core.exception.BleExceptionHandler;
import com.allegion.core.operations.gatt.GattLookup;
import com.allegion.core.operations.support.HexConverter;
import com.allegion.logging.AlLog;
import com.contentsquare.android.error.analysis.apierror.ApiErrorConstants;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class BlePeripheral {
    private static final String BLE_ERROR_CONNECTING = "Unable to communicate with device.";
    private static final int CONNECT_TIMEOUT = 6000;
    private static final int DISCOVER_TIMEOUT = 3000;
    private static final int GATT_ERROR = 133;
    private static final int GATT_INTERNAL_ERROR = 129;
    private static final int RECONNECT_TIMEOUT = 2000;
    private static final int RETRY_ATTEMPTS = 4;
    private final Handler bleRequestHandler;
    private final Queue<BleRequest> bleRequestQueue;
    protected String currentAction;
    private int customMTUValue;
    private Runnable discoverServicesRunnable;
    private boolean isWriting;
    private BleState mBleState;
    private Runnable mCeaseConnectionAttemptAndRetryRunnable;
    private int mConnectionAttemptCounter;
    private Context mContext;
    private BluetoothDevice mDevice;
    private Runnable mDisconnectCloseRunnable;
    private int mDiscoverServicesCounter;
    private BluetoothGatt mGatt;
    private BluetoothGattCallback mGattCallback;
    private int mResetCounter;
    private int mRetries;
    private Runnable mRetryBleConnectionOrDisconnectRunnable;
    private boolean mSynchronizeCallbacks;
    private final Object mWriteLockMonitor;
    private final AtomicBoolean requestQueueBusy;
    private final boolean requestQueueEnabled;
    private final AtomicBoolean servicesDiscoveredProcessed;
    protected boolean stopDataTransfer;
    private boolean stopDisconnectRunnable;
    protected boolean tryConnectingAgain;
    protected static final UUID CONFIG_DESCRIPTOR = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    private static Handler sPeripheralHandler = new Handler(Looper.getMainLooper());
    private static Integer[] sRetryStatusInts = {62, 128, 257};

    protected enum BleState {
        INITIAL,
        WAITING_CONNECT,
        WAITING_GATT_CONNECT,
        GATT_CONNECTED,
        PROCESSING
    }

    protected static int getConnectTimeout() {
        return CONNECT_TIMEOUT;
    }

    protected static int getDiscoverTimeout() {
        return 3000;
    }

    protected static int getReconnectTimeout() {
        return RECONNECT_TIMEOUT;
    }

    protected static int getRetryAttempts() {
        return 4;
    }

    protected abstract void connectFailed(BleException bleException);

    protected abstract void disconnected();

    protected abstract GattLookup getGattLookup();

    protected abstract void onCharacteristicChanged(BluetoothGattCharacteristic bluetoothGattCharacteristic);

    protected abstract void onCharacteristicRead(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i);

    protected abstract void onCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i);

    protected abstract void onDescriptorWrite(BluetoothGattDescriptor bluetoothGattDescriptor, int i);

    protected abstract void onMtuChanged(int i);

    protected abstract void onServicesDiscovered(int i);

    public BlePeripheral(BluetoothDevice bluetoothDevice, Context context, boolean z) {
        this.stopDisconnectRunnable = false;
        this.stopDataTransfer = false;
        this.isWriting = false;
        this.mSynchronizeCallbacks = false;
        this.mWriteLockMonitor = new Object();
        this.servicesDiscoveredProcessed = new AtomicBoolean(false);
        this.mBleState = BleState.INITIAL;
        this.customMTUValue = -1;
        this.mConnectionAttemptCounter = 0;
        this.mDiscoverServicesCounter = 0;
        this.tryConnectingAgain = false;
        this.mRetries = 4;
        this.mResetCounter = 0;
        this.bleRequestQueue = new LinkedList();
        this.requestQueueBusy = new AtomicBoolean(false);
        this.bleRequestHandler = new Handler(Looper.getMainLooper());
        this.mGattCallback = new AnonymousClass1();
        this.mDisconnectCloseRunnable = new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.2
            @Override // java.lang.Runnable
            public void run() {
                AlLog.d("disconnectCloseRunnable", new Object[0]);
                BlePeripheral.sPeripheralHandler.removeCallbacks(BlePeripheral.this.mRetryBleConnectionOrDisconnectRunnable);
                BlePeripheral.this.stopDisconnectRunnable = true;
                BlePeripheral.this.disconnected();
            }
        };
        this.mCeaseConnectionAttemptAndRetryRunnable = new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.3
            @Override // java.lang.Runnable
            public void run() {
                AlLog.d("ceaseConnectionAttemptAndRetryRunnable", new Object[0]);
                BluetoothGatt bluetoothGatt = BlePeripheral.this.mGatt;
                if (bluetoothGatt != null) {
                    bluetoothGatt.disconnect();
                    bluetoothGatt.close();
                }
                BlePeripheral.this.tryConnectingAgain = true;
                BlePeripheral.sPeripheralHandler.postDelayed(BlePeripheral.this.mRetryBleConnectionOrDisconnectRunnable, ApiErrorConstants.QUERY_PARAMS_MAX_SIZE);
            }
        };
        this.mRetryBleConnectionOrDisconnectRunnable = new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.4
            @Override // java.lang.Runnable
            public void run() {
                if (BlePeripheral.this.stopDisconnectRunnable) {
                    return;
                }
                AlLog.d("retryBleConnectionOrDisconnectRunnable", new Object[0]);
                BlePeripheral blePeripheral = BlePeripheral.this;
                if (blePeripheral.tryConnectingAgain) {
                    blePeripheral.tryConnecting();
                } else {
                    blePeripheral.disconnected();
                }
            }
        };
        this.discoverServicesRunnable = new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.5
            @Override // java.lang.Runnable
            public void run() {
                AlLog.d("Running post delayed for discoverServicesRunnable", new Object[0]);
                if (BlePeripheral.this.mDiscoverServicesCounter <= 3) {
                    AlLog.d("discoverServicesCounter: " + BlePeripheral.this.mDiscoverServicesCounter, new Object[0]);
                    if (BlePeripheral.this.mBleState == BleState.WAITING_GATT_CONNECT) {
                        AlLog.d("Retry tryDiscoveringServices", new Object[0]);
                        BlePeripheral.this.tryDiscoveringServices();
                        return;
                    }
                    return;
                }
                AlLog.d("discover services failed", new Object[0]);
                BlePeripheral.this.disconnect(false);
            }
        };
        this.mDevice = bluetoothDevice;
        this.mContext = context;
        this.mSynchronizeCallbacks = z;
        this.requestQueueEnabled = false;
    }

    public BlePeripheral(BluetoothDevice bluetoothDevice, Context context, boolean z, boolean z2) {
        this.stopDisconnectRunnable = false;
        this.stopDataTransfer = false;
        this.isWriting = false;
        this.mSynchronizeCallbacks = false;
        this.mWriteLockMonitor = new Object();
        this.servicesDiscoveredProcessed = new AtomicBoolean(false);
        this.mBleState = BleState.INITIAL;
        this.customMTUValue = -1;
        this.mConnectionAttemptCounter = 0;
        this.mDiscoverServicesCounter = 0;
        this.tryConnectingAgain = false;
        this.mRetries = 4;
        this.mResetCounter = 0;
        this.bleRequestQueue = new LinkedList();
        this.requestQueueBusy = new AtomicBoolean(false);
        this.bleRequestHandler = new Handler(Looper.getMainLooper());
        this.mGattCallback = new AnonymousClass1();
        this.mDisconnectCloseRunnable = new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.2
            @Override // java.lang.Runnable
            public void run() {
                AlLog.d("disconnectCloseRunnable", new Object[0]);
                BlePeripheral.sPeripheralHandler.removeCallbacks(BlePeripheral.this.mRetryBleConnectionOrDisconnectRunnable);
                BlePeripheral.this.stopDisconnectRunnable = true;
                BlePeripheral.this.disconnected();
            }
        };
        this.mCeaseConnectionAttemptAndRetryRunnable = new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.3
            @Override // java.lang.Runnable
            public void run() {
                AlLog.d("ceaseConnectionAttemptAndRetryRunnable", new Object[0]);
                BluetoothGatt bluetoothGatt = BlePeripheral.this.mGatt;
                if (bluetoothGatt != null) {
                    bluetoothGatt.disconnect();
                    bluetoothGatt.close();
                }
                BlePeripheral.this.tryConnectingAgain = true;
                BlePeripheral.sPeripheralHandler.postDelayed(BlePeripheral.this.mRetryBleConnectionOrDisconnectRunnable, ApiErrorConstants.QUERY_PARAMS_MAX_SIZE);
            }
        };
        this.mRetryBleConnectionOrDisconnectRunnable = new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.4
            @Override // java.lang.Runnable
            public void run() {
                if (BlePeripheral.this.stopDisconnectRunnable) {
                    return;
                }
                AlLog.d("retryBleConnectionOrDisconnectRunnable", new Object[0]);
                BlePeripheral blePeripheral = BlePeripheral.this;
                if (blePeripheral.tryConnectingAgain) {
                    blePeripheral.tryConnecting();
                } else {
                    blePeripheral.disconnected();
                }
            }
        };
        this.discoverServicesRunnable = new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.5
            @Override // java.lang.Runnable
            public void run() {
                AlLog.d("Running post delayed for discoverServicesRunnable", new Object[0]);
                if (BlePeripheral.this.mDiscoverServicesCounter <= 3) {
                    AlLog.d("discoverServicesCounter: " + BlePeripheral.this.mDiscoverServicesCounter, new Object[0]);
                    if (BlePeripheral.this.mBleState == BleState.WAITING_GATT_CONNECT) {
                        AlLog.d("Retry tryDiscoveringServices", new Object[0]);
                        BlePeripheral.this.tryDiscoveringServices();
                        return;
                    }
                    return;
                }
                AlLog.d("discover services failed", new Object[0]);
                BlePeripheral.this.disconnect(false);
            }
        };
        this.mDevice = bluetoothDevice;
        this.mContext = context;
        this.mSynchronizeCallbacks = z;
        this.requestQueueEnabled = z2;
    }

    public void connect(int i) {
        this.mRetries = i;
        connect();
    }

    public void connect() {
        BleException bleExceptionCheckBluetoothExceptions = BleExceptionHandler.checkBluetoothExceptions(this.mContext, false);
        if (bleExceptionCheckBluetoothExceptions != null) {
            connectFailed(bleExceptionCheckBluetoothExceptions);
        } else {
            tryConnecting();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryConnecting() {
        this.mConnectionAttemptCounter++;
        this.tryConnectingAgain = true;
        this.stopDisconnectRunnable = false;
        this.servicesDiscoveredProcessed.set(false);
        AlLog.d("Calling tryConnecting with counter value: " + this.mConnectionAttemptCounter, new Object[0]);
        if (this.mConnectionAttemptCounter <= this.mRetries) {
            new Thread(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$tryConnecting$0();
                }
            }).start();
            return;
        }
        AlLog.d("connect Failed ", new Object[0]);
        this.mConnectionAttemptCounter = 0;
        if (this.mGatt != null) {
            AlLog.d("closing Gatt", new Object[0]);
            if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.BLUETOOTH_CONNECT") != 0) {
                AlLog.d("Unable to close GATT connection: Missing BLUETOOTH_CONNECT permission!", new Object[0]);
                return;
            } else {
                this.mGatt.close();
                this.mGatt = null;
            }
        }
        connectFailed(new BleException(BleException.BLE_FAILED_TO_CONNECT, BLE_ERROR_CONNECTING));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryConnecting$0() {
        connectGatt(this.mConnectionAttemptCounter * CONNECT_TIMEOUT);
    }

    private void connectGatt(int i) {
        AlLog.d("connecting with time %d", Integer.valueOf(i));
        sPeripheralHandler.postDelayed(this.mCeaseConnectionAttemptAndRetryRunnable, i);
        this.mBleState = BleState.WAITING_CONNECT;
        this.currentAction = null;
        this.mGatt = getDevice().connectGatt(this.mContext, false, this.mGattCallback, 2);
        refreshDeviceCache();
    }

    private boolean refreshDeviceCache() {
        try {
            Method method = this.mGatt.getClass().getMethod("refresh", new Class[0]);
            if (method != null) {
                return ((Boolean) method.invoke(this.mGatt, new Object[0])).booleanValue();
            }
        } catch (Exception e) {
            AlLog.e(e);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.allegion.core.operations.BlePeripheral$1, reason: invalid class name */
    class AnonymousClass1 extends BluetoothGattCallback {
        private boolean callbackSent = false;

        AnonymousClass1() {
        }

        private void resetBluetooth() {
            AlLog.d("resetting bluetooth", new Object[0]);
            final BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            BlePeripheral.sPeripheralHandler.postDelayed(BlePeripheral.this.mDisconnectCloseRunnable, 15000L);
            BlePeripheral.this.mContext.registerReceiver(new BroadcastReceiver() { // from class: com.allegion.core.operations.BlePeripheral.1.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (TextUtils.equals(intent.getAction(), "android.bluetooth.adapter.action.STATE_CHANGED")) {
                        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                        if (intExtra == 10) {
                            BlePeripheral.sPeripheralHandler.postDelayed(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral.1.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    defaultAdapter.enable();
                                }
                            }, ApiErrorConstants.QUERY_PARAMS_MAX_SIZE);
                        } else {
                            if (intExtra != 12) {
                                return;
                            }
                            BlePeripheral.sPeripheralHandler.removeCallbacks(BlePeripheral.this.mDisconnectCloseRunnable);
                            context.unregisterReceiver(this);
                            BlePeripheral.this.mConnectionAttemptCounter = 0;
                            BlePeripheral.this.tryConnecting();
                        }
                    }
                }
            }, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
            defaultAdapter.disable();
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            AlLog.d(".BluetoothGattCallback.onConnectionStateChange Bluetooth profile: " + i2 + " status: " + i, new Object[0]);
            BlePeripheral.this.clearQueue();
            BlePeripheral.sPeripheralHandler.removeCallbacks(BlePeripheral.this.mCeaseConnectionAttemptAndRetryRunnable);
            BlePeripheral.sPeripheralHandler.removeCallbacks(BlePeripheral.this.mRetryBleConnectionOrDisconnectRunnable);
            BlePeripheral.sPeripheralHandler.removeCallbacks(BlePeripheral.this.discoverServicesRunnable);
            BlePeripheral.sPeripheralHandler.removeCallbacks(BlePeripheral.this.mDisconnectCloseRunnable);
            BlePeripheral.this.onConnectionStateChanged(i, i2);
            if (i2 == 2) {
                AlLog.d("Connected to the device with state: " + BlePeripheral.this.mBleState, new Object[0]);
                if (BlePeripheral.this.customMTUValue > 0) {
                    AlLog.d("Requesting custom MTU size of " + BlePeripheral.this.customMTUValue, new Object[0]);
                    BlePeripheral.this.requestMtu(bluetoothGatt);
                }
                if (BlePeripheral.this.mBleState == BleState.WAITING_CONNECT) {
                    if (i == BlePeripheral.GATT_ERROR) {
                        BlePeripheral.this.tryConnecting();
                        return;
                    }
                    BlePeripheral.this.mBleState = BleState.WAITING_GATT_CONNECT;
                    AlLog.d("Connected to the device: " + BlePeripheral.this.mDevice.getAddress(), new Object[0]);
                    BlePeripheral.this.mConnectionAttemptCounter = 0;
                    BlePeripheral.this.mResetCounter = 0;
                    BlePeripheral.this.mGatt = bluetoothGatt;
                    BlePeripheral.this.tryDiscoveringServices();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                if (i == BlePeripheral.GATT_ERROR) {
                    BlePeripheral.this.mResetCounter++;
                }
                BlePeripheral.this.mBleState = BleState.INITIAL;
                AlLog.d("Disconnected from the device: " + BlePeripheral.this.mDevice.getAddress(), new Object[0]);
                if (BlePeripheral.this.mGatt != null) {
                    AlLog.d("closing Gatt", new Object[0]);
                    BlePeripheral.this.mGatt.close();
                    BlePeripheral.this.mGatt = null;
                }
                if (Arrays.asList(BlePeripheral.sRetryStatusInts).contains(Integer.valueOf(i)) || BlePeripheral.this.mResetCounter == BlePeripheral.this.mRetries) {
                    resetBluetooth();
                    BlePeripheral.this.tryConnectingAgain = false;
                    return;
                }
                BlePeripheral blePeripheral = BlePeripheral.this;
                if (blePeripheral.tryConnectingAgain) {
                    blePeripheral.tryConnecting();
                    return;
                }
                blePeripheral.mConnectionAttemptCounter = 0;
                BlePeripheral.this.mDiscoverServicesCounter = 0;
                BlePeripheral.sPeripheralHandler.postDelayed(BlePeripheral.this.mDisconnectCloseRunnable, 100L);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            AlLog.d(".BluetoothGattCallback.onServicesDiscovered with status: " + i, new Object[0]);
            BlePeripheral.sPeripheralHandler.removeCallbacks(BlePeripheral.this.discoverServicesRunnable);
            if (!BlePeripheral.this.servicesDiscoveredProcessed.compareAndSet(false, true)) {
                AlLog.d("Ignoring duplicate onServicesDiscovered callback", new Object[0]);
                return;
            }
            if (i == 0) {
                BlePeripheral.this.mDiscoverServicesCounter = 0;
                BlePeripheral blePeripheral = BlePeripheral.this;
                blePeripheral.tryConnectingAgain = false;
                blePeripheral.onServicesDiscovered(i);
                return;
            }
            if (i == BlePeripheral.GATT_INTERNAL_ERROR) {
                BlePeripheral.sPeripheralHandler.postDelayed(BlePeripheral.this.mCeaseConnectionAttemptAndRetryRunnable, 0L);
                return;
            }
            BlePeripheral.this.mBleState = BleState.INITIAL;
            if (BlePeripheral.this.mGatt != null) {
                BlePeripheral.this.mGatt.close();
                BlePeripheral.this.mGatt = null;
            }
            BlePeripheral.this.connectFailed(new BleException(BleException.BLE_FAILED_TO_CONNECT, BlePeripheral.BLE_ERROR_CONNECTING));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
            if (BlePeripheral.this.requestQueueEnabled) {
                BlePeripheral.this.nextRequestOnGattCallbackReceived();
            }
            BlePeripheral.this.onDescriptorWrite(bluetoothGattDescriptor, i);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, final BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            this.callbackSent = false;
            if (!BlePeripheral.this.mSynchronizeCallbacks) {
                BlePeripheral.this.onCharacteristicChanged(bluetoothGattCharacteristic);
            } else {
                new Thread(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onCharacteristicChanged$0(bluetoothGattCharacteristic);
                    }
                }).start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCharacteristicChanged$0(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            while (!this.callbackSent) {
                synchronized (BlePeripheral.this.mWriteLockMonitor) {
                    if (!BlePeripheral.this.isWriting) {
                        BlePeripheral.this.onCharacteristicChanged(bluetoothGattCharacteristic);
                        this.callbackSent = true;
                    } else {
                        try {
                            BlePeripheral.this.mWriteLockMonitor.wait();
                        } catch (InterruptedException e) {
                            AlLog.e(e);
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
            if (BlePeripheral.this.requestQueueEnabled) {
                BlePeripheral.this.nextRequestOnGattCallbackReceived();
            }
            synchronized (BlePeripheral.this.mWriteLockMonitor) {
                BlePeripheral.this.isWriting = false;
                BlePeripheral.this.mWriteLockMonitor.notify();
                BlePeripheral.this.onCharacteristicWrite(bluetoothGattCharacteristic, i);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i);
            if (BlePeripheral.this.requestQueueEnabled) {
                BlePeripheral.this.nextRequestOnGattCallbackReceived();
            }
            BlePeripheral.this.onCharacteristicRead(bluetoothGattCharacteristic, i);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
            super.onMtuChanged(bluetoothGatt, i, i2);
            if (BlePeripheral.this.requestQueueEnabled) {
                BlePeripheral.this.nextRequestOnGattCallbackReceived();
            }
            BlePeripheral.this.onMtuChanged(i);
        }
    }

    protected void setCustomMTUValues(int i) {
        this.customMTUValue = i;
    }

    public boolean isConnected() {
        return this.mBleState == BleState.GATT_CONNECTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryDiscoveringServices() {
        AlLog.d("Calling tryDiscoveringServices", new Object[0]);
        this.mDiscoverServicesCounter++;
        BluetoothGatt bluetoothGatt = this.mGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.discoverServices();
        }
        sPeripheralHandler.postDelayed(this.discoverServicesRunnable, ((long) this.mDiscoverServicesCounter) * 3000);
    }

    public void disconnect(boolean z) {
        AlLog.d("BlePeripheral : disconnect", new Object[0]);
        this.tryConnectingAgain = z;
        sPeripheralHandler.postDelayed(this.mRetryBleConnectionOrDisconnectRunnable, ApiErrorConstants.QUERY_PARAMS_MAX_SIZE);
        if (!z) {
            sPeripheralHandler.removeCallbacks(this.mCeaseConnectionAttemptAndRetryRunnable);
            sPeripheralHandler.removeCallbacks(this.discoverServicesRunnable);
        }
        BluetoothGatt bluetoothGatt = this.mGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
        }
    }

    public void stopDataTransfer() {
        this.stopDataTransfer = true;
    }

    public void setCurrentAction(String str) {
        this.currentAction = str;
    }

    protected BluetoothGattCharacteristic getCharacteristic(String str) {
        BluetoothGattService service;
        BluetoothGatt bluetoothGatt = this.mGatt;
        if (bluetoothGatt == null || (service = bluetoothGatt.getService(getGattLookup().getServiceUUID(str))) == null) {
            return null;
        }
        return service.getCharacteristic(getGattLookup().getUUID(str));
    }

    protected boolean writeCharacteristic(String str, byte[] bArr, int i) {
        BluetoothGattService service;
        BluetoothGattCharacteristic characteristic;
        this.isWriting = true;
        AlLog.d("writeCharacteristic:" + str + " with type: " + String.valueOf(i) + " and data: " + HexConverter.bytesToString(bArr), new Object[0]);
        BluetoothGatt bluetoothGatt = this.mGatt;
        if (bluetoothGatt == null || (service = bluetoothGatt.getService(getGattLookup().getServiceUUID(str))) == null || (characteristic = service.getCharacteristic(getGattLookup().getUUID(str))) == null || bArr == null || !characteristic.setValue(bArr)) {
            return false;
        }
        characteristic.setWriteType(i);
        if (this.requestQueueEnabled) {
            return addWriteCharacteristicRequestToQueue(characteristic);
        }
        return this.mGatt.writeCharacteristic(characteristic);
    }

    protected void requestMtu(final BluetoothGatt bluetoothGatt) {
        if (this.requestQueueEnabled) {
            enqueueRequest(new BleRequest(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$requestMtu$1(bluetoothGatt);
                }
            }, BleRequest.RequestType.REQUEST_MTU));
        } else {
            bluetoothGatt.requestMtu(this.customMTUValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestMtu$1(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt.requestMtu(this.customMTUValue)) {
            return;
        }
        closeRequest();
    }

    public boolean writeIndicationDescriptor(String str, boolean z) {
        byte[] bArr;
        byte[] bArr2;
        AlLog.d("writeIndicationDescriptor: %s", str);
        BluetoothGatt bluetoothGatt = this.mGatt;
        if (bluetoothGatt == null) {
            tryConnecting();
            AlLog.d("Failed to writeIndicationDescriptor GATT was NULL.", new Object[0]);
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(getGattLookup().getServiceUUID(str));
        if (service == null) {
            AlLog.d("Failed to writeIndicationDescriptor SERVICE was NULL.", new Object[0]);
            disconnect(true);
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(getGattLookup().getUUID(str));
        if (characteristic == null) {
            AlLog.d("Failed to writeIndicationDescriptor CHARACTERISTIC was NULL.", new Object[0]);
            rediscoverServicesAfterSomeRest();
            return false;
        }
        BluetoothGattDescriptor descriptor = characteristic.getDescriptor(CONFIG_DESCRIPTOR);
        if (descriptor == null) {
            AlLog.d("Failed to writeIndicationDescriptor DESCRIPTOR was NULL.", new Object[0]);
            rediscoverServicesAfterSomeRest();
            return false;
        }
        if (this.requestQueueEnabled) {
            if (Build.VERSION.SDK_INT < 33) {
                if (z) {
                    bArr2 = BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
                } else {
                    bArr2 = new byte[]{0, 0};
                }
                if (!descriptor.setValue(bArr2)) {
                    AlLog.d("Failed to writeIndicationDescriptor DESCRIPTOR ENABLE/DISABLE failed.", new Object[0]);
                    rediscoverServicesAfterSomeRest();
                    return false;
                }
            }
        } else {
            if (z) {
                bArr = BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
            } else {
                bArr = new byte[]{0, 0};
            }
            if (!descriptor.setValue(bArr)) {
                AlLog.d("Failed to writeIndicationDescriptor DESCRIPTOR ENABLE/DISABLE failed.", new Object[0]);
                rediscoverServicesAfterSomeRest();
                return false;
            }
        }
        if (!this.mGatt.setCharacteristicNotification(characteristic, z)) {
            AlLog.d("Failed to writeIndicationDescriptor CHARACTERISTIC'S NOTIFICATION ENABLE/DISABLE failed.", new Object[0]);
            rediscoverServicesAfterSomeRest();
            return false;
        }
        if (this.requestQueueEnabled) {
            if (Build.VERSION.SDK_INT < 33) {
                return addWriteDescriptorRequestToQueue(descriptor);
            }
            return addWriteDescriptorRequestToQueue(descriptor, z ? BluetoothGattDescriptor.ENABLE_INDICATION_VALUE : new byte[]{0, 0});
        }
        return this.mGatt.writeDescriptor(descriptor);
    }

    protected boolean writeNotificationDescriptor(String str, boolean z) {
        byte[] bArr;
        byte[] bArr2;
        AlLog.d("writeNotificationDescriptor: %s", str);
        BluetoothGatt bluetoothGatt = this.mGatt;
        if (bluetoothGatt == null) {
            tryConnecting();
            AlLog.d("Failed to writeNotificationDescriptor GATT was NULL.", new Object[0]);
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(getGattLookup().getServiceUUID(str));
        if (service == null) {
            AlLog.d("Failed to writeNotificationDescriptor SERVICE was NULL.", new Object[0]);
            disconnect(true);
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(getGattLookup().getUUID(str));
        if (characteristic == null) {
            AlLog.d("Failed to writeNotificationDescriptor CHARACTERISTIC was NULL.", new Object[0]);
            rediscoverServicesAfterSomeRest();
            return false;
        }
        BluetoothGattDescriptor descriptor = characteristic.getDescriptor(CONFIG_DESCRIPTOR);
        if (descriptor == null) {
            AlLog.d("Failed to writeNotificationDescriptor DESCRIPTOR was NULL.", new Object[0]);
            rediscoverServicesAfterSomeRest();
            return false;
        }
        if (this.requestQueueEnabled) {
            if (Build.VERSION.SDK_INT < 33) {
                if (z) {
                    bArr2 = BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
                } else {
                    bArr2 = new byte[]{0, 0};
                }
                if (!descriptor.setValue(bArr2)) {
                    AlLog.d("Failed to writeNotificationDescriptor DESCRIPTOR ENABLE/DISABLE failed.", new Object[0]);
                    rediscoverServicesAfterSomeRest();
                    return false;
                }
            }
        } else {
            if (z) {
                bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
            } else {
                bArr = BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
            }
            if (!descriptor.setValue(bArr)) {
                AlLog.d("Failed to writeNotificationDescriptor DESCRIPTOR ENABLE/DISABLE failed.", new Object[0]);
                rediscoverServicesAfterSomeRest();
                return false;
            }
        }
        if (!this.mGatt.setCharacteristicNotification(characteristic, z)) {
            AlLog.d("Failed to writeNotificationDescriptor CHARACTERISTIC'S NOTIFICATION ENABLE/DISABLE failed.", new Object[0]);
            rediscoverServicesAfterSomeRest();
            return false;
        }
        if (this.requestQueueEnabled) {
            if (Build.VERSION.SDK_INT < 33) {
                return addWriteDescriptorRequestToQueue(descriptor);
            }
            return addWriteDescriptorRequestToQueue(descriptor, z ? BluetoothGattDescriptor.ENABLE_INDICATION_VALUE : new byte[]{0, 0});
        }
        return this.mGatt.writeDescriptor(descriptor);
    }

    private void rediscoverServicesAfterSomeRest() {
        try {
            AlLog.d("Rediscovering service after some rest.", new Object[0]);
            sPeripheralHandler.removeCallbacks(this.discoverServicesRunnable);
            Thread.sleep(100L);
            this.mDiscoverServicesCounter = 0;
            this.servicesDiscoveredProcessed.set(false);
            tryDiscoveringServices();
        } catch (Exception e) {
            AlLog.e(e);
            BluetoothGatt bluetoothGatt = this.mGatt;
            if (bluetoothGatt != null) {
                bluetoothGatt.disconnect();
            }
        }
    }

    public String getUUID() {
        BluetoothDevice bluetoothDevice = this.mDevice;
        if (bluetoothDevice != null) {
            return bluetoothDevice.getAddress();
        }
        return null;
    }

    public String getName() {
        BluetoothDevice bluetoothDevice = this.mDevice;
        if (bluetoothDevice != null) {
            return bluetoothDevice.getName();
        }
        return null;
    }

    protected boolean readCharacteristic(String str) {
        AlLog.d(" Calling readCharacteristic for: %s", str);
        BluetoothGattCharacteristic characteristic = getCharacteristic(str);
        if (this.requestQueueEnabled) {
            return characteristic != null && addReadCharacteristicRequestToQueue(characteristic);
        }
        return characteristic != null && this.mGatt.readCharacteristic(characteristic);
    }

    protected void setBleState(BleState bleState) {
        this.mBleState = bleState;
    }

    protected BleState getBleState() {
        return this.mBleState;
    }

    protected Context getContext() {
        return this.mContext;
    }

    protected BluetoothDevice getDevice() {
        return this.mDevice;
    }

    protected BluetoothGatt getGatt() {
        return this.mGatt;
    }

    protected BluetoothGattCallback getGattCallback() {
        return this.mGattCallback;
    }

    protected static Handler getPeripheralHandler() {
        return sPeripheralHandler;
    }

    protected static void setPeripheralHander(Handler handler) {
        sPeripheralHandler = handler;
    }

    protected void onConnectionStateChanged(int i, int i2) {
        AlLog.d(" onConnectionStateChanged ", new Object[0]);
    }

    protected Runnable getRetryBleConnectionOrDisconnectRunnable() {
        return this.mRetryBleConnectionOrDisconnectRunnable;
    }

    protected void requestMtu(final BluetoothGatt bluetoothGatt, final int i) {
        if (this.requestQueueEnabled) {
            enqueueRequest(new BleRequest(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$requestMtu$2(bluetoothGatt, i);
                }
            }, BleRequest.RequestType.REQUEST_MTU));
        } else {
            bluetoothGatt.requestMtu(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestMtu$2(BluetoothGatt bluetoothGatt, int i) {
        if (bluetoothGatt.requestMtu(i)) {
            return;
        }
        AlLog.e("Failed at requestMtu", new Object[0]);
        closeRequest();
    }

    private boolean addWriteCharacteristicRequestToQueue(final BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return enqueueRequest(new BleRequest(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$addWriteCharacteristicRequestToQueue$3(bluetoothGattCharacteristic);
            }
        }, BleRequest.RequestType.WRITE_CHARACTERISTIC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addWriteCharacteristicRequestToQueue$3(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.mGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
            return;
        }
        AlLog.e("Failed at writeCharacteristic", new Object[0]);
        closeRequest();
    }

    private boolean addWriteDescriptorRequestToQueue(final BluetoothGattDescriptor bluetoothGattDescriptor) {
        return enqueueRequest(new BleRequest(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$addWriteDescriptorRequestToQueue$4(bluetoothGattDescriptor);
            }
        }, BleRequest.RequestType.WRITE_DESCRIPTOR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addWriteDescriptorRequestToQueue$4(BluetoothGattDescriptor bluetoothGattDescriptor) {
        if (this.mGatt.writeDescriptor(bluetoothGattDescriptor)) {
            return;
        }
        AlLog.e("Failed at writeDescriptor", new Object[0]);
        closeRequest();
    }

    private boolean addWriteDescriptorRequestToQueue(final BluetoothGattDescriptor bluetoothGattDescriptor, final byte[] bArr) {
        return enqueueRequest(new BleRequest(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$addWriteDescriptorRequestToQueue$5(bluetoothGattDescriptor, bArr);
            }
        }, BleRequest.RequestType.WRITE_DESCRIPTOR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addWriteDescriptorRequestToQueue$5(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        if (this.mGatt.writeDescriptor(bluetoothGattDescriptor, bArr) != 0) {
            AlLog.e("Failed at writeDescriptor", new Object[0]);
            rediscoverServicesAfterSomeRest();
            closeRequest();
        }
    }

    private boolean addReadCharacteristicRequestToQueue(final BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return enqueueRequest(new BleRequest(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$addReadCharacteristicRequestToQueue$6(bluetoothGattCharacteristic);
            }
        }, BleRequest.RequestType.READ_CHARACTERISTIC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addReadCharacteristicRequestToQueue$6(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (bluetoothGattCharacteristic == null || !this.mGatt.readCharacteristic(bluetoothGattCharacteristic)) {
            AlLog.e("Failed at readCharacteristic", new Object[0]);
            closeRequest();
        }
    }

    private boolean enqueueRequest(BleRequest bleRequest) {
        boolean zAdd = this.bleRequestQueue.add(bleRequest);
        AlLog.d("Enqueued request: " + bleRequest.getRequestType().toString(), new Object[0]);
        if (zAdd) {
            nextRequest();
        } else {
            AlLog.e("Adding " + bleRequest.getRequestType().toString() + " failed", new Object[0]);
        }
        return zAdd;
    }

    private void nextRequest() {
        if (this.requestQueueBusy.get()) {
            return;
        }
        if (this.mGatt == null) {
            AlLog.e("mGatt is 'null', clearing the request queue", new Object[0]);
            this.bleRequestQueue.clear();
            this.requestQueueBusy.set(false);
        } else if (this.bleRequestQueue.size() > 0) {
            final BleRequest bleRequestPoll = this.bleRequestQueue.poll();
            if (bleRequestPoll == null) {
                AlLog.e("Request is 'null', aborting the operation", new Object[0]);
                this.requestQueueBusy.set(false);
            } else {
                this.requestQueueBusy.set(true);
                this.bleRequestHandler.post(new Runnable() { // from class: com.allegion.core.operations.BlePeripheral$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlePeripheral.lambda$nextRequest$7(bleRequestPoll);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$nextRequest$7(BleRequest bleRequest) {
        try {
            AlLog.d("Executing request: " + bleRequest.getRequestType().toString(), new Object[0]);
            bleRequest.getRunnable().run();
        } catch (Exception unused) {
            AlLog.e("Error running the request runnable", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nextRequestOnGattCallbackReceived() {
        this.requestQueueBusy.set(false);
        nextRequest();
    }

    private void closeRequest() {
        this.requestQueueBusy.set(false);
        this.bleRequestQueue.poll();
        nextRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQueue() {
        this.requestQueueBusy.set(false);
        this.bleRequestQueue.clear();
    }
}
