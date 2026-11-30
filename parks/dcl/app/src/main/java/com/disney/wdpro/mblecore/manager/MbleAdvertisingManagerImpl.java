package com.disney.wdpro.mblecore.manager;

import android.annotation.SuppressLint;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseSettings;
import android.content.Context;
import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.common.MbleErrorCode;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.events.MbleBaseEvent;
import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.disney.wdpro.mblecore.services.MbleAdvertisingScheduler;
import com.disney.wdpro.mblecore.utils.AdvertisementUtils;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.HashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.BeaconTransmitter;
import org.altbeacon.beacon.Identifier;

/* JADX INFO: compiled from: MbleAdvertisingManagerImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0004Z[\\YBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00182\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b+\u0010,J'\u00102\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010-\u001a\u00020\u0012H\u0001¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b3\u0010,J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010M\u001a\n L*\u0004\u0018\u00010K0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010S\u001a\u00060RR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006]"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl;", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "mbleDataManager", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "mbleTokenManager", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "mbleUserInfo", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreToggles", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "mbleEventPoster", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;Lcom/disney/wdpro/mblecore/data/MbleTokenManager;Lcom/disney/wdpro/mblecore/common/MbleUserInfo;Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;Lcom/disney/wdpro/mblecore/events/MbleEventPoster;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "", "checkTokenValidityOrRefresh", "()Z", "", "requestCode", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "sendStartAdvertisingErrorEvent", "(Ljava/lang/Integer;I)V", "startChangeTokenScheduler", "()V", "stopTransmitter", "Lorg/altbeacon/beacon/Beacon;", "buildBeacon", "()Lorg/altbeacon/beacon/Beacon;", "Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "event", "resetWithEvent", "(Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;)V", "", "message", "showLog", "(Ljava/lang/String;)V", "isValidUser", "(I)Z", "startAdvertising", "(I)V", "forcePickNewToken", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "advertiseToken$magic_ble_core_lib_release", "(IZ)Lcom/disney/wdpro/commons/ResponseEvent;", "advertiseToken", "stopAdvertising", "updateAdvertising", "()Lcom/disney/wdpro/commons/ResponseEvent;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "getMbleDataManager", "()Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "getMbleTokenManager", "()Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "getMbleUserInfo", "()Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "getMbleEventPoster", "()Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "Lorg/altbeacon/beacon/BeaconParser;", "kotlin.jvm.PlatformType", "parser", "Lorg/altbeacon/beacon/BeaconParser;", "Lorg/altbeacon/beacon/BeaconTransmitter;", "transmitter", "Lorg/altbeacon/beacon/BeaconTransmitter;", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$MbleAdvertiseCallback;", "advertiseCallback", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$MbleAdvertiseCallback;", "isAdvertising", "Z", "startAdvertisingRequestCode", "I", "Companion", "ErrorMessageEvent", "ErrorExceptionEvent", "MbleAdvertiseCallback", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@SourceDebugExtension({"SMAP\nMbleAdvertisingManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleAdvertisingManagerImpl.kt\ncom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl\n*L\n1#1,296:1\n85#1,6:297\n*S KotlinDebug\n*F\n+ 1 MbleAdvertisingManagerImpl.kt\ncom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl\n*L\n97#1:297,6\n*E\n"})
public final class MbleAdvertisingManagerImpl implements MbleAdvertisingManager {
    private final MbleAdvertiseCallback advertiseCallback;
    private final Context context;
    private boolean isAdvertising;
    private final MbleCoreLogger mbleCoreLogger;
    private final MbleCoreToggles mbleCoreToggles;
    private final MbleDataManager mbleDataManager;
    private final MbleEventPoster mbleEventPoster;
    private final MbleTokenManager mbleTokenManager;
    private final MbleUserInfo mbleUserInfo;
    private final BeaconParser parser;
    private int startAdvertisingRequestCode;
    private BeaconTransmitter transmitter;

    @Inject
    public MbleAdvertisingManagerImpl(Context context, MbleDataManager mbleDataManager, MbleTokenManager mbleTokenManager, MbleUserInfo mbleUserInfo, MbleCoreToggles mbleCoreToggles, MbleEventPoster mbleEventPoster, MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mbleDataManager, "mbleDataManager");
        Intrinsics.checkNotNullParameter(mbleTokenManager, "mbleTokenManager");
        Intrinsics.checkNotNullParameter(mbleUserInfo, "mbleUserInfo");
        Intrinsics.checkNotNullParameter(mbleCoreToggles, "mbleCoreToggles");
        Intrinsics.checkNotNullParameter(mbleEventPoster, "mbleEventPoster");
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
        this.context = context;
        this.mbleDataManager = mbleDataManager;
        this.mbleTokenManager = mbleTokenManager;
        this.mbleUserInfo = mbleUserInfo;
        this.mbleCoreToggles = mbleCoreToggles;
        this.mbleEventPoster = mbleEventPoster;
        this.mbleCoreLogger = mbleCoreLogger;
        this.parser = new BeaconParser().setBeaconLayout("m:2-3=0F11,i:2-4,i:5-19,p:20-20");
        this.advertiseCallback = new MbleAdvertiseCallback();
        this.startAdvertisingRequestCode = -1;
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleAdvertisingManager
    public void startAdvertising(int requestCode) {
        advertiseToken$magic_ble_core_lib_release(requestCode, false);
    }

    /* JADX INFO: compiled from: MbleAdvertisingManagerImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$ErrorMessageEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "errorMessage", "", "<init>", "(Ljava/lang/String;)V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ErrorMessageEvent extends ResponseEvent {
        public ErrorMessageEvent(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            AdvertisementUtils.INSTANCE.showLog("Error message in MbleAdvertisingManagerImpl: " + errorMessage);
            setResult(false);
            setException(new Exception(errorMessage));
        }
    }

    /* JADX INFO: compiled from: MbleAdvertisingManagerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$ErrorExceptionEvent;", "T", "Lcom/disney/wdpro/commons/ResponseEvent;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ErrorExceptionEvent<T> extends ResponseEvent<T> {
        public ErrorExceptionEvent(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            AdvertisementUtils.INSTANCE.showLog("Exception in MbleAdvertisingManagerImpl: " + error.getMessage());
            setResult(false);
            setException(error);
        }
    }

    @SuppressLint({"MissingPermission"})
    public final synchronized ResponseEvent advertiseToken$magic_ble_core_lib_release(int requestCode, boolean forcePickNewToken) {
        try {
            showLog("StartAdvertising Force pick : " + forcePickNewToken + ", ReqCode: " + requestCode + ", isAdvertising: " + this.isAdvertising);
            if (!isValidUser(requestCode)) {
                stopAdvertising(requestCode);
                return new ErrorMessageEvent("User not authenticated: stopAdvertising.");
            }
            if (!AdvertisementUtils.INSTANCE.isBluetoothEnabled()) {
                stopAdvertising(requestCode);
                return new ErrorMessageEvent("Bluetooth Not Enabled: stopAdvertising");
            }
            checkTokenValidityOrRefresh();
            if (!MbleAdvertisingScheduler.INSTANCE.isScheduled()) {
                startChangeTokenScheduler();
            }
            Beacon beaconBuildBeacon = buildBeacon();
            if (beaconBuildBeacon == null) {
                sendStartAdvertisingErrorEvent(Integer.valueOf(requestCode), MbleErrorCode.INSTANCE.getMBLE_ADVERTISING_NO_DATA_ERROR());
                return new ErrorMessageEvent("No new token data to advertise : " + this.isAdvertising);
            }
            try {
                if (this.startAdvertisingRequestCode == -1) {
                    this.startAdvertisingRequestCode = requestCode;
                }
                BeaconTransmitter beaconTransmitter = new BeaconTransmitter(this.context, this.parser);
                this.transmitter = beaconTransmitter;
                beaconTransmitter.setAdvertiseMode(1);
                beaconTransmitter.setAdvertiseTxPowerLevel(3);
                if (beaconTransmitter.isStarted()) {
                    beaconTransmitter.stopAdvertising();
                    this.isAdvertising = false;
                }
                if (!this.isAdvertising) {
                    beaconTransmitter.startAdvertising(beaconBuildBeacon, this.advertiseCallback);
                    this.isAdvertising = true;
                }
                return new ResponseEvent() { // from class: com.disney.wdpro.mblecore.manager.MbleAdvertisingManagerImpl$advertiseToken$1$2
                    @Override // com.disney.wdpro.commons.ResponseEvent
                    public boolean isSuccess() {
                        return true;
                    }
                };
            } catch (Exception e) {
                MbleCoreManager.MbleStartAdvertisingEvent mbleStartAdvertisingEvent = new MbleCoreManager.MbleStartAdvertisingEvent();
                mbleStartAdvertisingEvent.setRequestCode(Integer.valueOf(requestCode));
                mbleStartAdvertisingEvent.setErrorCode(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_ADVERTISING_FAILED_ERROR()));
                resetWithEvent(mbleStartAdvertisingEvent);
                return new ErrorMessageEvent("Exception while trying to start advertising: " + e.getMessage());
            }
        } catch (Exception e2) {
            showLog("Uncaught exception in MbleAdvertisingManagerImpl: " + e2.getMessage());
            return new ErrorExceptionEvent(e2);
        }
    }

    private final boolean checkTokenValidityOrRefresh() {
        String userSwid = this.mbleUserInfo.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        if (this.mbleDataManager.isValidTokensAvailable(userSwid)) {
            return true;
        }
        if (this.mbleDataManager.isValidUser(userSwid)) {
            return this.mbleTokenManager.fetchAndStoreTokenSynchronously(userSwid).isSuccess();
        }
        return false;
    }

    private final void sendStartAdvertisingErrorEvent(Integer requestCode, int errorCode) {
        MbleEventPoster mbleEventPoster = this.mbleEventPoster;
        MbleCoreManager.MbleStartAdvertisingEvent mbleStartAdvertisingEvent = new MbleCoreManager.MbleStartAdvertisingEvent();
        mbleStartAdvertisingEvent.setRequestCode(requestCode);
        mbleStartAdvertisingEvent.setErrorCode(Integer.valueOf(errorCode));
        mbleEventPoster.postEvent(mbleStartAdvertisingEvent);
    }

    private final void startChangeTokenScheduler() {
        int updateTokenTimePeriodMins = this.mbleCoreToggles.getUpdateTokenTimePeriodMins();
        showLog("Update Token Time Period is " + updateTokenTimePeriodMins + ".");
        if (updateTokenTimePeriodMins > 0) {
            MbleAdvertisingScheduler.INSTANCE.schedule(this.context, Time.minutes(updateTokenTimePeriodMins));
        } else {
            MbleAdvertisingScheduler.Companion.schedule$default(MbleAdvertisingScheduler.INSTANCE, this.context, 0L, 2, null);
        }
    }

    private final void stopTransmitter() {
        showLog("Stopping transmitter.");
        try {
            BeaconTransmitter beaconTransmitter = this.transmitter;
            if (beaconTransmitter != null) {
                beaconTransmitter.stopAdvertising();
            }
        } catch (Exception e) {
            showLog("Exception while trying to stop advertising : " + e.getMessage());
        }
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleAdvertisingManager
    public void stopAdvertising(int requestCode) {
        showLog("Stop Advertising Callback : " + this.advertiseCallback);
        MbleAdvertisingScheduler.INSTANCE.cancel(this.context);
        stopTransmitter();
        MbleCoreManager.MbleStopAdvertisingEvent mbleStopAdvertisingEvent = new MbleCoreManager.MbleStopAdvertisingEvent();
        mbleStopAdvertisingEvent.setResult(true);
        mbleStopAdvertisingEvent.setRequestCode(Integer.valueOf(requestCode));
        this.mbleEventPoster.postEvent(mbleStopAdvertisingEvent);
        this.isAdvertising = false;
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleAdvertisingManager
    public ResponseEvent updateAdvertising() {
        return advertiseToken$magic_ble_core_lib_release(-1, true);
    }

    private final Beacon buildBeacon() {
        MbleDataManager.UnusedTokenEvent randomUnusedToken = this.mbleDataManager.getRandomUnusedToken();
        this.mbleEventPoster.postEvent(randomUnusedToken);
        showLog("Build Advertise Data token response : " + randomUnusedToken.isSuccess());
        if (!randomUnusedToken.isSuccess()) {
            return null;
        }
        String string = Identifier.fromLong(987393L, 3).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        HashMap<String, String> payload = randomUnusedToken.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        String str = (String) MapsKt.getValue(payload, "token");
        int i = Integer.parseInt(StringsKt.takeLast(str, 2), CharsKt.checkRadix(16));
        String strDropLast = StringsKt.dropLast(str, 2);
        showLog("Advertisement data idString: " + string);
        showLog("Advertisement data token: " + ((Object) randomUnusedToken.getPayload().get("token")));
        showLog("Advertisement data fakePower: " + i);
        showLog("Advertisement data payload: " + strDropLast);
        return new Beacon.Builder().setManufacturer(387).setId1(string).setId2(str).setTxPower(i).build();
    }

    /* JADX INFO: compiled from: MbleAdvertisingManagerImpl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$MbleAdvertiseCallback;", "Landroid/bluetooth/le/AdvertiseCallback;", "<init>", "(Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl;)V", "onStartFailure", "", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "onStartSuccess", "settingsInEffect", "Landroid/bluetooth/le/AdvertiseSettings;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class MbleAdvertiseCallback extends AdvertiseCallback {
        public MbleAdvertiseCallback() {
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int errorCode) {
            super.onStartFailure(errorCode);
            MbleAdvertisingManagerImpl.this.showLog("Advertising failed " + errorCode);
            MbleAdvertisingManagerImpl mbleAdvertisingManagerImpl = MbleAdvertisingManagerImpl.this;
            MbleCoreManager.MbleStartAdvertisingEvent mbleStartAdvertisingEvent = new MbleCoreManager.MbleStartAdvertisingEvent();
            MbleAdvertisingManagerImpl mbleAdvertisingManagerImpl2 = MbleAdvertisingManagerImpl.this;
            mbleStartAdvertisingEvent.setErrorCode(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_ADVERTISING_FAILED_ERROR()));
            mbleStartAdvertisingEvent.setErrorMessage("Advertising failed with error code: " + errorCode);
            mbleStartAdvertisingEvent.setRequestCode(Integer.valueOf(mbleAdvertisingManagerImpl2.startAdvertisingRequestCode));
            mbleAdvertisingManagerImpl.resetWithEvent(mbleStartAdvertisingEvent);
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings settingsInEffect) {
            super.onStartSuccess(settingsInEffect);
            MbleAdvertisingManagerImpl.this.showLog("Advertising successfully started");
            MbleAdvertisingManagerImpl mbleAdvertisingManagerImpl = MbleAdvertisingManagerImpl.this;
            MbleCoreManager.MbleStartAdvertisingEvent mbleStartAdvertisingEvent = new MbleCoreManager.MbleStartAdvertisingEvent();
            mbleStartAdvertisingEvent.setRequestCode(Integer.valueOf(MbleAdvertisingManagerImpl.this.startAdvertisingRequestCode));
            mbleStartAdvertisingEvent.setResult(true);
            mbleAdvertisingManagerImpl.resetWithEvent(mbleStartAdvertisingEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetWithEvent(MbleBaseEvent event) {
        this.mbleEventPoster.postEvent(event);
        this.startAdvertisingRequestCode = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLog(String message) {
        AdvertisementUtils.INSTANCE.showLog(message, this.mbleCoreLogger);
    }

    private final boolean isValidUser(int requestCode) {
        String userSwid = this.mbleUserInfo.getUserSwid();
        if (userSwid != null && this.mbleDataManager.isValidUser(userSwid)) {
            return true;
        }
        sendStartAdvertisingErrorEvent(Integer.valueOf(requestCode), MbleErrorCode.INSTANCE.getMBLE_INVALID_SWID_ERROR());
        return false;
    }
}
