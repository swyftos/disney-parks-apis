package com.disney.wdpro.mblecore.data;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.disney.wdpro.mblecore.api.VmmsManager;
import com.disney.wdpro.mblecore.api.model.VmmsTokenListResponse;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleErrorCode;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.utils.AdvertisementUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MbleTokenManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/mblecore/data/MbleTokenManagerImpl;", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/mblecore/api/VmmsManager;", "vmmsManager", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "mbleDataManager", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/mblecore/api/VmmsManager;Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "", "isNetworkAvailable", "(Landroid/content/Context;)Z", "", "swid", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager$FetchAndStoreTokenEvent;", "fetchAndStoreToken", "(Ljava/lang/String;)Lcom/disney/wdpro/mblecore/data/MbleTokenManager$FetchAndStoreTokenEvent;", "fetchAndStoreTokenSynchronously", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/mblecore/api/VmmsManager;", "getVmmsManager", "()Lcom/disney/wdpro/mblecore/api/VmmsManager;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "getMbleDataManager", "()Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleTokenManagerImpl implements MbleTokenManager {
    private final Context context;
    private final MbleCoreLogger mbleCoreLogger;
    private final MbleDataManager mbleDataManager;
    private final VmmsManager vmmsManager;

    @Inject
    public MbleTokenManagerImpl(Context context, VmmsManager vmmsManager, MbleDataManager mbleDataManager, MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vmmsManager, "vmmsManager");
        Intrinsics.checkNotNullParameter(mbleDataManager, "mbleDataManager");
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
        this.context = context;
        this.vmmsManager = vmmsManager;
        this.mbleDataManager = mbleDataManager;
        this.mbleCoreLogger = mbleCoreLogger;
    }

    @Override // com.disney.wdpro.mblecore.data.MbleTokenManager
    public MbleTokenManager.FetchAndStoreTokenEvent fetchAndStoreToken(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        return fetchAndStoreTokenSynchronously(swid);
    }

    @Override // com.disney.wdpro.mblecore.data.MbleTokenManager
    public MbleTokenManager.FetchAndStoreTokenEvent fetchAndStoreTokenSynchronously(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        MbleTokenManager.FetchAndStoreTokenEvent fetchAndStoreTokenEvent = new MbleTokenManager.FetchAndStoreTokenEvent();
        if (!isNetworkAvailable(this.context)) {
            fetchAndStoreTokenEvent.setErrorType(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_TOKEN_NOT_FETCHED_ERROR()));
            fetchAndStoreTokenEvent.setException(new Exception("Failed to fetch and store tokens due to lack of network availability"));
            AdvertisementUtils.INSTANCE.showLog("IsNetworkAvailable: Network NOT Available. Will Not FetchAndStoreToken.", this.mbleCoreLogger);
            return fetchAndStoreTokenEvent;
        }
        VmmsManager.FetchTokenEvent fetchTokenEventFetchTokenList = this.vmmsManager.fetchTokenList(swid);
        if (!fetchTokenEventFetchTokenList.isSuccess()) {
            fetchAndStoreTokenEvent.setErrorType(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_TOKEN_NOT_FETCHED_ERROR()));
            Throwable throwable = fetchTokenEventFetchTokenList.getThrowable();
            if (throwable != null) {
                AdvertisementUtils.INSTANCE.showLog("Tokens Fetched Event Error : " + throwable.getMessage(), this.mbleCoreLogger);
                fetchAndStoreTokenEvent.setException(throwable);
                return fetchAndStoreTokenEvent;
            }
        } else {
            VmmsTokenListResponse vmmsTokenListResponse = (VmmsTokenListResponse) fetchTokenEventFetchTokenList.getPayload();
            if (vmmsTokenListResponse != null) {
                if (vmmsTokenListResponse.getBleIdList().isEmpty()) {
                    fetchAndStoreTokenEvent.setErrorType(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_TOKEN_NOT_FETCHED_ERROR()));
                    fetchAndStoreTokenEvent.setException(new Exception("Failed to fetch and store tokens due to empty BLE ID List"));
                    return fetchAndStoreTokenEvent;
                }
                MbleDataManager.SaveTokenIdListEvent saveTokenIdListEventSaveTokenIdList = this.mbleDataManager.saveTokenIdList(vmmsTokenListResponse.getBleIdList(), Long.valueOf(vmmsTokenListResponse.getExpirationTTL()), Long.valueOf(vmmsTokenListResponse.getDropTTL()), swid);
                AdvertisementUtils advertisementUtils = AdvertisementUtils.INSTANCE;
                advertisementUtils.showLog("Token List Saved : " + saveTokenIdListEventSaveTokenIdList.isSuccess(), this.mbleCoreLogger);
                if (!saveTokenIdListEventSaveTokenIdList.isSuccess()) {
                    fetchAndStoreTokenEvent.setErrorType(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_TOKEN_NOT_SAVED_ERROR()));
                    Throwable throwable2 = saveTokenIdListEventSaveTokenIdList.getThrowable();
                    if (throwable2 != null) {
                        advertisementUtils.showLog("Token List Save Error : " + throwable2.getMessage(), this.mbleCoreLogger);
                        fetchAndStoreTokenEvent.setException(throwable2);
                    }
                } else {
                    fetchAndStoreTokenEvent.setResult(MapsKt.hashMapOf(TuplesKt.to("tokens", CollectionsKt.joinToString$default(vmmsTokenListResponse.getBleIdList(), null, null, null, 0, null, null, 63, null)), TuplesKt.to("lastFetch", this.mbleDataManager.getLastFetchPeriodInHours()), TuplesKt.to("dropTTL", AdvertisementUtils.timestampToDateTime$default(advertisementUtils, vmmsTokenListResponse.getDropTTL(), null, 2, null)), TuplesKt.to("expirationTTL", AdvertisementUtils.timestampToDateTime$default(advertisementUtils, vmmsTokenListResponse.getExpirationTTL(), null, 2, null))));
                }
            }
            fetchAndStoreTokenEvent.setResult(true);
            return fetchAndStoreTokenEvent;
        }
        return fetchAndStoreTokenEvent;
    }

    private final boolean isNetworkAvailable(Context context) {
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            AdvertisementUtils.INSTANCE.showLog("IsNetworkAvailable: Network NOT Available, No ActiveNetwork.", this.mbleCoreLogger);
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            AdvertisementUtils.INSTANCE.showLog("IsNetworkAvailable: Network NOT Available, Failed to Get Network Capabilities for Network=(" + activeNetwork + ")", this.mbleCoreLogger);
            return false;
        }
        if (networkCapabilities.hasCapability(16)) {
            return true;
        }
        AdvertisementUtils.INSTANCE.showLog("IsNetworkAvailable: Network NOT Available, NET_CAPABILITY_VALIDATED Capability Missing. Network=(" + activeNetwork + "); Capabilities=(" + networkCapabilities + ")", this.mbleCoreLogger);
        return false;
    }
}
