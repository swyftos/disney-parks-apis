package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardAvatarCloseRequestHandler_Factory implements Factory<OnboardAvatarCloseRequestHandler> {
    @Override // javax.inject.Provider
    public OnboardAvatarCloseRequestHandler get() {
        return newInstance();
    }

    public static OnboardAvatarCloseRequestHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OnboardAvatarCloseRequestHandler newInstance() {
        return new OnboardAvatarCloseRequestHandler();
    }

    private static final class InstanceHolder {
        static final OnboardAvatarCloseRequestHandler_Factory INSTANCE = new OnboardAvatarCloseRequestHandler_Factory();

        private InstanceHolder() {
        }
    }
}
