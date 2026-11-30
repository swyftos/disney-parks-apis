package u6;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.recyclerview.widget.RecyclerView;
import h6.q0;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class p {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    private final boolean l;
    private float o = -3.4028235E38f;
    private int m = -1;
    private int n = -1;

    p(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z10, boolean z11, boolean z12) {
        this.a = (String) com.google.common.base.s.s(str);
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.e = z4;
        this.f = z10;
        this.g = z11;
        this.k = z12;
        this.l = e6.v.t(str2);
    }

    private static boolean A(String str) {
        return Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean B() {
        String str = Build.MANUFACTURER;
        return str.equals("Xiaomi") || str.equals("OPPO") || str.equals("realme") || str.equals("motorola") || str.equals("LENOVO");
    }

    private static boolean C(String str, int i) {
        if (!"video/hevc".equals(str) || 2 != i) {
            return false;
        }
        String str2 = Build.DEVICE;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    private static boolean D(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) ? false : true;
    }

    public static p E(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z10) {
        return new p(str, str2, str3, codecCapabilities, z, z2, z3, (z4 || codecCapabilities == null || !j(codecCapabilities)) ? false : true, codecCapabilities != null && v(codecCapabilities), z10 || (codecCapabilities != null && u(codecCapabilities)), o(codecCapabilities));
    }

    private static int a(String str, String str2, int i) {
        int i2;
        if (i > 1 || i > 0 || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2)) {
            return i;
        }
        if ("audio/ac3".equals(str2)) {
            i2 = 6;
        } else {
            i2 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        h6.t.h("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    private static Point b(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(q0.k(i, widthAlignment) * widthAlignment, q0.k(i2, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointB = b(videoCapabilities, i, i2);
        int i3 = pointB.x;
        int i4 = pointB.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    private float f(int i, int i2) {
        float f = 1024.0f;
        if (w(i, i2, 1024.0f)) {
            return 1024.0f;
        }
        float f2 = 0.0f;
        while (true) {
            float f3 = f - f2;
            if (Math.abs(f3) <= 5.0f) {
                return f2;
            }
            float f4 = (f3 / 2.0f) + f2;
            if (w(i, i2, f4)) {
                f2 = f4;
            } else {
                f = f4;
            }
        }
    }

    private static MediaCodecInfo.CodecProfileLevel[] g(Context context, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        int i = ((codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
        return q0.G0(context) ? new MediaCodecInfo.CodecProfileLevel[]{a0.f(1026, i)} : new MediaCodecInfo.CodecProfileLevel[]{a0.f(257, i), a0.f(513, i), a0.f(514, i), a0.f(1026, i), a0.f(1028, i)};
    }

    private static boolean j(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean m(Context context, androidx.media3.common.a aVar, boolean z) {
        Pair<Integer, Integer> pairU = h6.h.u(aVar);
        String str = aVar.o;
        if (str != null && str.equals("video/mv-hevc")) {
            String strU = e6.v.u(this.c);
            if (strU.equals("video/mv-hevc")) {
                return true;
            }
            if (strU.equals("video/hevc")) {
                pairU = a0.q(aVar);
            }
        }
        if (pairU == null) {
            return true;
        }
        int iIntValue = ((Integer) pairU.first).intValue();
        int iIntValue2 = ((Integer) pairU.second).intValue();
        if ("video/dolby-vision".equals(aVar.o)) {
            String str2 = this.b;
            str2.getClass();
            switch (str2) {
                case "video/av01":
                case "video/hevc":
                    iIntValue2 = 0;
                    iIntValue = 2;
                    break;
                case "video/avc":
                    iIntValue = 8;
                    iIntValue2 = 0;
                    break;
            }
        }
        if (!this.l && !this.b.equals("audio/ac4") && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrI = i();
        if (this.b.equals("audio/ac4") && codecProfileLevelArrI.length == 0) {
            codecProfileLevelArrI = g(context, this.d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrI) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z) && !C(this.b, iIntValue))) {
                return true;
            }
        }
        y("codec.profileLevel, " + aVar.k + ", " + this.c);
        return false;
    }

    private boolean n(androidx.media3.common.a aVar) {
        return (Objects.equals(aVar.o, "audio/flac") && aVar.I == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
    }

    private static boolean o(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface") && !B();
    }

    private boolean s(androidx.media3.common.a aVar) {
        return this.b.equals(aVar.o) || this.b.equals(a0.g(aVar));
    }

    private static boolean u(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean v(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void x(String str) {
        h6.t.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + q0.e + "]");
    }

    private void y(String str) {
        h6.t.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + q0.e + "]");
    }

    private static boolean z(String str) {
        return "audio/opus".equals(str);
    }

    public Point c(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return b(videoCapabilities, i, i2);
    }

    public l6.d e(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        androidx.media3.common.a aVar3;
        androidx.media3.common.a aVar4;
        int i;
        int i2 = !Objects.equals(aVar.o, aVar2.o) ? 8 : 0;
        if (this.l) {
            if (aVar.A != aVar2.A) {
                i2 |= 1024;
            }
            boolean z = (aVar.v == aVar2.v && aVar.w == aVar2.w) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            if ((!e6.g.h(aVar.E) || !e6.g.h(aVar2.E)) && !Objects.equals(aVar.E, aVar2.E)) {
                i2 |= RecyclerView.n.FLAG_MOVED;
            }
            if (A(this.a) && !aVar.f(aVar2)) {
                i2 |= 2;
            }
            int i3 = aVar.x;
            if (i3 != -1 && (i = aVar.y) != -1 && i3 == aVar2.x && i == aVar2.y && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(aVar2.o, "video/dolby-vision")) {
                Pair<Integer, Integer> pairU = h6.h.u(aVar);
                Pair<Integer, Integer> pairU2 = h6.h.u(aVar2);
                if (pairU == null || pairU2 == null || !((Integer) pairU.first).equals(pairU2.first)) {
                    i2 |= 2;
                }
            }
            if (i2 == 0) {
                return new l6.d(this.a, aVar, aVar2, aVar.f(aVar2) ? 3 : 2, 0);
            }
            aVar3 = aVar;
            aVar4 = aVar2;
        } else {
            aVar3 = aVar;
            aVar4 = aVar2;
            if (aVar3.G != aVar4.G) {
                i2 |= RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
            }
            if (aVar3.H != aVar4.H) {
                i2 |= 8192;
            }
            if (aVar3.I != aVar4.I) {
                i2 |= 16384;
            }
            if (i2 == 0 && (this.b.equals("audio/mp4a-latm") || this.b.equals("audio/ac4"))) {
                Pair<Integer, Integer> pairU3 = h6.h.u(aVar3);
                Pair<Integer, Integer> pairU4 = h6.h.u(aVar4);
                if (pairU3 != null && pairU4 != null) {
                    int iIntValue = ((Integer) pairU3.first).intValue();
                    int iIntValue2 = ((Integer) pairU4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new l6.d(this.a, aVar3, aVar4, 3, 0);
                    }
                    if (this.b.equals("audio/ac4") && pairU3.equals(pairU4)) {
                        return new l6.d(this.a, aVar3, aVar4, 3, 0);
                    }
                }
            }
            if (i2 == 0 && (this.b.equals("audio/eac3-joc") || this.b.equals("audio/eac3"))) {
                return new l6.d(this.a, aVar3, aVar4, 3, 0);
            }
            if (!aVar3.f(aVar4)) {
                i2 |= 32;
            }
            if (z(this.b)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new l6.d(this.a, aVar3, aVar4, 1, 0);
            }
        }
        return new l6.d(this.a, aVar3, aVar4, 0, i2);
    }

    public float h(int i, int i2) {
        if (!this.l) {
            return -3.4028235E38f;
        }
        float f = this.o;
        if (f != -3.4028235E38f && this.m == i && this.n == i2) {
            return f;
        }
        float f2 = f(i, i2);
        this.o = f2;
        this.m = i;
        this.n = i2;
        return f2;
    }

    public MediaCodecInfo.CodecProfileLevel[] i() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean k(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            y("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            y("channelCount.aCaps");
            return false;
        }
        if (a(this.a, this.b, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        }
        y("channelCount.support, " + i);
        return false;
    }

    public boolean l(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            y("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            y("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        y("sampleRate.support, " + i);
        return false;
    }

    public boolean p(Context context, androidx.media3.common.a aVar) {
        return s(aVar) && m(context, aVar, false) && n(aVar);
    }

    public boolean q(Context context, androidx.media3.common.a aVar) {
        int i;
        int i2;
        if (!s(aVar) || !m(context, aVar, true) || !n(aVar)) {
            return false;
        }
        if (!this.l) {
            int i3 = aVar.H;
            return (i3 == -1 || l(i3)) && ((i = aVar.G) == -1 || k(i));
        }
        int i4 = aVar.v;
        if (i4 <= 0 || (i2 = aVar.w) <= 0) {
            return true;
        }
        return w(i4, i2, aVar.z);
    }

    public boolean r() {
        if ("video/x-vnd.on2.vp9".equals(this.b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : i()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean t(androidx.media3.common.a aVar) {
        if (this.l) {
            return this.e;
        }
        Pair<Integer, Integer> pairU = h6.h.u(aVar);
        return pairU != null && ((Integer) pairU.first).intValue() == 42;
    }

    public String toString() {
        return this.a;
    }

    public boolean w(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            y("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            y("sizeAndRate.vCaps");
            return false;
        }
        int iC = q.c(videoCapabilities, i, i2, d);
        if (iC == 2) {
            return true;
        }
        if (iC == 1) {
            y("sizeAndRate.cover, " + i + "x" + i2 + "@" + d);
            return false;
        }
        if (!d(videoCapabilities, i, i2, d)) {
            if (i >= i2 || !D(this.a) || !d(videoCapabilities, i2, i, d)) {
                y("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
                return false;
            }
            x("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d);
        }
        return true;
    }
}
