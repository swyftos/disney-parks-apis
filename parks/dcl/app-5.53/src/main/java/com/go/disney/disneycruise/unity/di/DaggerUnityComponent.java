package com.go.disney.disneycruise.unity.di;

import com.disney.ix.asset.AssetManager;
import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.unity.api.onboard.analytics.OnBoardTrackActionRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.analytics.OnBoardTrackActionRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.analytics.OnBoardTrackStateRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.analytics.OnBoardTrackStateRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.analytics.remote.AnalyticsActionLogAPIClient;
import com.go.disney.disneycruise.unity.api.onboard.analytics.remote.AnalyticsActionLogAPIClient_Factory;
import com.go.disney.disneycruise.unity.api.onboard.analytics.remote.AnalyticsAnalyticsStateLogAPIClient;
import com.go.disney.disneycruise.unity.api.onboard.analytics.remote.AnalyticsAnalyticsStateLogAPIClient_Factory;
import com.go.disney.disneycruise.unity.api.onboard.assets.OnBoardGetAssetFileRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.assets.OnBoardGetAssetFileRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.AddOutfitUseCase;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.AddOutfitUseCase_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.AvatarInitUseCase;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.AvatarInitUseCase_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetAvatarDataUseCase;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetAvatarDataUseCase_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetInventoryItemUseCase;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetInventoryItemUseCase_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.MarkItemAsSeenUseCase;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.MarkItemAsSeenUseCase_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.RemoveOutfitUseCase;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.RemoveOutfitUseCase_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.UpdateAvatarDnaUseCase;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.UpdateAvatarDnaUseCase_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarAddOutfitRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarAddOutfitRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarCloseRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarGetDataRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarGetDataRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarGetItemInfoRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarGetItemInfoRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarInitRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarInitRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarMarkItemAsSeenRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarMarkItemAsSeenRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarOpenRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarRemoveOutfitRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarRemoveOutfitRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarUpdateDnaRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.avatar.handlers.OnboardAvatarUpdateDnaRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import com.go.disney.disneycruise.unity.api.onboard.common.OnBoardGameCloseRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.common.OnBoardGameInitRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.questengine.OnBoardQuestEngineRequestHandler;
import com.go.disney.disneycruise.unity.api.onboard.questengine.OnBoardQuestEngineRequestHandler_Factory;
import com.go.disney.disneycruise.unity.api.onboard.questengine.remote.DCLQuestAPIClient;
import com.go.disney.disneycruise.unity.api.onboard.questengine.remote.DCLQuestAPIClient_Factory;
import com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity;
import com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity_MembersInjector;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerUnityComponent {
    private DaggerUnityComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private UnityModule unityModule;

        private Builder() {
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public UnityComponent build() {
            if (this.unityModule == null) {
                this.unityModule = new UnityModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new UnityComponentImpl(this.unityModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class UnityComponentImpl implements UnityComponent {
        Provider<AddOutfitUseCase> addOutfitUseCaseProvider;
        Provider<AnalyticsActionLogAPIClient> analyticsActionLogAPIClientProvider;
        Provider<AnalyticsAnalyticsStateLogAPIClient> analyticsAnalyticsStateLogAPIClientProvider;
        Provider<AvatarInitUseCase> avatarInitUseCaseProvider;
        Provider<DCLQuestAPIClient> dCLQuestAPIClientProvider;
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        Provider<GetAvatarDataUseCase> getAvatarDataUseCaseProvider;
        Provider<GetInventoryItemUseCase> getInventoryItemUseCaseProvider;
        Provider<MarkItemAsSeenUseCase> markItemAsSeenUseCaseProvider;
        Provider<OnBoardGetAssetFileRequestHandler> onBoardGetAssetFileRequestHandlerProvider;
        Provider<OnBoardQuestEngineRequestHandler> onBoardQuestEngineRequestHandlerProvider;
        Provider<OnBoardTrackActionRequestHandler> onBoardTrackActionRequestHandlerProvider;
        Provider<OnBoardTrackStateRequestHandler> onBoardTrackStateRequestHandlerProvider;
        Provider<OnboardAvatarAddOutfitRequestHandler> onboardAvatarAddOutfitRequestHandlerProvider;
        Provider<OnboardAvatarGetDataRequestHandler> onboardAvatarGetDataRequestHandlerProvider;
        Provider<OnboardAvatarGetItemInfoRequestHandler> onboardAvatarGetItemInfoRequestHandlerProvider;
        Provider<OnboardAvatarInitRequestHandler> onboardAvatarInitRequestHandlerProvider;
        Provider<OnboardAvatarMarkItemAsSeenRequestHandler> onboardAvatarMarkItemAsSeenRequestHandlerProvider;
        Provider<OnboardAvatarRemoveOutfitRequestHandler> onboardAvatarRemoveOutfitRequestHandlerProvider;
        Provider<OnboardAvatarUpdateDnaRequestHandler> onboardAvatarUpdateDnaRequestHandlerProvider;
        Provider<PlayRemoteConfigManager> playRemoteConfigInterfaceProvider;
        Provider<AssetManager> provideAssetManagerProvider;
        Provider<AvatarApiClient> provideAvatarApiClientProvider;
        Provider<ConfigBaseProxy> provideConfigProxyProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<ContainerApiManager> provideOnBoardApiManagerProvider;
        Provider<RetrofitHelper> provideRetrofitHelperProvider;
        Provider<RemoveOutfitUseCase> removeOutfitUseCaseProvider;
        private final UnityComponentImpl unityComponentImpl = this;
        Provider<UpdateAvatarDnaUseCase> updateAvatarDnaUseCaseProvider;

        UnityComponentImpl(UnityModule unityModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            initialize(unityModule, dclOnBoardCommonsComponent);
            initialize2(unityModule, dclOnBoardCommonsComponent);
        }

        private void initialize(UnityModule unityModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponent);
            this.provideConfigProxyProvider = new ProvideConfigProxyProvider(dclOnBoardCommonsComponent);
            PlayRemoteConfigInterfaceProvider playRemoteConfigInterfaceProvider = new PlayRemoteConfigInterfaceProvider(dclOnBoardCommonsComponent);
            this.playRemoteConfigInterfaceProvider = playRemoteConfigInterfaceProvider;
            Provider<AvatarApiClient> provider = DoubleCheck.provider(UnityModule_ProvideAvatarApiClientFactory.create(unityModule, this.provideGuestDataProvider, this.provideConfigProxyProvider, playRemoteConfigInterfaceProvider));
            this.provideAvatarApiClientProvider = provider;
            AvatarInitUseCase_Factory avatarInitUseCase_FactoryCreate = AvatarInitUseCase_Factory.create(provider);
            this.avatarInitUseCaseProvider = avatarInitUseCase_FactoryCreate;
            this.onboardAvatarInitRequestHandlerProvider = OnboardAvatarInitRequestHandler_Factory.create(avatarInitUseCase_FactoryCreate);
            GetAvatarDataUseCase_Factory getAvatarDataUseCase_FactoryCreate = GetAvatarDataUseCase_Factory.create(this.provideAvatarApiClientProvider);
            this.getAvatarDataUseCaseProvider = getAvatarDataUseCase_FactoryCreate;
            this.onboardAvatarGetDataRequestHandlerProvider = OnboardAvatarGetDataRequestHandler_Factory.create(getAvatarDataUseCase_FactoryCreate);
            UpdateAvatarDnaUseCase_Factory updateAvatarDnaUseCase_FactoryCreate = UpdateAvatarDnaUseCase_Factory.create(this.provideAvatarApiClientProvider);
            this.updateAvatarDnaUseCaseProvider = updateAvatarDnaUseCase_FactoryCreate;
            this.onboardAvatarUpdateDnaRequestHandlerProvider = OnboardAvatarUpdateDnaRequestHandler_Factory.create(updateAvatarDnaUseCase_FactoryCreate);
            MarkItemAsSeenUseCase_Factory markItemAsSeenUseCase_FactoryCreate = MarkItemAsSeenUseCase_Factory.create(this.provideAvatarApiClientProvider);
            this.markItemAsSeenUseCaseProvider = markItemAsSeenUseCase_FactoryCreate;
            this.onboardAvatarMarkItemAsSeenRequestHandlerProvider = OnboardAvatarMarkItemAsSeenRequestHandler_Factory.create(markItemAsSeenUseCase_FactoryCreate);
            GetInventoryItemUseCase_Factory getInventoryItemUseCase_FactoryCreate = GetInventoryItemUseCase_Factory.create(this.provideAvatarApiClientProvider);
            this.getInventoryItemUseCaseProvider = getInventoryItemUseCase_FactoryCreate;
            this.onboardAvatarGetItemInfoRequestHandlerProvider = OnboardAvatarGetItemInfoRequestHandler_Factory.create(getInventoryItemUseCase_FactoryCreate);
            AddOutfitUseCase_Factory addOutfitUseCase_FactoryCreate = AddOutfitUseCase_Factory.create(this.provideAvatarApiClientProvider);
            this.addOutfitUseCaseProvider = addOutfitUseCase_FactoryCreate;
            this.onboardAvatarAddOutfitRequestHandlerProvider = OnboardAvatarAddOutfitRequestHandler_Factory.create(addOutfitUseCase_FactoryCreate);
            RemoveOutfitUseCase_Factory removeOutfitUseCase_FactoryCreate = RemoveOutfitUseCase_Factory.create(this.provideAvatarApiClientProvider);
            this.removeOutfitUseCaseProvider = removeOutfitUseCase_FactoryCreate;
            this.onboardAvatarRemoveOutfitRequestHandlerProvider = OnboardAvatarRemoveOutfitRequestHandler_Factory.create(removeOutfitUseCase_FactoryCreate);
            ProvideAssetManagerProvider provideAssetManagerProvider = new ProvideAssetManagerProvider(dclOnBoardCommonsComponent);
            this.provideAssetManagerProvider = provideAssetManagerProvider;
            this.onBoardGetAssetFileRequestHandlerProvider = OnBoardGetAssetFileRequestHandler_Factory.create(provideAssetManagerProvider);
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponent);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            AnalyticsActionLogAPIClient_Factory analyticsActionLogAPIClient_FactoryCreate = AnalyticsActionLogAPIClient_Factory.create(provideDclOnBoardAnalyticsHelperProvider);
            this.analyticsActionLogAPIClientProvider = analyticsActionLogAPIClient_FactoryCreate;
            this.onBoardTrackActionRequestHandlerProvider = OnBoardTrackActionRequestHandler_Factory.create(analyticsActionLogAPIClient_FactoryCreate);
            AnalyticsAnalyticsStateLogAPIClient_Factory analyticsAnalyticsStateLogAPIClient_FactoryCreate = AnalyticsAnalyticsStateLogAPIClient_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            this.analyticsAnalyticsStateLogAPIClientProvider = analyticsAnalyticsStateLogAPIClient_FactoryCreate;
            this.onBoardTrackStateRequestHandlerProvider = OnBoardTrackStateRequestHandler_Factory.create(analyticsAnalyticsStateLogAPIClient_FactoryCreate);
        }

        private void initialize2(UnityModule unityModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            ProvideRetrofitHelperProvider provideRetrofitHelperProvider = new ProvideRetrofitHelperProvider(dclOnBoardCommonsComponent);
            this.provideRetrofitHelperProvider = provideRetrofitHelperProvider;
            DCLQuestAPIClient_Factory dCLQuestAPIClient_FactoryCreate = DCLQuestAPIClient_Factory.create(this.provideConfigProxyProvider, provideRetrofitHelperProvider, this.provideGuestDataProvider);
            this.dCLQuestAPIClientProvider = dCLQuestAPIClient_FactoryCreate;
            this.onBoardQuestEngineRequestHandlerProvider = OnBoardQuestEngineRequestHandler_Factory.create(dCLQuestAPIClient_FactoryCreate);
            this.provideOnBoardApiManagerProvider = DoubleCheck.provider(UnityModule_ProvideOnBoardApiManagerFactory.create(unityModule, this.onboardAvatarInitRequestHandlerProvider, this.onboardAvatarGetDataRequestHandlerProvider, OnboardAvatarOpenRequestHandler_Factory.create(), OnboardAvatarCloseRequestHandler_Factory.create(), this.onboardAvatarUpdateDnaRequestHandlerProvider, this.onboardAvatarMarkItemAsSeenRequestHandlerProvider, this.onboardAvatarGetItemInfoRequestHandlerProvider, this.onboardAvatarAddOutfitRequestHandlerProvider, this.onboardAvatarRemoveOutfitRequestHandlerProvider, OnBoardGameInitRequestHandler_Factory.create(), OnBoardGameCloseRequestHandler_Factory.create(), this.onBoardGetAssetFileRequestHandlerProvider, this.onBoardTrackActionRequestHandlerProvider, this.onBoardTrackStateRequestHandlerProvider, this.onBoardQuestEngineRequestHandlerProvider));
        }

        @Override // com.go.disney.disneycruise.unity.di.UnityComponent
        public void inject(DuaInterstitialActivity duaInterstitialActivity) {
            injectDuaInterstitialActivity(duaInterstitialActivity);
        }

        private DuaInterstitialActivity injectDuaInterstitialActivity(DuaInterstitialActivity duaInterstitialActivity) {
            DuaInterstitialActivity_MembersInjector.injectOnboardAnalyticsHelper(duaInterstitialActivity, (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper()));
            DuaInterstitialActivity_MembersInjector.injectApiManager(duaInterstitialActivity, (ContainerApiManager) this.provideOnBoardApiManagerProvider.get());
            return duaInterstitialActivity;
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1700get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideConfigProxyProvider implements Provider<ConfigBaseProxy> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideConfigProxyProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ConfigBaseProxy m1698get() {
                return (ConfigBaseProxy) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideConfigProxy());
            }
        }

        private static final class PlayRemoteConfigInterfaceProvider implements Provider<PlayRemoteConfigManager> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            PlayRemoteConfigInterfaceProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public PlayRemoteConfigManager m1696get() {
                return (PlayRemoteConfigManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.playRemoteConfigInterface());
            }
        }

        private static final class ProvideAssetManagerProvider implements Provider<AssetManager> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssetManagerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AssetManager m1697get() {
                return (AssetManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssetManager());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m1699get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideRetrofitHelperProvider implements Provider<RetrofitHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRetrofitHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RetrofitHelper m1701get() {
                return (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRetrofitHelper());
            }
        }
    }
}
