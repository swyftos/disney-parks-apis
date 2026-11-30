package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarOpenRequestHandler_Factory implements Factory<OnboardAvatarOpenRequestHandler> {
    @Override // javax.inject.Provider
    public OnboardAvatarOpenRequestHandler get() {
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
