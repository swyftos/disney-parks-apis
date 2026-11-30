package com.disney.wdpro.share_lib.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.share_lib.entity.SharePlanBody;
import com.disney.wdpro.share_lib.response.MyPlanShareResponse;
import com.disney.wdpro.share_lib.response.ShareConfigsResponse;
import com.disney.wdpro.share_lib.response.ShareRouterCodeResponse;
import com.disney.wdpro.tangram.config.model.RemoteStructureResponse;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0005\u0012\u0013\u0014\u0015\u0016J\b\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H'J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H'¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/share_lib/manager/ShareServiceManager;", "", "callShareConfigsService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareConfigsResponseEvent;", "callShareRouterCodeService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareRouterCodeResponseEvent;", "routeCode", "", "callShareDeepLinkService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareDeepLinkResponseEvent;", "deepLink", "callShareTangramStructureService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareTangramStructureEvent;", "pageCategory", "callMyPlanShareService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$SharePlanResponseEvent;", "sharePlanBody", "Lcom/disney/wdpro/share_lib/entity/SharePlanBody;", "ShareConfigsResponseEvent", "ShareRouterCodeResponseEvent", "ShareDeepLinkResponseEvent", "ShareTangramStructureEvent", "SharePlanResponseEvent", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ShareServiceManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareConfigsResponseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/share_lib/response/ShareConfigsResponse;", "<init>", "()V", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShareConfigsResponseEvent extends ResponseEvent<ShareConfigsResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareDeepLinkResponseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/share_lib/response/ShareRouterCodeResponse;", "<init>", "()V", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShareDeepLinkResponseEvent extends ResponseEvent<ShareRouterCodeResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$SharePlanResponseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/share_lib/response/MyPlanShareResponse;", "<init>", "()V", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SharePlanResponseEvent extends ResponseEvent<MyPlanShareResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareRouterCodeResponseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/share_lib/response/ShareRouterCodeResponse;", "<init>", "()V", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShareRouterCodeResponseEvent extends ResponseEvent<ShareRouterCodeResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareTangramStructureEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/tangram/config/model/RemoteStructureResponse;", "<init>", "()V", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShareTangramStructureEvent extends ResponseEvent<RemoteStructureResponse> {
    }

    @UIEvent
    SharePlanResponseEvent callMyPlanShareService(SharePlanBody sharePlanBody);

    @UIEvent
    ShareConfigsResponseEvent callShareConfigsService();

    @UIEvent
    ShareDeepLinkResponseEvent callShareDeepLinkService(String deepLink);

    @UIEvent
    ShareRouterCodeResponseEvent callShareRouterCodeService(String routeCode);

    @UIEvent
    ShareTangramStructureEvent callShareTangramStructureService(String pageCategory);
}
