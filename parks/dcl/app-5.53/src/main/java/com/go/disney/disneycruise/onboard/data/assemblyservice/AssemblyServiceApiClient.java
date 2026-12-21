package com.go.disney.disneycruise.onboard.data.assemblyservice;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.data.guest.model.GuestCapabilities;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsScope;
import com.go.disney.disneycruise.onboard.model.AcceptanceResponse;
import com.go.disney.disneycruise.onboard.model.AssemblyStationCheckInRequestBody;
import com.go.disney.disneycruise.onboard.model.DisneyUnchartedAdventureLearnMore;
import com.go.disney.disneycruise.onboard.model.LearnMoreResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandFirmwareUpdateResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandGuidePageResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandLandingPageResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import com.go.disney.disneycruise.onboard.model.MusterDrillLandingPageResponse;
import com.go.disney.disneycruise.onboard.model.MusterDrillStation;
import com.go.disney.disneycruise.onboard.model.PartySelectRequestBody;
import com.go.disney.disneycruise.onboard.model.RecognitionModel;
import com.go.disney.disneycruise.onboard.model.TransactionalPin;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.onboard.model.folio.FolioResponse;
import com.go.disney.disneycruise.onboard.model.folio.GratuityAddRequest;
import com.go.disney.disneycruise.onboard.model.folio.GratuityAddResponse;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsRequest;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.onboard.model.more.MoreScreenContent;
import com.go.disney.disneycruise.onboard.model.paymentmethod.ResponsePaymentMethodModel;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import java.net.UnknownHostException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: AssemblyServiceApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardCommonsScope
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 W2\u00020\u0001:\u0001WB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010\u0011\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fJ\u001c\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fJ$\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fJ\u001c\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fJ\u0014\u0010\u001b\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000fJ\u0014\u0010\u001d\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000fJ\u001c\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fJ\u0014\u0010!\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\"0\u000fJ\u0014\u0010#\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020$0\u000fJ\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0086@¢\u0006\u0002\u0010(J\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0&2\u0006\u0010*\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010+J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020-0&H\u0086@¢\u0006\u0002\u0010(J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020/0&H\u0086@¢\u0006\u0002\u0010(J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u0002000&2\u0006\u00101\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010+J\u001c\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\"0\u000fJ\u001e\u00104\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002050\u000f2\b\u00106\u001a\u0004\u0018\u00010\u0015J\u0014\u00107\u001a\b\u0012\u0004\u0012\u0002080&H\u0086@¢\u0006\u0002\u0010(J\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020:0&H\u0086@¢\u0006\u0002\u0010(J$\u0010;\u001a\b\u0012\u0004\u0012\u00020<0&2\u0006\u0010=\u001a\u00020\u00152\u0006\u0010>\u001a\u00020?H\u0086@¢\u0006\u0002\u0010@J\u0014\u0010A\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020B0\u000fJ\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020D0&H\u0086@¢\u0006\u0002\u0010(J\u001c\u0010E\u001a\u00020\r2\u0006\u0010F\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\"0\u000fJ\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020H0&H\u0086@¢\u0006\u0002\u0010(J\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020\"0&2\u0006\u0010F\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010+J\"\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\u00152\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0\u000fJ$\u0010N\u001a\b\u0012\u0004\u0012\u00020\"0&2\u0006\u0010K\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010PJ\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\"0&2\u0006\u0010R\u001a\u00020SH\u0086@¢\u0006\u0002\u0010TJ\u0014\u0010U\u001a\b\u0012\u0004\u0012\u00020V0&H\u0086@¢\u0006\u0002\u0010(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "configBaseProxy", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;Lcom/go/disney/disneycruise/network/RetrofitHelper;Lcom/go/disney/disneycruise/cache/GuestData;)V", "fetchHomeScreenContentInfo", "", "callback", "Lretrofit2/Callback;", "Lcom/go/disney/disneycruise/home/HomeScreenContent;", "fetchVirtualGuestServicesContacts", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo;", "getVirtualQueue", "queueName", "", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "joinQueue", "partySelectRequestBody", "Lcom/go/disney/disneycruise/onboard/model/PartySelectRequestBody;", "leaveQueue", "getRotationalDiningLearnMore", "Lcom/go/disney/disneycruise/onboard/model/LearnMoreResponse;", "fetchMusterDrillContent", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation;", "checkInMusterDrill", "stationCode", "getGuestFolioDownload", "Lokhttp3/ResponseBody;", "fetchAssemblyDrillContent", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;", "fetchAssemblyMagicBandGuideContent", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadMagicBandUpdateFile", "fileUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAssemblyMagicBandPlusContent", "Lcom/go/disney/disneycruise/onboard/model/MagicBandLandingPageResponse;", "fetchAssemblyMagicBandPlusFirmwareUpdate", "Lcom/go/disney/disneycruise/onboard/model/MagicBandFirmwareUpdateResponse;", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "url", "downloadAssemblyModel", "modelUrl", "fetchDownloadModelInfo", "Lcom/go/disney/disneycruise/onboard/model/RecognitionModel;", "etag", "getFolioOrders", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioResponse;", "getMoreScreenContent", "Lcom/go/disney/disneycruise/onboard/model/more/MoreScreenContent;", "addGratuity", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityAddResponse;", "orderId", "gratuityAddRequest", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityAddRequest;", "(Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/GratuityAddRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestCapabilities", "Lcom/go/disney/disneycruise/onboard/data/guest/model/GuestCapabilities;", "getMinorPermissions", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "createPin", "pin", "getPaymentMethod", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/ResponsePaymentMethodModel;", "validatePin", "getAcceptance", "acceptanceName", "", "Lcom/go/disney/disneycruise/onboard/model/AcceptanceResponse;", "setAcceptance", "acceptanceState", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setMinorPermissions", "childPermissionsRequest", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDisneyUnchartedAdventureLearnMore", "Lcom/go/disney/disneycruise/onboard/model/DisneyUnchartedAdventureLearnMore;", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AssemblyServiceApiClient {
    public static final String PATH_PARAM_ACCEPTANCE_NAME = "{acceptance-name}";
    public static final String PATH_PARAM_ACCEPTANCE_STATE = "{acceptance-state}";
    public static final String PATH_PARAM_ORDER_ID = "{orderId}";
    public static final String PATH_PARAM_QUEUE_NAME = "{queueName}";
    private final ConfigBaseProxy configBaseProxy;
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    @Inject
    public AssemblyServiceApiClient(RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, GuestData guestData) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(configBaseProxy, "configBaseProxy");
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.remoteConfig = remoteConfig;
        this.configBaseProxy = configBaseProxy;
        this.retrofitHelper = retrofitHelper;
        this.guestData = guestData;
    }

    public final void fetchHomeScreenContentInfo(Callback<HomeScreenContent> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String homeScreenEndpointPath = this.remoteConfig.getHomeScreenEndpointPath();
        Intrinsics.checkNotNullExpressionValue(homeScreenEndpointPath, "getHomeScreenEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.getHomeScreenContentInfo(homeScreenEndpointPath, authorizationHeaderValue).enqueue(callback);
    }

    public final void fetchVirtualGuestServicesContacts(Callback<VirtualGuestServicesInfo> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String guestServicesContactsInfoEndpointPath = this.remoteConfig.getGuestServicesContactsInfoEndpointPath();
        Intrinsics.checkNotNullExpressionValue(guestServicesContactsInfoEndpointPath, "getGuestServicesContactsInfoEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.getVirtualGuestServiceContacts(guestServicesContactsInfoEndpointPath, authorizationHeaderValue).enqueue(callback);
    }

    public final void getVirtualQueue(String queueName, Callback<VirtualQueue> callback) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String strReplaceUrlPlaceholderWithActualValue = RestUtils.replaceUrlPlaceholderWithActualValue(this.remoteConfig.getVirtualQueueStateEndpoint(), PATH_PARAM_QUEUE_NAME, queueName);
        Intrinsics.checkNotNullExpressionValue(strReplaceUrlPlaceholderWithActualValue, "replaceUrlPlaceholderWithActualValue(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.getVirtualQueue(strReplaceUrlPlaceholderWithActualValue, authorizationHeaderValue).enqueue(callback);
    }

    public final void joinQueue(String queueName, PartySelectRequestBody partySelectRequestBody, Callback<Unit> callback) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(partySelectRequestBody, "partySelectRequestBody");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String strReplaceUrlPlaceholderWithActualValue = RestUtils.replaceUrlPlaceholderWithActualValue(this.remoteConfig.getVirtualQueueStateEndpoint(), PATH_PARAM_QUEUE_NAME, queueName);
        Intrinsics.checkNotNullExpressionValue(strReplaceUrlPlaceholderWithActualValue, "replaceUrlPlaceholderWithActualValue(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.joinQueue(strReplaceUrlPlaceholderWithActualValue, authorizationHeaderValue, partySelectRequestBody).enqueue(callback);
    }

    public final void leaveQueue(String queueName, Callback<Unit> callback) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String strReplaceUrlPlaceholderWithActualValue = RestUtils.replaceUrlPlaceholderWithActualValue(this.remoteConfig.getVirtualQueueStateEndpoint(), PATH_PARAM_QUEUE_NAME, queueName);
        Intrinsics.checkNotNullExpressionValue(strReplaceUrlPlaceholderWithActualValue, "replaceUrlPlaceholderWithActualValue(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.leaveQueue(strReplaceUrlPlaceholderWithActualValue, authorizationHeaderValue).enqueue(callback);
    }

    public final void getRotationalDiningLearnMore(Callback<LearnMoreResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String rotationalDiningLearnMore = this.remoteConfig.getRotationalDiningLearnMore();
        Intrinsics.checkNotNullExpressionValue(rotationalDiningLearnMore, "getRotationalDiningLearnMore(...)");
        assemblyServiceApiService.getRotationalDiningLearnMore(rotationalDiningLearnMore).enqueue(callback);
    }

    public final void fetchMusterDrillContent(Callback<MusterDrillStation> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String musterDrillStationEndpointPath = this.remoteConfig.getMusterDrillStationEndpointPath();
        Intrinsics.checkNotNullExpressionValue(musterDrillStationEndpointPath, "getMusterDrillStationEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.fetchMusterDrillContent(musterDrillStationEndpointPath, authorizationHeaderValue).enqueue(callback);
    }

    public final void checkInMusterDrill(String stationCode, Callback<Unit> callback) {
        Intrinsics.checkNotNullParameter(stationCode, "stationCode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String musterAssemblyCheckInEndpointPath = this.remoteConfig.getMusterAssemblyCheckInEndpointPath();
        Intrinsics.checkNotNullExpressionValue(musterAssemblyCheckInEndpointPath, "getMusterAssemblyCheckInEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.checkInMusterDill(musterAssemblyCheckInEndpointPath, authorizationHeaderValue, new AssemblyStationCheckInRequestBody(stationCode)).enqueue(callback);
    }

    public final void getGuestFolioDownload(Callback<ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String guestFolioDownloadEndpointPath = this.remoteConfig.getGuestFolioDownloadEndpointPath();
        Intrinsics.checkNotNullExpressionValue(guestFolioDownloadEndpointPath, "getGuestFolioDownloadEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.getGuestFolioDownload(guestFolioDownloadEndpointPath, authorizationHeaderValue).enqueue(callback);
    }

    public final void fetchAssemblyDrillContent(Callback<MusterDrillLandingPageResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String musterAssemblyDrillEndpointPath = this.remoteConfig.getMusterAssemblyDrillEndpointPath();
        Intrinsics.checkNotNullExpressionValue(musterAssemblyDrillEndpointPath, "getMusterAssemblyDrillEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.fetchAssemblyDrillContent(musterAssemblyDrillEndpointPath, authorizationHeaderValue).enqueue(callback);
    }

    public final Object fetchAssemblyMagicBandGuideContent(Continuation<? super Response<MagicBandGuidePageResponse>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String magicBandGuideEndpointPath = this.remoteConfig.getMagicBandGuideEndpointPath();
        Intrinsics.checkNotNullExpressionValue(magicBandGuideEndpointPath, "getMagicBandGuideEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.fetchAssemblyMagicBandGuideContent(magicBandGuideEndpointPath, authorizationHeaderValue, continuation);
    }

    public final Object downloadMagicBandUpdateFile(String str, Continuation<? super Response<ResponseBody>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.fetchAssemblyMagicBandFirmwareUpdateFile(str, authorizationHeaderValue, continuation);
    }

    public final Object fetchAssemblyMagicBandPlusContent(Continuation<? super Response<MagicBandLandingPageResponse>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String magicBandManageDetailsEndpointPath = this.remoteConfig.getMagicBandManageDetailsEndpointPath();
        Intrinsics.checkNotNullExpressionValue(magicBandManageDetailsEndpointPath, "getMagicBandManageDetailsEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.fetchAssemblyMagicBandContent(magicBandManageDetailsEndpointPath, authorizationHeaderValue, continuation);
    }

    public final Object fetchAssemblyMagicBandPlusFirmwareUpdate(Continuation<? super Response<MagicBandFirmwareUpdateResponse>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String magicBandFirmwareUpdateEndpointPath = this.remoteConfig.getMagicBandFirmwareUpdateEndpointPath();
        Intrinsics.checkNotNullExpressionValue(magicBandFirmwareUpdateEndpointPath, "getMagicBandFirmwareUpdateEndpointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.fetchAssemblyMagicBandFirmwareUpdate(magicBandFirmwareUpdateEndpointPath, authorizationHeaderValue, continuation);
    }

    public final Object fetchAssemblyMagicBandPlusFirmwareUpdate(String str, Continuation<? super Response<MagicBandUpdateMediaInformationResponse>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(AssemblyServiceApiService.class);
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.fetchAssemblyMagicBandUpdateMediaInformation(str, authorizationHeaderValue, continuation);
    }

    public final void downloadAssemblyModel(String modelUrl, Callback<ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(modelUrl, "modelUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((AssemblyServiceApiService) RetrofitHelper.createBasicService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class)).downloadAssemblyModel(modelUrl).enqueue(callback);
    }

    public final void fetchDownloadModelInfo(Callback<RecognitionModel> callback, String etag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String assemblyAssetsRecognitionModelPath = this.remoteConfig.getAssemblyAssetsRecognitionModelPath();
        if (assemblyAssetsRecognitionModelPath == null || StringsKt.isBlank(assemblyAssetsRecognitionModelPath)) {
            return;
        }
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) RetrofitHelper.createBasicService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String assemblyAssetsRecognitionModelPath2 = this.remoteConfig.getAssemblyAssetsRecognitionModelPath();
        Intrinsics.checkNotNullExpressionValue(assemblyAssetsRecognitionModelPath2, "getAssemblyAssetsRecognitionModelPath(...)");
        assemblyServiceApiService.fetchDownloadModelInfo(assemblyAssetsRecognitionModelPath2, etag).enqueue(callback);
    }

    public final Object getFolioOrders(Continuation<? super Response<FolioResponse>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String folioOrderEndpoint = this.remoteConfig.getFolioOrderEndpoint();
        Intrinsics.checkNotNullExpressionValue(folioOrderEndpoint, "getFolioOrderEndpoint(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.getFolioOrders(folioOrderEndpoint, authorizationHeaderValue, continuation);
    }

    public final Object getMoreScreenContent(Continuation<? super Response<MoreScreenContent>> continuation) throws UnknownHostException {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String moreScreenContentEndpoint = this.remoteConfig.getMoreScreenContentEndpoint();
        Intrinsics.checkNotNullExpressionValue(moreScreenContentEndpoint, "getMoreScreenContentEndpoint(...)");
        return assemblyServiceApiService.getMoreScreenContent(moreScreenContentEndpoint, this.guestData.isAuthenticated() ? RestUtils.getAuthorizationHeaderValue(this.guestData.getToken()) : null, continuation);
    }

    public final Object addGratuity(String str, GratuityAddRequest gratuityAddRequest, Continuation<? super Response<GratuityAddResponse>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String strReplaceUrlPlaceholderWithActualValue = RestUtils.replaceUrlPlaceholderWithActualValue(this.remoteConfig.getFolioOrderGratuitiesEndpoint(), PATH_PARAM_ORDER_ID, str);
        Intrinsics.checkNotNullExpressionValue(strReplaceUrlPlaceholderWithActualValue, "replaceUrlPlaceholderWithActualValue(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.addFolioOrderGratuities(strReplaceUrlPlaceholderWithActualValue, authorizationHeaderValue, gratuityAddRequest, continuation);
    }

    public final void getGuestCapabilities(Callback<GuestCapabilities> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String guestCapabilitiesEndPointPath = this.remoteConfig.getGuestCapabilitiesEndPointPath();
        Intrinsics.checkNotNullExpressionValue(guestCapabilitiesEndPointPath, "getGuestCapabilitiesEndPointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.getGuestCapabilities(guestCapabilitiesEndPointPath, authorizationHeaderValue).enqueue(callback);
    }

    public final Object getMinorPermissions(Continuation<? super Response<MinorPermissionContentInfo>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String minorPermissionsEndPointPath = this.remoteConfig.getMinorPermissionsEndPointPath();
        Intrinsics.checkNotNullExpressionValue(minorPermissionsEndPointPath, "getMinorPermissionsEndPointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.getMinorPermissions(minorPermissionsEndPointPath, authorizationHeaderValue, continuation);
    }

    public final void createPin(String pin, Callback<ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TransactionalPin transactionalPin = new TransactionalPin(pin);
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String pinCreateEndPointPath = this.remoteConfig.getPinCreateEndPointPath();
        Intrinsics.checkNotNullExpressionValue(pinCreateEndPointPath, "getPinCreateEndPointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.createPin(pinCreateEndPointPath, authorizationHeaderValue, transactionalPin).enqueue(callback);
    }

    public final Object getPaymentMethod(Continuation<? super Response<ResponsePaymentMethodModel>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String paymentMethodEndpoint = this.remoteConfig.getPaymentMethodEndpoint();
        Intrinsics.checkNotNullExpressionValue(paymentMethodEndpoint, "getPaymentMethodEndpoint(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.getPaymentsMethod(paymentMethodEndpoint, authorizationHeaderValue, continuation);
    }

    public final Object validatePin(String str, Continuation<? super Response<ResponseBody>> continuation) {
        TransactionalPin transactionalPin = new TransactionalPin(str);
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String pinCreateEndPointPath = this.remoteConfig.getPinCreateEndPointPath();
        Intrinsics.checkNotNullExpressionValue(pinCreateEndPointPath, "getPinCreateEndPointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.validatePin(pinCreateEndPointPath, authorizationHeaderValue, transactionalPin, continuation);
    }

    public final void getAcceptance(String acceptanceName, Callback<List<AcceptanceResponse>> callback) {
        Intrinsics.checkNotNullParameter(acceptanceName, "acceptanceName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String strReplaceUrlPlaceholderWithActualValue = RestUtils.replaceUrlPlaceholderWithActualValue(this.remoteConfig.getAcceptanceEndPointPath(), PATH_PARAM_ACCEPTANCE_NAME, acceptanceName);
        Intrinsics.checkNotNullExpressionValue(strReplaceUrlPlaceholderWithActualValue, "replaceUrlPlaceholderWithActualValue(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        assemblyServiceApiService.getAcceptance(strReplaceUrlPlaceholderWithActualValue, authorizationHeaderValue).enqueue(callback);
    }

    public final Object setAcceptance(String str, String str2, Continuation<? super Response<ResponseBody>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String strReplaceUrlPlaceholderWithActualValue = RestUtils.replaceUrlPlaceholderWithActualValue(RestUtils.replaceUrlPlaceholderWithActualValue(this.remoteConfig.setAcceptanceEndPointPath(), PATH_PARAM_ACCEPTANCE_NAME, str), PATH_PARAM_ACCEPTANCE_STATE, str2);
        Intrinsics.checkNotNullExpressionValue(strReplaceUrlPlaceholderWithActualValue, "replaceUrlPlaceholderWithActualValue(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.setAcceptance(strReplaceUrlPlaceholderWithActualValue, authorizationHeaderValue, continuation);
    }

    public final Object setMinorPermissions(ChildPermissionsRequest childPermissionsRequest, Continuation<? super Response<ResponseBody>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String minorPermissionsEndPointPath = this.remoteConfig.getMinorPermissionsEndPointPath();
        Intrinsics.checkNotNullExpressionValue(minorPermissionsEndPointPath, "getMinorPermissionsEndPointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.setMinorPermissions(minorPermissionsEndPointPath, authorizationHeaderValue, childPermissionsRequest, continuation);
    }

    public final Object getDisneyUnchartedAdventureLearnMore(Continuation<? super Response<DisneyUnchartedAdventureLearnMore>> continuation) {
        AssemblyServiceApiService assemblyServiceApiService = (AssemblyServiceApiService) this.retrofitHelper.createService(this.configBaseProxy.getAssemblyServiceBaseUrl(), AssemblyServiceApiService.class);
        String disneyUnchartedAdventureLearnMoreEndPointPath = this.remoteConfig.getDisneyUnchartedAdventureLearnMoreEndPointPath();
        Intrinsics.checkNotNullExpressionValue(disneyUnchartedAdventureLearnMoreEndPointPath, "getDisneyUnchartedAdvent…earnMoreEndPointPath(...)");
        String authorizationHeaderValue = RestUtils.getAuthorizationHeaderValue(this.guestData.getToken());
        Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
        return assemblyServiceApiService.getDisneyUnchartedAdventureLearnMore(disneyUnchartedAdventureLearnMoreEndPointPath, authorizationHeaderValue, continuation);
    }
}
