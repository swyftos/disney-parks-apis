package org.pgpainless.algorithm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public enum KeyFlag {
    CERTIFY_OTHER(1),
    SIGN_DATA(2),
    ENCRYPT_COMMS(4),
    ENCRYPT_STORAGE(8),
    SPLIT(16),
    AUTHENTICATION(32),
    SHARED(128);

    private final int flag;

    KeyFlag(int i) {
        this.flag = i;
    }

    public int getFlag() {
        return this.flag;
    }

    public static int toBitmask(KeyFlag... keyFlagArr) {
        int flag = 0;
        for (KeyFlag keyFlag : keyFlagArr) {
            flag |= keyFlag.getFlag();
        }
        return flag;
    }

    public static boolean hasKeyFlag(int i, KeyFlag keyFlag) {
        return (i & keyFlag.getFlag()) == keyFlag.getFlag();
    }
}
