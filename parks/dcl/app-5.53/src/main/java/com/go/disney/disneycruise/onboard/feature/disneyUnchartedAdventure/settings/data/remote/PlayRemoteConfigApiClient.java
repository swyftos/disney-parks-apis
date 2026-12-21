package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.model.PlayRemoteConfigDto;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.RestUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: PlayRemoteConfigApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/remote/PlayRemoteConfigApiClient;", "", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "configBaseProxy", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "<init>", "(Lcom/go/disney/disneycruise/network/RetrofitHelper;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "getPlayAssemblyConfigurations", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/data/model/PlayRemoteConfigDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PlayRemoteConfigApiClient {
    private static final String KEY_QUERY_PARAM = "{appVersion}";
    private static final String KEY_QUERY_PLATFORM = "{platform}";
    public static final String TAG = "PlayRemoteConfigApiClient";
    private static final String VALUE_QUERY_PLATFORM = "android";
    private final ConfigBaseProxy configBaseProxy;
    private final ParkAppConfiguration parkAppConfiguration;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;

    @Inject
    public PlayRemoteConfigApiClient(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(configBaseProxy, "configBaseProxy");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.retrofitHelper = retrofitHelper;
        this.remoteConfig = remoteConfig;
        this.configBaseProxy = configBaseProxy;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    public final Object getPlayAssemblyConfigurations(Continuation<? super Response<PlayRemoteConfigDto>> continuation) {
        PlayRemoteConfigApiService playRemoteConfigApiService = (PlayRemoteConfigApiService) this.retrofitHelper.createService(StringUtils.addSlashUrlIfNeeded(this.configBaseProxy.getPlayAssemblyServiceBaseUrl()), PlayRemoteConfigApiService.class);
        String playAssemblyGetConfigurationEndPointPath = this.remoteConfig.getPlayAssemblyGetConfigurationEndPointPath();
        Intrinsics.checkNotNullExpressionValue(playAssemblyGetConfigurationEndPointPath, "getPlayAssemblyGetConfigurationEndPointPath(...)");
        String strReplaceUrlPlaceholderWithActualValue = RestUtils.replaceUrlPlaceholderWithActualValue(RestUtils.replaceUrlPlaceholderWithActualValue(StringUtils.removeStartSlashUrlIfNeeded(playAssemblyGetConfigurationEndPointPath), KEY_QUERY_PLATFORM, VALUE_QUERY_PLATFORM), KEY_QUERY_PARAM, this.parkAppConfiguration.getAppVersionName());
        Intrinsics.checkNotNull(strReplaceUrlPlaceholderWithActualValue);
        return playRemoteConfigApiService.getData(strReplaceUrlPlaceholderWithActualValue, continuation);
    }
}
