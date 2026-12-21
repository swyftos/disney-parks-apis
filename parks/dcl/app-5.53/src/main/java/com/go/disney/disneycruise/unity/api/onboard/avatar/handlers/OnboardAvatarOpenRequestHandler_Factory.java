package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardAvatarOpenRequestHandler_Factory implements Factory<OnboardAvatarOpenRequestHandler> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardAvatarOpenRequestHandler m1682get() {
        return newInstance();
    }

    public static OnboardAvatarOpenRequestHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OnboardAvatarOpenRequestHandler newInstance() {
        return new OnboardAvatarOpenRequestHandler();
    }

    private static final class InstanceHolder {
        static final OnboardAvatarOpenRequestHandler_Factory INSTANCE = new OnboardAvatarOpenRequestHandler_Factory();

        private InstanceHolder() {
        }
    }
}
