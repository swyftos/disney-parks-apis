package androidx.media3.exoplayer.mediacodec;

import K0.C0401h;
import K0.y;
import N0.C0574a;
import N0.G;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;

/* JADX INFO: compiled from: MediaCodecInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f10944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f10949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f10950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f10951k;

    j(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f10941a = (String) C0574a.e(str);
        this.f10942b = str2;
        this.f10943c = str3;
        this.f10944d = codecCapabilities;
        this.f10948h = z4;
        this.f10949i = z5;
        this.f10950j = z6;
        this.f10945e = z7;
        this.f10946f = z8;
        this.f10947g = z9;
        this.f10951k = y.o(str2);
    }

    private static boolean A(String str, int i5) {
        if (!"video/hevc".equals(str) || 2 != i5) {
            return false;
        }
        String str2 = G.f3053b;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    private static boolean B(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(G.f3053b)) ? false : true;
    }

    public static j C(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        return new j(str, str2, str3, codecCapabilities, z4, z5, z6, (z7 || codecCapabilities == null || !h(codecCapabilities) || z(str)) ? false : true, codecCapabilities != null && s(codecCapabilities), z8 || (codecCapabilities != null && q(codecCapabilities)));
    }

    private static int a(String str, String str2, int i5) {
        int i6;
        if (i5 > 1 || ((G.f3052a >= 26 && i5 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i5;
        }
        if ("audio/ac3".equals(str2)) {
            i6 = 6;
        } else {
            i6 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        N0.m.h("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i5 + " to " + i6 + "]");
        return i6;
    }

    private static Point c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i5, int i6) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(G.j(i5, widthAlignment) * widthAlignment, G.j(i6, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i5, int i6, double d5) {
        Point pointC = c(videoCapabilities, i5, i6);
        int i7 = pointC.x;
        int i8 = pointC.y;
        return (d5 == -1.0d || d5 < 1.0d) ? videoCapabilities.isSizeSupported(i7, i8) : videoCapabilities.areSizeAndRateSupported(i7, i8, Math.floor(d5));
    }

    private static MediaCodecInfo.CodecProfileLevel[] f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i5;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i5 = 1024;
        } else if (iIntValue >= 120000000) {
            i5 = 512;
        } else if (iIntValue >= 60000000) {
            i5 = 256;
        } else if (iIntValue >= 30000000) {
            i5 = 128;
        } else if (iIntValue >= 18000000) {
            i5 = 64;
        } else if (iIntValue >= 12000000) {
            i5 = 32;
        } else if (iIntValue >= 7200000) {
            i5 = 16;
        } else if (iIntValue >= 3600000) {
            i5 = 8;
        } else if (iIntValue >= 1800000) {
            i5 = 4;
        } else {
            i5 = iIntValue >= 800000 ? 2 : 1;
        }
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i5;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean k(K0.r rVar, boolean z4) {
        Pair<Integer, Integer> pairR = MediaCodecUtil.r(rVar);
        if (pairR == null) {
            return true;
        }
        int iIntValue = ((Integer) pairR.first).intValue();
        int iIntValue2 = ((Integer) pairR.second).intValue();
        if ("video/dolby-vision".equals(rVar.f1908n)) {
            if (!"video/avc".equals(this.f10942b)) {
                iIntValue = "video/hevc".equals(this.f10942b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f10951k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = g();
        if (G.f3052a <= 23 && "video/x-vnd.on2.vp9".equals(this.f10942b) && codecProfileLevelArrG.length == 0) {
            codecProfileLevelArrG = f(this.f10944d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrG) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z4) && !A(this.f10942b, iIntValue))) {
                return true;
            }
        }
        w("codec.profileLevel, " + rVar.f1904j + ", " + this.f10943c);
        return false;
    }

    private boolean o(K0.r rVar) {
        return this.f10942b.equals(rVar.f1908n) || this.f10942b.equals(MediaCodecUtil.m(rVar));
    }

    private static boolean q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return G.f3052a >= 21 && r(codecCapabilities);
    }

    private static boolean r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return G.f3052a >= 21 && t(codecCapabilities);
    }

    private static boolean t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void v(String str) {
        N0.m.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f10941a + ", " + this.f10942b + "] [" + G.f3056e + "]");
    }

    private void w(String str) {
        N0.m.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f10941a + ", " + this.f10942b + "] [" + G.f3056e + "]");
    }

    private static boolean x(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean y(String str) {
        return G.f3055d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean z(String str) {
        if (G.f3052a > 22) {
            return false;
        }
        String str2 = G.f3055d;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    public Point b(int i5, int i6) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10944d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, i5, i6);
    }

    public R0.c e(K0.r rVar, K0.r rVar2) {
        K0.r rVar3;
        K0.r rVar4;
        int i5 = !G.c(rVar.f1908n, rVar2.f1908n) ? 8 : 0;
        if (this.f10951k) {
            if (rVar.f1917w != rVar2.f1917w) {
                i5 |= 1024;
            }
            if (!this.f10945e && (rVar.f1914t != rVar2.f1914t || rVar.f1915u != rVar2.f1915u)) {
                i5 |= 512;
            }
            if ((!C0401h.h(rVar.f1883A) || !C0401h.h(rVar2.f1883A)) && !G.c(rVar.f1883A, rVar2.f1883A)) {
                i5 |= 2048;
            }
            if (y(this.f10941a) && !rVar.e(rVar2)) {
                i5 |= 2;
            }
            if (i5 == 0) {
                return new R0.c(this.f10941a, rVar, rVar2, rVar.e(rVar2) ? 3 : 2, 0);
            }
            rVar3 = rVar;
            rVar4 = rVar2;
        } else {
            rVar3 = rVar;
            rVar4 = rVar2;
            if (rVar3.f1884B != rVar4.f1884B) {
                i5 |= 4096;
            }
            if (rVar3.f1885C != rVar4.f1885C) {
                i5 |= 8192;
            }
            if (rVar3.f1886D != rVar4.f1886D) {
                i5 |= 16384;
            }
            if (i5 == 0 && "audio/mp4a-latm".equals(this.f10942b)) {
                Pair<Integer, Integer> pairR = MediaCodecUtil.r(rVar3);
                Pair<Integer, Integer> pairR2 = MediaCodecUtil.r(rVar4);
                if (pairR != null && pairR2 != null) {
                    int iIntValue = ((Integer) pairR.first).intValue();
                    int iIntValue2 = ((Integer) pairR2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new R0.c(this.f10941a, rVar3, rVar4, 3, 0);
                    }
                }
            }
            if (!rVar3.e(rVar4)) {
                i5 |= 32;
            }
            if (x(this.f10942b)) {
                i5 |= 2;
            }
            if (i5 == 0) {
                return new R0.c(this.f10941a, rVar3, rVar4, 1, 0);
            }
        }
        return new R0.c(this.f10941a, rVar3, rVar4, 0, i5);
    }

    public MediaCodecInfo.CodecProfileLevel[] g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10944d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean i(int i5) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10944d;
        if (codecCapabilities == null) {
            w("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("channelCount.aCaps");
            return false;
        }
        if (a(this.f10941a, this.f10942b, audioCapabilities.getMaxInputChannelCount()) >= i5) {
            return true;
        }
        w("channelCount.support, " + i5);
        return false;
    }

    public boolean j(int i5) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10944d;
        if (codecCapabilities == null) {
            w("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i5)) {
            return true;
        }
        w("sampleRate.support, " + i5);
        return false;
    }

    public boolean l(K0.r rVar) {
        return o(rVar) && k(rVar, false);
    }

    public boolean m(K0.r rVar) throws MediaCodecUtil.DecoderQueryException {
        int i5;
        int i6;
        int i7;
        if (!o(rVar) || !k(rVar, true)) {
            return false;
        }
        if (!this.f10951k) {
            return G.f3052a < 21 || (((i5 = rVar.f1885C) == -1 || j(i5)) && ((i6 = rVar.f1884B) == -1 || i(i6)));
        }
        int i8 = rVar.f1914t;
        if (i8 <= 0 || (i7 = rVar.f1915u) <= 0) {
            return true;
        }
        if (G.f3052a >= 21) {
            return u(i8, i7, rVar.f1916v);
        }
        boolean z4 = i8 * i7 <= MediaCodecUtil.L();
        if (!z4) {
            w("legacyFrameSize, " + rVar.f1914t + "x" + rVar.f1915u);
        }
        return z4;
    }

    public boolean n() {
        if (G.f3052a >= 29 && "video/x-vnd.on2.vp9".equals(this.f10942b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean p(K0.r rVar) {
        if (this.f10951k) {
            return this.f10945e;
        }
        Pair<Integer, Integer> pairR = MediaCodecUtil.r(rVar);
        return pairR != null && ((Integer) pairR.first).intValue() == 42;
    }

    public String toString() {
        return this.f10941a;
    }

    public boolean u(int i5, int i6, double d5) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10944d;
        if (codecCapabilities == null) {
            w("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            w("sizeAndRate.vCaps");
            return false;
        }
        if (G.f3052a >= 29) {
            int iC = k.c(videoCapabilities, i5, i6, d5);
            if (iC == 2) {
                return true;
            }
            if (iC == 1) {
                w("sizeAndRate.cover, " + i5 + "x" + i6 + "@" + d5);
                return false;
            }
        }
        if (!d(videoCapabilities, i5, i6, d5)) {
            if (i5 >= i6 || !B(this.f10941a) || !d(videoCapabilities, i6, i5, d5)) {
                w("sizeAndRate.support, " + i5 + "x" + i6 + "@" + d5);
                return false;
            }
            v("sizeAndRate.rotated, " + i5 + "x" + i6 + "@" + d5);
        }
        return true;
    }
}
