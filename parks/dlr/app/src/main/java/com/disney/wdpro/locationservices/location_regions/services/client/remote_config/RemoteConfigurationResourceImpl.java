package com.disney.wdpro.locationservices.location_regions.services.client.remote_config;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.controllers.ControllerConfiguration;
import com.disney.wdpro.locationservices.location_regions.services.controllers.remote_config.RemoteConfigController;
import com.disney.wdpro.locationservices.location_regions.services.controllers.remote_config.RemoteConfigParams;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/RemoteConfigurationResourceImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/RemoteConfigurationResource;", "config", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;)V", "controller", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/remote_config/RemoteConfigController;", "getRemoteConfig", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfig;", "manufacturer", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "model", "os", "platform", "source", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "version", "getDateFrom", "Ljava/util/Date;", "timeStamp", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoteConfigurationResourceImpl implements RemoteConfigurationResource {

    @NotNull
    private static final String EXPIRES_HEADER_KEY = "Expires";

    @NotNull
    private final RemoteConfigController controller;

    public RemoteConfigurationResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.controller = new RemoteConfigController(controllerConfiguration);
    }

    private final Date getDateFrom(String timeStamp) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy hh:mm:ss z", Locale.getDefault());
            if (timeStamp != null) {
                return simpleDateFormat.parse(timeStamp);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.client.remote_config.RemoteConfigurationResource
    @Nullable
    public ClientConfig getRemoteConfig(@NotNull String manufacturer, @NotNull String model, @NotNull String os, @NotNull String platform, @NotNull Source source, @NotNull String version) {
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(version, "version");
        f0<ClientConfig> f0VarExecute = this.controller.execute(new RemoteConfigParams(new RemoteConfigParams.QueryParams(manufacturer, model, os, platform, source, version)));
        List listA = f0VarExecute.a(EXPIRES_HEADER_KEY);
        Intrinsics.checkNotNullExpressionValue(listA, "getHeader(...)");
        Date dateFrom = getDateFrom((String) CollectionsKt.firstOrNull(listA));
        ClientConfig clientConfig = (ClientConfig) f0VarExecute.c();
        if (clientConfig != null) {
            return ClientConfig.copy$default(clientConfig, null, null, false, null, null, null, dateFrom, 63, null);
        }
        return null;
    }
}
