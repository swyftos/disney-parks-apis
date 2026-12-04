package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes6.dex */
public class AESWrapEngine extends RFC3394WrapEngine {
    public AESWrapEngine() {
        super(new AESEngine());
    }

    public AESWrapEngine(boolean z) {
        super(new AESEngine(), z);
    }
}
