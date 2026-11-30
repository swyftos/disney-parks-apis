package com.assaabloy.mobilekeys.api.ble;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.b.u;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class BleSessionReport {
    private static final String LINE_SEPARATOR;
    private static final Log4KeysLogger LOGGER;
    private static final String MESSAGE_INLINE_SEPARATOR = " # ";
    private static final String RECEIVED_PREFIX = "phone <- reader";
    private static final String SENT_PREFIX = "phone -> reader";
    private int connectionAttempts;
    private SessionState disconnectState;
    private final OpeningTriggerAction openingRequest;
    private u readerDisconnectCode;
    private long startTime = 0;
    private long lastEventTime = 0;
    private OpeningStatus openingStatus = OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED;
    private TIMEOUT_TYPE readerTimeoutType = TIMEOUT_TYPE.NONE;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.BleSessionReport$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType;

        static {
            int[] iArr = new int[com.assaabloy.mobilekeys.api.ble.b.a.d.c.c.values().length];
            $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType = iArr;
            try {
                iArr[com.assaabloy.mobilekeys.api.ble.b.a.d.c.c.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType[com.assaabloy.mobilekeys.api.ble.b.a.d.c.c.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType[com.assaabloy.mobilekeys.api.ble.b.a.d.c.c.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType[com.assaabloy.mobilekeys.api.ble.b.a.d.c.c.b.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum TIMEOUT_TYPE {
        NONE,
        READER_APDU,
        READER_FRAGMENT,
        READER_BLE
    }

    static {
        Intrinsics.checkNotNullParameter(BleSessionReport.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {BleSessionReport.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 42 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) (4770 - Gravity.getAbsoluteGravity(0, 0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            LOGGER = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            LINE_SEPARATOR = System.getProperty("line.separator");
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public BleSessionReport(OpeningTriggerAction openingTriggerAction) {
        this.openingRequest = openingTriggerAction;
        String readerAddress = openingTriggerAction.getReaderAddress();
        StringBuilder sb = new StringBuilder("======== Start BLe session with device ");
        sb.append(readerAddress);
        sb.append(" ========");
        logMessage(sb.toString());
    }

    private void logMessage(String str) {
        LOGGER.info("BLE Session: {}{}", MESSAGE_INLINE_SEPARATOR, str);
    }

    public void fragmentReceived(byte[] bArr) {
        logEvent(String.format("%s [%d] %s", RECEIVED_PREFIX, Integer.valueOf(bArr.length), HexUtils.toHex(bArr)));
    }

    public SessionState getDisconnectState() {
        return this.disconnectState;
    }

    public OpeningTriggerAction getOpeningRequest() {
        return this.openingRequest;
    }

    public OpeningStatus getOpeningStatus() {
        return this.openingStatus;
    }

    public u getReaderDisconnectCode() {
        return this.readerDisconnectCode;
    }

    public TIMEOUT_TYPE getReaderTimeoutType() {
        return this.readerTimeoutType;
    }

    public String getReport() {
        StringBuilder sb = new StringBuilder(toString());
        String str = LINE_SEPARATOR;
        sb.append(str);
        sb.append("Connection attempts remaining: ");
        sb.append(this.connectionAttempts);
        if (this.openingStatus != null) {
            sb.append(str);
            sb.append("Opening status: ");
            sb.append(this.openingStatus);
        }
        if (this.disconnectState != null) {
            sb.append(str);
            sb.append("Disconnect state: ");
            sb.append(this.disconnectState);
        }
        if (this.readerDisconnectCode != null) {
            sb.append(str);
            sb.append("PeripheralDevice code: ");
            sb.append(this.readerDisconnectCode);
        }
        sb.append(str);
        sb.append("PeripheralDevice Timeout type: ");
        sb.append(this.readerTimeoutType);
        return sb.toString();
    }

    public void logEvent(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.startTime == 0) {
            this.startTime = jElapsedRealtime;
            this.lastEventTime = jElapsedRealtime;
        }
        long j = jElapsedRealtime - this.startTime;
        long j2 = jElapsedRealtime - this.lastEventTime;
        StringBuilder sb = new StringBuilder("Event: ");
        sb.append(str);
        sb.append(", duration: ");
        sb.append(j);
        sb.append("ms, delta: ");
        sb.append(j2);
        sb.append("ms");
        logMessage(sb.toString());
        this.lastEventTime = jElapsedRealtime;
    }

    public void onClose() {
        OpeningTriggerAction openingTriggerAction = this.openingRequest;
        String readerAddress = openingTriggerAction != null ? openingTriggerAction.getReaderAddress() : "N/A";
        StringBuilder sb = new StringBuilder("======== End BLe session with device ");
        sb.append(readerAddress);
        sb.append(" ========");
        logMessage(sb.toString());
    }

    public void onConnect(int i) {
        this.connectionAttempts = i;
        StringBuilder sb = new StringBuilder("Connect to device: ");
        sb.append(this.openingRequest.getReaderAddress());
        sb.append(", attempt: ");
        sb.append(i);
        logEvent(sb.toString());
    }

    public void onDisconnect(SessionState sessionState) {
        this.disconnectState = sessionState;
        StringBuilder sb = new StringBuilder("Disconnecting from device, with ");
        sb.append(this.connectionAttempts);
        sb.append(" connections attempts remaining, reader close code: ");
        sb.append(this.readerDisconnectCode);
        logEvent(sb.toString());
    }

    public void onEotReceived(u uVar) {
        this.openingStatus = uVar.b;
        this.readerDisconnectCode = uVar;
    }

    public void onTimeout(com.assaabloy.mobilekeys.api.ble.b.a.d.c.c cVar) {
        int i = AnonymousClass1.$SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType[cVar.ordinal()];
        if (i == 1) {
            this.readerTimeoutType = TIMEOUT_TYPE.READER_APDU;
        } else if (i == 2) {
            this.readerTimeoutType = TIMEOUT_TYPE.READER_FRAGMENT;
        } else if (i == 3 || i == 4) {
            this.readerTimeoutType = TIMEOUT_TYPE.READER_BLE;
        }
        this.openingStatus = OpeningStatus.TIMED_OUT;
        StringBuilder sb = new StringBuilder("Timeout: ");
        sb.append(cVar.name());
        logEvent(sb.toString());
    }

    public void sendingFragment(byte[] bArr) {
        logEvent(String.format("%s [%d] %s", SENT_PREFIX, Integer.valueOf(bArr != null ? bArr.length : 0), HexUtils.toHex(bArr)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Session # ");
        sb.append(this.openingRequest);
        return sb.toString();
    }

    public void onClose(OpeningStatus openingStatus) {
        this.openingStatus = openingStatus;
        logEvent("Closing with opening status: ".concat(String.valueOf(openingStatus)));
    }
}
