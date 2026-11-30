package com.snap.camerakit.internal;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m5 implements dz5 {
    public final int a;
    public MediaCodecInfo[] b;

    public m5(boolean z, boolean z2) {
        this.a = (z || z2) ? 1 : 0;
    }

    @Override // com.snap.camerakit.internal.dz5
    public final boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // com.snap.camerakit.internal.dz5
    public final boolean b() {
        return true;
    }

    @Override // com.snap.camerakit.internal.dz5
    public final int a() {
        if (this.b == null) {
            this.b = new MediaCodecList(this.a).getCodecInfos();
        }
        return this.b.length;
    }

    @Override // com.snap.camerakit.internal.dz5
    public final boolean b(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // com.snap.camerakit.internal.dz5
    public final MediaCodecInfo a(int i) {
        if (this.b == null) {
            this.b = new MediaCodecList(this.a).getCodecInfos();
        }
        return this.b[i];
    }
}
