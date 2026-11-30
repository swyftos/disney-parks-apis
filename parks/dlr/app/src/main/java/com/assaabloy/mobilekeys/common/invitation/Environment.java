package com.assaabloy.mobilekeys.common.invitation;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public enum Environment {
    PROD(0),
    PRE_PROD(1),
    TEST(2),
    DEV(3),
    LOCAL(4),
    INTEGRATION(5),
    ACCEPTANCE(6);

    private final int environmentCode;

    Environment(int i) {
        this.environmentCode = i;
    }

    public final int environmentCode() {
        return this.environmentCode;
    }
}
