package com.go.disney.disneycruise.unity.di;

import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.disney.ix.sdk.api.core.handler.RequestHandler;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager;
import com.go.disney.disneycruise.unity.api.onboard.analytics.OnBoardTrackActionRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.analytics.OnBoardTrackStateRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.assets.OnBoardGetAssetFileRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarAddOutfitRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarCloseRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarGetDataRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarGetItemInfoRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarInitRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarMarkItemAsSeenRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarOpenRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarRemoveOutfitRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarUpdateDnaRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import com.go.disney.disneycruise.unity.api.onboard.common.OnBoardGameCloseRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.common.OnBoardGameInitRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.questengine.OnBoardQuestEngineRequestHandler;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnityModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0080\u0001\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0007¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/unity/di/UnityModule;", "", "<init>", "()V", "provideAvatarApiClient", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "configBaseProxy", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "onboardRemoteConfigManager", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;", "provideOnBoardApiManager", "Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "avatarInitRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarInitRequestHandler;", "avatarGetDataRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarGetDataRequestHandler;", "avatarOpenRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarOpenRequestHandler;", "avatarCloseRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarCloseRequestHandler;", "avatarUpdateDnaRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarUpdateDnaRequestHandler;", "avatarMarkItemAsSeenRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarMarkItemAsSeenRequestHandler;", "avatarGetItemInfoRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarGetItemInfoRequestHandler;", "avatarAddOutfitRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarAddOutfitRequestHandler;", "avatarRemoveOutfitRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarRemoveOutfitRequestHandler;", "gameInitRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/common/OnBoardGameInitRequestHandler;", "gameCloseRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/common/OnBoardGameCloseRequestHandler;", "getAssetFileRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/assets/OnBoardGetAssetFileRequestHandler;", "trackEventRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/analytics/OnBoardTrackActionRequestHandler;", "trackStateRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/analytics/OnBoardTrackStateRequestHandler;", "questEngineRequestHandler", "Lcom/go/disney/disneycruise/unity/api/onboard/questengine/OnBoardQuestEngineRequestHandler;", "unity_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class UnityModule {
    @Provides
    public final AvatarApiClient provideAvatarApiClient(GuestData guestData, ConfigBaseProxy configBaseProxy, @Named(OnboardPlayRemoteConfigManager.NAME) PlayRemoteConfigManager onboardRemoteConfigManager) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(configBaseProxy, "configBaseProxy");
        Intrinsics.checkNotNullParameter(onboardRemoteConfigManager, "onboardRemoteConfigManager");
        return new AvatarApiClient(guestData, configBaseProxy, onboardRemoteConfigManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Provides
    public final ContainerApiManager provideOnBoardApiManager(OnboardAvatarInitRequestHandler avatarInitRequestHandler, OnboardAvatarGetDataRequestHandler avatarGetDataRequestHandler, OnboardAvatarOpenRequestHandler avatarOpenRequestHandler, OnboardAvatarCloseRequestHandler avatarCloseRequestHandler, OnboardAvatarUpdateDnaRequestHandler avatarUpdateDnaRequestHandler, OnboardAvatarMarkItemAsSeenRequestHandler avatarMarkItemAsSeenRequestHandler, OnboardAvatarGetItemInfoRequestHandler avatarGetItemInfoRequestHandler, OnboardAvatarAddOutfitRequestHandler avatarAddOutfitRequestHandler, OnboardAvatarRemoveOutfitRequestHandler avatarRemoveOutfitRequestHandler, OnBoardGameInitRequestHandler gameInitRequestHandler, OnBoardGameCloseRequestHandler gameCloseRequestHandler, OnBoardGetAssetFileRequestHandler getAssetFileRequestHandler, OnBoardTrackActionRequestHandler trackEventRequestHandler, OnBoardTrackStateRequestHandler trackStateRequestHandler, OnBoardQuestEngineRequestHandler questEngineRequestHandler) {
        Intrinsics.checkNotNullParameter(avatarInitRequestHandler, "avatarInitRequestHandler");
        Intrinsics.checkNotNullParameter(avatarGetDataRequestHandler, "avatarGetDataRequestHandler");
        Intrinsics.checkNotNullParameter(avatarOpenRequestHandler, "avatarOpenRequestHandler");
        Intrinsics.checkNotNullParameter(avatarCloseRequestHandler, "avatarCloseRequestHandler");
        Intrinsics.checkNotNullParameter(avatarUpdateDnaRequestHandler, "avatarUpdateDnaRequestHandler");
        Intrinsics.checkNotNullParameter(avatarMarkItemAsSeenRequestHandler, "avatarMarkItemAsSeenRequestHandler");
        Intrinsics.checkNotNullParameter(avatarGetItemInfoRequestHandler, "avatarGetItemInfoRequestHandler");
        Intrinsics.checkNotNullParameter(avatarAddOutfitRequestHandler, "avatarAddOutfitRequestHandler");
        Intrinsics.checkNotNullParameter(avatarRemoveOutfitRequestHandler, "avatarRemoveOutfitRequestHandler");
        Intrinsics.checkNotNullParameter(gameInitRequestHandler, "gameInitRequestHandler");
        Intrinsics.checkNotNullParameter(gameCloseRequestHandler, "gameCloseRequestHandler");
        Intrinsics.checkNotNullParameter(getAssetFileRequestHandler, "getAssetFileRequestHandler");
        Intrinsics.checkNotNullParameter(trackEventRequestHandler, "trackEventRequestHandler");
        Intrinsics.checkNotNullParameter(trackStateRequestHandler, "trackStateRequestHandler");
        Intrinsics.checkNotNullParameter(questEngineRequestHandler, "questEngineRequestHandler");
        return new ContainerApiManager(CollectionsKt.listOf(new RequestHandler[]{gameInitRequestHandler, gameCloseRequestHandler, getAssetFileRequestHandler, trackEventRequestHandler, trackStateRequestHandler, questEngineRequestHandler, avatarInitRequestHandler, avatarGetDataRequestHandler, avatarOpenRequestHandler, avatarCloseRequestHandler, avatarUpdateDnaRequestHandler, avatarMarkItemAsSeenRequestHandler, avatarGetItemInfoRequestHandler, avatarAddOutfitRequestHandler, avatarRemoveOutfitRequestHandler}), CollectionsKt.emptyList());
    }
}
