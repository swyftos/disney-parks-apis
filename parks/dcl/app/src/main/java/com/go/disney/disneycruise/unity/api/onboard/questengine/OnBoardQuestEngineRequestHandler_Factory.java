package com.go.disney.disneycruise.unity.api.onboard.questengine;

import com.go.disney.disneycruise.unity.api.onboard.questengine.remote.DCLQuestAPIClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardQuestEngineRequestHandler_Factory implements Factory<OnBoardQuestEngineRequestHandler> {
    private final Provider<DCLQuestAPIClient> dclQuestAPIClientProvider;

    private OnBoardQuestEngineRequestHandler_Factory(Provider<DCLQuestAPIClient> provider) {
        this.dclQuestAPIClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnBoardQuestEngineRequestHandler get() {
        return newInstance(this.dclQuestAPIClientProvider.get());
    }

    public static OnBoardQuestEngineRequestHandler_Factory create(Provider<DCLQuestAPIClient> provider) {
        return new OnBoardQuestEngineRequestHandler_Factory(provider);
    }

    public static OnBoardQuestEngineRequestHandler newInstance(DCLQuestAPIClient dCLQuestAPIClient) {
        return new OnBoardQuestEngineRequestHandler(dCLQuestAPIClient);
    }
}
