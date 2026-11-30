package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.BitOperation;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class SharedSecretKeysetFlags extends KeysetFlags {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final byte[] $$h = null;
    private static final int $$i = 0;
    private static int $10;
    private static int $11;
    private static int[] c;
    private static int d;
    private static int e;

    static class Builder extends KeysetFlags.Builder<Builder> {
        private Builder() {
        }

        public SharedSecretKeysetFlags build() {
            withContact(false);
            withContactless(false);
            return new SharedSecretKeysetFlags(new byte[]{(byte) BitOperation.setBit(commonFlags(KeysetFlags.KeyType.SHARED_SECRET), 4, true), (byte) BitOperation.setBit(0, 5, true)});
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$j(byte r7, short r8, short r9) {
        /*
            int r9 = r9 * 2
            int r9 = r9 + 1
            int r8 = r8 + 66
            byte[] r0 = com.assaabloy.seos.access.domain.SharedSecretKeysetFlags.$$h
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2b
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r6
        L2b:
            int r8 = -r8
            int r8 = r8 + r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.SharedSecretKeysetFlags.$$j(byte, short, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        e = 1;
        c = new int[]{1564331193, 409093843, 1144018642, 345819180, 1069465579, 772358868, -460182672, 525864862, 1882967260, -1584052187, -382917950, -451645602, -1689780288, -24560759, 627041193, 495839849, -850133016, -912432467};
    }

    SharedSecretKeysetFlags(byte[] bArr) {
        super(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x063c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x04f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x02c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:29:0x02d3 A[Catch: all -> 0x085a, TryCatch #7 {all -> 0x085a, blocks: (B:27:0x02cb, B:29:0x02d3, B:30:0x030d), top: B:110:0x02cb }] */
    /* JADX WARN: Code duplicated, block: B:33:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x044a  */
    /* JADX WARN: Code duplicated, block: B:37:0x04f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0523  */
    /* JADX WARN: Code duplicated, block: B:42:0x0534 A[Catch: Exception -> 0x0592, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x0592, blocks: (B:38:0x04f9, B:42:0x0534, B:47:0x0574, B:48:0x057c, B:50:0x0583, B:52:0x058b, B:53:0x0591, B:43:0x053e), top: B:115:0x04f9, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0568  */
    /* JADX WARN: Code duplicated, block: B:47:0x0574 A[Catch: Exception -> 0x0592, TRY_ENTER, TryCatch #10 {Exception -> 0x0592, blocks: (B:38:0x04f9, B:42:0x0534, B:47:0x0574, B:48:0x057c, B:50:0x0583, B:52:0x058b, B:53:0x0591, B:43:0x053e), top: B:115:0x04f9, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x057c A[Catch: Exception -> 0x0592, TRY_LEAVE, TryCatch #10 {Exception -> 0x0592, blocks: (B:38:0x04f9, B:42:0x0534, B:47:0x0574, B:48:0x057c, B:50:0x0583, B:52:0x058b, B:53:0x0591, B:43:0x053e), top: B:115:0x04f9, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0583 A[Catch: Exception -> 0x0592, TRY_ENTER, TryCatch #10 {Exception -> 0x0592, blocks: (B:38:0x04f9, B:42:0x0534, B:47:0x0574, B:48:0x057c, B:50:0x0583, B:52:0x058b, B:53:0x0591, B:43:0x053e), top: B:115:0x04f9, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:58:0x05ff A[Catch: Exception -> 0x05fd, TRY_LEAVE, TryCatch #4 {Exception -> 0x05fd, blocks: (B:55:0x059b, B:58:0x05ff, B:60:0x062b, B:62:0x0633, B:63:0x0639, B:59:0x0609), top: B:105:0x059b, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0664  */
    /* JADX WARN: Code duplicated, block: B:69:0x0672 A[Catch: Exception -> 0x0670, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0670, blocks: (B:65:0x063c, B:69:0x0672, B:71:0x069d, B:74:0x06b1, B:75:0x06b7, B:70:0x067c), top: B:100:0x063c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:79:0x06c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:83:0x0775  */
    /* JADX WARN: Code duplicated, block: B:86:0x0858 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0859  */
    public static Object[] b(int i, int i2) throws Throwable {
        char c2;
        int i3;
        Object[] objArr;
        Object objE;
        int i4;
        int i5;
        int startUptimeMillis;
        int i10;
        int i11;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        int i12;
        int i13;
        File file;
        FileReader fileReader;
        BufferedReader bufferedReader;
        Object[] objArr3;
        int i14;
        File file2;
        FileReader fileReader2;
        BufferedReader bufferedReader2;
        File file3;
        FileReader fileReader3;
        BufferedReader bufferedReader3;
        String line;
        Object[] objArr4;
        int i15;
        int i16 = 16;
        try {
            Object[] objArr5 = new Object[1];
            f(new int[]{2015056725, -510605576, 1145823128, 828947089, 2033550693, -1930564958, 1861349575, 541937819, 1910628381, -1915340877}, 19 - (ViewConfiguration.getEdgeSlop() >> 16), objArr5);
            String str2 = (String) objArr5[0];
            int[] iArr = {746826841, 368549109, -238465025, 1186369243, 1354871224, -751517597, 1145823128, 828947089, 1460206689, -129448488};
            int touchSlop = ViewConfiguration.getTouchSlop() >> 8;
            try {
                c2 = 3;
                try {
                    int iNextInt = new Random().nextInt(2090010897);
                    int i17 = touchSlop * (-375);
                    i3 = 18;
                    int i18 = (i17 ^ (-6750)) + ((i17 & (-6750)) << 1);
                    int i19 = ~touchSlop;
                    int i20 = ~((i19 ^ (-19)) | (i19 & (-19)));
                    int i21 = (iNextInt ^ i20) | (i20 & iNextInt);
                    i16 = 16;
                    int i22 = ~(touchSlop | 18);
                    int i23 = (i18 - (~(-(-(((i21 ^ i22) | (i22 & i21)) * 376))))) - 1;
                    int i24 = ~iNextInt;
                    int i25 = ~((i24 & touchSlop) | (i24 ^ touchSlop));
                    int i26 = ~((touchSlop ^ 18) | (touchSlop & 18));
                    int i27 = ~(iNextInt | (~touchSlop));
                    int i28 = ((i23 + (((i25 ^ i26) | (i25 & i26)) * (-376))) - (~(-(-(((i27 & 18) | (i27 ^ 18)) * 376))))) - 1;
                    try {
                        Object[] objArr6 = new Object[1];
                        f(iArr, i28, objArr6);
                        String[] strArr = {str2, (String) objArr6[0]};
                        int i29 = 0;
                        while (true) {
                            if (i29 >= 2) {
                                int[] iArr2 = new int[1];
                                objArr = new Object[]{new int[]{i}, new int[]{i}, null, iArr2};
                                int i30 = ~i;
                                int i31 = 247415542 + ((i | 776074013) * (-859)) + (((~(776074013 | i30)) | (~((-738202374) | i))) * 859) + (((~(48360568 | i30)) | (-786562942)) * 859);
                                int i32 = (i31 << 1) - i31;
                                int i33 = i32 * (-209);
                                int i34 = -(-(i2 * (-209)));
                                int i35 = (i33 & i34) + (i33 | i34);
                                int i36 = ~i32;
                                int i37 = ~i2;
                                int i38 = (i35 - (~((~((i36 ^ i37) | (i36 & i37))) * 210))) - 1;
                                int i39 = ~((i37 & i30) | (i37 ^ i30));
                                int i40 = ~((i36 ^ i) | (i36 & i));
                                int i41 = (i38 - (~(-(-(((i39 ^ i40) | (i39 & i40)) * 210))))) - 1;
                                int i42 = i30 | i36;
                                int i43 = ~((i42 & i2) | (i42 ^ i2));
                                int i44 = ~i2;
                                int i45 = (i32 & i44) | (i44 ^ i32);
                                int i46 = ~((i45 & i) | (i45 ^ i));
                                int i47 = -(-(((i46 & i43) | (i43 ^ i46)) * 210));
                                int i48 = (i41 ^ i47) + ((i47 & i41) << 1);
                                int i49 = (i48 << 13) ^ i48;
                                int i50 = i49 >>> 17;
                                int i51 = (i49 | i50) & (~(i49 & i50));
                                int i52 = i51 << 5;
                                iArr2[0] = ((~i51) & i52) | ((~i52) & i51);
                                break;
                            }
                            String str3 = strArr[i29];
                            Object[] objArr7 = new Object[1];
                            f(new int[]{-2139296431, -1188376908, 327252365, 1330099227, -1447160923, -250060120, 695943303, -19619481}, 15 - (~TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), objArr7);
                            Class<?> cls = Class.forName((String) objArr7[0]);
                            if (((Boolean) cls.getMethod(str3, null).invoke(cls, null)).booleanValue()) {
                                int i53 = e;
                                d = (((i53 | 65) << 1) - (i53 ^ 65)) % 128;
                                objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                                int i54 = ((((~(elapsedCpuTime | 354515684)) | 373197760) * 56) - 1000493860) + (((~((~elapsedCpuTime) | 373197760)) | 354515684) * 56) + 16;
                                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                int i55 = i54 * 398;
                                int i56 = -(-(i2 * (-396)));
                                int i57 = (i55 & i56) + (i55 | i56);
                                int i58 = ~i54;
                                int i59 = ~iMaxMemory;
                                int i60 = ~((i58 ^ i59) | (i58 & i59));
                                int i61 = ~i54;
                                int i62 = ~((i61 ^ i2) | (i61 & i2));
                                int i63 = (i60 ^ i62) | (i60 & i62);
                                int i64 = ~(i59 | i2);
                                int i65 = ((i64 & i63) | (i63 ^ i64)) * (-397);
                                int i66 = (i58 & i2) | (i58 ^ i2);
                                int i67 = (i57 ^ i65) + ((i65 & i57) << 1) + ((~i66) * (-397));
                                int i68 = ~i66;
                                int i69 = (iMaxMemory & i68) | (iMaxMemory ^ i68);
                                int i70 = ~((~i2) | i54);
                                int i71 = -(-(((i69 & i70) | (i69 ^ i70)) * 397));
                                int i72 = (i67 ^ i71) + ((i71 & i67) << 1);
                                int i73 = i72 << 13;
                                int i74 = (i73 | i72) & (~(i72 & i73));
                                int i75 = i74 >>> 17;
                                int i76 = (i74 | i75) & (~(i74 & i75));
                                int i77 = i76 << 5;
                                ((int[]) objArr[3])[0] = (i76 | i77) & (~(i76 & i77));
                                break;
                            }
                            int i78 = (i29 ^ 5) + ((i29 & 5) << 1);
                            i29 = (i78 ^ (-4)) + ((i78 & (-4)) << 1);
                        }
                    } catch (Exception unused) {
                        int i79 = (~(i & 2)) & (i | 2);
                        objArr = new Object[4];
                        objArr[0] = new int[]{i};
                        objArr[1] = new int[]{i79};
                        objArr[c2] = new int[1];
                        objArr[2] = null;
                        int i80 = ~(Thread.activeCount() | (-127841279));
                        int i81 = (((-939441152) | i80) * (-196)) + 1121056224 + ((i80 | 811599873) * 196);
                        int i82 = i81 * 421;
                        int i83 = ((((((-6704) | i82) << 1) - (i82 ^ (-6704))) - (~(-(-((~((i81 ^ i) | (i81 & i))) * 420))))) - 1) + (((i81 ^ (-17)) | (i81 & (-17))) * (-420));
                        int i84 = ~i81;
                        int i85 = ~((i84 & (-17)) | ((-17) ^ i84));
                        int i86 = ~(i81 | (~i));
                        int i87 = -(-(i83 + (((i85 & i86) | (i85 ^ i86)) * 420)));
                        int i88 = (i2 & i87) + (i87 | i2);
                        int i89 = i88 << 13;
                        int i90 = (i89 | i88) & (~(i88 & i89));
                        int i91 = i90 >>> 17;
                        int i92 = ((~i90) & i91) | ((~i91) & i90);
                        int i93 = i92 << 5;
                        ((int[]) objArr[c2])[0] = (i92 | i93) & (~(i92 & i93));
                    }
                } catch (Exception unused2) {
                    i3 = 18;
                    int i710 = (~(i & 2)) & (i | 2);
                    objArr = new Object[4];
                    objArr[0] = new int[]{i};
                    objArr[1] = new int[]{i710};
                    objArr[c2] = new int[1];
                    objArr[2] = null;
                    int i810 = ~(Thread.activeCount() | (-127841279));
                    int i811 = (((-939441152) | i810) * (-196)) + 1121056224 + ((i810 | 811599873) * 196);
                    int i812 = i811 * 421;
                    int i813 = ((((((-6704) | i812) << 1) - (i812 ^ (-6704))) - (~(-(-((~((i811 ^ i) | (i811 & i))) * 420))))) - 1) + (((i811 ^ (-17)) | (i811 & (-17))) * (-420));
                    int i814 = ~i811;
                    int i815 = ~((i814 & (-17)) | ((-17) ^ i814));
                    int i816 = ~(i811 | (~i));
                    int i817 = -(-(i813 + (((i815 & i816) | (i815 ^ i816)) * 420)));
                    int i818 = (i2 & i817) + (i817 | i2);
                    int i819 = i818 << 13;
                    int i94 = (i819 | i818) & (~(i818 & i819));
                    int i95 = i94 >>> 17;
                    int i96 = ((~i94) & i95) | ((~i95) & i94);
                    int i97 = i96 << 5;
                    ((int[]) objArr[c2])[0] = (i96 | i97) & (~(i96 & i97));
                    if (i != ((int[]) objArr[1])[0]) {
                        return objArr;
                    }
                    try {
                        objE = e.e(1828678542);
                        if (objE == null) {
                            int packedPositionGroup = 1915 - ExpandableListView.getPackedPositionGroup(0L);
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char cMyTid = (char) ((Process.myTid() >> 22) + 51163);
                            byte b = (byte) 0;
                            byte b2 = (byte) (b - 1);
                            Object[] objArr8 = new Object[1];
                            j(b, b2, (byte) (b2 + 1), objArr8);
                            objE = e.a(packedPositionGroup, iIndexOf, cMyTid, -895790441, false, (String) objArr8[0], new Class[0]);
                        }
                        long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                        long j = -655609542;
                        long j2 = (((long) 784) * j) + (((long) (-782)) * jLongValue);
                        long j3 = -783;
                        long j4 = -1;
                        long j5 = j ^ j4;
                        long j10 = ((long) i) ^ j4;
                        long j11 = j2 + ((jLongValue ^ j4) * j3) + (j3 * (((j5 | j10) | jLongValue) ^ j4)) + (((long) 783) * ((j4 ^ (j10 | jLongValue)) | j5)) + ((long) 1004808365);
                        i4 = ((int) (j11 >> 32)) & (((((~(616681506 | i)) | (-2129524208)) * (-566)) - 1282632438) + ((~((-1512842702) | i)) * 566));
                        i5 = (int) j11;
                        startUptimeMillis = (int) Process.getStartUptimeMillis();
                        i10 = ~startUptimeMillis;
                        if ((i4 | (i5 & ((-1687905466) + (((~((-2087582290) | i10)) | 770158596) * (-90)) + (((~((-2087582290) | startUptimeMillis)) | (-2112879190)) * (-45)) + (((~(startUptimeMillis | (-770158597))) | (-2087582290) | (~(i10 | 770158596))) * 45)))) == 1) {
                            i11 = i;
                            int i98 = (i & (-11)) | ((~i11) & 10);
                            objArr2 = new Object[4];
                            objArr2[0] = new int[]{i11};
                            objArr2[1] = new int[]{i98};
                            objArr2[c2] = new int[1];
                            objArr2[2] = null;
                            int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                            int i99 = ((1219340068 + (((-1715) | (~iMaxMemory2)) * (-490))) + (((~(iMaxMemory2 | (-139841459))) | 139839744) * 490)) - 294464798;
                            int i100 = ((i99 | 16) << 1) - (i99 ^ 16);
                            int iNextInt2 = new Random().nextInt(1834180491);
                            int i101 = ((i100 * 784) - (~(i2 * (-782)))) - 1;
                            int i102 = (~i2) * (-783);
                            int i103 = (i101 & i102) + (i101 | i102);
                            int i104 = ~i100;
                            int i105 = ~iNextInt2;
                            int i106 = (i104 ^ i105) | (i104 & i105);
                            int i107 = -(-((~((i106 & i2) | (i106 ^ i2))) * (-783)));
                            int i108 = ((i103 | i107) << 1) - (i107 ^ i103);
                            int i109 = ~(i105 | i2);
                            int i110 = -(-(((i104 & i109) | (i104 ^ i109)) * 783));
                            int i111 = (i108 ^ i110) + ((i110 & i108) << 1);
                            int i112 = (i111 << 13) ^ i111;
                            int i113 = i112 >>> 17;
                            int i114 = (i112 | i113) & (~(i112 & i113));
                            int i115 = i114 << 5;
                            ((int[]) objArr2[c2])[0] = ((~i114) & i115) | ((~i115) & i114);
                        } else {
                            i11 = i;
                            objArr2 = new Object[4];
                            objArr2[0] = new int[]{i11};
                            objArr2[1] = new int[]{i11};
                            objArr2[c2] = new int[1];
                            objArr2[2] = null;
                            int i116 = ~i11;
                            int i117 = (-570696698) + ((~((-559745640) | i116)) * 979) + ((i11 | 167967805) * (-979)) + (((~(i116 | 167967805)) | (~((-559745640) | i11))) * 979);
                            int id = (int) Thread.currentThread().getId();
                            int i118 = (i117 * 905) + (i2 * (-903));
                            int i119 = ~i117;
                            int i120 = ~((i119 ^ id) | (i119 & id));
                            int i121 = ~id;
                            int i122 = ~((i121 ^ i2) | (i121 & i2));
                            int i123 = ((i120 & i122) | (i120 ^ i122)) * (-1808);
                            int i124 = ((i118 | i123) << 1) - (i118 ^ i123);
                            int i125 = ~i117;
                            int i126 = ~i2;
                            int i127 = ~((i125 & i126) | (i125 ^ i126) | id);
                            int i128 = (i117 & i121) | (i121 ^ i117);
                            int i129 = ~((i128 ^ i2) | (i128 & i2));
                            int i130 = i124 + (((i127 & i129) | (i127 ^ i129)) * 904);
                            int i131 = ~((i119 ^ i2) | (i119 & i2));
                            int i132 = ~(id | (~i2));
                            int i133 = (i130 - (~((((i132 & i131) | (i131 ^ i132)) | (~i128)) * 904))) - 1;
                            int i134 = i133 << 13;
                            int i135 = (i134 | i133) & (~(i133 & i134));
                            int i136 = i135 >>> 17;
                            int i137 = ((~i135) & i136) | ((~i136) & i135);
                            int i138 = i137 << 5;
                            ((int[]) objArr2[c2])[0] = (i137 | i138) & (~(i137 & i138));
                        }
                        if (i11 != ((int[]) objArr2[1])[0]) {
                            return objArr2;
                        }
                        try {
                            int i139 = -(-View.getDefaultSize(0, 0));
                            int i140 = ((i139 | 40) << 1) - (i139 ^ 40);
                            Object[] objArr9 = new Object[1];
                            f(new int[]{-1481124427, 2077571327, -209884542, -1426241103, 1404929795, 789103781, 714372932, -1005040330, -688488242, 1577789714, 1001808660, -882181745, 1123576689, -1557678219, 768303895, 669984113, -1896694187, -832529260, -785358933, -422106675}, i140, objArr9);
                            file3 = new File((String) objArr9[0]);
                            if (file3.canRead()) {
                                fileReader3 = new FileReader(file3);
                                bufferedReader3 = new BufferedReader(fileReader3);
                                try {
                                    line = bufferedReader3.readLine();
                                    int i141 = -TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                    int i142 = ((i141 | 3) << 1) - (i141 ^ 3);
                                    objArr4 = new Object[1];
                                    f(new int[]{1897254659, -1286114151}, i142, objArr4);
                                    if (line.equals((String) objArr4[0])) {
                                        fileReader3.close();
                                        bufferedReader3.close();
                                        d = (e + 15) % 128;
                                        str = null;
                                    } else {
                                        i15 = e + 17;
                                        d = i15 % 128;
                                        if (i15 % 2 != 0) {
                                            fileReader3.close();
                                            bufferedReader3.close();
                                            throw null;
                                        }
                                        fileReader3.close();
                                        bufferedReader3.close();
                                        str = line;
                                    }
                                } catch (Throwable th2) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    throw th2;
                                }
                            } else {
                                Process.myTid();
                                Process.myUid();
                                e = (d + 49) % 128;
                                str = null;
                            }
                        } catch (Exception unused3) {
                        }
                        try {
                            int[] iArr3 = new int[i16];
                            // fill-array-data instruction
                            iArr3[0] = 1077307464;
                            iArr3[1] = 99303280;
                            iArr3[2] = -2097555734;
                            iArr3[3] = -291892975;
                            iArr3[4] = 1020913171;
                            iArr3[5] = 478361734;
                            iArr3[6] = -573454740;
                            iArr3[7] = -1445216373;
                            iArr3[8] = 646826394;
                            iArr3[9] = 378439561;
                            iArr3[10] = -323719088;
                            iArr3[11] = 652033266;
                            iArr3[12] = 2030090397;
                            iArr3[13] = -1273688163;
                            iArr3[14] = -1352772668;
                            iArr3[15] = 177188275;
                            int i143 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                            int i144 = ~i143;
                            int i145 = ~((i144 ^ (-31)) | (i144 & (-31)));
                            int i146 = ~i143;
                            int i147 = ~startElapsedRealtime;
                            int i148 = (i143 * 483) + 7260 + ((i145 | (~((i146 & i147) | (i146 ^ i147)))) * (-241));
                            int i149 = -(-(((i143 ^ 30) | (i143 & 30)) * (-482)));
                            int i150 = (i148 ^ i149) + ((i148 & i149) << 1);
                            int i151 = ~(i143 | (-31));
                            int i152 = (~startElapsedRealtime) | i144;
                            int i153 = ~((i152 & 30) | (i152 ^ 30));
                            int i154 = ((i151 & i153) | (i151 ^ i153)) * 241;
                            int i155 = ((i150 | i154) << 1) - (i154 ^ i150);
                            Object[] objArr10 = new Object[1];
                            f(iArr3, i155, objArr10);
                            file2 = new File((String) objArr10[0]);
                            if (file2.canRead()) {
                                fileReader2 = new FileReader(file2);
                                bufferedReader2 = new BufferedReader(fileReader2);
                                try {
                                    String line2 = bufferedReader2.readLine();
                                    Object[] objArr11 = new Object[1];
                                    f(new int[]{307025085, 1041907421}, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr11);
                                    zEquals = line2.equals((String) objArr11[0]);
                                    fileReader2.close();
                                    bufferedReader2.close();
                                } catch (Throwable th3) {
                                    fileReader2.close();
                                    bufferedReader2.close();
                                    throw th3;
                                }
                            } else {
                                zEquals = false;
                            }
                        } catch (Exception unused4) {
                            zEquals = false;
                        }
                        if (zEquals) {
                            try {
                                int[] iArr4 = new int[i3];
                                // fill-array-data instruction
                                iArr4[0] = -1481124427;
                                iArr4[1] = 2077571327;
                                iArr4[2] = -209884542;
                                iArr4[3] = -1426241103;
                                iArr4[4] = 1404929795;
                                iArr4[5] = 789103781;
                                iArr4[6] = 714372932;
                                iArr4[7] = -1005040330;
                                iArr4[8] = -688488242;
                                iArr4[9] = 1577789714;
                                iArr4[10] = 1001808660;
                                iArr4[11] = -882181745;
                                iArr4[12] = -688488242;
                                iArr4[13] = 1577789714;
                                iArr4[14] = 1001808660;
                                iArr4[15] = -882181745;
                                iArr4[16] = 1965607582;
                                iArr4[17] = -436521532;
                                int i156 = -(-View.getDefaultSize(0, 0));
                                int i157 = (i156 & 36) + (i156 | 36);
                                Object[] objArr12 = new Object[1];
                                f(iArr4, i157, objArr12);
                                file = new File((String) objArr12[0]);
                                if (file.canRead()) {
                                    fileReader = new FileReader(file);
                                    bufferedReader = new BufferedReader(fileReader);
                                    try {
                                        String line3 = bufferedReader.readLine();
                                        Object[] objArr13 = new Object[1];
                                        f(new int[]{307025085, 1041907421}, -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr13);
                                        zEquals2 = line3.equals((String) objArr13[0]);
                                        fileReader.close();
                                        bufferedReader.close();
                                        int i158 = e;
                                        d = ((i158 ^ 27) + ((i158 & 27) << 1)) % 128;
                                    } catch (Throwable th4) {
                                        fileReader.close();
                                        bufferedReader.close();
                                        throw th4;
                                    }
                                } else {
                                    int i159 = d;
                                    e = ((i159 ^ 13) + ((i159 & 13) << 1)) % 128;
                                    zEquals2 = false;
                                }
                            } catch (Exception unused5) {
                                zEquals2 = false;
                            }
                            if (zEquals2) {
                                i12 = e;
                                i13 = (i12 & 15) + (i12 | 15);
                                d = i13 % 128;
                                if (i13 % 2 != 0) {
                                    throw null;
                                }
                                if (str != null) {
                                    d = (i12 + 43) % 128;
                                    int i160 = (~(i11 & 20)) & (i11 | 20);
                                    Object[] objArr14 = new Object[4];
                                    objArr14[0] = new int[]{i11};
                                    objArr14[1] = new int[]{i160};
                                    objArr14[c2] = new int[1];
                                    objArr14[2] = str;
                                    int i161 = (-889321654) + ((~(450886611 | i11)) * (-301)) + (((~((-311229138) | i11)) | (~((~i11) | 416484307))) * (-301)) + (((-311229138) | (~(i11 | (-416484308)))) * 301);
                                    int i162 = (i161 ^ 16) + ((i161 & 16) << 1);
                                    int iMyUid = Process.myUid();
                                    int i163 = i162 * (-55);
                                    int i164 = i2 * (-55);
                                    int i165 = (i163 & i164) + (i163 | i164);
                                    int i166 = ~((i162 ^ iMyUid) | (i162 & iMyUid));
                                    int i167 = -(-(((i166 & i2) | (i2 ^ i166)) * 56));
                                    int i168 = (((i165 ^ i167) + ((i167 & i165) << 1)) - (~(-(-((~((i162 ^ i2) | (i162 & i2))) * (-56)))))) - 1;
                                    int i169 = ~iMyUid;
                                    int i170 = ~((i169 & i2) | (i169 ^ i2));
                                    int i171 = ((i162 & i170) | (i162 ^ i170)) * 56;
                                    int i172 = (i168 & i171) + (i171 | i168);
                                    int i173 = i172 << 13;
                                    int i174 = (i173 | i172) & (~(i172 & i173));
                                    int i175 = i174 >>> 17;
                                    int i176 = ((~i174) & i175) | ((~i175) & i174);
                                    ((int[]) objArr14[c2])[0] = i176 ^ (i176 << 5);
                                    return objArr14;
                                }
                            }
                        }
                        objArr3 = new Object[4];
                        objArr3[0] = new int[]{i11};
                        objArr3[1] = new int[]{i11};
                        objArr3[c2] = new int[1];
                        objArr3[2] = null;
                        int i177 = ((~((-496259) | i11)) * 521) - 1571604606;
                        int i178 = ~i11;
                        int i179 = i177 + (((~((-496259) | i178)) | 135816208) * 521);
                        int i180 = -(-(i179 * 503));
                        int i181 = (((i180 << 1) - i180) - (~(i179 * (-502)))) - 1;
                        int i182 = ~(((-1) ^ i178) | i178);
                        int i183 = ~(i179 | i11);
                        int i184 = -(-(((i182 & i183) | (i182 ^ i183)) * (-502)));
                        int i185 = ((i181 | i184) << 1) - (i184 ^ i181);
                        int i186 = ~(i178 | ((-1) ^ i178) | i179);
                        int i187 = ~((i11 & i179) | (i179 ^ i11));
                        int i188 = -(-(((i187 & i186) | (i186 ^ i187)) * 502));
                        int i189 = (i185 & i188) + (i188 | i185);
                        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                        int i190 = ((i189 * 522) - (~(-(-(i2 * (-520)))))) - 1;
                        int i191 = ~iElapsedRealtime;
                        int i192 = ((~((i191 ^ i2) | (i191 & i2))) | i189) * (-1042);
                        int i193 = (i190 ^ i192) + ((i190 & i192) << 1);
                        int i194 = -(-(((i2 ^ iElapsedRealtime) | (i2 & iElapsedRealtime)) * 521));
                        int i195 = ((i193 | i194) << 1) - (i194 ^ i193);
                        int i196 = ~i189;
                        int i197 = ~i2;
                        int i198 = ~((i197 & i196) | (i196 ^ i197));
                        int i199 = ~((iElapsedRealtime & i196) | (i196 ^ iElapsedRealtime));
                        int i200 = (i199 & i198) | (i198 ^ i199);
                        int i201 = (i189 & i191) | (i191 ^ i189);
                        int i202 = ~((i2 & i201) | (i201 ^ i2));
                        int i203 = -(-(((i200 & i202) | (i200 ^ i202)) * 521));
                        int i204 = (i195 & i203) + (i203 | i195);
                        int i205 = i204 << 13;
                        int i206 = (i205 | i204) & (~(i204 & i205));
                        int i207 = i206 >>> 17;
                        int i208 = ((~i206) & i207) | ((~i207) & i206);
                        int i209 = i208 << 5;
                        ((int[]) objArr3[c2])[0] = ((~i208) & i209) | ((~i209) & i208);
                        int i210 = d;
                        i14 = ((i210 | 121) << 1) - (i210 ^ 121);
                        e = i14 % 128;
                        if (i14 % 2 != 0) {
                            return objArr3;
                        }
                        throw null;
                    } catch (Throwable th5) {
                        Throwable cause = th5.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th5;
                    }
                }
            } catch (Exception unused6) {
                c2 = 3;
                i3 = 18;
                int i711 = (~(i & 2)) & (i | 2);
                objArr = new Object[4];
                objArr[0] = new int[]{i};
                objArr[1] = new int[]{i711};
                objArr[c2] = new int[1];
                objArr[2] = null;
                int i8110 = ~(Thread.activeCount() | (-127841279));
                int i8111 = (((-939441152) | i8110) * (-196)) + 1121056224 + ((i8110 | 811599873) * 196);
                int i8112 = i8111 * 421;
                int i8113 = ((((((-6704) | i8112) << 1) - (i8112 ^ (-6704))) - (~(-(-((~((i8111 ^ i) | (i8111 & i))) * 420))))) - 1) + (((i8111 ^ (-17)) | (i8111 & (-17))) * (-420));
                int i8114 = ~i8111;
                int i8115 = ~((i8114 & (-17)) | ((-17) ^ i8114));
                int i8116 = ~(i8111 | (~i));
                int i8117 = -(-(i8113 + (((i8115 & i8116) | (i8115 ^ i8116)) * 420)));
                int i8118 = (i2 & i8117) + (i8117 | i2);
                int i8119 = i8118 << 13;
                int i910 = (i8119 | i8118) & (~(i8118 & i8119));
                int i911 = i910 >>> 17;
                int i912 = ((~i910) & i911) | ((~i911) & i910);
                int i913 = i912 << 5;
                ((int[]) objArr[c2])[0] = (i912 | i913) & (~(i912 & i913));
                if (i != ((int[]) objArr[1])[0]) {
                    return objArr;
                }
                objE = e.e(1828678542);
                if (objE == null) {
                    int packedPositionGroup2 = 1915 - ExpandableListView.getPackedPositionGroup(0L);
                    int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char cMyTid2 = (char) ((Process.myTid() >> 22) + 51163);
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    Object[] objArr15 = new Object[1];
                    j(b3, b4, (byte) (b4 + 1), objArr15);
                    objE = e.a(packedPositionGroup2, iIndexOf2, cMyTid2, -895790441, false, (String) objArr15[0], new Class[0]);
                }
                long jLongValue2 = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j12 = -655609542;
                long j13 = (((long) 784) * j12) + (((long) (-782)) * jLongValue2);
                long j14 = -783;
                long j15 = -1;
                long j16 = j12 ^ j15;
                long j17 = ((long) i) ^ j15;
                long j18 = j13 + ((jLongValue2 ^ j15) * j14) + (j14 * (((j16 | j17) | jLongValue2) ^ j15)) + (((long) 783) * ((j15 ^ (j17 | jLongValue2)) | j16)) + ((long) 1004808365);
                i4 = ((int) (j18 >> 32)) & (((((~(616681506 | i)) | (-2129524208)) * (-566)) - 1282632438) + ((~((-1512842702) | i)) * 566));
                i5 = (int) j18;
                startUptimeMillis = (int) Process.getStartUptimeMillis();
                i10 = ~startUptimeMillis;
                if ((i4 | (i5 & ((-1687905466) + (((~((-2087582290) | i10)) | 770158596) * (-90)) + (((~((-2087582290) | startUptimeMillis)) | (-2112879190)) * (-45)) + (((~(startUptimeMillis | (-770158597))) | (-2087582290) | (~(i10 | 770158596))) * 45)))) == 1) {
                    i11 = i;
                    int i914 = (i & (-11)) | ((~i11) & 10);
                    objArr2 = new Object[4];
                    objArr2[0] = new int[]{i11};
                    objArr2[1] = new int[]{i914};
                    objArr2[c2] = new int[1];
                    objArr2[2] = null;
                    int iMaxMemory3 = (int) Runtime.getRuntime().maxMemory();
                    int i915 = ((1219340068 + (((-1715) | (~iMaxMemory3)) * (-490))) + (((~(iMaxMemory3 | (-139841459))) | 139839744) * 490)) - 294464798;
                    int i1010 = ((i915 | 16) << 1) - (i915 ^ 16);
                    int iNextInt3 = new Random().nextInt(1834180491);
                    int i1011 = ((i1010 * 784) - (~(i2 * (-782)))) - 1;
                    int i1012 = (~i2) * (-783);
                    int i1013 = (i1011 & i1012) + (i1011 | i1012);
                    int i1014 = ~i1010;
                    int i1015 = ~iNextInt3;
                    int i1016 = (i1014 ^ i1015) | (i1014 & i1015);
                    int i1017 = -(-((~((i1016 & i2) | (i1016 ^ i2))) * (-783)));
                    int i1018 = ((i1013 | i1017) << 1) - (i1017 ^ i1013);
                    int i1019 = ~(i1015 | i2);
                    int i1110 = -(-(((i1014 & i1019) | (i1014 ^ i1019)) * 783));
                    int i1111 = (i1018 ^ i1110) + ((i1110 & i1018) << 1);
                    int i1112 = (i1111 << 13) ^ i1111;
                    int i1113 = i1112 >>> 17;
                    int i1114 = (i1112 | i1113) & (~(i1112 & i1113));
                    int i1115 = i1114 << 5;
                    ((int[]) objArr2[c2])[0] = ((~i1114) & i1115) | ((~i1115) & i1114);
                } else {
                    i11 = i;
                    objArr2 = new Object[4];
                    objArr2[0] = new int[]{i11};
                    objArr2[1] = new int[]{i11};
                    objArr2[c2] = new int[1];
                    objArr2[2] = null;
                    int i1116 = ~i11;
                    int i1117 = (-570696698) + ((~((-559745640) | i1116)) * 979) + ((i11 | 167967805) * (-979)) + (((~(i1116 | 167967805)) | (~((-559745640) | i11))) * 979);
                    int id2 = (int) Thread.currentThread().getId();
                    int i1118 = (i1117 * 905) + (i2 * (-903));
                    int i1119 = ~i1117;
                    int i1210 = ~((i1119 ^ id2) | (i1119 & id2));
                    int i1211 = ~id2;
                    int i1212 = ~((i1211 ^ i2) | (i1211 & i2));
                    int i1213 = ((i1210 & i1212) | (i1210 ^ i1212)) * (-1808);
                    int i1214 = ((i1118 | i1213) << 1) - (i1118 ^ i1213);
                    int i1215 = ~i1117;
                    int i1216 = ~i2;
                    int i1217 = ~((i1215 & i1216) | (i1215 ^ i1216) | id2);
                    int i1218 = (i1117 & i1211) | (i1211 ^ i1117);
                    int i1219 = ~((i1218 ^ i2) | (i1218 & i2));
                    int i1310 = i1214 + (((i1217 & i1219) | (i1217 ^ i1219)) * 904);
                    int i1311 = ~((i1119 ^ i2) | (i1119 & i2));
                    int i1312 = ~(id2 | (~i2));
                    int i1313 = (i1310 - (~((((i1312 & i1311) | (i1311 ^ i1312)) | (~i1218)) * 904))) - 1;
                    int i1314 = i1313 << 13;
                    int i1315 = (i1314 | i1313) & (~(i1313 & i1314));
                    int i1316 = i1315 >>> 17;
                    int i1317 = ((~i1315) & i1316) | ((~i1316) & i1315);
                    int i1318 = i1317 << 5;
                    ((int[]) objArr2[c2])[0] = (i1317 | i1318) & (~(i1317 & i1318));
                }
                if (i11 != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                int i1319 = -(-View.getDefaultSize(0, 0));
                int i1410 = ((i1319 | 40) << 1) - (i1319 ^ 40);
                Object[] objArr16 = new Object[1];
                f(new int[]{-1481124427, 2077571327, -209884542, -1426241103, 1404929795, 789103781, 714372932, -1005040330, -688488242, 1577789714, 1001808660, -882181745, 1123576689, -1557678219, 768303895, 669984113, -1896694187, -832529260, -785358933, -422106675}, i1410, objArr16);
                file3 = new File((String) objArr16[0]);
                if (file3.canRead()) {
                    Process.myTid();
                    Process.myUid();
                    e = (d + 49) % 128;
                    str = null;
                } else {
                    fileReader3 = new FileReader(file3);
                    bufferedReader3 = new BufferedReader(fileReader3);
                    line = bufferedReader3.readLine();
                    int i1411 = -TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int i1412 = ((i1411 | 3) << 1) - (i1411 ^ 3);
                    objArr4 = new Object[1];
                    f(new int[]{1897254659, -1286114151}, i1412, objArr4);
                    if (line.equals((String) objArr4[0])) {
                        i15 = e + 17;
                        d = i15 % 128;
                        if (i15 % 2 != 0) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw null;
                        }
                        fileReader3.close();
                        bufferedReader3.close();
                        str = line;
                    } else {
                        fileReader3.close();
                        bufferedReader3.close();
                        d = (e + 15) % 128;
                        str = null;
                    }
                }
                int[] iArr5 = new int[i16];
                // fill-array-data instruction
                iArr5[0] = 1077307464;
                iArr5[1] = 99303280;
                iArr5[2] = -2097555734;
                iArr5[3] = -291892975;
                iArr5[4] = 1020913171;
                iArr5[5] = 478361734;
                iArr5[6] = -573454740;
                iArr5[7] = -1445216373;
                iArr5[8] = 646826394;
                iArr5[9] = 378439561;
                iArr5[10] = -323719088;
                iArr5[11] = 652033266;
                iArr5[12] = 2030090397;
                iArr5[13] = -1273688163;
                iArr5[14] = -1352772668;
                iArr5[15] = 177188275;
                int i1413 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                int i1414 = ~i1413;
                int i1415 = ~((i1414 ^ (-31)) | (i1414 & (-31)));
                int i1416 = ~i1413;
                int i1417 = ~startElapsedRealtime2;
                int i1418 = (i1413 * 483) + 7260 + ((i1415 | (~((i1416 & i1417) | (i1416 ^ i1417)))) * (-241));
                int i1419 = -(-(((i1413 ^ 30) | (i1413 & 30)) * (-482)));
                int i1510 = (i1418 ^ i1419) + ((i1418 & i1419) << 1);
                int i1511 = ~(i1413 | (-31));
                int i1512 = (~startElapsedRealtime2) | i1414;
                int i1513 = ~((i1512 & 30) | (i1512 ^ 30));
                int i1514 = ((i1511 & i1513) | (i1511 ^ i1513)) * 241;
                int i1515 = ((i1510 | i1514) << 1) - (i1514 ^ i1510);
                Object[] objArr17 = new Object[1];
                f(iArr5, i1515, objArr17);
                file2 = new File((String) objArr17[0]);
                if (file2.canRead()) {
                    zEquals = false;
                } else {
                    fileReader2 = new FileReader(file2);
                    bufferedReader2 = new BufferedReader(fileReader2);
                    String line4 = bufferedReader2.readLine();
                    Object[] objArr18 = new Object[1];
                    f(new int[]{307025085, 1041907421}, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr18);
                    zEquals = line4.equals((String) objArr18[0]);
                    fileReader2.close();
                    bufferedReader2.close();
                }
                if (zEquals) {
                    int[] iArr6 = new int[i3];
                    // fill-array-data instruction
                    iArr6[0] = -1481124427;
                    iArr6[1] = 2077571327;
                    iArr6[2] = -209884542;
                    iArr6[3] = -1426241103;
                    iArr6[4] = 1404929795;
                    iArr6[5] = 789103781;
                    iArr6[6] = 714372932;
                    iArr6[7] = -1005040330;
                    iArr6[8] = -688488242;
                    iArr6[9] = 1577789714;
                    iArr6[10] = 1001808660;
                    iArr6[11] = -882181745;
                    iArr6[12] = -688488242;
                    iArr6[13] = 1577789714;
                    iArr6[14] = 1001808660;
                    iArr6[15] = -882181745;
                    iArr6[16] = 1965607582;
                    iArr6[17] = -436521532;
                    int i1516 = -(-View.getDefaultSize(0, 0));
                    int i1517 = (i1516 & 36) + (i1516 | 36);
                    Object[] objArr19 = new Object[1];
                    f(iArr6, i1517, objArr19);
                    file = new File((String) objArr19[0]);
                    if (file.canRead()) {
                        int i1518 = d;
                        e = ((i1518 ^ 13) + ((i1518 & 13) << 1)) % 128;
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr110 = new Object[1];
                        f(new int[]{307025085, 1041907421}, -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr110);
                        zEquals2 = line5.equals((String) objArr110[0]);
                        fileReader.close();
                        bufferedReader.close();
                        int i1519 = e;
                        d = ((i1519 ^ 27) + ((i1519 & 27) << 1)) % 128;
                    }
                    if (zEquals2) {
                        i12 = e;
                        i13 = (i12 & 15) + (i12 | 15);
                        d = i13 % 128;
                        if (i13 % 2 != 0) {
                            throw null;
                        }
                        if (str != null) {
                            d = (i12 + 43) % 128;
                            int i1610 = (~(i11 & 20)) & (i11 | 20);
                            Object[] objArr111 = new Object[4];
                            objArr111[0] = new int[]{i11};
                            objArr111[1] = new int[]{i1610};
                            objArr111[c2] = new int[1];
                            objArr111[2] = str;
                            int i1611 = (-889321654) + ((~(450886611 | i11)) * (-301)) + (((~((-311229138) | i11)) | (~((~i11) | 416484307))) * (-301)) + (((-311229138) | (~(i11 | (-416484308)))) * 301);
                            int i1612 = (i1611 ^ 16) + ((i1611 & 16) << 1);
                            int iMyUid2 = Process.myUid();
                            int i1613 = i1612 * (-55);
                            int i1614 = i2 * (-55);
                            int i1615 = (i1613 & i1614) + (i1613 | i1614);
                            int i1616 = ~((i1612 ^ iMyUid2) | (i1612 & iMyUid2));
                            int i1617 = -(-(((i1616 & i2) | (i2 ^ i1616)) * 56));
                            int i1618 = (((i1615 ^ i1617) + ((i1617 & i1615) << 1)) - (~(-(-((~((i1612 ^ i2) | (i1612 & i2))) * (-56)))))) - 1;
                            int i1619 = ~iMyUid2;
                            int i1710 = ~((i1619 & i2) | (i1619 ^ i2));
                            int i1711 = ((i1612 & i1710) | (i1612 ^ i1710)) * 56;
                            int i1712 = (i1618 & i1711) + (i1711 | i1618);
                            int i1713 = i1712 << 13;
                            int i1714 = (i1713 | i1712) & (~(i1712 & i1713));
                            int i1715 = i1714 >>> 17;
                            int i1716 = ((~i1714) & i1715) | ((~i1715) & i1714);
                            ((int[]) objArr111[c2])[0] = i1716 ^ (i1716 << 5);
                            return objArr111;
                        }
                    }
                }
                objArr3 = new Object[4];
                objArr3[0] = new int[]{i11};
                objArr3[1] = new int[]{i11};
                objArr3[c2] = new int[1];
                objArr3[2] = null;
                int i1717 = ((~((-496259) | i11)) * 521) - 1571604606;
                int i1718 = ~i11;
                int i1719 = i1717 + (((~((-496259) | i1718)) | 135816208) * 521);
                int i1810 = -(-(i1719 * 503));
                int i1811 = (((i1810 << 1) - i1810) - (~(i1719 * (-502)))) - 1;
                int i1812 = ~(((-1) ^ i1718) | i1718);
                int i1813 = ~(i1719 | i11);
                int i1814 = -(-(((i1812 & i1813) | (i1812 ^ i1813)) * (-502)));
                int i1815 = ((i1811 | i1814) << 1) - (i1814 ^ i1811);
                int i1816 = ~(i1718 | ((-1) ^ i1718) | i1719);
                int i1817 = ~((i11 & i1719) | (i1719 ^ i11));
                int i1818 = -(-(((i1817 & i1816) | (i1816 ^ i1817)) * 502));
                int i1819 = (i1815 & i1818) + (i1818 | i1815);
                int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                int i1910 = ((i1819 * 522) - (~(-(-(i2 * (-520)))))) - 1;
                int i1911 = ~iElapsedRealtime2;
                int i1912 = ((~((i1911 ^ i2) | (i1911 & i2))) | i1819) * (-1042);
                int i1913 = (i1910 ^ i1912) + ((i1910 & i1912) << 1);
                int i1914 = -(-(((i2 ^ iElapsedRealtime2) | (i2 & iElapsedRealtime2)) * 521));
                int i1915 = ((i1913 | i1914) << 1) - (i1914 ^ i1913);
                int i1916 = ~i1819;
                int i1917 = ~i2;
                int i1918 = ~((i1917 & i1916) | (i1916 ^ i1917));
                int i1919 = ~((iElapsedRealtime2 & i1916) | (i1916 ^ iElapsedRealtime2));
                int i2010 = (i1919 & i1918) | (i1918 ^ i1919);
                int i2011 = (i1819 & i1911) | (i1911 ^ i1819);
                int i2012 = ~((i2 & i2011) | (i2011 ^ i2));
                int i2013 = -(-(((i2010 & i2012) | (i2010 ^ i2012)) * 521));
                int i2014 = (i1915 & i2013) + (i2013 | i1915);
                int i2015 = i2014 << 13;
                int i2016 = (i2015 | i2014) & (~(i2014 & i2015));
                int i2017 = i2016 >>> 17;
                int i2018 = ((~i2016) & i2017) | ((~i2017) & i2016);
                int i2019 = i2018 << 5;
                ((int[]) objArr3[c2])[0] = ((~i2018) & i2019) | ((~i2019) & i2018);
                int i211 = d;
                i14 = ((i211 | 121) << 1) - (i211 ^ 121);
                e = i14 % 128;
                if (i14 % 2 != 0) {
                    return objArr3;
                }
                throw null;
            }
        } catch (Exception unused7) {
        }
        if (i != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        objE = e.e(1828678542);
        if (objE == null) {
            int packedPositionGroup3 = 1915 - ExpandableListView.getPackedPositionGroup(0L);
            int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
            char cMyTid3 = (char) ((Process.myTid() >> 22) + 51163);
            byte b5 = (byte) 0;
            byte b10 = (byte) (b5 - 1);
            Object[] objArr112 = new Object[1];
            j(b5, b10, (byte) (b10 + 1), objArr112);
            objE = e.a(packedPositionGroup3, iIndexOf3, cMyTid3, -895790441, false, (String) objArr112[0], new Class[0]);
        }
        long jLongValue3 = ((Long) ((Method) objE).invoke(null, null)).longValue();
        long j19 = -655609542;
        long j110 = (((long) 784) * j19) + (((long) (-782)) * jLongValue3);
        long j111 = -783;
        long j112 = -1;
        long j113 = j19 ^ j112;
        long j114 = ((long) i) ^ j112;
        long j115 = j110 + ((jLongValue3 ^ j112) * j111) + (j111 * (((j113 | j114) | jLongValue3) ^ j112)) + (((long) 783) * ((j112 ^ (j114 | jLongValue3)) | j113)) + ((long) 1004808365);
        i4 = ((int) (j115 >> 32)) & (((((~(616681506 | i)) | (-2129524208)) * (-566)) - 1282632438) + ((~((-1512842702) | i)) * 566));
        i5 = (int) j115;
        startUptimeMillis = (int) Process.getStartUptimeMillis();
        i10 = ~startUptimeMillis;
        if ((i4 | (i5 & ((-1687905466) + (((~((-2087582290) | i10)) | 770158596) * (-90)) + (((~((-2087582290) | startUptimeMillis)) | (-2112879190)) * (-45)) + (((~(startUptimeMillis | (-770158597))) | (-2087582290) | (~(i10 | 770158596))) * 45)))) == 1) {
            i11 = i;
            int i916 = (i & (-11)) | ((~i11) & 10);
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i11};
            objArr2[1] = new int[]{i916};
            objArr2[c2] = new int[1];
            objArr2[2] = null;
            int iMaxMemory4 = (int) Runtime.getRuntime().maxMemory();
            int i917 = ((1219340068 + (((-1715) | (~iMaxMemory4)) * (-490))) + (((~(iMaxMemory4 | (-139841459))) | 139839744) * 490)) - 294464798;
            int i10110 = ((i917 | 16) << 1) - (i917 ^ 16);
            int iNextInt4 = new Random().nextInt(1834180491);
            int i10111 = ((i10110 * 784) - (~(i2 * (-782)))) - 1;
            int i10112 = (~i2) * (-783);
            int i10113 = (i10111 & i10112) + (i10111 | i10112);
            int i10114 = ~i10110;
            int i10115 = ~iNextInt4;
            int i10116 = (i10114 ^ i10115) | (i10114 & i10115);
            int i10117 = -(-((~((i10116 & i2) | (i10116 ^ i2))) * (-783)));
            int i10118 = ((i10113 | i10117) << 1) - (i10117 ^ i10113);
            int i10119 = ~(i10115 | i2);
            int i11110 = -(-(((i10114 & i10119) | (i10114 ^ i10119)) * 783));
            int i11111 = (i10118 ^ i11110) + ((i11110 & i10118) << 1);
            int i11112 = (i11111 << 13) ^ i11111;
            int i11113 = i11112 >>> 17;
            int i11114 = (i11112 | i11113) & (~(i11112 & i11113));
            int i11115 = i11114 << 5;
            ((int[]) objArr2[c2])[0] = ((~i11114) & i11115) | ((~i11115) & i11114);
        } else {
            i11 = i;
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i11};
            objArr2[1] = new int[]{i11};
            objArr2[c2] = new int[1];
            objArr2[2] = null;
            int i11116 = ~i11;
            int i11117 = (-570696698) + ((~((-559745640) | i11116)) * 979) + ((i11 | 167967805) * (-979)) + (((~(i11116 | 167967805)) | (~((-559745640) | i11))) * 979);
            int id3 = (int) Thread.currentThread().getId();
            int i11118 = (i11117 * 905) + (i2 * (-903));
            int i11119 = ~i11117;
            int i12110 = ~((i11119 ^ id3) | (i11119 & id3));
            int i12111 = ~id3;
            int i12112 = ~((i12111 ^ i2) | (i12111 & i2));
            int i12113 = ((i12110 & i12112) | (i12110 ^ i12112)) * (-1808);
            int i12114 = ((i11118 | i12113) << 1) - (i11118 ^ i12113);
            int i12115 = ~i11117;
            int i12116 = ~i2;
            int i12117 = ~((i12115 & i12116) | (i12115 ^ i12116) | id3);
            int i12118 = (i11117 & i12111) | (i12111 ^ i11117);
            int i12119 = ~((i12118 ^ i2) | (i12118 & i2));
            int i13110 = i12114 + (((i12117 & i12119) | (i12117 ^ i12119)) * 904);
            int i13111 = ~((i11119 ^ i2) | (i11119 & i2));
            int i13112 = ~(id3 | (~i2));
            int i13113 = (i13110 - (~((((i13112 & i13111) | (i13111 ^ i13112)) | (~i12118)) * 904))) - 1;
            int i13114 = i13113 << 13;
            int i13115 = (i13114 | i13113) & (~(i13113 & i13114));
            int i13116 = i13115 >>> 17;
            int i13117 = ((~i13115) & i13116) | ((~i13116) & i13115);
            int i13118 = i13117 << 5;
            ((int[]) objArr2[c2])[0] = (i13117 | i13118) & (~(i13117 & i13118));
        }
        if (i11 != ((int[]) objArr2[1])[0]) {
            return objArr2;
        }
        int i13119 = -(-View.getDefaultSize(0, 0));
        int i14110 = ((i13119 | 40) << 1) - (i13119 ^ 40);
        Object[] objArr113 = new Object[1];
        f(new int[]{-1481124427, 2077571327, -209884542, -1426241103, 1404929795, 789103781, 714372932, -1005040330, -688488242, 1577789714, 1001808660, -882181745, 1123576689, -1557678219, 768303895, 669984113, -1896694187, -832529260, -785358933, -422106675}, i14110, objArr113);
        file3 = new File((String) objArr113[0]);
        if (file3.canRead()) {
            Process.myTid();
            Process.myUid();
            e = (d + 49) % 128;
            str = null;
        } else {
            fileReader3 = new FileReader(file3);
            bufferedReader3 = new BufferedReader(fileReader3);
            line = bufferedReader3.readLine();
            int i14111 = -TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
            int i14112 = ((i14111 | 3) << 1) - (i14111 ^ 3);
            objArr4 = new Object[1];
            f(new int[]{1897254659, -1286114151}, i14112, objArr4);
            if (line.equals((String) objArr4[0])) {
                i15 = e + 17;
                d = i15 % 128;
                if (i15 % 2 != 0) {
                    fileReader3.close();
                    bufferedReader3.close();
                    throw null;
                }
                fileReader3.close();
                bufferedReader3.close();
                str = line;
            } else {
                fileReader3.close();
                bufferedReader3.close();
                d = (e + 15) % 128;
                str = null;
            }
        }
        int[] iArr7 = new int[i16];
        // fill-array-data instruction
        iArr7[0] = 1077307464;
        iArr7[1] = 99303280;
        iArr7[2] = -2097555734;
        iArr7[3] = -291892975;
        iArr7[4] = 1020913171;
        iArr7[5] = 478361734;
        iArr7[6] = -573454740;
        iArr7[7] = -1445216373;
        iArr7[8] = 646826394;
        iArr7[9] = 378439561;
        iArr7[10] = -323719088;
        iArr7[11] = 652033266;
        iArr7[12] = 2030090397;
        iArr7[13] = -1273688163;
        iArr7[14] = -1352772668;
        iArr7[15] = 177188275;
        int i14113 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
        int startElapsedRealtime3 = (int) Process.getStartElapsedRealtime();
        int i14114 = ~i14113;
        int i14115 = ~((i14114 ^ (-31)) | (i14114 & (-31)));
        int i14116 = ~i14113;
        int i14117 = ~startElapsedRealtime3;
        int i14118 = (i14113 * 483) + 7260 + ((i14115 | (~((i14116 & i14117) | (i14116 ^ i14117)))) * (-241));
        int i14119 = -(-(((i14113 ^ 30) | (i14113 & 30)) * (-482)));
        int i15110 = (i14118 ^ i14119) + ((i14118 & i14119) << 1);
        int i15111 = ~(i14113 | (-31));
        int i15112 = (~startElapsedRealtime3) | i14114;
        int i15113 = ~((i15112 & 30) | (i15112 ^ 30));
        int i15114 = ((i15111 & i15113) | (i15111 ^ i15113)) * 241;
        int i15115 = ((i15110 | i15114) << 1) - (i15114 ^ i15110);
        Object[] objArr114 = new Object[1];
        f(iArr7, i15115, objArr114);
        file2 = new File((String) objArr114[0]);
        if (file2.canRead()) {
            zEquals = false;
        } else {
            fileReader2 = new FileReader(file2);
            bufferedReader2 = new BufferedReader(fileReader2);
            String line6 = bufferedReader2.readLine();
            Object[] objArr115 = new Object[1];
            f(new int[]{307025085, 1041907421}, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr115);
            zEquals = line6.equals((String) objArr115[0]);
            fileReader2.close();
            bufferedReader2.close();
        }
        if (zEquals) {
            int[] iArr8 = new int[i3];
            // fill-array-data instruction
            iArr8[0] = -1481124427;
            iArr8[1] = 2077571327;
            iArr8[2] = -209884542;
            iArr8[3] = -1426241103;
            iArr8[4] = 1404929795;
            iArr8[5] = 789103781;
            iArr8[6] = 714372932;
            iArr8[7] = -1005040330;
            iArr8[8] = -688488242;
            iArr8[9] = 1577789714;
            iArr8[10] = 1001808660;
            iArr8[11] = -882181745;
            iArr8[12] = -688488242;
            iArr8[13] = 1577789714;
            iArr8[14] = 1001808660;
            iArr8[15] = -882181745;
            iArr8[16] = 1965607582;
            iArr8[17] = -436521532;
            int i15116 = -(-View.getDefaultSize(0, 0));
            int i15117 = (i15116 & 36) + (i15116 | 36);
            Object[] objArr116 = new Object[1];
            f(iArr8, i15117, objArr116);
            file = new File((String) objArr116[0]);
            if (file.canRead()) {
                int i15118 = d;
                e = ((i15118 ^ 13) + ((i15118 & 13) << 1)) % 128;
                zEquals2 = false;
            } else {
                fileReader = new FileReader(file);
                bufferedReader = new BufferedReader(fileReader);
                String line7 = bufferedReader.readLine();
                Object[] objArr117 = new Object[1];
                f(new int[]{307025085, 1041907421}, -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr117);
                zEquals2 = line7.equals((String) objArr117[0]);
                fileReader.close();
                bufferedReader.close();
                int i15119 = e;
                d = ((i15119 ^ 27) + ((i15119 & 27) << 1)) % 128;
            }
            if (zEquals2) {
                i12 = e;
                i13 = (i12 & 15) + (i12 | 15);
                d = i13 % 128;
                if (i13 % 2 != 0) {
                    throw null;
                }
                if (str != null) {
                    d = (i12 + 43) % 128;
                    int i16110 = (~(i11 & 20)) & (i11 | 20);
                    Object[] objArr118 = new Object[4];
                    objArr118[0] = new int[]{i11};
                    objArr118[1] = new int[]{i16110};
                    objArr118[c2] = new int[1];
                    objArr118[2] = str;
                    int i16111 = (-889321654) + ((~(450886611 | i11)) * (-301)) + (((~((-311229138) | i11)) | (~((~i11) | 416484307))) * (-301)) + (((-311229138) | (~(i11 | (-416484308)))) * 301);
                    int i16112 = (i16111 ^ 16) + ((i16111 & 16) << 1);
                    int iMyUid3 = Process.myUid();
                    int i16113 = i16112 * (-55);
                    int i16114 = i2 * (-55);
                    int i16115 = (i16113 & i16114) + (i16113 | i16114);
                    int i16116 = ~((i16112 ^ iMyUid3) | (i16112 & iMyUid3));
                    int i16117 = -(-(((i16116 & i2) | (i2 ^ i16116)) * 56));
                    int i16118 = (((i16115 ^ i16117) + ((i16117 & i16115) << 1)) - (~(-(-((~((i16112 ^ i2) | (i16112 & i2))) * (-56)))))) - 1;
                    int i16119 = ~iMyUid3;
                    int i17110 = ~((i16119 & i2) | (i16119 ^ i2));
                    int i17111 = ((i16112 & i17110) | (i16112 ^ i17110)) * 56;
                    int i17112 = (i16118 & i17111) + (i17111 | i16118);
                    int i17113 = i17112 << 13;
                    int i17114 = (i17113 | i17112) & (~(i17112 & i17113));
                    int i17115 = i17114 >>> 17;
                    int i17116 = ((~i17114) & i17115) | ((~i17115) & i17114);
                    ((int[]) objArr118[c2])[0] = i17116 ^ (i17116 << 5);
                    return objArr118;
                }
            }
        }
        objArr3 = new Object[4];
        objArr3[0] = new int[]{i11};
        objArr3[1] = new int[]{i11};
        objArr3[c2] = new int[1];
        objArr3[2] = null;
        int i17117 = ((~((-496259) | i11)) * 521) - 1571604606;
        int i17118 = ~i11;
        int i17119 = i17117 + (((~((-496259) | i17118)) | 135816208) * 521);
        int i18110 = -(-(i17119 * 503));
        int i18111 = (((i18110 << 1) - i18110) - (~(i17119 * (-502)))) - 1;
        int i18112 = ~(((-1) ^ i17118) | i17118);
        int i18113 = ~(i17119 | i11);
        int i18114 = -(-(((i18112 & i18113) | (i18112 ^ i18113)) * (-502)));
        int i18115 = ((i18111 | i18114) << 1) - (i18114 ^ i18111);
        int i18116 = ~(i17118 | ((-1) ^ i17118) | i17119);
        int i18117 = ~((i11 & i17119) | (i17119 ^ i11));
        int i18118 = -(-(((i18117 & i18116) | (i18116 ^ i18117)) * 502));
        int i18119 = (i18115 & i18118) + (i18118 | i18115);
        int iElapsedRealtime3 = (int) SystemClock.elapsedRealtime();
        int i19110 = ((i18119 * 522) - (~(-(-(i2 * (-520)))))) - 1;
        int i19111 = ~iElapsedRealtime3;
        int i19112 = ((~((i19111 ^ i2) | (i19111 & i2))) | i18119) * (-1042);
        int i19113 = (i19110 ^ i19112) + ((i19110 & i19112) << 1);
        int i19114 = -(-(((i2 ^ iElapsedRealtime3) | (i2 & iElapsedRealtime3)) * 521));
        int i19115 = ((i19113 | i19114) << 1) - (i19114 ^ i19113);
        int i19116 = ~i18119;
        int i19117 = ~i2;
        int i19118 = ~((i19117 & i19116) | (i19116 ^ i19117));
        int i19119 = ~((iElapsedRealtime3 & i19116) | (i19116 ^ iElapsedRealtime3));
        int i20110 = (i19119 & i19118) | (i19118 ^ i19119);
        int i20111 = (i18119 & i19111) | (i19111 ^ i18119);
        int i20112 = ~((i2 & i20111) | (i20111 ^ i2));
        int i20113 = -(-(((i20110 & i20112) | (i20110 ^ i20112)) * 521));
        int i20114 = (i19115 & i20113) + (i20113 | i19115);
        int i20115 = i20114 << 13;
        int i20116 = (i20115 | i20114) & (~(i20114 & i20115));
        int i20117 = i20116 >>> 17;
        int i20118 = ((~i20116) & i20117) | ((~i20117) & i20116);
        int i20119 = i20118 << 5;
        ((int[]) objArr3[c2])[0] = ((~i20118) & i20119) | ((~i20119) & i20118);
        int i212 = d;
        i14 = ((i212 | 121) << 1) - (i212 ^ 121);
        e = i14 % 128;
        if (i14 % 2 != 0) {
            return objArr3;
        }
        throw null;
    }

    public static SharedSecretKeysetFlags build() {
        SharedSecretKeysetFlags sharedSecretKeysetFlagsBuild = new Builder().build();
        int i = e + 111;
        d = i % 128;
        if (i % 2 == 0) {
            return sharedSecretKeysetFlagsBuild;
        }
        throw null;
    }

    private static void f(int[] iArr, int i, Object[] objArr) throws Throwable {
        n nVar = new n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = c;
        Class cls = Integer.TYPE;
        int i3 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i4 = 0;
            while (i4 < length) {
                int i5 = $11 + 49;
                int i10 = i2;
                $10 = i5 % 128;
                if (i5 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i4])};
                        Object objE = e.e(451735595);
                        if (objE == null) {
                            int iMyPid = 2217 - (Process.myPid() >> 22);
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i3, i3) + 20;
                            char cCombineMeasuredStates = (char) View.combineMeasuredStates(i3, i3);
                            byte b = (byte) i3;
                            byte b2 = (byte) (b + 2);
                            objE = e.a(iMyPid, iIndexOf, cCombineMeasuredStates, -1131886286, false, $$j(b, b2, (byte) (b2 - 2)), new Class[]{cls});
                        }
                        iArr3[i4] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i4 >>>= 1;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(iArr2[i4])};
                    Object objE2 = e.e(451735595);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 2);
                        objE2 = e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 2217, 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), -1131886286, false, $$j(b3, b4, (byte) (b4 - 2)), new Class[]{cls});
                    }
                    iArr3[i4] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i4++;
                }
                $10 = ($11 + 83) % 128;
                i2 = i10;
                i3 = 0;
            }
            iArr2 = iArr3;
        }
        int i11 = i2;
        int i12 = 16;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = c;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr4 = {Integer.valueOf(iArr5[i13])};
                Object objE3 = e.e(451735595);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = (byte) (b5 + 2);
                    objE3 = e.a(2216 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 20, (char) View.resolveSize(0, 0), -1131886286, false, $$j(b5, b10, (byte) (b10 - 2)), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                i13++;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i14 = nVar.d;
            if (i14 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $10 = ($11 + 73) % 128;
            int i15 = iArr[i14];
            char c2 = (char) (i15 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i15;
            char c4 = 1;
            cArr3[1] = c3;
            char c5 = (char) (iArr[i14 + 1] >> 16);
            cArr3[i11] = c5;
            char c10 = (char) iArr[i14 + 1];
            cArr3[3] = c10;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            int i16 = 0;
            while (i16 < i12) {
                int i17 = $10 + 75;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    int i18 = nVar.e ^ iArr4[i16];
                    nVar.e = i18;
                    int iD = n.d(i18);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i11] = nVar;
                    objArr5[c4] = Integer.valueOf(iD);
                    objArr5[0] = nVar;
                    Object objE4 = e.e(92779548);
                    if (objE4 == null) {
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        objE4 = e.a(1200 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18, (char) ((-16777216) - Color.rgb(0, 0, 0)), -1545368315, false, $$j(b11, b12, b12), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i16 += 96;
                    c4 = c4;
                } else {
                    int i19 = nVar.e ^ iArr4[i16];
                    nVar.e = i19;
                    int iD2 = n.d(i19);
                    Object[] objArr6 = new Object[4];
                    objArr6[3] = nVar;
                    objArr6[i11] = nVar;
                    objArr6[c4] = Integer.valueOf(iD2);
                    objArr6[0] = nVar;
                    Object objE5 = e.e(92779548);
                    if (objE5 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = b13;
                        objE5 = e.a((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1199, 18 - Gravity.getAbsoluteGravity(0, 0), (char) View.MeasureSpec.getMode(0), -1545368315, false, $$j(b13, b14, b14), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue2;
                    i16++;
                }
                c4 = c4;
                i12 = 16;
            }
            char c11 = c4;
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            i12 = 16;
            int i22 = i20 ^ iArr4[16];
            nVar.b = i22;
            int i23 = i21 ^ iArr4[17];
            nVar.e = i23;
            cArr3[0] = (char) (i23 >>> 16);
            cArr3[c11] = (char) i23;
            cArr3[i11] = (char) (i22 >>> 16);
            cArr3[3] = (char) i22;
            n.a(iArr4);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr3[0];
            cArr2[(i24 * 2) + 1] = cArr3[c11];
            cArr2[(i24 * 2) + 2] = cArr3[i11];
            cArr2[(i24 * 2) + 3] = cArr3[3];
            int i25 = i11;
            Object[] objArr7 = new Object[i25];
            objArr7[c11] = nVar;
            objArr7[0] = nVar;
            Object objE6 = e.e(1813404730);
            if (objE6 == null) {
                byte b15 = (byte) 0;
                byte b16 = (byte) (b15 + 1);
                objE6 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1200, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), -898472669, false, $$j(b15, b16, (byte) (b16 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE6).invoke(null, objArr7);
            i11 = i25;
        }
    }

    public static SharedSecretKeysetFlags fromKeysetData(byte[] bArr) {
        SharedSecretKeysetFlags sharedSecretKeysetFlags = new SharedSecretKeysetFlags(Arrays.copyOf(bArr, 2));
        e = (d + 31) % 128;
        return sharedSecretKeysetFlags;
    }

    static void init$0() {
        $$d = new byte[]{53, -94, -48, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$e = 232;
    }

    static void init$1() {
        $$h = new byte[]{87, 87, 8, -84};
        $$i = 91;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void j(byte r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.assaabloy.seos.access.domain.SharedSecretKeysetFlags.$$d
            int r6 = r6 + 4
            int r5 = r5 * 3
            int r1 = r5 + 1
            int r7 = r7 * 4
            int r7 = r7 + 99
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r5
            r7 = r6
            r4 = r2
            goto L2c
        L15:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L19:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L2a
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L2a:
            r3 = r0[r7]
        L2c:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.SharedSecretKeysetFlags.j(byte, int, int, java.lang.Object[]):void");
    }
}
