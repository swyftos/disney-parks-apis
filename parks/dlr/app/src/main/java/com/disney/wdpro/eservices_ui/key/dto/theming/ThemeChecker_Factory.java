package com.disney.wdpro.eservices_ui.key.dto.theming;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ThemeChecker_Factory implements e<ThemeChecker> {

    private static final class InstanceHolder {
        static final ThemeChecker_Factory INSTANCE = new ThemeChecker_Factory();

        private InstanceHolder() {
        }
    }

    public static ThemeChecker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ThemeChecker newInstance() {
        return new ThemeChecker();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ThemeChecker m75get() {
        return newInstance();
    }
}
