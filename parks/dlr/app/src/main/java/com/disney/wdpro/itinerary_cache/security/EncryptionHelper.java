package com.disney.wdpro.itinerary_cache.security;

import com.disney.wdpro.itinerary_cache.BuildConfig;
import lm.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class EncryptionHelper {
    private static final String TAG = "EncryptionHelper";
    private static EncryptionHelper instance;

    private EncryptionHelper() {
    }

    public static EncryptionHelper getInstance() {
        if (instance == null) {
            instance = new EncryptionHelper();
        }
        return instance;
    }

    public final String decrypt(String str) {
        try {
            return e.INSTANCE.c(str, BuildConfig.LIBRARY_PACKAGE_NAME);
        } catch (Exception e) {
            e.getCause();
            e.getMessage();
            return null;
        }
    }

    public final String encrypt(String str) {
        try {
            return e.INSTANCE.e(str, BuildConfig.LIBRARY_PACKAGE_NAME);
        } catch (Exception e) {
            e.getCause();
            e.getMessage();
            return null;
        }
    }
}
