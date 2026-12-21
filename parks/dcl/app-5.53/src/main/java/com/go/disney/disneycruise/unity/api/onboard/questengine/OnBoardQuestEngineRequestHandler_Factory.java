package com.go.disney.disneycruise.unity.api.onboard.questengine;

import com.go.disney.disneycruise.unity.api.onboard.questengine.remote.DCLQuestAPIClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardQuestEngineRequestHandler_Factory implements Factory<OnBoardQuestEngineRequestHandler> {
    private final Provider<DCLQuestAPIClient> dclQuestAPIClientProvider;

    private OnBoardQuestEngineRequestHandler_Factory(Provider<DCLQuestAPIClient> provider) {
        this.dclQuestAPIClientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardQuestEngineRequestHandler m1694get() {
        return newInstance((DCLQuestAPIClient) this.dclQuestAPIClientProvider.get());
    }

    public static OnBoardQuestEngineRequestHandler_Factory create(Provider<DCLQuestAPIClient> provider) {
        return new OnBoardQuestEngineRequestHandler_Factory(provider);
    }

    public static OnBoardQuestEngineRequestHandler newInstance(DCLQuestAPIClient dCLQuestAPIClient) {
        return new OnBoardQuestEngineRequestHandler(dCLQuestAPIClient);
    }
}
