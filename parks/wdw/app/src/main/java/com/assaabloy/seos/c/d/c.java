package com.assaabloy.seos.c.d;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.domain.AmrObjectPriority;
import com.assaabloy.seos.access.domain.Parsable;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.assaabloy.seos.c.j.x;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class c implements WritableSeosObject {
    public static final SeosTag a = new SeosTag(65351);
    private static int f = 1;
    private static int g = 1;
    private static int i;
    private static int j;
    public final com.assaabloy.seos.c.j.r<d> b;
    public final d c;
    public final d d;
    public final com.assaabloy.seos.c.j.r<d> e;

    public static class a implements Parsable<c> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int c;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, short r6, int r7) {
            /*
                int r5 = r5 * 4
                int r5 = 4 - r5
                byte[] r0 = com.assaabloy.seos.c.d.c.a.$$a
                int r6 = r6 * 4
                int r1 = r6 + 1
                int r7 = r7 * 2
                int r7 = 104 - r7
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L17
                r4 = r7
                r3 = r2
                r7 = r5
                goto L2a
            L17:
                r3 = r7
                r7 = r5
                r5 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r6) goto L26
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L26:
                int r3 = r3 + 1
                r4 = r0[r7]
            L2a:
                int r4 = -r4
                int r5 = r5 + r4
                int r7 = r7 + 1
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.c.a.$$c(byte, short, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            c = 1;
            e = -2108220307;
        }

        private static d b(int i, SeosObject seosObject) throws Throwable {
            c = (a + 1) % 128;
            if (e(seosObject.seosTag().tag()) == i) {
                return new d(seosObject);
            }
            int i2 = c + 17;
            a = i2 % 128;
            if (i2 % 2 != 0) {
                Object[] objArr = new Object[1];
                f(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 1) + 55, true, "\ufff9\u0012\t\u001c\u0014\t\u0007\u0018\t\bￄ\u0018\u0005\u000bￄ\n\u0013\u0019\u0012\bￄ\r\u0012ￄ￬\ufff3\ufff8\ufff4ￄ\u0013\u0006\u000e\t\u0007\u0018", (TypedValue.complexToFraction(1, 0.0f, 1.0f) > 1.0f ? 1 : (TypedValue.complexToFraction(1, 0.0f, 1.0f) == 1.0f ? 0 : -1)) + 92, 12709 >> (ViewConfiguration.getEdgeSlop() >>> 79), objArr);
                throw x.a(((String) objArr[0]).intern());
            }
            Object[] objArr2 = new Object[1];
            f(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 35, false, "\ufff9\u0012\t\u001c\u0014\t\u0007\u0018\t\bￄ\u0018\u0005\u000bￄ\n\u0013\u0019\u0012\bￄ\r\u0012ￄ￬\ufff3\ufff8\ufff4ￄ\u0013\u0006\u000e\t\u0007\u0018", 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 289 - (ViewConfiguration.getEdgeSlop() >> 16), objArr2);
            throw x.a(((String) objArr2[0]).intern());
        }

        private static c d(byte[] bArr) throws Throwable {
            try {
                SeosInputStream seosInputStream = new SeosInputStream(bArr);
                try {
                    d dVarB = b(128, seosInputStream.readObject());
                    d dVarB2 = b(129, seosInputStream.readObject());
                    com.assaabloy.seos.c.j.r rVarE = com.assaabloy.seos.c.j.r.e();
                    com.assaabloy.seos.c.j.r rVarE2 = com.assaabloy.seos.c.j.r.e();
                    while (true) {
                        SeosObject object = seosInputStream.readObject();
                        if (object == null) {
                            c cVar = new c(dVarB, dVarB2, rVarE, rVarE2);
                            seosInputStream.close();
                            c = (a + 77) % 128;
                            return cVar;
                        }
                        int iE = e(object.seosTag().tag());
                        com.assaabloy.seos.c.j.r rVarA = com.assaabloy.seos.c.j.r.a(new d(object));
                        if (iE == 130) {
                            rVarE = rVarA;
                        } else {
                            if (iE != 131) {
                                Object[] objArr = new Object[1];
                                f((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 13, false, "ￅ￭\ufff4\ufff9\ufff5ￅ\u0014\u0007\u000f\n\b\u0019\ufffa\u0013\n\u001d\u0015\n\b\u0019\n\tￅ\u0019\u0006\fￅ\u000e\u0013", Color.green(0) + 29, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 288, objArr);
                                throw x.a(((String) objArr[0]).intern());
                            }
                            c = (a + 9) % 128;
                            rVarE2 = rVarA;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        seosInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                Object[] objArr2 = new Object[1];
                f((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 22, false, "￨\uffef\ufff4\ufff0\uffc0\u0013\u0014\u0012\u0015\u0003\u0014\u0015\u0012\u0005\uffc0\t\u000e\u0016\u0001\f\t\u0004", 22 - KeyEvent.normalizeMetaState(0), 294 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr2);
                throw x.a(((String) objArr2[0]).intern());
            }
        }

        private static int e(int i) {
            int i2 = a + 13;
            c = i2 % 128;
            return i2 % 2 == 0 ? i & 96 : i & (-17);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0158  */
        /* JADX WARN: Code duplicated, block: B:39:0x0159  */
        private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            int i4;
            Throwable cause;
            int i5;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr = new char[i2];
            int i10 = 0;
            mVar.d = 0;
            while (true) {
                int i11 = mVar.d;
                if (i11 >= i2) {
                    break;
                }
                $10 = ($11 + 81) % 128;
                char c2 = charArray[i11];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr[i11] = c3;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(e);
                    objArr2[i10] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1274;
                        int iResolveSizeAndState = 19 - View.resolveSizeAndState(i10, i10, i10);
                        char defaultSize = (char) View.getDefaultSize(i10, i10);
                        i5 = 224540892;
                        byte b = (byte) i10;
                        byte b2 = b;
                        String str$$c = $$c(b, b2, (byte) (b2 + 1));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, iResolveSizeAndState, defaultSize, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i5 = 224540892;
                    }
                    cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i10] = mVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE2 == null) {
                        int i12 = i10;
                        byte b3 = (byte) i12;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(i10) + 1161, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i12) + 19, (char) (4787 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $10 = ($11 + 31) % 128;
                    i10 = 0;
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
            if (i > 0) {
                mVar.c = i;
                char[] cArr2 = new char[i2];
                i4 = 0;
                System.arraycopy(cArr, 0, cArr2, 0, i2);
                int i13 = mVar.c;
                System.arraycopy(cArr2, 0, cArr, i2 - i13, i13);
                int i14 = mVar.c;
                System.arraycopy(cArr2, i14, cArr, 0, i2 - i14);
            } else {
                i4 = 0;
            }
            if (z) {
                char[] cArr3 = new char[i2];
                mVar.d = i4;
                while (true) {
                    int i15 = mVar.d;
                    if (i15 >= i2) {
                        break;
                    }
                    cArr3[i15] = cArr[(i2 - i15) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1160 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 20, (char) (Color.alpha(0) + 4786), -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr = cArr3;
            }
            objArr[0] = new String(cArr);
        }

        static void init$0() {
            $$a = new byte[]{62, -108, -41, 52};
            $$b = 55;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public final boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = a + 3;
            c = i % 128;
            if (i % 2 != 0) {
                return seosTag.equals(c.a);
            }
            seosTag.equals(c.a);
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public final /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = a + 63;
            c = i % 128;
            if (i % 2 != 0) {
                return d(bArr);
            }
            int i2 = 24 / 0;
            return d(bArr);
        }
    }

    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static long c;
        private static char[] d;
        private SeosObject e;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r5, short r6, short r7) {
            /*
                int r7 = r7 + 110
                byte[] r0 = com.assaabloy.seos.c.d.c.d.$$c
                int r5 = r5 * 3
                int r1 = 1 - r5
                int r6 = r6 * 2
                int r6 = r6 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                int r5 = 0 - r5
                if (r0 != 0) goto L17
                r3 = r7
                r4 = r2
                r7 = r6
                goto L27
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r5) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L25:
                r3 = r0[r6]
            L27:
                int r6 = r6 + 1
                int r7 = r7 + r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.c.d.$$e(int, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            b = 0;
            a = 1;
            d = new char[]{31253, 43925, 55564, 3799, 15478, 25099, 37767, 49453, 63177, 9316, 19003, 31629, 43306, 57024, 3189, 12825, 25512, 37155, 50892, 42896, 30236, 1210, 54109, 57830, 49035, 19996, 7319, 11096, 63999, 38823, 42524, 29885, 832, 53740, 61318, 48674, 19631, 62626, 9527, 22419, 32895, 45764, 60584, 7483, 20443, 30844, 43738, 50409, 62745, 10142, 20595, 33498, 48290, 24634, 45564, 50008, 5288, 9810, 30844, 35308, 56145, 60587, 15898, 20605, 24996, 45897, 50338, 5659, 10342, 31186, 35584, 56501, 60937, '|', 20948, 25408, 46253, 50690, 6192, 10706, 31582, 36031, 56853, 61564, 477, 21281, 25744, 46613, 51305, 6620, 11060, 31916, 36369, 62637, 9526, 22407, 62700, 9513, 22405, 32866, 45768, 60654, 7468, 20364, 30816, 43654, 50348, 62776, 10121, 20607, 33482, 48297, 60748, 8095, 18531, 31455, 38058, 50434, 63386, 8266, 21206, 36007, 48390, 61343, 6263, 19156, 25771, 62706, 36125, 23771, 11903, 63887, 52085, 38235, 25803, 13942, 396, 54077, 48474, 35971, 24174, 10629, 64316, 50497, 38133, 26151, 12690, 814, 60763, 48371, 36455, 22922, 11045, 62743, 50402, 38526, 24971, 13091, 7511, 60666, 48661, 35255, 23337, 9554};
            c = -4920059787000339111L;
        }

        public d(SeosObject seosObject) {
            this.e = seosObject;
        }

        public static Object[] a(int i, int i2) throws Throwable {
            long j;
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            long j2 = 0;
            try {
                Object[] objArr3 = new Object[1];
                f((Process.myTid() >> 22) + 19, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 36542), View.getDefaultSize(0, 0), objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                f(17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 21283), 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        j = j2;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i4 = ~(113515274 | i);
                        int i5 = i2 + (((576712848 | i4) * (-658)) - 28236124) + ((i4 | 538697872) * 658);
                        int i10 = (i5 << 13) ^ i5;
                        int i11 = i10 ^ (i10 >>> 17);
                        break;
                    }
                    String str2 = strArr[i3];
                    j = j2;
                    try {
                        Object[] objArr5 = new Object[1];
                        f(16 - KeyEvent.getDeadChar(0, 0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 37 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            a = (b + 1) % 128;
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                            int i12 = ~i;
                            int i13 = i2 + (-667219237) + (((~((-1003453398) | i12)) | (-275739953)) * (-602)) + (((~((-1003453398) | i)) | 729811653 | (~((-2098209) | i12))) * (-301)) + ((~(i12 | (-275739953))) * 301) + 16;
                            int i14 = (i13 << 13) ^ i13;
                            int i15 = i14 ^ (i14 >>> 17);
                            break;
                        }
                        i3++;
                        j2 = j;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                        int i16 = ~i;
                        int i17 = i2 + (-1959897428) + ((i | 605779200) * 988) + (((~(666598834 | i16)) | 294976) * (-1976)) + ((605779200 | (~((-61114611) | i)) | (~(i16 | 61114610))) * 988) + 16;
                        int i18 = (i17 << 13) ^ i17;
                        int i19 = i18 ^ (i18 >>> 17);
                    }
                }
            } catch (Exception unused2) {
                j = j2;
            }
            if (i != ((int[]) objArr[1])[0]) {
                a = (b + 11) % 128;
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1915;
                    int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(j);
                    char c2 = (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 51163);
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 - 1);
                    Object[] objArr6 = new Object[1];
                    g(b2, b3, (byte) (b3 + 1), objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, packedPositionChild, c2, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j3 = -135277852;
                long j4 = (((long) 477) * j3) + (((long) (-475)) * jLongValue);
                long j5 = -1;
                long j10 = ((j3 ^ j5) | jLongValue) ^ j5;
                long j11 = jLongValue ^ j5;
                long j12 = i;
                long j13 = ((j11 | j3) | j12) ^ j5;
                long j14 = j4 + (((long) (-476)) * (j10 | j13)) + (((long) 952) * j13) + (((long) 476) * (((j11 | (j12 ^ j5)) | j3) ^ j5)) + ((long) 484476675);
                int iMyUid = Process.myUid();
                int i20 = ~iMyUid;
                int i21 = (~(1676283103 | i20)) | 67211552;
                int i22 = ~(iMyUid | (-562036875));
                int i23 = ((int) (j14 >> 32)) & (814090096 + ((i21 | i22) * (-713)) + (i22 * 1426) + ((~(1181457781 | i20)) * 713));
                int priority = Thread.currentThread().getPriority();
                int i24 = ~priority;
                if ((i23 | (((int) j14) & ((-501357939) + (((~((-180669639) | i24)) | 176213126) * 168) + ((~((-176213127) | priority)) * 168) + (((~(priority | (-4456513))) | (~(i24 | 1617896048)) | (-1794109175)) * 168)))) == 1) {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                    int i25 = i2 + (((~((-521138977) | i)) | 325050532) * 262) + 990692596 + (((~((-521138977) | (~i))) | 325050532) * 262) + 16;
                    int i26 = (i25 << 13) ^ i25;
                    int i27 = i26 ^ (i26 >>> 17);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                    int i28 = ~startElapsedRealtime;
                    int i29 = i2 + (-2032258236) + (((~(startElapsedRealtime | (-310623490))) | (~((-761283239) | i28)) | 33569793) * (-68)) + ((~((-277053697) | i28)) * (-68)) + (((~(310623489 | i28)) | (-1038336935)) * 68);
                    int i30 = (i29 << 13) ^ i29;
                    int i31 = i30 ^ (i30 >>> 17);
                    ((int[]) objArr2[3])[0] = i31 ^ (i31 << 5);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    f(40 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 38102), (ExpandableListView.getPackedPositionForChild(0, 0) > j ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j ? 0 : -1)) + 54, objArr7);
                    File file = new File(((String) objArr7[0]).intern());
                    if (file.canRead()) {
                        FileReader fileReader = new FileReader(file);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line = bufferedReader.readLine();
                            Object[] objArr8 = new Object[1];
                            f(View.MeasureSpec.getSize(0) + 3, (char) ((-1) - ImageFormat.getBitsPerPixel(0)), 93 - View.MeasureSpec.getMode(0), objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader.close();
                                bufferedReader.close();
                                b = (a + 79) % 128;
                                str = null;
                            } else {
                                a = (b + 21) % 128;
                                fileReader.close();
                                bufferedReader.close();
                                str = line;
                            }
                        } catch (Throwable th2) {
                            fileReader.close();
                            bufferedReader.close();
                            throw th2;
                        }
                    } else {
                        str = null;
                    }
                } catch (Exception unused3) {
                }
                try {
                    Object[] objArr9 = new Object[1];
                    f(KeyEvent.normalizeMetaState(0) + 31, (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 96 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr9);
                    File file2 = new File(((String) objArr9[0]).intern());
                    if (file2.canRead()) {
                        FileReader fileReader2 = new FileReader(file2);
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                        try {
                            String line2 = bufferedReader2.readLine();
                            Object[] objArr10 = new Object[1];
                            f((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)) + 126, objArr10);
                            zEquals = line2.equals(((String) objArr10[0]).intern());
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
                }
                if (zEquals) {
                    try {
                        Object[] objArr11 = new Object[1];
                        f(36 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 31217), 128 - ((Process.getThreadPriority(0) + 20) >> 6), objArr11);
                        File file3 = new File(((String) objArr11[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line3 = bufferedReader3.readLine();
                                Object[] objArr12 = new Object[1];
                                f((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, (char) View.MeasureSpec.getMode(0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, objArr12);
                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                fileReader3.close();
                                bufferedReader3.close();
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        } else {
                            zEquals2 = false;
                        }
                    } catch (Exception unused5) {
                    }
                    if (zEquals2 && str != null) {
                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                        int startUptimeMillis = (int) Process.getStartUptimeMillis();
                        int i32 = i2 + ((((-695383012) + (((~startUptimeMillis) | (-178255185)) * 1444)) + (((~(startUptimeMillis | 452836858)) | ((~(274876586 | startUptimeMillis)) | (-452984315))) * (-1444))) - 148776016);
                        int i33 = i32 ^ (i32 << 13);
                        int i34 = i33 ^ (i33 >>> 17);
                        ((int[]) objArr13[3])[0] = i34 ^ (i34 << 5);
                        return objArr13;
                    }
                }
                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i35 = ~i;
                int i36 = i2 + 1019425018 + ((i | 446525891) * (-859)) + (((~(i | (-276828354))) | (~(446525891 | i35))) * 859) + (((~((-281187554) | i35)) | 4359200) * 859);
                int i37 = i36 ^ (i36 << 13);
                int i38 = i37 ^ (i37 >>> 17);
                return objArr14;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        /* JADX WARN: Code duplicated, block: B:35:0x017b  */
        /* JADX WARN: Code duplicated, block: B:36:0x017c  */
        private static void f(int i, char c2, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            char c3;
            com.e.b.o oVar = new com.e.b.o();
            long[] jArr = new long[i];
            oVar.a = 0;
            while (true) {
                int i4 = oVar.a;
                if (i4 >= i) {
                    break;
                }
                try {
                    Object[] objArr2 = {Integer.valueOf(d[i2 + i4])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) 0;
                        i3 = -171558535;
                        byte b3 = b2;
                        c3 = 1;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1218 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 1794125508, false, $$e(b2, b3, b3), new Class[]{cls});
                    } else {
                        i3 = -171558535;
                        c3 = 1;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i4;
                    long j2 = c;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[2] = Long.valueOf(j2);
                    objArr3[c3] = Long.valueOf(j);
                    objArr3[0] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int keyRepeatDelay = 2099 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 19;
                        char maximumDrawingCacheSize = (char) (60986 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        String str$$e = $$e(b4, b5, (byte) (b5 + 1));
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, absoluteGravity, maximumDrawingCacheSize, -386512572, false, str$$e, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[c3] = oVar;
                    objArr4[0] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - View.MeasureSpec.getSize(0), 17 - (ViewConfiguration.getTouchSlop() >> 8), (char) (View.resolveSizeAndState(0, 0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    $10 = ($11 + 57) % 128;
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
            char[] cArr = new char[i];
            oVar.a = 0;
            $11 = ($10 + 103) % 128;
            while (true) {
                int i5 = oVar.a;
                if (i5 >= i) {
                    String str = new String(cArr);
                    $10 = ($11 + 39) % 128;
                    objArr[0] = str;
                    return;
                } else {
                    $10 = ($11 + 75) % 128;
                    cArr[i5] = (char) jArr[i5];
                    Object[] objArr5 = {oVar, oVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), ExpandableListView.getPackedPositionType(0L) + 17, (char) (4679 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
        }

        private static void g(byte b2, int i, int i2, Object[] objArr) {
            int i3 = i + 4;
            int i4 = (i2 * 4) + 99;
            int i5 = b2 * 3;
            byte[] bArr = $$a;
            byte[] bArr2 = new byte[i5 + 1];
            int i10 = -1;
            if (bArr == null) {
                i4 += i5;
            }
            while (true) {
                i10++;
                bArr2[i10] = (byte) i4;
                i3++;
                if (i10 == i5) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                i4 += bArr[i3];
            }
        }

        static void init$0() {
            $$a = new byte[]{19, 98, 20, 5};
            $$b = 20;
        }

        static void init$1() {
            $$c = new byte[]{47, 108, 6, -120};
            $$d = 96;
        }

        public final byte[] b() {
            a = (b + 101) % 128;
            int priority = Thread.currentThread().getPriority();
            com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime());
            int iC = c();
            Object[] objArr = {dVar, Integer.valueOf(iC), this.e.seosData()};
            int id = (int) Thread.currentThread().getId();
            Object[] objArr2 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), objArr, -1081651442, 1081651454, id, new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())};
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr2, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
            b = (a + 23) % 128;
            return bArr;
        }

        public final int c() {
            int i = b + 59;
            a = i % 128;
            int i2 = i % 2;
            SeosTag seosTag = this.e.seosTag();
            if (i2 != 0) {
                return seosTag.tag();
            }
            seosTag.tag();
            throw null;
        }

        public final byte[] d() {
            a = (b + 1) % 128;
            byte[] bArrSeosData = this.e.seosData();
            a = (b + 73) % 128;
            return bArrSeosData;
        }

        public final boolean e() {
            b = (a + 115) % 128;
            if ((c() & 16) != 0) {
                a = (b + 85) % 128;
                return true;
            }
            b = (a + 11) % 128;
            return false;
        }
    }

    static {
        int i2 = i;
        g = ((i2 & 57) + (i2 | 57)) % 128;
    }

    public c(d dVar, d dVar2, com.assaabloy.seos.c.j.r<d> rVar, com.assaabloy.seos.c.j.r<d> rVar2) {
        this.d = dVar;
        this.c = dVar2;
        this.b = rVar;
        this.e = rVar2;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        int i2 = f;
        int i3 = i2 ^ 59;
        int i4 = ((((i2 & 59) | i3) << 1) - (~(-i3))) - 1;
        j = i4 % 128;
        if (i4 % 2 == 0) {
            return a;
        }
        throw null;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        c cVar = (c) objArr[0];
        j = (f + 23) % 128;
        int priority = Thread.currentThread().getPriority();
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime());
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int iTag = ((SeosTag) e(867627977, (int) SystemClock.elapsedRealtime(), new Object[]{cVar}, startUptimeMillis, -867627974, new Random().nextInt(), startElapsedRealtime)).tag();
        int iNextInt = new Random().nextInt();
        int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
        Object[] objArr2 = {dVar, Integer.valueOf(iTag), (byte[]) e(-270663990, Process.myPid(), new Object[]{cVar}, iNextInt, 270663992, (int) Process.getStartUptimeMillis(), startUptimeMillis2)};
        int id = (int) Thread.currentThread().getId();
        Object[] objArr3 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), objArr2, -1081651442, 1081651454, id, new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr3, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int iIdentityHashCode = System.identityHashCode(cVar);
        int i2 = ~(((-1495480923) & iIdentityHashCode) | ((-1495480923) ^ iIdentityHashCode));
        int i3 = 1075984986 & i2;
        int i4 = (i2 | 1075984986) & (~i3);
        int i5 = ((i4 & i3) | (i4 ^ i3)) * (-566);
        int i10 = 296140673 & i5;
        int i11 = -(-((i5 ^ 296140673) | i10));
        int i12 = (i10 & i11) + (i11 | i10);
        int i13 = ((i12 ^ 749895414) | (i12 & 749895414)) << 1;
        int i14 = -((749895414 & (~i12)) | ((-749895415) & i12));
        int i15 = ((i13 | i14) << 1) - (i14 ^ i13);
        int i16 = (-419495937) & iIdentityHashCode;
        int i17 = (iIdentityHashCode | (-419495937)) & (~i16);
        int i18 = i15 + ((~((i17 & i16) | (i17 ^ i16))) * 566);
        int iIdentityHashCode2 = System.identityHashCode(cVar);
        int i19 = (-1256722084) & iIdentityHashCode2;
        int i20 = ((-1256722084) | iIdentityHashCode2) & (~i19);
        int i21 = ~((i20 & i19) | (i20 ^ i19));
        int i22 = 1084230787 ^ i21;
        int i23 = i21 & 1084230787;
        int i24 = -(-(((i23 & i22) | (i22 ^ i23)) * 1504));
        int i25 = 1457393862 & i24;
        int i26 = i25 + ((i24 ^ 1457393862) | i25);
        int i27 = (~((iIdentityHashCode2 & (-172491297)) | ((-172491297) ^ iIdentityHashCode2))) * (-1504);
        int i28 = i26 & i27;
        int i29 = (i27 | i26) & (~i28);
        int i30 = -(-(i28 << 1));
        int i31 = (i29 ^ i30) + ((i29 & i30) << 1);
        if (i18 > ((i31 | 745794048) << 1) - (745794048 ^ i31)) {
            return bArr;
        }
        throw null;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        c cVar = (c) objArr[0];
        int i2 = j;
        int i3 = i2 ^ 117;
        int i4 = ((i2 & 117) | i3) << 1;
        int i5 = -i3;
        int i10 = ((i4 | i5) << 1) - (i4 ^ i5);
        f = i10 % 128;
        if (i10 % 2 == 0) {
            int priority = Thread.currentThread().getPriority();
            com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime());
            Object[] objArr2 = {dVar, cVar.d.b()};
            int i11 = (int) Runtime.getRuntime().totalMemory();
            Object[] objArr3 = {dVar, cVar.c.b()};
            int i12 = (int) Runtime.getRuntime().totalMemory();
            cVar.b.b();
            throw null;
        }
        int priority2 = Thread.currentThread().getPriority();
        com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority2, Process.myUid(), (int) Process.getStartElapsedRealtime());
        Object[] objArr4 = {dVar2, cVar.d.b()};
        int i13 = (int) Runtime.getRuntime().totalMemory();
        Object[] objArr5 = {dVar2, cVar.c.b()};
        int i14 = (int) Runtime.getRuntime().totalMemory();
        if (cVar.b.b()) {
            int i15 = f;
            int i16 = (i15 & (-94)) | ((~i15) & 93);
            int i17 = -(-((i15 & 93) << 1));
            j = ((i16 & i17) + (i17 | i16)) % 128;
            Object[] objArr6 = {dVar2, cVar.b.c().b()};
            int i18 = (int) Runtime.getRuntime().totalMemory();
            int i19 = f;
            int i20 = i19 & 89;
            int i21 = (i19 | 89) & (~i20);
            int i22 = -(-(i20 << 1));
            j = ((i21 ^ i22) + ((i21 & i22) << 1)) % 128;
        }
        if (cVar.e.b()) {
            int i23 = j;
            int i24 = (i23 & (-38)) | ((~i23) & 37);
            int i25 = -(-((i23 & 37) << 1));
            f = ((i24 ^ i25) + ((i25 & i24) << 1)) % 128;
            Object[] objArr7 = {dVar2, cVar.e.c().b()};
            int i26 = (int) Runtime.getRuntime().totalMemory();
            int i27 = j;
            int i28 = i27 & 65;
            int i29 = -(-((i27 ^ 65) | i28));
            f = ((i28 ^ i29) + ((i29 & i28) << 1)) % 128;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{dVar2}, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        int i30 = j;
        int i31 = i30 & 41;
        int i32 = -(-((i30 ^ 41) | i31));
        int i33 = (i31 & i32) + (i32 | i31);
        f = i33 % 128;
        if (i33 % 2 == 0) {
            int i34 = 91 / 0;
        }
        return bArr;
    }

    public static /* synthetic */ Object e(int i2, int i3, Object[] objArr, int i4, int i5, int i10, int i11) {
        int i12 = ~i4;
        int i13 = ~(i12 | i2);
        int i14 = ~i5;
        int i15 = ~i2;
        int i16 = (~(i15 | i12)) | i14;
        int i17 = (~(i4 | i2)) | (~(i12 | i14 | i15));
        int i18 = i5 + i2 + i11 + ((-1136091917) * i3) + (376669458 * i10);
        int i19 = i18 * i18;
        int i20 = ((-905468225) * i5) + 1718550528 + ((-1748215485) * i2) + (i13 * (-421373630)) + (421373630 * i16) + ((-421373630) * i17) + ((-1326841856) * i11) + ((-2044854272) * i3) + (41156608 * i10) + (1721171968 * i19);
        int i21 = ((i5 * (-924404593)) - 1636593565) + (i2 * (-924403757)) + (i13 * 418) + (i16 * (-418)) + (i17 * 418) + (i11 * (-924404175)) + (i3 * (-2083730301)) + (i10 * 182666354) + (i19 * (-51970048));
        int i22 = i20 + (i21 * i21 * (-653721600));
        if (i22 == 1) {
            return b(objArr);
        }
        if (i22 == 2) {
            return c(objArr);
        }
        if (i22 == 3) {
            return a(objArr);
        }
        if (i22 != 4) {
            return e(objArr);
        }
        int i23 = f;
        int i24 = i23 & 101;
        int i25 = i24 + ((i23 ^ 101) | i24);
        j = i25 % 128;
        return Boolean.valueOf(i25 % 2 != 0);
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObject
    public final AmrObjectPriority amrObjectPriority() {
        return (AmrObjectPriority) e(-1713081677, (int) Process.getStartElapsedRealtime(), new Object[]{this}, (int) Runtime.getRuntime().freeMemory(), 1713081677, Process.myTid(), (int) Process.getStartElapsedRealtime());
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public final byte[] seosData() {
        return (byte[]) e(-270663990, Process.myPid(), new Object[]{this}, new Random().nextInt(), 270663992, (int) Process.getStartUptimeMillis(), (int) Process.getStartUptimeMillis());
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public final SeosTag seosTag() {
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return (SeosTag) e(867627977, (int) SystemClock.elapsedRealtime(), new Object[]{this}, startUptimeMillis, -867627974, new Random().nextInt(), startElapsedRealtime);
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObject
    public final byte[] tlvEncode() {
        return (byte[]) e(-240144268, Process.myUid(), new Object[]{this}, (int) Process.getElapsedCpuTime(), 240144269, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(194551762));
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObject
    public final boolean writeEmpty() {
        return ((Boolean) e(154910288, (int) SystemClock.uptimeMillis(), new Object[]{this}, new Random().nextInt(1112827718), -154910284, (int) SystemClock.elapsedRealtime(), new Random().nextInt())).booleanValue();
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        int i2 = j;
        f = ((((i2 | 22) << 1) - (i2 ^ 22)) - 1) % 128;
        AmrObjectPriority amrObjectPriority = AmrObjectPriority.RESERVED_TAGS_PRIORITY;
        int i3 = j;
        int i4 = i3 & 69;
        int i5 = (i3 ^ 69) | i4;
        int i10 = ((i4 | i5) << 1) - (i5 ^ i4);
        f = i10 % 128;
        if (i10 % 2 != 0) {
            return amrObjectPriority;
        }
        throw null;
    }
}
