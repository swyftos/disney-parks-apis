package com.disney.wdpro.share_lib;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public enum ShareType {
    WECHAT_SHARE(0, true),
    WECHAT_SHARE_PIC(2, true),
    WECHAT_SHARE_MINI_PROGRAM(1, true);

    private boolean enable;
    private int shareType;

    ShareType(int i) {
        this(i, true);
    }

    ShareType(int i, boolean z) {
        this.shareType = i;
        this.enable = z;
    }

    public int getShareType() {
        return this.shareType;
    }

    public boolean isEnable() {
        return this.enable;
    }
}
