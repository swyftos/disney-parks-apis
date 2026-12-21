package com.go.disney.disneycruise.onboard.config;

import android.content.Context;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigBaseProxyImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J$\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxyImpl;", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "context", "Landroid/content/Context;", "remoteGtmKeysRepeatingStore", "Lcom/go/disney/disneycruise/settings/RemoteGtmKeysRepeatingStore;", "<init>", "(Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Landroid/content/Context;Lcom/go/disney/disneycruise/settings/RemoteGtmKeysRepeatingStore;)V", "getAuthenticationBaseUrl", "", "getFavoriteBaseUrl", "getGuestBaseUrl", "getMegalodonV1BaseUrl", "getShipboardSvcBaseUrl", "getAssemblyServiceBaseUrl", "getPlayAssemblyServiceBaseUrl", "getValidUrl", "fromGtmConfig", "fromRemoteConfig", "default", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ConfigBaseProxyImpl implements ConfigBaseProxy {
    private final Context context;
    private final GtmConfig gtmConfig;
    private final RemoteConfig remoteConfig;
    private final RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore;

    @Inject
    public ConfigBaseProxyImpl(GtmConfig gtmConfig, RemoteConfig remoteConfig, Context context, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteGtmKeysRepeatingStore, "remoteGtmKeysRepeatingStore");
        this.gtmConfig = gtmConfig;
        this.remoteConfig = remoteConfig;
        this.context = context;
        this.remoteGtmKeysRepeatingStore = remoteGtmKeysRepeatingStore;
    }

    @Override // com.go.disney.disneycruise.onboard.config.ConfigBaseProxy
    public String getAuthenticationBaseUrl() {
        return getValidUrl(this.gtmConfig.getAuthenticationBaseUrl(), this.remoteConfig.getAuthenticationBaseUrl(), R.string.settings_authentication_base_url);
    }

    @Override // com.go.disney.disneycruise.onboard.config.ConfigBaseProxy
    public String getFavoriteBaseUrl() {
        return getValidUrl(this.gtmConfig.getFavoriteBaseUrl(), this.remoteConfig.getFavoriteBaseUrl(), R.string.settings_favorite_base_url);
    }

    @Override // com.go.disney.disneycruise.onboard.config.ConfigBaseProxy
    public String getGuestBaseUrl() {
        return getValidUrl(this.gtmConfig.getGuestBaseUrl(), this.remoteConfig.getGuestBaseUrl(), R.string.settings_guest_base_url);
    }

    @Override // com.go.disney.disneycruise.onboard.config.ConfigBaseProxy
    public String getMegalodonV1BaseUrl() {
        return getValidUrl(this.gtmConfig.getMegalodonV1BaseUrl(), this.remoteConfig.getMegalodonV1BaseUrl(), R.string.settings_megalodon_v1_base_url);
    }

    @Override // com.go.disney.disneycruise.onboard.config.ConfigBaseProxy
    public String getShipboardSvcBaseUrl() {
        return getValidUrl(this.gtmConfig.getShipboardSvcBaseUrl(), this.remoteConfig.getShipboardSvcBaseUrl(), R.string.settings_shipboard_svc_base_url);
    }

    @Override // com.go.disney.disneycruise.onboard.config.ConfigBaseProxy
    public String getAssemblyServiceBaseUrl() {
        return getValidUrl(this.gtmConfig.getAssemblyServiceBaseUrl(), this.remoteConfig.getAssemblyServiceBaseUrl(), R.string.settings_assembly_base_url);
    }

    @Override // com.go.disney.disneycruise.onboard.config.ConfigBaseProxy
    public String getPlayAssemblyServiceBaseUrl() {
        return getValidUrl(this.gtmConfig.getPlayAssemblyServiceBaseUrl(), this.remoteConfig.getPlayAssemblyServiceBaseUrl(), R.string.settings_play_assembly_service_base_url);
    }

    private final String getValidUrl(String fromGtmConfig, String fromRemoteConfig, int i) {
        if (this.remoteGtmKeysRepeatingStore.getAppLaunchedFromContainerPreviewLink() && fromGtmConfig != null && StringUtils.isValidUrl(fromGtmConfig)) {
            return fromGtmConfig;
        }
        if (fromRemoteConfig != null && StringUtils.isValidUrl(fromRemoteConfig)) {
            return fromRemoteConfig;
        }
        String string = this.context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
