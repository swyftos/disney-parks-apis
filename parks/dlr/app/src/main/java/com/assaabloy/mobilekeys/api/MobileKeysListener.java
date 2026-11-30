package com.assaabloy.mobilekeys.api;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface MobileKeysListener {
    public static final int ENDPOINT_INFO = 1;
    public static final int KEYS_CHANGED = 2;
    public static final int NONE = 0;

    void onMobileKeysChanged(int i);
}
