package com.snap.camerakit.internal;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class do3 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public do3(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.e = z;
        this.f = z2;
        this.g = "video".equals(el2.c(str2));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    public static do3 c(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4) {
        int i;
        boolean z5 = false;
        boolean z6 = true;
        if (codecCapabilities != null && (i = up3.a) >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback")) {
            if (i <= 22) {
                String str4 = up3.d;
                if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                }
            }
            z5 = true;
        }
        if (codecCapabilities != null && up3.a >= 21) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        if (!z4 && (codecCapabilities == null || up3.a < 21 || !codecCapabilities.isFeatureSupported("secure-playback"))) {
            z6 = false;
        }
        return new do3(str, str2, str3, codecCapabilities, z5, z6);
    }

    public final Point a(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i3 = up3.a;
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    public final cc1 b(th4 th4Var, th4 th4Var2) {
        th4 th4Var3;
        th4 th4Var4;
        int i = !up3.p(th4Var.l, th4Var2.l) ? 8 : 0;
        if (this.g) {
            if (th4Var.t != th4Var2.t) {
                i |= 1024;
            }
            if (!this.e && (th4Var.q != th4Var2.q || th4Var.r != th4Var2.r)) {
                i |= 512;
            }
            if (!up3.p(th4Var.x, th4Var2.x)) {
                i |= 2048;
            }
            String str = this.a;
            if (up3.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !th4Var.b(th4Var2)) {
                i |= 2;
            }
            if (i == 0) {
                return new cc1(this.a, th4Var, th4Var2, th4Var.b(th4Var2) ? 3 : 2, 0);
            }
            th4Var3 = th4Var;
            th4Var4 = th4Var2;
        } else {
            th4Var3 = th4Var;
            th4Var4 = th4Var2;
            if (th4Var3.y != th4Var4.y) {
                i |= ConstantsKt.DEFAULT_BLOCK_SIZE;
            }
            if (th4Var3.z != th4Var4.z) {
                i |= ConstantsKt.DEFAULT_BUFFER_SIZE;
            }
            if (th4Var3.A != th4Var4.A) {
                i |= 16384;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.b)) {
                Pair pairE = cq.e(th4Var3);
                Pair pairE2 = cq.e(th4Var4);
                if (pairE != null && pairE2 != null) {
                    int iIntValue = ((Integer) pairE.first).intValue();
                    int iIntValue2 = ((Integer) pairE2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new cc1(this.a, th4Var3, th4Var4, 3, 0);
                    }
                }
            }
            if (!th4Var3.b(th4Var4)) {
                i |= 32;
            }
            if ("audio/opus".equals(this.b)) {
                i |= 2;
            }
            if (i == 0) {
                return new cc1(this.a, th4Var3, th4Var4, 1, 0);
            }
        }
        return new cc1(this.a, th4Var3, th4Var4, 0, i);
    }

    public final void d(String str) {
        LogInstrumentation.d("MediaCodecInfo", "NoSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + up3.e + "]");
    }

    public final boolean e() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        if (up3.a >= 29 && "video/x-vnd.on2.vp9".equals(this.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean f(double d, int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            d("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            d("sizeAndRate.vCaps");
            return false;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i3 = up3.a;
        Point point = new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
        int i4 = point.x;
        int i5 = point.y;
        if (!((d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i4, i5) : videoCapabilities.areSizeAndRateSupported(i4, i5, Math.floor(d)))) {
            if (i < i2 && (!"OMX.MTK.VIDEO.DECODER.HEVC".equals(this.a) || !"mcv5a".equals(up3.b))) {
                int widthAlignment2 = videoCapabilities.getWidthAlignment();
                int heightAlignment2 = videoCapabilities.getHeightAlignment();
                Point point2 = new Point((((i2 + widthAlignment2) - 1) / widthAlignment2) * widthAlignment2, (((i + heightAlignment2) - 1) / heightAlignment2) * heightAlignment2);
                int i6 = point2.x;
                int i7 = point2.y;
                if ((d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i6, i7) : videoCapabilities.areSizeAndRateSupported(i6, i7, Math.floor(d))) {
                    LogInstrumentation.d("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i + "x" + i2 + "x" + d) + "] [" + this.a + ", " + this.b + "] [" + up3.e + "]");
                }
            }
            d("sizeAndRate.support, " + i + "x" + i2 + "x" + d);
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:231:0x0371  */
    /* JADX WARN: Code duplicated, block: B:233:0x0375  */
    /* JADX WARN: Code duplicated, block: B:235:0x0379  */
    /* JADX WARN: Code duplicated, block: B:236:0x0380  */
    /* JADX WARN: Code duplicated, block: B:238:0x0386  */
    /* JADX WARN: Code duplicated, block: B:239:0x038d  */
    /* JADX WARN: Code duplicated, block: B:270:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:271:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:273:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:274:0x0402  */
    /* JADX WARN: Code duplicated, block: B:277:0x042f  */
    /* JADX WARN: Code duplicated, block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:277:0x042f, please report this as an issue */
    public final boolean g(th4 th4Var) {
        boolean z;
        int i;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        String str;
        String str2;
        int maxInputChannelCount;
        int i2;
        int i3;
        String strB;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i4;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        cb2 cb2VarA;
        String str3 = th4Var.i;
        if (str3 == null || this.b == null) {
            z = false;
        } else {
            ArrayList arrayList = el2.a;
            String strA = xj3.a(str3.trim());
            if (strA.startsWith("avc1") || strA.startsWith("avc3")) {
                strB = "video/avc";
            } else if (strA.startsWith("hev1") || strA.startsWith("hvc1")) {
                strB = "video/hevc";
            } else if (strA.startsWith("dvav") || strA.startsWith("dva1") || strA.startsWith("dvhe") || strA.startsWith("dvh1")) {
                strB = "video/dolby-vision";
            } else if (strA.startsWith("av01")) {
                strB = "video/av01";
            } else if (strA.startsWith("vp9") || strA.startsWith("vp09")) {
                strB = "video/x-vnd.on2.vp9";
            } else if (strA.startsWith("vp8") || strA.startsWith("vp08")) {
                strB = "video/x-vnd.on2.vp8";
            } else if (strA.startsWith("mp4a")) {
                strB = (!strA.startsWith("mp4a.") || (cb2VarA = el2.a(strA)) == null) ? null : el2.b(cb2VarA.a);
                if (strB == null) {
                    strB = "audio/mp4a-latm";
                }
            } else if (strA.startsWith("mha1")) {
                strB = "audio/mha1";
            } else if (strA.startsWith("mhm1")) {
                strB = "audio/mhm1";
            } else if (strA.startsWith("ac-3") || strA.startsWith("dac3")) {
                strB = "audio/ac3";
            } else if (strA.startsWith("ec-3") || strA.startsWith("dec3")) {
                strB = "audio/eac3";
            } else if (strA.startsWith("ec+3")) {
                strB = "audio/eac3-joc";
            } else if (strA.startsWith("ac-4") || strA.startsWith("dac4")) {
                strB = "audio/ac4";
            } else if (strA.startsWith("dtsc")) {
                strB = "audio/vnd.dts";
            } else if (strA.startsWith("dtse")) {
                strB = "audio/vnd.dts.hd;profile=lbr";
            } else if (strA.startsWith("dtsh") || strA.startsWith("dtsl")) {
                strB = "audio/vnd.dts.hd";
            } else if (strA.startsWith("dtsx")) {
                strB = "audio/vnd.dts.uhd;profile=p2";
            } else if (strA.startsWith("opus")) {
                strB = "audio/opus";
            } else if (strA.startsWith("vorbis")) {
                strB = "audio/vorbis";
            } else if (strA.startsWith("flac")) {
                strB = "audio/flac";
            } else if (strA.startsWith("stpp")) {
                strB = "application/ttml+xml";
            } else if (strA.startsWith("wvtt")) {
                strB = "text/vtt";
            } else if (strA.contains("cea708")) {
                strB = "application/cea-708";
            } else if (strA.contains("eia608") || strA.contains("cea608")) {
                strB = "application/cea-608";
            } else {
                ArrayList arrayList2 = el2.a;
                if (arrayList2.size() > 0) {
                    arrayList2.get(0).getClass();
                    throw new ClassCastException();
                }
                strB = null;
            }
            if (strB == null) {
                z = false;
            } else {
                if (!this.b.equals(strB)) {
                    d("codec.mime " + th4Var.i + ", " + strB);
                    return false;
                }
                Pair pairE = cq.e(th4Var);
                if (pairE == null) {
                    z = false;
                } else {
                    int iIntValue = ((Integer) pairE.first).intValue();
                    int iIntValue2 = ((Integer) pairE.second).intValue();
                    if (this.g || iIntValue == 42) {
                        MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.d;
                        if (codecCapabilities2 == null || (codecProfileLevelArr = codecCapabilities2.profileLevels) == null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        z = false;
                        if (up3.a <= 23 && "video/x-vnd.on2.vp9".equals(this.b) && codecProfileLevelArr.length == 0) {
                            MediaCodecInfo.CodecCapabilities codecCapabilities3 = this.d;
                            int iIntValue3 = (codecCapabilities3 == null || (videoCapabilities = codecCapabilities3.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                            if (iIntValue3 >= 180000000) {
                                i4 = 1024;
                            } else if (iIntValue3 >= 120000000) {
                                i4 = 512;
                            } else if (iIntValue3 >= 60000000) {
                                i4 = n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                            } else if (iIntValue3 >= 30000000) {
                                i4 = n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                            } else if (iIntValue3 >= 18000000) {
                                i4 = 64;
                            } else if (iIntValue3 >= 12000000) {
                                i4 = 32;
                            } else if (iIntValue3 >= 7200000) {
                                i4 = 16;
                            } else if (iIntValue3 >= 3600000) {
                                i4 = 8;
                            } else if (iIntValue3 >= 1800000) {
                                i4 = 4;
                            } else {
                                i4 = iIntValue3 >= 800000 ? 2 : 1;
                            }
                            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                            codecProfileLevel.profile = 1;
                            codecProfileLevel.level = i4;
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                        }
                        int length = codecProfileLevelArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                d("codec.profileLevel, " + th4Var.i + ", " + strB);
                                return false;
                            }
                            MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = codecProfileLevelArr[i5];
                            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2 = codecProfileLevelArr;
                            if (codecProfileLevel2.profile == iIntValue && codecProfileLevel2.level >= iIntValue2) {
                                break;
                            }
                            i5++;
                            codecProfileLevelArr = codecProfileLevelArr2;
                        }
                    } else {
                        z = false;
                    }
                }
            }
        }
        if (this.g) {
            int i6 = th4Var.q;
            if (i6 <= 0 || (i3 = th4Var.r) <= 0) {
                return true;
            }
            if (up3.a >= 21) {
                return f(th4Var.s, i6, i3);
            }
            boolean z2 = i6 * i3 <= cq.a() ? true : z;
            if (!z2) {
                d("legacyFrameSize, " + th4Var.q + "x" + th4Var.r);
            }
            return z2;
        }
        int i7 = up3.a;
        if (i7 < 21) {
            return true;
        }
        int i8 = th4Var.z;
        if (i8 == -1) {
            i = th4Var.y;
            if (i != -1) {
                return true;
            }
            codecCapabilities = this.d;
            if (codecCapabilities == null) {
                d("channelCount.caps");
            } else {
                audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    d("channelCount.aCaps");
                } else {
                    str = this.a;
                    str2 = this.b;
                    maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                    if (maxInputChannelCount <= 1 && ((i7 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                        if ("audio/ac3".equals(str2)) {
                            i2 = 6;
                        } else if ("audio/eac3".equals(str2)) {
                            i2 = 16;
                        } else {
                            i2 = 30;
                        }
                        LogInstrumentation.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i2 + "]");
                        maxInputChannelCount = i2;
                    }
                    if (maxInputChannelCount < i) {
                        return true;
                    }
                    d("channelCount.support, " + i);
                }
            }
        } else {
            MediaCodecInfo.CodecCapabilities codecCapabilities4 = this.d;
            if (codecCapabilities4 == null) {
                d("sampleRate.caps");
            } else {
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities4.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    d("sampleRate.aCaps");
                } else if (audioCapabilities2.isSampleRateSupported(i8)) {
                    i = th4Var.y;
                    if (i != -1) {
                        return true;
                    }
                    codecCapabilities = this.d;
                    if (codecCapabilities == null) {
                        d("channelCount.caps");
                    } else {
                        audioCapabilities = codecCapabilities.getAudioCapabilities();
                        if (audioCapabilities == null) {
                            d("channelCount.aCaps");
                        } else {
                            str = this.a;
                            str2 = this.b;
                            maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                            if (maxInputChannelCount <= 1) {
                                if ("audio/ac3".equals(str2)) {
                                    i2 = 6;
                                } else if ("audio/eac3".equals(str2)) {
                                    i2 = 16;
                                } else {
                                    i2 = 30;
                                }
                                LogInstrumentation.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i2 + "]");
                                maxInputChannelCount = i2;
                            }
                            if (maxInputChannelCount < i) {
                                return true;
                            }
                            d("channelCount.support, " + i);
                        }
                    }
                } else {
                    d("sampleRate.support, " + i8);
                }
            }
        }
        return z;
    }

    public final boolean h(th4 th4Var) {
        if (this.g) {
            return this.e;
        }
        Pair pairE = cq.e(th4Var);
        return pairE != null && ((Integer) pairE.first).intValue() == 42;
    }

    public final String toString() {
        return this.a;
    }
}
