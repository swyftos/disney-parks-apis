package com.disney.wdpro.support.permissions;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class PermissionsUtil_Factory implements Factory<PermissionsUtil> {
    private static final PermissionsUtil_Factory INSTANCE = new PermissionsUtil_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PermissionsUtil m129get() {
        return provideInstance();
    }

    public static PermissionsUtil provideInstance() {
        return new PermissionsUtil();
    }

    public static PermissionsUtil_Factory create() {
        return INSTANCE;
    }

    public static PermissionsUtil newPermissionsUtil() {
        return new PermissionsUtil();
    }
}
