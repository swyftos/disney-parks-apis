package com.snap.camerakit.internal;

import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class gp2 {
    public static final byte[] a = up3.w("OpusHead");

    public static int a(t70 t70Var) {
        int iP = t70Var.p();
        int i = iP & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER;
        while ((iP & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) == 128) {
            iP = t70Var.p();
            i = (i << 7) | (iP & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER);
        }
        return i;
    }

    public static Pair b(int i, t70 t70Var) {
        t70Var.l(i + 12);
        t70Var.l(t70Var.b + 1);
        a(t70Var);
        t70Var.l(t70Var.b + 2);
        int iP = t70Var.p();
        if ((iP & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            t70Var.l(t70Var.b + 2);
        }
        if ((iP & 64) != 0) {
            t70Var.l(t70Var.b + t70Var.u());
        }
        if ((iP & 32) != 0) {
            t70Var.l(t70Var.b + 2);
        }
        t70Var.l(t70Var.b + 1);
        a(t70Var);
        String strB = el2.b(t70Var.p());
        if ("audio/mpeg".equals(strB) || "audio/vnd.dts".equals(strB) || "audio/vnd.dts.hd".equals(strB)) {
            return Pair.create(strB, null);
        }
        t70Var.l(t70Var.b + 12);
        t70Var.l(t70Var.b + 1);
        int iA = a(t70Var);
        byte[] bArr = new byte[iA];
        t70Var.d(bArr, 0, iA);
        return Pair.create(strB, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair c(t70 t70Var, int i, int i2) throws z11 {
        int i3 = t70Var.b;
        while (true) {
            t82 t82Var = null;
            Pair pairCreate = null;
            bArr = null;
            byte[] bArr = null;
            if (i3 - i >= i2) {
                return null;
            }
            t70Var.l(i3);
            int iA = t70Var.a();
            d36.b("childAtomSize must be positive", iA > 0);
            if (t70Var.a() == 1936289382) {
                int i4 = i3 + 8;
                String strB = null;
                Integer numValueOf = null;
                int i5 = 0;
                int i6 = -1;
                while (i4 - i3 < iA) {
                    t70Var.l(i4);
                    int iA2 = t70Var.a();
                    int iA3 = t70Var.a();
                    if (iA3 == 1718775137) {
                        numValueOf = Integer.valueOf(t70Var.a());
                    } else if (iA3 == 1935894637) {
                        t70Var.l(t70Var.b + 4);
                        strB = t70Var.b(4, ox0.b);
                    } else if (iA3 == 1935894633) {
                        i6 = i4;
                        i5 = iA2;
                    }
                    i4 += iA2;
                }
                if ("cenc".equals(strB) || "cbc1".equals(strB) || "cens".equals(strB) || "cbcs".equals(strB)) {
                    d36.b("frma atom is mandatory", numValueOf != null);
                    d36.b("schi atom is mandatory", i6 != -1);
                    int i7 = i6 + 8;
                    while (i7 - i6 < i5) {
                        t70Var.l(i7);
                        int iA4 = t70Var.a();
                        if (t70Var.a() == 1952804451) {
                            int iA5 = (t70Var.a() >> 24) & 255;
                            t70Var.l(t70Var.b + 1);
                            if (iA5 == 0) {
                                t70Var.l(t70Var.b + 1);
                            } else {
                                t70Var.p();
                            }
                            Object[] objArr = t70Var.p() == 1;
                            int iP = t70Var.p();
                            t70Var.d(new byte[16], 0, 16);
                            if (objArr != false && iP == 0) {
                                int iP2 = t70Var.p();
                                byte[] bArr2 = new byte[iP2];
                                t70Var.d(bArr2, 0, iP2);
                                bArr = bArr2;
                            }
                            t82Var = new t82(strB, iP, bArr);
                            break;
                        }
                        i7 += iA4;
                    }
                    d36.b("tenc atom is mandatory", t82Var != null);
                    int i8 = up3.a;
                    pairCreate = Pair.create(numValueOf, t82Var);
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i3 += iA;
        }
    }

    /* JADX WARN: Code duplicated, block: B:216:0x0344  */
    /* JADX WARN: Code duplicated, block: B:218:0x034f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0351  */
    /* JADX WARN: Code duplicated, block: B:222:0x0360  */
    /* JADX WARN: Code duplicated, block: B:224:0x037f  */
    /* JADX WARN: Code duplicated, block: B:226:0x0384  */
    /* JADX WARN: Code duplicated, block: B:230:0x038e A[PHI: r6
  0x038e: PHI (r6v28 int) = (r6v27 int), (r6v72 int) binds: [B:225:0x0382, B:229:0x038b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:233:0x039f  */
    /* JADX WARN: Code duplicated, block: B:235:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:238:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:240:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:242:0x0427  */
    /* JADX WARN: Code duplicated, block: B:254:0x0458  */
    /* JADX WARN: Code duplicated, block: B:256:0x0476  */
    /* JADX WARN: Code duplicated, block: B:258:0x047d  */
    /* JADX WARN: Code duplicated, block: B:260:0x0497  */
    /* JADX WARN: Code duplicated, block: B:261:0x049b  */
    /* JADX WARN: Code duplicated, block: B:263:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:265:0x04c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:266:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:269:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:271:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:272:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:274:0x0500  */
    /* JADX WARN: Code duplicated, block: B:276:0x051a  */
    /* JADX WARN: Code duplicated, block: B:278:0x051f  */
    /* JADX WARN: Code duplicated, block: B:279:0x054e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0553  */
    /* JADX WARN: Code duplicated, block: B:283:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:285:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:287:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:289:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:293:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:295:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:296:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:300:0x05cd A[LOOP:2: B:291:0x05b0->B:300:0x05cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:303:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:305:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:307:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:309:0x0600  */
    /* JADX WARN: Code duplicated, block: B:310:0x0601 A[PHI: r9 r20 r26 r27
  0x0601: PHI (r9v57 java.lang.String) = (r9v53 java.lang.String), (r9v54 java.lang.String), (r9v53 java.lang.String), (r9v53 java.lang.String) binds: [B:302:0x05d2, B:309:0x0600, B:280:0x0551, B:237:0x03e9] A[DONT_GENERATE, DONT_INLINE]
  0x0601: PHI (r20v5 java.util.List) = (r20v4 java.util.List), (r20v4 java.util.List), (r20v6 java.util.List), (r20v7 java.util.List) binds: [B:302:0x05d2, B:309:0x0600, B:280:0x0551, B:237:0x03e9] A[DONT_GENERATE, DONT_INLINE]
  0x0601: PHI (r26v6 int) = (r26v5 int), (r26v5 int), (r26v7 int), (r26v12 int) binds: [B:302:0x05d2, B:309:0x0600, B:280:0x0551, B:237:0x03e9] A[DONT_GENERATE, DONT_INLINE]
  0x0601: PHI (r27v6 int) = (r27v5 int), (r27v5 int), (r27v7 int), (r27v8 int) binds: [B:302:0x05d2, B:309:0x0600, B:280:0x0551, B:237:0x03e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:520:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:530:0x05d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:531:0x05a2 A[EDGE_INSN: B:531:0x05a2->B:284:0x05a2 BREAK  A[LOOP:2: B:291:0x05b0->B:300:0x05cd], SYNTHETIC] */
    public static yu1 d(t70 t70Var, int i, int i2, String str, boolean z) throws z11 {
        int i3;
        int i4;
        int i5;
        int i6;
        String str2;
        int i7;
        int i8;
        yu1 yu1Var;
        int i9;
        List list;
        int i10;
        String str3;
        String str4;
        int iU;
        int iU2;
        int iA;
        int iIntValue;
        String str5;
        int i11;
        List listH;
        String str6;
        int i12;
        List list2;
        int iA2;
        boolean z2;
        int iA3;
        int i13;
        int i14;
        int i15;
        List list3;
        boolean z3;
        int i16;
        boolean z4;
        int iA4;
        boolean z5;
        String str7;
        byte[] bArr;
        List listH2;
        int i17;
        int iP;
        int i18;
        String str8;
        int iP2;
        int i19;
        String str9;
        if5 if5VarH;
        t70Var.l(12);
        int iA5 = t70Var.a();
        yu1 yu1Var2 = new yu1(iA5);
        int i20 = 0;
        while (i20 < iA5) {
            int i21 = t70Var.b;
            int iA6 = t70Var.a();
            String str10 = "childAtomSize must be positive";
            d36.b("childAtomSize must be positive", iA6 > 0);
            int iA7 = t70Var.a();
            int i22 = 4;
            int i23 = 3;
            int i24 = 6;
            int i25 = 16;
            if (iA7 == 1635148593 || iA7 == 1635148595 || iA7 == 1701733238 || iA7 == 1831958048 || iA7 == 1836070006 || iA7 == 1752589105 || iA7 == 1751479857 || iA7 == 1932670515 || iA7 == 1211250227 || iA7 == 1987063864 || iA7 == 1987063865 || iA7 == 1635135537 || iA7 == 1685479798 || iA7 == 1685479729 || iA7 == 1685481573 || iA7 == 1685481521) {
                i3 = iA5;
                i4 = i20;
                t70Var.l(i21 + 16);
                t70Var.l(t70Var.b + 16);
                int iU3 = t70Var.u();
                int iU4 = t70Var.u();
                t70Var.l(t70Var.b + 50);
                int i26 = t70Var.b;
                if (iA7 == 1701733238) {
                    Pair pairC = c(t70Var, i5, i6);
                    if (pairC != null) {
                        i5 = i21;
                        i6 = iA6;
                        iA7 = ((Integer) pairC.first).intValue();
                        yu1Var2.a[i4] = (t82) pairC.second;
                    }
                    i5 = i21;
                    i6 = iA6;
                    t70Var.l(i26);
                }
                if (iA7 == 1831958048) {
                    i5 = i21;
                    i6 = iA6;
                    str2 = "video/mpeg";
                } else {
                    str2 = iA7 == 1211250227 ? "video/3gpp" : null;
                }
                i7 = i5;
                String str11 = str2;
                float fS = 1.0f;
                int i27 = -1;
                List listH3 = null;
                String str12 = null;
                byte[] bArrCopyOfRange = null;
                int i28 = -1;
                boolean z6 = false;
                ByteBuffer byteBuffer = null;
                int i29 = -1;
                int i30 = -1;
                while (true) {
                    if (i26 - i7 >= i6) {
                        i28 = i28;
                        break;
                    }
                    t70Var.l(i26);
                    int i31 = t70Var.b;
                    int i32 = i26;
                    int iA8 = t70Var.a();
                    i28 = i28;
                    if (iA8 == 0 && t70Var.b - i7 == i6) {
                        break;
                    }
                    d36.b(str10, iA8 > 0);
                    int iA9 = t70Var.a();
                    int i33 = i6;
                    if (iA9 == 1635148611) {
                        d36.b(null, str11 == null);
                        t70Var.l(i31 + 8);
                        x03 x03VarA = x03.a(t70Var);
                        listH3 = x03VarA.a;
                        yu1Var2.c = x03VarA.b;
                        if (!z6) {
                            fS = x03VarA.c;
                        }
                        str3 = x03VarA.d;
                        str4 = "video/avc";
                    } else {
                        if (iA9 == 1752589123) {
                            d36.b(null, str11 == null);
                            t70Var.l(i31 + 8);
                            xu0 xu0VarA = xu0.a(t70Var);
                            listH3 = xu0VarA.a;
                            yu1Var2.c = xu0VarA.b;
                            if (!z6) {
                                fS = xu0VarA.c;
                            }
                            str3 = xu0VarA.d;
                            str4 = "video/hevc";
                        } else {
                            if (iA9 == 1685480259 || iA9 == 1685485123) {
                                i9 = i27;
                                yu1Var2 = yu1Var2;
                                fS = fS;
                                list = listH3;
                                iA7 = iA7;
                                str10 = str10;
                                bArrCopyOfRange = bArrCopyOfRange;
                                i23 = i23;
                                i24 = i24;
                                i25 = i25;
                                vg1 vg1VarA = vg1.a(t70Var);
                                if (vg1VarA != null) {
                                    str12 = vg1VarA.a;
                                    str11 = "video/dolby-vision";
                                }
                            } else if (iA9 == 1987076931) {
                                d36.b(null, str11 == null);
                                str11 = iA7 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                            } else if (iA9 == 1635135811) {
                                d36.b(null, str11 == null);
                                str11 = "video/av01";
                            } else if (iA9 == 1668050025) {
                                ByteBuffer byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                byteBufferOrder.position(21);
                                byteBufferOrder.putShort(t70Var.o());
                                byteBufferOrder.putShort(t70Var.o());
                                byteBuffer = byteBufferOrder;
                            } else {
                                if (iA9 == 1835295606) {
                                    ByteBuffer byteBufferOrder2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                    short sO = t70Var.o();
                                    short sO2 = t70Var.o();
                                    iA7 = iA7;
                                    short sO3 = t70Var.o();
                                    str10 = str10;
                                    short sO4 = t70Var.o();
                                    yu1Var2 = yu1Var2;
                                    short sO5 = t70Var.o();
                                    list = listH3;
                                    short sO6 = t70Var.o();
                                    i9 = i27;
                                    short sO7 = t70Var.o();
                                    bArrCopyOfRange = bArrCopyOfRange;
                                    short sO8 = t70Var.o();
                                    long jQ = t70Var.q();
                                    long jQ2 = t70Var.q();
                                    fS = fS;
                                    byteBufferOrder2.position(1);
                                    byteBufferOrder2.putShort(sO5);
                                    byteBufferOrder2.putShort(sO6);
                                    byteBufferOrder2.putShort(sO);
                                    byteBufferOrder2.putShort(sO2);
                                    byteBufferOrder2.putShort(sO3);
                                    byteBufferOrder2.putShort(sO4);
                                    byteBufferOrder2.putShort(sO7);
                                    byteBufferOrder2.putShort(sO8);
                                    byteBufferOrder2.putShort((short) (jQ / 10000));
                                    byteBufferOrder2.putShort((short) (jQ2 / 10000));
                                    byteBuffer = byteBufferOrder2;
                                } else {
                                    i9 = i27;
                                    yu1Var2 = yu1Var2;
                                    fS = fS;
                                    list = listH3;
                                    iA7 = iA7;
                                    str10 = str10;
                                    bArrCopyOfRange = bArrCopyOfRange;
                                    if (iA9 == 1681012275) {
                                        d36.b(null, str11 == null);
                                        str11 = "video/3gpp";
                                    } else {
                                        if (iA9 == 1702061171) {
                                            d36.b(null, str11 == null);
                                            Pair pairB = b(i31, t70Var);
                                            String str13 = (String) pairB.first;
                                            byte[] bArr2 = (byte[]) pairB.second;
                                            if (bArr2 != null) {
                                                listH3 = u43.h(bArr2);
                                                str11 = str13;
                                            } else {
                                                str11 = str13;
                                            }
                                            i27 = i9;
                                        } else if (iA9 == 1885434736) {
                                            t70Var.l(i31 + 8);
                                            fS = t70Var.s() / t70Var.s();
                                            i23 = i23;
                                            i24 = i24;
                                            i25 = i25;
                                            i28 = i28;
                                            listH3 = list;
                                            i27 = i9;
                                            z6 = true;
                                        } else if (iA9 == 1937126244) {
                                            int i34 = i31 + 8;
                                            while (true) {
                                                if (i34 - i31 < iA8) {
                                                    t70Var.l(i34);
                                                    int iA10 = t70Var.a();
                                                    if (t70Var.a() == 1886547818) {
                                                        bArrCopyOfRange = Arrays.copyOfRange(t70Var.a, i34, iA10 + i34);
                                                    } else {
                                                        i34 += iA10;
                                                    }
                                                } else {
                                                    i23 = i23;
                                                    i24 = i24;
                                                    i25 = i25;
                                                    i28 = i28;
                                                    listH3 = list;
                                                    i27 = i9;
                                                    bArrCopyOfRange = null;
                                                }
                                            }
                                        } else {
                                            if (iA9 == 1936995172) {
                                                int iP3 = t70Var.p();
                                                t70Var.l(t70Var.b + 3);
                                                if (iP3 == 0) {
                                                    int iP4 = t70Var.p();
                                                    if (iP4 == 0) {
                                                        i23 = i23;
                                                        i24 = i24;
                                                        i25 = i25;
                                                        i28 = i28;
                                                        listH3 = list;
                                                        i27 = 0;
                                                    } else if (iP4 != 1) {
                                                        i23 = i23;
                                                        if (iP4 == 2) {
                                                            i24 = i24;
                                                            i25 = i25;
                                                            i28 = i28;
                                                            listH3 = list;
                                                            i27 = 2;
                                                        } else if (iP4 == i23) {
                                                            i27 = i23;
                                                            i24 = i24;
                                                            i25 = i25;
                                                            i28 = i28;
                                                            listH3 = list;
                                                        }
                                                    } else {
                                                        i23 = i23;
                                                        i24 = i24;
                                                        i25 = i25;
                                                        i28 = i28;
                                                        listH3 = list;
                                                        i27 = 1;
                                                    }
                                                } else {
                                                    i23 = i23;
                                                }
                                            } else {
                                                i23 = i23;
                                                if (iA9 == 1668246642) {
                                                    int iA11 = t70Var.a();
                                                    if (iA11 == 1852009592 || iA11 == 1852009571) {
                                                        int iU5 = t70Var.u();
                                                        int iU6 = t70Var.u();
                                                        t70Var.l(t70Var.b + 2);
                                                        boolean z7 = iA8 == 19 && (t70Var.p() & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0;
                                                        my5 my5Var = ke0.f;
                                                        int i35 = 7;
                                                        if (iU5 == 1) {
                                                            i10 = 1;
                                                        } else if (iU5 != 9) {
                                                            i10 = (iU5 == 4 || iU5 == 5 || iU5 == i24 || iU5 == 7) ? 2 : -1;
                                                        } else {
                                                            i10 = 6;
                                                        }
                                                        int i36 = z7 ? 1 : 2;
                                                        i25 = i25;
                                                        if (iU6 != 1) {
                                                            if (iU6 == i25) {
                                                                i24 = 6;
                                                                i35 = 6;
                                                            } else if (iU6 != 18) {
                                                                i24 = 6;
                                                                if (iU6 != 6 && iU6 != 7) {
                                                                    i35 = -1;
                                                                }
                                                            } else {
                                                                i24 = 6;
                                                            }
                                                            i28 = i10;
                                                            i30 = i35;
                                                            i29 = i36;
                                                        } else {
                                                            i24 = 6;
                                                        }
                                                        i35 = i23;
                                                        i28 = i10;
                                                        i30 = i35;
                                                        i29 = i36;
                                                    } else {
                                                        LogInstrumentation.w("AtomParsers", "Unsupported color type: " + y01.a(iA11));
                                                    }
                                                    listH3 = list;
                                                    i27 = i9;
                                                }
                                            }
                                            i24 = i24;
                                            i25 = i25;
                                        }
                                        listH3 = list;
                                        i27 = i9;
                                    }
                                }
                                listH3 = list;
                                i27 = i9;
                            }
                            i28 = i28;
                            listH3 = list;
                            i27 = i9;
                        }
                        i26 = i32 + iA8;
                        i25 = i25;
                        i23 = i23;
                        i24 = i24;
                        i6 = i33;
                        iA7 = iA7;
                        str10 = str10;
                        yu1Var2 = yu1Var2;
                        bArrCopyOfRange = bArrCopyOfRange;
                        fS = fS;
                    }
                    yu1Var2 = yu1Var2;
                    fS = fS;
                    iA7 = iA7;
                    str10 = str10;
                    str11 = str4;
                    bArrCopyOfRange = bArrCopyOfRange;
                    i23 = i23;
                    i24 = i24;
                    i28 = i28;
                    str12 = str3;
                    i25 = i25;
                    i26 = i32 + iA8;
                    i25 = i25;
                    i23 = i23;
                    i24 = i24;
                    i6 = i33;
                    iA7 = iA7;
                    str10 = str10;
                    yu1Var2 = yu1Var2;
                    bArrCopyOfRange = bArrCopyOfRange;
                    fS = fS;
                }
                int i37 = i27;
                yu1 yu1Var3 = yu1Var2;
                float f = fS;
                i8 = i6;
                List list4 = listH3;
                byte[] bArr3 = bArrCopyOfRange;
                if (str11 == null) {
                    yu1Var = yu1Var3;
                } else {
                    s54 s54Var = new s54();
                    s54Var.a = Integer.toString(i);
                    s54Var.k = str11;
                    s54Var.h = str12;
                    s54Var.p = iU3;
                    s54Var.q = iU4;
                    s54Var.t = f;
                    s54Var.s = i2;
                    s54Var.u = bArr3;
                    s54Var.v = i37;
                    s54Var.m = list4;
                    s54Var.n = null;
                    int i38 = i28;
                    int i39 = i29;
                    int i40 = i30;
                    if (i38 != -1 || i39 != -1 || i40 != -1 || byteBuffer != null) {
                        s54Var.w = new ke0(i38, i39, i40, byteBuffer != null ? byteBuffer.array() : null);
                    }
                    th4 th4Var = new th4(s54Var);
                    yu1Var = yu1Var3;
                    yu1Var.b = th4Var;
                }
            } else {
                if (iA7 == 1836069985 || iA7 == 1701733217 || iA7 == 1633889587 || iA7 == 1700998451 || iA7 == 1633889588 || iA7 == 1835823201 || iA7 == 1685353315 || iA7 == 1685353317 || iA7 == 1685353320 || iA7 == 1685353324 || iA7 == 1685353336 || iA7 == 1935764850 || iA7 == 1935767394 || iA7 == 1819304813 || iA7 == 1936684916 || iA7 == 1953984371 || iA7 == 778924082 || iA7 == 778924083 || iA7 == 1835557169 || iA7 == 1835560241 || iA7 == 1634492771 || iA7 == 1634492791 || iA7 == 1970037111 || iA7 == 1332770163 || iA7 == 1716281667) {
                    t70Var.l(i21 + 16);
                    if (z) {
                        iU = t70Var.u();
                        t70Var.l(t70Var.b + 6);
                    } else {
                        t70Var.l(t70Var.b + 8);
                        iU = 0;
                    }
                    if (iU == 0 || iU == 1) {
                        iU2 = t70Var.u();
                        t70Var.l(t70Var.b + 6);
                        byte[] bArr4 = t70Var.a;
                        int i41 = t70Var.b;
                        int i42 = i41 + 1;
                        t70Var.b = i42;
                        int i43 = (bArr4[i41] & UByte.MAX_VALUE) << 8;
                        t70Var.b = i41 + 2;
                        int i44 = (bArr4[i42] & UByte.MAX_VALUE) | i43;
                        t70Var.b = i41 + 4;
                        t70Var.l(i41);
                        iA = t70Var.a();
                        if (iU == 1) {
                            t70Var.l(t70Var.b + 16);
                        }
                        iIntValue = i44;
                    } else if (iU == 2) {
                        t70Var.l(t70Var.b + 16);
                        iIntValue = (int) Math.round(Double.longBitsToDouble(t70Var.m()));
                        iU2 = t70Var.s();
                        t70Var.l(t70Var.b + 20);
                        iA = 0;
                    }
                    int i45 = t70Var.b;
                    if (iA7 == 1701733217) {
                        Pair pairC2 = c(t70Var, i21, iA6);
                        if (pairC2 != null) {
                            iA7 = ((Integer) pairC2.first).intValue();
                            yu1Var2.a[i20] = (t82) pairC2.second;
                        }
                        t70Var.l(i45);
                    }
                    if (iA7 == 1633889587) {
                        str5 = "audio/ac3";
                    } else if (iA7 == 1700998451) {
                        str5 = "audio/eac3";
                    } else if (iA7 == 1633889588) {
                        str5 = "audio/ac4";
                    } else if (iA7 == 1685353315) {
                        str5 = "audio/vnd.dts";
                    } else if (iA7 == 1685353320 || iA7 == 1685353324) {
                        str5 = "audio/vnd.dts.hd";
                    } else if (iA7 == 1685353317) {
                        str5 = "audio/vnd.dts.hd;profile=lbr";
                    } else if (iA7 == 1685353336) {
                        str5 = "audio/vnd.dts.uhd;profile=p2";
                    } else if (iA7 == 1935764850) {
                        str5 = "audio/3gpp";
                    } else if (iA7 == 1935767394) {
                        str5 = "audio/amr-wb";
                    } else {
                        if (iA7 == 1819304813 || iA7 == 1936684916) {
                            str5 = "audio/raw";
                            i11 = 2;
                        } else if (iA7 == 1953984371) {
                            str5 = "audio/raw";
                            i11 = 268435456;
                        } else if (iA7 == 778924082 || iA7 == 778924083) {
                            str5 = "audio/mpeg";
                        } else if (iA7 == 1835557169) {
                            str5 = "audio/mha1";
                        } else if (iA7 == 1835560241) {
                            str5 = "audio/mhm1";
                        } else if (iA7 == 1634492771) {
                            str5 = "audio/alac";
                        } else if (iA7 == 1634492791) {
                            str5 = "audio/g711-alaw";
                        } else if (iA7 == 1970037111) {
                            str5 = "audio/g711-mlaw";
                        } else if (iA7 == 1332770163) {
                            str5 = "audio/opus";
                        } else if (iA7 == 1716281667) {
                            str5 = "audio/flac";
                        } else {
                            str5 = iA7 == 1835823201 ? "audio/true-hd" : null;
                        }
                        i3 = iA5;
                        listH = null;
                        str6 = null;
                        while (i45 - i21 < iA6) {
                            t70Var.l(i45);
                            iA2 = t70Var.a();
                            int i46 = i20;
                            if (iA2 > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            d36.b("childAtomSize must be positive", z2);
                            iA3 = t70Var.a();
                            int i47 = i21;
                            if (iA3 == 1835557187) {
                                int i48 = iA2 - 13;
                                byte[] bArr5 = new byte[i48];
                                t70Var.l(i45 + 13);
                                t70Var.d(bArr5, 0, i48);
                                listH = u43.h(bArr5);
                                i14 = iA6;
                                i15 = i11;
                            } else {
                                i13 = 1702061171;
                                if (iA3 == 1702061171) {
                                    i14 = iA6;
                                    i15 = i11;
                                    list3 = listH;
                                    z3 = false;
                                    if (iA3 != i13) {
                                        i16 = t70Var.b;
                                        if (i16 >= i45) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        d36.b(null, z4);
                                        while (true) {
                                            if (i16 - i45 >= iA2) {
                                                i16 = -1;
                                                break;
                                            }
                                            t70Var.l(i16);
                                            iA4 = t70Var.a();
                                            if (iA4 > 0) {
                                                z5 = true;
                                            } else {
                                                z5 = z3;
                                            }
                                            d36.b("childAtomSize must be positive", z5);
                                            if (t70Var.a() == 1702061171) {
                                                break;
                                            }
                                            i16 += iA4;
                                            z3 = false;
                                        }
                                    } else {
                                        i16 = i45;
                                    }
                                    if (i16 != -1) {
                                        Pair pairB2 = b(i16, t70Var);
                                        str7 = (String) pairB2.first;
                                        bArr = (byte[]) pairB2.second;
                                        if (bArr != null) {
                                            if ("audio/mp4a-latm".equals(str7)) {
                                                zu1 zu1VarA = l52.a(bArr);
                                                iIntValue = zu1VarA.a;
                                                int i49 = zu1VarA.b;
                                                str6 = zu1VarA.c;
                                                iU2 = i49;
                                            }
                                            listH = u43.h(bArr);
                                            str5 = str7;
                                        } else {
                                            str5 = str7;
                                            listH = list3;
                                        }
                                    } else {
                                        listH = list3;
                                    }
                                } else if (z || iA3 != 2002876005) {
                                    if (iA3 == 1684103987) {
                                        t70Var.l(i45 + 8);
                                        String string = Integer.toString(i);
                                        int i50 = px2.b[(t70Var.p() & n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER) >> 6];
                                        iP2 = t70Var.p();
                                        i19 = px2.c[(iP2 & 56) >> 3];
                                        if ((iP2 & 4) != 0) {
                                            i19++;
                                        }
                                        i14 = iA6;
                                        list3 = listH;
                                        s54 s54Var2 = new s54();
                                        s54Var2.a = string;
                                        s54Var2.k = "audio/ac3";
                                        s54Var2.x = i19;
                                        s54Var2.y = i50;
                                        s54Var2.n = null;
                                        s54Var2.c = str;
                                        yu1Var2.b = new th4(s54Var2);
                                        i15 = i11;
                                    } else {
                                        i14 = iA6;
                                        list3 = listH;
                                        if (iA3 == 1684366131) {
                                            t70Var.l(i45 + 8);
                                            String string2 = Integer.toString(i);
                                            t70Var.l(t70Var.b + 2);
                                            int i51 = px2.b[(t70Var.p() & n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER) >> 6];
                                            iP = t70Var.p();
                                            i18 = px2.c[(iP & 14) >> 1];
                                            if ((iP & 1) != 0) {
                                                i18++;
                                            }
                                            if (((t70Var.p() & 30) >> 1) > 0 && (t70Var.p() & 2) != 0) {
                                                i18 += 2;
                                            }
                                            if (t70Var.c - t70Var.b > 0 || (t70Var.p() & 1) == 0) {
                                                str8 = "audio/eac3";
                                            } else {
                                                str8 = "audio/eac3-joc";
                                            }
                                            i15 = i11;
                                            s54 s54Var3 = new s54();
                                            s54Var3.a = string2;
                                            s54Var3.k = str8;
                                            s54Var3.x = i18;
                                            s54Var3.y = i51;
                                            s54Var3.n = null;
                                            s54Var3.c = str;
                                            yu1Var2.b = new th4(s54Var3);
                                        } else {
                                            i15 = i11;
                                            if (iA3 == 1684103988) {
                                                t70Var.l(i45 + 8);
                                                String string3 = Integer.toString(i);
                                                t70Var.l(t70Var.b + 1);
                                                if (((t70Var.p() & 32) >> 5) == 1) {
                                                    i17 = 48000;
                                                } else {
                                                    i17 = 44100;
                                                }
                                                s54 s54Var4 = new s54();
                                                s54Var4.a = string3;
                                                s54Var4.k = "audio/ac4";
                                                s54Var4.x = 2;
                                                s54Var4.y = i17;
                                                s54Var4.n = null;
                                                s54Var4.c = str;
                                                yu1Var2.b = new th4(s54Var4);
                                            } else if (iA3 == 1684892784) {
                                                if (iA > 0) {
                                                    throw new z11(ue5.a(iA, "Invalid sample rate for Dolby TrueHD MLP stream: "), null, true, 1);
                                                }
                                                iIntValue = iA;
                                                listH = list3;
                                                iU2 = 2;
                                            } else if (iA3 == 1684305011) {
                                                s54 s54Var5 = new s54();
                                                s54Var5.a = Integer.toString(i);
                                                s54Var5.k = str5;
                                                s54Var5.x = iU2;
                                                s54Var5.y = iIntValue;
                                                s54Var5.n = null;
                                                s54Var5.c = str;
                                                yu1Var2.b = new th4(s54Var5);
                                            } else {
                                                if (iA3 == 1682927731) {
                                                    int i52 = iA2 - 8;
                                                    byte[] bArr6 = a;
                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr6, bArr6.length + i52);
                                                    t70Var.l(i45 + 8);
                                                    t70Var.d(bArrCopyOf, bArr6.length, i52);
                                                    listH2 = xf2.a(bArrCopyOf);
                                                } else if (iA3 == 1684425825) {
                                                    byte[] bArr7 = new byte[iA2 - 8];
                                                    bArr7[0] = 102;
                                                    bArr7[1] = 76;
                                                    bArr7[2] = 97;
                                                    bArr7[3] = 67;
                                                    t70Var.l(i45 + 12);
                                                    t70Var.d(bArr7, i22, iA2 - 12);
                                                    listH2 = u43.h(bArr7);
                                                } else if (iA3 == 1634492771) {
                                                    int i53 = iA2 - 12;
                                                    byte[] bArr8 = new byte[i53];
                                                    t70Var.l(i45 + 12);
                                                    t70Var.d(bArr8, 0, i53);
                                                    t70 t70Var2 = new t70(bArr8);
                                                    t70Var2.l(9);
                                                    int iP5 = t70Var2.p();
                                                    t70Var2.l(20);
                                                    Pair pairCreate = Pair.create(Integer.valueOf(t70Var2.s()), Integer.valueOf(iP5));
                                                    iIntValue = ((Integer) pairCreate.first).intValue();
                                                    iU2 = ((Integer) pairCreate.second).intValue();
                                                    listH = u43.h(bArr8);
                                                } else {
                                                    listH = list3;
                                                }
                                                listH = listH2;
                                            }
                                        }
                                    }
                                    listH = list3;
                                } else {
                                    i13 = 1702061171;
                                    i14 = iA6;
                                    i15 = i11;
                                    list3 = listH;
                                    z3 = false;
                                    if (iA3 != i13) {
                                        i16 = t70Var.b;
                                        if (i16 >= i45) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        d36.b(null, z4);
                                        while (true) {
                                            if (i16 - i45 >= iA2) {
                                                i16 = -1;
                                                break;
                                            }
                                            t70Var.l(i16);
                                            iA4 = t70Var.a();
                                            if (iA4 > 0) {
                                                z5 = true;
                                            } else {
                                                z5 = z3;
                                            }
                                            d36.b("childAtomSize must be positive", z5);
                                            if (t70Var.a() == 1702061171) {
                                                break;
                                                break;
                                            }
                                            i16 += iA4;
                                            z3 = false;
                                        }
                                    } else {
                                        i16 = i45;
                                    }
                                    if (i16 != -1) {
                                        Pair pairB3 = b(i16, t70Var);
                                        str7 = (String) pairB3.first;
                                        bArr = (byte[]) pairB3.second;
                                        if (bArr != null) {
                                            if ("audio/mp4a-latm".equals(str7)) {
                                                zu1 zu1VarA2 = l52.a(bArr);
                                                iIntValue = zu1VarA2.a;
                                                int i410 = zu1VarA2.b;
                                                str6 = zu1VarA2.c;
                                                iU2 = i410;
                                            }
                                            listH = u43.h(bArr);
                                            str5 = str7;
                                        } else {
                                            str5 = str7;
                                            listH = list3;
                                        }
                                    } else {
                                        listH = list3;
                                    }
                                }
                                i45 += iA2;
                                i20 = i46;
                                i21 = i47;
                                i11 = i15;
                                iA6 = i14;
                                i22 = 4;
                            }
                            i45 += iA2;
                            i20 = i46;
                            i21 = i47;
                            i11 = i15;
                            iA6 = i14;
                            i22 = 4;
                        }
                        i4 = i20;
                        int i54 = i21;
                        int i55 = iA6;
                        i12 = i11;
                        list2 = listH;
                        if (yu1Var2.b == null && str5 != null) {
                            s54 s54Var6 = new s54();
                            s54Var6.a = Integer.toString(i);
                            s54Var6.k = str5;
                            s54Var6.h = str6;
                            s54Var6.x = iU2;
                            s54Var6.y = iIntValue;
                            s54Var6.z = i12;
                            s54Var6.m = list2;
                            s54Var6.n = null;
                            s54Var6.c = str;
                            yu1Var2.b = new th4(s54Var6);
                        }
                        yu1Var = yu1Var2;
                        i8 = i55;
                        i7 = i54;
                    }
                    i11 = -1;
                    i3 = iA5;
                    listH = null;
                    str6 = null;
                    while (i45 - i21 < iA6) {
                        t70Var.l(i45);
                        iA2 = t70Var.a();
                        int i411 = i20;
                        if (iA2 > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        d36.b("childAtomSize must be positive", z2);
                        iA3 = t70Var.a();
                        int i412 = i21;
                        if (iA3 == 1835557187) {
                            int i413 = iA2 - 13;
                            byte[] bArr9 = new byte[i413];
                            t70Var.l(i45 + 13);
                            t70Var.d(bArr9, 0, i413);
                            listH = u43.h(bArr9);
                            i14 = iA6;
                            i15 = i11;
                        } else {
                            i13 = 1702061171;
                            if (iA3 == 1702061171) {
                                i14 = iA6;
                                i15 = i11;
                                list3 = listH;
                                z3 = false;
                                if (iA3 != i13) {
                                    i16 = t70Var.b;
                                    if (i16 >= i45) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    d36.b(null, z4);
                                    while (true) {
                                        if (i16 - i45 >= iA2) {
                                            i16 = -1;
                                            break;
                                        }
                                        t70Var.l(i16);
                                        iA4 = t70Var.a();
                                        if (iA4 > 0) {
                                            z5 = true;
                                        } else {
                                            z5 = z3;
                                        }
                                        d36.b("childAtomSize must be positive", z5);
                                        if (t70Var.a() == 1702061171) {
                                            break;
                                            break;
                                        }
                                        i16 += iA4;
                                        z3 = false;
                                    }
                                } else {
                                    i16 = i45;
                                }
                                if (i16 != -1) {
                                    Pair pairB4 = b(i16, t70Var);
                                    str7 = (String) pairB4.first;
                                    bArr = (byte[]) pairB4.second;
                                    if (bArr != null) {
                                        if ("audio/mp4a-latm".equals(str7)) {
                                            zu1 zu1VarA3 = l52.a(bArr);
                                            iIntValue = zu1VarA3.a;
                                            int i414 = zu1VarA3.b;
                                            str6 = zu1VarA3.c;
                                            iU2 = i414;
                                        }
                                        listH = u43.h(bArr);
                                        str5 = str7;
                                    } else {
                                        str5 = str7;
                                        listH = list3;
                                    }
                                } else {
                                    listH = list3;
                                }
                            } else {
                                if (z) {
                                }
                                if (iA3 == 1684103987) {
                                    t70Var.l(i45 + 8);
                                    String string4 = Integer.toString(i);
                                    int i56 = px2.b[(t70Var.p() & n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER) >> 6];
                                    iP2 = t70Var.p();
                                    i19 = px2.c[(iP2 & 56) >> 3];
                                    if ((iP2 & 4) != 0) {
                                        i19++;
                                    }
                                    i14 = iA6;
                                    list3 = listH;
                                    s54 s54Var7 = new s54();
                                    s54Var7.a = string4;
                                    s54Var7.k = "audio/ac3";
                                    s54Var7.x = i19;
                                    s54Var7.y = i56;
                                    s54Var7.n = null;
                                    s54Var7.c = str;
                                    yu1Var2.b = new th4(s54Var7);
                                    i15 = i11;
                                } else {
                                    i14 = iA6;
                                    list3 = listH;
                                    if (iA3 == 1684366131) {
                                        t70Var.l(i45 + 8);
                                        String string5 = Integer.toString(i);
                                        t70Var.l(t70Var.b + 2);
                                        int i57 = px2.b[(t70Var.p() & n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER) >> 6];
                                        iP = t70Var.p();
                                        i18 = px2.c[(iP & 14) >> 1];
                                        if ((iP & 1) != 0) {
                                            i18++;
                                        }
                                        if (((t70Var.p() & 30) >> 1) > 0) {
                                            i18 += 2;
                                        }
                                        if (t70Var.c - t70Var.b > 0) {
                                            str8 = "audio/eac3";
                                        } else {
                                            str8 = "audio/eac3";
                                        }
                                        i15 = i11;
                                        s54 s54Var8 = new s54();
                                        s54Var8.a = string5;
                                        s54Var8.k = str8;
                                        s54Var8.x = i18;
                                        s54Var8.y = i57;
                                        s54Var8.n = null;
                                        s54Var8.c = str;
                                        yu1Var2.b = new th4(s54Var8);
                                    } else {
                                        i15 = i11;
                                        if (iA3 == 1684103988) {
                                            t70Var.l(i45 + 8);
                                            String string6 = Integer.toString(i);
                                            t70Var.l(t70Var.b + 1);
                                            if (((t70Var.p() & 32) >> 5) == 1) {
                                                i17 = 48000;
                                            } else {
                                                i17 = 44100;
                                            }
                                            s54 s54Var9 = new s54();
                                            s54Var9.a = string6;
                                            s54Var9.k = "audio/ac4";
                                            s54Var9.x = 2;
                                            s54Var9.y = i17;
                                            s54Var9.n = null;
                                            s54Var9.c = str;
                                            yu1Var2.b = new th4(s54Var9);
                                        } else if (iA3 == 1684892784) {
                                            if (iA > 0) {
                                                throw new z11(ue5.a(iA, "Invalid sample rate for Dolby TrueHD MLP stream: "), null, true, 1);
                                            }
                                            iIntValue = iA;
                                            listH = list3;
                                            iU2 = 2;
                                        } else if (iA3 == 1684305011) {
                                            s54 s54Var10 = new s54();
                                            s54Var10.a = Integer.toString(i);
                                            s54Var10.k = str5;
                                            s54Var10.x = iU2;
                                            s54Var10.y = iIntValue;
                                            s54Var10.n = null;
                                            s54Var10.c = str;
                                            yu1Var2.b = new th4(s54Var10);
                                        } else {
                                            if (iA3 == 1682927731) {
                                                int i58 = iA2 - 8;
                                                byte[] bArr10 = a;
                                                byte[] bArrCopyOf2 = Arrays.copyOf(bArr10, bArr10.length + i58);
                                                t70Var.l(i45 + 8);
                                                t70Var.d(bArrCopyOf2, bArr10.length, i58);
                                                listH2 = xf2.a(bArrCopyOf2);
                                            } else if (iA3 == 1684425825) {
                                                byte[] bArr11 = new byte[iA2 - 8];
                                                bArr11[0] = 102;
                                                bArr11[1] = 76;
                                                bArr11[2] = 97;
                                                bArr11[3] = 67;
                                                t70Var.l(i45 + 12);
                                                t70Var.d(bArr11, i22, iA2 - 12);
                                                listH2 = u43.h(bArr11);
                                            } else if (iA3 == 1634492771) {
                                                int i59 = iA2 - 12;
                                                byte[] bArr12 = new byte[i59];
                                                t70Var.l(i45 + 12);
                                                t70Var.d(bArr12, 0, i59);
                                                t70 t70Var3 = new t70(bArr12);
                                                t70Var3.l(9);
                                                int iP6 = t70Var3.p();
                                                t70Var3.l(20);
                                                Pair pairCreate2 = Pair.create(Integer.valueOf(t70Var3.s()), Integer.valueOf(iP6));
                                                iIntValue = ((Integer) pairCreate2.first).intValue();
                                                iU2 = ((Integer) pairCreate2.second).intValue();
                                                listH = u43.h(bArr12);
                                            } else {
                                                listH = list3;
                                            }
                                            listH = listH2;
                                        }
                                    }
                                }
                                listH = list3;
                            }
                            i45 += iA2;
                            i20 = i411;
                            i21 = i412;
                            i11 = i15;
                            iA6 = i14;
                            i22 = 4;
                        }
                        i45 += iA2;
                        i20 = i411;
                        i21 = i412;
                        i11 = i15;
                        iA6 = i14;
                        i22 = 4;
                    }
                    i4 = i20;
                    int i510 = i21;
                    int i511 = iA6;
                    i12 = i11;
                    list2 = listH;
                    if (yu1Var2.b == null) {
                        s54 s54Var11 = new s54();
                        s54Var11.a = Integer.toString(i);
                        s54Var11.k = str5;
                        s54Var11.h = str6;
                        s54Var11.x = iU2;
                        s54Var11.y = iIntValue;
                        s54Var11.z = i12;
                        s54Var11.m = list2;
                        s54Var11.n = null;
                        s54Var11.c = str;
                        yu1Var2.b = new th4(s54Var11);
                    }
                    yu1Var = yu1Var2;
                    i8 = i511;
                    i7 = i510;
                } else if (iA7 == 1414810956 || iA7 == 1954034535 || iA7 == 2004251764 || iA7 == 1937010800 || iA7 == 1664495672) {
                    t70Var.l(i21 + 16);
                    long j = LongCompanionObject.MAX_VALUE;
                    if (iA7 == 1414810956) {
                        str9 = "application/ttml+xml";
                    } else {
                        if (iA7 == 1954034535) {
                            int i60 = iA6 - 16;
                            byte[] bArr13 = new byte[i60];
                            t70Var.d(bArr13, 0, i60);
                            if5VarH = u43.h(bArr13);
                            str9 = "application/x-quicktime-tx3g";
                        } else if (iA7 == 2004251764) {
                            str9 = "application/x-mp4-vtt";
                        } else if (iA7 == 1937010800) {
                            str9 = "application/ttml+xml";
                            j = 0;
                        } else {
                            if (iA7 != 1664495672) {
                                throw new IllegalStateException();
                            }
                            yu1Var2.d = 1;
                            str9 = "application/x-mp4-cea-608";
                        }
                        s54 s54Var12 = new s54();
                        s54Var12.a = Integer.toString(i);
                        s54Var12.k = str9;
                        s54Var12.c = str;
                        s54Var12.o = j;
                        s54Var12.m = if5VarH;
                        yu1Var2.b = new th4(s54Var12);
                    }
                    if5VarH = null;
                    s54 s54Var13 = new s54();
                    s54Var13.a = Integer.toString(i);
                    s54Var13.k = str9;
                    s54Var13.c = str;
                    s54Var13.o = j;
                    s54Var13.m = if5VarH;
                    yu1Var2.b = new th4(s54Var13);
                } else if (iA7 == 1835365492) {
                    t70Var.l(i21 + 16);
                    if (iA7 == 1835365492) {
                        t70Var.n();
                        String strN = t70Var.n();
                        if (strN != null) {
                            s54 s54Var14 = new s54();
                            s54Var14.a = Integer.toString(i);
                            s54Var14.k = strN;
                            yu1Var2.b = new th4(s54Var14);
                        }
                    }
                } else if (iA7 == 1667329389) {
                    s54 s54Var15 = new s54();
                    s54Var15.a = Integer.toString(i);
                    s54Var15.k = "application/x-camera-motion";
                    yu1Var2.b = new th4(s54Var15);
                }
                i3 = iA5;
                yu1Var = yu1Var2;
                i4 = i20;
                i7 = i21;
                i8 = iA6;
            }
            t70Var.l(i7 + i8);
            i20 = i4 + 1;
            yu1Var2 = yu1Var;
            iA5 = i3;
        }
        return yu1Var2;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x029b  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:128:0x030a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0327  */
    /* JADX WARN: Code duplicated, block: B:132:0x0330  */
    /* JADX WARN: Code duplicated, block: B:133:0x033c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0360  */
    /* JADX WARN: Code duplicated, block: B:137:0x0363  */
    /* JADX WARN: Code duplicated, block: B:140:0x036d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0370  */
    /* JADX WARN: Code duplicated, block: B:144:0x038d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0395  */
    /* JADX WARN: Code duplicated, block: B:147:0x0399  */
    /* JADX WARN: Code duplicated, block: B:149:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:152:0x03af  */
    /* JADX WARN: Code duplicated, block: B:155:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:165:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:167:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:170:0x03ef A[LOOP:1: B:168:0x03e9->B:170:0x03ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0402 A[LOOP:2: B:172:0x0400->B:173:0x0402, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x0424  */
    /* JADX WARN: Code duplicated, block: B:178:0x0438 A[LOOP:4: B:177:0x0436->B:178:0x0438, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x0483  */
    /* JADX WARN: Code duplicated, block: B:184:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:188:0x04b8 A[LOOP:11: B:185:0x04b0->B:188:0x04b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x04f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:196:0x04fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x0515  */
    /* JADX WARN: Code duplicated, block: B:204:0x051d  */
    /* JADX WARN: Code duplicated, block: B:205:0x051f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0524  */
    /* JADX WARN: Code duplicated, block: B:210:0x052c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0538  */
    /* JADX WARN: Code duplicated, block: B:212:0x053a  */
    /* JADX WARN: Code duplicated, block: B:215:0x0544 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x0553  */
    /* JADX WARN: Code duplicated, block: B:222:0x0574 A[DONT_INVERT, LOOP:13: B:222:0x0574->B:226:0x057e, LOOP_START, PHI: r17
  0x0574: PHI (r17v9 int) = (r17v7 int), (r17v10 int) binds: [B:221:0x0572, B:226:0x057e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:223:0x0576  */
    /* JADX WARN: Code duplicated, block: B:226:0x057e A[LOOP:13: B:222:0x0574->B:226:0x057e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:227:0x0584 A[EDGE_INSN: B:227:0x0584->B:228:0x0585 BREAK  A[LOOP:13: B:222:0x0574->B:226:0x057e]] */
    /* JADX WARN: Code duplicated, block: B:229:0x0587 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x0591  */
    /* JADX WARN: Code duplicated, block: B:236:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:237:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:242:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:244:0x0602  */
    /* JADX WARN: Code duplicated, block: B:246:0x0608  */
    /* JADX WARN: Code duplicated, block: B:252:0x0649  */
    /* JADX WARN: Code duplicated, block: B:259:0x065b  */
    /* JADX WARN: Code duplicated, block: B:261:0x065e  */
    /* JADX WARN: Code duplicated, block: B:263:0x0684  */
    /* JADX WARN: Code duplicated, block: B:267:0x068c  */
    /* JADX WARN: Code duplicated, block: B:274:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:282:0x0704  */
    /* JADX WARN: Code duplicated, block: B:284:0x070f  */
    /* JADX WARN: Code duplicated, block: B:285:0x0711  */
    /* JADX WARN: Code duplicated, block: B:289:0x072a  */
    /* JADX WARN: Code duplicated, block: B:291:0x0732  */
    /* JADX WARN: Code duplicated, block: B:294:0x0759  */
    /* JADX WARN: Code duplicated, block: B:299:0x0769  */
    /* JADX WARN: Code duplicated, block: B:300:0x076b  */
    /* JADX WARN: Code duplicated, block: B:302:0x0772  */
    /* JADX WARN: Code duplicated, block: B:306:0x0785  */
    /* JADX WARN: Code duplicated, block: B:307:0x0788  */
    /* JADX WARN: Code duplicated, block: B:310:0x078e  */
    /* JADX WARN: Code duplicated, block: B:311:0x0791  */
    /* JADX WARN: Code duplicated, block: B:313:0x0794  */
    /* JADX WARN: Code duplicated, block: B:314:0x0797  */
    /* JADX WARN: Code duplicated, block: B:316:0x079a  */
    /* JADX WARN: Code duplicated, block: B:317:0x079d  */
    /* JADX WARN: Code duplicated, block: B:319:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:320:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:324:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:326:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:329:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:331:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:345:0x085e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0781 A[EDGE_INSN: B:353:0x0781->B:304:0x0781 BREAK  A[LOOP:6: B:287:0x0723->B:303:0x0777], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0764 A[ADDED_TO_REGION, EDGE_INSN: B:356:0x0764->B:297:0x0764 BREAK  A[LOOP:7: B:292:0x0753->B:296:0x075e], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0804 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x0563 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x04d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x04cd A[EDGE_INSN: B:368:0x04cd->B:189:0x04cd BREAK  A[LOOP:11: B:185:0x04b0->B:188:0x04b8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x057c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x0584 A[SYNTHETIC] */
    public static ArrayList e(ng0 ng0Var, vx vxVar, boolean z, v2 v2Var) throws z11 {
        int i;
        int i2;
        long j;
        long j2;
        int i3;
        int i4;
        long[] jArr;
        long[] jArr2;
        ry1 ry1Var;
        int i5;
        Pair pairCreate;
        ry1 ry1Var2;
        ng0 ng0VarB;
        ar0 ar0VarC;
        ar0 ar0VarC2;
        el1 af2Var;
        int iB;
        ar0 ar0VarC3;
        boolean z2;
        ar0 ar0VarC4;
        t70 t70Var;
        ar0 ar0VarC5;
        t70 t70Var2;
        xa1 xa1Var;
        int iS;
        int iS2;
        int iS3;
        int iS4;
        int iS5;
        int iS6;
        int iA;
        t70 t70Var3;
        el1 el1Var;
        boolean z3;
        long[] jArr3;
        int[] iArrCopyOf;
        long[] jArrCopyOf;
        int[] iArr;
        int i6;
        int i7;
        t70 t70Var4;
        int iS7;
        int i8;
        int iA2;
        int iS8;
        long j3;
        long j4;
        int i9;
        int i10;
        int iA3;
        int i11;
        int i12;
        int i13;
        int i14;
        long[] jArr4;
        int[] iArrCopyOf2;
        int i15;
        boolean z4;
        String str;
        int i16;
        long[] jArr5;
        long j5;
        long[] jArr6;
        int[] iArr2;
        int[] iArr3;
        boolean zA;
        int i17;
        int iC;
        int i18;
        int iS9;
        long jF;
        long[] jArr7;
        long[] jArr8;
        long[] jArr9;
        long[] jArr10;
        int[] iArr4;
        int[] iArr5;
        boolean z5;
        int[] iArr6;
        int[] iArr7;
        long[] jArr11;
        int i19;
        int i20;
        boolean z6;
        int i21;
        long[] jArr12;
        int[] iArr8;
        int[] iArr9;
        boolean z7;
        boolean z8;
        long[] jArr13;
        int[] iArr10;
        int i22;
        int[] iArr11;
        long[] jArr14;
        int i23;
        int i24;
        int i25;
        long j6;
        xn3 xn3Var;
        long j7;
        int i26;
        int i27;
        boolean z9;
        long j8;
        int[] iArr12;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z10;
        long j9;
        long jF2;
        long j10;
        boolean z11;
        long jF3;
        long jF4;
        int i32;
        long[] jArr15;
        int[] iArr13;
        long j11;
        int i33;
        int i34;
        int i35;
        long[] jArr16;
        int[] iArr14;
        long[] jArr17;
        int[] iArr15;
        int i36;
        int i37;
        int i38;
        long j12;
        int iMax;
        int i39;
        int i40;
        ArrayList arrayList = new ArrayList();
        int i41 = 0;
        while (i41 < ng0Var.d.size()) {
            ng0 ng0Var2 = (ng0) ng0Var.d.get(i41);
            if (ng0Var2.a != 1953653099) {
                i2 = i41;
            } else {
                ar0 ar0VarC6 = ng0Var.c(1836476516);
                ar0VarC6.getClass();
                ng0 ng0VarB2 = ng0Var2.b(1835297121);
                ng0VarB2.getClass();
                ar0 ar0VarC7 = ng0VarB2.c(1751411826);
                ar0VarC7.getClass();
                t70 t70Var5 = ar0VarC7.b;
                t70Var5.l(16);
                int iA4 = t70Var5.a();
                if (iA4 == 1936684398) {
                    i = 1;
                } else if (iA4 == 1986618469) {
                    i = 2;
                } else if (iA4 == 1952807028 || iA4 == 1935832172 || iA4 == 1937072756 || iA4 == 1668047728) {
                    i = 3;
                } else {
                    i = iA4 == 1835365473 ? 5 : -1;
                }
                i2 = i41;
                if (i == -1) {
                    j = 0;
                } else {
                    ar0 ar0VarC8 = ng0Var2.c(1953196132);
                    ar0VarC8.getClass();
                    t70 t70Var6 = ar0VarC8.b;
                    j = 0;
                    t70Var6.l(8);
                    int iA5 = (t70Var6.a() >> 24) & 255;
                    t70Var6.l(t70Var6.b + (iA5 == 0 ? 8 : 16));
                    int iA6 = t70Var6.a();
                    t70Var6.l(t70Var6.b + 4);
                    int i42 = t70Var6.b;
                    int i43 = iA5 == 0 ? 4 : 8;
                    int i44 = 0;
                    while (true) {
                        if (i44 >= i43) {
                            t70Var6.l(t70Var6.b + i43);
                        } else {
                            if (t70Var6.a[i42 + i44] != -1) {
                                long jQ = iA5 == 0 ? t70Var6.q() : t70Var6.t();
                                if (jQ != 0) {
                                    j2 = jQ;
                                    break;
                                }
                                break;
                            }
                            i44++;
                        }
                        j2 = -9223372036854775807L;
                        break;
                    }
                    t70Var6.l(t70Var6.b + 16);
                    int iA7 = t70Var6.a();
                    int iA8 = t70Var6.a();
                    t70Var6.l(t70Var6.b + 4);
                    int iA9 = t70Var6.a();
                    int iA10 = t70Var6.a();
                    if (iA7 == 0 && iA8 == 65536 && iA9 == -65536 && iA10 == 0) {
                        i3 = 90;
                    } else if (iA7 == 0 && iA8 == -65536 && iA9 == 65536 && iA10 == 0) {
                        i3 = n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER;
                    } else {
                        i3 = (iA7 == -65536 && iA8 == 0 && iA9 == 0 && iA10 == -65536) ? n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER : 0;
                    }
                    t70 t70Var7 = ar0VarC6.b;
                    t70Var7.l(8);
                    t70Var7.l(t70Var7.b + (((t70Var7.a() >> 24) & 255) == 0 ? 8 : 16));
                    long jQ2 = t70Var7.q();
                    long jF5 = j2 != -9223372036854775807L ? up3.f(j2, 1000000L, jQ2) : -9223372036854775807L;
                    ng0 ng0VarB3 = ng0VarB2.b(1835626086);
                    ng0VarB3.getClass();
                    ng0 ng0VarB4 = ng0VarB3.b(1937007212);
                    ng0VarB4.getClass();
                    ar0 ar0VarC9 = ng0VarB2.c(1835296868);
                    ar0VarC9.getClass();
                    t70 t70Var8 = ar0VarC9.b;
                    t70Var8.l(8);
                    int iA11 = (t70Var8.a() >> 24) & 255;
                    t70Var8.l(t70Var8.b + (iA11 == 0 ? 8 : 16));
                    long jQ3 = t70Var8.q();
                    t70Var8.l(t70Var8.b + (iA11 == 0 ? 4 : 8));
                    int iU = t70Var8.u();
                    Pair pairCreate2 = Pair.create(Long.valueOf(jQ3), Utils.Str.EMPTY_STRING + ((char) (((iU >> 10) & 31) + 96)) + ((char) (((iU >> 5) & 31) + 96)) + ((char) ((iU & 31) + 96)));
                    ar0 ar0VarC10 = ng0VarB4.c(1937011556);
                    ar0VarC10.getClass();
                    yu1 yu1VarD = d(ar0VarC10.b, iA6, i3, (String) pairCreate2.second, z);
                    ng0 ng0VarB5 = ng0Var2.b(1701082227);
                    if (ng0VarB5 != null) {
                        ar0 ar0VarC11 = ng0VarB5.c(1701606260);
                        if (ar0VarC11 == null) {
                            i4 = i;
                            pairCreate = null;
                        } else {
                            t70 t70Var9 = ar0VarC11.b;
                            t70Var9.l(8);
                            int iA12 = (t70Var9.a() >> 24) & 255;
                            int iS10 = t70Var9.s();
                            long[] jArr18 = new long[iS10];
                            long[] jArr19 = new long[iS10];
                            int i45 = 0;
                            while (i45 < iS10) {
                                jArr18[i45] = iA12 == 1 ? t70Var9.t() : t70Var9.q();
                                jArr19[i45] = iA12 == 1 ? t70Var9.m() : t70Var9.a();
                                if (t70Var9.o() != 1) {
                                    throw new IllegalArgumentException("Unsupported media rate.");
                                }
                                t70Var9.l(t70Var9.b + 2);
                                i45++;
                                i = i;
                                iA12 = iA12;
                            }
                            i4 = i;
                            pairCreate = Pair.create(jArr18, jArr19);
                        }
                        if (pairCreate != null) {
                            long[] jArr20 = (long[]) pairCreate.first;
                            jArr2 = (long[]) pairCreate.second;
                            jArr = jArr20;
                        }
                        if (yu1VarD.b == null) {
                            i5 = 1937007212;
                            ry1Var = new ry1(iA6, i4, ((Long) pairCreate2.first).longValue(), jQ2, jF5, yu1VarD.b, yu1VarD.d, yu1VarD.c, jArr, jArr2);
                        }
                        ry1Var2 = (ry1) v2Var.a(ry1Var);
                        if (ry1Var2 != null) {
                            ng0 ng0VarB6 = ng0Var2.b(1835297121);
                            ng0VarB6.getClass();
                            ng0 ng0VarB7 = ng0VarB6.b(1835626086);
                            ng0VarB7.getClass();
                            ng0VarB = ng0VarB7.b(i5);
                            ng0VarB.getClass();
                            ar0VarC = ng0VarB.c(1937011578);
                            if (ar0VarC != null) {
                                af2Var = new k52(ar0VarC, ry1Var2.f);
                            } else {
                                ar0VarC2 = ng0VarB.c(1937013298);
                                if (ar0VarC2 == null) {
                                    throw new z11("Track has no sample table size information", null, true, 1);
                                }
                                af2Var = new af2(ar0VarC2);
                            }
                            iB = af2Var.b();
                            if (iB == 0) {
                                xn3Var = new xn3(ry1Var2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                            } else {
                                ar0VarC3 = ng0VarB.c(1937007471);
                                if (ar0VarC3 == null) {
                                    ar0VarC3 = ng0VarB.c(1668232756);
                                    ar0VarC3.getClass();
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                t70 t70Var10 = ar0VarC3.b;
                                ar0 ar0VarC12 = ng0VarB.c(1937011555);
                                ar0VarC12.getClass();
                                t70 t70Var11 = ar0VarC12.b;
                                ar0 ar0VarC13 = ng0VarB.c(1937011827);
                                ar0VarC13.getClass();
                                t70 t70Var12 = ar0VarC13.b;
                                ar0VarC4 = ng0VarB.c(1937011571);
                                if (ar0VarC4 != null) {
                                    t70Var = ar0VarC4.b;
                                } else {
                                    t70Var = null;
                                }
                                ar0VarC5 = ng0VarB.c(1668576371);
                                if (ar0VarC5 != null) {
                                    t70Var2 = ar0VarC5.b;
                                } else {
                                    t70Var2 = null;
                                }
                                xa1Var = new xa1(t70Var11, t70Var10, z2);
                                t70Var12.l(12);
                                iS = t70Var12.s() - 1;
                                iS2 = t70Var12.s();
                                iS3 = t70Var12.s();
                                if (t70Var2 != null) {
                                    t70Var2.l(12);
                                    iS4 = t70Var2.s();
                                } else {
                                    iS4 = 0;
                                }
                                if (t70Var != null) {
                                    t70Var.l(12);
                                    iS5 = t70Var.s();
                                    if (iS5 > 0) {
                                        iS6 = t70Var.s() - 1;
                                    } else {
                                        t70Var = null;
                                    }
                                    iA = af2Var.a();
                                    t70Var3 = t70Var2;
                                    String str2 = ry1Var2.f.l;
                                    el1Var = af2Var;
                                    if (iA == -1 && (("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iS == 0 && iS4 == 0 && iS5 == 0)) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        i32 = xa1Var.a;
                                        jArr15 = new long[i32];
                                        iArr13 = new int[i32];
                                        while (xa1Var.a()) {
                                            int i46 = xa1Var.b;
                                            jArr15[i46] = xa1Var.d;
                                            iArr13[i46] = xa1Var.c;
                                        }
                                        j11 = iS3;
                                        i33 = ConstantsKt.DEFAULT_BUFFER_SIZE / iA;
                                        i35 = 0;
                                        for (i34 = 0; i34 < i32; i34++) {
                                            int i47 = iArr13[i34];
                                            int i48 = up3.a;
                                            i35 += ((i47 + i33) - 1) / i33;
                                        }
                                        jArr16 = new long[i35];
                                        iArr14 = new int[i35];
                                        jArr17 = new long[i35];
                                        iArr15 = new int[i35];
                                        i36 = 0;
                                        i37 = 0;
                                        i16 = 0;
                                        i38 = 0;
                                        while (i36 < i32) {
                                            int i49 = iArr13[i36];
                                            j12 = jArr15[i36];
                                            int i50 = i38;
                                            int i51 = i36;
                                            iMax = i16;
                                            i39 = i50;
                                            int i52 = i32;
                                            i40 = i49;
                                            while (i40 > 0) {
                                                int iMin = Math.min(i33, i40);
                                                jArr16[i39] = j12;
                                                int i53 = i40;
                                                int i54 = iA * iMin;
                                                iArr14[i39] = i54;
                                                iMax = Math.max(iMax, i54);
                                                long j13 = j11;
                                                jArr17[i39] = j13 * ((long) i37);
                                                iArr15[i39] = 1;
                                                j12 += (long) iArr14[i39];
                                                i37 += iMin;
                                                i39++;
                                                iArr13 = iArr13;
                                                i40 = i53 - iMin;
                                                j11 = j13;
                                            }
                                            int[] iArr16 = iArr13;
                                            int i55 = i51 + 1;
                                            i38 = i39;
                                            i16 = iMax;
                                            i36 = i55;
                                            iArr13 = iArr16;
                                            i32 = i52;
                                        }
                                        jArr5 = jArr17;
                                        j5 = j11 * ((long) i37);
                                        iArr2 = iArr15;
                                        iArr3 = iArr14;
                                        jArr6 = jArr16;
                                    } else {
                                        jArr3 = new long[iB];
                                        iArrCopyOf = new int[iB];
                                        jArrCopyOf = new long[iB];
                                        int i56 = iS5;
                                        iArr = new int[iB];
                                        i6 = iS;
                                        i7 = i56;
                                        t70Var4 = t70Var;
                                        iS7 = iS6;
                                        i8 = iS4;
                                        iA2 = iS3;
                                        iS8 = iS2;
                                        j3 = j;
                                        j4 = j3;
                                        i9 = 0;
                                        i10 = 0;
                                        iA3 = 0;
                                        i11 = 0;
                                        i12 = 0;
                                        while (true) {
                                            if (i10 < iB) {
                                                i13 = i7;
                                                i14 = i6;
                                                jArr4 = jArr3;
                                                iArrCopyOf2 = iArr;
                                                iB = iB;
                                                break;
                                            }
                                            zA = true;
                                            while (i11 == 0) {
                                                zA = xa1Var.a();
                                                if (zA) {
                                                    break;
                                                }
                                                int i57 = i7;
                                                long j14 = xa1Var.d;
                                                i11 = xa1Var.c;
                                                j4 = j14;
                                                i7 = i57;
                                                i6 = i6;
                                                iB = iB;
                                            }
                                            i17 = iB;
                                            i13 = i7;
                                            i14 = i6;
                                            if (!zA) {
                                                LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                                                long[] jArrCopyOf2 = Arrays.copyOf(jArr3, i10);
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                                                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                                                iB = i10;
                                                iArrCopyOf2 = Arrays.copyOf(iArr, i10);
                                                jArr4 = jArrCopyOf2;
                                                break;
                                            }
                                            if (t70Var3 != null) {
                                                iS9 = i12;
                                                while (iS9 == 0 && i8 > 0) {
                                                    iS9 = t70Var3.s();
                                                    iA3 = t70Var3.a();
                                                    i8--;
                                                }
                                                i12 = iS9 - 1;
                                            }
                                            jArr3[i10] = j4;
                                            iC = el1Var.c();
                                            iArrCopyOf[i10] = iC;
                                            if (iC > i9) {
                                                i9 = iC;
                                            }
                                            jArrCopyOf[i10] = j3 + ((long) iA3);
                                            if (t70Var4 == null) {
                                                i18 = 1;
                                            } else {
                                                i18 = 0;
                                            }
                                            iArr[i10] = i18;
                                            if (i10 == iS7) {
                                                iArr[i10] = 1;
                                                i7 = i13 - 1;
                                                if (i7 > 0) {
                                                    t70Var4.getClass();
                                                    iS7 = t70Var4.s() - 1;
                                                }
                                            } else {
                                                i7 = i13;
                                            }
                                            j3 += (long) iA2;
                                            iS8--;
                                            if (iS8 == 0 || i14 <= 0) {
                                                i6 = i14;
                                            } else {
                                                i6 = i14 - 1;
                                                iS8 = t70Var12.s();
                                                iA2 = t70Var12.a();
                                            }
                                            j4 += (long) iArrCopyOf[i10];
                                            i11--;
                                            i10++;
                                            jArr3 = jArr3;
                                            iB = i17;
                                        }
                                        int[] iArr17 = iArrCopyOf;
                                        i15 = i11;
                                        long j15 = j3 + ((long) iA3);
                                        if (t70Var3 != null) {
                                            z4 = true;
                                            break;
                                        }
                                        while (true) {
                                            if (i8 > 0) {
                                                z4 = true;
                                                break;
                                            }
                                            if (t70Var3.s() != 0) {
                                                z4 = false;
                                                break;
                                            }
                                            t70Var3.a();
                                            i8--;
                                        }
                                        if (i13 == 0 || iS8 != 0 || i15 != 0 || i14 != 0 || i12 != 0 || !z4) {
                                            StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                            sb.append(ry1Var2.a);
                                            sb.append(": remainingSynchronizationSamples ");
                                            sb.append(i13);
                                            sb.append(", remainingSamplesAtTimestampDelta ");
                                            sb.append(iS8);
                                            sb.append(", remainingSamplesInChunk ");
                                            sb.append(i15);
                                            sb.append(", remainingTimestampDeltaChanges ");
                                            sb.append(i14);
                                            sb.append(", remainingSamplesAtTimestampOffset ");
                                            sb.append(i12);
                                            if (z4) {
                                                str = Utils.Str.EMPTY_STRING;
                                            } else {
                                                str = ", ctts invalid";
                                            }
                                            sb.append(str);
                                            LogInstrumentation.w("AtomParsers", sb.toString());
                                        }
                                        i16 = i9;
                                        jArr5 = jArrCopyOf;
                                        j5 = j15;
                                        jArr6 = jArr4;
                                        iArr2 = iArrCopyOf2;
                                        iArr3 = iArr17;
                                    }
                                    jF = up3.f(j5, 1000000L, ry1Var2.c);
                                    jArr7 = ry1Var2.h;
                                    if (jArr7 == null) {
                                        up3.o(jArr5, ry1Var2.c);
                                        xn3Var = new xn3(ry1Var2, jArr6, iArr3, i16, jArr5, iArr2, jF);
                                    } else {
                                        jArr8 = jArr6;
                                        jArr9 = jArr5;
                                        if (jArr7.length == 1 && ry1Var2.b == 1 && jArr9.length >= 2) {
                                            long[] jArr21 = ry1Var2.i;
                                            jArr21.getClass();
                                            j9 = jArr21[0];
                                            jF2 = up3.f(ry1Var2.h[0], ry1Var2.c, ry1Var2.d) + j9;
                                            int length = jArr9.length - 1;
                                            int iMax2 = Math.max(0, Math.min(4, length));
                                            int iMax3 = Math.max(0, Math.min(jArr9.length - 4, length));
                                            j10 = jArr9[0];
                                            if (j10 <= j9 || j9 >= jArr9[iMax2] || jArr9[iMax3] >= jF2 || jF2 > j5) {
                                                z11 = false;
                                            } else {
                                                z11 = true;
                                            }
                                            if (z11) {
                                                jF3 = up3.f(j9 - j10, ry1Var2.f.z, ry1Var2.c);
                                                jF4 = up3.f(j5 - jF2, ry1Var2.f.z, ry1Var2.c);
                                                if ((jF3 == j || jF4 != j) && jF3 <= 2147483647L && jF4 <= 2147483647L) {
                                                    vxVar.a = (int) jF3;
                                                    vxVar.b = (int) jF4;
                                                    up3.o(jArr9, ry1Var2.c);
                                                    xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                                }
                                                arrayList.add(xn3Var);
                                            }
                                        }
                                        jArr10 = ry1Var2.h;
                                        if (jArr10.length == 1 || jArr10[0] != j) {
                                            iArr4 = iArr3;
                                            iArr5 = iArr2;
                                            if (ry1Var2.b == 1) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            iArr6 = new int[jArr10.length];
                                            iArr7 = new int[jArr10.length];
                                            jArr11 = ry1Var2.i;
                                            jArr11.getClass();
                                            i19 = 0;
                                            i20 = 0;
                                            z6 = false;
                                            i21 = 0;
                                            while (true) {
                                                jArr12 = ry1Var2.h;
                                                iArr8 = iArr7;
                                                if (i19 >= jArr12.length) {
                                                    break;
                                                }
                                                j8 = jArr11[i19];
                                                if (j8 != -1) {
                                                    i28 = i19;
                                                    long jF6 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                                    iArr12 = iArr6;
                                                    i29 = 1;
                                                    iArr12[i28] = up3.s(jArr9, j8, true);
                                                    iArr8[i28] = up3.d(jArr9, j8 + jF6, z5);
                                                    while (true) {
                                                        i30 = iArr12[i28];
                                                        i31 = iArr8[i28];
                                                        if (i30 < i31 || (iArr5[i30] & i29) != 0) {
                                                            break;
                                                        }
                                                        iArr12[i28] = i30 + 1;
                                                        i29 = 1;
                                                    }
                                                    int i58 = (i31 - i30) + i20;
                                                    if (i21 != i30) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    z6 = z10 | z6;
                                                    i21 = i31;
                                                    i20 = i58;
                                                } else {
                                                    iArr12 = iArr6;
                                                    i28 = i19;
                                                }
                                                i19 = i28 + 1;
                                                jArr11 = jArr11;
                                                iArr7 = iArr8;
                                                iArr6 = iArr12;
                                            }
                                            iArr9 = iArr6;
                                            if (i20 != iB) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            z8 = z6 | z7;
                                            if (z8) {
                                                jArr13 = new long[i20];
                                            } else {
                                                jArr13 = jArr8;
                                            }
                                            if (z8) {
                                                iArr10 = new int[i20];
                                            } else {
                                                iArr10 = iArr4;
                                            }
                                            if (z8) {
                                                i22 = 0;
                                            } else {
                                                i22 = i16;
                                            }
                                            if (z8) {
                                                iArr11 = new int[i20];
                                            } else {
                                                iArr11 = iArr5;
                                            }
                                            jArr14 = new long[i20];
                                            i23 = i22;
                                            i24 = 0;
                                            i25 = 0;
                                            j6 = j;
                                            while (i24 < ry1Var2.h.length) {
                                                j7 = ry1Var2.i[i24];
                                                i26 = iArr9[i24];
                                                i27 = iArr8[i24];
                                                z9 = z8;
                                                if (z8) {
                                                    int i59 = i27 - i26;
                                                    System.arraycopy(jArr8, i26, jArr13, i25, i59);
                                                    System.arraycopy(iArr4, i26, iArr10, i25, i59);
                                                    System.arraycopy(iArr5, i26, iArr11, i25, i59);
                                                }
                                                int i60 = i23;
                                                while (i26 < i27) {
                                                    long[] jArr22 = jArr13;
                                                    int[] iArr18 = iArr10;
                                                    int i61 = i24;
                                                    int[] iArr19 = iArr11;
                                                    long j16 = j;
                                                    jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j16, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                                    if (!z9 && iArr18[i25] > i60) {
                                                        i60 = iArr4[i26];
                                                    }
                                                    i25++;
                                                    i26++;
                                                    j = j16;
                                                    jArr13 = jArr22;
                                                    iArr10 = iArr18;
                                                    iArr11 = iArr19;
                                                    i24 = i61;
                                                }
                                                int i62 = i24;
                                                j6 += ry1Var2.h[i62];
                                                i23 = i60;
                                                z8 = z9;
                                                iArr10 = iArr10;
                                                iArr11 = iArr11;
                                                i24 = i62 + 1;
                                                jArr13 = jArr13;
                                            }
                                            xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                        } else {
                                            long[] jArr23 = ry1Var2.i;
                                            jArr23.getClass();
                                            long j17 = jArr23[0];
                                            for (int i63 = 0; i63 < jArr9.length; i63++) {
                                                jArr9[i63] = up3.f(jArr9[i63] - j17, 1000000L, ry1Var2.c);
                                            }
                                            xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(j5 - j17, 1000000L, ry1Var2.c));
                                        }
                                        arrayList = arrayList;
                                        arrayList.add(xn3Var);
                                    }
                                } else {
                                    iS5 = 0;
                                }
                                iS6 = -1;
                                iA = af2Var.a();
                                t70Var3 = t70Var2;
                                String str3 = ry1Var2.f.l;
                                el1Var = af2Var;
                                if (iA == -1) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    i32 = xa1Var.a;
                                    jArr15 = new long[i32];
                                    iArr13 = new int[i32];
                                    while (xa1Var.a()) {
                                        int i410 = xa1Var.b;
                                        jArr15[i410] = xa1Var.d;
                                        iArr13[i410] = xa1Var.c;
                                    }
                                    j11 = iS3;
                                    i33 = ConstantsKt.DEFAULT_BUFFER_SIZE / iA;
                                    i35 = 0;
                                    while (i34 < i32) {
                                        int i411 = iArr13[i34];
                                        int i412 = up3.a;
                                        i35 += ((i411 + i33) - 1) / i33;
                                    }
                                    jArr16 = new long[i35];
                                    iArr14 = new int[i35];
                                    jArr17 = new long[i35];
                                    iArr15 = new int[i35];
                                    i36 = 0;
                                    i37 = 0;
                                    i16 = 0;
                                    i38 = 0;
                                    while (i36 < i32) {
                                        int i413 = iArr13[i36];
                                        j12 = jArr15[i36];
                                        int i510 = i38;
                                        int i511 = i36;
                                        iMax = i16;
                                        i39 = i510;
                                        int i512 = i32;
                                        i40 = i413;
                                        while (i40 > 0) {
                                            int iMin2 = Math.min(i33, i40);
                                            jArr16[i39] = j12;
                                            int i513 = i40;
                                            int i514 = iA * iMin2;
                                            iArr14[i39] = i514;
                                            iMax = Math.max(iMax, i514);
                                            long j18 = j11;
                                            jArr17[i39] = j18 * ((long) i37);
                                            iArr15[i39] = 1;
                                            j12 += (long) iArr14[i39];
                                            i37 += iMin2;
                                            i39++;
                                            iArr13 = iArr13;
                                            i40 = i513 - iMin2;
                                            j11 = j18;
                                        }
                                        int[] iArr110 = iArr13;
                                        int i515 = i511 + 1;
                                        i38 = i39;
                                        i16 = iMax;
                                        i36 = i515;
                                        iArr13 = iArr110;
                                        i32 = i512;
                                    }
                                    jArr5 = jArr17;
                                    j5 = j11 * ((long) i37);
                                    iArr2 = iArr15;
                                    iArr3 = iArr14;
                                    jArr6 = jArr16;
                                } else {
                                    jArr3 = new long[iB];
                                    iArrCopyOf = new int[iB];
                                    jArrCopyOf = new long[iB];
                                    int i516 = iS5;
                                    iArr = new int[iB];
                                    i6 = iS;
                                    i7 = i516;
                                    t70Var4 = t70Var;
                                    iS7 = iS6;
                                    i8 = iS4;
                                    iA2 = iS3;
                                    iS8 = iS2;
                                    j3 = j;
                                    j4 = j3;
                                    i9 = 0;
                                    i10 = 0;
                                    iA3 = 0;
                                    i11 = 0;
                                    i12 = 0;
                                    while (true) {
                                        if (i10 < iB) {
                                            i13 = i7;
                                            i14 = i6;
                                            jArr4 = jArr3;
                                            iArrCopyOf2 = iArr;
                                            iB = iB;
                                            break;
                                        }
                                        zA = true;
                                        while (i11 == 0) {
                                            zA = xa1Var.a();
                                            if (zA) {
                                                break;
                                                break;
                                            }
                                            int i517 = i7;
                                            long j19 = xa1Var.d;
                                            i11 = xa1Var.c;
                                            j4 = j19;
                                            i7 = i517;
                                            i6 = i6;
                                            iB = iB;
                                        }
                                        i17 = iB;
                                        i13 = i7;
                                        i14 = i6;
                                        if (!zA) {
                                            LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                                            long[] jArrCopyOf3 = Arrays.copyOf(jArr3, i10);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                                            iB = i10;
                                            iArrCopyOf2 = Arrays.copyOf(iArr, i10);
                                            jArr4 = jArrCopyOf3;
                                            break;
                                        }
                                        if (t70Var3 != null) {
                                            iS9 = i12;
                                            while (iS9 == 0) {
                                                iS9 = t70Var3.s();
                                                iA3 = t70Var3.a();
                                                i8--;
                                            }
                                            i12 = iS9 - 1;
                                        }
                                        jArr3[i10] = j4;
                                        iC = el1Var.c();
                                        iArrCopyOf[i10] = iC;
                                        if (iC > i9) {
                                            i9 = iC;
                                        }
                                        jArrCopyOf[i10] = j3 + ((long) iA3);
                                        if (t70Var4 == null) {
                                            i18 = 1;
                                        } else {
                                            i18 = 0;
                                        }
                                        iArr[i10] = i18;
                                        if (i10 == iS7) {
                                            iArr[i10] = 1;
                                            i7 = i13 - 1;
                                            if (i7 > 0) {
                                                t70Var4.getClass();
                                                iS7 = t70Var4.s() - 1;
                                            }
                                        } else {
                                            i7 = i13;
                                        }
                                        j3 += (long) iA2;
                                        iS8--;
                                        if (iS8 == 0) {
                                            i6 = i14;
                                        } else {
                                            i6 = i14;
                                        }
                                        j4 += (long) iArrCopyOf[i10];
                                        i11--;
                                        i10++;
                                        jArr3 = jArr3;
                                        iB = i17;
                                    }
                                    int[] iArr111 = iArrCopyOf;
                                    i15 = i11;
                                    long j110 = j3 + ((long) iA3);
                                    if (t70Var3 != null) {
                                        z4 = true;
                                        break;
                                    }
                                    while (true) {
                                        if (i8 > 0) {
                                            z4 = true;
                                            break;
                                        }
                                        if (t70Var3.s() != 0) {
                                            z4 = false;
                                            break;
                                        }
                                        t70Var3.a();
                                        i8--;
                                    }
                                    if (i13 == 0) {
                                        StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                        sb2.append(ry1Var2.a);
                                        sb2.append(": remainingSynchronizationSamples ");
                                        sb2.append(i13);
                                        sb2.append(", remainingSamplesAtTimestampDelta ");
                                        sb2.append(iS8);
                                        sb2.append(", remainingSamplesInChunk ");
                                        sb2.append(i15);
                                        sb2.append(", remainingTimestampDeltaChanges ");
                                        sb2.append(i14);
                                        sb2.append(", remainingSamplesAtTimestampOffset ");
                                        sb2.append(i12);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = Utils.Str.EMPTY_STRING;
                                        }
                                        sb2.append(str);
                                        LogInstrumentation.w("AtomParsers", sb2.toString());
                                    } else {
                                        StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                        sb3.append(ry1Var2.a);
                                        sb3.append(": remainingSynchronizationSamples ");
                                        sb3.append(i13);
                                        sb3.append(", remainingSamplesAtTimestampDelta ");
                                        sb3.append(iS8);
                                        sb3.append(", remainingSamplesInChunk ");
                                        sb3.append(i15);
                                        sb3.append(", remainingTimestampDeltaChanges ");
                                        sb3.append(i14);
                                        sb3.append(", remainingSamplesAtTimestampOffset ");
                                        sb3.append(i12);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = Utils.Str.EMPTY_STRING;
                                        }
                                        sb3.append(str);
                                        LogInstrumentation.w("AtomParsers", sb3.toString());
                                    }
                                    i16 = i9;
                                    jArr5 = jArrCopyOf;
                                    j5 = j110;
                                    jArr6 = jArr4;
                                    iArr2 = iArrCopyOf2;
                                    iArr3 = iArr111;
                                }
                                jF = up3.f(j5, 1000000L, ry1Var2.c);
                                jArr7 = ry1Var2.h;
                                if (jArr7 == null) {
                                    up3.o(jArr5, ry1Var2.c);
                                    xn3Var = new xn3(ry1Var2, jArr6, iArr3, i16, jArr5, iArr2, jF);
                                } else {
                                    jArr8 = jArr6;
                                    jArr9 = jArr5;
                                    if (jArr7.length == 1) {
                                        long[] jArr24 = ry1Var2.i;
                                        jArr24.getClass();
                                        j9 = jArr24[0];
                                        jF2 = up3.f(ry1Var2.h[0], ry1Var2.c, ry1Var2.d) + j9;
                                        int length2 = jArr9.length - 1;
                                        int iMax4 = Math.max(0, Math.min(4, length2));
                                        int iMax5 = Math.max(0, Math.min(jArr9.length - 4, length2));
                                        j10 = jArr9[0];
                                        if (j10 <= j9) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            jF3 = up3.f(j9 - j10, ry1Var2.f.z, ry1Var2.c);
                                            jF4 = up3.f(j5 - jF2, ry1Var2.f.z, ry1Var2.c);
                                            if (jF3 == j) {
                                                vxVar.a = (int) jF3;
                                                vxVar.b = (int) jF4;
                                                up3.o(jArr9, ry1Var2.c);
                                                xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                            } else {
                                                vxVar.a = (int) jF3;
                                                vxVar.b = (int) jF4;
                                                up3.o(jArr9, ry1Var2.c);
                                                xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                            }
                                        }
                                    }
                                    jArr10 = ry1Var2.h;
                                    if (jArr10.length == 1) {
                                        iArr4 = iArr3;
                                        iArr5 = iArr2;
                                        if (ry1Var2.b == 1) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        iArr6 = new int[jArr10.length];
                                        iArr7 = new int[jArr10.length];
                                        jArr11 = ry1Var2.i;
                                        jArr11.getClass();
                                        i19 = 0;
                                        i20 = 0;
                                        z6 = false;
                                        i21 = 0;
                                        while (true) {
                                            jArr12 = ry1Var2.h;
                                            iArr8 = iArr7;
                                            if (i19 >= jArr12.length) {
                                                break;
                                                break;
                                            }
                                            j8 = jArr11[i19];
                                            if (j8 != -1) {
                                                i28 = i19;
                                                long jF7 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                                iArr12 = iArr6;
                                                i29 = 1;
                                                iArr12[i28] = up3.s(jArr9, j8, true);
                                                iArr8[i28] = up3.d(jArr9, j8 + jF7, z5);
                                                while (true) {
                                                    i30 = iArr12[i28];
                                                    i31 = iArr8[i28];
                                                    if (i30 < i31) {
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr12[i28] = i30 + 1;
                                                    i29 = 1;
                                                }
                                                int i518 = (i31 - i30) + i20;
                                                if (i21 != i30) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z6 = z10 | z6;
                                                i21 = i31;
                                                i20 = i518;
                                            } else {
                                                iArr12 = iArr6;
                                                i28 = i19;
                                            }
                                            i19 = i28 + 1;
                                            jArr11 = jArr11;
                                            iArr7 = iArr8;
                                            iArr6 = iArr12;
                                        }
                                        iArr9 = iArr6;
                                        if (i20 != iB) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        z8 = z6 | z7;
                                        if (z8) {
                                            jArr13 = new long[i20];
                                        } else {
                                            jArr13 = jArr8;
                                        }
                                        if (z8) {
                                            iArr10 = new int[i20];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z8) {
                                            i22 = 0;
                                        } else {
                                            i22 = i16;
                                        }
                                        if (z8) {
                                            iArr11 = new int[i20];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr14 = new long[i20];
                                        i23 = i22;
                                        i24 = 0;
                                        i25 = 0;
                                        j6 = j;
                                        while (i24 < ry1Var2.h.length) {
                                            j7 = ry1Var2.i[i24];
                                            i26 = iArr9[i24];
                                            i27 = iArr8[i24];
                                            z9 = z8;
                                            if (z8) {
                                                int i519 = i27 - i26;
                                                System.arraycopy(jArr8, i26, jArr13, i25, i519);
                                                System.arraycopy(iArr4, i26, iArr10, i25, i519);
                                                System.arraycopy(iArr5, i26, iArr11, i25, i519);
                                            }
                                            int i64 = i23;
                                            while (i26 < i27) {
                                                long[] jArr25 = jArr13;
                                                int[] iArr112 = iArr10;
                                                int i65 = i24;
                                                int[] iArr113 = iArr11;
                                                long j111 = j;
                                                jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j111, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                                if (!z9) {
                                                }
                                                i25++;
                                                i26++;
                                                j = j111;
                                                jArr13 = jArr25;
                                                iArr10 = iArr112;
                                                iArr11 = iArr113;
                                                i24 = i65;
                                            }
                                            int i66 = i24;
                                            j6 += ry1Var2.h[i66];
                                            i23 = i64;
                                            z8 = z9;
                                            iArr10 = iArr10;
                                            iArr11 = iArr11;
                                            i24 = i66 + 1;
                                            jArr13 = jArr13;
                                        }
                                        xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                    } else {
                                        iArr4 = iArr3;
                                        iArr5 = iArr2;
                                        if (ry1Var2.b == 1) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        iArr6 = new int[jArr10.length];
                                        iArr7 = new int[jArr10.length];
                                        jArr11 = ry1Var2.i;
                                        jArr11.getClass();
                                        i19 = 0;
                                        i20 = 0;
                                        z6 = false;
                                        i21 = 0;
                                        while (true) {
                                            jArr12 = ry1Var2.h;
                                            iArr8 = iArr7;
                                            if (i19 >= jArr12.length) {
                                                break;
                                                break;
                                            }
                                            j8 = jArr11[i19];
                                            if (j8 != -1) {
                                                i28 = i19;
                                                long jF8 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                                iArr12 = iArr6;
                                                i29 = 1;
                                                iArr12[i28] = up3.s(jArr9, j8, true);
                                                iArr8[i28] = up3.d(jArr9, j8 + jF8, z5);
                                                while (true) {
                                                    i30 = iArr12[i28];
                                                    i31 = iArr8[i28];
                                                    if (i30 < i31) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr12[i28] = i30 + 1;
                                                    i29 = 1;
                                                }
                                                int i5110 = (i31 - i30) + i20;
                                                if (i21 != i30) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z6 = z10 | z6;
                                                i21 = i31;
                                                i20 = i5110;
                                            } else {
                                                iArr12 = iArr6;
                                                i28 = i19;
                                            }
                                            i19 = i28 + 1;
                                            jArr11 = jArr11;
                                            iArr7 = iArr8;
                                            iArr6 = iArr12;
                                        }
                                        iArr9 = iArr6;
                                        if (i20 != iB) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        z8 = z6 | z7;
                                        if (z8) {
                                            jArr13 = new long[i20];
                                        } else {
                                            jArr13 = jArr8;
                                        }
                                        if (z8) {
                                            iArr10 = new int[i20];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z8) {
                                            i22 = 0;
                                        } else {
                                            i22 = i16;
                                        }
                                        if (z8) {
                                            iArr11 = new int[i20];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr14 = new long[i20];
                                        i23 = i22;
                                        i24 = 0;
                                        i25 = 0;
                                        j6 = j;
                                        while (i24 < ry1Var2.h.length) {
                                            j7 = ry1Var2.i[i24];
                                            i26 = iArr9[i24];
                                            i27 = iArr8[i24];
                                            z9 = z8;
                                            if (z8) {
                                                int i5111 = i27 - i26;
                                                System.arraycopy(jArr8, i26, jArr13, i25, i5111);
                                                System.arraycopy(iArr4, i26, iArr10, i25, i5111);
                                                System.arraycopy(iArr5, i26, iArr11, i25, i5111);
                                            }
                                            int i67 = i23;
                                            while (i26 < i27) {
                                                long[] jArr26 = jArr13;
                                                int[] iArr114 = iArr10;
                                                int i68 = i24;
                                                int[] iArr115 = iArr11;
                                                long j112 = j;
                                                jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j112, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                                if (!z9) {
                                                }
                                                i25++;
                                                i26++;
                                                j = j112;
                                                jArr13 = jArr26;
                                                iArr10 = iArr114;
                                                iArr11 = iArr115;
                                                i24 = i68;
                                            }
                                            int i69 = i24;
                                            j6 += ry1Var2.h[i69];
                                            i23 = i67;
                                            z8 = z9;
                                            iArr10 = iArr10;
                                            iArr11 = iArr11;
                                            i24 = i69 + 1;
                                            jArr13 = jArr13;
                                        }
                                        xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                    }
                                    arrayList = arrayList;
                                    arrayList.add(xn3Var);
                                }
                            }
                            arrayList.add(xn3Var);
                        }
                        i41 = i2 + 1;
                        arrayList = arrayList;
                    } else {
                        i4 = i;
                    }
                    jArr = null;
                    jArr2 = null;
                    if (yu1VarD.b == null) {
                        i5 = 1937007212;
                        ry1Var = new ry1(iA6, i4, ((Long) pairCreate2.first).longValue(), jQ2, jF5, yu1VarD.b, yu1VarD.d, yu1VarD.c, jArr, jArr2);
                    }
                    ry1Var2 = (ry1) v2Var.a(ry1Var);
                    if (ry1Var2 != null) {
                        ng0 ng0VarB8 = ng0Var2.b(1835297121);
                        ng0VarB8.getClass();
                        ng0 ng0VarB9 = ng0VarB8.b(1835626086);
                        ng0VarB9.getClass();
                        ng0VarB = ng0VarB9.b(i5);
                        ng0VarB.getClass();
                        ar0VarC = ng0VarB.c(1937011578);
                        if (ar0VarC != null) {
                            af2Var = new k52(ar0VarC, ry1Var2.f);
                        } else {
                            ar0VarC2 = ng0VarB.c(1937013298);
                            if (ar0VarC2 == null) {
                                throw new z11("Track has no sample table size information", null, true, 1);
                            }
                            af2Var = new af2(ar0VarC2);
                        }
                        iB = af2Var.b();
                        if (iB == 0) {
                            xn3Var = new xn3(ry1Var2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                        } else {
                            ar0VarC3 = ng0VarB.c(1937007471);
                            if (ar0VarC3 == null) {
                                ar0VarC3 = ng0VarB.c(1668232756);
                                ar0VarC3.getClass();
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            t70 t70Var13 = ar0VarC3.b;
                            ar0 ar0VarC14 = ng0VarB.c(1937011555);
                            ar0VarC14.getClass();
                            t70 t70Var14 = ar0VarC14.b;
                            ar0 ar0VarC15 = ng0VarB.c(1937011827);
                            ar0VarC15.getClass();
                            t70 t70Var15 = ar0VarC15.b;
                            ar0VarC4 = ng0VarB.c(1937011571);
                            if (ar0VarC4 != null) {
                                t70Var = ar0VarC4.b;
                            } else {
                                t70Var = null;
                            }
                            ar0VarC5 = ng0VarB.c(1668576371);
                            if (ar0VarC5 != null) {
                                t70Var2 = ar0VarC5.b;
                            } else {
                                t70Var2 = null;
                            }
                            xa1Var = new xa1(t70Var14, t70Var13, z2);
                            t70Var15.l(12);
                            iS = t70Var15.s() - 1;
                            iS2 = t70Var15.s();
                            iS3 = t70Var15.s();
                            if (t70Var2 != null) {
                                t70Var2.l(12);
                                iS4 = t70Var2.s();
                            } else {
                                iS4 = 0;
                            }
                            if (t70Var != null) {
                                t70Var.l(12);
                                iS5 = t70Var.s();
                                if (iS5 > 0) {
                                    iS6 = t70Var.s() - 1;
                                } else {
                                    t70Var = null;
                                }
                                iA = af2Var.a();
                                t70Var3 = t70Var2;
                                String str4 = ry1Var2.f.l;
                                el1Var = af2Var;
                                if (iA == -1) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    i32 = xa1Var.a;
                                    jArr15 = new long[i32];
                                    iArr13 = new int[i32];
                                    while (xa1Var.a()) {
                                        int i414 = xa1Var.b;
                                        jArr15[i414] = xa1Var.d;
                                        iArr13[i414] = xa1Var.c;
                                    }
                                    j11 = iS3;
                                    i33 = ConstantsKt.DEFAULT_BUFFER_SIZE / iA;
                                    i35 = 0;
                                    while (i34 < i32) {
                                        int i415 = iArr13[i34];
                                        int i416 = up3.a;
                                        i35 += ((i415 + i33) - 1) / i33;
                                    }
                                    jArr16 = new long[i35];
                                    iArr14 = new int[i35];
                                    jArr17 = new long[i35];
                                    iArr15 = new int[i35];
                                    i36 = 0;
                                    i37 = 0;
                                    i16 = 0;
                                    i38 = 0;
                                    while (i36 < i32) {
                                        int i417 = iArr13[i36];
                                        j12 = jArr15[i36];
                                        int i5112 = i38;
                                        int i5113 = i36;
                                        iMax = i16;
                                        i39 = i5112;
                                        int i5114 = i32;
                                        i40 = i417;
                                        while (i40 > 0) {
                                            int iMin3 = Math.min(i33, i40);
                                            jArr16[i39] = j12;
                                            int i5115 = i40;
                                            int i5116 = iA * iMin3;
                                            iArr14[i39] = i5116;
                                            iMax = Math.max(iMax, i5116);
                                            long j113 = j11;
                                            jArr17[i39] = j113 * ((long) i37);
                                            iArr15[i39] = 1;
                                            j12 += (long) iArr14[i39];
                                            i37 += iMin3;
                                            i39++;
                                            iArr13 = iArr13;
                                            i40 = i5115 - iMin3;
                                            j11 = j113;
                                        }
                                        int[] iArr116 = iArr13;
                                        int i5117 = i5113 + 1;
                                        i38 = i39;
                                        i16 = iMax;
                                        i36 = i5117;
                                        iArr13 = iArr116;
                                        i32 = i5114;
                                    }
                                    jArr5 = jArr17;
                                    j5 = j11 * ((long) i37);
                                    iArr2 = iArr15;
                                    iArr3 = iArr14;
                                    jArr6 = jArr16;
                                } else {
                                    jArr3 = new long[iB];
                                    iArrCopyOf = new int[iB];
                                    jArrCopyOf = new long[iB];
                                    int i5118 = iS5;
                                    iArr = new int[iB];
                                    i6 = iS;
                                    i7 = i5118;
                                    t70Var4 = t70Var;
                                    iS7 = iS6;
                                    i8 = iS4;
                                    iA2 = iS3;
                                    iS8 = iS2;
                                    j3 = j;
                                    j4 = j3;
                                    i9 = 0;
                                    i10 = 0;
                                    iA3 = 0;
                                    i11 = 0;
                                    i12 = 0;
                                    while (true) {
                                        if (i10 < iB) {
                                            i13 = i7;
                                            i14 = i6;
                                            jArr4 = jArr3;
                                            iArrCopyOf2 = iArr;
                                            iB = iB;
                                            break;
                                        }
                                        zA = true;
                                        while (i11 == 0) {
                                            zA = xa1Var.a();
                                            if (zA) {
                                                break;
                                                break;
                                            }
                                            int i5119 = i7;
                                            long j114 = xa1Var.d;
                                            i11 = xa1Var.c;
                                            j4 = j114;
                                            i7 = i5119;
                                            i6 = i6;
                                            iB = iB;
                                        }
                                        i17 = iB;
                                        i13 = i7;
                                        i14 = i6;
                                        if (!zA) {
                                            LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                                            long[] jArrCopyOf4 = Arrays.copyOf(jArr3, i10);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                                            iB = i10;
                                            iArrCopyOf2 = Arrays.copyOf(iArr, i10);
                                            jArr4 = jArrCopyOf4;
                                            break;
                                        }
                                        if (t70Var3 != null) {
                                            iS9 = i12;
                                            while (iS9 == 0) {
                                                iS9 = t70Var3.s();
                                                iA3 = t70Var3.a();
                                                i8--;
                                            }
                                            i12 = iS9 - 1;
                                        }
                                        jArr3[i10] = j4;
                                        iC = el1Var.c();
                                        iArrCopyOf[i10] = iC;
                                        if (iC > i9) {
                                            i9 = iC;
                                        }
                                        jArrCopyOf[i10] = j3 + ((long) iA3);
                                        if (t70Var4 == null) {
                                            i18 = 1;
                                        } else {
                                            i18 = 0;
                                        }
                                        iArr[i10] = i18;
                                        if (i10 == iS7) {
                                            iArr[i10] = 1;
                                            i7 = i13 - 1;
                                            if (i7 > 0) {
                                                t70Var4.getClass();
                                                iS7 = t70Var4.s() - 1;
                                            }
                                        } else {
                                            i7 = i13;
                                        }
                                        j3 += (long) iA2;
                                        iS8--;
                                        if (iS8 == 0) {
                                            i6 = i14;
                                        } else {
                                            i6 = i14;
                                        }
                                        j4 += (long) iArrCopyOf[i10];
                                        i11--;
                                        i10++;
                                        jArr3 = jArr3;
                                        iB = i17;
                                    }
                                    int[] iArr117 = iArrCopyOf;
                                    i15 = i11;
                                    long j115 = j3 + ((long) iA3);
                                    if (t70Var3 != null) {
                                        z4 = true;
                                        break;
                                    }
                                    while (true) {
                                        if (i8 > 0) {
                                            z4 = true;
                                            break;
                                        }
                                        if (t70Var3.s() != 0) {
                                            z4 = false;
                                            break;
                                        }
                                        t70Var3.a();
                                        i8--;
                                    }
                                    if (i13 == 0) {
                                        StringBuilder sb4 = new StringBuilder("Inconsistent stbl box for track ");
                                        sb4.append(ry1Var2.a);
                                        sb4.append(": remainingSynchronizationSamples ");
                                        sb4.append(i13);
                                        sb4.append(", remainingSamplesAtTimestampDelta ");
                                        sb4.append(iS8);
                                        sb4.append(", remainingSamplesInChunk ");
                                        sb4.append(i15);
                                        sb4.append(", remainingTimestampDeltaChanges ");
                                        sb4.append(i14);
                                        sb4.append(", remainingSamplesAtTimestampOffset ");
                                        sb4.append(i12);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = Utils.Str.EMPTY_STRING;
                                        }
                                        sb4.append(str);
                                        LogInstrumentation.w("AtomParsers", sb4.toString());
                                    } else {
                                        StringBuilder sb5 = new StringBuilder("Inconsistent stbl box for track ");
                                        sb5.append(ry1Var2.a);
                                        sb5.append(": remainingSynchronizationSamples ");
                                        sb5.append(i13);
                                        sb5.append(", remainingSamplesAtTimestampDelta ");
                                        sb5.append(iS8);
                                        sb5.append(", remainingSamplesInChunk ");
                                        sb5.append(i15);
                                        sb5.append(", remainingTimestampDeltaChanges ");
                                        sb5.append(i14);
                                        sb5.append(", remainingSamplesAtTimestampOffset ");
                                        sb5.append(i12);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = Utils.Str.EMPTY_STRING;
                                        }
                                        sb5.append(str);
                                        LogInstrumentation.w("AtomParsers", sb5.toString());
                                    }
                                    i16 = i9;
                                    jArr5 = jArrCopyOf;
                                    j5 = j115;
                                    jArr6 = jArr4;
                                    iArr2 = iArrCopyOf2;
                                    iArr3 = iArr117;
                                }
                                jF = up3.f(j5, 1000000L, ry1Var2.c);
                                jArr7 = ry1Var2.h;
                                if (jArr7 == null) {
                                    up3.o(jArr5, ry1Var2.c);
                                    xn3Var = new xn3(ry1Var2, jArr6, iArr3, i16, jArr5, iArr2, jF);
                                } else {
                                    jArr8 = jArr6;
                                    jArr9 = jArr5;
                                    if (jArr7.length == 1) {
                                        long[] jArr27 = ry1Var2.i;
                                        jArr27.getClass();
                                        j9 = jArr27[0];
                                        jF2 = up3.f(ry1Var2.h[0], ry1Var2.c, ry1Var2.d) + j9;
                                        int length3 = jArr9.length - 1;
                                        int iMax6 = Math.max(0, Math.min(4, length3));
                                        int iMax7 = Math.max(0, Math.min(jArr9.length - 4, length3));
                                        j10 = jArr9[0];
                                        if (j10 <= j9) {
                                            z11 = false;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            jF3 = up3.f(j9 - j10, ry1Var2.f.z, ry1Var2.c);
                                            jF4 = up3.f(j5 - jF2, ry1Var2.f.z, ry1Var2.c);
                                            if (jF3 == j) {
                                                vxVar.a = (int) jF3;
                                                vxVar.b = (int) jF4;
                                                up3.o(jArr9, ry1Var2.c);
                                                xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                            } else {
                                                vxVar.a = (int) jF3;
                                                vxVar.b = (int) jF4;
                                                up3.o(jArr9, ry1Var2.c);
                                                xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                            }
                                        }
                                    }
                                    jArr10 = ry1Var2.h;
                                    if (jArr10.length == 1) {
                                        iArr4 = iArr3;
                                        iArr5 = iArr2;
                                        if (ry1Var2.b == 1) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        iArr6 = new int[jArr10.length];
                                        iArr7 = new int[jArr10.length];
                                        jArr11 = ry1Var2.i;
                                        jArr11.getClass();
                                        i19 = 0;
                                        i20 = 0;
                                        z6 = false;
                                        i21 = 0;
                                        while (true) {
                                            jArr12 = ry1Var2.h;
                                            iArr8 = iArr7;
                                            if (i19 >= jArr12.length) {
                                                break;
                                                break;
                                            }
                                            j8 = jArr11[i19];
                                            if (j8 != -1) {
                                                i28 = i19;
                                                long jF9 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                                iArr12 = iArr6;
                                                i29 = 1;
                                                iArr12[i28] = up3.s(jArr9, j8, true);
                                                iArr8[i28] = up3.d(jArr9, j8 + jF9, z5);
                                                while (true) {
                                                    i30 = iArr12[i28];
                                                    i31 = iArr8[i28];
                                                    if (i30 < i31) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr12[i28] = i30 + 1;
                                                    i29 = 1;
                                                }
                                                int i51110 = (i31 - i30) + i20;
                                                if (i21 != i30) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z6 = z10 | z6;
                                                i21 = i31;
                                                i20 = i51110;
                                            } else {
                                                iArr12 = iArr6;
                                                i28 = i19;
                                            }
                                            i19 = i28 + 1;
                                            jArr11 = jArr11;
                                            iArr7 = iArr8;
                                            iArr6 = iArr12;
                                        }
                                        iArr9 = iArr6;
                                        if (i20 != iB) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        z8 = z6 | z7;
                                        if (z8) {
                                            jArr13 = new long[i20];
                                        } else {
                                            jArr13 = jArr8;
                                        }
                                        if (z8) {
                                            iArr10 = new int[i20];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z8) {
                                            i22 = 0;
                                        } else {
                                            i22 = i16;
                                        }
                                        if (z8) {
                                            iArr11 = new int[i20];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr14 = new long[i20];
                                        i23 = i22;
                                        i24 = 0;
                                        i25 = 0;
                                        j6 = j;
                                        while (i24 < ry1Var2.h.length) {
                                            j7 = ry1Var2.i[i24];
                                            i26 = iArr9[i24];
                                            i27 = iArr8[i24];
                                            z9 = z8;
                                            if (z8) {
                                                int i51111 = i27 - i26;
                                                System.arraycopy(jArr8, i26, jArr13, i25, i51111);
                                                System.arraycopy(iArr4, i26, iArr10, i25, i51111);
                                                System.arraycopy(iArr5, i26, iArr11, i25, i51111);
                                            }
                                            int i610 = i23;
                                            while (i26 < i27) {
                                                long[] jArr28 = jArr13;
                                                int[] iArr118 = iArr10;
                                                int i611 = i24;
                                                int[] iArr119 = iArr11;
                                                long j116 = j;
                                                jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j116, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                                if (!z9) {
                                                }
                                                i25++;
                                                i26++;
                                                j = j116;
                                                jArr13 = jArr28;
                                                iArr10 = iArr118;
                                                iArr11 = iArr119;
                                                i24 = i611;
                                            }
                                            int i612 = i24;
                                            j6 += ry1Var2.h[i612];
                                            i23 = i610;
                                            z8 = z9;
                                            iArr10 = iArr10;
                                            iArr11 = iArr11;
                                            i24 = i612 + 1;
                                            jArr13 = jArr13;
                                        }
                                        xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                    } else {
                                        iArr4 = iArr3;
                                        iArr5 = iArr2;
                                        if (ry1Var2.b == 1) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        iArr6 = new int[jArr10.length];
                                        iArr7 = new int[jArr10.length];
                                        jArr11 = ry1Var2.i;
                                        jArr11.getClass();
                                        i19 = 0;
                                        i20 = 0;
                                        z6 = false;
                                        i21 = 0;
                                        while (true) {
                                            jArr12 = ry1Var2.h;
                                            iArr8 = iArr7;
                                            if (i19 >= jArr12.length) {
                                                break;
                                                break;
                                            }
                                            j8 = jArr11[i19];
                                            if (j8 != -1) {
                                                i28 = i19;
                                                long jF10 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                                iArr12 = iArr6;
                                                i29 = 1;
                                                iArr12[i28] = up3.s(jArr9, j8, true);
                                                iArr8[i28] = up3.d(jArr9, j8 + jF10, z5);
                                                while (true) {
                                                    i30 = iArr12[i28];
                                                    i31 = iArr8[i28];
                                                    if (i30 < i31) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr12[i28] = i30 + 1;
                                                    i29 = 1;
                                                }
                                                int i51112 = (i31 - i30) + i20;
                                                if (i21 != i30) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z6 = z10 | z6;
                                                i21 = i31;
                                                i20 = i51112;
                                            } else {
                                                iArr12 = iArr6;
                                                i28 = i19;
                                            }
                                            i19 = i28 + 1;
                                            jArr11 = jArr11;
                                            iArr7 = iArr8;
                                            iArr6 = iArr12;
                                        }
                                        iArr9 = iArr6;
                                        if (i20 != iB) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        z8 = z6 | z7;
                                        if (z8) {
                                            jArr13 = new long[i20];
                                        } else {
                                            jArr13 = jArr8;
                                        }
                                        if (z8) {
                                            iArr10 = new int[i20];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z8) {
                                            i22 = 0;
                                        } else {
                                            i22 = i16;
                                        }
                                        if (z8) {
                                            iArr11 = new int[i20];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr14 = new long[i20];
                                        i23 = i22;
                                        i24 = 0;
                                        i25 = 0;
                                        j6 = j;
                                        while (i24 < ry1Var2.h.length) {
                                            j7 = ry1Var2.i[i24];
                                            i26 = iArr9[i24];
                                            i27 = iArr8[i24];
                                            z9 = z8;
                                            if (z8) {
                                                int i51113 = i27 - i26;
                                                System.arraycopy(jArr8, i26, jArr13, i25, i51113);
                                                System.arraycopy(iArr4, i26, iArr10, i25, i51113);
                                                System.arraycopy(iArr5, i26, iArr11, i25, i51113);
                                            }
                                            int i613 = i23;
                                            while (i26 < i27) {
                                                long[] jArr29 = jArr13;
                                                int[] iArr1110 = iArr10;
                                                int i614 = i24;
                                                int[] iArr1111 = iArr11;
                                                long j117 = j;
                                                jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j117, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                                if (!z9) {
                                                }
                                                i25++;
                                                i26++;
                                                j = j117;
                                                jArr13 = jArr29;
                                                iArr10 = iArr1110;
                                                iArr11 = iArr1111;
                                                i24 = i614;
                                            }
                                            int i615 = i24;
                                            j6 += ry1Var2.h[i615];
                                            i23 = i613;
                                            z8 = z9;
                                            iArr10 = iArr10;
                                            iArr11 = iArr11;
                                            i24 = i615 + 1;
                                            jArr13 = jArr13;
                                        }
                                        xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                    }
                                    arrayList = arrayList;
                                    arrayList.add(xn3Var);
                                }
                            } else {
                                iS5 = 0;
                            }
                            iS6 = -1;
                            iA = af2Var.a();
                            t70Var3 = t70Var2;
                            String str5 = ry1Var2.f.l;
                            el1Var = af2Var;
                            if (iA == -1) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                i32 = xa1Var.a;
                                jArr15 = new long[i32];
                                iArr13 = new int[i32];
                                while (xa1Var.a()) {
                                    int i418 = xa1Var.b;
                                    jArr15[i418] = xa1Var.d;
                                    iArr13[i418] = xa1Var.c;
                                }
                                j11 = iS3;
                                i33 = ConstantsKt.DEFAULT_BUFFER_SIZE / iA;
                                i35 = 0;
                                while (i34 < i32) {
                                    int i419 = iArr13[i34];
                                    int i4110 = up3.a;
                                    i35 += ((i419 + i33) - 1) / i33;
                                }
                                jArr16 = new long[i35];
                                iArr14 = new int[i35];
                                jArr17 = new long[i35];
                                iArr15 = new int[i35];
                                i36 = 0;
                                i37 = 0;
                                i16 = 0;
                                i38 = 0;
                                while (i36 < i32) {
                                    int i4111 = iArr13[i36];
                                    j12 = jArr15[i36];
                                    int i51114 = i38;
                                    int i51115 = i36;
                                    iMax = i16;
                                    i39 = i51114;
                                    int i51116 = i32;
                                    i40 = i4111;
                                    while (i40 > 0) {
                                        int iMin4 = Math.min(i33, i40);
                                        jArr16[i39] = j12;
                                        int i51117 = i40;
                                        int i51118 = iA * iMin4;
                                        iArr14[i39] = i51118;
                                        iMax = Math.max(iMax, i51118);
                                        long j118 = j11;
                                        jArr17[i39] = j118 * ((long) i37);
                                        iArr15[i39] = 1;
                                        j12 += (long) iArr14[i39];
                                        i37 += iMin4;
                                        i39++;
                                        iArr13 = iArr13;
                                        i40 = i51117 - iMin4;
                                        j11 = j118;
                                    }
                                    int[] iArr1112 = iArr13;
                                    int i51119 = i51115 + 1;
                                    i38 = i39;
                                    i16 = iMax;
                                    i36 = i51119;
                                    iArr13 = iArr1112;
                                    i32 = i51116;
                                }
                                jArr5 = jArr17;
                                j5 = j11 * ((long) i37);
                                iArr2 = iArr15;
                                iArr3 = iArr14;
                                jArr6 = jArr16;
                            } else {
                                jArr3 = new long[iB];
                                iArrCopyOf = new int[iB];
                                jArrCopyOf = new long[iB];
                                int i51120 = iS5;
                                iArr = new int[iB];
                                i6 = iS;
                                i7 = i51120;
                                t70Var4 = t70Var;
                                iS7 = iS6;
                                i8 = iS4;
                                iA2 = iS3;
                                iS8 = iS2;
                                j3 = j;
                                j4 = j3;
                                i9 = 0;
                                i10 = 0;
                                iA3 = 0;
                                i11 = 0;
                                i12 = 0;
                                while (true) {
                                    if (i10 < iB) {
                                        i13 = i7;
                                        i14 = i6;
                                        jArr4 = jArr3;
                                        iArrCopyOf2 = iArr;
                                        iB = iB;
                                        break;
                                    }
                                    zA = true;
                                    while (i11 == 0) {
                                        zA = xa1Var.a();
                                        if (zA) {
                                            break;
                                            break;
                                        }
                                        int i51121 = i7;
                                        long j119 = xa1Var.d;
                                        i11 = xa1Var.c;
                                        j4 = j119;
                                        i7 = i51121;
                                        i6 = i6;
                                        iB = iB;
                                    }
                                    i17 = iB;
                                    i13 = i7;
                                    i14 = i6;
                                    if (!zA) {
                                        LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                                        long[] jArrCopyOf5 = Arrays.copyOf(jArr3, i10);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                                        iB = i10;
                                        iArrCopyOf2 = Arrays.copyOf(iArr, i10);
                                        jArr4 = jArrCopyOf5;
                                        break;
                                    }
                                    if (t70Var3 != null) {
                                        iS9 = i12;
                                        while (iS9 == 0) {
                                            iS9 = t70Var3.s();
                                            iA3 = t70Var3.a();
                                            i8--;
                                        }
                                        i12 = iS9 - 1;
                                    }
                                    jArr3[i10] = j4;
                                    iC = el1Var.c();
                                    iArrCopyOf[i10] = iC;
                                    if (iC > i9) {
                                        i9 = iC;
                                    }
                                    jArrCopyOf[i10] = j3 + ((long) iA3);
                                    if (t70Var4 == null) {
                                        i18 = 1;
                                    } else {
                                        i18 = 0;
                                    }
                                    iArr[i10] = i18;
                                    if (i10 == iS7) {
                                        iArr[i10] = 1;
                                        i7 = i13 - 1;
                                        if (i7 > 0) {
                                            t70Var4.getClass();
                                            iS7 = t70Var4.s() - 1;
                                        }
                                    } else {
                                        i7 = i13;
                                    }
                                    j3 += (long) iA2;
                                    iS8--;
                                    if (iS8 == 0) {
                                        i6 = i14;
                                    } else {
                                        i6 = i14;
                                    }
                                    j4 += (long) iArrCopyOf[i10];
                                    i11--;
                                    i10++;
                                    jArr3 = jArr3;
                                    iB = i17;
                                }
                                int[] iArr1113 = iArrCopyOf;
                                i15 = i11;
                                long j1110 = j3 + ((long) iA3);
                                if (t70Var3 != null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i8 > 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (t70Var3.s() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    t70Var3.a();
                                    i8--;
                                }
                                if (i13 == 0) {
                                    StringBuilder sb6 = new StringBuilder("Inconsistent stbl box for track ");
                                    sb6.append(ry1Var2.a);
                                    sb6.append(": remainingSynchronizationSamples ");
                                    sb6.append(i13);
                                    sb6.append(", remainingSamplesAtTimestampDelta ");
                                    sb6.append(iS8);
                                    sb6.append(", remainingSamplesInChunk ");
                                    sb6.append(i15);
                                    sb6.append(", remainingTimestampDeltaChanges ");
                                    sb6.append(i14);
                                    sb6.append(", remainingSamplesAtTimestampOffset ");
                                    sb6.append(i12);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = Utils.Str.EMPTY_STRING;
                                    }
                                    sb6.append(str);
                                    LogInstrumentation.w("AtomParsers", sb6.toString());
                                } else {
                                    StringBuilder sb7 = new StringBuilder("Inconsistent stbl box for track ");
                                    sb7.append(ry1Var2.a);
                                    sb7.append(": remainingSynchronizationSamples ");
                                    sb7.append(i13);
                                    sb7.append(", remainingSamplesAtTimestampDelta ");
                                    sb7.append(iS8);
                                    sb7.append(", remainingSamplesInChunk ");
                                    sb7.append(i15);
                                    sb7.append(", remainingTimestampDeltaChanges ");
                                    sb7.append(i14);
                                    sb7.append(", remainingSamplesAtTimestampOffset ");
                                    sb7.append(i12);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = Utils.Str.EMPTY_STRING;
                                    }
                                    sb7.append(str);
                                    LogInstrumentation.w("AtomParsers", sb7.toString());
                                }
                                i16 = i9;
                                jArr5 = jArrCopyOf;
                                j5 = j1110;
                                jArr6 = jArr4;
                                iArr2 = iArrCopyOf2;
                                iArr3 = iArr1113;
                            }
                            jF = up3.f(j5, 1000000L, ry1Var2.c);
                            jArr7 = ry1Var2.h;
                            if (jArr7 == null) {
                                up3.o(jArr5, ry1Var2.c);
                                xn3Var = new xn3(ry1Var2, jArr6, iArr3, i16, jArr5, iArr2, jF);
                            } else {
                                jArr8 = jArr6;
                                jArr9 = jArr5;
                                if (jArr7.length == 1) {
                                    long[] jArr210 = ry1Var2.i;
                                    jArr210.getClass();
                                    j9 = jArr210[0];
                                    jF2 = up3.f(ry1Var2.h[0], ry1Var2.c, ry1Var2.d) + j9;
                                    int length4 = jArr9.length - 1;
                                    int iMax8 = Math.max(0, Math.min(4, length4));
                                    int iMax9 = Math.max(0, Math.min(jArr9.length - 4, length4));
                                    j10 = jArr9[0];
                                    if (j10 <= j9) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        jF3 = up3.f(j9 - j10, ry1Var2.f.z, ry1Var2.c);
                                        jF4 = up3.f(j5 - jF2, ry1Var2.f.z, ry1Var2.c);
                                        if (jF3 == j) {
                                            vxVar.a = (int) jF3;
                                            vxVar.b = (int) jF4;
                                            up3.o(jArr9, ry1Var2.c);
                                            xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                        } else {
                                            vxVar.a = (int) jF3;
                                            vxVar.b = (int) jF4;
                                            up3.o(jArr9, ry1Var2.c);
                                            xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                        }
                                    }
                                }
                                jArr10 = ry1Var2.h;
                                if (jArr10.length == 1) {
                                    iArr4 = iArr3;
                                    iArr5 = iArr2;
                                    if (ry1Var2.b == 1) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr6 = new int[jArr10.length];
                                    iArr7 = new int[jArr10.length];
                                    jArr11 = ry1Var2.i;
                                    jArr11.getClass();
                                    i19 = 0;
                                    i20 = 0;
                                    z6 = false;
                                    i21 = 0;
                                    while (true) {
                                        jArr12 = ry1Var2.h;
                                        iArr8 = iArr7;
                                        if (i19 >= jArr12.length) {
                                            break;
                                            break;
                                        }
                                        j8 = jArr11[i19];
                                        if (j8 != -1) {
                                            i28 = i19;
                                            long jF11 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                            iArr12 = iArr6;
                                            i29 = 1;
                                            iArr12[i28] = up3.s(jArr9, j8, true);
                                            iArr8[i28] = up3.d(jArr9, j8 + jF11, z5);
                                            while (true) {
                                                i30 = iArr12[i28];
                                                i31 = iArr8[i28];
                                                if (i30 < i31) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr12[i28] = i30 + 1;
                                                i29 = 1;
                                            }
                                            int i511110 = (i31 - i30) + i20;
                                            if (i21 != i30) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            z6 = z10 | z6;
                                            i21 = i31;
                                            i20 = i511110;
                                        } else {
                                            iArr12 = iArr6;
                                            i28 = i19;
                                        }
                                        i19 = i28 + 1;
                                        jArr11 = jArr11;
                                        iArr7 = iArr8;
                                        iArr6 = iArr12;
                                    }
                                    iArr9 = iArr6;
                                    if (i20 != iB) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z6 | z7;
                                    if (z8) {
                                        jArr13 = new long[i20];
                                    } else {
                                        jArr13 = jArr8;
                                    }
                                    if (z8) {
                                        iArr10 = new int[i20];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z8) {
                                        i22 = 0;
                                    } else {
                                        i22 = i16;
                                    }
                                    if (z8) {
                                        iArr11 = new int[i20];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr14 = new long[i20];
                                    i23 = i22;
                                    i24 = 0;
                                    i25 = 0;
                                    j6 = j;
                                    while (i24 < ry1Var2.h.length) {
                                        j7 = ry1Var2.i[i24];
                                        i26 = iArr9[i24];
                                        i27 = iArr8[i24];
                                        z9 = z8;
                                        if (z8) {
                                            int i511111 = i27 - i26;
                                            System.arraycopy(jArr8, i26, jArr13, i25, i511111);
                                            System.arraycopy(iArr4, i26, iArr10, i25, i511111);
                                            System.arraycopy(iArr5, i26, iArr11, i25, i511111);
                                        }
                                        int i616 = i23;
                                        while (i26 < i27) {
                                            long[] jArr211 = jArr13;
                                            int[] iArr1114 = iArr10;
                                            int i617 = i24;
                                            int[] iArr1115 = iArr11;
                                            long j1111 = j;
                                            jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j1111, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                            if (!z9) {
                                            }
                                            i25++;
                                            i26++;
                                            j = j1111;
                                            jArr13 = jArr211;
                                            iArr10 = iArr1114;
                                            iArr11 = iArr1115;
                                            i24 = i617;
                                        }
                                        int i618 = i24;
                                        j6 += ry1Var2.h[i618];
                                        i23 = i616;
                                        z8 = z9;
                                        iArr10 = iArr10;
                                        iArr11 = iArr11;
                                        i24 = i618 + 1;
                                        jArr13 = jArr13;
                                    }
                                    xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                } else {
                                    iArr4 = iArr3;
                                    iArr5 = iArr2;
                                    if (ry1Var2.b == 1) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr6 = new int[jArr10.length];
                                    iArr7 = new int[jArr10.length];
                                    jArr11 = ry1Var2.i;
                                    jArr11.getClass();
                                    i19 = 0;
                                    i20 = 0;
                                    z6 = false;
                                    i21 = 0;
                                    while (true) {
                                        jArr12 = ry1Var2.h;
                                        iArr8 = iArr7;
                                        if (i19 >= jArr12.length) {
                                            break;
                                            break;
                                        }
                                        j8 = jArr11[i19];
                                        if (j8 != -1) {
                                            i28 = i19;
                                            long jF12 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                            iArr12 = iArr6;
                                            i29 = 1;
                                            iArr12[i28] = up3.s(jArr9, j8, true);
                                            iArr8[i28] = up3.d(jArr9, j8 + jF12, z5);
                                            while (true) {
                                                i30 = iArr12[i28];
                                                i31 = iArr8[i28];
                                                if (i30 < i31) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr12[i28] = i30 + 1;
                                                i29 = 1;
                                            }
                                            int i511112 = (i31 - i30) + i20;
                                            if (i21 != i30) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            z6 = z10 | z6;
                                            i21 = i31;
                                            i20 = i511112;
                                        } else {
                                            iArr12 = iArr6;
                                            i28 = i19;
                                        }
                                        i19 = i28 + 1;
                                        jArr11 = jArr11;
                                        iArr7 = iArr8;
                                        iArr6 = iArr12;
                                    }
                                    iArr9 = iArr6;
                                    if (i20 != iB) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z6 | z7;
                                    if (z8) {
                                        jArr13 = new long[i20];
                                    } else {
                                        jArr13 = jArr8;
                                    }
                                    if (z8) {
                                        iArr10 = new int[i20];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z8) {
                                        i22 = 0;
                                    } else {
                                        i22 = i16;
                                    }
                                    if (z8) {
                                        iArr11 = new int[i20];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr14 = new long[i20];
                                    i23 = i22;
                                    i24 = 0;
                                    i25 = 0;
                                    j6 = j;
                                    while (i24 < ry1Var2.h.length) {
                                        j7 = ry1Var2.i[i24];
                                        i26 = iArr9[i24];
                                        i27 = iArr8[i24];
                                        z9 = z8;
                                        if (z8) {
                                            int i511113 = i27 - i26;
                                            System.arraycopy(jArr8, i26, jArr13, i25, i511113);
                                            System.arraycopy(iArr4, i26, iArr10, i25, i511113);
                                            System.arraycopy(iArr5, i26, iArr11, i25, i511113);
                                        }
                                        int i619 = i23;
                                        while (i26 < i27) {
                                            long[] jArr212 = jArr13;
                                            int[] iArr1116 = iArr10;
                                            int i6110 = i24;
                                            int[] iArr1117 = iArr11;
                                            long j1112 = j;
                                            jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j1112, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                            if (!z9) {
                                            }
                                            i25++;
                                            i26++;
                                            j = j1112;
                                            jArr13 = jArr212;
                                            iArr10 = iArr1116;
                                            iArr11 = iArr1117;
                                            i24 = i6110;
                                        }
                                        int i6111 = i24;
                                        j6 += ry1Var2.h[i6111];
                                        i23 = i619;
                                        z8 = z9;
                                        iArr10 = iArr10;
                                        iArr11 = iArr11;
                                        i24 = i6111 + 1;
                                        jArr13 = jArr13;
                                    }
                                    xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                }
                                arrayList = arrayList;
                                arrayList.add(xn3Var);
                            }
                        }
                        arrayList.add(xn3Var);
                    }
                    i41 = i2 + 1;
                    arrayList = arrayList;
                }
                i5 = 1937007212;
                ry1Var = null;
                ry1Var2 = (ry1) v2Var.a(ry1Var);
                if (ry1Var2 != null) {
                    ng0 ng0VarB10 = ng0Var2.b(1835297121);
                    ng0VarB10.getClass();
                    ng0 ng0VarB11 = ng0VarB10.b(1835626086);
                    ng0VarB11.getClass();
                    ng0VarB = ng0VarB11.b(i5);
                    ng0VarB.getClass();
                    ar0VarC = ng0VarB.c(1937011578);
                    if (ar0VarC != null) {
                        af2Var = new k52(ar0VarC, ry1Var2.f);
                    } else {
                        ar0VarC2 = ng0VarB.c(1937013298);
                        if (ar0VarC2 == null) {
                            throw new z11("Track has no sample table size information", null, true, 1);
                        }
                        af2Var = new af2(ar0VarC2);
                    }
                    iB = af2Var.b();
                    if (iB == 0) {
                        xn3Var = new xn3(ry1Var2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                    } else {
                        ar0VarC3 = ng0VarB.c(1937007471);
                        if (ar0VarC3 == null) {
                            ar0VarC3 = ng0VarB.c(1668232756);
                            ar0VarC3.getClass();
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        t70 t70Var16 = ar0VarC3.b;
                        ar0 ar0VarC16 = ng0VarB.c(1937011555);
                        ar0VarC16.getClass();
                        t70 t70Var17 = ar0VarC16.b;
                        ar0 ar0VarC17 = ng0VarB.c(1937011827);
                        ar0VarC17.getClass();
                        t70 t70Var18 = ar0VarC17.b;
                        ar0VarC4 = ng0VarB.c(1937011571);
                        if (ar0VarC4 != null) {
                            t70Var = ar0VarC4.b;
                        } else {
                            t70Var = null;
                        }
                        ar0VarC5 = ng0VarB.c(1668576371);
                        if (ar0VarC5 != null) {
                            t70Var2 = ar0VarC5.b;
                        } else {
                            t70Var2 = null;
                        }
                        xa1Var = new xa1(t70Var17, t70Var16, z2);
                        t70Var18.l(12);
                        iS = t70Var18.s() - 1;
                        iS2 = t70Var18.s();
                        iS3 = t70Var18.s();
                        if (t70Var2 != null) {
                            t70Var2.l(12);
                            iS4 = t70Var2.s();
                        } else {
                            iS4 = 0;
                        }
                        if (t70Var != null) {
                            t70Var.l(12);
                            iS5 = t70Var.s();
                            if (iS5 > 0) {
                                iS6 = t70Var.s() - 1;
                            } else {
                                t70Var = null;
                            }
                            iA = af2Var.a();
                            t70Var3 = t70Var2;
                            String str6 = ry1Var2.f.l;
                            el1Var = af2Var;
                            if (iA == -1) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                i32 = xa1Var.a;
                                jArr15 = new long[i32];
                                iArr13 = new int[i32];
                                while (xa1Var.a()) {
                                    int i4112 = xa1Var.b;
                                    jArr15[i4112] = xa1Var.d;
                                    iArr13[i4112] = xa1Var.c;
                                }
                                j11 = iS3;
                                i33 = ConstantsKt.DEFAULT_BUFFER_SIZE / iA;
                                i35 = 0;
                                while (i34 < i32) {
                                    int i4113 = iArr13[i34];
                                    int i4114 = up3.a;
                                    i35 += ((i4113 + i33) - 1) / i33;
                                }
                                jArr16 = new long[i35];
                                iArr14 = new int[i35];
                                jArr17 = new long[i35];
                                iArr15 = new int[i35];
                                i36 = 0;
                                i37 = 0;
                                i16 = 0;
                                i38 = 0;
                                while (i36 < i32) {
                                    int i4115 = iArr13[i36];
                                    j12 = jArr15[i36];
                                    int i511114 = i38;
                                    int i511115 = i36;
                                    iMax = i16;
                                    i39 = i511114;
                                    int i511116 = i32;
                                    i40 = i4115;
                                    while (i40 > 0) {
                                        int iMin5 = Math.min(i33, i40);
                                        jArr16[i39] = j12;
                                        int i511117 = i40;
                                        int i511118 = iA * iMin5;
                                        iArr14[i39] = i511118;
                                        iMax = Math.max(iMax, i511118);
                                        long j1113 = j11;
                                        jArr17[i39] = j1113 * ((long) i37);
                                        iArr15[i39] = 1;
                                        j12 += (long) iArr14[i39];
                                        i37 += iMin5;
                                        i39++;
                                        iArr13 = iArr13;
                                        i40 = i511117 - iMin5;
                                        j11 = j1113;
                                    }
                                    int[] iArr1118 = iArr13;
                                    int i511119 = i511115 + 1;
                                    i38 = i39;
                                    i16 = iMax;
                                    i36 = i511119;
                                    iArr13 = iArr1118;
                                    i32 = i511116;
                                }
                                jArr5 = jArr17;
                                j5 = j11 * ((long) i37);
                                iArr2 = iArr15;
                                iArr3 = iArr14;
                                jArr6 = jArr16;
                            } else {
                                jArr3 = new long[iB];
                                iArrCopyOf = new int[iB];
                                jArrCopyOf = new long[iB];
                                int i51122 = iS5;
                                iArr = new int[iB];
                                i6 = iS;
                                i7 = i51122;
                                t70Var4 = t70Var;
                                iS7 = iS6;
                                i8 = iS4;
                                iA2 = iS3;
                                iS8 = iS2;
                                j3 = j;
                                j4 = j3;
                                i9 = 0;
                                i10 = 0;
                                iA3 = 0;
                                i11 = 0;
                                i12 = 0;
                                while (true) {
                                    if (i10 < iB) {
                                        i13 = i7;
                                        i14 = i6;
                                        jArr4 = jArr3;
                                        iArrCopyOf2 = iArr;
                                        iB = iB;
                                        break;
                                    }
                                    zA = true;
                                    while (i11 == 0) {
                                        zA = xa1Var.a();
                                        if (zA) {
                                            break;
                                            break;
                                        }
                                        int i51123 = i7;
                                        long j1114 = xa1Var.d;
                                        i11 = xa1Var.c;
                                        j4 = j1114;
                                        i7 = i51123;
                                        i6 = i6;
                                        iB = iB;
                                    }
                                    i17 = iB;
                                    i13 = i7;
                                    i14 = i6;
                                    if (!zA) {
                                        LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                                        long[] jArrCopyOf6 = Arrays.copyOf(jArr3, i10);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                                        iB = i10;
                                        iArrCopyOf2 = Arrays.copyOf(iArr, i10);
                                        jArr4 = jArrCopyOf6;
                                        break;
                                    }
                                    if (t70Var3 != null) {
                                        iS9 = i12;
                                        while (iS9 == 0) {
                                            iS9 = t70Var3.s();
                                            iA3 = t70Var3.a();
                                            i8--;
                                        }
                                        i12 = iS9 - 1;
                                    }
                                    jArr3[i10] = j4;
                                    iC = el1Var.c();
                                    iArrCopyOf[i10] = iC;
                                    if (iC > i9) {
                                        i9 = iC;
                                    }
                                    jArrCopyOf[i10] = j3 + ((long) iA3);
                                    if (t70Var4 == null) {
                                        i18 = 1;
                                    } else {
                                        i18 = 0;
                                    }
                                    iArr[i10] = i18;
                                    if (i10 == iS7) {
                                        iArr[i10] = 1;
                                        i7 = i13 - 1;
                                        if (i7 > 0) {
                                            t70Var4.getClass();
                                            iS7 = t70Var4.s() - 1;
                                        }
                                    } else {
                                        i7 = i13;
                                    }
                                    j3 += (long) iA2;
                                    iS8--;
                                    if (iS8 == 0) {
                                        i6 = i14;
                                    } else {
                                        i6 = i14;
                                    }
                                    j4 += (long) iArrCopyOf[i10];
                                    i11--;
                                    i10++;
                                    jArr3 = jArr3;
                                    iB = i17;
                                }
                                int[] iArr1119 = iArrCopyOf;
                                i15 = i11;
                                long j1115 = j3 + ((long) iA3);
                                if (t70Var3 != null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i8 > 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (t70Var3.s() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    t70Var3.a();
                                    i8--;
                                }
                                if (i13 == 0) {
                                    StringBuilder sb8 = new StringBuilder("Inconsistent stbl box for track ");
                                    sb8.append(ry1Var2.a);
                                    sb8.append(": remainingSynchronizationSamples ");
                                    sb8.append(i13);
                                    sb8.append(", remainingSamplesAtTimestampDelta ");
                                    sb8.append(iS8);
                                    sb8.append(", remainingSamplesInChunk ");
                                    sb8.append(i15);
                                    sb8.append(", remainingTimestampDeltaChanges ");
                                    sb8.append(i14);
                                    sb8.append(", remainingSamplesAtTimestampOffset ");
                                    sb8.append(i12);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = Utils.Str.EMPTY_STRING;
                                    }
                                    sb8.append(str);
                                    LogInstrumentation.w("AtomParsers", sb8.toString());
                                } else {
                                    StringBuilder sb9 = new StringBuilder("Inconsistent stbl box for track ");
                                    sb9.append(ry1Var2.a);
                                    sb9.append(": remainingSynchronizationSamples ");
                                    sb9.append(i13);
                                    sb9.append(", remainingSamplesAtTimestampDelta ");
                                    sb9.append(iS8);
                                    sb9.append(", remainingSamplesInChunk ");
                                    sb9.append(i15);
                                    sb9.append(", remainingTimestampDeltaChanges ");
                                    sb9.append(i14);
                                    sb9.append(", remainingSamplesAtTimestampOffset ");
                                    sb9.append(i12);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = Utils.Str.EMPTY_STRING;
                                    }
                                    sb9.append(str);
                                    LogInstrumentation.w("AtomParsers", sb9.toString());
                                }
                                i16 = i9;
                                jArr5 = jArrCopyOf;
                                j5 = j1115;
                                jArr6 = jArr4;
                                iArr2 = iArrCopyOf2;
                                iArr3 = iArr1119;
                            }
                            jF = up3.f(j5, 1000000L, ry1Var2.c);
                            jArr7 = ry1Var2.h;
                            if (jArr7 == null) {
                                up3.o(jArr5, ry1Var2.c);
                                xn3Var = new xn3(ry1Var2, jArr6, iArr3, i16, jArr5, iArr2, jF);
                            } else {
                                jArr8 = jArr6;
                                jArr9 = jArr5;
                                if (jArr7.length == 1) {
                                    long[] jArr213 = ry1Var2.i;
                                    jArr213.getClass();
                                    j9 = jArr213[0];
                                    jF2 = up3.f(ry1Var2.h[0], ry1Var2.c, ry1Var2.d) + j9;
                                    int length5 = jArr9.length - 1;
                                    int iMax10 = Math.max(0, Math.min(4, length5));
                                    int iMax11 = Math.max(0, Math.min(jArr9.length - 4, length5));
                                    j10 = jArr9[0];
                                    if (j10 <= j9) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        jF3 = up3.f(j9 - j10, ry1Var2.f.z, ry1Var2.c);
                                        jF4 = up3.f(j5 - jF2, ry1Var2.f.z, ry1Var2.c);
                                        if (jF3 == j) {
                                            vxVar.a = (int) jF3;
                                            vxVar.b = (int) jF4;
                                            up3.o(jArr9, ry1Var2.c);
                                            xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                        } else {
                                            vxVar.a = (int) jF3;
                                            vxVar.b = (int) jF4;
                                            up3.o(jArr9, ry1Var2.c);
                                            xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                        }
                                    }
                                }
                                jArr10 = ry1Var2.h;
                                if (jArr10.length == 1) {
                                    iArr4 = iArr3;
                                    iArr5 = iArr2;
                                    if (ry1Var2.b == 1) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr6 = new int[jArr10.length];
                                    iArr7 = new int[jArr10.length];
                                    jArr11 = ry1Var2.i;
                                    jArr11.getClass();
                                    i19 = 0;
                                    i20 = 0;
                                    z6 = false;
                                    i21 = 0;
                                    while (true) {
                                        jArr12 = ry1Var2.h;
                                        iArr8 = iArr7;
                                        if (i19 >= jArr12.length) {
                                            break;
                                            break;
                                        }
                                        j8 = jArr11[i19];
                                        if (j8 != -1) {
                                            i28 = i19;
                                            long jF13 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                            iArr12 = iArr6;
                                            i29 = 1;
                                            iArr12[i28] = up3.s(jArr9, j8, true);
                                            iArr8[i28] = up3.d(jArr9, j8 + jF13, z5);
                                            while (true) {
                                                i30 = iArr12[i28];
                                                i31 = iArr8[i28];
                                                if (i30 < i31) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr12[i28] = i30 + 1;
                                                i29 = 1;
                                            }
                                            int i5111110 = (i31 - i30) + i20;
                                            if (i21 != i30) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            z6 = z10 | z6;
                                            i21 = i31;
                                            i20 = i5111110;
                                        } else {
                                            iArr12 = iArr6;
                                            i28 = i19;
                                        }
                                        i19 = i28 + 1;
                                        jArr11 = jArr11;
                                        iArr7 = iArr8;
                                        iArr6 = iArr12;
                                    }
                                    iArr9 = iArr6;
                                    if (i20 != iB) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z6 | z7;
                                    if (z8) {
                                        jArr13 = new long[i20];
                                    } else {
                                        jArr13 = jArr8;
                                    }
                                    if (z8) {
                                        iArr10 = new int[i20];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z8) {
                                        i22 = 0;
                                    } else {
                                        i22 = i16;
                                    }
                                    if (z8) {
                                        iArr11 = new int[i20];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr14 = new long[i20];
                                    i23 = i22;
                                    i24 = 0;
                                    i25 = 0;
                                    j6 = j;
                                    while (i24 < ry1Var2.h.length) {
                                        j7 = ry1Var2.i[i24];
                                        i26 = iArr9[i24];
                                        i27 = iArr8[i24];
                                        z9 = z8;
                                        if (z8) {
                                            int i5111111 = i27 - i26;
                                            System.arraycopy(jArr8, i26, jArr13, i25, i5111111);
                                            System.arraycopy(iArr4, i26, iArr10, i25, i5111111);
                                            System.arraycopy(iArr5, i26, iArr11, i25, i5111111);
                                        }
                                        int i6112 = i23;
                                        while (i26 < i27) {
                                            long[] jArr214 = jArr13;
                                            int[] iArr11110 = iArr10;
                                            int i6113 = i24;
                                            int[] iArr11111 = iArr11;
                                            long j1116 = j;
                                            jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j1116, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                            if (!z9) {
                                            }
                                            i25++;
                                            i26++;
                                            j = j1116;
                                            jArr13 = jArr214;
                                            iArr10 = iArr11110;
                                            iArr11 = iArr11111;
                                            i24 = i6113;
                                        }
                                        int i6114 = i24;
                                        j6 += ry1Var2.h[i6114];
                                        i23 = i6112;
                                        z8 = z9;
                                        iArr10 = iArr10;
                                        iArr11 = iArr11;
                                        i24 = i6114 + 1;
                                        jArr13 = jArr13;
                                    }
                                    xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                } else {
                                    iArr4 = iArr3;
                                    iArr5 = iArr2;
                                    if (ry1Var2.b == 1) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr6 = new int[jArr10.length];
                                    iArr7 = new int[jArr10.length];
                                    jArr11 = ry1Var2.i;
                                    jArr11.getClass();
                                    i19 = 0;
                                    i20 = 0;
                                    z6 = false;
                                    i21 = 0;
                                    while (true) {
                                        jArr12 = ry1Var2.h;
                                        iArr8 = iArr7;
                                        if (i19 >= jArr12.length) {
                                            break;
                                            break;
                                        }
                                        j8 = jArr11[i19];
                                        if (j8 != -1) {
                                            i28 = i19;
                                            long jF14 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                            iArr12 = iArr6;
                                            i29 = 1;
                                            iArr12[i28] = up3.s(jArr9, j8, true);
                                            iArr8[i28] = up3.d(jArr9, j8 + jF14, z5);
                                            while (true) {
                                                i30 = iArr12[i28];
                                                i31 = iArr8[i28];
                                                if (i30 < i31) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr12[i28] = i30 + 1;
                                                i29 = 1;
                                            }
                                            int i5111112 = (i31 - i30) + i20;
                                            if (i21 != i30) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            z6 = z10 | z6;
                                            i21 = i31;
                                            i20 = i5111112;
                                        } else {
                                            iArr12 = iArr6;
                                            i28 = i19;
                                        }
                                        i19 = i28 + 1;
                                        jArr11 = jArr11;
                                        iArr7 = iArr8;
                                        iArr6 = iArr12;
                                    }
                                    iArr9 = iArr6;
                                    if (i20 != iB) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z6 | z7;
                                    if (z8) {
                                        jArr13 = new long[i20];
                                    } else {
                                        jArr13 = jArr8;
                                    }
                                    if (z8) {
                                        iArr10 = new int[i20];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z8) {
                                        i22 = 0;
                                    } else {
                                        i22 = i16;
                                    }
                                    if (z8) {
                                        iArr11 = new int[i20];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr14 = new long[i20];
                                    i23 = i22;
                                    i24 = 0;
                                    i25 = 0;
                                    j6 = j;
                                    while (i24 < ry1Var2.h.length) {
                                        j7 = ry1Var2.i[i24];
                                        i26 = iArr9[i24];
                                        i27 = iArr8[i24];
                                        z9 = z8;
                                        if (z8) {
                                            int i5111113 = i27 - i26;
                                            System.arraycopy(jArr8, i26, jArr13, i25, i5111113);
                                            System.arraycopy(iArr4, i26, iArr10, i25, i5111113);
                                            System.arraycopy(iArr5, i26, iArr11, i25, i5111113);
                                        }
                                        int i6115 = i23;
                                        while (i26 < i27) {
                                            long[] jArr215 = jArr13;
                                            int[] iArr11112 = iArr10;
                                            int i6116 = i24;
                                            int[] iArr11113 = iArr11;
                                            long j1117 = j;
                                            jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j1117, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                            if (!z9) {
                                            }
                                            i25++;
                                            i26++;
                                            j = j1117;
                                            jArr13 = jArr215;
                                            iArr10 = iArr11112;
                                            iArr11 = iArr11113;
                                            i24 = i6116;
                                        }
                                        int i6117 = i24;
                                        j6 += ry1Var2.h[i6117];
                                        i23 = i6115;
                                        z8 = z9;
                                        iArr10 = iArr10;
                                        iArr11 = iArr11;
                                        i24 = i6117 + 1;
                                        jArr13 = jArr13;
                                    }
                                    xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                                }
                                arrayList = arrayList;
                                arrayList.add(xn3Var);
                            }
                        } else {
                            iS5 = 0;
                        }
                        iS6 = -1;
                        iA = af2Var.a();
                        t70Var3 = t70Var2;
                        String str7 = ry1Var2.f.l;
                        el1Var = af2Var;
                        if (iA == -1) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            i32 = xa1Var.a;
                            jArr15 = new long[i32];
                            iArr13 = new int[i32];
                            while (xa1Var.a()) {
                                int i4116 = xa1Var.b;
                                jArr15[i4116] = xa1Var.d;
                                iArr13[i4116] = xa1Var.c;
                            }
                            j11 = iS3;
                            i33 = ConstantsKt.DEFAULT_BUFFER_SIZE / iA;
                            i35 = 0;
                            while (i34 < i32) {
                                int i4117 = iArr13[i34];
                                int i4118 = up3.a;
                                i35 += ((i4117 + i33) - 1) / i33;
                            }
                            jArr16 = new long[i35];
                            iArr14 = new int[i35];
                            jArr17 = new long[i35];
                            iArr15 = new int[i35];
                            i36 = 0;
                            i37 = 0;
                            i16 = 0;
                            i38 = 0;
                            while (i36 < i32) {
                                int i4119 = iArr13[i36];
                                j12 = jArr15[i36];
                                int i5111114 = i38;
                                int i5111115 = i36;
                                iMax = i16;
                                i39 = i5111114;
                                int i5111116 = i32;
                                i40 = i4119;
                                while (i40 > 0) {
                                    int iMin6 = Math.min(i33, i40);
                                    jArr16[i39] = j12;
                                    int i5111117 = i40;
                                    int i5111118 = iA * iMin6;
                                    iArr14[i39] = i5111118;
                                    iMax = Math.max(iMax, i5111118);
                                    long j1118 = j11;
                                    jArr17[i39] = j1118 * ((long) i37);
                                    iArr15[i39] = 1;
                                    j12 += (long) iArr14[i39];
                                    i37 += iMin6;
                                    i39++;
                                    iArr13 = iArr13;
                                    i40 = i5111117 - iMin6;
                                    j11 = j1118;
                                }
                                int[] iArr11114 = iArr13;
                                int i5111119 = i5111115 + 1;
                                i38 = i39;
                                i16 = iMax;
                                i36 = i5111119;
                                iArr13 = iArr11114;
                                i32 = i5111116;
                            }
                            jArr5 = jArr17;
                            j5 = j11 * ((long) i37);
                            iArr2 = iArr15;
                            iArr3 = iArr14;
                            jArr6 = jArr16;
                        } else {
                            jArr3 = new long[iB];
                            iArrCopyOf = new int[iB];
                            jArrCopyOf = new long[iB];
                            int i51124 = iS5;
                            iArr = new int[iB];
                            i6 = iS;
                            i7 = i51124;
                            t70Var4 = t70Var;
                            iS7 = iS6;
                            i8 = iS4;
                            iA2 = iS3;
                            iS8 = iS2;
                            j3 = j;
                            j4 = j3;
                            i9 = 0;
                            i10 = 0;
                            iA3 = 0;
                            i11 = 0;
                            i12 = 0;
                            while (true) {
                                if (i10 < iB) {
                                    i13 = i7;
                                    i14 = i6;
                                    jArr4 = jArr3;
                                    iArrCopyOf2 = iArr;
                                    iB = iB;
                                    break;
                                }
                                zA = true;
                                while (i11 == 0) {
                                    zA = xa1Var.a();
                                    if (zA) {
                                        break;
                                        break;
                                    }
                                    int i51125 = i7;
                                    long j1119 = xa1Var.d;
                                    i11 = xa1Var.c;
                                    j4 = j1119;
                                    i7 = i51125;
                                    i6 = i6;
                                    iB = iB;
                                }
                                i17 = iB;
                                i13 = i7;
                                i14 = i6;
                                if (!zA) {
                                    LogInstrumentation.w("AtomParsers", "Unexpected end of chunk data");
                                    long[] jArrCopyOf7 = Arrays.copyOf(jArr3, i10);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                                    iB = i10;
                                    iArrCopyOf2 = Arrays.copyOf(iArr, i10);
                                    jArr4 = jArrCopyOf7;
                                    break;
                                }
                                if (t70Var3 != null) {
                                    iS9 = i12;
                                    while (iS9 == 0) {
                                        iS9 = t70Var3.s();
                                        iA3 = t70Var3.a();
                                        i8--;
                                    }
                                    i12 = iS9 - 1;
                                }
                                jArr3[i10] = j4;
                                iC = el1Var.c();
                                iArrCopyOf[i10] = iC;
                                if (iC > i9) {
                                    i9 = iC;
                                }
                                jArrCopyOf[i10] = j3 + ((long) iA3);
                                if (t70Var4 == null) {
                                    i18 = 1;
                                } else {
                                    i18 = 0;
                                }
                                iArr[i10] = i18;
                                if (i10 == iS7) {
                                    iArr[i10] = 1;
                                    i7 = i13 - 1;
                                    if (i7 > 0) {
                                        t70Var4.getClass();
                                        iS7 = t70Var4.s() - 1;
                                    }
                                } else {
                                    i7 = i13;
                                }
                                j3 += (long) iA2;
                                iS8--;
                                if (iS8 == 0) {
                                    i6 = i14;
                                } else {
                                    i6 = i14;
                                }
                                j4 += (long) iArrCopyOf[i10];
                                i11--;
                                i10++;
                                jArr3 = jArr3;
                                iB = i17;
                            }
                            int[] iArr11115 = iArrCopyOf;
                            i15 = i11;
                            long j11110 = j3 + ((long) iA3);
                            if (t70Var3 != null) {
                                z4 = true;
                                break;
                            }
                            while (true) {
                                if (i8 > 0) {
                                    z4 = true;
                                    break;
                                }
                                if (t70Var3.s() != 0) {
                                    z4 = false;
                                    break;
                                }
                                t70Var3.a();
                                i8--;
                            }
                            if (i13 == 0) {
                                StringBuilder sb10 = new StringBuilder("Inconsistent stbl box for track ");
                                sb10.append(ry1Var2.a);
                                sb10.append(": remainingSynchronizationSamples ");
                                sb10.append(i13);
                                sb10.append(", remainingSamplesAtTimestampDelta ");
                                sb10.append(iS8);
                                sb10.append(", remainingSamplesInChunk ");
                                sb10.append(i15);
                                sb10.append(", remainingTimestampDeltaChanges ");
                                sb10.append(i14);
                                sb10.append(", remainingSamplesAtTimestampOffset ");
                                sb10.append(i12);
                                if (z4) {
                                    str = ", ctts invalid";
                                } else {
                                    str = Utils.Str.EMPTY_STRING;
                                }
                                sb10.append(str);
                                LogInstrumentation.w("AtomParsers", sb10.toString());
                            } else {
                                StringBuilder sb11 = new StringBuilder("Inconsistent stbl box for track ");
                                sb11.append(ry1Var2.a);
                                sb11.append(": remainingSynchronizationSamples ");
                                sb11.append(i13);
                                sb11.append(", remainingSamplesAtTimestampDelta ");
                                sb11.append(iS8);
                                sb11.append(", remainingSamplesInChunk ");
                                sb11.append(i15);
                                sb11.append(", remainingTimestampDeltaChanges ");
                                sb11.append(i14);
                                sb11.append(", remainingSamplesAtTimestampOffset ");
                                sb11.append(i12);
                                if (z4) {
                                    str = ", ctts invalid";
                                } else {
                                    str = Utils.Str.EMPTY_STRING;
                                }
                                sb11.append(str);
                                LogInstrumentation.w("AtomParsers", sb11.toString());
                            }
                            i16 = i9;
                            jArr5 = jArrCopyOf;
                            j5 = j11110;
                            jArr6 = jArr4;
                            iArr2 = iArrCopyOf2;
                            iArr3 = iArr11115;
                        }
                        jF = up3.f(j5, 1000000L, ry1Var2.c);
                        jArr7 = ry1Var2.h;
                        if (jArr7 == null) {
                            up3.o(jArr5, ry1Var2.c);
                            xn3Var = new xn3(ry1Var2, jArr6, iArr3, i16, jArr5, iArr2, jF);
                        } else {
                            jArr8 = jArr6;
                            jArr9 = jArr5;
                            if (jArr7.length == 1) {
                                long[] jArr216 = ry1Var2.i;
                                jArr216.getClass();
                                j9 = jArr216[0];
                                jF2 = up3.f(ry1Var2.h[0], ry1Var2.c, ry1Var2.d) + j9;
                                int length6 = jArr9.length - 1;
                                int iMax12 = Math.max(0, Math.min(4, length6));
                                int iMax13 = Math.max(0, Math.min(jArr9.length - 4, length6));
                                j10 = jArr9[0];
                                if (j10 <= j9) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    jF3 = up3.f(j9 - j10, ry1Var2.f.z, ry1Var2.c);
                                    jF4 = up3.f(j5 - jF2, ry1Var2.f.z, ry1Var2.c);
                                    if (jF3 == j) {
                                        vxVar.a = (int) jF3;
                                        vxVar.b = (int) jF4;
                                        up3.o(jArr9, ry1Var2.c);
                                        xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                    } else {
                                        vxVar.a = (int) jF3;
                                        vxVar.b = (int) jF4;
                                        up3.o(jArr9, ry1Var2.c);
                                        xn3Var = new xn3(ry1Var2, jArr8, iArr3, i16, jArr9, iArr2, up3.f(ry1Var2.h[0], 1000000L, ry1Var2.d));
                                    }
                                }
                            }
                            jArr10 = ry1Var2.h;
                            if (jArr10.length == 1) {
                                iArr4 = iArr3;
                                iArr5 = iArr2;
                                if (ry1Var2.b == 1) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iArr6 = new int[jArr10.length];
                                iArr7 = new int[jArr10.length];
                                jArr11 = ry1Var2.i;
                                jArr11.getClass();
                                i19 = 0;
                                i20 = 0;
                                z6 = false;
                                i21 = 0;
                                while (true) {
                                    jArr12 = ry1Var2.h;
                                    iArr8 = iArr7;
                                    if (i19 >= jArr12.length) {
                                        break;
                                        break;
                                    }
                                    j8 = jArr11[i19];
                                    if (j8 != -1) {
                                        i28 = i19;
                                        long jF15 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                        iArr12 = iArr6;
                                        i29 = 1;
                                        iArr12[i28] = up3.s(jArr9, j8, true);
                                        iArr8[i28] = up3.d(jArr9, j8 + jF15, z5);
                                        while (true) {
                                            i30 = iArr12[i28];
                                            i31 = iArr8[i28];
                                            if (i30 < i31) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr12[i28] = i30 + 1;
                                            i29 = 1;
                                        }
                                        int i51111110 = (i31 - i30) + i20;
                                        if (i21 != i30) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        z6 = z10 | z6;
                                        i21 = i31;
                                        i20 = i51111110;
                                    } else {
                                        iArr12 = iArr6;
                                        i28 = i19;
                                    }
                                    i19 = i28 + 1;
                                    jArr11 = jArr11;
                                    iArr7 = iArr8;
                                    iArr6 = iArr12;
                                }
                                iArr9 = iArr6;
                                if (i20 != iB) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z6 | z7;
                                if (z8) {
                                    jArr13 = new long[i20];
                                } else {
                                    jArr13 = jArr8;
                                }
                                if (z8) {
                                    iArr10 = new int[i20];
                                } else {
                                    iArr10 = iArr4;
                                }
                                if (z8) {
                                    i22 = 0;
                                } else {
                                    i22 = i16;
                                }
                                if (z8) {
                                    iArr11 = new int[i20];
                                } else {
                                    iArr11 = iArr5;
                                }
                                jArr14 = new long[i20];
                                i23 = i22;
                                i24 = 0;
                                i25 = 0;
                                j6 = j;
                                while (i24 < ry1Var2.h.length) {
                                    j7 = ry1Var2.i[i24];
                                    i26 = iArr9[i24];
                                    i27 = iArr8[i24];
                                    z9 = z8;
                                    if (z8) {
                                        int i51111111 = i27 - i26;
                                        System.arraycopy(jArr8, i26, jArr13, i25, i51111111);
                                        System.arraycopy(iArr4, i26, iArr10, i25, i51111111);
                                        System.arraycopy(iArr5, i26, iArr11, i25, i51111111);
                                    }
                                    int i6118 = i23;
                                    while (i26 < i27) {
                                        long[] jArr217 = jArr13;
                                        int[] iArr11116 = iArr10;
                                        int i6119 = i24;
                                        int[] iArr11117 = iArr11;
                                        long j11111 = j;
                                        jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j11111, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                        if (!z9) {
                                        }
                                        i25++;
                                        i26++;
                                        j = j11111;
                                        jArr13 = jArr217;
                                        iArr10 = iArr11116;
                                        iArr11 = iArr11117;
                                        i24 = i6119;
                                    }
                                    int i61110 = i24;
                                    j6 += ry1Var2.h[i61110];
                                    i23 = i6118;
                                    z8 = z9;
                                    iArr10 = iArr10;
                                    iArr11 = iArr11;
                                    i24 = i61110 + 1;
                                    jArr13 = jArr13;
                                }
                                xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                            } else {
                                iArr4 = iArr3;
                                iArr5 = iArr2;
                                if (ry1Var2.b == 1) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iArr6 = new int[jArr10.length];
                                iArr7 = new int[jArr10.length];
                                jArr11 = ry1Var2.i;
                                jArr11.getClass();
                                i19 = 0;
                                i20 = 0;
                                z6 = false;
                                i21 = 0;
                                while (true) {
                                    jArr12 = ry1Var2.h;
                                    iArr8 = iArr7;
                                    if (i19 >= jArr12.length) {
                                        break;
                                        break;
                                    }
                                    j8 = jArr11[i19];
                                    if (j8 != -1) {
                                        i28 = i19;
                                        long jF16 = up3.f(jArr12[i19], ry1Var2.c, ry1Var2.d);
                                        iArr12 = iArr6;
                                        i29 = 1;
                                        iArr12[i28] = up3.s(jArr9, j8, true);
                                        iArr8[i28] = up3.d(jArr9, j8 + jF16, z5);
                                        while (true) {
                                            i30 = iArr12[i28];
                                            i31 = iArr8[i28];
                                            if (i30 < i31) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr12[i28] = i30 + 1;
                                            i29 = 1;
                                        }
                                        int i51111112 = (i31 - i30) + i20;
                                        if (i21 != i30) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        z6 = z10 | z6;
                                        i21 = i31;
                                        i20 = i51111112;
                                    } else {
                                        iArr12 = iArr6;
                                        i28 = i19;
                                    }
                                    i19 = i28 + 1;
                                    jArr11 = jArr11;
                                    iArr7 = iArr8;
                                    iArr6 = iArr12;
                                }
                                iArr9 = iArr6;
                                if (i20 != iB) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z6 | z7;
                                if (z8) {
                                    jArr13 = new long[i20];
                                } else {
                                    jArr13 = jArr8;
                                }
                                if (z8) {
                                    iArr10 = new int[i20];
                                } else {
                                    iArr10 = iArr4;
                                }
                                if (z8) {
                                    i22 = 0;
                                } else {
                                    i22 = i16;
                                }
                                if (z8) {
                                    iArr11 = new int[i20];
                                } else {
                                    iArr11 = iArr5;
                                }
                                jArr14 = new long[i20];
                                i23 = i22;
                                i24 = 0;
                                i25 = 0;
                                j6 = j;
                                while (i24 < ry1Var2.h.length) {
                                    j7 = ry1Var2.i[i24];
                                    i26 = iArr9[i24];
                                    i27 = iArr8[i24];
                                    z9 = z8;
                                    if (z8) {
                                        int i51111113 = i27 - i26;
                                        System.arraycopy(jArr8, i26, jArr13, i25, i51111113);
                                        System.arraycopy(iArr4, i26, iArr10, i25, i51111113);
                                        System.arraycopy(iArr5, i26, iArr11, i25, i51111113);
                                    }
                                    int i61111 = i23;
                                    while (i26 < i27) {
                                        long[] jArr218 = jArr13;
                                        int[] iArr11118 = iArr10;
                                        int i61112 = i24;
                                        int[] iArr11119 = iArr11;
                                        long j11112 = j;
                                        jArr14[i25] = up3.f(j6, 1000000L, ry1Var2.d) + up3.f(Math.max(j11112, jArr9[i26] - j7), 1000000L, ry1Var2.c);
                                        if (!z9) {
                                        }
                                        i25++;
                                        i26++;
                                        j = j11112;
                                        jArr13 = jArr218;
                                        iArr10 = iArr11118;
                                        iArr11 = iArr11119;
                                        i24 = i61112;
                                    }
                                    int i61113 = i24;
                                    j6 += ry1Var2.h[i61113];
                                    i23 = i61111;
                                    z8 = z9;
                                    iArr10 = iArr10;
                                    iArr11 = iArr11;
                                    i24 = i61113 + 1;
                                    jArr13 = jArr13;
                                }
                                xn3Var = new xn3(ry1Var2, jArr13, iArr10, i23, jArr14, iArr11, up3.f(j6, 1000000L, ry1Var2.d));
                            }
                            arrayList = arrayList;
                            arrayList.add(xn3Var);
                        }
                    }
                    arrayList.add(xn3Var);
                }
                i41 = i2 + 1;
                arrayList = arrayList;
            }
            i41 = i2 + 1;
            arrayList = arrayList;
        }
        return arrayList;
    }
}
