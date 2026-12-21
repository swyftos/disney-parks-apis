package com.go.disney.disneycruise.unity.api.onboard.common;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardGameInitRequestHandler_Factory implements Factory<OnBoardGameInitRequestHandler> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardGameInitRequestHandler m1693get() {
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
