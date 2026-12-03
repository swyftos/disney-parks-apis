package androidx.media3.exoplayer.mediacodec;

import K0.C0401h;
import K0.y;
import N0.G;
import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import v5.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"InlinedApi"})
public final class MediaCodecUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f10880a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<b, List<j>> f10881b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f10882c = -1;

    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10885c;

        public b(String str, boolean z4, boolean z5) {
            this.f10883a = str;
            this.f10884b = z4;
            this.f10885c = z5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.f10883a, bVar.f10883a) && this.f10884b == bVar.f10884b && this.f10885c == bVar.f10885c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f10883a.hashCode() + 31) * 31) + (this.f10884b ? 1231 : 1237)) * 31) + (this.f10885c ? 1231 : 1237);
        }
    }

    private interface c {
        MediaCodecInfo a(int i5);

        boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    private static final class d implements c {
        private d() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo a(int i5) {
            return MediaCodecList.getCodecInfoAt(i5);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public int d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean e() {
            return false;
        }
    }

    private static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaCodecInfo[] f10887b;

        public e(boolean z4, boolean z5) {
            this.f10886a = (z4 || z5) ? 1 : 0;
        }

        @EnsuresNonNull({"mediaCodecInfos"})
        private void f() {
            if (this.f10887b == null) {
                this.f10887b = new MediaCodecList(this.f10886a).getCodecInfos();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo a(int i5) {
            f();
            return this.f10887b[i5];
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public int d() {
            f();
            return this.f10887b.length;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f<T> {
        int a(T t5);
    }

    private static Pair<Integer, Integer> A(String str, String[] strArr) {
        if (strArr.length < 3) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i5 = Integer.parseInt(strArr[1]);
            int i6 = Integer.parseInt(strArr[2]);
            int iP = P(i5);
            if (iP == -1) {
                N0.m.h("MediaCodecUtil", "Unknown VP9 profile: " + i5);
                return null;
            }
            int iO = O(i6);
            if (iO != -1) {
                return new Pair<>(Integer.valueOf(iP), Integer.valueOf(iO));
            }
            N0.m.h("MediaCodecUtil", "Unknown VP9 level: " + i6);
            return null;
        } catch (NumberFormatException unused) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    private static Integer B(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return 128;
            case "H93":
                return 512;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return 256;
            case "H120":
                return 2048;
            case "H123":
                return 8192;
            case "H150":
                return 32768;
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return 1024;
            case "L123":
                return 4096;
            case "L150":
                return 16384;
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return 16777216;
            default:
                return null;
        }
    }

    private static boolean C(MediaCodecInfo mediaCodecInfo) {
        return G.f3052a >= 29 && D(mediaCodecInfo);
    }

    private static boolean D(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean E(MediaCodecInfo mediaCodecInfo, String str, boolean z4, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z4 && str.endsWith(".secure"))) {
            return false;
        }
        int i5 = G.f3052a;
        if (i5 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i5 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(G.f3054c))) {
            String str3 = G.f3053b;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        if (i5 == 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(G.f3054c)) {
            String str4 = G.f3053b;
            if (str4.startsWith("d2") || str4.startsWith("serrano") || str4.startsWith("jflte") || str4.startsWith("santos") || str4.startsWith("t0")) {
                return false;
            }
        }
        if (i5 == 19 && G.f3053b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i5 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    private static boolean F(MediaCodecInfo mediaCodecInfo, String str) {
        return G.f3052a >= 29 ? G(mediaCodecInfo) : !H(mediaCodecInfo, str);
    }

    private static boolean G(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean H(MediaCodecInfo mediaCodecInfo, String str) {
        if (G.f3052a >= 29) {
            return I(mediaCodecInfo);
        }
        if (y.l(str)) {
            return true;
        }
        String strE = u5.b.e(mediaCodecInfo.getName());
        if (strE.startsWith("arc.")) {
            return false;
        }
        return strE.startsWith("omx.google.") || strE.startsWith("omx.ffmpeg.") || (strE.startsWith("omx.sec.") && strE.contains(".sw.")) || strE.equals("omx.qcom.video.decoder.hevcswvdec") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.") || !(strE.startsWith("omx.") || strE.startsWith("c2."));
    }

    private static boolean I(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean J(MediaCodecInfo mediaCodecInfo) {
        if (G.f3052a >= 29) {
            return K(mediaCodecInfo);
        }
        String strE = u5.b.e(mediaCodecInfo.getName());
        return (strE.startsWith("omx.google.") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.")) ? false : true;
    }

    private static boolean K(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    public static int L() throws DecoderQueryException {
        if (f10882c == -1) {
            int iMax = 0;
            j jVarS = s("video/avc", false, false);
            if (jVarS != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = jVarS.g();
                int length = codecProfileLevelArrG.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(h(codecProfileLevelArrG[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, G.f3052a >= 21 ? 345600 : 172800);
            }
            f10882c = iMax;
        }
        return f10882c;
    }

    private static int M(int i5) {
        int i6 = 17;
        if (i5 != 17) {
            i6 = 20;
            if (i5 != 20) {
                i6 = 23;
                if (i5 != 23) {
                    i6 = 29;
                    if (i5 != 29) {
                        i6 = 39;
                        if (i5 != 39) {
                            i6 = 42;
                            if (i5 != 42) {
                                switch (i5) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i6;
    }

    private static <T> void N(List<T> list, final f<T> fVar) {
        Collections.sort(list, new Comparator() { // from class: androidx.media3.exoplayer.mediacodec.p
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.b(fVar, obj, obj2);
            }
        });
    }

    private static int O(int i5) {
        if (i5 == 10) {
            return 1;
        }
        if (i5 == 11) {
            return 2;
        }
        if (i5 == 20) {
            return 4;
        }
        if (i5 == 21) {
            return 8;
        }
        if (i5 == 30) {
            return 16;
        }
        if (i5 == 31) {
            return 32;
        }
        if (i5 == 40) {
            return 64;
        }
        if (i5 == 41) {
            return 128;
        }
        if (i5 == 50) {
            return 256;
        }
        if (i5 == 51) {
            return 512;
        }
        switch (i5) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int P(int i5) {
        if (i5 == 0) {
            return 1;
        }
        if (i5 == 1) {
            return 2;
        }
        if (i5 != 2) {
            return i5 != 3 ? -1 : 8;
        }
        return 4;
    }

    public static /* synthetic */ int a(j jVar) {
        return jVar.f10941a.startsWith("OMX.google") ? 1 : 0;
    }

    public static /* synthetic */ int b(f fVar, Object obj, Object obj2) {
        return fVar.a(obj2) - fVar.a(obj);
    }

    public static /* synthetic */ int c(K0.r rVar, j jVar) {
        return jVar.l(rVar) ? 1 : 0;
    }

    public static /* synthetic */ int d(j jVar) {
        String str = jVar.f10941a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (G.f3052a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    private static void e(String str, List<j> list) {
        if ("audio/raw".equals(str)) {
            if (G.f3052a < 26 && G.f3053b.equals("R9") && list.size() == 1 && list.get(0).f10941a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(j.C("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            N(list, new f() { // from class: androidx.media3.exoplayer.mediacodec.m
                @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.f
                public final int a(Object obj) {
                    return MediaCodecUtil.d((j) obj);
                }
            });
        }
        int i5 = G.f3052a;
        if (i5 < 21 && list.size() > 1) {
            String str2 = list.get(0).f10941a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                N(list, new f() { // from class: androidx.media3.exoplayer.mediacodec.n
                    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.f
                    public final int a(Object obj) {
                        return MediaCodecUtil.a((j) obj);
                    }
                });
            }
        }
        if (i5 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f10941a)) {
            return;
        }
        list.add(list.remove(0));
    }

    private static int f(int i5) {
        switch (i5) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 64;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 128;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int g(int i5) {
        switch (i5) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i5) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i5) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i5) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i5) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int h(int i5) {
        if (i5 == 1 || i5 == 2) {
            return 25344;
        }
        switch (i5) {
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    private static int i(int i5) {
        if (i5 == 66) {
            return 1;
        }
        if (i5 == 77) {
            return 2;
        }
        if (i5 == 88) {
            return 4;
        }
        if (i5 == 100) {
            return 8;
        }
        if (i5 == 110) {
            return 16;
        }
        if (i5 != 122) {
            return i5 != 244 ? -1 : 64;
        }
        return 32;
    }

    private static Integer j(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return 128;
            case "09":
                return 256;
            case "10":
                return 512;
            case "11":
                return 1024;
            case "12":
                return 2048;
            case "13":
                return 4096;
            default:
                return null;
        }
    }

    private static Integer k(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return 128;
            case "08":
                return 256;
            case "09":
                return 512;
            case "10":
                return 1024;
            default:
                return null;
        }
    }

    private static Pair<Integer, Integer> l(String str, String[] strArr) {
        int iM;
        if (strArr.length != 3) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(y.f(Integer.parseInt(strArr[1], 16))) && (iM = M(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iM), 0);
            }
        } catch (NumberFormatException unused) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    public static String m(K0.r rVar) {
        Pair<Integer, Integer> pairR;
        if ("audio/eac3-joc".equals(rVar.f1908n)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(rVar.f1908n) || (pairR = r(rVar)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairR.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        if (iIntValue == 1024) {
            return "video/av01";
        }
        return null;
    }

    public static List<j> n(l lVar, K0.r rVar, boolean z4, boolean z5) throws DecoderQueryException {
        String strM = m(rVar);
        return strM == null ? t.z() : lVar.a(strM, z4, z5);
    }

    private static Pair<Integer, Integer> o(String str, String[] strArr, C0401h c0401h) {
        int i5;
        if (strArr.length < 4) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i6 = 1;
        try {
            int i7 = Integer.parseInt(strArr[1]);
            int i8 = Integer.parseInt(strArr[2].substring(0, 2));
            int i9 = Integer.parseInt(strArr[3]);
            if (i7 != 0) {
                N0.m.h("MediaCodecUtil", "Unknown AV1 profile: " + i7);
                return null;
            }
            if (i9 != 8 && i9 != 10) {
                N0.m.h("MediaCodecUtil", "Unknown AV1 bit depth: " + i9);
                return null;
            }
            if (i9 != 8) {
                i6 = (c0401h == null || !(c0401h.f1813d != null || (i5 = c0401h.f1812c) == 7 || i5 == 6)) ? 2 : 4096;
            }
            int iF = f(i8);
            if (iF != -1) {
                return new Pair<>(Integer.valueOf(i6), Integer.valueOf(iF));
            }
            N0.m.h("MediaCodecUtil", "Unknown AV1 level: " + i8);
            return null;
        } catch (NumberFormatException unused) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    private static Pair<Integer, Integer> p(String str, String[] strArr) {
        int i5;
        int i6;
        if (strArr.length < 2) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i6 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i5 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    N0.m.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i7 = Integer.parseInt(strArr[1]);
                i5 = Integer.parseInt(strArr[2]);
                i6 = i7;
            }
            int i8 = i(i6);
            if (i8 == -1) {
                N0.m.h("MediaCodecUtil", "Unknown AVC profile: " + i6);
                return null;
            }
            int iG = g(i5);
            if (iG != -1) {
                return new Pair<>(Integer.valueOf(i8), Integer.valueOf(iG));
            }
            N0.m.h("MediaCodecUtil", "Unknown AVC level: " + i5);
            return null;
        } catch (NumberFormatException unused) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    private static String q(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static Pair<Integer, Integer> r(K0.r rVar) {
        byte b5 = 0;
        String str = rVar.f1904j;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(rVar.f1908n)) {
            return y(rVar.f1904j, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b5 = -1;
                }
                break;
            case 3006243:
                b5 = !str2.equals("avc1") ? (byte) -1 : (byte) 1;
                break;
            case 3006244:
                b5 = !str2.equals("avc2") ? (byte) -1 : (byte) 2;
                break;
            case 3199032:
                b5 = !str2.equals("hev1") ? (byte) -1 : (byte) 3;
                break;
            case 3214780:
                b5 = !str2.equals("hvc1") ? (byte) -1 : (byte) 4;
                break;
            case 3356560:
                b5 = !str2.equals("mp4a") ? (byte) -1 : (byte) 5;
                break;
            case 3624515:
                b5 = !str2.equals("vp09") ? (byte) -1 : (byte) 6;
                break;
            default:
                b5 = -1;
                break;
        }
        switch (b5) {
            case 0:
                return o(rVar.f1904j, strArrSplit, rVar.f1883A);
            case 1:
            case 2:
                return p(rVar.f1904j, strArrSplit);
            case 3:
            case 4:
                return z(rVar.f1904j, strArrSplit, rVar.f1883A);
            case 5:
                return l(rVar.f1904j, strArrSplit);
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return A(rVar.f1904j, strArrSplit);
            default:
                return null;
        }
    }

    public static j s(String str, boolean z4, boolean z5) throws DecoderQueryException {
        List<j> listT = t(str, z4, z5);
        if (listT.isEmpty()) {
            return null;
        }
        return listT.get(0);
    }

    public static synchronized List<j> t(String str, boolean z4, boolean z5) throws DecoderQueryException {
        try {
            b bVar = new b(str, z4, z5);
            HashMap<b, List<j>> map = f10881b;
            List<j> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            int i5 = G.f3052a;
            ArrayList<j> arrayListU = u(bVar, i5 >= 21 ? new e(z4, z5) : new d());
            if (z4 && arrayListU.isEmpty() && 21 <= i5 && i5 <= 23) {
                arrayListU = u(bVar, new d());
                if (!arrayListU.isEmpty()) {
                    N0.m.h("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListU.get(0).f10941a);
                }
            }
            e(str, arrayListU);
            t tVarV = t.v(arrayListU);
            map.put(bVar, tVarV);
            return tVarV;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[PHI: r16
  0x008b: PHI (r16v9 boolean) = (r16v5 boolean), (r16v11 boolean) binds: [B:41:0x009b, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa A[Catch: Exception -> 0x0144, TRY_ENTER, TryCatch #4 {Exception -> 0x0144, blocks: (B:3:0x0008, B:5:0x001b, B:68:0x0119, B:8:0x002b, B:11:0x0036, B:62:0x00f2, B:65:0x00fa, B:67:0x0100, B:69:0x0121, B:70:0x0142), top: B:83:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0121 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private static ArrayList<j> u(b bVar, c cVar) throws DecoderQueryException {
        int i5;
        boolean z4;
        boolean z5;
        b bVar2 = bVar;
        try {
            ArrayList<j> arrayList = new ArrayList<>();
            String str = bVar2.f10883a;
            int iD = cVar.d();
            boolean zE = cVar.e();
            int i6 = 0;
            while (i6 < iD) {
                MediaCodecInfo mediaCodecInfoA = cVar.a(i6);
                if (C(mediaCodecInfoA)) {
                    z4 = zE;
                    i5 = i6;
                } else {
                    String name = mediaCodecInfoA.getName();
                    if (E(mediaCodecInfoA, name, zE, str)) {
                        int i7 = i6;
                        String strQ = q(mediaCodecInfoA, name, str);
                        if (strQ == null) {
                            z4 = zE;
                            i5 = i7;
                        } else {
                            boolean z6 = zE;
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strQ);
                                boolean zB = cVar.b("tunneled-playback", strQ, capabilitiesForType);
                                boolean zC = cVar.c("tunneled-playback", strQ, capabilitiesForType);
                                boolean z7 = bVar2.f10885c;
                                if ((z7 || !zC) && (!z7 || zB)) {
                                    boolean zB2 = cVar.b("secure-playback", strQ, capabilitiesForType);
                                    boolean zC2 = cVar.c("secure-playback", strQ, capabilitiesForType);
                                    boolean z8 = bVar2.f10884b;
                                    if ((z8 || !zC2) && (!z8 || zB2)) {
                                        try {
                                            boolean zF = F(mediaCodecInfoA, str);
                                            try {
                                                boolean zH = H(mediaCodecInfoA, str);
                                                boolean zJ = J(mediaCodecInfoA);
                                                if (z6) {
                                                    z5 = zJ;
                                                    if (bVar2.f10884b == zB2) {
                                                        z4 = z6;
                                                        boolean z9 = z5;
                                                        i5 = i7;
                                                        try {
                                                            arrayList.add(j.C(name, str, strQ, capabilitiesForType, zF, zH, z9, false, false));
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            if (G.f3052a <= 23) {
                                                            }
                                                            N0.m.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                            throw e;
                                                        }
                                                    }
                                                } else {
                                                    z5 = zJ;
                                                }
                                                if (!z6) {
                                                    try {
                                                        if (!bVar2.f10884b) {
                                                            z4 = z6;
                                                            boolean z10 = z5;
                                                            i5 = i7;
                                                            arrayList.add(j.C(name, str, strQ, capabilitiesForType, zF, zH, z10, false, false));
                                                        }
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        i5 = i7;
                                                        z4 = z6;
                                                        if (G.f3052a <= 23 || arrayList.isEmpty()) {
                                                            N0.m.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                            throw e;
                                                        }
                                                        N0.m.c("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                                        i6 = i5 + 1;
                                                        bVar2 = bVar;
                                                        zE = z4;
                                                    }
                                                }
                                                z4 = z6;
                                                boolean z11 = z5;
                                                i5 = i7;
                                                if (!z4 && zB2) {
                                                    try {
                                                        arrayList.add(j.C(name + ".secure", str, strQ, capabilitiesForType, zF, zH, z11, false, true));
                                                        break;
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        if (G.f3052a <= 23) {
                                                        }
                                                        N0.m.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                i5 = i7;
                                                z4 = z6;
                                            }
                                        } catch (Exception e9) {
                                            e = e9;
                                            z4 = z6;
                                            i5 = i7;
                                        }
                                    } else {
                                        i5 = i7;
                                        z4 = z6;
                                    }
                                } else {
                                    i5 = i7;
                                    z4 = z6;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                i5 = i7;
                                z4 = z6;
                            }
                        }
                    } else {
                        z4 = zE;
                        i5 = i6;
                    }
                }
                i6 = i5 + 1;
                bVar2 = bVar;
                zE = z4;
            }
            return arrayList;
        } catch (Exception e11) {
            throw new DecoderQueryException(e11);
        }
    }

    @RequiresNonNull({"#2.sampleMimeType"})
    public static List<j> v(l lVar, K0.r rVar, boolean z4, boolean z5) throws DecoderQueryException {
        List<j> listA = lVar.a(rVar.f1908n, z4, z5);
        return t.s().j(listA).j(n(lVar, rVar, z4, z5)).k();
    }

    public static List<j> w(List<j> list, final K0.r rVar) {
        ArrayList arrayList = new ArrayList(list);
        N(arrayList, new f() { // from class: androidx.media3.exoplayer.mediacodec.o
            @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.f
            public final int a(Object obj) {
                return MediaCodecUtil.c(rVar, (j) obj);
            }
        });
        return arrayList;
    }

    public static j x() throws DecoderQueryException {
        return s("audio/raw", false, false);
    }

    private static Pair<Integer, Integer> y(String str, String[] strArr) {
        if (strArr.length < 3) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f10880a.matcher(strArr[1]);
        if (!matcher.matches()) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numK = k(strGroup);
        if (numK == null) {
            N0.m.h("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numJ = j(str2);
        if (numJ != null) {
            return new Pair<>(numK, numJ);
        }
        N0.m.h("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    private static Pair<Integer, Integer> z(String str, String[] strArr, C0401h c0401h) {
        if (strArr.length < 4) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i5 = 1;
        Matcher matcher = f10880a.matcher(strArr[1]);
        if (!matcher.matches()) {
            N0.m.h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                N0.m.h("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i5 = (c0401h == null || c0401h.f1812c != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numB = B(str2);
        if (numB != null) {
            return new Pair<>(Integer.valueOf(i5), numB);
        }
        N0.m.h("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }
}
