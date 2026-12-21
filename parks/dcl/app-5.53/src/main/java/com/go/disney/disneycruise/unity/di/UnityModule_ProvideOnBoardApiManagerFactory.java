package com.go.disney.disneycruise.unity.di;

import com.disney.ix.sdk.api.core.ContainerApiManager;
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
import com.go.disney.disneycruise.unity.api.onboard.common.OnBoardGameCloseRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.common.OnBoardGameInitRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.questengine.OnBoardQuestEngineRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class UnityModule_ProvideOnBoardApiManagerFactory implements Factory<ContainerApiManager> {
    private final Provider<OnboardAvatarAddOutfitRequestHandler> avatarAddOutfitRequestHandlerProvider;
    private final Provider<OnboardAvatarCloseRequestHandler> avatarCloseRequestHandlerProvider;
    private final Provider<OnboardAvatarGetDataRequestHandler> avatarGetDataRequestHandlerProvider;
    private final Provider<OnboardAvatarGetItemInfoRequestHandler> avatarGetItemInfoRequestHandlerProvider;
    private final Provider<OnboardAvatarInitRequestHandler> avatarInitRequestHandlerProvider;
    private final Provider<OnboardAvatarMarkItemAsSeenRequestHandler> avatarMarkItemAsSeenRequestHandlerProvider;
    private final Provider<OnboardAvatarOpenRequestHandler> avatarOpenRequestHandlerProvider;
    private final Provider<OnboardAvatarRemoveOutfitRequestHandler> avatarRemoveOutfitRequestHandlerProvider;
    private final Provider<OnboardAvatarUpdateDnaRequestHandler> avatarUpdateDnaRequestHandlerProvider;
    private final Provider<OnBoardGameCloseRequestHandler> gameCloseRequestHandlerProvider;
    private final Provider<OnBoardGameInitRequestHandler> gameInitRequestHandlerProvider;
    private final Provider<OnBoardGetAssetFileRequestHandler> getAssetFileRequestHandlerProvider;
    private final UnityModule module;
    private final Provider<OnBoardQuestEngineRequestHandler> questEngineRequestHandlerProvider;
    private final Provider<OnBoardTrackActionRequestHandler> trackEventRequestHandlerProvider;
    private final Provider<OnBoardTrackStateRequestHandler> trackStateRequestHandlerProvider;

    private UnityModule_ProvideOnBoardApiManagerFactory(UnityModule unityModule, Provider<OnboardAvatarInitRequestHandler> provider, Provider<OnboardAvatarGetDataRequestHandler> provider2, Provider<OnboardAvatarOpenRequestHandler> provider3, Provider<OnboardAvatarCloseRequestHandler> provider4, Provider<OnboardAvatarUpdateDnaRequestHandler> provider5, Provider<OnboardAvatarMarkItemAsSeenRequestHandler> provider6, Provider<OnboardAvatarGetItemInfoRequestHandler> provider7, Provider<OnboardAvatarAddOutfitRequestHandler> provider8, Provider<OnboardAvatarRemoveOutfitRequestHandler> provider9, Provider<OnBoardGameInitRequestHandler> provider10, Provider<OnBoardGameCloseRequestHandler> provider11, Provider<OnBoardGetAssetFileRequestHandler> provider12, Provider<OnBoardTrackActionRequestHandler> provider13, Provider<OnBoardTrackStateRequestHandler> provider14, Provider<OnBoardQuestEngineRequestHandler> provider15) {
        this.module = unityModule;
        this.avatarInitRequestHandlerProvider = provider;
        this.avatarGetDataRequestHandlerProvider = provider2;
        this.avatarOpenRequestHandlerProvider = provider3;
        this.avatarCloseRequestHandlerProvider = provider4;
        this.avatarUpdateDnaRequestHandlerProvider = provider5;
        this.avatarMarkItemAsSeenRequestHandlerProvider = provider6;
        this.avatarGetItemInfoRequestHandlerProvider = provider7;
        this.avatarAddOutfitRequestHandlerProvider = provider8;
        this.avatarRemoveOutfitRequestHandlerProvider = provider9;
        this.gameInitRequestHandlerProvider = provider10;
        this.gameCloseRequestHandlerProvider = provider11;
        this.getAssetFileRequestHandlerProvider = provider12;
        this.trackEventRequestHandlerProvider = provider13;
        this.trackStateRequestHandlerProvider = provider14;
        this.questEngineRequestHandlerProvider = provider15;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContainerApiManager m1703get() {
        return provideOnBoardApiManager(this.module, (OnboardAvatarInitRequestHandler) this.avatarInitRequestHandlerProvider.get(), (OnboardAvatarGetDataRequestHandler) this.avatarGetDataRequestHandlerProvider.get(), (OnboardAvatarOpenRequestHandler) this.avatarOpenRequestHandlerProvider.get(), (OnboardAvatarCloseRequestHandler) this.avatarCloseRequestHandlerProvider.get(), (OnboardAvatarUpdateDnaRequestHandler) this.avatarUpdateDnaRequestHandlerProvider.get(), (OnboardAvatarMarkItemAsSeenRequestHandler) this.avatarMarkItemAsSeenRequestHandlerProvider.get(), (OnboardAvatarGetItemInfoRequestHandler) this.avatarGetItemInfoRequestHandlerProvider.get(), (OnboardAvatarAddOutfitRequestHandler) this.avatarAddOutfitRequestHandlerProvider.get(), (OnboardAvatarRemoveOutfitRequestHandler) this.avatarRemoveOutfitRequestHandlerProvider.get(), (OnBoardGameInitRequestHandler) this.gameInitRequestHandlerProvider.get(), (OnBoardGameCloseRequestHandler) this.gameCloseRequestHandlerProvider.get(), (OnBoardGetAssetFileRequestHandler) this.getAssetFileRequestHandlerProvider.get(), (OnBoardTrackActionRequestHandler) this.trackEventRequestHandlerProvider.get(), (OnBoardTrackStateRequestHandler) this.trackStateRequestHandlerProvider.get(), (OnBoardQuestEngineRequestHandler) this.questEngineRequestHandlerProvider.get());
    }

    public static UnityModule_ProvideOnBoardApiManagerFactory create(UnityModule unityModule, Provider<OnboardAvatarInitRequestHandler> provider, Provider<OnboardAvatarGetDataRequestHandler> provider2, Provider<OnboardAvatarOpenRequestHandler> provider3, Provider<OnboardAvatarCloseRequestHandler> provider4, Provider<OnboardAvatarUpdateDnaRequestHandler> provider5, Provider<OnboardAvatarMarkItemAsSeenRequestHandler> provider6, Provider<OnboardAvatarGetItemInfoRequestHandler> provider7, Provider<OnboardAvatarAddOutfitRequestHandler> provider8, Provider<OnboardAvatarRemoveOutfitRequestHandler> provider9, Provider<OnBoardGameInitRequestHandler> provider10, Provider<OnBoardGameCloseRequestHandler> provider11, Provider<OnBoardGetAssetFileRequestHandler> provider12, Provider<OnBoardTrackActionRequestHandler> provider13, Provider<OnBoardTrackStateRequestHandler> provider14, Provider<OnBoardQuestEngineRequestHandler> provider15) {
        return new UnityModule_ProvideOnBoardApiManagerFactory(unityModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static ContainerApiManager provideOnBoardApiManager(UnityModule unityModule, OnboardAvatarInitRequestHandler onboardAvatarInitRequestHandler, OnboardAvatarGetDataRequestHandler onboardAvatarGetDataRequestHandler, OnboardAvatarOpenRequestHandler onboardAvatarOpenRequestHandler, OnboardAvatarCloseRequestHandler onboardAvatarCloseRequestHandler, OnboardAvatarUpdateDnaRequestHandler onboardAvatarUpdateDnaRequestHandler, OnboardAvatarMarkItemAsSeenRequestHandler onboardAvatarMarkItemAsSeenRequestHandler, OnboardAvatarGetItemInfoRequestHandler onboardAvatarGetItemInfoRequestHandler, OnboardAvatarAddOutfitRequestHandler onboardAvatarAddOutfitRequestHandler, OnboardAvatarRemoveOutfitRequestHandler onboardAvatarRemoveOutfitRequestHandler, OnBoardGameInitRequestHandler onBoardGameInitRequestHandler, OnBoardGameCloseRequestHandler onBoardGameCloseRequestHandler, OnBoardGetAssetFileRequestHandler onBoardGetAssetFileRequestHandler, OnBoardTrackActionRequestHandler onBoardTrackActionRequestHandler, OnBoardTrackStateRequestHandler onBoardTrackStateRequestHandler, OnBoardQuestEngineRequestHandler onBoardQuestEngineRequestHandler) {
        return (ContainerApiManager) Preconditions.checkNotNullFromProvides(unityModule.provideOnBoardApiManager(onboardAvatarInitRequestHandler, onboardAvatarGetDataRequestHandler, onboardAvatarOpenRequestHandler, onboardAvatarCloseRequestHandler, onboardAvatarUpdateDnaRequestHandler, onboardAvatarMarkItemAsSeenRequestHandler, onboardAvatarGetItemInfoRequestHandler, onboardAvatarAddOutfitRequestHandler, onboardAvatarRemoveOutfitRequestHandler, onBoardGameInitRequestHandler, onBoardGameCloseRequestHandler, onBoardGetAssetFileRequestHandler, onBoardTrackActionRequestHandler, onBoardTrackStateRequestHandler, onBoardQuestEngineRequestHandler));
    }
}
