package com.assaabloy.mobilekeys.api.ble.b.a.d.d;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import com.e.b.l;
import com.e.b.m;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static byte[] c;
    private static int e;
    private static short[] f;
    private static int g;
    private static int h;
    private static long j;

    @NotNull
    private List<c> d = new ArrayList();

    static final class a extends Lambda implements Function1<c, com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> {
        public static final a b = new a();

        a() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            c cVar = (c) obj;
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            return cVar.b();
        }
    }

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static int d;
        private static int e;

        @NotNull
        private final List<com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> a;
        private int c;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, byte r7, short r8) {
            /*
                int r8 = r8 * 3
                int r0 = 1 - r8
                int r6 = r6 * 2
                int r6 = r6 + 102
                int r7 = r7 * 4
                int r7 = r7 + 4
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.c.$$c
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                if (r1 != 0) goto L19
                r3 = r1
                r4 = r2
                r1 = r7
                goto L2e
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L25:
                int r3 = r3 + 1
                r4 = r1[r7]
                r5 = r1
                r1 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L2e:
                int r7 = -r7
                int r6 = r6 + r7
                int r7 = r1 + 1
                r1 = r3
                r3 = r4
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.c.$$e(int, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            e = 1;
            b = -2108220266;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull List<? extends com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> list) {
            Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
            this.a = list;
        }

        private int c() {
            int i = e + 7;
            d = i % 128;
            int i2 = i % 2;
            List<com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> list = this.a;
            if (i2 != 0) {
                list.size();
                throw null;
            }
            int size = list.size();
            d = (e + 21) % 128;
            return size;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x017c  */
        /* JADX WARN: Code duplicated, block: B:38:0x017d  */
        private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            float f;
            int i4;
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 51) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            m mVar = new m();
            char[] cArr2 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i5 = mVar.d;
                if (i5 >= i2) {
                    break;
                }
                $11 = ($10 + 71) % 128;
                char c = cArr[i5];
                mVar.e = c;
                char c2 = (char) (i3 + c);
                cArr2[i5] = c2;
                try {
                    Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(b)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int iBlue = Color.blue(0) + 1274;
                        int minimumFlingVelocity = 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        f = 0.0f;
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                        byte b2 = (byte) 0;
                        i4 = 224540892;
                        byte b3 = b2;
                        String str$$e = $$e(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, minimumFlingVelocity, cLastIndexOf, 852698796, false, str$$e, new Class[]{cls, cls});
                    } else {
                        f = 0.0f;
                        i4 = 224540892;
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        int i10 = (ViewConfiguration.getScrollFriction() > f ? 1 : (ViewConfiguration.getScrollFriction() == f ? 0 : -1)) + 1160;
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                        char cGreen = (char) (Color.green(0) + 4786);
                        byte b4 = (byte) ($$d & 1);
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i10, scrollBarFadeDuration, cGreen, -1425669691, false, $$e(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $10 = ($11 + 3) % 128;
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
                $10 = ($11 + 65) % 128;
                mVar.c = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i11 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i2 - i11, i11);
                int i12 = mVar.c;
                System.arraycopy(cArr3, i12, cArr2, 0, i2 - i12);
            }
            if (z) {
                int i13 = $10 + 37;
                $11 = i13 % 128;
                int i14 = i13 % 2;
                char[] cArr4 = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i15 = mVar.d;
                    if (i15 >= i2) {
                        break;
                    }
                    cArr4[i15] = cArr2[(i2 - i15) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        int i16 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1160;
                        int iMyTid = 19 - (Process.myTid() >> 22);
                        char touchSlop = (char) (4786 - (ViewConfiguration.getTouchSlop() >> 8));
                        byte b10 = (byte) ($$d & 1);
                        byte b11 = (byte) (b10 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i16, iMyTid, touchSlop, -1425669691, false, $$e(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002a  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(short r6, byte r7, byte r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 4
                int r6 = 1 - r6
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.c.$$a
                int r7 = r7 * 2
                int r7 = 3 - r7
                int r8 = r8 * 4
                int r8 = r8 + 99
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L18
                r3 = r0
                r4 = r2
                r0 = r8
                r8 = r7
                goto L32
            L18:
                r3 = r2
            L19:
                int r7 = r7 + 1
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L2a
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L2a:
                r4 = r0[r7]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L32:
                int r7 = r7 + r0
                r0 = r8
                r8 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.c.g(short, byte, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{37, 18, -90, 120};
            $$b = 210;
        }

        static void init$1() {
            $$c = new byte[]{16, -75, -60, -113};
            $$d = ApduCommand.APDU_DATA_MAX_LENGTH;
        }

        public final boolean a() {
            int i = e + 17;
            d = i % 128;
            if (i % 2 != 0) {
                c();
                throw null;
            }
            if (c() != 0) {
                return false;
            }
            int i2 = (d + 27) % 128;
            e = i2;
            int i3 = i2 + 31;
            d = i3 % 128;
            if (i3 % 2 == 0) {
                return true;
            }
            throw null;
        }

        @NotNull
        public final com.assaabloy.mobilekeys.api.ble.b.a.d.d.e b() {
            List<com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> list;
            int i;
            int i2 = d + 41;
            e = i2 % 128;
            if (i2 % 2 == 0) {
                list = this.a;
                i = this.c;
                this.c = i;
            } else {
                list = this.a;
                i = this.c;
                this.c = i + 1;
            }
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.e eVar = list.get(i);
            e = (d + 65) % 128;
            return eVar;
        }

        public final int d() {
            int i = d + 79;
            int i2 = i % 128;
            e = i2;
            int i3 = i % 2;
            int i4 = this.c;
            if (i3 == 0) {
                int i5 = 94 / 0;
            }
            d = (i2 + 45) % 128;
            return i4;
        }

        public final boolean e() {
            e = (d + 107) % 128;
            if (this.c == this.a.size()) {
                d = (e + 99) % 128;
                return true;
            }
            int i = d + 71;
            e = i % 128;
            if (i % 2 != 0) {
                return false;
            }
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x041f  */
        /* JADX WARN: Code duplicated, block: B:53:0x0421 A[Catch: Exception -> 0x041f, TRY_LEAVE, TryCatch #0 {Exception -> 0x041f, blocks: (B:50:0x03e6, B:53:0x0421, B:55:0x045c, B:57:0x0464, B:58:0x046a, B:54:0x042b), top: B:85:0x03e6, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x04a4  */
        /* JADX WARN: Code duplicated, block: B:64:0x04ae A[Catch: Exception -> 0x04ac, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x04ac, blocks: (B:60:0x046d, B:64:0x04ae, B:66:0x04e7, B:68:0x04ef, B:69:0x04f5, B:65:0x04b8), top: B:91:0x046d, inners: #6 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x046d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public static Object[] a(int i, int i2) throws Throwable {
            long j;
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
            long j2 = 0;
            try {
                Object[] objArr3 = new Object[1];
                f(12 - ExpandableListView.getPackedPositionType(0L), true, "\t\uffdd\f\uffff\u0001\u0001\u000f￼\uffff\uffde\r\u0003\ufffe\uffff\u000e�\uffff\b\b", 19 - (Process.myTid() >> 22), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 164, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                f((ViewConfiguration.getJumpTapTimeout() >> 16) + 7, false, "\ufffe\ufffb\u000e\u0000\u0000\ufffe\u000b\u0010\ufffa\u0002\r\u0002\u0007\u0000\uffdf\b\u000b\uffdd", 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 165, objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        j = j2;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i4 = ~i;
                        int i5 = i2 + (-1269060860) + (((~((-580664482) | i4)) | 8390657) * 168) + ((~((-8390658) | i)) * 168) + (((~(i4 | (-147048964))) | 138658306 | (~((-572273825) | i))) * 168);
                        int i10 = (i5 << 13) ^ i5;
                        int i11 = i10 ^ (i10 >>> 17);
                        break;
                    }
                    String str2 = strArr[i3];
                    j = j2;
                    try {
                        Object[] objArr5 = new Object[1];
                        f(12 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), true, "￤ￎ\u0013\u000fￎ\u0004\t\u000f\u0012\u0004\u000e\u0001\u0007\u0015\u0002\u0005", ((byte) KeyEvent.getModifierMetaStateMask()) + 17, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 159, objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                            int iActiveCount = Thread.activeCount();
                            int i12 = i2 + 1486948872 + (((~((-132571784) | iActiveCount)) | (-595141662)) * (-964)) + (((~((~iActiveCount) | (-132571784))) | 75940482) * (-964)) + 16;
                            int i13 = (i12 << 13) ^ i12;
                            int i14 = i13 ^ (i13 >>> 17);
                            ((int[]) objArr[3])[0] = i14 ^ (i14 << 5);
                            e = (d + 61) % 128;
                            break;
                        }
                        i3++;
                        j2 = j;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                        int iNextInt = new Random().nextInt(748855341);
                        int i15 = ~iNextInt;
                        int i16 = i2 + 306331710 + (((~((-673709126) | i15)) | (~(725614175 | iNextInt))) * (-831)) + ((~((-671609857) | iNextInt)) * (-1662)) + (((~(iNextInt | 673709125)) | (~(i15 | (-54004320))) | (~(54004319 | iNextInt))) * 831) + 16;
                        int i17 = (i16 << 13) ^ i16;
                        int i18 = i17 ^ (i17 >>> 17);
                        ((int[]) objArr[3])[0] = i18 ^ (i18 << 5);
                    }
                }
            } catch (Exception unused2) {
                j = j2;
            }
            if (i != ((int[]) objArr[1])[0]) {
                int i19 = e + 15;
                d = i19 % 128;
                if (i19 % 2 == 0) {
                    return objArr;
                }
                throw null;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 1915;
                    int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    char packedPositionType = (char) (51163 - ExpandableListView.getPackedPositionType(j));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    g(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, iIndexOf, packedPositionType, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j3 = -1317771470;
                long j4 = 220;
                long j5 = -1;
                long j10 = i;
                long j11 = j10 ^ j5;
                long j12 = (((long) 221) * j3) + (((long) (-219)) * jLongValue) + (((((j3 ^ j5) | (jLongValue ^ j5)) ^ j5) | (((j11 | j3) | jLongValue) ^ j5)) * j4) + (((long) (-440)) * (j3 | ((j11 | jLongValue) ^ j5))) + (j4 * (j3 | jLongValue | j10)) + ((long) 1666970293);
                int iMyUid = Process.myUid();
                int i20 = ((int) (j12 >> 32)) & (((~(886953979 | iMyUid)) * 420) + 1113858702 + (((~((~iMyUid) | 886953979)) | 550262187) * 420));
                int i21 = ~i;
                int i22 = 2011242241 | i21;
                if ((i20 | (((int) j12) & (1117808452 + (i22 * 495) + (((~i22) | 845155072) * 495)))) == 1) {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                    int i23 = i2 + 922653764 + (((~(i21 | 132999735)) | (-671088256)) * (-160)) + ((132999735 | (~((-594713710) | i21))) * 160) + 16;
                    int i24 = (i23 << 13) ^ i23;
                    int i25 = i24 ^ (i24 >>> 17);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                    int i26 = (~((-74336873) | iElapsedRealtime)) | 73402408;
                    int i27 = ~((~iElapsedRealtime) | 654311036);
                    int i28 = i2 + 867106836 + ((i26 | i27) * (-470)) + (((~(iElapsedRealtime | (-934465))) | i27) * 470);
                    int i29 = (i28 << 13) ^ i28;
                    int i30 = i29 ^ (i29 >>> 17);
                    ((int[]) objArr2[3])[0] = i30 ^ (i30 << 5);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    int i31 = e + 111;
                    d = i31 % 128;
                    if (i31 % 2 == 0) {
                        return objArr2;
                    }
                    throw null;
                }
                try {
                    try {
                        Object[] objArr7 = new Object[1];
                        f(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 15, true, "\u0002\u0001ￌ\t\u0002\u000b\u000f\u0002\bￌ\u0010\u0016\u0010ￌ\u000f\u0002\u0000\ufffe\u000f\u0011￼\u0011\u000b\u0002\u000f\u000f\u0012\u0000ￌ\u0004\u000b\u0006\u0000\ufffe\u000f\u0011ￌ\u0004\u0012\uffff", (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) + 39, KeyEvent.getDeadChar(0, 0) + 161, objArr7);
                        File file3 = new File(((String) objArr7[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line = bufferedReader3.readLine();
                                Object[] objArr8 = new Object[1];
                                f(View.resolveSizeAndState(0, 0, 0) + 3, false, "\uffff\u0000\u0001", 4 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 172 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr8);
                                if (line.equals(((String) objArr8[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                } else {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    str = line;
                                }
                                Object[] objArr9 = new Object[1];
                                f((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 20, false, "\u0003\u0010\f\u0003\nￍ\u0004\u0012\u0010\uffff\u0001\u0003�\u0003\f\uffff\u0000\n\u0003\u0002ￍ\u000e\u0010\r\u0001ￍ\u0011\u0017\u0011ￍ\t", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 32, (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 159, objArr9);
                                file2 = new File(((String) objArr9[0]).intern());
                                if (file2.canRead()) {
                                    fileReader2 = new FileReader(file2);
                                    bufferedReader2 = new BufferedReader(fileReader2);
                                    try {
                                        String line2 = bufferedReader2.readLine();
                                        Object[] objArr10 = new Object[1];
                                        f(1 - (ViewConfiguration.getEdgeSlop() >> 16), true, "\u0000", -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), Color.blue(0) + 111, objArr10);
                                        zEquals = line2.equals(((String) objArr10[0]).intern());
                                        fileReader2.close();
                                        bufferedReader2.close();
                                    } catch (Throwable th2) {
                                        fileReader2.close();
                                        bufferedReader2.close();
                                        throw th2;
                                    }
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    try {
                                        Object[] objArr11 = new Object[1];
                                        f(32 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), true, "\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\u0013\u0000\u0003\u0002ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\f\r�\u0005", (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 35, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 161, objArr11);
                                        file = new File(((String) objArr11[0]).intern());
                                        if (file.canRead()) {
                                            fileReader = new FileReader(file);
                                            bufferedReader = new BufferedReader(fileReader);
                                            try {
                                                String line3 = bufferedReader.readLine();
                                                Object[] objArr12 = new Object[1];
                                                f((Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)), true, "\u0000", 1 - Color.red(0), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 112, objArr12);
                                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                                fileReader.close();
                                                bufferedReader.close();
                                            } catch (Throwable th3) {
                                                fileReader.close();
                                                bufferedReader.close();
                                                throw th3;
                                            }
                                        } else {
                                            e = (d + 81) % 128;
                                            zEquals2 = false;
                                        }
                                    } catch (Exception unused3) {
                                    }
                                    if (zEquals2 && str != null) {
                                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                                        int i32 = i2 + (-69539328) + (((~((-27249698) | i)) | 2081824 | (~(700463747 | i))) * (-754)) + (((~(i | (-2081825))) | (~(702545571 | i21))) * (-754)) + (((-27249698) | i21) * 754) + 16;
                                        int i33 = i32 ^ (i32 << 13);
                                        int i34 = i33 ^ (i33 >>> 17);
                                        return objArr13;
                                    }
                                }
                                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[1]};
                                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                int i35 = i2 + ((~((~iFreeMemory) | (-151274565))) * 130) + 614855676 + (((~(iFreeMemory | (-151274565))) | 576434192) * 130);
                                int i36 = i35 ^ (i35 << 13);
                                int i37 = i36 ^ (i36 >>> 17);
                                ((int[]) objArr14[3])[0] = i37 ^ (i37 << 5);
                                return objArr14;
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        }
                        d = (e + 77) % 128;
                    } catch (Exception unused4) {
                    }
                    Object[] objArr15 = new Object[1];
                    f((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 20, false, "\u0003\u0010\f\u0003\nￍ\u0004\u0012\u0010\uffff\u0001\u0003�\u0003\f\uffff\u0000\n\u0003\u0002ￍ\u000e\u0010\r\u0001ￍ\u0011\u0017\u0011ￍ\t", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 32, (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 159, objArr15);
                    file2 = new File(((String) objArr15[0]).intern());
                    if (file2.canRead()) {
                        zEquals = false;
                    } else {
                        fileReader2 = new FileReader(file2);
                        bufferedReader2 = new BufferedReader(fileReader2);
                        String line4 = bufferedReader2.readLine();
                        Object[] objArr16 = new Object[1];
                        f(1 - (ViewConfiguration.getEdgeSlop() >> 16), true, "\u0000", -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), Color.blue(0) + 111, objArr16);
                        zEquals = line4.equals(((String) objArr16[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    }
                } catch (Exception unused5) {
                }
                str = null;
                if (zEquals) {
                    Object[] objArr17 = new Object[1];
                    f(32 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), true, "\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\u0013\u0000\u0003\u0002ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\f\r�\u0005", (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 35, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 161, objArr17);
                    file = new File(((String) objArr17[0]).intern());
                    if (file.canRead()) {
                        e = (d + 81) % 128;
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr18 = new Object[1];
                        f((Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)), true, "\u0000", 1 - Color.red(0), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 112, objArr18);
                        zEquals2 = line5.equals(((String) objArr18[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    }
                    if (zEquals2) {
                        Object[] objArr19 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i34 ^ (i34 << 5)}};
                        int i38 = i2 + (-69539328) + (((~((-27249698) | i)) | 2081824 | (~(700463747 | i))) * (-754)) + (((~(i | (-2081825))) | (~(702545571 | i21))) * (-754)) + (((-27249698) | i21) * 754) + 16;
                        int i39 = i38 ^ (i38 << 13);
                        int i310 = i39 ^ (i39 >>> 17);
                        return objArr19;
                    }
                }
                Object[] objArr110 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                int i311 = i2 + ((~((~iFreeMemory2) | (-151274565))) * 130) + 614855676 + (((~(iFreeMemory2 | (-151274565))) | 576434192) * 130);
                int i312 = i311 ^ (i311 << 13);
                int i313 = i312 ^ (i312 >>> 17);
                ((int[]) objArr110[3])[0] = i313 ^ (i313 << 5);
                return objArr110;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }
    }

    static final class e extends Lambda implements Function1<c, Boolean> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            c cVar = (c) obj;
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            return Boolean.valueOf(cVar.e());
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, int r8) {
        /*
            int r8 = r8 * 3
            int r0 = r8 + 1
            int r7 = 122 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.$$a
            int r6 = r6 * 4
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r7 = r6
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r1
            int r7 = r7 + 1
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        g = 1;
        a = -1699306706;
        e = 1280141433;
        b = -1429651075;
        c = new byte[]{-60, 36, -60, -48, 101, -122, -47, 109, -119, SeosApduFactory.INS_PUT_DATA, -46, 45, -36, -46, -46, SeosApduFactory.INS_GET_DATA, 40, 18, -123, 53, -106, 76, -102, -101, 72, -104, 74, -65, -67, -99, 70, -96, -73, 67, -99, 70, 0, -41, 91, 73, 66, -23, -114, 8, -104, -106, 74, 64, -17, 67, 79, -40, 11, -22, 118, -24, 74, -54, 108, -50, 19, 60, -49, -50, -55, 122, -14, 25, 96, -38, 7, 33, -10, 23, -55, 5, 0, -120, -49, -50, -55, 122, -14, 25, 96, SeosApduFactory.INS_PUT_DATA, 127, 20, 117, 27, -89, -94, -38, 29, 28, 27, 72, 16, -85, 66, 105, 77, 113, 14, 29, 28, 27, 72, 16, -85, 66, 104, SeosApduFactory.INS_SELECT_ADF, 63, 24, 126, 28, 60, -57, 33, -38, 35, -52, -59, 126, -38, 41, 33, -38, 35, 44, -27, 110, 63, 62, 61, -46, 42, 45, 58, -59, 61, -56, 58, -45, -41, -59, 61, -51, 55, 57, 46, -21, 52, -59, -81, -104, 80, -99, -81, -90, -118, -104, 80, -128, -86, -84, -93, 76, -109, -97, 108, -44, 80, -85, -125, 80, -103, -82, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -28, -107, -108, -97, -88, -128, -81, -100, -13, -80, -9, -55, -111, -63, -125, -107, -28, 47, -102, -55, -122, 119, -70, 123, 113, -103, 73, SeosApduFactory.INS_AUTHENTICATE, -99, -18, -67, 94, 114, -35, 53, -103, -122, 78, -103, 112, -125, -118, 69, 116, 117, 114, -127, 73, -126, 55, 59, 115, 41, 52, -45, 89, 73, 43, 72, 76, 59, 77, 69, 52, 61, 20, 37, -116, 52, 61, 52, 5, -123, 53, 35, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 77, 36, 72, 68, -11, 125, 67, 37, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 46, -44, -104, -114, 46, -126, -39, -79, -4, -40, -44, 93, SeosApduFactory.INS_CORE_ADMINISTRATION, -127, -128, 40, -127, -38, -117, -20, -59, -42, -43, -44, -119, -47, -124, -89, -127, -84, -88, -79, 83, -85, -80, -93, -112, -72, -65, -87, 115, -104, 104, -80, -93, -80, -21, 107, -69, -71, SeosApduFactory.INS_SELECT_ADF, 83, -128, -84, -96, -5, 99, 89, -117, SeosApduFactory.INS_SELECT_ADF, -94, 36, -66, -67, 40, -72, 46, -103, -101, -69, -46, -16, -33, -124, -43, -46, -93, SeosApduFactory.INS_RESPONSE, -103, -10, -90, -43, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44};
        j = 1751206051597490917L;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r34, int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 1766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.e(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void i(byte b2, int i, int i2, short s, int i3, Object[] objArr) throws Throwable {
        int i4;
        int i5;
        long j2;
        long j3;
        int i10;
        int i11;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i12 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(e)};
            int i13 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (Process.myTid() >> 22) + 19, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), -1683136635, false, $$c(b3, (byte) (b3 | 22), b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 73) % 128;
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (i4 != 0) {
                int i14 = $10 + 5;
                $11 = i14 % 128;
                if (i14 % 2 == 0) {
                    throw null;
                }
                byte[] bArr = c;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i15 = 0;
                    j2 = 0;
                    while (i15 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b4 = (byte) i13;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1348 - View.MeasureSpec.getMode(i13), ExpandableListView.getPackedPositionChild(0L) + 20, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i13, i13) + 40575), 174696306, false, $$c(b4, (byte) (b4 | SeosApduFactory.INS_CORE_ADMINISTRATION), b4), new Class[]{cls});
                        }
                        bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        i12 = i12;
                        i13 = i13;
                    }
                    bArr = bArr2;
                } else {
                    j2 = 0;
                }
                i5 = i12;
                int i16 = i13;
                j3 = -4629929882874451924L;
                if (bArr != null) {
                    byte[] bArr3 = c;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(a);
                    objArr4[i16] = Integer.valueOf(i2);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        byte b5 = (byte) i16;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - KeyEvent.normalizeMetaState(i16), 19 - View.MeasureSpec.getSize(i16), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), -1683136635, false, $$c(b5, (byte) (b5 | 22), b5), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) f[i2 + ((int) (((long) a) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                j2 = 0;
                j3 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) a) ^ j3)) + i4;
                int i17 = b;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i17);
                objArr5[i5] = Integer.valueOf(i);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)) + 2157, 21 - (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)), (char) (9700 - View.combineMeasuredStates(0, 0)), 936435359, false, $$c(b10, (byte) (b10 | 24), b10), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = c;
                if (bArr4 != null) {
                    $11 = ($10 + 125) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    int i18 = 0;
                    while (i18 < length2) {
                        bArr5[i18] = (byte) (((long) bArr4[i18]) ^ j3);
                        i18++;
                        $10 = ($11 + 21) % 128;
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i10 = i5;
                    i11 = i10;
                } else {
                    i10 = i5;
                    i11 = 0;
                }
                while (true) {
                    lVar.e = i10;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i11 != 0) {
                        byte[] bArr6 = c;
                        int i19 = lVar.c;
                        lVar.c = i19 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i19]) ^ j3)) + s)) ^ b2));
                    } else {
                        short[] sArr = f;
                        int i20 = lVar.c;
                        lVar.c = i20 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i20]) ^ j3)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i10 = lVar.e + 1;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{102, -78, -63, -96};
        $$b = 242;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0191  */
    /* JADX WARN: Code duplicated, block: B:43:0x0192  */
    private static void k(String str, int i, Object[] objArr) throws Throwable {
        Throwable cause;
        int i2;
        $11 = ($10 + 7) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        j jVar = new j();
        jVar.c = i;
        int length = charArray.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i3 = jVar.d;
            if (i3 >= charArray.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(charArray[i3]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    i2 = -1500649909;
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1237 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 699471353, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (j ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 977, TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 8784), 15327058, false, $$c(b4, (byte) (b4 | 57), b4), new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[length];
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= charArray.length) {
                objArr[0] = new String(cArr);
                return;
            }
            int i5 = $11 + 121;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                cArr[i4] = (char) jArr[i4];
                Object[] objArr4 = {jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), Color.green(0) + 19, (char) (8784 - (ViewConfiguration.getScrollBarSize() >> 8)), 15327058, false, $$c(b5, (byte) (b5 | 57), b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i10 = 5 / 0;
            } else {
                cArr[i4] = (char) jArr[i4];
                Object[] objArr5 = {jVar, jVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(((byte) KeyEvent.getModifierMetaStateMask()) + 977, (Process.myTid() >> 22) + 19, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 8783), 15327058, false, $$c(b10, (byte) (b10 | 57), b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        }
    }

    public final void a(@NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.d.a aVar, @NotNull b bVar) throws Throwable {
        int i = h + 25;
        g = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
            List<com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> listD = bVar.d(aVar);
            Intrinsics.checkNotNullExpressionValue(listD, ResidentOffersDataFactory.EMPTY_STRING);
            c(listD);
            int i2 = 91 / 0;
        } else {
            Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
            List<com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> listD2 = bVar.d(aVar);
            Intrinsics.checkNotNullExpressionValue(listD2, ResidentOffersDataFactory.EMPTY_STRING);
            c(listD2);
        }
        int i3 = h + 115;
        g = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void b(@NotNull byte[] bArr, @NotNull b bVar) throws Throwable {
        g = (h + 67) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        List<com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> listE = bVar.e(bArr);
        Intrinsics.checkNotNullExpressionValue(listE, ResidentOffersDataFactory.EMPTY_STRING);
        c(listE);
        h = (g + 1) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r3 == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.h = (com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.g + 81) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r3 == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c() {
        /*
            r3 = this;
            java.util.List<com.assaabloy.mobilekeys.api.ble.b.a.d.d.d$c> r3 = r3.d
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.d$c r3 = (com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.c) r3
            r0 = 0
            if (r3 == 0) goto L33
            int r1 = r3.d()
            if (r1 != 0) goto L33
            int r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.h
            int r1 = r1 + 95
            int r2 = r1 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.g = r2
            int r1 = r1 % 2
            boolean r3 = r3.a()
            if (r1 != 0) goto L27
            r1 = 16
            int r1 = r1 / r0
            if (r3 != 0) goto L33
            goto L29
        L27:
            if (r3 != 0) goto L33
        L29:
            int r3 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.g
            int r3 = r3 + 81
            int r3 = r3 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.h = r3
            r3 = 1
            return r3
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.d.c():boolean");
    }

    public final boolean d() {
        List<c> list = this.d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i = h + 91;
                g = i % 128;
                if (i % 2 == 0) {
                    ((c) it.next()).e();
                    throw null;
                }
                if (!((c) it.next()).e()) {
                    int i2 = g + 23;
                    h = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 95 / 0;
                    }
                    return false;
                }
            }
        }
        int i4 = h + 19;
        g = i4 % 128;
        if (i4 % 2 != 0) {
            return true;
        }
        throw null;
    }

    private final void c(List<? extends com.assaabloy.mobilekeys.api.ble.b.a.d.d.e> list) {
        CollectionsKt.removeAll(this.d, e.e);
        this.d.add(new c(list));
        g = (h + 83) % 128;
    }

    @NotNull
    public final com.assaabloy.mobilekeys.api.ble.b.a.d.d.e b() {
        int i = g + 103;
        h = i % 128;
        if (i % 2 == 0) {
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.e eVar = (com.assaabloy.mobilekeys.api.ble.b.a.d.d.e) a(a.b);
            h = (g + 81) % 128;
            return eVar;
        }
        throw null;
    }

    public final void a() {
        h = (g + 59) % 128;
        this.d.clear();
        int i = h + 73;
        g = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final <T> T a(Function1<? super c, ? extends T> function1) throws Throwable {
        Object next;
        h = (g + 51) % 128;
        Iterator<T> it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((c) next).e()) {
                int i = (g + 79) % 128;
                h = i;
                g = (i + 41) % 128;
                break;
            }
        }
        if (next != null) {
            h = (g + 11) % 128;
            T t = (T) function1.invoke(next);
            if (t != null) {
                return t;
            }
        }
        Object[] objArr = new Object[1];
        i((byte) View.getDefaultSize(0, 0), 427546365 - View.MeasureSpec.makeMeasureSpec(0, 0), 688141567 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) (KeyEvent.getDeadChar(0, 0) + 8), (-64) - View.MeasureSpec.getSize(0), objArr);
        throw new IllegalStateException(((String) objArr[0]).intern());
    }
}
