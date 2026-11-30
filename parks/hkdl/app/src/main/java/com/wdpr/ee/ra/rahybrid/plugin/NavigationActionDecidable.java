package com.wdpr.ee.ra.rahybrid.plugin;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface NavigationActionDecidable {
    public static final int ALLOW = 1;
    public static final int CANCEL = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface NavigationActionPolicy {
    }

    int decidePolicy(String str);
}
