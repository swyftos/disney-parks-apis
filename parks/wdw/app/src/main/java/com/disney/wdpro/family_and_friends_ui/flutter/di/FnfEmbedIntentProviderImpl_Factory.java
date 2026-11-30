package com.disney.wdpro.family_and_friends_ui.flutter.di;

import jm0.e;

/* JADX INFO: loaded from: classes4.dex */
public final class FnfEmbedIntentProviderImpl_Factory implements e<FnfEmbedIntentProviderImpl> {

    private static final class InstanceHolder {
        static final FnfEmbedIntentProviderImpl_Factory INSTANCE = new FnfEmbedIntentProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static FnfEmbedIntentProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FnfEmbedIntentProviderImpl newInstance() {
        return new FnfEmbedIntentProviderImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FnfEmbedIntentProviderImpl m109get() {
        return newInstance();
    }
}
