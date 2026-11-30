package com.assaabloy.mobilekeys.api.ble;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.lang.reflect.InvocationTargetException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.ααδδδδα;
import νεββρλνλοϕγώγθθ.κϐϐκκϐϐ;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σύσσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class BleSessionReport {
    private static final String MESSAGE_INLINE_SEPARATOR = " # ";
    private static final String RECEIVED_PREFIX = "phone <- reader";
    private static final String SENT_PREFIX = "phone -> reader";
    private int connectionAttempts;
    private SessionState disconnectState;
    private final OpeningTriggerAction openingRequest;
    private κϐϐκκϐϐ readerDisconnectCode;
    private static final Logger LOGGER = LoggerFactory.getLogger(BleSessionReport.class);
    private static final String LINE_SEPARATOR = System.getProperty("line.separator");
    private long startTime = 0;
    private long lastEventTime = 0;
    private OpeningStatus openingStatus = OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED;
    private TIMEOUT_TYPE readerTimeoutType = TIMEOUT_TYPE.NONE;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.BleSessionReport$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType;

        static {
            int[] iArr = new int[ααδδδδα.values().length];
            $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType = iArr;
            try {
                iArr[ααδδδδα.њњ045A045A045Aњњ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType[ααδδδδα.њ045A045A045A045Aњњ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType[ααδδδδα.њњњњњ045Aњ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$profile$seoslockprofile$timer$TimeoutType[ααδδδδα.њ045Aњњњ045Aњ.ordinal()] = 4;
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

    public BleSessionReport(OpeningTriggerAction openingTriggerAction) {
        this.openingRequest = openingTriggerAction;
        logMessage("======== Start BLe session with device " + openingTriggerAction.getReaderAddress() + " ========");
    }

    private void logMessage(String str) {
    }

    public void fragmentReceived(byte[] bArr) throws Throwable {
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

    public κϐϐκκϐϐ getReaderDisconnectCode() {
        return this.readerDisconnectCode;
    }

    public TIMEOUT_TYPE getReaderTimeoutType() {
        return this.readerTimeoutType;
    }

    public String getReport() {
        StringBuilder sb = new StringBuilder(toString());
        String str = LINE_SEPARATOR;
        sb.append(str).append("Connection attempts remaining: ").append(this.connectionAttempts);
        if (this.openingStatus != null) {
            sb.append(str).append("Opening status: ").append(this.openingStatus);
        }
        if (this.disconnectState != null) {
            sb.append(str).append("Disconnect state: ").append(this.disconnectState);
        }
        if (this.readerDisconnectCode != null) {
            sb.append(str).append("PeripheralDevice code: ").append(this.readerDisconnectCode);
        }
        sb.append(str).append("PeripheralDevice Timeout type: ").append(this.readerTimeoutType);
        return sb.toString();
    }

    public void logEvent(String str) throws Throwable {
        try {
            long jLongValue = ((Long) Class.forName(χχχχξχχ.ЏЏ040FЏ040F040F040F("%3*972.x;@{\"IDF8A\u0018BF;D", (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682824), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831683002), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079835)))).getMethod(χχχχξχχ.ЏЏ040FЏ040F040F040F("IQGW[NN=QNZcY^W", (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317472), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317690), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317492)), new Class[0]).invoke(null, new Object[0])).longValue();
            if (this.startTime == 0) {
                this.startTime = jLongValue;
                this.lastEventTime = jLongValue;
            }
            logMessage("Event: " + str + ", duration: " + (jLongValue - this.startTime) + "ms, delta: " + (jLongValue - this.lastEventTime) + "ms");
            this.lastEventTime = jLongValue;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public void onClose() {
        OpeningTriggerAction openingTriggerAction = this.openingRequest;
        logMessage("======== End BLe session with device " + (openingTriggerAction != null ? openingTriggerAction.getReaderAddress() : "N/A") + " ========");
    }

    public void onClose(OpeningStatus openingStatus) throws Throwable {
        this.openingStatus = openingStatus;
        logEvent("Closing with opening status: " + openingStatus);
    }

    public void onConnect(int i) throws Throwable {
        this.connectionAttempts = i;
        logEvent(GeneratedOutlineSupport.outline1("Connect to device: ").append(this.openingRequest.getReaderAddress()).append(", attempt: ").append(i).toString());
    }

    public void onDisconnect(SessionState sessionState) throws Throwable {
        this.disconnectState = sessionState;
        logEvent(GeneratedOutlineSupport.outline1("Disconnecting from device, with ").append(this.connectionAttempts).append(" connections attempts remaining, reader close code: ").append(this.readerDisconnectCode).toString());
    }

    public void onEotReceived(κϐϐκκϐϐ r2) {
        this.openingStatus = r2.НН041D041D041D041D041D();
        this.readerDisconnectCode = r2;
    }

    public void onTimeout(ααδδδδα r3) throws Throwable {
        TIMEOUT_TYPE timeout_type;
        int iOrdinal = r3.ordinal();
        if (iOrdinal == 0) {
            timeout_type = TIMEOUT_TYPE.READER_APDU;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2 || iOrdinal == 3) {
                    timeout_type = TIMEOUT_TYPE.READER_BLE;
                }
                this.openingStatus = OpeningStatus.TIMED_OUT;
                logEvent(GeneratedOutlineSupport.outline1("Timeout: ").append(r3.name()).toString());
            }
            timeout_type = TIMEOUT_TYPE.READER_FRAGMENT;
        }
        this.readerTimeoutType = timeout_type;
        this.openingStatus = OpeningStatus.TIMED_OUT;
        logEvent(GeneratedOutlineSupport.outline1("Timeout: ").append(r3.name()).toString());
    }

    public void sendingFragment(byte[] bArr) throws Throwable {
        logEvent(String.format("%s [%d] %s", SENT_PREFIX, Integer.valueOf(bArr != null ? bArr.length : 0), HexUtils.toHex(bArr)));
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("Session # ").append(this.openingRequest).toString();
    }
}
