package com.disney.wdpro.mblecore.manager;

import android.annotation.SuppressLint;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseSettings;
import android.content.Context;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.commons.x;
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
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pn0.d;
import pn0.e;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0004_`a^BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0004\b\u0000\u0010\u00122\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u0013H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010\"J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b1\u00102J'\u00107\u001a\b\u0012\u0004\u0012\u0002040\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u00103\u001a\u00020\u0018H\u0001¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b8\u00102J\u0015\u00109\u001a\b\u0012\u0004\u0012\u0002040\u0014H\u0016¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010M\u001a\u0004\bN\u0010OR\u001c\u0010R\u001a\n Q*\u0004\u0018\u00010P0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u00060WR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006b"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl;", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "mbleDataManager", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "mbleTokenManager", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "mbleUserInfo", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreToggles", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "mbleEventPoster", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;Lcom/disney/wdpro/mblecore/data/MbleTokenManager;Lcom/disney/wdpro/mblecore/common/MbleUserInfo;Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;Lcom/disney/wdpro/mblecore/events/MbleEventPoster;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "T", "Lkotlin/Function0;", "Lcom/disney/wdpro/commons/t;", "block", "wrapExceptions", "(Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/commons/t;", "", "checkTokenValidityOrRefresh", "()Z", "", "requestCode", "errorCode", "", "sendStartAdvertisingErrorEvent", "(Ljava/lang/Integer;I)V", "startChangeTokenScheduler", "()V", "stopTransmitter", "Lorg/altbeacon/beacon/Beacon;", "buildBeacon", "()Lorg/altbeacon/beacon/Beacon;", "Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "event", "resetWithEvent", "(Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;)V", "", "message", "showLog", "(Ljava/lang/String;)V", "isValidUser", "(I)Z", "startAdvertising", "(I)V", "forcePickNewToken", "", "advertiseToken$magic_ble_core_lib_release", "(IZ)Lcom/disney/wdpro/commons/t;", "advertiseToken", "stopAdvertising", "updateAdvertising", "()Lcom/disney/wdpro/commons/t;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "getMbleDataManager", "()Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "getMbleTokenManager", "()Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "getMbleUserInfo", "()Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "getMbleEventPoster", "()Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "Lorg/altbeacon/beacon/b;", "kotlin.jvm.PlatformType", "parser", "Lorg/altbeacon/beacon/b;", "Lpn0/d;", "transmitter", "Lpn0/d;", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$MbleAdvertiseCallback;", "advertiseCallback", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$MbleAdvertiseCallback;", "isAdvertising", "Z", "startAdvertisingRequestCode", "I", "Companion", "ErrorMessageEvent", "ErrorExceptionEvent", "MbleAdvertiseCallback", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMbleAdvertisingManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleAdvertisingManagerImpl.kt\ncom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl\n*L\n1#1,296:1\n85#1,6:297\n*S KotlinDebug\n*F\n+ 1 MbleAdvertisingManagerImpl.kt\ncom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl\n*L\n97#1:297,6\n*E\n"})
public final class MbleAdvertisingManagerImpl implements MbleAdvertisingManager {

    @NotNull
    public static final String ADVERTISE_BEACON_LAYOUT = "m:2-3=0F11,i:2-4,i:5-19,p:20-20";
    public static final int ADVERTISE_DISNEY_MANUFACTURER = 387;

    @NotNull
    private final MbleAdvertiseCallback advertiseCallback;

    @NotNull
    private final Context context;
    private boolean isAdvertising;

    @NotNull
    private final MbleCoreLogger mbleCoreLogger;

    @NotNull
    private final MbleCoreToggles mbleCoreToggles;

    @NotNull
    private final MbleDataManager mbleDataManager;

    @NotNull
    private final MbleEventPoster mbleEventPoster;

    @NotNull
    private final MbleTokenManager mbleTokenManager;

    @NotNull
    private final MbleUserInfo mbleUserInfo;
    private final b parser;
    private int startAdvertisingRequestCode;

    @Nullable
    private d transmitter;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$ErrorExceptionEvent;", "T", "Lcom/disney/wdpro/commons/t;", "", "error", "<init>", "(Ljava/lang/Throwable;)V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ErrorExceptionEvent<T> extends t<T> {
        public ErrorExceptionEvent(@NotNull Throwable th) {
            Intrinsics.checkNotNullParameter(th, "error");
            AdvertisementUtils.INSTANCE.showLog("Exception in MbleAdvertisingManagerImpl: " + th.getMessage());
            setResult(false);
            setException(th);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$ErrorMessageEvent;", "Lcom/disney/wdpro/commons/t;", "", "", "errorMessage", "<init>", "(Ljava/lang/String;)V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ErrorMessageEvent extends t {
        public ErrorMessageEvent(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "errorMessage");
            AdvertisementUtils.INSTANCE.showLog("Error message in MbleAdvertisingManagerImpl: " + str);
            setResult(false);
            setException(new Exception(str));
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl$MbleAdvertiseCallback;", "Landroid/bluetooth/le/AdvertiseCallback;", "<init>", "(Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManagerImpl;)V", "onStartFailure", "", "errorCode", "", "onStartSuccess", "settingsInEffect", "Landroid/bluetooth/le/AdvertiseSettings;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        public void onStartSuccess(@Nullable AdvertiseSettings settingsInEffect) {
            super.onStartSuccess(settingsInEffect);
            MbleAdvertisingManagerImpl.this.showLog("Advertising successfully started");
            MbleAdvertisingManagerImpl mbleAdvertisingManagerImpl = MbleAdvertisingManagerImpl.this;
            MbleCoreManager.MbleStartAdvertisingEvent mbleStartAdvertisingEvent = new MbleCoreManager.MbleStartAdvertisingEvent();
            mbleStartAdvertisingEvent.setRequestCode(Integer.valueOf(MbleAdvertisingManagerImpl.this.startAdvertisingRequestCode));
            mbleStartAdvertisingEvent.setResult(true);
            mbleAdvertisingManagerImpl.resetWithEvent(mbleStartAdvertisingEvent);
        }
    }

    @Inject
    public MbleAdvertisingManagerImpl(@NotNull Context context, @NotNull MbleDataManager mbleDataManager, @NotNull MbleTokenManager mbleTokenManager, @NotNull MbleUserInfo mbleUserInfo, @NotNull MbleCoreToggles mbleCoreToggles, @NotNull MbleEventPoster mbleEventPoster, @NotNull MbleCoreLogger mbleCoreLogger) {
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
        this.parser = new b().w(ADVERTISE_BEACON_LAYOUT);
        this.advertiseCallback = new MbleAdvertiseCallback();
        this.startAdvertisingRequestCode = -1;
    }

    public static /* synthetic */ t advertiseToken$magic_ble_core_lib_release$default(MbleAdvertisingManagerImpl mbleAdvertisingManagerImpl, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return mbleAdvertisingManagerImpl.advertiseToken$magic_ble_core_lib_release(i, z);
    }

    private final Beacon buildBeacon() {
        MbleDataManager.UnusedTokenEvent randomUnusedToken = this.mbleDataManager.getRandomUnusedToken();
        this.mbleEventPoster.postEvent(randomUnusedToken);
        showLog("Build Advertise Data token response : " + randomUnusedToken.isSuccess());
        if (!randomUnusedToken.isSuccess()) {
            return null;
        }
        String string = e.e(987393L, 3).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object payload = randomUnusedToken.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        String str = (String) MapsKt.getValue((Map) payload, "token");
        int i = Integer.parseInt(StringsKt.takeLast(str, 2), CharsKt.checkRadix(16));
        String strDropLast = StringsKt.dropLast(str, 2);
        showLog("Advertisement data idString: " + string);
        showLog("Advertisement data token: " + ((HashMap) randomUnusedToken.getPayload()).get("token"));
        showLog("Advertisement data fakePower: " + i);
        showLog("Advertisement data payload: " + strDropLast);
        return new Beacon.b().d(ADVERTISE_DISNEY_MANUFACTURER).b(string).c(str).e(i).a();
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

    private final boolean isValidUser(int requestCode) {
        String userSwid = this.mbleUserInfo.getUserSwid();
        if (userSwid != null && this.mbleDataManager.isValidUser(userSwid)) {
            return true;
        }
        sendStartAdvertisingErrorEvent(Integer.valueOf(requestCode), MbleErrorCode.INSTANCE.getMBLE_INVALID_SWID_ERROR());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetWithEvent(MbleBaseEvent event) {
        this.mbleEventPoster.postEvent(event);
        this.startAdvertisingRequestCode = -1;
    }

    private final void sendStartAdvertisingErrorEvent(Integer requestCode, int errorCode) {
        MbleEventPoster mbleEventPoster = this.mbleEventPoster;
        MbleCoreManager.MbleStartAdvertisingEvent mbleStartAdvertisingEvent = new MbleCoreManager.MbleStartAdvertisingEvent();
        mbleStartAdvertisingEvent.setRequestCode(requestCode);
        mbleStartAdvertisingEvent.setErrorCode(Integer.valueOf(errorCode));
        mbleEventPoster.postEvent(mbleStartAdvertisingEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLog(String message) {
        AdvertisementUtils.INSTANCE.showLog(message, this.mbleCoreLogger);
    }

    private final void startChangeTokenScheduler() {
        int updateTokenTimePeriodMins = this.mbleCoreToggles.getUpdateTokenTimePeriodMins();
        showLog("Update Token Time Period is " + updateTokenTimePeriodMins + ".");
        if (updateTokenTimePeriodMins > 0) {
            MbleAdvertisingScheduler.INSTANCE.schedule(this.context, x.N(updateTokenTimePeriodMins));
        } else {
            MbleAdvertisingScheduler.Companion.schedule$default(MbleAdvertisingScheduler.INSTANCE, this.context, 0L, 2, null);
        }
    }

    private final void stopTransmitter() {
        showLog("Stopping transmitter.");
        try {
            d dVar = this.transmitter;
            if (dVar != null) {
                dVar.j();
            }
        } catch (Exception e) {
            showLog("Exception while trying to stop advertising : " + e.getMessage());
        }
    }

    private final <T> t<T> wrapExceptions(Function0<? extends t<T>> block) {
        try {
            return (t) block.invoke();
        } catch (Exception e) {
            showLog("Uncaught exception in MbleAdvertisingManagerImpl: " + e.getMessage());
            return new ErrorExceptionEvent(e);
        }
    }

    @SuppressLint({"MissingPermission"})
    @NotNull
    public final synchronized t advertiseToken$magic_ble_core_lib_release(int requestCode, boolean forcePickNewToken) {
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
                d dVar = new d(this.context, this.parser);
                this.transmitter = dVar;
                dVar.f(1);
                dVar.g(3);
                if (dVar.d()) {
                    dVar.j();
                    this.isAdvertising = false;
                }
                if (!this.isAdvertising) {
                    dVar.i(beaconBuildBeacon, this.advertiseCallback);
                    this.isAdvertising = true;
                }
                return new t() { // from class: com.disney.wdpro.mblecore.manager.MbleAdvertisingManagerImpl$advertiseToken$1$2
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

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final MbleCoreLogger getMbleCoreLogger() {
        return this.mbleCoreLogger;
    }

    @NotNull
    public final MbleCoreToggles getMbleCoreToggles() {
        return this.mbleCoreToggles;
    }

    @NotNull
    public final MbleDataManager getMbleDataManager() {
        return this.mbleDataManager;
    }

    @NotNull
    public final MbleEventPoster getMbleEventPoster() {
        return this.mbleEventPoster;
    }

    @NotNull
    public final MbleTokenManager getMbleTokenManager() {
        return this.mbleTokenManager;
    }

    @NotNull
    public final MbleUserInfo getMbleUserInfo() {
        return this.mbleUserInfo;
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleAdvertisingManager
    public void startAdvertising(int requestCode) {
        advertiseToken$magic_ble_core_lib_release(requestCode, false);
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
    @NotNull
    public t updateAdvertising() {
        return advertiseToken$magic_ble_core_lib_release(-1, true);
    }
}
