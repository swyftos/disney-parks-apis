package com.disney.wdpro.mblecore.manager;

import android.content.Context;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleErrorCode;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.disney.wdpro.mblecore.services.MbleAdvertiserService;
import com.disney.wdpro.mblecore.utils.AdvertisementUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MbleCoreManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b \u0010\u0016J\u0019\u0010!\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b!\u0010\u0016J\u0019\u0010\"\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\"\u0010\u0016J\u0019\u0010#\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b#\u0010\u0016J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u00102R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u00108R\u0016\u00109\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManagerImpl;", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "Landroid/content/Context;", "context", "Lcom/squareup/otto/StickyEventBus;", "stickyEventBus", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "mbleTokenManager", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "mbleDataManager", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "mbleEventPoster", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "mbleUserInfo", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/mblecore/data/MbleTokenManager;Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;Lcom/disney/wdpro/mblecore/events/MbleEventPoster;Lcom/disney/wdpro/mblecore/common/MbleUserInfo;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "", "requestCode", "", "fetchTokensIfNeeded", "(Ljava/lang/Integer;)V", "errorCode", "", "exception", "postError", "(ILjava/lang/Integer;Ljava/lang/Throwable;)V", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager$FetchAndStoreTokenEvent;", "event", "onTokenListFetchedAndStored", "(Lcom/disney/wdpro/mblecore/data/MbleTokenManager$FetchAndStoreTokenEvent;)V", "turnOn", "startAdvertising", "turnOff", "stopAdvertising", "", "isValidTokensAvailable", "()Z", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "getMbleTokenManager", "()Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "getMbleDataManager", "()Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "getMbleEventPoster", "()Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "getMbleUserInfo", "()Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "advertiseAfterTokens", "Z", "requestCodeBeforeFetchCall", "Ljava/lang/Integer;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMbleCoreManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleCoreManagerImpl.kt\ncom/disney/wdpro/mblecore/manager/MbleCoreManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class MbleCoreManagerImpl implements MbleCoreManager {
    private boolean advertiseAfterTokens;
    private final Context context;
    private final MbleCoreLogger mbleCoreLogger;
    private final MbleDataManager mbleDataManager;
    private final MbleEventPoster mbleEventPoster;
    private final MbleTokenManager mbleTokenManager;
    private final MbleUserInfo mbleUserInfo;
    private Integer requestCodeBeforeFetchCall;

    @Inject
    public MbleCoreManagerImpl(Context context, StickyEventBus stickyEventBus, MbleTokenManager mbleTokenManager, MbleDataManager mbleDataManager, MbleEventPoster mbleEventPoster, MbleUserInfo mbleUserInfo, MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickyEventBus, "stickyEventBus");
        Intrinsics.checkNotNullParameter(mbleTokenManager, "mbleTokenManager");
        Intrinsics.checkNotNullParameter(mbleDataManager, "mbleDataManager");
        Intrinsics.checkNotNullParameter(mbleEventPoster, "mbleEventPoster");
        Intrinsics.checkNotNullParameter(mbleUserInfo, "mbleUserInfo");
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
        this.context = context;
        this.mbleTokenManager = mbleTokenManager;
        this.mbleDataManager = mbleDataManager;
        this.mbleEventPoster = mbleEventPoster;
        this.mbleUserInfo = mbleUserInfo;
        this.mbleCoreLogger = mbleCoreLogger;
        stickyEventBus.register(this);
    }

    private final void fetchTokensIfNeeded(Integer requestCode) {
        AdvertisementUtils advertisementUtils = AdvertisementUtils.INSTANCE;
        advertisementUtils.showLog("Initializing Mble Core Module.", this.mbleCoreLogger);
        boolean zIsValidTokensAvailable = isValidTokensAvailable();
        advertisementUtils.showLog("Valid Tokens Avail : " + zIsValidTokensAvailable + ".", this.mbleCoreLogger);
        if (zIsValidTokensAvailable) {
            if (this.advertiseAfterTokens) {
                startAdvertising(requestCode);
            }
        } else {
            String userSwid = this.mbleUserInfo.getUserSwid();
            if (userSwid == null) {
                postError$default(this, MbleErrorCode.INSTANCE.getMBLE_INVALID_SWID_ERROR(), requestCode, null, 4, null);
            } else {
                this.requestCodeBeforeFetchCall = requestCode;
                this.mbleTokenManager.fetchAndStoreToken(userSwid);
            }
        }
    }

    @Subscribe
    public final void onTokenListFetchedAndStored(MbleTokenManager.FetchAndStoreTokenEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AdvertisementUtils.INSTANCE.showLog("Tokens Fetched And Store Event : " + event.isSuccess(), this.mbleCoreLogger);
        if (!event.isSuccess()) {
            Integer errorType = event.getErrorType();
            postError(errorType != null ? errorType.intValue() : MbleErrorCode.INSTANCE.getMBLE_TOKEN_NOT_SAVED_ERROR(), this.requestCodeBeforeFetchCall, event.getThrowable());
            return;
        }
        if (this.advertiseAfterTokens) {
            startAdvertising(this.requestCodeBeforeFetchCall);
        } else {
            MbleCoreManager.MbleTokenFetchEvent mbleTokenFetchEvent = new MbleCoreManager.MbleTokenFetchEvent();
            mbleTokenFetchEvent.setRequestCode(this.requestCodeBeforeFetchCall);
            mbleTokenFetchEvent.setResult(event.getPayload());
            this.mbleEventPoster.postEvent(mbleTokenFetchEvent);
        }
        this.requestCodeBeforeFetchCall = null;
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleCoreManager
    public void turnOn(Integer requestCode) {
        LogInstrumentation.d("MbleCoreManagerImpl", "MBLECore Turn on");
        if (!AdvertisementUtils.INSTANCE.isBluetoothEnabled()) {
            postError$default(this, MbleErrorCode.INSTANCE.getMBLE_BLUETOOTH_NOT_ENABLED_ERROR(), requestCode, null, 4, null);
        } else {
            this.advertiseAfterTokens = true;
            fetchTokensIfNeeded(requestCode);
        }
    }

    public void startAdvertising(Integer requestCode) {
        if (!isValidTokensAvailable()) {
            postError$default(this, MbleErrorCode.INSTANCE.getMBLE_START_ADVERTISING_NOT_ALLOWED_ERROR(), requestCode, null, 4, null);
        } else if (!AdvertisementUtils.INSTANCE.isBluetoothEnabled()) {
            postError$default(this, MbleErrorCode.INSTANCE.getMBLE_BLUETOOTH_NOT_ENABLED_ERROR(), requestCode, null, 4, null);
        } else {
            MbleAdvertiserService.INSTANCE.startService(this.context, requestCode);
        }
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleCoreManager
    public void turnOff(Integer requestCode) {
        this.advertiseAfterTokens = false;
        this.mbleDataManager.clearTokenData();
        stopAdvertising(requestCode);
    }

    public void stopAdvertising(Integer requestCode) {
        MbleAdvertiserService.INSTANCE.stopService(this.context, requestCode);
    }

    public boolean isValidTokensAvailable() {
        String userSwid = this.mbleUserInfo.getUserSwid();
        if (userSwid == null) {
            postError$default(this, MbleErrorCode.INSTANCE.getMBLE_INVALID_SWID_ERROR(), null, null, 4, null);
            return false;
        }
        return this.mbleDataManager.isValidTokensAvailable(userSwid);
    }

    static /* synthetic */ void postError$default(MbleCoreManagerImpl mbleCoreManagerImpl, int i, Integer num, Throwable th, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            th = null;
        }
        mbleCoreManagerImpl.postError(i, num, th);
    }

    private final void postError(int errorCode, Integer requestCode, Throwable exception) {
        MbleEventPoster mbleEventPoster = this.mbleEventPoster;
        MbleCoreManager.MbleStartAdvertisingEvent mbleStartAdvertisingEvent = new MbleCoreManager.MbleStartAdvertisingEvent();
        mbleStartAdvertisingEvent.setErrorCode(Integer.valueOf(errorCode));
        mbleStartAdvertisingEvent.setRequestCode(requestCode);
        mbleStartAdvertisingEvent.setResult(false);
        if (exception != null) {
            mbleStartAdvertisingEvent.setException(exception);
        }
        mbleEventPoster.postEvent(mbleStartAdvertisingEvent);
    }
}
