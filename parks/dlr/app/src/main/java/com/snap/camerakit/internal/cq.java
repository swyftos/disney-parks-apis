package com.snap.camerakit.internal;

import android.media.MediaCodecInfo;
import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class cq {
    public static final Pattern a = Pattern.compile("^\\D?(\\d+)$");
    public static final HashMap b = new HashMap();
    public static int c = -1;

    public static int a() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i;
        if (c == -1) {
            int iMax = 0;
            List listI = i("video/avc", false, false);
            do3 do3Var = listI.isEmpty() ? null : (do3) listI.get(0);
            if (do3Var != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = do3Var.d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i2 = codecProfileLevelArr[iMax].level;
                    if (i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 16:
                            case 32:
                                i = 101376;
                                break;
                            case 64:
                                i = 202752;
                                break;
                            case n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER /* 128 */:
                            case n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER /* 256 */:
                                i = 414720;
                                break;
                            case 512:
                                i = 921600;
                                break;
                            case 1024:
                                i = 1310720;
                                break;
                            case 2048:
                            case ConstantsKt.DEFAULT_BLOCK_SIZE /* 4096 */:
                                i = 2097152;
                                break;
                            case ConstantsKt.DEFAULT_BUFFER_SIZE /* 8192 */:
                                i = 2228224;
                                break;
                            case 16384:
                                i = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i = 35651584;
                                break;
                            default:
                                i = -1;
                                break;
                        }
                    } else {
                        i = 25344;
                    }
                    iMax2 = Math.max(i, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, up3.a >= 21 ? 345600 : 172800);
            }
            c = iMax;
        }
        return c;
    }

    public static /* synthetic */ int b(of ofVar, Object obj, Object obj2) {
        return ofVar.a(obj2) - ofVar.a(obj);
    }

    public static /* synthetic */ int c(do3 do3Var) {
        String str = do3Var.a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (up3.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    public static /* synthetic */ int d(th4 th4Var, do3 do3Var) {
        try {
            return do3Var.g(th4Var) ? 1 : 0;
        } catch (xo5 unused) {
            return -1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:132:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:152:0x0221  */
    /* JADX WARN: Code duplicated, block: B:18:0x009d  */
    /* JADX WARN: Code duplicated, block: B:272:0x039a A[Catch: NumberFormatException -> 0x03a8, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x03a8, blocks: (B:244:0x0347, B:246:0x035b, B:257:0x0375, B:272:0x039a), top: B:553:0x0347 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:400:0x0555  */
    /* JADX WARN: Code duplicated, block: B:464:0x065b  */
    /* JADX WARN: Code duplicated, block: B:465:0x066e  */
    /* JADX WARN: Code duplicated, block: B:466:0x0671  */
    /* JADX WARN: Code duplicated, block: B:467:0x0674  */
    /* JADX WARN: Code duplicated, block: B:468:0x0677  */
    /* JADX WARN: Code duplicated, block: B:469:0x067a  */
    /* JADX WARN: Code duplicated, block: B:470:0x067d  */
    /* JADX WARN: Code duplicated, block: B:472:0x0680  */
    /* JADX WARN: Code duplicated, block: B:473:0x0683  */
    /* JADX WARN: Code duplicated, block: B:474:0x0686  */
    /* JADX WARN: Code duplicated, block: B:475:0x0689  */
    /* JADX WARN: Code duplicated, block: B:476:0x068c  */
    /* JADX WARN: Code duplicated, block: B:477:0x068f  */
    /* JADX WARN: Code duplicated, block: B:478:0x0692  */
    /* JADX WARN: Code duplicated, block: B:479:0x0695  */
    /* JADX WARN: Code duplicated, block: B:480:0x0698  */
    /* JADX WARN: Code duplicated, block: B:481:0x069b  */
    /* JADX WARN: Code duplicated, block: B:482:0x069e  */
    /* JADX WARN: Code duplicated, block: B:483:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:484:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:485:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:486:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:487:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:489:0x06af  */
    /* JADX WARN: Code duplicated, block: B:490:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x0114  */
    /* JADX WARN: Code duplicated, block: B:78:0x0146  */
    /* JADX WARN: Instruction removed from duplicated block: B:464:0x065b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:489:0x06af, please report this as an issue */
    public static Pair e(th4 th4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b2;
        byte b3;
        int i9;
        int i10;
        int i11;
        Integer num;
        Integer numValueOf = 1024;
        Integer numValueOf2 = Integer.valueOf(ConstantsKt.DEFAULT_BLOCK_SIZE);
        Integer numValueOf3 = Integer.valueOf(n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
        Integer numValueOf4 = Integer.valueOf(n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
        int i12 = 2;
        String str = th4Var.i;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        int i13 = 3;
        if ("video/dolby-vision".equals(th4Var.l)) {
            String str2 = th4Var.i;
            if (strArrSplit.length < 3) {
                cv4.a("Ignoring malformed Dolby Vision codec string: ", str2, "MediaCodecUtil");
            } else {
                Matcher matcher = a.matcher(strArrSplit[1]);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    if (strGroup != null) {
                        switch (strGroup) {
                            case "00":
                                num = 1;
                                break;
                            case "01":
                                num = 2;
                                break;
                            case "02":
                                num = 4;
                                break;
                            case "03":
                                num = 8;
                                break;
                            case "04":
                                num = 16;
                                break;
                            case "05":
                                num = 32;
                                break;
                            case "06":
                                num = 64;
                                break;
                            case "07":
                                num = numValueOf3;
                                break;
                            case "08":
                                num = numValueOf4;
                                break;
                            case "09":
                                num = 512;
                                break;
                            default:
                                num = null;
                                break;
                        }
                    } else {
                        num = null;
                    }
                    if (num == null) {
                        cv4.a("Unknown Dolby Vision profile string: ", strGroup, "MediaCodecUtil");
                    } else {
                        String str3 = strArrSplit[2];
                        if (str3 != null) {
                            switch (str3) {
                                case "01":
                                    numValueOf = 1;
                                    break;
                                case "02":
                                    numValueOf = 2;
                                    break;
                                case "03":
                                    numValueOf = 4;
                                    break;
                                case "04":
                                    numValueOf = 8;
                                    break;
                                case "05":
                                    numValueOf = 16;
                                    break;
                                case "06":
                                    numValueOf = 32;
                                    break;
                                case "07":
                                    numValueOf = 64;
                                    break;
                                case "08":
                                    numValueOf = numValueOf3;
                                    break;
                                case "09":
                                    numValueOf = numValueOf4;
                                    break;
                                case "10":
                                    numValueOf = 512;
                                    break;
                                case "11":
                                    break;
                                case "12":
                                    numValueOf = 2048;
                                    break;
                                case "13":
                                    numValueOf = numValueOf2;
                                    break;
                                default:
                                    numValueOf = null;
                                    break;
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            return new Pair(num, numValueOf);
                        }
                        cv4.a("Unknown Dolby Vision level string: ", str3, "MediaCodecUtil");
                    }
                } else {
                    cv4.a("Ignoring malformed Dolby Vision codec string: ", str2, "MediaCodecUtil");
                }
            }
            return null;
        }
        String str4 = strArrSplit[0];
        str4.getClass();
        switch (str4) {
            case "av01":
                String str5 = th4Var.i;
                ke0 ke0Var = th4Var.x;
                if (strArrSplit.length < 4) {
                    cv4.a("Ignoring malformed AV1 codec string: ", str5, "MediaCodecUtil");
                } else {
                    try {
                        int i14 = Integer.parseInt(strArrSplit[1]);
                        int i15 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i16 = Integer.parseInt(strArrSplit[3]);
                        if (i14 != 0) {
                            LogInstrumentation.w("MediaCodecUtil", "Unknown AV1 profile: " + i14);
                        } else if (i16 == 8 || i16 == 10) {
                            int i17 = i16 == 8 ? 1 : (ke0Var == null || !(ke0Var.d != null || (i = ke0Var.c) == 7 || i == 6)) ? 2 : ConstantsKt.DEFAULT_BLOCK_SIZE;
                            switch (i15) {
                                case 0:
                                    i2 = 1;
                                    break;
                                case 1:
                                    i2 = 2;
                                    break;
                                case 2:
                                    i2 = 4;
                                    break;
                                case 3:
                                    i2 = 8;
                                    break;
                                case 4:
                                    i2 = 16;
                                    break;
                                case 5:
                                    i2 = 32;
                                    break;
                                case 6:
                                    i2 = 64;
                                    break;
                                case 7:
                                    i2 = n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                                    break;
                                case 8:
                                    i2 = n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                                    break;
                                case 9:
                                    i2 = 512;
                                    break;
                                case 10:
                                    i2 = 1024;
                                    break;
                                case 11:
                                    i2 = 2048;
                                    break;
                                case 12:
                                    i2 = ConstantsKt.DEFAULT_BLOCK_SIZE;
                                    break;
                                case 13:
                                    i2 = 8192;
                                    break;
                                case 14:
                                    i2 = 16384;
                                    break;
                                case 15:
                                    i2 = 32768;
                                    break;
                                case 16:
                                    i2 = 65536;
                                    break;
                                case 17:
                                    i2 = 131072;
                                    break;
                                case 18:
                                    i2 = 262144;
                                    break;
                                case 19:
                                    i2 = 524288;
                                    break;
                                case 20:
                                    i2 = 1048576;
                                    break;
                                case 21:
                                    i2 = 2097152;
                                    break;
                                case 22:
                                    i2 = 4194304;
                                    break;
                                case 23:
                                    i2 = 8388608;
                                    break;
                                default:
                                    i2 = -1;
                                    break;
                            }
                            if (i2 != -1) {
                                return new Pair(Integer.valueOf(i17), Integer.valueOf(i2));
                            }
                            LogInstrumentation.w("MediaCodecUtil", "Unknown AV1 level: " + i15);
                        } else {
                            LogInstrumentation.w("MediaCodecUtil", "Unknown AV1 bit depth: " + i16);
                        }
                    } catch (NumberFormatException unused) {
                        cv4.a("Ignoring malformed AV1 codec string: ", str5, "MediaCodecUtil");
                    }
                }
                return null;
            case "avc1":
            case "avc2":
                String str6 = th4Var.i;
                if (strArrSplit.length < 2) {
                    cv4.a("Ignoring malformed AVC codec string: ", str6, "MediaCodecUtil");
                } else {
                    try {
                        if (strArrSplit[1].length() == 6) {
                            i3 = 16;
                            i4 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i5 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        } else {
                            i3 = 16;
                            if (strArrSplit.length >= 3) {
                                i4 = Integer.parseInt(strArrSplit[1]);
                                i5 = Integer.parseInt(strArrSplit[2]);
                            } else {
                                LogInstrumentation.w("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str6);
                            }
                        }
                        if (i4 != 66) {
                            if (i4 != 77) {
                                if (i4 == 88) {
                                    i6 = -1;
                                    i12 = 4;
                                } else if (i4 == 100) {
                                    i6 = -1;
                                    i12 = 8;
                                } else if (i4 == 110) {
                                    i12 = i3;
                                } else if (i4 != 122) {
                                    i6 = -1;
                                    i12 = i4 != 244 ? -1 : 64;
                                } else {
                                    i6 = -1;
                                    i12 = 32;
                                }
                            }
                            if (i12 == i6) {
                                LogInstrumentation.w("MediaCodecUtil", "Unknown AVC profile: " + i4);
                            } else {
                                switch (i5) {
                                    case 10:
                                        i7 = 1;
                                        break;
                                    case 11:
                                        i7 = 4;
                                        break;
                                    case 12:
                                        i7 = 8;
                                        break;
                                    case 13:
                                        i7 = i3;
                                        break;
                                    default:
                                        switch (i5) {
                                            case 20:
                                                i7 = 32;
                                                break;
                                            case 21:
                                                i7 = 64;
                                                break;
                                            case 22:
                                                i7 = n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                                                break;
                                            default:
                                                switch (i5) {
                                                    case 30:
                                                        i7 = n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                                                        break;
                                                    case 31:
                                                        i7 = 512;
                                                        break;
                                                    case 32:
                                                        i7 = 1024;
                                                        break;
                                                    default:
                                                        switch (i5) {
                                                            case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                                                                i7 = 2048;
                                                                break;
                                                            case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                                                                i7 = ConstantsKt.DEFAULT_BLOCK_SIZE;
                                                                break;
                                                            case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                                                                i7 = 8192;
                                                                break;
                                                            default:
                                                                switch (i5) {
                                                                    case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                                                                        i7 = 16384;
                                                                        break;
                                                                    case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                                                                        i7 = 32768;
                                                                        break;
                                                                    case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                                                                        i7 = 65536;
                                                                        break;
                                                                    default:
                                                                        i7 = -1;
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                if (i7 == -1) {
                                    return new Pair(Integer.valueOf(i12), Integer.valueOf(i7));
                                }
                                LogInstrumentation.w("MediaCodecUtil", "Unknown AVC level: " + i5);
                            }
                        } else {
                            i12 = 1;
                        }
                        i6 = -1;
                        if (i12 == i6) {
                            LogInstrumentation.w("MediaCodecUtil", "Unknown AVC profile: " + i4);
                        } else {
                            switch (i5) {
                                case 10:
                                    i7 = 1;
                                    break;
                                case 11:
                                    i7 = 4;
                                    break;
                                case 12:
                                    i7 = 8;
                                    break;
                                case 13:
                                    i7 = i3;
                                    break;
                                default:
                                    switch (i5) {
                                        case 20:
                                            i7 = 32;
                                            break;
                                        case 21:
                                            i7 = 64;
                                            break;
                                        case 22:
                                            i7 = n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                                            break;
                                        default:
                                            switch (i5) {
                                                case 30:
                                                    i7 = n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                                                    break;
                                                case 31:
                                                    i7 = 512;
                                                    break;
                                                case 32:
                                                    i7 = 1024;
                                                    break;
                                                default:
                                                    switch (i5) {
                                                        case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                                                            i7 = 2048;
                                                            break;
                                                        case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                                                            i7 = ConstantsKt.DEFAULT_BLOCK_SIZE;
                                                            break;
                                                        case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                                                            i7 = 8192;
                                                            break;
                                                        default:
                                                            switch (i5) {
                                                                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                                                                    i7 = 16384;
                                                                    break;
                                                                case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                                                                    i7 = 32768;
                                                                    break;
                                                                case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                                                                    i7 = 65536;
                                                                    break;
                                                                default:
                                                                    i7 = -1;
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            if (i7 == -1) {
                                return new Pair(Integer.valueOf(i12), Integer.valueOf(i7));
                            }
                            LogInstrumentation.w("MediaCodecUtil", "Unknown AVC level: " + i5);
                        }
                    } catch (NumberFormatException unused2) {
                        cv4.a("Ignoring malformed AVC codec string: ", str6, "MediaCodecUtil");
                    }
                }
                return null;
            case "hev1":
            case "hvc1":
                String str7 = th4Var.i;
                if (strArrSplit.length < 4) {
                    cv4.a("Ignoring malformed HEVC codec string: ", str7, "MediaCodecUtil");
                } else {
                    Matcher matcher2 = a.matcher(strArrSplit[1]);
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        if ("1".equals(strGroup2)) {
                            i8 = 1;
                        } else if ("2".equals(strGroup2)) {
                            i8 = 2;
                        } else {
                            cv4.a("Unknown HEVC profile string: ", strGroup2, "MediaCodecUtil");
                        }
                        String str8 = strArrSplit[3];
                        if (str8 != null) {
                            switch (str8.hashCode()) {
                                case 70821:
                                    if (!str8.equals("H30")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 0;
                                    }
                                    break;
                                case 70914:
                                    if (!str8.equals("H60")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 1;
                                    }
                                    break;
                                case 70917:
                                    if (!str8.equals("H63")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 2;
                                    }
                                    break;
                                case 71007:
                                    if (!str8.equals("H90")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 3;
                                    }
                                    break;
                                case 71010:
                                    if (!str8.equals("H93")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 4;
                                    }
                                    break;
                                case 74665:
                                    if (!str8.equals("L30")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 5;
                                    }
                                    break;
                                case 74758:
                                    if (!str8.equals("L60")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 6;
                                    }
                                    break;
                                case 74761:
                                    if (!str8.equals("L63")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 7;
                                    }
                                    break;
                                case 74851:
                                    if (!str8.equals("L90")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 8;
                                    }
                                    break;
                                case 74854:
                                    if (!str8.equals("L93")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 9;
                                    }
                                    break;
                                case 2193639:
                                    if (!str8.equals("H120")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 10;
                                    }
                                    break;
                                case 2193642:
                                    if (!str8.equals("H123")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 11;
                                    }
                                    break;
                                case 2193732:
                                    if (!str8.equals("H150")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 12;
                                        b2 = b3;
                                    }
                                    break;
                                case 2193735:
                                    if (!str8.equals("H153")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 13;
                                        b2 = b3;
                                    }
                                    break;
                                case 2193738:
                                    if (!str8.equals("H156")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 14;
                                        b2 = b3;
                                    }
                                    break;
                                case 2193825:
                                    if (!str8.equals("H180")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 15;
                                        b2 = b3;
                                    }
                                    break;
                                case 2193828:
                                    if (!str8.equals("H183")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 16;
                                    }
                                    break;
                                case 2193831:
                                    if (!str8.equals("H186")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 17;
                                    }
                                    break;
                                case 2312803:
                                    if (!str8.equals("L120")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 18;
                                        b2 = b3;
                                    }
                                    break;
                                case 2312806:
                                    if (!str8.equals("L123")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 19;
                                        b2 = b3;
                                    }
                                    break;
                                case 2312896:
                                    if (!str8.equals("L150")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 20;
                                    }
                                    break;
                                case 2312899:
                                    if (!str8.equals("L153")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 21;
                                        b2 = b3;
                                    }
                                    break;
                                case 2312902:
                                    if (!str8.equals("L156")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 22;
                                        b2 = b3;
                                    }
                                    break;
                                case 2312989:
                                    if (!str8.equals("L180")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 23;
                                    }
                                    break;
                                case 2312992:
                                    if (!str8.equals("L183")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 24;
                                        b2 = b3;
                                    }
                                    break;
                                case 2312995:
                                    if (!str8.equals("L186")) {
                                        b2 = -1;
                                    } else {
                                        b3 = 25;
                                        b2 = b3;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    numValueOf = 2;
                                    break;
                                case 1:
                                    numValueOf = 8;
                                    break;
                                case 2:
                                    numValueOf = 32;
                                    break;
                                case 3:
                                    numValueOf = numValueOf3;
                                    break;
                                case 4:
                                    numValueOf = 512;
                                    break;
                                case 5:
                                    numValueOf = 1;
                                    break;
                                case 6:
                                    numValueOf = 4;
                                    break;
                                case 7:
                                    numValueOf = 16;
                                    break;
                                case 8:
                                    numValueOf = 64;
                                    break;
                                case 9:
                                    numValueOf = numValueOf4;
                                    break;
                                case 10:
                                    numValueOf = 2048;
                                    break;
                                case 11:
                                    numValueOf = Integer.valueOf(ConstantsKt.DEFAULT_BUFFER_SIZE);
                                    break;
                                case 12:
                                    numValueOf = 32768;
                                    break;
                                case 13:
                                    numValueOf = 131072;
                                    break;
                                case 14:
                                    numValueOf = 524288;
                                    break;
                                case 15:
                                    numValueOf = 2097152;
                                    break;
                                case 16:
                                    numValueOf = 8388608;
                                    break;
                                case 17:
                                    numValueOf = 33554432;
                                    break;
                                case 18:
                                    break;
                                case 19:
                                    numValueOf = numValueOf2;
                                    break;
                                case 20:
                                    numValueOf = 16384;
                                    break;
                                case 21:
                                    numValueOf = 65536;
                                    break;
                                case 22:
                                    numValueOf = 262144;
                                    break;
                                case 23:
                                    numValueOf = 1048576;
                                    break;
                                case 24:
                                    numValueOf = 4194304;
                                    break;
                                case 25:
                                    numValueOf = 16777216;
                                    break;
                                default:
                                    numValueOf = null;
                                    break;
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            return new Pair(Integer.valueOf(i8), numValueOf);
                        }
                        cv4.a("Unknown HEVC level string: ", str8, "MediaCodecUtil");
                    } else {
                        cv4.a("Ignoring malformed HEVC codec string: ", str7, "MediaCodecUtil");
                    }
                }
                return null;
            case "mp4a":
                String str9 = th4Var.i;
                if (strArrSplit.length != 3) {
                    cv4.a("Ignoring malformed MP4A codec string: ", str9, "MediaCodecUtil");
                } else {
                    try {
                        if ("audio/mp4a-latm".equals(el2.b(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i18 = Integer.parseInt(strArrSplit[2]);
                            if (i18 == 17) {
                                i13 = 17;
                            } else if (i18 == 20) {
                                i13 = 20;
                            } else if (i18 == 23) {
                                i13 = 23;
                            } else if (i18 == 29) {
                                i13 = 29;
                            } else if (i18 == 39) {
                                i13 = 39;
                            } else if (i18 != 42) {
                                switch (i18) {
                                    case 1:
                                        i13 = 1;
                                        break;
                                    case 2:
                                        i13 = 2;
                                        break;
                                    case 3:
                                        break;
                                    case 4:
                                        i9 = -1;
                                        i13 = 4;
                                        break;
                                    case 5:
                                        i13 = 5;
                                        break;
                                    case 6:
                                        i9 = -1;
                                        i13 = 6;
                                        break;
                                    default:
                                        i9 = -1;
                                        i13 = -1;
                                        break;
                                }
                                if (i13 != i9) {
                                    return new Pair(Integer.valueOf(i13), 0);
                                }
                            } else {
                                i13 = 42;
                            }
                            i9 = -1;
                            if (i13 != i9) {
                                return new Pair(Integer.valueOf(i13), 0);
                            }
                        }
                    } catch (NumberFormatException unused3) {
                        cv4.a("Ignoring malformed MP4A codec string: ", str9, "MediaCodecUtil");
                    }
                }
                return null;
            case "vp09":
                String str10 = th4Var.i;
                if (strArrSplit.length < 3) {
                    cv4.a("Ignoring malformed VP9 codec string: ", str10, "MediaCodecUtil");
                } else {
                    try {
                        int i19 = Integer.parseInt(strArrSplit[1]);
                        int i20 = Integer.parseInt(strArrSplit[2]);
                        if (i19 == 0) {
                            i10 = 1;
                        } else if (i19 == 1) {
                            i10 = 2;
                        } else if (i19 != 2) {
                            i10 = i19 != 3 ? -1 : 8;
                        } else {
                            i10 = 4;
                        }
                        if (i10 == -1) {
                            LogInstrumentation.w("MediaCodecUtil", "Unknown VP9 profile: " + i19);
                        } else {
                            if (i20 == 10) {
                                i11 = 1;
                            } else if (i20 == 11) {
                                i11 = 2;
                            } else if (i20 == 20) {
                                i11 = 4;
                            } else if (i20 == 21) {
                                i11 = 8;
                            } else if (i20 == 30) {
                                i11 = 16;
                            } else if (i20 == 31) {
                                i11 = 32;
                            } else if (i20 == 40) {
                                i11 = 64;
                            } else if (i20 == 41) {
                                i11 = n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                            } else if (i20 == 50) {
                                i11 = n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                            } else if (i20 != 51) {
                                switch (i20) {
                                    case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                                        i11 = 2048;
                                        break;
                                    case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                                        i11 = ConstantsKt.DEFAULT_BLOCK_SIZE;
                                        break;
                                    case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                                        i11 = 8192;
                                        break;
                                    default:
                                        i11 = -1;
                                        break;
                                }
                            } else {
                                i11 = 512;
                            }
                            if (i11 != -1) {
                                return new Pair(Integer.valueOf(i10), Integer.valueOf(i11));
                            }
                            LogInstrumentation.w("MediaCodecUtil", "Unknown VP9 level: " + i20);
                        }
                    } catch (NumberFormatException unused4) {
                        cv4.a("Ignoring malformed VP9 codec string: ", str10, "MediaCodecUtil");
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public static String f(MediaCodecInfo mediaCodecInfo, String str, String str2) {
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
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x0121 A[Catch: Exception -> 0x0169, TRY_ENTER, TryCatch #2 {Exception -> 0x0169, blocks: (B:3:0x0008, B:5:0x001d, B:7:0x0027, B:78:0x0140, B:10:0x0031, B:13:0x0040, B:72:0x0119, B:75:0x0121, B:77:0x0127, B:79:0x0146, B:80:0x0167), top: B:89:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0146 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static ArrayList g(af5 af5Var, dz5 dz5Var) throws xo5 {
        String strF;
        int i;
        String str;
        boolean zD;
        af5 af5Var2 = af5Var;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = af5Var2.a;
            int iA = dz5Var.a();
            boolean zB = dz5Var.b();
            int i2 = 0;
            while (i2 < iA) {
                MediaCodecInfo mediaCodecInfoA = dz5Var.a(i2);
                int i3 = up3.a;
                if (i3 < 29 || !d55.a(mediaCodecInfoA)) {
                    int i4 = i2;
                    String name = mediaCodecInfoA.getName();
                    if (m(mediaCodecInfoA, name, zB, str2) && (strF = f(mediaCodecInfoA, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strF);
                            boolean zA = dz5Var.a("tunneled-playback", strF, capabilitiesForType);
                            boolean zB2 = dz5Var.b("tunneled-playback", capabilitiesForType);
                            boolean z = af5Var2.c;
                            if ((z || !zB2) && (!z || zA)) {
                                boolean zA2 = dz5Var.a("secure-playback", strF, capabilitiesForType);
                                boolean zB3 = dz5Var.b("secure-playback", capabilitiesForType);
                                boolean z2 = af5Var2.b;
                                if ((z2 || !zB3) && (!z2 || zA2)) {
                                    boolean zB4 = i3 >= 29 ? d55.b(mediaCodecInfoA) : !l(mediaCodecInfoA);
                                    try {
                                        boolean zL = l(mediaCodecInfoA);
                                        if (i3 >= 29) {
                                            zD = d55.d(mediaCodecInfoA);
                                        } else {
                                            String strA = xj3.a(mediaCodecInfoA.getName());
                                            zD = (strA.startsWith("omx.google.") || strA.startsWith("c2.android.") || strA.startsWith("c2.google.")) ? false : true;
                                        }
                                        if (zB && af5Var2.b == zA2) {
                                            i = i4;
                                            str = strF;
                                            arrayList.add(do3.c(name, str2, str, capabilitiesForType, zB4, zL, zD, false));
                                        } else {
                                            if (!zB) {
                                                try {
                                                    if (!af5Var2.b) {
                                                        i = i4;
                                                        str = strF;
                                                        try {
                                                            arrayList.add(do3.c(name, str2, str, capabilitiesForType, zB4, zL, zD, false));
                                                        } catch (Exception e) {
                                                            e = e;
                                                            if (up3.a <= 23) {
                                                            }
                                                            LogInstrumentation.e("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                                            throw e;
                                                        }
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    i = i4;
                                                    str = strF;
                                                    if (up3.a <= 23) {
                                                    }
                                                    LogInstrumentation.e("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                                    throw e;
                                                }
                                            }
                                            boolean z3 = zD;
                                            i = i4;
                                            boolean z4 = zB4;
                                            str = strF;
                                            if (!zB && zA2) {
                                                try {
                                                    arrayList.add(do3.c(name + ".secure", str2, str, capabilitiesForType, z4, zL, z3, true));
                                                    break;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    if (up3.a <= 23 || arrayList.isEmpty()) {
                                                        LogInstrumentation.e("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                                        throw e;
                                                    }
                                                    LogInstrumentation.e("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                                    i2 = i + 1;
                                                    af5Var2 = af5Var;
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i = i4;
                                        str = strF;
                                    }
                                } else {
                                    i = i4;
                                }
                            } else {
                                i = i4;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            i = i4;
                            str = strF;
                        }
                    } else {
                        i = i4;
                    }
                } else {
                    i = i2;
                }
                i2 = i + 1;
                af5Var2 = af5Var;
            }
            return arrayList;
        } catch (Exception e6) {
            throw new xo5(e6);
        }
    }

    public static ArrayList h(List list, final th4 th4Var) {
        ArrayList arrayList = new ArrayList(list);
        k(arrayList, new of() { // from class: com.snap.camerakit.internal.yp
            @Override // com.snap.camerakit.internal.of
            public final int a(Object obj) {
                return cq.d(th4Var, (do3) obj);
            }
        });
        return arrayList;
    }

    public static synchronized List i(String str, boolean z, boolean z2) {
        try {
            af5 af5Var = new af5(str, z, z2);
            HashMap map = b;
            List list = (List) map.get(af5Var);
            if (list != null) {
                return list;
            }
            int i = up3.a;
            ArrayList arrayListG = g(af5Var, i >= 21 ? new m5(z, z2) : new v86());
            if (z && arrayListG.isEmpty() && 21 <= i && i <= 23) {
                arrayListG = g(af5Var, new v86());
                if (!arrayListG.isEmpty()) {
                    LogInstrumentation.w("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((do3) arrayListG.get(0)).a);
                }
            }
            j(str, arrayListG);
            List listUnmodifiableList = Collections.unmodifiableList(arrayListG);
            map.put(af5Var, listUnmodifiableList);
            return listUnmodifiableList;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void j(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (up3.a < 26 && up3.b.equals("R9") && arrayList.size() == 1 && ((do3) arrayList.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(do3.c("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            k(arrayList, new of() { // from class: com.snap.camerakit.internal.zp
                @Override // com.snap.camerakit.internal.of
                public final int a(Object obj) {
                    return cq.c((do3) obj);
                }
            });
        }
        int i = up3.a;
        if (i < 21 && arrayList.size() > 1) {
            String str2 = ((do3) arrayList.get(0)).a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                k(arrayList, new of() { // from class: com.snap.camerakit.internal.aq
                    @Override // com.snap.camerakit.internal.of
                    public final int a(Object obj) {
                        return cq.n((do3) obj);
                    }
                });
            }
        }
        if (i >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((do3) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((do3) arrayList.remove(0));
    }

    public static void k(ArrayList arrayList, final of ofVar) {
        Collections.sort(arrayList, new Comparator() { // from class: com.snap.camerakit.internal.bq
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return cq.b(ofVar, obj, obj2);
            }
        });
    }

    public static boolean l(MediaCodecInfo mediaCodecInfo) {
        if (up3.a >= 29) {
            return d55.c(mediaCodecInfo);
        }
        String strA = xj3.a(mediaCodecInfo.getName());
        if (strA.startsWith("arc.")) {
            return false;
        }
        if (strA.startsWith("omx.google.") || strA.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strA.startsWith("omx.sec.") && strA.contains(".sw.")) || strA.equals("omx.qcom.video.decoder.hevcswvdec") || strA.startsWith("c2.android.") || strA.startsWith("c2.google.")) {
            return true;
        }
        return (strA.startsWith("omx.") || strA.startsWith("c2.")) ? false : true;
    }

    public static boolean m(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = up3.a;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = up3.b;
            if ("a70".equals(str3) || ("Xiaomi".equals(up3.c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = up3.b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = up3.b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(up3.c))) {
            String str6 = up3.b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(up3.c)) {
            String str7 = up3.b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i <= 19 && up3.b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return ("audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static /* synthetic */ int n(do3 do3Var) {
        return do3Var.a.startsWith("OMX.google") ? 1 : 0;
    }
}
