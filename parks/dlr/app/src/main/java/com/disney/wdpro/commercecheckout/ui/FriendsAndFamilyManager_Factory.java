package com.disney.wdpro.commercecheckout.ui;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FriendsAndFamilyManager_Factory implements e<FriendsAndFamilyManager> {

    private static final class InstanceHolder {
        static final FriendsAndFamilyManager_Factory INSTANCE = new FriendsAndFamilyManager_Factory();

        private InstanceHolder() {
        }
    }

    public static FriendsAndFamilyManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FriendsAndFamilyManager newInstance() {
        return new FriendsAndFamilyManager();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsAndFamilyManager m27get() {
        return newInstance();
    }
}
