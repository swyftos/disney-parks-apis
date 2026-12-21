package com.go.disney.disneycruise.onboard.feature.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.onboard.feature.notifications.OnBoardPNHelper;
import com.go.disney.disneycruise.onboard.feature.notifications.OnBoardPNHelper_Factory;
import com.go.disney.disneycruise.onboard.repositories.OnBoardPNRepository;
import com.go.disney.disneycruise.onboard.repositories.OnBoardPNRepository_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardComponent {
    private DaggerDclOnBoardComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ChatComponent chatComponent;
        private DclOnBoardModule dclOnBoardModule;

        private Builder() {
        }

        public Builder dclOnBoardModule(DclOnBoardModule dclOnBoardModule) {
            this.dclOnBoardModule = (DclOnBoardModule) Preconditions.checkNotNull(dclOnBoardModule);
            return this;
        }

        public Builder chatComponent(ChatComponent chatComponent) {
            this.chatComponent = (ChatComponent) Preconditions.checkNotNull(chatComponent);
            return this;
        }

        public DclOnBoardComponent build() {
            if (this.dclOnBoardModule == null) {
                this.dclOnBoardModule = new DclOnBoardModule();
            }
            Preconditions.checkBuilderRequirement(this.chatComponent, ChatComponent.class);
            return new DclOnBoardComponentImpl(this.dclOnBoardModule, this.chatComponent);
        }
    }

    private static final class DclOnBoardComponentImpl implements DclOnBoardComponent {
        private final DclOnBoardComponentImpl dclOnBoardComponentImpl = this;
        Provider<OnBoardPNHelper> onBoardPNHelperProvider;
        Provider<OnBoardPNRepository> onBoardPNRepositoryProvider;
        Provider<ChatClient> provideChatClientProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<CoroutineDispatcher> provideIODispatcherProvider;

        DclOnBoardComponentImpl(DclOnBoardModule dclOnBoardModuleParam, ChatComponent chatComponentParam) {
            initialize(dclOnBoardModuleParam, chatComponentParam);
        }

        private void initialize(final DclOnBoardModule dclOnBoardModuleParam, final ChatComponent chatComponentParam) {
            this.provideChatClientProvider = new ProvideChatClientProvider(chatComponentParam);
            this.provideGuestDataProvider = new ProvideGuestDataProvider(chatComponentParam);
            DclOnBoardModule_ProvideIODispatcherFactory dclOnBoardModule_ProvideIODispatcherFactoryCreate = DclOnBoardModule_ProvideIODispatcherFactory.create(dclOnBoardModuleParam);
            this.provideIODispatcherProvider = dclOnBoardModule_ProvideIODispatcherFactoryCreate;
            Provider<OnBoardPNRepository> provider = DoubleCheck.provider(OnBoardPNRepository_Factory.create(this.provideChatClientProvider, this.provideGuestDataProvider, dclOnBoardModule_ProvideIODispatcherFactoryCreate));
            this.onBoardPNRepositoryProvider = provider;
            this.onBoardPNHelperProvider = DoubleCheck.provider(OnBoardPNHelper_Factory.create(provider));
        }

        @Override // com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponent
        public OnBoardPNHelper provideOnBoardPNHelper() {
            return (OnBoardPNHelper) this.onBoardPNHelperProvider.get();
        }

        private static final class ProvideChatClientProvider implements Provider<ChatClient> {
            private final ChatComponent chatComponent;

            ProvideChatClientProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ChatClient m1444get() {
                return (ChatClient) Preconditions.checkNotNullFromComponent(this.chatComponent.provideChatClient());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final ChatComponent chatComponent;

            ProvideGuestDataProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1445get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData());
            }
        }
    }
}
