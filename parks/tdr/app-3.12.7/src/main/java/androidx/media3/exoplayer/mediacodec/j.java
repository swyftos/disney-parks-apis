package androidx.media3.exoplayer.mediacodec;

import J0.C0889h;
import J0.y;
import M0.C1466a;
import M0.G;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;

/* JADX INFO: compiled from: MediaCodecInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f20296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f20300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f20301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f20302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f20303k;

    j(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f20293a = (String) C1466a.e(str);
        this.f20294b = str2;
        this.f20295c = str3;
        this.f20296d = codecCapabilities;
        this.f20300h = z10;
        this.f20301i = z11;
        this.f20302j = z12;
        this.f20297e = z13;
        this.f20298f = z14;
        this.f20299g = z15;
        this.f20303k = y.o(str2);
    }

    private static boolean A(String str, int i10) {
        if (!"video/hevc".equals(str) || 2 != i10) {
            return false;
        }
        String str2 = G.f7400b;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    private static boolean B(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(G.f7400b)) ? false : true;
    }

    public static j C(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new j(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !h(codecCapabilities) || z(str)) ? false : true, codecCapabilities != null && s(codecCapabilities), z14 || (codecCapabilities != null && q(codecCapabilities)));
    }

    private static int a(String str, String str2, int i10) {
        int i11;
        if (i10 > 1 || ((G.f7399a >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i10;
        }
        if ("audio/ac3".equals(str2)) {
            i11 = 6;
        } else {
            i11 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        M0.m.h("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i10 + " to " + i11 + "]");
        return i11;
    }

    private static Point c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(G.j(i10, widthAlignment) * widthAlignment, G.j(i11, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointC = c(videoCapabilities, i10, i11);
        int i12 = pointC.x;
        int i13 = pointC.y;
        return (d10 == -1.0d || d10 < 1.0d) ? videoCapabilities.isSizeSupported(i12, i13) : videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
    }

    private static MediaCodecInfo.CodecProfileLevel[] f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i10 = 1024;
        } else if (iIntValue >= 120000000) {
            i10 = 512;
        } else if (iIntValue >= 60000000) {
            i10 = 256;
        } else if (iIntValue >= 30000000) {
            i10 = 128;
        } else if (iIntValue >= 18000000) {
            i10 = 64;
        } else if (iIntValue >= 12000000) {
            i10 = 32;
        } else if (iIntValue >= 7200000) {
            i10 = 16;
        } else if (iIntValue >= 3600000) {
            i10 = 8;
        } else if (iIntValue >= 1800000) {
            i10 = 4;
        } else {
            i10 = iIntValue >= 800000 ? 2 : 1;
        }
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i10;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean k(J0.r rVar, boolean z10) {
        Pair<Integer, Integer> pairR = MediaCodecUtil.r(rVar);
        if (pairR == null) {
            return true;
        }
        int iIntValue = ((Integer) pairR.first).intValue();
        int iIntValue2 = ((Integer) pairR.second).intValue();
        if ("video/dolby-vision".equals(rVar.f3463n)) {
            if (!"video/avc".equals(this.f20294b)) {
                iIntValue = "video/hevc".equals(this.f20294b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f20303k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = g();
        if (G.f7399a <= 23 && "video/x-vnd.on2.vp9".equals(this.f20294b) && codecProfileLevelArrG.length == 0) {
            codecProfileLevelArrG = f(this.f20296d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrG) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z10) && !A(this.f20294b, iIntValue))) {
                return true;
            }
        }
        w("codec.profileLevel, " + rVar.f3459j + ", " + this.f20295c);
        return false;
    }

    private boolean o(J0.r rVar) {
        return this.f20294b.equals(rVar.f3463n) || this.f20294b.equals(MediaCodecUtil.m(rVar));
    }

    private static boolean q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return G.f7399a >= 21 && r(codecCapabilities);
    }

    private static boolean r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return G.f7399a >= 21 && t(codecCapabilities);
    }

    private static boolean t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void v(String str) {
        M0.m.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f20293a + ", " + this.f20294b + "] [" + G.f7403e + "]");
    }

    private void w(String str) {
        M0.m.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f20293a + ", " + this.f20294b + "] [" + G.f7403e + "]");
    }

    private static boolean x(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean y(String str) {
        return G.f7402d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean z(String str) {
        if (G.f7399a > 22) {
            return false;
        }
        String str2 = G.f7402d;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    public Point b(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f20296d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, i10, i11);
    }

    public Q0.c e(J0.r rVar, J0.r rVar2) {
        J0.r rVar3;
        J0.r rVar4;
        int i10 = !G.c(rVar.f3463n, rVar2.f3463n) ? 8 : 0;
        if (this.f20303k) {
            if (rVar.f3472w != rVar2.f3472w) {
                i10 |= 1024;
            }
            if (!this.f20297e && (rVar.f3469t != rVar2.f3469t || rVar.f3470u != rVar2.f3470u)) {
                i10 |= 512;
            }
            if ((!C0889h.h(rVar.f3438A) || !C0889h.h(rVar2.f3438A)) && !G.c(rVar.f3438A, rVar2.f3438A)) {
                i10 |= 2048;
            }
            if (y(this.f20293a) && !rVar.e(rVar2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new Q0.c(this.f20293a, rVar, rVar2, rVar.e(rVar2) ? 3 : 2, 0);
            }
            rVar3 = rVar;
            rVar4 = rVar2;
        } else {
            rVar3 = rVar;
            rVar4 = rVar2;
            if (rVar3.f3439B != rVar4.f3439B) {
                i10 |= 4096;
            }
            if (rVar3.f3440C != rVar4.f3440C) {
                i10 |= 8192;
            }
            if (rVar3.f3441D != rVar4.f3441D) {
                i10 |= 16384;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.f20294b)) {
                Pair<Integer, Integer> pairR = MediaCodecUtil.r(rVar3);
                Pair<Integer, Integer> pairR2 = MediaCodecUtil.r(rVar4);
                if (pairR != null && pairR2 != null) {
                    int iIntValue = ((Integer) pairR.first).intValue();
                    int iIntValue2 = ((Integer) pairR2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new Q0.c(this.f20293a, rVar3, rVar4, 3, 0);
                    }
                }
            }
            if (!rVar3.e(rVar4)) {
                i10 |= 32;
            }
            if (x(this.f20294b)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new Q0.c(this.f20293a, rVar3, rVar4, 1, 0);
            }
        }
        return new Q0.c(this.f20293a, rVar3, rVar4, 0, i10);
    }

    public MediaCodecInfo.CodecProfileLevel[] g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f20296d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean i(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f20296d;
        if (codecCapabilities == null) {
            w("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("channelCount.aCaps");
            return false;
        }
        if (a(this.f20293a, this.f20294b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        w("channelCount.support, " + i10);
        return false;
    }

    public boolean j(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f20296d;
        if (codecCapabilities == null) {
            w("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        w("sampleRate.support, " + i10);
        return false;
    }

    public boolean l(J0.r rVar) {
        return o(rVar) && k(rVar, false);
    }

    public boolean m(J0.r rVar) throws MediaCodecUtil.DecoderQueryException {
        int i10;
        int i11;
        int i12;
        if (!o(rVar) || !k(rVar, true)) {
            return false;
        }
        if (!this.f20303k) {
            return G.f7399a < 21 || (((i10 = rVar.f3440C) == -1 || j(i10)) && ((i11 = rVar.f3439B) == -1 || i(i11)));
        }
        int i13 = rVar.f3469t;
        if (i13 <= 0 || (i12 = rVar.f3470u) <= 0) {
            return true;
        }
        if (G.f7399a >= 21) {
            return u(i13, i12, rVar.f3471v);
        }
        boolean z10 = i13 * i12 <= MediaCodecUtil.L();
        if (!z10) {
            w("legacyFrameSize, " + rVar.f3469t + "x" + rVar.f3470u);
        }
        return z10;
    }

    public boolean n() {
        if (G.f7399a >= 29 && "video/x-vnd.on2.vp9".equals(this.f20294b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean p(J0.r rVar) {
        if (this.f20303k) {
            return this.f20297e;
        }
        Pair<Integer, Integer> pairR = MediaCodecUtil.r(rVar);
        return pairR != null && ((Integer) pairR.first).intValue() == 42;
    }

    public String toString() {
        return this.f20293a;
    }

    public boolean u(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f20296d;
        if (codecCapabilities == null) {
            w("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            w("sizeAndRate.vCaps");
            return false;
        }
        if (G.f7399a >= 29) {
            int iC = k.c(videoCapabilities, i10, i11, d10);
            if (iC == 2) {
                return true;
            }
            if (iC == 1) {
                w("sizeAndRate.cover, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
        }
        if (!d(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || !B(this.f20293a) || !d(videoCapabilities, i11, i10, d10)) {
                w("sizeAndRate.support, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
            v("sizeAndRate.rotated, " + i10 + "x" + i11 + "@" + d10);
        }
        return true;
    }
}
