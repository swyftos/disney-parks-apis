package com.go.disney.disneycruise.unity.api.onboard.common;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardGameInitRequestHandler_Factory implements Factory<OnBoardGameInitRequestHandler> {
    @Override // javax.inject.Provider
    public OnBoardGameInitRequestHandler get() {
        return newInstance();
    }

    public static OnBoardGameInitRequestHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OnBoardGameInitRequestHandler newInstance() {
        return new OnBoardGameInitRequestHandler();
    }

    private static final class InstanceHolder {
        static final OnBoardGameInitRequestHandler_Factory INSTANCE = new OnBoardGameInitRequestHandler_Factory();

        private InstanceHolder() {
        }
    }
}
