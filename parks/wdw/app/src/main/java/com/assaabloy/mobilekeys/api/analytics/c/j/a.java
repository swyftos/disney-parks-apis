package com.assaabloy.mobilekeys.api.analytics.c.j;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class a {

    @NotNull
    public static final d d = new d(0);

    @Nullable
    public final String b;
    public final int c;

    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int[] b;
        private static int d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r7, short r8, int r9) {
            /*
                int r7 = r7 * 4
                int r7 = 4 - r7
                int r9 = r9 * 2
                int r9 = 1 - r9
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.j.a.d.$$c
                int r8 = 68 - r8
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L15
                r8 = r7
                r3 = r9
                r4 = r2
                goto L2b
            L15:
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r2
            L19:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r9) goto L26
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L26:
                r3 = r0[r8]
                r6 = r8
                r8 = r7
                r7 = r6
            L2b:
                int r7 = r7 + 1
                int r8 = r8 + r3
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.j.a.d.$$e(int, short, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            e = 0;
            d = 1;
            b = new int[]{551022848, -1159700765, 584787459, -621411672, -123197271, 1793390975, 773840415, 1735428204, 963938378, 295586370, -718215350, -72923541, 101305134, -747106956, -594589713, -488520850, 640181432, 1295102481};
        }

        private d() {
        }

        private static void a(int[] iArr, int i, Object[] objArr) throws Throwable {
            long j;
            n nVar = new n();
            char[] cArr = new char[4];
            int i2 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr2 = b;
            Class cls = Integer.TYPE;
            int i3 = 1;
            int i4 = 0;
            if (iArr2 != null) {
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                int i5 = 0;
                j = 0;
                while (i5 < length) {
                    int i10 = $10 + i3;
                    $11 = i10 % 128;
                    if (i10 % i2 == 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                            if (objE == null) {
                                byte b2 = (byte) i4;
                                byte b3 = b2;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(2265 - AndroidCharacter.getMirror('0'), (-16777196) - Color.rgb(i4, i4, i4), (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i4), -1131886286, false, $$e(b2, b3, b3), new Class[]{cls});
                            }
                            iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                            i3 = i3;
                            i2 = i2;
                            i5 = 0;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        int i11 = i2;
                        int i12 = i3;
                        Object[] objArr3 = {Integer.valueOf(iArr2[i5])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 20 - (Process.myPid() >> 22), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), -1131886286, false, $$e(b4, b5, b5), new Class[]{cls});
                        }
                        iArr3[i5] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                        i5++;
                        i3 = i12;
                        i2 = i11;
                    }
                    i4 = 0;
                }
                iArr2 = iArr3;
            } else {
                j = 0;
            }
            int i13 = i2;
            int i14 = i3;
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = b;
            int i15 = 16;
            if (iArr5 != null) {
                $11 = ($10 + 71) % 128;
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i16 = 0;
                while (i16 < length3) {
                    Object[] objArr4 = {Integer.valueOf(iArr5[i16])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2218 - (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)), (ViewConfiguration.getScrollDefaultDelay() >> i15) + 20, (char) Color.argb(0, 0, 0, 0), -1131886286, false, $$e(b10, b11, b11), new Class[]{cls});
                    }
                    iArr6[i16] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    i16++;
                    i15 = i15;
                    cArr = cArr;
                }
                iArr5 = iArr6;
            }
            char[] cArr3 = cArr;
            int i17 = i15;
            System.arraycopy(iArr5, 0, iArr4, 0, length2);
            nVar.d = 0;
            while (true) {
                int i18 = nVar.d;
                if (i18 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                $11 = ($10 + 69) % 128;
                int i19 = iArr[i18];
                char c = (char) (i19 >> 16);
                cArr3[0] = c;
                char c2 = (char) i19;
                cArr3[i14] = c2;
                char c3 = (char) (iArr[i18 + 1] >> 16);
                cArr3[i13] = c3;
                char c4 = (char) iArr[i18 + 1];
                cArr3[3] = c4;
                nVar.e = (c << 16) + c2;
                nVar.b = (c3 << 16) + c4;
                n.a(iArr4);
                int i20 = 0;
                while (i20 < i17) {
                    int i21 = nVar.e ^ iArr4[i20];
                    nVar.e = i21;
                    int iD = n.d(i21);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i13] = nVar;
                    objArr5[i14] = Integer.valueOf(iD);
                    objArr5[0] = nVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 + 2);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - Drawable.resolveOpacity(0, 0), Gravity.getAbsoluteGravity(0, 0) + 18, (char) (ViewConfiguration.getPressedStateDuration() >> 16), -1545368315, false, $$e(b12, b13, (byte) (b13 - 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i20++;
                    i17 = 16;
                }
                int i22 = nVar.e;
                int i23 = nVar.b;
                nVar.e = i23;
                nVar.b = i22;
                int i24 = i22 ^ iArr4[16];
                nVar.b = i24;
                int i25 = i23 ^ iArr4[17];
                nVar.e = i25;
                cArr3[0] = (char) (i25 >>> 16);
                cArr3[i14] = (char) i25;
                cArr3[i13] = (char) (i24 >>> 16);
                cArr3[3] = (char) i24;
                n.a(iArr4);
                int i26 = nVar.d;
                cArr2[i26 * 2] = cArr3[0];
                cArr2[(i26 * 2) + 1] = cArr3[i14];
                cArr2[(i26 * 2) + 2] = cArr3[i13];
                cArr2[(i26 * 2) + 3] = cArr3[3];
                int i27 = i13;
                Object[] objArr6 = new Object[i27];
                objArr6[i14] = nVar;
                objArr6[0] = nVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE5 == null) {
                    i17 = 16;
                    byte b14 = (byte) 0;
                    byte b15 = (byte) (b14 + 1);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (-16777198) - Color.rgb(0, 0, 0), (char) View.resolveSizeAndState(0, 0, 0), -898472669, false, $$e(b14, b15, (byte) (b15 - 1)), new Class[]{Object.class, Object.class});
                } else {
                    i17 = 16;
                }
                ((Method) objE5).invoke(null, objArr6);
                i13 = i27;
            }
        }

        /* JADX WARN: Code duplicated, block: B:48:0x03c0  */
        /* JADX WARN: Code duplicated, block: B:50:0x03cb A[Catch: Exception -> 0x03c8, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x03c8, blocks: (B:46:0x039a, B:50:0x03cb, B:52:0x03f3, B:54:0x03fb, B:55:0x0401, B:51:0x03d5), top: B:88:0x039a, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x042b  */
        /* JADX WARN: Code duplicated, block: B:60:0x042e A[Catch: Exception -> 0x046b, TRY_LEAVE, TryCatch #2 {Exception -> 0x046b, blocks: (B:57:0x0404, B:60:0x042e, B:62:0x045c, B:64:0x0464, B:65:0x046a, B:61:0x0438), top: B:86:0x0404, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x0404 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public static Object[] b(int i, int i2) throws Throwable {
            float f;
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            File file;
            FileReader fileReader;
            BufferedReader bufferedReader;
            File file2;
            FileReader fileReader2;
            BufferedReader bufferedReader2;
            float f2 = 0.0f;
            try {
                Object[] objArr3 = new Object[1];
                a(new int[]{-229122385, -1459011681, -1696012195, 988312966, -620683509, -1484283244, 77073508, 856337101, 1674928976, 1830382328}, AndroidCharacter.getMirror('0') - 29, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                a(new int[]{1487317508, 299175932, 483845286, -1914856945, 1329944624, -1599029919, -1696012195, 988312966, -1851013071, -2100690077}, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 18, objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                d = (e + 19) % 128;
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        f = f2;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i4 = ~i;
                        int i5 = i2 + (-1383383164) + (((~(i4 | 66881960)) | (-671088125)) * (-160)) + (((~(i4 | (-660831485))) | 66881960) * 160);
                        int i10 = (i5 << 13) ^ i5;
                        int i11 = i10 ^ (i10 >>> 17);
                        break;
                    }
                    String str2 = strArr[i3];
                    f = f2;
                    try {
                        Object[] objArr5 = new Object[1];
                        a(new int[]{951044211, -1290665728, 1658530248, -312872135, -354635139, 416504929, -1966151309, -1059259759}, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 16, objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                            int i12 = ~iFreeMemory;
                            int i13 = i2 + (-286300528) + (((~(107080739 | i12)) | (~((-102763556) | iFreeMemory))) * (-831)) + ((~(937557739 | iFreeMemory)) * (-1662)) + (((~(iFreeMemory | (-107080740))) | (~(i12 | (-834794185))) | (~(834794184 | iFreeMemory))) * 831) + 16;
                            int i14 = (i13 << 13) ^ i13;
                            int i15 = i14 ^ (i14 >>> 17);
                            ((int[]) objArr[3])[0] = i15 ^ (i15 << 5);
                            break;
                        }
                        i3++;
                        f2 = f;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                        int i16 = i2 + 193861790 + ((~((~elapsedCpuTime) | (-42467329))) * 433) + (((~((-343402080) | elapsedCpuTime)) | (-384311366)) * (-433)) + (((~(elapsedCpuTime | (-384311366))) | (-385869408)) * 433) + 16;
                        int i17 = (i16 << 13) ^ i16;
                        int i18 = i17 ^ (i17 >>> 17);
                        ((int[]) objArr[3])[0] = i18 ^ (i18 << 5);
                    }
                }
            } catch (Exception unused2) {
                f = f2;
            }
            if (i != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int i19 = 1915 - (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1));
                    int scrollDefaultDelay = 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    char maximumFlingVelocity = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 51163);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    f(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i19, scrollDefaultDelay, maximumFlingVelocity, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j = 185654247;
                long j2 = (((long) (-947)) * j) + (((long) 949) * jLongValue);
                long j3 = -948;
                long j4 = -1;
                long j5 = j ^ j4;
                long j10 = jLongValue ^ j4;
                char c = 0;
                long j11 = i;
                long j12 = j2 + ((j5 | ((j10 | j11) ^ j4)) * j3) + (j3 * (j4 ^ ((j5 | j10) | (j11 ^ j4)))) + (((long) 948) * (j | j10)) + ((long) 163544576);
                int i20 = (int) (j12 >> 32);
                int i21 = ~i;
                if (((i20 & ((((((~((-83874093) | i21)) | (~((-1353352319) | i))) | (~(i21 | 1353352318))) * 959) - 688638827) + (((~((-83874093) | i)) | (~((-1353352319) | i21)) | (~(1353352318 | i))) * 959))) | (((int) j12) & (((((~(670986946 | i)) | 173379621) * 262) - 1557841911) + (((~(670986946 | i21)) | 173379621) * 262)))) == 1) {
                    d = (e + 53) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                    int i22 = ~((int) Runtime.getRuntime().maxMemory());
                    int i23 = i2 + 1935111232 + ((~((-38994083) | i22)) * (-783)) + (((~(i22 | 353172993)) | (-374540452)) * 783) + 16;
                    int i24 = (i23 << 13) ^ i23;
                    int i25 = i24 ^ (i24 >>> 17);
                    ((int[]) objArr2[3])[0] = i25 ^ (i25 << 5);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i26 = i2 + (-1940040700) + (((~(301247973 | i)) | 738201610) * 104) + ((~((-10488166) | i21)) * (-104)) + ((1028961418 | i) * 104);
                    int i27 = (i26 << 13) ^ i26;
                    int i28 = i27 ^ (i27 >>> 17);
                    d = (e + 93) % 128;
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    a(new int[]{342423571, -2036930931, -37448725, -2005228211, 1650534756, -2040756621, 760413639, 1526207587, -1493743912, 1505238119, 1236004978, 531360679, 1160026417, -174021553, -1921970243, -1839265985, 953983200, 1647985447, -1629059186, -1829143924}, 40 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr7);
                    File file3 = new File(((String) objArr7[0]).intern());
                    try {
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line = bufferedReader3.readLine();
                                Object[] objArr8 = new Object[1];
                                a(new int[]{-2119135801, 1971028945}, ExpandableListView.getPackedPositionGroup(0L) + 3, objArr8);
                                if (line.equals(((String) objArr8[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                } else {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    str = line;
                                }
                                Object[] objArr9 = new Object[1];
                                a(new int[]{-202020557, -798506048, -2055637670, 1695549121, -1396401771, -599579527, -636540245, 1279962160, -1851405278, -737256070, -1067685982, 1813409852, 1238795429, 163985643, 1047594413, 593188183}, ((Process.getThreadPriority(0) + 20) >> 6) + 31, objArr9);
                                file2 = new File(((String) objArr9[0]).intern());
                                if (file2.canRead()) {
                                    fileReader2 = new FileReader(file2);
                                    bufferedReader2 = new BufferedReader(fileReader2);
                                    try {
                                        String line2 = bufferedReader2.readLine();
                                        Object[] objArr10 = new Object[1];
                                        a(new int[]{-2133745110, -168626337}, -ExpandableListView.getPackedPositionChild(0L), objArr10);
                                        zEquals = line2.equals(((String) objArr10[0]).intern());
                                        fileReader2.close();
                                        bufferedReader2.close();
                                    } catch (Throwable th2) {
                                        fileReader2.close();
                                        bufferedReader2.close();
                                        throw th2;
                                    }
                                } else {
                                    d = (e + 111) % 128;
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    try {
                                        Object[] objArr11 = new Object[1];
                                        a(new int[]{342423571, -2036930931, -37448725, -2005228211, 1650534756, -2040756621, 760413639, 1526207587, -1493743912, 1505238119, 1236004978, 531360679, -1493743912, 1505238119, 1236004978, 531360679, -1382397625, -2126643555}, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 36, objArr11);
                                        file = new File(((String) objArr11[0]).intern());
                                        if (file.canRead()) {
                                            fileReader = new FileReader(file);
                                            bufferedReader = new BufferedReader(fileReader);
                                            try {
                                                String line3 = bufferedReader.readLine();
                                                Object[] objArr12 = new Object[1];
                                                a(new int[]{-2133745110, -168626337}, -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr12);
                                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                                fileReader.close();
                                                bufferedReader.close();
                                            } catch (Throwable th3) {
                                                fileReader.close();
                                                bufferedReader.close();
                                                throw th3;
                                            }
                                        } else {
                                            zEquals2 = false;
                                        }
                                    } catch (Exception unused3) {
                                        zEquals2 = false;
                                    }
                                    if (!zEquals2 && str != null) {
                                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                                        int i29 = i2 + 295076880 + (((~((-913310941) | i21)) | (~(185597495 | i21))) * (-867)) + (((~((-913310941) | i)) | 879755464 | (~(185597495 | i))) * (-1734)) + (((~((-879755465) | i21)) | (~((-33555477) | i)) | (~(i | 1065352959))) * 867) + 16;
                                        int i30 = i29 ^ (i29 << 13);
                                        int i31 = i30 ^ (i30 >>> 17);
                                        return objArr13;
                                    }
                                    c = 0;
                                }
                                Object[] objArr14 = new Object[4];
                                int[] iArr = new int[1];
                                objArr14[c] = iArr;
                                int[] iArr2 = new int[1];
                                objArr14[1] = iArr2;
                                objArr14[3] = new int[1];
                                iArr[c] = i;
                                iArr2[c] = i;
                                objArr14[r7] = null;
                                int iMyTid = Process.myTid();
                                int i32 = ~iMyTid;
                                int i33 = i2 + (-1269060860) + (((~((-572907220) | i32)) | 2098897) * 168) + ((~((-2098898) | iMyTid)) * 168) + (((~(iMyTid | (-570808323))) | (~(i32 | (-154806226))) | 152707328) * 168);
                                int i34 = i33 ^ (i33 << 13);
                                int i35 = i34 ^ (i34 >>> 17);
                                ((int[]) objArr14[3])[0] = i35 ^ (i35 << 5);
                                return objArr14;
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        }
                        d = (e + 83) % 128;
                        Object[] objArr15 = new Object[1];
                        a(new int[]{-202020557, -798506048, -2055637670, 1695549121, -1396401771, -599579527, -636540245, 1279962160, -1851405278, -737256070, -1067685982, 1813409852, 1238795429, 163985643, 1047594413, 593188183}, ((Process.getThreadPriority(0) + 20) >> 6) + 31, objArr15);
                        file2 = new File(((String) objArr15[0]).intern());
                        if (file2.canRead()) {
                            d = (e + 111) % 128;
                            zEquals = false;
                        } else {
                            fileReader2 = new FileReader(file2);
                            bufferedReader2 = new BufferedReader(fileReader2);
                            String line4 = bufferedReader2.readLine();
                            Object[] objArr16 = new Object[1];
                            a(new int[]{-2133745110, -168626337}, -ExpandableListView.getPackedPositionChild(0L), objArr16);
                            zEquals = line4.equals(((String) objArr16[0]).intern());
                            fileReader2.close();
                            bufferedReader2.close();
                        }
                    } catch (Exception unused4) {
                    }
                } catch (Exception unused5) {
                }
                str = null;
                if (zEquals) {
                    Object[] objArr17 = new Object[1];
                    a(new int[]{342423571, -2036930931, -37448725, -2005228211, 1650534756, -2040756621, 760413639, 1526207587, -1493743912, 1505238119, 1236004978, 531360679, -1493743912, 1505238119, 1236004978, 531360679, -1382397625, -2126643555}, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 36, objArr17);
                    file = new File(((String) objArr17[0]).intern());
                    if (file.canRead()) {
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr18 = new Object[1];
                        a(new int[]{-2133745110, -168626337}, -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr18);
                        zEquals2 = line5.equals(((String) objArr18[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    }
                    if (!zEquals2) {
                    }
                    c = 0;
                }
                Object[] objArr19 = new Object[4];
                int[] iArr3 = new int[1];
                objArr19[c] = iArr3;
                int[] iArr4 = new int[1];
                objArr19[1] = iArr4;
                objArr19[3] = new int[1];
                iArr3[c] = i;
                iArr4[c] = i;
                objArr19[r7] = null;
                int iMyTid2 = Process.myTid();
                int i36 = ~iMyTid2;
                int i37 = i2 + (-1269060860) + (((~((-572907220) | i36)) | 2098897) * 168) + ((~((-2098898) | iMyTid2)) * 168) + (((~(iMyTid2 | (-570808323))) | (~(i36 | (-154806226))) | 152707328) * 168);
                int i38 = i37 ^ (i37 << 13);
                int i39 = i38 ^ (i38 >>> 17);
                ((int[]) objArr19[3])[0] = i39 ^ (i39 << 5);
                return objArr19;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        public static boolean e(int i) {
            int i2 = d;
            int i3 = i2 + 19;
            e = i3 % 128;
            if (i3 % 2 != 0) {
                if (i == 7144) {
                    return true;
                }
            } else if (i == 200) {
                return true;
            }
            if (i == 201) {
                return true;
            }
            int i4 = i2 + 81;
            int i5 = i4 % 128;
            e = i5;
            if (i4 % 2 != 0) {
                if (i == 11382) {
                    return true;
                }
            } else if (i == 202) {
                return true;
            }
            d = (i5 + 11) % 128;
            if (i == 204) {
                return true;
            }
            d = (i5 + 51) % 128;
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002a  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0031). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(short r6, short r7, byte r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 4
                int r6 = 1 - r6
                int r7 = r7 * 3
                int r7 = r7 + 99
                int r8 = r8 * 3
                int r8 = 3 - r8
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.j.a.d.$$a
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L18
                r7 = r6
                r3 = r0
                r4 = r2
                r0 = r8
                goto L31
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r8 = r8 + 1
                int r3 = r3 + 1
                if (r3 != r6) goto L2a
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L2a:
                r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L31:
                int r8 = -r8
                int r7 = r7 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.j.a.d.f(short, short, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{60, 109, -67, SeosApduFactory.INS_GET_DATA};
            $$b = 186;
        }

        static void init$1() {
            $$c = new byte[]{69, 70, -33, -102};
            $$d = 157;
        }

        public /* synthetic */ d(byte b2) {
            this();
        }
    }

    public a(int i, @Nullable String str) {
        this.c = i;
        this.b = str;
    }
}
