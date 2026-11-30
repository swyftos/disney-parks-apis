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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mblecore/data/MbleTokenManagerImpl;", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager;", "context", "Landroid/content/Context;", "vmmsManager", "Lcom/disney/wdpro/mblecore/api/VmmsManager;", "mbleDataManager", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/mblecore/api/VmmsManager;Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "getContext", "()Landroid/content/Context;", "getVmmsManager", "()Lcom/disney/wdpro/mblecore/api/VmmsManager;", "getMbleDataManager", "()Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "fetchAndStoreToken", "Lcom/disney/wdpro/mblecore/data/MbleTokenManager$FetchAndStoreTokenEvent;", "swid", "", "fetchAndStoreTokenSynchronously", "isNetworkAvailable", "", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleTokenManagerImpl implements MbleTokenManager {

    @NotNull
    private final Context context;

    @NotNull
    private final MbleCoreLogger mbleCoreLogger;

    @NotNull
    private final MbleDataManager mbleDataManager;

    @NotNull
    private final VmmsManager vmmsManager;

    @Inject
    public MbleTokenManagerImpl(@NotNull Context context, @NotNull VmmsManager vmmsManager, @NotNull MbleDataManager mbleDataManager, @NotNull MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vmmsManager, "vmmsManager");
        Intrinsics.checkNotNullParameter(mbleDataManager, "mbleDataManager");
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
        this.context = context;
        this.vmmsManager = vmmsManager;
        this.mbleDataManager = mbleDataManager;
        this.mbleCoreLogger = mbleCoreLogger;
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

    @Override // com.disney.wdpro.mblecore.data.MbleTokenManager
    @NotNull
    public MbleTokenManager.FetchAndStoreTokenEvent fetchAndStoreToken(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        return fetchAndStoreTokenSynchronously(swid);
    }

    @Override // com.disney.wdpro.mblecore.data.MbleTokenManager
    @NotNull
    public MbleTokenManager.FetchAndStoreTokenEvent fetchAndStoreTokenSynchronously(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        MbleTokenManager.FetchAndStoreTokenEvent fetchAndStoreTokenEvent = new MbleTokenManager.FetchAndStoreTokenEvent();
        if (!isNetworkAvailable(this.context)) {
            fetchAndStoreTokenEvent.setErrorType(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_TOKEN_NOT_FETCHED_ERROR()));
            fetchAndStoreTokenEvent.setException(new Exception("Failed to fetch and store tokens due to lack of network availability"));
            AdvertisementUtils.INSTANCE.showLog("IsNetworkAvailable: Network NOT Available. Will Not FetchAndStoreToken.", this.mbleCoreLogger);
            return fetchAndStoreTokenEvent;
        }
        VmmsManager.FetchTokenEvent fetchTokenEventFetchTokenList = this.vmmsManager.fetchTokenList(swid);
        if (fetchTokenEventFetchTokenList.isSuccess()) {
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
                if (saveTokenIdListEventSaveTokenIdList.isSuccess()) {
                    fetchAndStoreTokenEvent.setResult(MapsKt.hashMapOf(new Pair[]{TuplesKt.to("tokens", CollectionsKt.joinToString$default(vmmsTokenListResponse.getBleIdList(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)), TuplesKt.to("lastFetch", this.mbleDataManager.getLastFetchPeriodInHours()), TuplesKt.to("dropTTL", AdvertisementUtils.timestampToDateTime$default(advertisementUtils, vmmsTokenListResponse.getDropTTL(), null, 2, null)), TuplesKt.to("expirationTTL", AdvertisementUtils.timestampToDateTime$default(advertisementUtils, vmmsTokenListResponse.getExpirationTTL(), null, 2, null))}));
                } else {
                    fetchAndStoreTokenEvent.setErrorType(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_TOKEN_NOT_SAVED_ERROR()));
                    Throwable throwable = saveTokenIdListEventSaveTokenIdList.getThrowable();
                    if (throwable != null) {
                        advertisementUtils.showLog("Token List Save Error : " + throwable.getMessage(), this.mbleCoreLogger);
                        fetchAndStoreTokenEvent.setException(throwable);
                    }
                }
            }
            fetchAndStoreTokenEvent.setResult(true);
            return fetchAndStoreTokenEvent;
        }
        fetchAndStoreTokenEvent.setErrorType(Integer.valueOf(MbleErrorCode.INSTANCE.getMBLE_TOKEN_NOT_FETCHED_ERROR()));
        Throwable throwable2 = fetchTokenEventFetchTokenList.getThrowable();
        if (throwable2 != null) {
            AdvertisementUtils.INSTANCE.showLog("Tokens Fetched Event Error : " + throwable2.getMessage(), this.mbleCoreLogger);
            fetchAndStoreTokenEvent.setException(throwable2);
            return fetchAndStoreTokenEvent;
        }
        return fetchAndStoreTokenEvent;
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
    public final VmmsManager getVmmsManager() {
        return this.vmmsManager;
    }
}
