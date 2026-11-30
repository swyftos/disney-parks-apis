package com.snap.camerakit.internal;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v86 implements dz5 {
    @Override // com.snap.camerakit.internal.dz5
    public final int a() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.snap.camerakit.internal.dz5
    public final boolean b(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // com.snap.camerakit.internal.dz5
    public final MediaCodecInfo a(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // com.snap.camerakit.internal.dz5
    public final boolean b() {
        return false;
    }

    @Override // com.snap.camerakit.internal.dz5
    public final boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }
}
