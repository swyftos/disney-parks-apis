package com.go.disney.disneycruise.unity.api.onboard.common;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardGameCloseRequestHandler_Factory implements Factory<OnBoardGameCloseRequestHandler> {
    @Override // javax.inject.Provider
    public OnBoardGameCloseRequestHandler get() {
        return newInstance();
    }

    public static OnBoardGameCloseRequestHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OnBoardGameCloseRequestHandler newInstance() {
        return new OnBoardGameCloseRequestHandler();
    }

    private static final class InstanceHolder {
        static final OnBoardGameCloseRequestHandler_Factory INSTANCE = new OnBoardGameCloseRequestHandler_Factory();

        private InstanceHolder() {
        }
    }
}
