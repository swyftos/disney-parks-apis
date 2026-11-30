package com.disney.wdpro.dine.mvvm.conflict.adapter;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class ConflictHeaderDA_Factory implements e<ConflictHeaderDA> {

    private static final class InstanceHolder {
        static final ConflictHeaderDA_Factory INSTANCE = new ConflictHeaderDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ConflictHeaderDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ConflictHeaderDA newInstance() {
        return new ConflictHeaderDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictHeaderDA m333get() {
        return newInstance();
    }
}
