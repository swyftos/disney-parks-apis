package com.disney.wdpro.share_lib.manager;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.share_lib.ShareConstants;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.entity.SharePlanBody;
import com.disney.wdpro.share_lib.response.MyPlanShareResponse;
import com.disney.wdpro.share_lib.response.ShareConfigs;
import com.disney.wdpro.share_lib.response.ShareConfigsResponse;
import com.disney.wdpro.share_lib.response.ShareRouterCodeResponse;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.tangram.config.model.RemoteStructureResponse;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.collect.Maps;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/share_lib/manager/ShareServiceManagerImpl;", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager;", "context", "Landroid/content/Context;", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/share_lib/ShareEnvironment;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/share_lib/ShareEnvironment;)V", "shareConfigsApi", "", "shareRouteCodeApi", "sharePosterApi", "sharePlanApi", "deepLinkKey", "callShareConfigsService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareConfigsResponseEvent;", "callShareRouterCodeService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareRouterCodeResponseEvent;", "routeCode", "callShareDeepLinkService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareDeepLinkResponseEvent;", "deepLink", "callShareTangramStructureService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareTangramStructureEvent;", "pageCategory", "callMyPlanShareService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$SharePlanResponseEvent;", "sharePlanBody", "Lcom/disney/wdpro/share_lib/entity/SharePlanBody;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShareServiceManagerImpl implements ShareServiceManager {
    private final Context context;
    private final String deepLinkKey;
    private final ShareEnvironment environment;
    private final OAuthApiClient httpApiClient;
    private final String shareConfigsApi;
    private final String sharePlanApi;
    private final String sharePosterApi;
    private final String shareRouteCodeApi;

    @Inject
    public ShareServiceManagerImpl(Context context, OAuthApiClient httpApiClient, ShareEnvironment environment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.context = context;
        this.httpApiClient = httpApiClient;
        this.environment = environment;
        this.shareConfigsApi = "/unified-share-service/api/client/configs/v1";
        this.shareRouteCodeApi = "/unified-share-service/api/client/route";
        this.sharePosterApi = "/unified-share-service/api/client/page/v1";
        this.sharePlanApi = "/myplan-service/plan-share";
        this.deepLinkKey = "deepLink";
    }

    @Override // com.disney.wdpro.share_lib.manager.ShareServiceManager
    public ShareServiceManager.SharePlanResponseEvent callMyPlanShareService(SharePlanBody sharePlanBody) {
        Intrinsics.checkNotNullParameter(sharePlanBody, "sharePlanBody");
        ShareServiceManager.SharePlanResponseEvent sharePlanResponseEvent = new ShareServiceManager.SharePlanResponseEvent();
        try {
            sharePlanResponseEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.sharePlanApi, MyPlanShareResponse.class).withGuestAuthentication().withBody(sharePlanBody).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return sharePlanResponseEvent;
        } catch (Exception e) {
            sharePlanResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return sharePlanResponseEvent;
        }
    }

    @Override // com.disney.wdpro.share_lib.manager.ShareServiceManager
    public ShareServiceManager.ShareConfigsResponseEvent callShareConfigsService() {
        Object payload;
        String str = this.environment.getServiceBaseUrl() + this.shareConfigsApi;
        ShareServiceManager.ShareConfigsResponseEvent shareConfigsResponseEvent = new ShareServiceManager.ShareConfigsResponseEvent();
        try {
            payload = this.httpApiClient.get(str, ShareConfigsResponse.class).withPublicAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload();
            try {
                shareConfigsResponseEvent.setResult(payload);
            } catch (Exception e) {
                e = e;
                shareConfigsResponseEvent.setResult(false);
                ExceptionHandler.normal(e).handleException();
            }
        } catch (Exception e2) {
            e = e2;
            payload = null;
        }
        ShareConfigsResponse shareConfigsResponse = (ShareConfigsResponse) payload;
        SharedPreferenceUtility.putObject(this.context, ShareConstants.SHARE_SERVICE_CONFIG_KEY, shareConfigsResponse != null ? shareConfigsResponse.getData() : null, ShareConfigs.class);
        return shareConfigsResponseEvent;
    }

    @Override // com.disney.wdpro.share_lib.manager.ShareServiceManager
    public ShareServiceManager.ShareDeepLinkResponseEvent callShareDeepLinkService(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        String str = this.environment.getServiceBaseUrl() + this.shareRouteCodeApi;
        ShareServiceManager.ShareDeepLinkResponseEvent shareDeepLinkResponseEvent = new ShareServiceManager.ShareDeepLinkResponseEvent();
        HashMap mapNewHashMap = Maps.newHashMap();
        Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
        mapNewHashMap.put(this.deepLinkKey, deepLink);
        try {
            shareDeepLinkResponseEvent.setResult(this.httpApiClient.post(str, ShareRouterCodeResponse.class).withPublicAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).withBody(mapNewHashMap).acceptsJson().setJsonContentType().execute());
            return shareDeepLinkResponseEvent;
        } catch (Exception e) {
            shareDeepLinkResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return shareDeepLinkResponseEvent;
        }
    }

    @Override // com.disney.wdpro.share_lib.manager.ShareServiceManager
    public ShareServiceManager.ShareRouterCodeResponseEvent callShareRouterCodeService(String routeCode) {
        Intrinsics.checkNotNullParameter(routeCode, "routeCode");
        String str = this.environment.getServiceBaseUrl() + this.shareRouteCodeApi;
        ShareServiceManager.ShareRouterCodeResponseEvent shareRouterCodeResponseEvent = new ShareServiceManager.ShareRouterCodeResponseEvent();
        try {
            shareRouterCodeResponseEvent.setResult(this.httpApiClient.get(str, ShareRouterCodeResponse.class).withPublicAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).appendPath(routeCode).acceptsJson().setJsonContentType().execute());
            return shareRouterCodeResponseEvent;
        } catch (Exception e) {
            shareRouterCodeResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return shareRouterCodeResponseEvent;
        }
    }

    @Override // com.disney.wdpro.share_lib.manager.ShareServiceManager
    public ShareServiceManager.ShareTangramStructureEvent callShareTangramStructureService(String pageCategory) {
        Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
        ShareServiceManager.ShareTangramStructureEvent shareTangramStructureEvent = new ShareServiceManager.ShareTangramStructureEvent();
        try {
            shareTangramStructureEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.sharePosterApi, RemoteStructureResponse.class).withPublicAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache").withResponseDecoder(new Decoder.GsonDecoder(TangramUtils.INSTANCE.getGsonBuilder())).appendPath(pageCategory).acceptsJson().setJsonContentType().execute());
            return shareTangramStructureEvent;
        } catch (IOException e) {
            shareTangramStructureEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return shareTangramStructureEvent;
        }
    }
}
