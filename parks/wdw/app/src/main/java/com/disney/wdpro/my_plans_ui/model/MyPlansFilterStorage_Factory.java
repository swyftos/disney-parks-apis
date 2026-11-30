package com.disney.wdpro.my_plans_ui.model;

import jm0.e;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansFilterStorage_Factory implements e<MyPlansFilterStorage> {

    private static final class InstanceHolder {
        static final MyPlansFilterStorage_Factory INSTANCE = new MyPlansFilterStorage_Factory();

        private InstanceHolder() {
        }
    }

    public static MyPlansFilterStorage_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MyPlansFilterStorage newInstance() {
        return new MyPlansFilterStorage();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansFilterStorage m267get() {
        return newInstance();
    }
}
