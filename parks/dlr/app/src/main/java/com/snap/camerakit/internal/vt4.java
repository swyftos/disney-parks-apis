package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vt4 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final ww4 c = new ww4();
    public dp d;
    public int e;
    public int f;
    public long g;

    public final void a() {
        this.e = 0;
        this.b.clear();
        ww4 ww4Var = this.c;
        ww4Var.b = 0;
        ww4Var.c = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:212:0x049d  */
    /* JADX WARN: Code duplicated, block: B:218:0x04b2  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(fj5 fj5Var) throws z11, EOFException, InterruptedIOException {
        long j;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        ft0 ft0Var;
        int i4;
        int i5;
        String str;
        boolean z3;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        long j2;
        int i13;
        int i14;
        int i15;
        int iB;
        long j3;
        if (this.d == null) {
            throw new IllegalStateException();
        }
        while (true) {
            ak4 ak4Var = (ak4) this.b.peek();
            int i16 = 1;
            if (ak4Var != null && ((h23) fj5Var).d >= ak4Var.b) {
                this.d.a.n(((ak4) this.b.pop()).a);
                return true;
            }
            int i17 = 8;
            int i18 = 0;
            if (this.e == 0) {
                long jA = this.c.a(fj5Var, true, false, 4);
                if (jA == -2) {
                    h23 h23Var = (h23) fj5Var;
                    h23Var.f = 0;
                    while (true) {
                        h23Var.g(this.a, 0, 4, false);
                        byte b = this.a[0];
                        i15 = 0;
                        do {
                            long[] jArr = ww4.d;
                            if (i15 < 8) {
                                j = 0;
                                j3 = jArr[i15] & ((long) b);
                                i15++;
                            } else {
                                j = 0;
                                i15 = -1;
                            }
                            if (i15 == -1 && i15 <= 4) {
                                iB = (int) ww4.b(this.a, i15, false);
                                this.d.a.getClass();
                                if (iB == 357149030 || iB == 524531317 || iB == 475249515 || iB == 374648427) {
                                }
                            }
                            h23Var.h(1);
                        } while (j3 == 0);
                        if (i15 == -1) {
                        }
                        h23Var.h(1);
                    }
                    h23Var.h(i15);
                    jA = iB;
                } else {
                    j = 0;
                }
                if (jA == -1) {
                    return false;
                }
                this.f = (int) jA;
                this.e = 1;
            } else {
                j = 0;
            }
            if (this.e == 1) {
                this.g = this.c.a(fj5Var, false, true, 8);
                this.e = 2;
            }
            dp dpVar = this.d;
            int i19 = this.f;
            dpVar.a.getClass();
            int i20 = 3;
            switch (i19) {
                case n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER /* 131 */:
                case n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER /* 136 */:
                case n36.BITMOJI_APP_B_S_LOGIN_PAGE_VIEW_FIELD_NUMBER /* 155 */:
                case n36.BITMOJI_APP_S_C_LOGIN_SUCCESS_FIELD_NUMBER /* 159 */:
                case n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER /* 176 */:
                case n36.BITMOJI_APP_AUTH_EVENT_FIELD_NUMBER /* 179 */:
                case n36.PUSH_NOTIFICATION_SUCCESS_IN_P_N_S_FIELD_NUMBER /* 186 */:
                case n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_CHANGE_FIELD_NUMBER /* 215 */:
                case n36.BITMOJI_APP_ACCOUNT_EMAIL_EVENT_FIELD_NUMBER /* 231 */:
                case n36.CAMERA_KIT_PROFILING_METRICS_EVENT_FIELD_NUMBER /* 238 */:
                case n36.CAMERA_KIT_LENS_DOWNLOAD_FIELD_NUMBER /* 241 */:
                case n36.LENSSTUDIO_MATERIALNODE_ADD_FIELD_NUMBER /* 251 */:
                case 16871:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 21998:
                case 22186:
                case 22203:
                case 25188:
                case 30321:
                case 2352003:
                case 2807729:
                    i = 2;
                    break;
                case n36.GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER /* 134 */:
                case 17026:
                case 21358:
                case 2274716:
                    i = 3;
                    break;
                case n36.MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER /* 160 */:
                case n36.MERLIN_AUTH_EMAIL_CODE_SUBMIT_FIELD_NUMBER /* 166 */:
                case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_LAUNCH_FIELD_NUMBER /* 174 */:
                case n36.BITMOJI_APP_DOWNLOAD_LATENCY_FIELD_NUMBER /* 183 */:
                case n36.PUSH_NOTIFICATION_RECEIVED_IN_P_N_S_FIELD_NUMBER /* 187 */:
                case n36.VERIFY_KIT_EVENT_FIELD_NUMBER /* 224 */:
                case n36.PUSH_NOTIFICATION_ACCEPTED_IN_MESH_FIELD_NUMBER /* 225 */:
                case 16868:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30113:
                case 30320:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    i = 1;
                    break;
                case n36.BITMOJI_APP_B_S_LOGIN_SUCCESS_FIELD_NUMBER /* 161 */:
                case n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 163 */:
                case n36.BITMOJI_APP_S_C_LOGIN_TAP_FIELD_NUMBER /* 165 */:
                case 16877:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    i = 4;
                    break;
                case n36.MERLIN_AUTH_EVENT_FIELD_NUMBER /* 181 */:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                case 30323:
                case 30324:
                case 30325:
                    i = 5;
                    break;
                default:
                    i = 0;
                    break;
            }
            if (i != 0) {
                if (i == 1) {
                    long j4 = ((h23) fj5Var).d;
                    this.b.push(new ak4(this.f, this.g + j4));
                    dp dpVar2 = this.d;
                    int i21 = this.f;
                    long j5 = this.g;
                    y90 y90Var = dpVar2.a;
                    ct5 ct5Var = y90Var.a0;
                    if (ct5Var == null) {
                        throw new IllegalStateException();
                    }
                    if (i21 == 160) {
                        i2 = 0;
                        y90Var.Q = false;
                    } else if (i21 == 174) {
                        i2 = 0;
                        y90Var.u = new sz();
                    } else if (i21 != 187) {
                        if (i21 == 19899) {
                            y90Var.w = -1;
                            y90Var.x = -1L;
                        } else if (i21 == 20533) {
                            y90Var.g(i21);
                            y90Var.u.h = true;
                        } else if (i21 == 21968) {
                            y90Var.g(i21);
                            y90Var.u.x = true;
                        } else if (i21 == 408125543) {
                            long j6 = y90Var.q;
                            if (j6 != -1 && j6 != j4) {
                                throw new z11("Multiple Segment elements not supported", null, true, 1);
                            }
                            y90Var.q = j4;
                            y90Var.p = j5;
                        } else if (i21 == 475249515) {
                            y90Var.C = new ft0();
                            y90Var.D = new ft0();
                        } else if (i21 == 524531317 && !y90Var.v) {
                            if (!y90Var.d || y90Var.z == -1) {
                                ((a84) ct5Var).m(new m32(y90Var.t));
                                y90Var.v = true;
                            } else {
                                y90Var.y = true;
                            }
                        }
                        i2 = 0;
                    } else {
                        i2 = 0;
                        y90Var.E = false;
                    }
                    this.e = i2;
                    return true;
                }
                byte b2 = UByte.MAX_VALUE;
                if (i == 2) {
                    long j7 = this.g;
                    if (j7 > 8) {
                        throw new z11("Invalid integer size: " + this.g, null, true, 1);
                    }
                    dp dpVar3 = this.d;
                    int i22 = this.f;
                    int i23 = (int) j7;
                    ((h23) fj5Var).i(this.a, 0, i23, false);
                    long j8 = j;
                    for (int i24 = 0; i24 < i23; i24++) {
                        j8 = ((long) (this.a[i24] & UByte.MAX_VALUE)) | (j8 << 8);
                    }
                    y90 y90Var2 = dpVar3.a;
                    y90Var2.getClass();
                    if (i22 != 20529) {
                        if (i22 != 20530) {
                            switch (i22) {
                                case n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER /* 131 */:
                                    y90Var2.g(i22);
                                    y90Var2.u.d = (int) j8;
                                    break;
                                case n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER /* 136 */:
                                    y90Var2.g(i22);
                                    y90Var2.u.V = j8 == 1;
                                    break;
                                case n36.BITMOJI_APP_B_S_LOGIN_PAGE_VIEW_FIELD_NUMBER /* 155 */:
                                    y90Var2.I = y90Var2.f(j8);
                                    break;
                                case n36.BITMOJI_APP_S_C_LOGIN_SUCCESS_FIELD_NUMBER /* 159 */:
                                    y90Var2.g(i22);
                                    y90Var2.u.O = (int) j8;
                                    break;
                                case n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER /* 176 */:
                                    y90Var2.g(i22);
                                    y90Var2.u.m = (int) j8;
                                    break;
                                case n36.BITMOJI_APP_AUTH_EVENT_FIELD_NUMBER /* 179 */:
                                    ft0 ft0Var2 = y90Var2.C;
                                    if (ft0Var2 == null || y90Var2.D == null) {
                                        throw new z11(ax3.a("Element ", i22, " must be in a Cues"), null, true, 1);
                                    }
                                    ft0Var2.b(y90Var2.f(j8));
                                    break;
                                case n36.PUSH_NOTIFICATION_SUCCESS_IN_P_N_S_FIELD_NUMBER /* 186 */:
                                    y90Var2.g(i22);
                                    y90Var2.u.n = (int) j8;
                                    break;
                                case n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_CHANGE_FIELD_NUMBER /* 215 */:
                                    y90Var2.g(i22);
                                    y90Var2.u.c = (int) j8;
                                    break;
                                case n36.BITMOJI_APP_ACCOUNT_EMAIL_EVENT_FIELD_NUMBER /* 231 */:
                                    y90Var2.B = y90Var2.f(j8);
                                    break;
                                case n36.CAMERA_KIT_PROFILING_METRICS_EVENT_FIELD_NUMBER /* 238 */:
                                    y90Var2.P = (int) j8;
                                    break;
                                case n36.CAMERA_KIT_LENS_DOWNLOAD_FIELD_NUMBER /* 241 */:
                                    z2 = true;
                                    if (!y90Var2.E) {
                                        if (y90Var2.C == null || (ft0Var = y90Var2.D) == null) {
                                            throw new z11(ax3.a("Element ", i22, " must be in a Cues"), null, true, 1);
                                        }
                                        ft0Var.b(j8);
                                        y90Var2.E = true;
                                    }
                                    z = z2;
                                    break;
                                case n36.LENSSTUDIO_MATERIALNODE_ADD_FIELD_NUMBER /* 251 */:
                                    z2 = true;
                                    y90Var2.Q = true;
                                    z = z2;
                                    break;
                                case 16871:
                                    z2 = true;
                                    y90Var2.g(i22);
                                    y90Var2.u.g = (int) j8;
                                    z = z2;
                                    break;
                                case 16980:
                                    if (j8 != 3) {
                                        throw new z11("ContentCompAlgo " + j8 + " not supported", null, true, 1);
                                    }
                                    break;
                                case 17029:
                                    if (j8 < 1 || j8 > 2) {
                                        throw new z11("DocTypeReadVersion " + j8 + " not supported", null, true, 1);
                                    }
                                    break;
                                case 17143:
                                    if (j8 != 1) {
                                        throw new z11("EBMLReadVersion " + j8 + " not supported", null, true, 1);
                                    }
                                    break;
                                case 18401:
                                    if (j8 != 5) {
                                        throw new z11("ContentEncAlgo " + j8 + " not supported", null, true, 1);
                                    }
                                    break;
                                case 18408:
                                    if (j8 != 1) {
                                        throw new z11("AESSettingsCipherMode " + j8 + " not supported", null, true, 1);
                                    }
                                    break;
                                case 21420:
                                    y90Var2.x = j8 + y90Var2.q;
                                    break;
                                case 21432:
                                    int i25 = (int) j8;
                                    y90Var2.g(i22);
                                    if (i25 == 0) {
                                        i4 = 0;
                                        y90Var2.u.w = 0;
                                        i3 = i4;
                                        z = true;
                                        this.e = i3;
                                        return z;
                                    }
                                    z = true;
                                    if (i25 == 1) {
                                        y90Var2.u.w = 2;
                                    } else if (i25 == 3) {
                                        y90Var2.u.w = 1;
                                    } else if (i25 == 15) {
                                        y90Var2.u.w = 3;
                                    }
                                    break;
                                    break;
                                case 21680:
                                    y90Var2.g(i22);
                                    y90Var2.u.o = (int) j8;
                                    break;
                                case 21682:
                                    y90Var2.g(i22);
                                    y90Var2.u.q = (int) j8;
                                    break;
                                case 21690:
                                    y90Var2.g(i22);
                                    y90Var2.u.p = (int) j8;
                                    break;
                                case 21930:
                                    y90Var2.g(i22);
                                    y90Var2.u.U = j8 == 1;
                                    break;
                                case 21998:
                                    y90Var2.g(i22);
                                    y90Var2.u.f = (int) j8;
                                    break;
                                case 22186:
                                    y90Var2.g(i22);
                                    y90Var2.u.R = j8;
                                    break;
                                case 22203:
                                    y90Var2.g(i22);
                                    y90Var2.u.S = j8;
                                    break;
                                case 25188:
                                    y90Var2.g(i22);
                                    y90Var2.u.P = (int) j8;
                                    break;
                                case 30321:
                                    y90Var2.g(i22);
                                    int i26 = (int) j8;
                                    if (i26 == 0) {
                                        i4 = 0;
                                        y90Var2.u.r = 0;
                                        i3 = i4;
                                        z = true;
                                        this.e = i3;
                                        return z;
                                    }
                                    z = true;
                                    if (i26 == 1) {
                                        y90Var2.u.r = 1;
                                    } else if (i26 == 2) {
                                        y90Var2.u.r = 2;
                                    } else if (i26 == 3) {
                                        y90Var2.u.r = 3;
                                    }
                                    break;
                                    break;
                                case 2352003:
                                    y90Var2.g(i22);
                                    y90Var2.u.e = (int) j8;
                                    break;
                                case 2807729:
                                    y90Var2.r = j8;
                                    break;
                                default:
                                    switch (i22) {
                                        case 21945:
                                            y90Var2.g(i22);
                                            int i27 = (int) j8;
                                            z = true;
                                            if (i27 == 1) {
                                                y90Var2.u.A = 2;
                                            } else if (i27 == 2) {
                                                y90Var2.u.A = 1;
                                            }
                                            break;
                                        case 21946:
                                            y90Var2.g(i22);
                                            int i28 = (int) j8;
                                            my5 my5Var = ke0.f;
                                            if (i28 != 1) {
                                                if (i28 == 16) {
                                                    i20 = 6;
                                                } else if (i28 == 18) {
                                                    i20 = 7;
                                                } else if (i28 != 6 && i28 != 7) {
                                                    i20 = -1;
                                                }
                                            }
                                            if (i20 != -1) {
                                                y90Var2.u.z = i20;
                                            }
                                            break;
                                        case 21947:
                                            y90Var2.g(i22);
                                            sz szVar = y90Var2.u;
                                            szVar.x = true;
                                            int i29 = (int) j8;
                                            my5 my5Var2 = ke0.f;
                                            if (i29 == 1) {
                                                i5 = 1;
                                            } else if (i29 != 9) {
                                                i5 = (i29 == 4 || i29 == 5 || i29 == 6 || i29 == 7) ? 2 : -1;
                                            } else {
                                                i5 = 6;
                                            }
                                            if (i5 != -1) {
                                                szVar.y = i5;
                                            }
                                            break;
                                        case 21948:
                                            y90Var2.g(i22);
                                            y90Var2.u.B = (int) j8;
                                            break;
                                        case 21949:
                                            y90Var2.g(i22);
                                            y90Var2.u.C = (int) j8;
                                            break;
                                    }
                                    break;
                            }
                        } else if (j8 != 1) {
                            throw new z11("ContentEncodingScope " + j8 + " not supported", null, true, 1);
                        }
                        z = true;
                    } else {
                        z = true;
                        if (j8 != j) {
                            throw new z11("ContentEncodingOrder " + j8 + " not supported", null, true, 1);
                        }
                    }
                    i3 = 0;
                    this.e = i3;
                    return z;
                }
                if (i == 3) {
                    long j9 = this.g;
                    if (j9 > 2147483647L) {
                        throw new z11("String element size: " + this.g, null, true, 1);
                    }
                    dp dpVar4 = this.d;
                    int i30 = this.f;
                    int i31 = (int) j9;
                    if (i31 == 0) {
                        str = Utils.Str.EMPTY_STRING;
                    } else {
                        byte[] bArr = new byte[i31];
                        ((h23) fj5Var).i(bArr, 0, i31, false);
                        while (i31 > 0 && bArr[i31 - 1] == 0) {
                            i31--;
                        }
                        str = new String(bArr, 0, i31);
                    }
                    y90 y90Var3 = dpVar4.a;
                    y90Var3.getClass();
                    if (i30 != 134) {
                        if (i30 != 17026) {
                            if (i30 == 21358) {
                                y90Var3.g(i30);
                                y90Var3.u.a = str;
                            } else if (i30 == 2274716) {
                                y90Var3.g(i30);
                                y90Var3.u.W = str;
                            }
                        } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                            throw new z11(t74.a("DocType ", str, " not supported"), null, true, 1);
                        }
                        z3 = true;
                    } else {
                        z3 = true;
                        y90Var3.g(i30);
                        y90Var3.u.b = str;
                    }
                    this.e = 0;
                    return z3;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new z11(ue5.a(i, "Invalid element type "), null, true, 1);
                    }
                    long j10 = this.g;
                    if (j10 != 4 && j10 != 8) {
                        throw new z11("Invalid float size: " + this.g, null, true, 1);
                    }
                    dp dpVar5 = this.d;
                    int i32 = this.f;
                    int i33 = (int) j10;
                    ((h23) fj5Var).i(this.a, 0, i33, false);
                    long j11 = j;
                    for (int i34 = 0; i34 < i33; i34++) {
                        j11 = (j11 << 8) | ((long) (this.a[i34] & UByte.MAX_VALUE));
                    }
                    double dIntBitsToFloat = i33 == 4 ? Float.intBitsToFloat((int) j11) : Double.longBitsToDouble(j11);
                    y90 y90Var4 = dpVar5.a;
                    if (i32 == 181) {
                        y90Var4.g(i32);
                        y90Var4.u.Q = (int) dIntBitsToFloat;
                    } else if (i32 != 17545) {
                        switch (i32) {
                            case 21969:
                                y90Var4.g(i32);
                                y90Var4.u.D = (float) dIntBitsToFloat;
                                break;
                            case 21970:
                                y90Var4.g(i32);
                                y90Var4.u.E = (float) dIntBitsToFloat;
                                break;
                            case 21971:
                                y90Var4.g(i32);
                                y90Var4.u.F = (float) dIntBitsToFloat;
                                break;
                            case 21972:
                                y90Var4.g(i32);
                                y90Var4.u.G = (float) dIntBitsToFloat;
                                break;
                            case 21973:
                                y90Var4.g(i32);
                                y90Var4.u.H = (float) dIntBitsToFloat;
                                break;
                            case 21974:
                                y90Var4.g(i32);
                                y90Var4.u.I = (float) dIntBitsToFloat;
                                break;
                            case 21975:
                                y90Var4.g(i32);
                                y90Var4.u.J = (float) dIntBitsToFloat;
                                break;
                            case 21976:
                                y90Var4.g(i32);
                                y90Var4.u.K = (float) dIntBitsToFloat;
                                break;
                            case 21977:
                                y90Var4.g(i32);
                                y90Var4.u.L = (float) dIntBitsToFloat;
                                break;
                            case 21978:
                                y90Var4.g(i32);
                                y90Var4.u.M = (float) dIntBitsToFloat;
                                break;
                            default:
                                switch (i32) {
                                    case 30323:
                                        y90Var4.g(i32);
                                        y90Var4.u.s = (float) dIntBitsToFloat;
                                        break;
                                    case 30324:
                                        y90Var4.g(i32);
                                        y90Var4.u.t = (float) dIntBitsToFloat;
                                        break;
                                    case 30325:
                                        y90Var4.g(i32);
                                        y90Var4.u.u = (float) dIntBitsToFloat;
                                        break;
                                    default:
                                        y90Var4.getClass();
                                        break;
                                }
                                break;
                        }
                    } else {
                        y90Var4.s = (long) dIntBitsToFloat;
                    }
                    this.e = 0;
                    return true;
                }
                dp dpVar6 = this.d;
                int i35 = this.f;
                int i36 = (int) this.g;
                y90 y90Var5 = dpVar6.a;
                y90Var5.getClass();
                if (i35 == 161 || i35 == 163) {
                    if (y90Var5.G == 0) {
                        y90Var5.M = (int) y90Var5.b.a(fj5Var, false, true, 8);
                        y90Var5.N = y90Var5.b.c;
                        y90Var5.I = -9223372036854775807L;
                        y90Var5.G = 1;
                        y90Var5.g.h(0);
                    }
                    sz szVar2 = (sz) y90Var5.c.get(y90Var5.M);
                    if (szVar2 == null) {
                        ((h23) fj5Var).h(i36 - y90Var5.N);
                        y90Var5.G = 0;
                    } else {
                        szVar2.X.getClass();
                        if (y90Var5.G == 1) {
                            y90Var5.i(fj5Var, 3);
                            int i37 = (y90Var5.g.a[r8] & 6) >> 1;
                            if (i37 == 0) {
                                y90Var5.K = 1;
                                int[] iArr = y90Var5.L;
                                if (iArr == null) {
                                    iArr = new int[1];
                                } else if (iArr.length < 1) {
                                    iArr = new int[Math.max(iArr.length * 2, 1)];
                                }
                                y90Var5.L = iArr;
                                iArr[0] = (i36 - y90Var5.N) - 3;
                            } else {
                                y90Var5.i(fj5Var, 4);
                                int i38 = (y90Var5.g.a[3] & 255) + 1;
                                y90Var5.K = i38;
                                int[] iArr2 = y90Var5.L;
                                if (iArr2 == null) {
                                    iArr2 = new int[i38];
                                } else if (iArr2.length < i38) {
                                    iArr2 = new int[Math.max(iArr2.length * 2, i38)];
                                }
                                y90Var5.L = iArr2;
                                if (i37 == 2) {
                                    int i39 = (i36 - y90Var5.N) - 4;
                                    int i40 = y90Var5.K;
                                    Arrays.fill(iArr2, 0, i40, i39 / i40);
                                } else {
                                    if (i37 == 1) {
                                        int i41 = 0;
                                        int i42 = 0;
                                        int i43 = 4;
                                        while (true) {
                                            int i44 = y90Var5.K - 1;
                                            if (i41 < i44) {
                                                y90Var5.L[i41] = 0;
                                                while (true) {
                                                    i13 = i43 + 1;
                                                    y90Var5.i(fj5Var, i13);
                                                    int i45 = y90Var5.g.a[i43] & UByte.MAX_VALUE;
                                                    int[] iArr3 = y90Var5.L;
                                                    i14 = iArr3[i41] + i45;
                                                    iArr3[i41] = i14;
                                                    if (i45 != 255) {
                                                        break;
                                                    }
                                                    i43 = i13;
                                                }
                                                i42 += i14;
                                                i41++;
                                                i43 = i13;
                                            } else {
                                                y90Var5.L[i44] = ((i36 - y90Var5.N) - i43) - i42;
                                            }
                                        }
                                    } else {
                                        if (i37 != 3) {
                                            throw new z11(ue5.a(i37, "Unexpected lacing value: "), null, true, 1);
                                        }
                                        int i46 = 0;
                                        int i47 = 0;
                                        int i48 = 4;
                                        while (true) {
                                            int i49 = y90Var5.K - i16;
                                            if (i46 < i49) {
                                                y90Var5.L[i46] = i18;
                                                int i50 = i48 + 1;
                                                y90Var5.i(fj5Var, i50);
                                                if (y90Var5.g.a[i48] == 0) {
                                                    boolean z5 = i16;
                                                    throw new z11("No valid varint length mask found", null, z5, z5 ? 1 : 0);
                                                }
                                                int i51 = i18;
                                                while (true) {
                                                    if (i51 < i17) {
                                                        i11 = i17;
                                                        int i52 = i16 << (7 - i51);
                                                        i12 = i18;
                                                        if ((y90Var5.g.a[i48] & i52) != 0) {
                                                            int i53 = i50 + i51;
                                                            y90Var5.i(fj5Var, i53);
                                                            j2 = y90Var5.g.a[i48] & b2 & (~i52);
                                                            while (i50 < i53) {
                                                                j2 = (j2 << i11) | ((long) (y90Var5.g.a[i50] & UByte.MAX_VALUE));
                                                                i50++;
                                                            }
                                                            if (i46 > 0) {
                                                                j2 -= (1 << ((i51 * 7) + 6)) - 1;
                                                            }
                                                            i48 = i53;
                                                        } else {
                                                            i51++;
                                                            i17 = i11;
                                                            i18 = i12;
                                                            i16 = 1;
                                                            b2 = UByte.MAX_VALUE;
                                                        }
                                                    } else {
                                                        i11 = i17;
                                                        i12 = i18;
                                                        i48 = i50;
                                                        j2 = j;
                                                    }
                                                }
                                                if (j2 < -2147483648L || j2 > 2147483647L) {
                                                    throw new z11("EBML lacing sample size out of range.", null, true, 1);
                                                }
                                                int i54 = (int) j2;
                                                int[] iArr4 = y90Var5.L;
                                                if (i46 != 0) {
                                                    i54 += iArr4[i46 - 1];
                                                }
                                                iArr4[i46] = i54;
                                                i47 += i54;
                                                i46++;
                                                i35 = i35;
                                                i17 = i11;
                                                i18 = i12;
                                                i16 = 1;
                                                b2 = UByte.MAX_VALUE;
                                            } else {
                                                i9 = i35;
                                                i10 = i18;
                                                y90Var5.L[i49] = ((i36 - y90Var5.N) - i48) - i47;
                                            }
                                        }
                                    }
                                    byte[] bArr2 = y90Var5.g.a;
                                    y90Var5.H = y90Var5.f((bArr2[1] & UByte.MAX_VALUE) | (bArr2[i10] << 8)) + y90Var5.B;
                                    if (szVar2.d != 2) {
                                        i6 = i9;
                                        int i55 = (i6 == 163 || (y90Var5.g.a[2] & ByteCompanionObject.MIN_VALUE) != 128) ? i10 : 1;
                                        y90Var5.O = i55;
                                        y90Var5.G = 2;
                                        y90Var5.J = i10;
                                        i7 = n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER;
                                    } else {
                                        i6 = i9;
                                    }
                                    y90Var5.O = i55;
                                    y90Var5.G = 2;
                                    y90Var5.J = i10;
                                    i7 = n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER;
                                }
                            }
                            i9 = i35;
                            i10 = 0;
                            byte[] bArr3 = y90Var5.g.a;
                            y90Var5.H = y90Var5.f((bArr3[1] & UByte.MAX_VALUE) | (bArr3[i10] << 8)) + y90Var5.B;
                            if (szVar2.d != 2) {
                                i6 = i9;
                                if (i6 == 163) {
                                }
                                y90Var5.O = i55;
                                y90Var5.G = 2;
                                y90Var5.J = i10;
                                i7 = n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER;
                            } else {
                                i6 = i9;
                            }
                            y90Var5.O = i55;
                            y90Var5.G = 2;
                            y90Var5.J = i10;
                            i7 = n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER;
                        } else {
                            i6 = i35;
                            i7 = 163;
                        }
                        if (i6 == i7) {
                            while (true) {
                                int i56 = y90Var5.J;
                                if (i56 < y90Var5.K) {
                                    y90Var5.h(szVar2, y90Var5.H + ((long) ((y90Var5.J * szVar2.e) / 1000)), y90Var5.O, y90Var5.b(fj5Var, szVar2, y90Var5.L[i56]), 0);
                                    y90Var5.J++;
                                } else {
                                    i8 = 0;
                                    y90Var5.G = 0;
                                    z4 = true;
                                }
                            }
                        } else {
                            while (true) {
                                int i57 = y90Var5.J;
                                if (i57 < y90Var5.K) {
                                    int[] iArr5 = y90Var5.L;
                                    iArr5[i57] = y90Var5.b(fj5Var, szVar2, iArr5[i57]);
                                    y90Var5.J++;
                                } else {
                                    z4 = true;
                                    i8 = 0;
                                }
                            }
                        }
                    }
                    this.e = i8;
                    return z4;
                }
                if (i35 != 165) {
                    if (i35 == 16877) {
                        y90Var5.g(i35);
                        sz szVar3 = y90Var5.u;
                        int i58 = szVar3.g;
                        if (i58 == 1685485123 || i58 == 1685480259) {
                            byte[] bArr4 = new byte[i36];
                            szVar3.N = bArr4;
                            ((h23) fj5Var).i(bArr4, 0, i36, false);
                        } else {
                            ((h23) fj5Var).h(i36);
                        }
                    } else if (i35 == 16981) {
                        y90Var5.g(i35);
                        byte[] bArr5 = new byte[i36];
                        y90Var5.u.i = bArr5;
                        ((h23) fj5Var).i(bArr5, 0, i36, false);
                    } else if (i35 == 18402) {
                        byte[] bArr6 = new byte[i36];
                        ((h23) fj5Var).i(bArr6, 0, i36, false);
                        y90Var5.g(i35);
                        y90Var5.u.j = new z23(bArr6);
                    } else if (i35 == 21419) {
                        Arrays.fill(y90Var5.i.a, (byte) 0);
                        ((h23) fj5Var).i(y90Var5.i.a, 4 - i36, i36, false);
                        y90Var5.i.l(0);
                        y90Var5.w = (int) y90Var5.i.q();
                    } else if (i35 == 25506) {
                        y90Var5.g(i35);
                        byte[] bArr7 = new byte[i36];
                        y90Var5.u.k = bArr7;
                        ((h23) fj5Var).i(bArr7, 0, i36, false);
                    } else {
                        if (i35 != 30322) {
                            throw new z11(ue5.a(i35, "Unexpected id: "), null, true, 1);
                        }
                        y90Var5.g(i35);
                        byte[] bArr8 = new byte[i36];
                        y90Var5.u.v = bArr8;
                        ((h23) fj5Var).i(bArr8, 0, i36, false);
                    }
                } else if (y90Var5.G == 2) {
                    sz szVar4 = (sz) y90Var5.c.get(y90Var5.M);
                    if (y90Var5.P == 4 && "V_VP9".equals(szVar4.b)) {
                        y90Var5.n.h(i36);
                        ((h23) fj5Var).i(y90Var5.n.a, 0, i36, false);
                    } else {
                        ((h23) fj5Var).h(i36);
                    }
                }
                z4 = true;
                i8 = 0;
                this.e = i8;
                return z4;
            }
            ((h23) fj5Var).h((int) this.g);
            this.e = 0;
        }
    }
}
