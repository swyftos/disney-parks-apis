package org.bouncycastle.cms;

import org.bouncycastle.util.Selector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public abstract class RecipientId implements Selector {
    public static final int kek = 1;
    public static final int keyAgree = 2;
    public static final int keyTrans = 0;
    public static final int password = 3;
    private final int type;

    protected RecipientId(int i) {
        this.type = i;
    }

    public abstract Object clone();

    public int getType() {
        return this.type;
    }
}
