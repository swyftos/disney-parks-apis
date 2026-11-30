package com.baidu.platform.comapi.bmsdk.style;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BmGifResource extends BmDrawableResource {
    private BmGifResource() {
        super(58, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetData(long j, byte[] bArr, int i, int i2, int i3);
}
