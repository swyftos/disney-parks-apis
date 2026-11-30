package com.disney.wdpro.glimmer.di;

import com.disney.wdpro.glimmer.action.GlimmerActionConstants;
import com.disney.wdpro.glimmer.action.actions.BackAction;
import com.disney.wdpro.glimmer.action.actions.CloseAction;
import com.disney.wdpro.glimmer.action.actions.CocosEngineCompletedAction;
import com.disney.wdpro.glimmer.action.actions.GYROSwitchAction;
import com.disney.wdpro.glimmer.action.actions.GetAccessTokenAction;
import com.disney.wdpro.glimmer.action.actions.GetDownloadDirAction;
import com.disney.wdpro.glimmer.action.actions.GetLanguageAction;
import com.disney.wdpro.glimmer.action.actions.GetNativeBaseInfoAction;
import com.disney.wdpro.glimmer.action.actions.GetNotificationStatusAction;
import com.disney.wdpro.glimmer.action.actions.GetStorageAction;
import com.disney.wdpro.glimmer.action.actions.GetStorageAndRemoveAction;
import com.disney.wdpro.glimmer.action.actions.GlimmerTrackingAction;
import com.disney.wdpro.glimmer.action.actions.LogoutAction;
import com.disney.wdpro.glimmer.action.actions.NavigateToBindingTicketsAction;
import com.disney.wdpro.glimmer.action.actions.NavigateToShareAction;
import com.disney.wdpro.glimmer.action.actions.NavigateToSystemAlbumAction;
import com.disney.wdpro.glimmer.action.actions.NavigateToTemplateVideoAction;
import com.disney.wdpro.glimmer.action.actions.OpenUploadMemoryAuthAction;
import com.disney.wdpro.glimmer.action.actions.PlayVideoAction;
import com.disney.wdpro.glimmer.action.actions.RemoveLandingAction;
import com.disney.wdpro.glimmer.action.actions.RouteWithURLAction;
import com.disney.wdpro.glimmer.action.actions.SetStorageAction;
import com.disney.wdpro.glimmer.manager.CocosJSManager;
import com.disney.wdpro.glimmer.service.GlimmerService;
import com.disney.wdpro.glimmer.service.GlimmerServiceImpl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.google.common.collect.Maps;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerModule {
    public final CocosJSManager provideCocosJSManager() {
        return CocosJSManager.Companion.with();
    }

    public final GlimmerService provideGlimmerService(ProxyFactory proxyFactory, GlimmerServiceImpl glimmerService) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(glimmerService, "glimmerService");
        Object objCreateProxy = proxyFactory.createProxy(glimmerService);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (GlimmerService) objCreateProxy;
    }

    public final HashMap provideHybridActions(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        HashMap mapNewHashMap = Maps.newHashMap();
        Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
        GlimmerActionConstants glimmerActionConstants = GlimmerActionConstants.INSTANCE;
        mapNewHashMap.put(glimmerActionConstants.getACTION_CLOSE(), new CloseAction());
        mapNewHashMap.put(glimmerActionConstants.getACTION_BACK(), new BackAction());
        mapNewHashMap.put(glimmerActionConstants.getACTION_REMOVE_LANDING(), new RemoveLandingAction());
        mapNewHashMap.put(glimmerActionConstants.getGRYO_SWITCH(), new GYROSwitchAction());
        mapNewHashMap.put(glimmerActionConstants.getPLAY_VIDEO(), new PlayVideoAction());
        mapNewHashMap.put(glimmerActionConstants.getGET_LANGUAGE(), new GetLanguageAction());
        mapNewHashMap.put(glimmerActionConstants.getGET_ACCESS_TOKEN(), new GetAccessTokenAction(authenticationManager));
        mapNewHashMap.put(glimmerActionConstants.getNAVIGATE_TO_TEMPLATE_VIDEO(), new NavigateToTemplateVideoAction());
        mapNewHashMap.put(glimmerActionConstants.getNAVIGATE_TO_BINDING_TICKETS(), new NavigateToBindingTicketsAction());
        mapNewHashMap.put(glimmerActionConstants.getNAVIGATE_TO_SHARE(), new NavigateToShareAction());
        mapNewHashMap.put(glimmerActionConstants.getNAVIGATE_TO_SYSTEM_ALBUM(), new NavigateToSystemAlbumAction());
        mapNewHashMap.put(glimmerActionConstants.getROUTE_WITH_URL(), new RouteWithURLAction());
        mapNewHashMap.put(glimmerActionConstants.getCOCOS_ENGINE_COMPLETED(), new CocosEngineCompletedAction());
        mapNewHashMap.put(glimmerActionConstants.getNATIVE_BASE_INFO(), new GetNativeBaseInfoAction());
        mapNewHashMap.put(glimmerActionConstants.getSET_STORAGE(), new SetStorageAction());
        mapNewHashMap.put(glimmerActionConstants.getGET_STORAGE(), new GetStorageAction());
        mapNewHashMap.put(glimmerActionConstants.getGET_STORAGE_AND_REMOVE(), new GetStorageAndRemoveAction());
        mapNewHashMap.put(glimmerActionConstants.getGET_NOTIFICATION_STATUS(), new GetNotificationStatusAction());
        mapNewHashMap.put(glimmerActionConstants.getLOGOUT(), new LogoutAction());
        mapNewHashMap.put(glimmerActionConstants.getOPEN_UPLOAD_MEMORY_AUTH(), new OpenUploadMemoryAuthAction());
        mapNewHashMap.put(glimmerActionConstants.getGET_DOWNLOAD_DIR(), new GetDownloadDirAction());
        mapNewHashMap.put(glimmerActionConstants.getGLIMMER_TRACKING(), new GlimmerTrackingAction());
        return mapNewHashMap;
    }
}
