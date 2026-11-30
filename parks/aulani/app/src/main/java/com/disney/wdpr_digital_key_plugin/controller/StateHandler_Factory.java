package com.disney.wdpr_digital_key_plugin.controller;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class StateHandler_Factory implements Factory<StateHandler> {
    private static final StateHandler_Factory INSTANCE = new StateHandler_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StateHandler m420get() {
        return provideInstance();
    }

    public static StateHandler provideInstance() {
        return new StateHandler();
    }

    public static StateHandler_Factory create() {
        return INSTANCE;
    }

    public static StateHandler newStateHandler() {
        return new StateHandler();
    }
}
