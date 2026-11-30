package com.disney.wdpro.dine.mvvm.common.adapter;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class SimpleDividerDA_Factory implements e<SimpleDividerDA> {

    private static final class InstanceHolder {
        static final SimpleDividerDA_Factory INSTANCE = new SimpleDividerDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SimpleDividerDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleDividerDA newInstance() {
        return new SimpleDividerDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleDividerDA m263get() {
        return newInstance();
    }
}
