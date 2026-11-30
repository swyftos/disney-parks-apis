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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)H\u0007J\u0017\u0010*\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010&J\u0017\u0010+\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010&J\u0017\u0010,\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010&J\u0017\u0010-\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010&J\b\u0010.\u001a\u00020\u001fH\u0016J\u0017\u0010/\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0002\u0010&J+\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010!2\n\b\u0002\u00102\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0002\u00104R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\"¨\u00065"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManagerImpl;", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "context", "Landroid/content/Context;", "stickyEventBus", "Lcom/squareup/otto/StickyEventBus;", "mbleTokenManager", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "mbleDataManager", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "mbleEventPoster", "Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "mbleUserInfo", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/mblecore/data/MbleTokenManager;Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;Lcom/disney/wdpro/mblecore/events/MbleEventPoster;Lcom/disney/wdpro/mblecore/common/MbleUserInfo;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "getContext", "()Landroid/content/Context;", "getMbleTokenManager", "()Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "getMbleDataManager", "()Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "getMbleEventPoster", "()Lcom/disney/wdpro/mblecore/events/MbleEventPoster;", "getMbleUserInfo", "()Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "advertiseAfterTokens", "", "requestCodeBeforeFetchCall", "", "Ljava/lang/Integer;", "fetchTokensIfNeeded", "", "requestCode", "(Ljava/lang/Integer;)V", "onTokenListFetchedAndStored", "event", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager$FetchAndStoreTokenEvent;", "turnOn", "startAdvertising", "turnOff", "stopAdvertising", "isValidTokensAvailable", "fetchTokens", "postError", "errorCode", "exception", "", "(ILjava/lang/Integer;Ljava/lang/Throwable;)V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMbleCoreManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleCoreManagerImpl.kt\ncom/disney/wdpro/mblecore/manager/MbleCoreManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class MbleCoreManagerImpl implements MbleCoreManager {
    private boolean advertiseAfterTokens;

    @NotNull
    private final Context context;

    @NotNull
    private final MbleCoreLogger mbleCoreLogger;

    @NotNull
    private final MbleDataManager mbleDataManager;

    @NotNull
    private final MbleEventPoster mbleEventPoster;

    @NotNull
    private final MbleTokenManager mbleTokenManager;

    @NotNull
    private final MbleUserInfo mbleUserInfo;

    @Nullable
    private Integer requestCodeBeforeFetchCall;

    @Inject
    public MbleCoreManagerImpl(@NotNull Context context, @NotNull StickyEventBus stickyEventBus, @NotNull MbleTokenManager mbleTokenManager, @NotNull MbleDataManager mbleDataManager, @NotNull MbleEventPoster mbleEventPoster, @NotNull MbleUserInfo mbleUserInfo, @NotNull MbleCoreLogger mbleCoreLogger) {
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

    static /* synthetic */ void postError$default(MbleCoreManagerImpl mbleCoreManagerImpl, int i, Integer num, Throwable th, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            th = null;
        }
        mbleCoreManagerImpl.postError(i, num, th);
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleCoreManager
    public void fetchTokens(@Nullable Integer requestCode) {
        this.advertiseAfterTokens = false;
        fetchTokensIfNeeded(requestCode);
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

    @Override // com.disney.wdpro.mblecore.manager.MbleCoreManager
    public boolean isValidTokensAvailable() {
        String userSwid = this.mbleUserInfo.getUserSwid();
        if (userSwid != null) {
            return this.mbleDataManager.isValidTokensAvailable(userSwid);
        }
        postError$default(this, MbleErrorCode.INSTANCE.getMBLE_INVALID_SWID_ERROR(), null, null, 4, null);
        return false;
    }

    @Subscribe
    public final void onTokenListFetchedAndStored(@NotNull MbleTokenManager.FetchAndStoreTokenEvent event) {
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
    public void startAdvertising(@Nullable Integer requestCode) {
        if (!isValidTokensAvailable()) {
            postError$default(this, MbleErrorCode.INSTANCE.getMBLE_START_ADVERTISING_NOT_ALLOWED_ERROR(), requestCode, null, 4, null);
        } else if (AdvertisementUtils.INSTANCE.isBluetoothEnabled()) {
            MbleAdvertiserService.INSTANCE.startService(this.context, requestCode);
        } else {
            postError$default(this, MbleErrorCode.INSTANCE.getMBLE_BLUETOOTH_NOT_ENABLED_ERROR(), requestCode, null, 4, null);
        }
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleCoreManager
    public void stopAdvertising(@Nullable Integer requestCode) {
        MbleAdvertiserService.INSTANCE.stopService(this.context, requestCode);
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleCoreManager
    public void turnOff(@Nullable Integer requestCode) {
        this.advertiseAfterTokens = false;
        this.mbleDataManager.clearTokenData();
        stopAdvertising(requestCode);
    }

    @Override // com.disney.wdpro.mblecore.manager.MbleCoreManager
    public void turnOn(@Nullable Integer requestCode) {
        LogInstrumentation.d("MbleCoreManagerImpl", "MBLECore Turn on");
        if (!AdvertisementUtils.INSTANCE.isBluetoothEnabled()) {
            postError$default(this, MbleErrorCode.INSTANCE.getMBLE_BLUETOOTH_NOT_ENABLED_ERROR(), requestCode, null, 4, null);
        } else {
            this.advertiseAfterTokens = true;
            fetchTokensIfNeeded(requestCode);
        }
    }
}
