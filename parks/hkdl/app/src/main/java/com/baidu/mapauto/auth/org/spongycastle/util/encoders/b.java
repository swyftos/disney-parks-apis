package com.baidu.mapauto.auth.org.spongycastle.util.encoders;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public final byte[] a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public final byte[] b = new byte[BmTrackAnimation.TRACK_MOVE_FORWARD];

    public b() {
        a();
    }

    public final void a() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.b;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = -1;
            i2++;
        }
        while (true) {
            byte[] bArr2 = this.a;
            if (i >= bArr2.length) {
                return;
            }
            this.b[bArr2[i]] = (byte) i;
            i++;
        }
    }
}
