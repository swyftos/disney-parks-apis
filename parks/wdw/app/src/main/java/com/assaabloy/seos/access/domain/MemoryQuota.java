package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.ByteUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.m;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
public final class MemoryQuota extends WritableSeosObjectBase {
    public static final SeosTag MEMORY_QUOTA_TAG = new SeosTag(57197);
    private static final int UNSIGNED_SHORT_MAX_VALUE = 65535;
    private int size;

    public static class Parser implements Parsable<MemoryQuota> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static char c;
        private static int d;
        private static char[] e;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, int r7, int r8) {
            /*
                byte[] r0 = com.assaabloy.seos.access.domain.MemoryQuota.Parser.$$a
                int r6 = r6 * 4
                int r6 = r6 + 4
                int r8 = r8 + 69
                int r7 = r7 * 3
                int r7 = 1 - r7
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L16
                r8 = r6
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2c
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r4 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L2c:
                int r6 = r6 + r0
                int r8 = r8 + 1
                r0 = r8
                r8 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.MemoryQuota.Parser.$$c(short, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            a = 1;
            b = -2108220385;
            e = new char[]{62899, 62951, 62966, 62964, 62918, 62965, 62962, 62923, 62947, 62933, 62901, 62911, 62894, 62912, 62970, 62915, 62949, 62960, 62935, 62928, 62903, 62961, 62929, 62898, 62969, 62883, 62900, 62921, 62902, 62944, 62968, 62954, 62930, 62974, 62909, 62938, 62975, 62920, 62940, 62925, 62922, 62945, 62924, 62886, 62967, 62973, 62950, 62972, 62941};
            c = (char) 49166;
        }

        Parser() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] c(android.content.Context r36, int r37, int r38) {
            /*
                Method dump skipped, instruction units count: 2940
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.MemoryQuota.Parser.c(android.content.Context, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:41:0x015a  */
        /* JADX WARN: Code duplicated, block: B:42:0x015b  */
        private static void f(String str, int i, boolean z, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            int i4;
            if (str != null) {
                int i5 = $11 + 35;
                $10 = i5 % 128;
                if (i5 % 2 != 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            m mVar = new m();
            char[] cArr2 = new char[i];
            mVar.d = 0;
            while (true) {
                int i10 = mVar.d;
                if (i10 >= i) {
                    break;
                }
                char c2 = cArr[i10];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr2[i10] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(b)};
                    Object objE = e.e(-1799938123);
                    if (objE == null) {
                        int tapTimeout = 1274 - (ViewConfiguration.getTapTimeout() >> 16);
                        int longPressTimeout = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                        i4 = 224540892;
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, (byte) (b3 | 33));
                        Class cls = Integer.TYPE;
                        objE = e.a(tapTimeout, longPressTimeout, cLastIndexOf, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i4 = 224540892;
                    }
                    cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = e.e(i4);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = e.a(1161 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 19 - Color.blue(0), (char) (AndroidCharacter.getMirror('0') + 4738), -1425669691, false, $$c(b4, b5, (byte) (b5 | 35)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            if (i2 > 0) {
                $11 = ($10 + 9) % 128;
                mVar.c = i2;
                char[] cArr3 = new char[i];
                System.arraycopy(cArr2, 0, cArr3, 0, i);
                int i11 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i - i11, i11);
                int i12 = mVar.c;
                System.arraycopy(cArr3, i12, cArr2, 0, i - i12);
            }
            if (z) {
                char[] cArr4 = new char[i];
                mVar.d = 0;
                while (true) {
                    int i13 = mVar.d;
                    if (i13 >= i) {
                        break;
                    }
                    cArr4[i13] = cArr2[(i - i13) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = e.a(1161 - KeyEvent.normalizeMetaState(0), ((byte) KeyEvent.getModifierMetaStateMask()) + 20, (char) (Color.red(0) + 4786), -1425669691, false, $$c(b10, b11, (byte) (b11 | 35)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x011e  */
        /* JADX WARN: Code duplicated, block: B:40:0x0134  */
        /* JADX WARN: Code duplicated, block: B:43:0x0181 A[Catch: all -> 0x02f3, TryCatch #0 {all -> 0x02f3, blocks: (B:11:0x0036, B:13:0x0044, B:15:0x007a, B:19:0x0097, B:21:0x00a7, B:22:0x00d3, B:41:0x0136, B:43:0x0181, B:45:0x01ca, B:48:0x01dd, B:50:0x0214, B:52:0x025b), top: B:73:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:48:0x01dd A[Catch: all -> 0x02f3, TRY_ENTER, TryCatch #0 {all -> 0x02f3, blocks: (B:11:0x0036, B:13:0x0044, B:15:0x007a, B:19:0x0097, B:21:0x00a7, B:22:0x00d3, B:41:0x0136, B:43:0x0181, B:45:0x01ca, B:48:0x01dd, B:50:0x0214, B:52:0x025b), top: B:73:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0214 A[Catch: all -> 0x02f3, TryCatch #0 {all -> 0x02f3, blocks: (B:11:0x0036, B:13:0x0044, B:15:0x007a, B:19:0x0097, B:21:0x00a7, B:22:0x00d3, B:41:0x0136, B:43:0x0181, B:45:0x01ca, B:48:0x01dd, B:50:0x0214, B:52:0x025b), top: B:73:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x0259  */
        /* JADX WARN: Code duplicated, block: B:54:0x027a  */
        /* JADX WARN: Code duplicated, block: B:56:0x0282  */
        /* JADX WARN: Code duplicated, block: B:57:0x02a6  */
        private static void g(String str, byte b2, int i, Object[] objArr) throws Throwable {
            int i2;
            Object objE;
            int iIntValue;
            int i3;
            int i4;
            int i5;
            Object objE2;
            $11 = ($10 + 59) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            f fVar = new f();
            char[] cArr = e;
            Class cls = Integer.TYPE;
            int i10 = -725354824;
            int i11 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i12 = 0;
                while (i12 < length) {
                    $11 = ($10 + 63) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                        Object objE3 = e.e(i10);
                        if (objE3 == null) {
                            byte b3 = (byte) i11;
                            byte b4 = b3;
                            objE3 = e.a(Color.red(i11) + 2118, 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i11, i11), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 15339), 1923600289, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                        }
                        cArr2[i12] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                        i12++;
                        i10 = i10;
                        i11 = i11;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr = cArr2;
            }
            int i13 = i10;
            int i14 = i11;
            Object[] objArr3 = {Integer.valueOf(c)};
            Object objE4 = e.e(i13);
            long j = 0;
            if (objE4 == null) {
                byte b5 = (byte) i14;
                byte b10 = b5;
                objE4 = e.a(2118 - View.MeasureSpec.getSize(i14), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 19, (char) (ExpandableListView.getPackedPositionGroup(0L) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr3[i2] = (char) (charArray[i2] - b2);
            } else {
                i2 = i;
            }
            int i15 = 2;
            if (i2 > 1) {
                fVar.a = 0;
                while (true) {
                    int i16 = fVar.a;
                    if (i16 >= i2) {
                        break;
                    }
                    int i17 = $10 + 109;
                    $11 = i17 % 128;
                    if (i17 % i15 == 0) {
                        char c2 = charArray[i16];
                        fVar.c = c2;
                        char c3 = charArray[i16];
                        fVar.d = c3;
                        if (c2 == c3) {
                            cArr3[i16] = (char) (fVar.c - b2);
                            cArr3[i16 + 1] = (char) (fVar.d - b2);
                            j = j;
                            i15 = i15;
                        } else {
                            Object[] objArr4 = new Object[13];
                            objArr4[12] = fVar;
                            objArr4[11] = Integer.valueOf(cCharValue);
                            objArr4[10] = fVar;
                            objArr4[9] = fVar;
                            objArr4[8] = Integer.valueOf(cCharValue);
                            objArr4[7] = fVar;
                            objArr4[6] = fVar;
                            objArr4[5] = Integer.valueOf(cCharValue);
                            objArr4[4] = fVar;
                            objArr4[3] = fVar;
                            objArr4[i15] = Integer.valueOf(cCharValue);
                            objArr4[1] = fVar;
                            objArr4[0] = fVar;
                            objE = e.e(1841057700);
                            if (objE == null) {
                                int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 2386;
                                int iMyPid = 17 - (Process.myPid() >> 22);
                                char keyRepeatDelay = (char) (4679 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                                Class cls2 = Integer.TYPE;
                                objE = e.a(trimmedLength, iMyPid, keyRepeatDelay, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                            }
                            iIntValue = ((Integer) ((Method) objE).invoke(null, objArr4)).intValue();
                            i3 = fVar.j;
                            if (iIntValue == i3) {
                                Object[] objArr5 = new Object[11];
                                objArr5[10] = fVar;
                                objArr5[9] = Integer.valueOf(cCharValue);
                                objArr5[8] = fVar;
                                objArr5[7] = Integer.valueOf(cCharValue);
                                objArr5[6] = Integer.valueOf(cCharValue);
                                objArr5[5] = fVar;
                                objArr5[4] = fVar;
                                objArr5[3] = Integer.valueOf(cCharValue);
                                objArr5[i15] = Integer.valueOf(cCharValue);
                                objArr5[1] = fVar;
                                objArr5[0] = fVar;
                                objE2 = e.e(484423241);
                                if (objE2 == null) {
                                    int i18 = (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)) + 1199;
                                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18;
                                    char cMyTid = (char) (Process.myTid() >> 22);
                                    byte b11 = (byte) 0;
                                    byte b12 = b11;
                                    String str$$c = $$c(b11, b12, b12);
                                    Class cls3 = Integer.TYPE;
                                    objE2 = e.a(i18, scrollDefaultDelay, cMyTid, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                                }
                                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr5)).intValue();
                                int i19 = (fVar.e * cCharValue) + fVar.j;
                                int i20 = fVar.a;
                                cArr3[i20] = cArr[iIntValue2];
                                cArr3[i20 + 1] = cArr[i19];
                            } else {
                                i15 = i15;
                                i4 = fVar.b;
                                i5 = fVar.e;
                                if (i4 == i5) {
                                    $11 = ($10 + 95) % 128;
                                    int i21 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                    fVar.h = i21;
                                    int i22 = ((i3 + cCharValue) - 1) % cCharValue;
                                    fVar.j = i22;
                                    int i23 = (i5 * cCharValue) + i22;
                                    int i24 = fVar.a;
                                    cArr3[i24] = cArr[(i4 * cCharValue) + i21];
                                    cArr3[i24 + 1] = cArr[i23];
                                } else {
                                    int i25 = (i4 * cCharValue) + i3;
                                    int i26 = (i5 * cCharValue) + fVar.h;
                                    int i27 = fVar.a;
                                    cArr3[i27] = cArr[i25];
                                    cArr3[i27 + 1] = cArr[i26];
                                }
                            }
                        }
                    } else {
                        char c4 = charArray[i16];
                        fVar.c = c4;
                        char c5 = charArray[i16 + 1];
                        fVar.d = c5;
                        if (c4 == c5) {
                            cArr3[i16] = (char) (fVar.c - b2);
                            cArr3[i16 + 1] = (char) (fVar.d - b2);
                            j = j;
                            i15 = i15;
                        } else {
                            Object[] objArr6 = new Object[13];
                            objArr6[12] = fVar;
                            objArr6[11] = Integer.valueOf(cCharValue);
                            objArr6[10] = fVar;
                            objArr6[9] = fVar;
                            objArr6[8] = Integer.valueOf(cCharValue);
                            objArr6[7] = fVar;
                            objArr6[6] = fVar;
                            objArr6[5] = Integer.valueOf(cCharValue);
                            objArr6[4] = fVar;
                            objArr6[3] = fVar;
                            objArr6[i15] = Integer.valueOf(cCharValue);
                            objArr6[1] = fVar;
                            objArr6[0] = fVar;
                            objE = e.e(1841057700);
                            if (objE == null) {
                                int trimmedLength2 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 2386;
                                int iMyPid2 = 17 - (Process.myPid() >> 22);
                                char keyRepeatDelay2 = (char) (4679 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                                Class cls4 = Integer.TYPE;
                                objE = e.a(trimmedLength2, iMyPid2, keyRepeatDelay2, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
                            }
                            iIntValue = ((Integer) ((Method) objE).invoke(null, objArr6)).intValue();
                            i3 = fVar.j;
                            if (iIntValue == i3) {
                                Object[] objArr7 = new Object[11];
                                objArr7[10] = fVar;
                                objArr7[9] = Integer.valueOf(cCharValue);
                                objArr7[8] = fVar;
                                objArr7[7] = Integer.valueOf(cCharValue);
                                objArr7[6] = Integer.valueOf(cCharValue);
                                objArr7[5] = fVar;
                                objArr7[4] = fVar;
                                objArr7[3] = Integer.valueOf(cCharValue);
                                objArr7[i15] = Integer.valueOf(cCharValue);
                                objArr7[1] = fVar;
                                objArr7[0] = fVar;
                                objE2 = e.e(484423241);
                                if (objE2 == null) {
                                    int i110 = (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)) + 1199;
                                    int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18;
                                    char cMyTid2 = (char) (Process.myTid() >> 22);
                                    byte b13 = (byte) 0;
                                    byte b14 = b13;
                                    String str$$c2 = $$c(b13, b14, b14);
                                    Class cls5 = Integer.TYPE;
                                    objE2 = e.a(i110, scrollDefaultDelay2, cMyTid2, -1162113200, false, str$$c2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                                }
                                int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr7)).intValue();
                                int i111 = (fVar.e * cCharValue) + fVar.j;
                                int i28 = fVar.a;
                                cArr3[i28] = cArr[iIntValue3];
                                cArr3[i28 + 1] = cArr[i111];
                            } else {
                                i15 = i15;
                                i4 = fVar.b;
                                i5 = fVar.e;
                                if (i4 == i5) {
                                    $11 = ($10 + 95) % 128;
                                    int i29 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                    fVar.h = i29;
                                    int i210 = ((i3 + cCharValue) - 1) % cCharValue;
                                    fVar.j = i210;
                                    int i211 = (i5 * cCharValue) + i210;
                                    int i212 = fVar.a;
                                    cArr3[i212] = cArr[(i4 * cCharValue) + i29];
                                    cArr3[i212 + 1] = cArr[i211];
                                } else {
                                    int i213 = (i4 * cCharValue) + i3;
                                    int i214 = (i5 * cCharValue) + fVar.h;
                                    int i215 = fVar.a;
                                    cArr3[i215] = cArr[i213];
                                    cArr3[i215 + 1] = cArr[i214];
                                }
                            }
                        }
                    }
                    fVar.a += 2;
                    $11 = ($10 + 17) % 128;
                    i15 = i15;
                    j = j;
                }
            }
            for (int i30 = 0; i30 < i; i30++) {
                cArr3[i30] = (char) (cArr3[i30] ^ 13722);
            }
            String str2 = new String(cArr3);
            int i31 = $11 + 107;
            $10 = i31 % 128;
            if (i31 % 2 != 0) {
                throw null;
            }
            objArr[0] = str2;
        }

        static void init$0() {
            $$a = new byte[]{111, -13, -89, -32};
            $$b = 118;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            a = (d + 75) % 128;
            boolean zEquals = seosTag.equals(MemoryQuota.MEMORY_QUOTA_TAG);
            d = (a + 87) % 128;
            return zEquals;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            a = (d + 99) % 128;
            MemoryQuota memoryQuota = parse(seosTag, seosTag2, bArr);
            int i = d + 89;
            a = i % 128;
            if (i % 2 == 0) {
                int i2 = 93 / 0;
            }
            return memoryQuota;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public MemoryQuota parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            MemoryQuota memoryQuota = new MemoryQuota(ByteBuffer.wrap(ByteUtils.join(new byte[4 - bArr.length], bArr)).getInt());
            int i = a + 19;
            d = i % 128;
            if (i % 2 != 0) {
                int i2 = 16 / 0;
            }
            return memoryQuota;
        }
    }

    public MemoryQuota(int i) {
        super(MEMORY_QUOTA_TAG, ByteUtils.shortToByteArray((short) i), false, AmrObjectPriority.RESERVED_TAGS_PRIORITY);
        DataValidator.between(i, 0, UNSIGNED_SHORT_MAX_VALUE, "Size");
        this.size = i;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        return super.amrObjectPriority();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    public final int size() {
        return this.size;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ byte[] tlvEncode() {
        return super.tlvEncode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final String toString() {
        StringBuilder sb = new StringBuilder("MemoryQuota{size=");
        sb.append(this.size);
        sb.append('}');
        return sb.toString();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }
}
