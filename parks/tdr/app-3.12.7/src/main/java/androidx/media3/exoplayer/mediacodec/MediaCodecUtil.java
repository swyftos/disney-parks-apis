package androidx.media3.exoplayer.mediacodec;

import J0.C0889h;
import J0.y;
import M0.G;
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
import p267u5.AbstractC5173t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"InlinedApi"})
public final class MediaCodecUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f20232a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<b, List<j>> f20233b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f20234c = -1;

    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f20236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f20237c;

        public b(String str, boolean z10, boolean z11) {
            this.f20235a = str;
            this.f20236b = z10;
            this.f20237c = z11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.f20235a, bVar.f20235a) && this.f20236b == bVar.f20236b && this.f20237c == bVar.f20237c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f20235a.hashCode() + 31) * 31) + (this.f20236b ? 1231 : 1237)) * 31) + (this.f20237c ? 1231 : 1237);
        }
    }

    private interface c {
        MediaCodecInfo a(int i10);

        boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    private static final class d implements c {
        private d() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo a(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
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
        private final int f20238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaCodecInfo[] f20239b;

        public e(boolean z10, boolean z11) {
            this.f20238a = (z10 || z11) ? 1 : 0;
        }

        @EnsuresNonNull({"mediaCodecInfos"})
        private void f() {
            if (this.f20239b == null) {
                this.f20239b = new MediaCodecList(this.f20238a).getCodecInfos();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo a(int i10) {
            f();
            return this.f20239b[i10];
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
            return this.f20239b.length;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f<T> {
        int a(T t10);
    }

    private static Pair<Integer, Integer> A(String str, String[] strArr) {
        if (strArr.length < 3) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iP = P(i10);
            if (iP == -1) {
                M0.m.h("MediaCodecUtil", "Unknown VP9 profile: " + i10);
                return null;
            }
            int iO = O(i11);
            if (iO != -1) {
                return new Pair<>(Integer.valueOf(iP), Integer.valueOf(iO));
            }
            M0.m.h("MediaCodecUtil", "Unknown VP9 level: " + i11);
            return null;
        } catch (NumberFormatException unused) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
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
        return G.f7399a >= 29 && D(mediaCodecInfo);
    }

    private static boolean D(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean E(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z10 && str.endsWith(".secure"))) {
            return false;
        }
        int i10 = G.f7399a;
        if (i10 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i10 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(G.f7401c))) {
            String str3 = G.f7400b;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        if (i10 == 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(G.f7401c)) {
            String str4 = G.f7400b;
            if (str4.startsWith("d2") || str4.startsWith("serrano") || str4.startsWith("jflte") || str4.startsWith("santos") || str4.startsWith("t0")) {
                return false;
            }
        }
        if (i10 == 19 && G.f7400b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i10 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    private static boolean F(MediaCodecInfo mediaCodecInfo, String str) {
        return G.f7399a >= 29 ? G(mediaCodecInfo) : !H(mediaCodecInfo, str);
    }

    private static boolean G(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean H(MediaCodecInfo mediaCodecInfo, String str) {
        if (G.f7399a >= 29) {
            return I(mediaCodecInfo);
        }
        if (y.l(str)) {
            return true;
        }
        String strE = p254t5.b.e(mediaCodecInfo.getName());
        if (strE.startsWith("arc.")) {
            return false;
        }
        return strE.startsWith("omx.google.") || strE.startsWith("omx.ffmpeg.") || (strE.startsWith("omx.sec.") && strE.contains(".sw.")) || strE.equals("omx.qcom.video.decoder.hevcswvdec") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.") || !(strE.startsWith("omx.") || strE.startsWith("c2."));
    }

    private static boolean I(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean J(MediaCodecInfo mediaCodecInfo) {
        if (G.f7399a >= 29) {
            return K(mediaCodecInfo);
        }
        String strE = p254t5.b.e(mediaCodecInfo.getName());
        return (strE.startsWith("omx.google.") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.")) ? false : true;
    }

    private static boolean K(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    public static int L() throws DecoderQueryException {
        if (f20234c == -1) {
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
                iMax = Math.max(iMax2, G.f7399a >= 21 ? 345600 : 172800);
            }
            f20234c = iMax;
        }
        return f20234c;
    }

    private static int M(int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 20;
            if (i10 != 20) {
                i11 = 23;
                if (i10 != 23) {
                    i11 = 29;
                    if (i10 != 29) {
                        i11 = 39;
                        if (i10 != 39) {
                            i11 = 42;
                            if (i10 != 42) {
                                switch (i10) {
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
                                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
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
        return i11;
    }

    private static <T> void N(List<T> list, final f<T> fVar) {
        Collections.sort(list, new Comparator() { // from class: androidx.media3.exoplayer.mediacodec.p
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.b(fVar, obj, obj2);
            }
        });
    }

    private static int O(int i10) {
        if (i10 == 10) {
            return 1;
        }
        if (i10 == 11) {
            return 2;
        }
        if (i10 == 20) {
            return 4;
        }
        if (i10 == 21) {
            return 8;
        }
        if (i10 == 30) {
            return 16;
        }
        if (i10 == 31) {
            return 32;
        }
        if (i10 == 40) {
            return 64;
        }
        if (i10 == 41) {
            return 128;
        }
        if (i10 == 50) {
            return 256;
        }
        if (i10 == 51) {
            return 512;
        }
        switch (i10) {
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

    private static int P(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 8;
        }
        return 4;
    }

    public static /* synthetic */ int a(j jVar) {
        return jVar.f20293a.startsWith("OMX.google") ? 1 : 0;
    }

    public static /* synthetic */ int b(f fVar, Object obj, Object obj2) {
        return fVar.a(obj2) - fVar.a(obj);
    }

    public static /* synthetic */ int c(J0.r rVar, j jVar) {
        return jVar.l(rVar) ? 1 : 0;
    }

    public static /* synthetic */ int d(j jVar) {
        String str = jVar.f20293a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (G.f7399a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    private static void e(String str, List<j> list) {
        if ("audio/raw".equals(str)) {
            if (G.f7399a < 26 && G.f7400b.equals("R9") && list.size() == 1 && list.get(0).f20293a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(j.C("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            N(list, new f() { // from class: androidx.media3.exoplayer.mediacodec.m
                @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.f
                public final int a(Object obj) {
                    return MediaCodecUtil.d((j) obj);
                }
            });
        }
        int i10 = G.f7399a;
        if (i10 < 21 && list.size() > 1) {
            String str2 = list.get(0).f20293a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                N(list, new f() { // from class: androidx.media3.exoplayer.mediacodec.n
                    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.f
                    public final int a(Object obj) {
                        return MediaCodecUtil.a((j) obj);
                    }
                });
            }
        }
        if (i10 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f20293a)) {
            return;
        }
        list.add(list.remove(0));
    }

    private static int f(int i10) {
        switch (i10) {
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
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 64;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 128;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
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

    private static int g(int i10) {
        switch (i10) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i10) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i10) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i10) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i10) {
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

    private static int h(int i10) {
        if (i10 == 1 || i10 == 2) {
            return 25344;
        }
        switch (i10) {
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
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

    private static int i(int i10) {
        if (i10 == 66) {
            return 1;
        }
        if (i10 == 77) {
            return 2;
        }
        if (i10 == 88) {
            return 4;
        }
        if (i10 == 100) {
            return 8;
        }
        if (i10 == 110) {
            return 16;
        }
        if (i10 != 122) {
            return i10 != 244 ? -1 : 64;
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
            M0.m.h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(y.f(Integer.parseInt(strArr[1], 16))) && (iM = M(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iM), 0);
            }
        } catch (NumberFormatException unused) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    public static String m(J0.r rVar) {
        Pair<Integer, Integer> pairR;
        if ("audio/eac3-joc".equals(rVar.f3463n)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(rVar.f3463n) || (pairR = r(rVar)) == null) {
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

    public static List<j> n(l lVar, J0.r rVar, boolean z10, boolean z11) throws DecoderQueryException {
        String strM = m(rVar);
        return strM == null ? AbstractC5173t.B() : lVar.a(strM, z10, z11);
    }

    private static Pair<Integer, Integer> o(String str, String[] strArr, C0889h c0889h) {
        int i10;
        if (strArr.length < 4) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i11 = 1;
        try {
            int i12 = Integer.parseInt(strArr[1]);
            int i13 = Integer.parseInt(strArr[2].substring(0, 2));
            int i14 = Integer.parseInt(strArr[3]);
            if (i12 != 0) {
                M0.m.h("MediaCodecUtil", "Unknown AV1 profile: " + i12);
                return null;
            }
            if (i14 != 8 && i14 != 10) {
                M0.m.h("MediaCodecUtil", "Unknown AV1 bit depth: " + i14);
                return null;
            }
            if (i14 != 8) {
                i11 = (c0889h == null || !(c0889h.f3368d != null || (i10 = c0889h.f3367c) == 7 || i10 == 6)) ? 2 : 4096;
            }
            int iF = f(i13);
            if (iF != -1) {
                return new Pair<>(Integer.valueOf(i11), Integer.valueOf(iF));
            }
            M0.m.h("MediaCodecUtil", "Unknown AV1 level: " + i13);
            return null;
        } catch (NumberFormatException unused) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    private static Pair<Integer, Integer> p(String str, String[] strArr) {
        int i10;
        int i11;
        if (strArr.length < 2) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i10 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    M0.m.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i12 = Integer.parseInt(strArr[1]);
                i10 = Integer.parseInt(strArr[2]);
                i11 = i12;
            }
            int i13 = i(i11);
            if (i13 == -1) {
                M0.m.h("MediaCodecUtil", "Unknown AVC profile: " + i11);
                return null;
            }
            int iG = g(i10);
            if (iG != -1) {
                return new Pair<>(Integer.valueOf(i13), Integer.valueOf(iG));
            }
            M0.m.h("MediaCodecUtil", "Unknown AVC level: " + i10);
            return null;
        } catch (NumberFormatException unused) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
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

    public static Pair<Integer, Integer> r(J0.r rVar) {
        byte b10 = 0;
        String str = rVar.f3459j;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(rVar.f3463n)) {
            return y(rVar.f3459j, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b10 = -1;
                }
                break;
            case 3006243:
                b10 = !str2.equals("avc1") ? (byte) -1 : (byte) 1;
                break;
            case 3006244:
                b10 = !str2.equals("avc2") ? (byte) -1 : (byte) 2;
                break;
            case 3199032:
                b10 = !str2.equals("hev1") ? (byte) -1 : (byte) 3;
                break;
            case 3214780:
                b10 = !str2.equals("hvc1") ? (byte) -1 : (byte) 4;
                break;
            case 3356560:
                b10 = !str2.equals("mp4a") ? (byte) -1 : (byte) 5;
                break;
            case 3624515:
                b10 = !str2.equals("vp09") ? (byte) -1 : (byte) 6;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return o(rVar.f3459j, strArrSplit, rVar.f3438A);
            case 1:
            case 2:
                return p(rVar.f3459j, strArrSplit);
            case 3:
            case 4:
                return z(rVar.f3459j, strArrSplit, rVar.f3438A);
            case 5:
                return l(rVar.f3459j, strArrSplit);
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return A(rVar.f3459j, strArrSplit);
            default:
                return null;
        }
    }

    public static j s(String str, boolean z10, boolean z11) throws DecoderQueryException {
        List<j> listT = t(str, z10, z11);
        if (listT.isEmpty()) {
            return null;
        }
        return listT.get(0);
    }

    public static synchronized List<j> t(String str, boolean z10, boolean z11) throws DecoderQueryException {
        try {
            b bVar = new b(str, z10, z11);
            HashMap<b, List<j>> map = f20233b;
            List<j> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            int i10 = G.f7399a;
            ArrayList<j> arrayListU = u(bVar, i10 >= 21 ? new e(z10, z11) : new d());
            if (z10 && arrayListU.isEmpty() && 21 <= i10 && i10 <= 23) {
                arrayListU = u(bVar, new d());
                if (!arrayListU.isEmpty()) {
                    M0.m.h("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListU.get(0).f20293a);
                }
            }
            e(str, arrayListU);
            AbstractC5173t abstractC5173tV = AbstractC5173t.v(arrayListU);
            map.put(bVar, abstractC5173tV);
            return abstractC5173tV;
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
        int i10;
        boolean z10;
        boolean z11;
        b bVar2 = bVar;
        try {
            ArrayList<j> arrayList = new ArrayList<>();
            String str = bVar2.f20235a;
            int iD = cVar.d();
            boolean zE = cVar.e();
            int i11 = 0;
            while (i11 < iD) {
                MediaCodecInfo mediaCodecInfoA = cVar.a(i11);
                if (C(mediaCodecInfoA)) {
                    z10 = zE;
                    i10 = i11;
                } else {
                    String name = mediaCodecInfoA.getName();
                    if (E(mediaCodecInfoA, name, zE, str)) {
                        int i12 = i11;
                        String strQ = q(mediaCodecInfoA, name, str);
                        if (strQ == null) {
                            z10 = zE;
                            i10 = i12;
                        } else {
                            boolean z12 = zE;
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strQ);
                                boolean zB = cVar.b("tunneled-playback", strQ, capabilitiesForType);
                                boolean zC = cVar.c("tunneled-playback", strQ, capabilitiesForType);
                                boolean z13 = bVar2.f20237c;
                                if ((z13 || !zC) && (!z13 || zB)) {
                                    boolean zB2 = cVar.b("secure-playback", strQ, capabilitiesForType);
                                    boolean zC2 = cVar.c("secure-playback", strQ, capabilitiesForType);
                                    boolean z14 = bVar2.f20236b;
                                    if ((z14 || !zC2) && (!z14 || zB2)) {
                                        try {
                                            boolean zF = F(mediaCodecInfoA, str);
                                            try {
                                                boolean zH = H(mediaCodecInfoA, str);
                                                boolean zJ = J(mediaCodecInfoA);
                                                if (z12) {
                                                    z11 = zJ;
                                                    if (bVar2.f20236b == zB2) {
                                                        z10 = z12;
                                                        boolean z15 = z11;
                                                        i10 = i12;
                                                        try {
                                                            arrayList.add(j.C(name, str, strQ, capabilitiesForType, zF, zH, z15, false, false));
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            if (G.f7399a <= 23) {
                                                            }
                                                            M0.m.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                            throw e;
                                                        }
                                                    }
                                                } else {
                                                    z11 = zJ;
                                                }
                                                if (!z12) {
                                                    try {
                                                        if (!bVar2.f20236b) {
                                                            z10 = z12;
                                                            boolean z16 = z11;
                                                            i10 = i12;
                                                            arrayList.add(j.C(name, str, strQ, capabilitiesForType, zF, zH, z16, false, false));
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        i10 = i12;
                                                        z10 = z12;
                                                        if (G.f7399a <= 23 || arrayList.isEmpty()) {
                                                            M0.m.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                            throw e;
                                                        }
                                                        M0.m.c("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                                        i11 = i10 + 1;
                                                        bVar2 = bVar;
                                                        zE = z10;
                                                    }
                                                }
                                                z10 = z12;
                                                boolean z17 = z11;
                                                i10 = i12;
                                                if (!z10 && zB2) {
                                                    try {
                                                        arrayList.add(j.C(name + ".secure", str, strQ, capabilitiesForType, zF, zH, z17, false, true));
                                                        break;
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        if (G.f7399a <= 23) {
                                                        }
                                                        M0.m.c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strQ + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                i10 = i12;
                                                z10 = z12;
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            z10 = z12;
                                            i10 = i12;
                                        }
                                    } else {
                                        i10 = i12;
                                        z10 = z12;
                                    }
                                } else {
                                    i10 = i12;
                                    z10 = z12;
                                }
                            } catch (Exception e15) {
                                e = e15;
                                i10 = i12;
                                z10 = z12;
                            }
                        }
                    } else {
                        z10 = zE;
                        i10 = i11;
                    }
                }
                i11 = i10 + 1;
                bVar2 = bVar;
                zE = z10;
            }
            return arrayList;
        } catch (Exception e16) {
            throw new DecoderQueryException(e16);
        }
    }

    @RequiresNonNull({"#2.sampleMimeType"})
    public static List<j> v(l lVar, J0.r rVar, boolean z10, boolean z11) throws DecoderQueryException {
        List<j> listA = lVar.a(rVar.f3463n, z10, z11);
        return AbstractC5173t.s().j(listA).j(n(lVar, rVar, z10, z11)).k();
    }

    public static List<j> w(List<j> list, final J0.r rVar) {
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
            M0.m.h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f20232a.matcher(strArr[1]);
        if (!matcher.matches()) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numK = k(strGroup);
        if (numK == null) {
            M0.m.h("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numJ = j(str2);
        if (numJ != null) {
            return new Pair<>(numK, numJ);
        }
        M0.m.h("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    private static Pair<Integer, Integer> z(String str, String[] strArr, C0889h c0889h) {
        if (strArr.length < 4) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i10 = 1;
        Matcher matcher = f20232a.matcher(strArr[1]);
        if (!matcher.matches()) {
            M0.m.h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                M0.m.h("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i10 = (c0889h == null || c0889h.f3367c != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numB = B(str2);
        if (numB != null) {
            return new Pair<>(Integer.valueOf(i10), numB);
        }
        M0.m.h("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }
}
