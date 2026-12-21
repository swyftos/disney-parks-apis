package com.couchbase.lite.internal.core;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public enum C4ReplicatorMode {
    C4_DISABLED(0),
    C4_PASSIVE(1),
    C4_ONE_SHOT(2),
    C4_CONTINUOUS(3);

    private final int val;

    C4ReplicatorMode(int i) {
        this.val = i;
    }

    public int getVal() {
        return this.val;
    }
}
