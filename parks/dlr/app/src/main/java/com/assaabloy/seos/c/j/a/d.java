package com.assaabloy.seos.c.j.a;

import android.os.Process;
import android.os.SystemClock;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d {
    private static int d = 1;
    private static int e;
    private final ByteArrayOutputStream a = new ByteArrayOutputStream();

    private static /* synthetic */ Object a(Object[] objArr) {
        d dVar = (d) objArr[0];
        int i = e;
        int i2 = ((i ^ 115) | (i & 115)) << 1;
        int i3 = -(((~i) & 115) | (i & (-116)));
        int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
        d = i4 % 128;
        int i5 = i4 % 2;
        int size = dVar.a.size();
        if (i5 == 0) {
            int i10 = 46 / 0;
        }
        return Integer.valueOf(size);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    private static /* synthetic */ Object b(Object[] objArr) throws IOException {
        d dVar = (d) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        int i = e;
        d = ((((i | 24) << 1) - (i ^ 24)) - 1) % 128;
        if (iIntValue2 == 1) {
            int i2 = ((i | 17) << 1) - (i ^ 17);
            d = i2 % 128;
            if (i2 % 2 != 0 ? iIntValue >= 128 : iIntValue >= 8385) {
                byte[] bArrArray = ByteBuffer.allocate(4).putInt(iIntValue).array();
                int i3 = -iIntValue2;
                int id = (int) Thread.currentThread().getId();
                int i4 = (i3 * 989) - 3948;
                int i5 = ~id;
                int i10 = ((~i5) & (-5)) | (i5 & 4);
                int i11 = (-5) & i5;
                int i12 = (i10 & i11) | (i10 ^ i11);
                int i13 = ~i3;
                int i14 = (i12 & i13) | ((~i12) & i3);
                int i15 = i12 & i3;
                int i16 = ~((i15 & i14) | (i14 ^ i15));
                int i17 = i3 ^ 4;
                int i18 = i3 & 4;
                int i19 = (i17 & i18) | (i17 ^ i18);
                int i20 = ~((i19 & id) | (i19 & i5) | ((~i19) & id));
                int i21 = i16 & i20;
                int i22 = (i16 | i20) & (~i21);
                int i23 = -(-(((i22 & i21) | (i22 ^ i21)) * 988));
                int i24 = ((~i23) & i4) | ((~i4) & i23);
                int i25 = -(-((i4 & i23) << 1));
                int i26 = ((i24 | i25) << 1) - (i25 ^ i24);
                int i27 = ((i3 & 4) | (i13 & (-5)) | (i3 & (-5))) * (-988);
                int i28 = ((i26 ^ i27) | (i26 & i27)) << 1;
                int i29 = -((i27 & (~i26)) | ((~i27) & i26));
                int i30 = (i28 & i29) + (i29 | i28);
                int i31 = ~i3;
                int i32 = ~((i31 & (-5)) | (i31 ^ (-5)));
                int i33 = ((-5) & i5) | (id & 4);
                int i34 = id & (-5);
                int i35 = (i34 & i33) | (i33 ^ i34);
                int i36 = (i35 | (~i35)) & (~i35);
                int i37 = ((~i36) & i32) | ((~i32) & i36);
                int i38 = i36 & i32;
                int i39 = (i38 & i37) | (i37 ^ i38);
                int i40 = i5 & i3;
                int i41 = (i3 | i5) & (~i40);
                int i42 = (i41 & i40) | (i41 ^ i40);
                int i43 = ~((i42 & 4) | (i42 ^ 4));
                int i44 = ((~i43) & i39) | ((~i39) & i43);
                int i45 = i43 & i39;
                int i46 = ((i45 & i44) | (i44 ^ i45)) * 988;
                int i47 = (i30 & i46) + (i46 | i30);
                int iMin = Math.min(((i47 ^ 1) - (~(-(-((i47 & 1) << 1))))) - 1, ((Integer) a((int) Runtime.getRuntime().freeMemory(), new Object[]{bArrArray}, -1996533399, 1996533409, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.elapsedRealtime())).intValue());
                int i48 = -iMin;
                int i49 = i48 & 4;
                int i50 = (4 ^ i48) | i49;
                int i51 = (i49 & i50) + (i50 | i49);
                ByteArrayOutputStream byteArrayOutputStream = dVar.a;
                int i52 = (-6528) + (i51 * 53);
                int i53 = ~iIntValue;
                int i54 = (i53 & 128) | (i53 & (-129)) | ((~i53) & 128);
                int i55 = i54 ^ i51;
                int i56 = i54 & i51;
                int i57 = -(-((~((i56 & i55) | (i55 ^ i56))) * 52));
                int i58 = i52 ^ i57;
                int i59 = (((i57 & i52) | i58) << 1) - i58;
                int i60 = ~i51;
                int i61 = ~i51;
                int i62 = i60 & (i61 | i51);
                int i63 = ~iIntValue;
                int i64 = ~i63;
                int i65 = i62 & i63;
                int i66 = (i62 | i63) & (~i65);
                int i67 = (i66 & i65) | (i66 ^ i65);
                int i68 = (i67 | (~i67)) & (~i67);
                int i69 = ~((i61 & 128) | (i61 ^ 128));
                int i70 = ((~i69) & i68) | ((~i68) & i69);
                int i71 = i68 & i69;
                int i72 = (i71 & i70) | (i70 ^ i71);
                int i73 = (i63 & (-129)) | (i64 & 128);
                int i74 = i63 & 128;
                int i75 = ~((i73 & i74) | (i73 ^ i74));
                int i76 = -(~(-(-(((i72 & i75) | (i72 ^ i75)) * (-52)))));
                int i77 = ((i59 & i76) + (i59 | i76)) - 1;
                int i78 = ~iIntValue;
                int i79 = ~((i78 & (-129)) | ((-129) ^ i78));
                int i80 = (-129) & i51;
                int i81 = ~((((-129) | i51) & (~i80)) | i80);
                int i82 = i79 ^ i81;
                int i83 = i79 & i81;
                byteArrayOutputStream.write(i77 + (((i83 & i82) | (i82 ^ i83)) * 52));
                dVar.a.write(bArrArray, iMin, i51);
                int i84 = e;
                int i85 = i84 & 77;
                int i86 = (i84 ^ 77) | i85;
                d = ((i85 & i86) + (i86 | i85)) % 128;
            } else {
                int i87 = ((i & 79) - (~(i | 79))) - 1;
                d = i87 % 128;
                if (i87 % 2 == 0) {
                    dVar.a.write(iIntValue);
                    throw null;
                }
                dVar.a.write(iIntValue);
            }
        } else {
            byte[] bArrArray2 = ByteBuffer.allocate(4).putInt(iIntValue).array();
            int i88 = -iIntValue2;
            int id2 = (int) Thread.currentThread().getId();
            int i89 = (i88 * 989) - 3948;
            int i90 = ~id2;
            int i110 = ((~i90) & (-5)) | (i90 & 4);
            int i111 = (-5) & i90;
            int i112 = (i110 & i111) | (i110 ^ i111);
            int i113 = ~i88;
            int i114 = (i112 & i113) | ((~i112) & i88);
            int i115 = i112 & i88;
            int i116 = ~((i115 & i114) | (i114 ^ i115));
            int i117 = i88 ^ 4;
            int i118 = i88 & 4;
            int i119 = (i117 & i118) | (i117 ^ i118);
            int i210 = ~((i119 & id2) | (i119 & i90) | ((~i119) & id2));
            int i211 = i116 & i210;
            int i212 = (i116 | i210) & (~i211);
            int i213 = -(-(((i212 & i211) | (i212 ^ i211)) * 988));
            int i214 = ((~i213) & i89) | ((~i89) & i213);
            int i215 = -(-((i89 & i213) << 1));
            int i216 = ((i214 | i215) << 1) - (i215 ^ i214);
            int i217 = ((i88 & 4) | (i113 & (-5)) | (i88 & (-5))) * (-988);
            int i218 = ((i216 ^ i217) | (i216 & i217)) << 1;
            int i219 = -((i217 & (~i216)) | ((~i217) & i216));
            int i310 = (i218 & i219) + (i219 | i218);
            int i311 = ~i88;
            int i312 = ~((i311 & (-5)) | (i311 ^ (-5)));
            int i313 = ((-5) & i90) | (id2 & 4);
            int i314 = id2 & (-5);
            int i315 = (i314 & i313) | (i313 ^ i314);
            int i316 = (i315 | (~i315)) & (~i315);
            int i317 = ((~i316) & i312) | ((~i312) & i316);
            int i318 = i316 & i312;
            int i319 = (i318 & i317) | (i317 ^ i318);
            int i410 = i90 & i88;
            int i411 = (i88 | i90) & (~i410);
            int i412 = (i411 & i410) | (i411 ^ i410);
            int i413 = ~((i412 & 4) | (i412 ^ 4));
            int i414 = ((~i413) & i319) | ((~i319) & i413);
            int i415 = i413 & i319;
            int i416 = ((i415 & i414) | (i414 ^ i415)) * 988;
            int i417 = (i310 & i416) + (i416 | i310);
            int iMin2 = Math.min(((i417 ^ 1) - (~(-(-((i417 & 1) << 1))))) - 1, ((Integer) a((int) Runtime.getRuntime().freeMemory(), new Object[]{bArrArray2}, -1996533399, 1996533409, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.elapsedRealtime())).intValue());
            int i418 = -iMin2;
            int i419 = i418 & 4;
            int i510 = (4 ^ i418) | i419;
            int i511 = (i419 & i510) + (i510 | i419);
            ByteArrayOutputStream byteArrayOutputStream2 = dVar.a;
            int i512 = (-6528) + (i511 * 53);
            int i513 = ~iIntValue;
            int i514 = (i513 & 128) | (i513 & (-129)) | ((~i513) & 128);
            int i515 = i514 ^ i511;
            int i516 = i514 & i511;
            int i517 = -(-((~((i516 & i515) | (i515 ^ i516))) * 52));
            int i518 = i512 ^ i517;
            int i519 = (((i517 & i512) | i518) << 1) - i518;
            int i610 = ~i511;
            int i611 = ~i511;
            int i612 = i610 & (i611 | i511);
            int i613 = ~iIntValue;
            int i614 = ~i613;
            int i615 = i612 & i613;
            int i616 = (i612 | i613) & (~i615);
            int i617 = (i616 & i615) | (i616 ^ i615);
            int i618 = (i617 | (~i617)) & (~i617);
            int i619 = ~((i611 & 128) | (i611 ^ 128));
            int i710 = ((~i619) & i618) | ((~i618) & i619);
            int i711 = i618 & i619;
            int i712 = (i711 & i710) | (i710 ^ i711);
            int i713 = (i613 & (-129)) | (i614 & 128);
            int i714 = i613 & 128;
            int i715 = ~((i713 & i714) | (i713 ^ i714));
            int i716 = -(~(-(-(((i712 & i715) | (i712 ^ i715)) * (-52)))));
            int i717 = ((i519 & i716) + (i519 | i716)) - 1;
            int i718 = ~iIntValue;
            int i719 = ~((i718 & (-129)) | ((-129) ^ i718));
            int i810 = (-129) & i511;
            int i811 = ~((((-129) | i511) & (~i810)) | i810);
            int i812 = i719 ^ i811;
            int i813 = i719 & i811;
            byteArrayOutputStream2.write(i717 + (((i813 & i812) | (i812 ^ i813)) * 52));
            dVar.a.write(bArrArray2, iMin2, i511);
            int i814 = e;
            int i815 = i814 & 77;
            int i816 = (i814 ^ 77) | i815;
            d = ((i815 & i816) + (i816 | i815)) % 128;
        }
        int i91 = e;
        int i92 = i91 & 75;
        d = ((i92 - (~(-(-((i91 ^ 75) | i92))))) - 1) % 128;
        return dVar;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        d dVar = (d) objArr[0];
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) objArr[1];
        int i = e;
        d = ((((i & (-16)) | ((~i) & 15)) - (~(-(-((i & 15) << 1))))) - 1) % 128;
        try {
            byteArrayOutputStream.writeTo(dVar.a);
            int i2 = e;
            int i3 = i2 ^ 13;
            int i4 = (((i2 & 13) | i3) << 1) - i3;
            d = i4 % 128;
            if (i4 % 2 != 0) {
                return null;
            }
            throw null;
        } catch (IOException unused) {
            return null;
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        int i;
        int i2;
        int i3 = 0;
        byte[] bArr = (byte[]) objArr[0];
        e = (d + 125) % 128;
        while (i3 < 3) {
            int i4 = e;
            int i5 = i4 ^ 35;
            int i10 = ((i4 & 35) | i5) << 1;
            int i11 = -i5;
            int i12 = (i10 & i11) + (i10 | i11);
            int i13 = i12 % 128;
            d = i13;
            if (i12 % 2 == 0) {
                byte b = bArr[i3];
                throw null;
            }
            if (bArr[i3] != 0) {
                break;
            }
            int i14 = ((i13 ^ 31) | (i13 & 31)) << 1;
            int i15 = -(((~i13) & 31) | (i13 & (-32)));
            int i16 = (i14 & i15) + (i15 | i14);
            e = i16 % 128;
            if (i16 % 2 != 0) {
                int i17 = ((i3 | 21) << 1) - (i3 ^ 21);
                i = i17 ^ 22;
                i2 = (i17 & 22) << 1;
            } else {
                int i18 = (i3 ^ 23) + ((i3 & 23) << 1);
                i = i18 & (-22);
                i2 = i18 | (-22);
            }
            i3 = i + i2;
        }
        e = (d + 49) % 128;
        return Integer.valueOf(i3);
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        d dVar = (d) objArr[0];
        int i = e;
        int i2 = i ^ 125;
        int i3 = (i & 125) << 1;
        int i4 = (i2 & i3) + (i3 | i2);
        d = i4 % 128;
        int i5 = i4 % 2;
        byte[] byteArray = dVar.a.toByteArray();
        if (i5 == 0) {
            int i10 = 37 / 0;
        }
        int i11 = e;
        int i12 = i11 & 37;
        int i13 = i11 | 37;
        d = ((i12 ^ i13) + ((i13 & i12) << 1)) % 128;
        return byteArray;
    }

    private static /* synthetic */ Object i(Object[] objArr) throws IOException {
        d dVar = (d) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        int i = d;
        int i2 = i & 25;
        int i3 = (i ^ 25) | i2;
        e = (((i2 | i3) << 1) - (i3 ^ i2)) % 128;
        Object[] objArr2 = {dVar.a, bArr};
        int iMyPid = Process.myPid();
        a((int) SystemClock.uptimeMillis(), objArr2, 1312109407, -1312109405, iMyPid, Thread.currentThread().getPriority(), new Random().nextInt());
        int i4 = d + 117;
        e = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return dVar;
    }

    public static /* synthetic */ Object a(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) throws IOException {
        int i11 = ~((~i4) | i3);
        int i12 = ~((~i3) | i2);
        int i13 = i12 | i11;
        int i14 = i12 | (~((~i2) | i3));
        int i15 = i3 + i2 + i + (762724209 * i10) + (1201824936 * i5);
        int i16 = i15 * i15;
        int i17 = ((-126223985) * i3) + 43253760 + (1339426419 * i2) + ((-1465650404) * i11) + (1465650404 * i13) + (1414658446 * i14) + ((-1540882432) * i) + (1302855680 * i10) + (1514143744 * i5) + (1905524736 * i16);
        int i18 = ((i3 * 162561953) - 555857873) + (i2 * 162559997) + (i11 * 1956) + (i13 * (-1956)) + (i14 * 978) + (i * 162560975) + (i10 * 701011807) + (i5 * 237771736) + (i16 * (-223608832));
        switch (i17 + (i18 * i18 * 703332352)) {
            case 1:
                d dVar = (d) objArr[0];
                int iIntValue = ((Number) objArr[1]).intValue();
                int i19 = d;
                int i20 = ((i19 & 82) + (i19 | 82)) - 1;
                e = i20 % 128;
                if (i20 % 2 != 0) {
                    byte[] bArrArray = ByteBuffer.allocate(4).putInt(iIntValue).array();
                    int iIntValue2 = ((Integer) a((int) Runtime.getRuntime().freeMemory(), new Object[]{bArrArray}, -1996533399, 1996533409, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.elapsedRealtime())).intValue();
                    dVar.a.write(bArrArray, iIntValue2, bArrArray.length >> iIntValue2);
                    return dVar;
                }
                byte[] bArrArray2 = ByteBuffer.allocate(4).putInt(iIntValue).array();
                int iIntValue3 = ((Integer) a((int) Runtime.getRuntime().freeMemory(), new Object[]{bArrArray2}, -1996533399, 1996533409, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.elapsedRealtime())).intValue();
                ByteArrayOutputStream byteArrayOutputStream = dVar.a;
                int length = bArrArray2.length;
                int i21 = -iIntValue3;
                int i22 = ((length ^ i21) | (length & i21)) << 1;
                int i23 = -(((~length) & i21) | ((~i21) & length));
                byteArrayOutputStream.write(bArrArray2, iIntValue3, (i22 & i23) + (i23 | i22));
                return dVar;
            case 2:
                ByteArrayOutputStream byteArrayOutputStream2 = (ByteArrayOutputStream) objArr[0];
                byte[] bArr = (byte[]) objArr[1];
                int i24 = d;
                int i25 = (i24 ^ 107) + ((i24 & 107) << 1);
                e = i25 % 128;
                if (i25 % 2 != 0) {
                    byteArrayOutputStream2.write(bArr, 1, bArr.length);
                } else {
                    byteArrayOutputStream2.write(bArr, 0, bArr.length);
                }
                int i26 = e;
                d = ((i26 & 35) + (i26 | 35)) % 128;
                return null;
            case 3:
                d dVar2 = (d) objArr[0];
                byte[] bArr2 = (byte[]) objArr[1];
                int iIntValue4 = ((Number) objArr[2]).intValue();
                int i27 = d;
                int i28 = i27 & 117;
                int i29 = -(-((i27 ^ 117) | i28));
                int i30 = (i28 ^ i29) + ((i29 & i28) << 1);
                e = i30 % 128;
                int i31 = i30 % 2;
                dVar2.a.write(bArr2, 0, iIntValue4);
                if (i31 != 0) {
                }
                return dVar2;
            case 4:
                return e(objArr);
            case 5:
                d dVar3 = (d) objArr[0];
                d dVar4 = (d) objArr[1];
                int i32 = d;
                e = ((-2) - (((i32 & 2) + (2 | i32)) ^ (-1))) % 128;
                a((int) Process.getStartUptimeMillis(), new Object[]{dVar3, dVar4.a}, 992359206, -992359197, (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().maxMemory());
                int i33 = d;
                int i34 = i33 & 83;
                int i35 = (i33 | 83) & (~i34);
                int i36 = i34 << 1;
                e = ((i35 & i36) + (i35 | i36)) % 128;
                return dVar3;
            case 6:
                return a(objArr);
            case 7:
                d dVar5 = new d();
                d = (e + 43) % 128;
                return dVar5;
            case 8:
                return b(objArr);
            case 9:
                return c(objArr);
            case 10:
                return d(objArr);
            case 11:
                d dVar6 = (d) objArr[0];
                int iIntValue5 = ((Number) objArr[1]).intValue();
                d dVar7 = (d) objArr[2];
                int i37 = e;
                int i38 = ((i37 & 22) + (i37 | 22)) - 1;
                d = i38 % 128;
                if (i38 % 2 == 0) {
                    a((int) Process.getStartUptimeMillis(), new Object[]{dVar6, dVar7.a}, 992359206, -992359197, (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().maxMemory());
                    return dVar6;
                }
                a((int) Process.getStartUptimeMillis(), new Object[]{dVar6, dVar7.a}, 992359206, -992359197, (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().maxMemory());
                return dVar6;
            case 12:
                d dVar8 = (d) objArr[0];
                int iIntValue6 = ((Number) objArr[1]).intValue();
                byte[] bArr3 = (byte[]) objArr[2];
                int i39 = d;
                int i40 = (((i39 & (-120)) | ((~i39) & 119)) - (~(-(-((i39 & 119) << 1))))) - 1;
                e = i40 % 128;
                if (i40 % 2 != 0) {
                    a((int) SystemClock.uptimeMillis(), new Object[]{dVar8.a, bArr3}, 1312109407, -1312109405, Process.myPid(), Thread.currentThread().getPriority(), new Random().nextInt());
                } else {
                    a((int) SystemClock.uptimeMillis(), new Object[]{dVar8.a, bArr3}, 1312109407, -1312109405, Process.myPid(), Thread.currentThread().getPriority(), new Random().nextInt());
                }
                int i41 = d;
                e = ((((i41 | 108) << 1) - (i41 ^ 108)) - 1) % 128;
                return dVar8;
            case 13:
                return i(objArr);
            default:
                d dVar9 = (d) objArr[0];
                byte bByteValue = ((Byte) objArr[1]).byteValue();
                int i42 = e;
                int i43 = i42 & 87;
                int i44 = (i42 | 87) & (~i43);
                int i45 = -(-(i43 << 1));
                d = ((i44 ^ i45) + ((i44 & i45) << 1)) % 128;
                dVar9.a.write(bByteValue);
                int i46 = e;
                int i47 = i46 & 69;
                int i48 = -(-((i46 ^ 69) | i47));
                d = (((i47 | i48) << 1) - (i48 ^ i47)) % 128;
                return dVar9;
        }
    }

    public final int e() {
        Object[] objArr = {this};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        return ((Integer) a(Thread.activeCount(), objArr, 1817259787, -1817259781, iMaxMemory, (int) Runtime.getRuntime().freeMemory(), Process.myUid())).intValue();
    }

    public final d e(int i) {
        Object[] objArr = {this, Integer.valueOf(i)};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return (d) a(new Random().nextInt(), objArr, -2000334453, 2000334454, startUptimeMillis, Thread.activeCount(), (int) Runtime.getRuntime().freeMemory());
    }

    private static void c(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr) throws IOException {
        int iMyPid = Process.myPid();
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        a(iUptimeMillis, new Object[]{byteArrayOutputStream, bArr}, 1312109407, -1312109405, iMyPid, Thread.currentThread().getPriority(), new Random().nextInt());
    }

    public final d c(byte[] bArr) {
        Object[] objArr = {this, bArr};
        int i = (int) Runtime.getRuntime().totalMemory();
        return (d) a((int) Process.getElapsedCpuTime(), objArr, 254970047, -254970034, i, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory());
    }

    public final d c(byte b) {
        Object[] objArr = {this, Byte.valueOf(b)};
        int iMyUid = Process.myUid();
        return (d) a((int) Runtime.getRuntime().freeMemory(), objArr, -1064462206, 1064462206, iMyUid, new Random().nextInt(1137216557), (int) SystemClock.uptimeMillis());
    }

    public final d c(int i, byte[] bArr) {
        Object[] objArr = {this, Integer.valueOf(i), bArr};
        int id = (int) Thread.currentThread().getId();
        return (d) a((int) SystemClock.uptimeMillis(), objArr, -1081651442, 1081651454, id, new Random().nextInt(60876626), (int) Process.getStartUptimeMillis());
    }

    public final byte[] d() {
        Object[] objArr = {this};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        return (byte[]) a((int) Process.getStartUptimeMillis(), objArr, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
    }

    private void b(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        a(startUptimeMillis, new Object[]{this, byteArrayOutputStream}, 992359206, -992359197, startElapsedRealtime, (int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().maxMemory());
    }

    public final d d(int i, int i2) {
        Object[] objArr = {this, Integer.valueOf(i), Integer.valueOf(i2)};
        int iMyTid = Process.myTid();
        return (d) a((int) Process.getStartUptimeMillis(), objArr, -887943845, 887943853, iMyTid, (int) Process.getStartElapsedRealtime(), new Random().nextInt());
    }

    private static int b(byte[] bArr) {
        Object[] objArr = {bArr};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return ((Integer) a((int) Runtime.getRuntime().freeMemory(), objArr, -1996533399, 1996533409, startUptimeMillis, (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.elapsedRealtime())).intValue();
    }

    public final d d(int i, d dVar) {
        Object[] objArr = {this, Integer.valueOf(i), dVar};
        int iNextInt = new Random().nextInt(256431775);
        return (d) a(Process.myTid(), objArr, -1054305327, 1054305338, iNextInt, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime());
    }

    public final d b(d dVar) {
        Object[] objArr = {this, dVar};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return (d) a((int) Process.getElapsedCpuTime(), objArr, -1015352927, 1015352932, startUptimeMillis, (int) Process.getElapsedCpuTime(), new Random().nextInt());
    }

    public static d a() {
        int priority = Thread.currentThread().getPriority();
        return (d) a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime());
    }

    public final d a(byte[] bArr, int i) {
        Object[] objArr = {this, bArr, Integer.valueOf(i)};
        int i2 = (int) Runtime.getRuntime().totalMemory();
        return (d) a(Process.myUid(), objArr, -202735175, 202735178, i2, (int) SystemClock.uptimeMillis(), (int) Process.getStartElapsedRealtime());
    }
}
