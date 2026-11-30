package com.assaabloy.mobilekeys.api.internal.m;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.Commands;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Metadata;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import com.e.b.l;
import com.e.b.m;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static int c;
    private static int d;
    private static byte[] e;
    private static int f;
    private static short[] g;
    private static int j;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.l.e.a a;

    static final class c extends Lambda implements Function1<Session, List<? extends MobileKey>> {
        private /* synthetic */ boolean a;

        /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.m.a$c$a, reason: collision with other inner class name */
        public /* synthetic */ class C0102a extends FunctionReferenceImpl implements Function1<Oid, List<? extends KeyNumber>> {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10;
            private static int $11;
            private static int a;
            private static int b;
            private static int c;
            private static long d;

            /* JADX WARN: Code duplicated, block: B:10:0x0024  */
            /* JADX WARN: Code duplicated, block: B:8:0x001e  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            private static java.lang.String $$e(byte r5, byte r6, short r7) {
                /*
                    int r6 = r6 + 4
                    int r7 = 122 - r7
                    int r5 = r5 * 2
                    int r0 = r5 + 1
                    byte[] r1 = com.assaabloy.mobilekeys.api.internal.m.a.c.C0102a.$$c
                    byte[] r0 = new byte[r0]
                    r2 = 0
                    if (r1 != 0) goto L13
                    r4 = r5
                    r7 = r6
                    r3 = r2
                    goto L28
                L13:
                    r3 = r7
                    r7 = r6
                    r6 = r3
                    r3 = r2
                L17:
                    byte r4 = (byte) r6
                    r0[r3] = r4
                    int r7 = r7 + 1
                    if (r3 != r5) goto L24
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r0, r2)
                    return r5
                L24:
                    int r3 = r3 + 1
                    r4 = r1[r7]
                L28:
                    int r4 = -r4
                    int r6 = r6 + r4
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.m.a.c.C0102a.$$e(byte, byte, short):java.lang.String");
            }

            static {
                init$1();
                $10 = 0;
                $11 = 1;
                init$0();
                c = 0;
                a = 1;
                b = -2108220191;
                d = -1967867705934775207L;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            C0102a(Object obj) throws Throwable {
                Object[] objArr = new Object[1];
                f(15 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, "ￜ\u0001\r\u0002\ufff0\f\u000b\ufffe\ufffb\u0006\u000e\uffe7\u0012\ufffe\u0004\ufffe\r\ufffa￼\u0002\uffff\u0002\r\u000b\ufffe", ExpandableListView.getPackedPositionGroup(0L) + 25, (ViewConfiguration.getPressedStateDuration() >> 16) + 176, objArr);
                String strIntern = ((String) objArr[0]).intern();
                Object[] objArr2 = new Object[1];
                g("௧瓘\uf597癑\uf73d瀔\uf0c8熾\uf276獆ﰱ糾ﶴ纙｡砶\uf8ee禹流等\ue431擪\ue5db暟\ue771恭\ue13a懄\ue2bf捬\uec1d洂\ueddf溮\uef6f桞\ue90a槵\ueaa5殂퐋唦헣囘힓倾턣刐틟厈\udc6d崼\ude57廍\udfb5塦\ud955娌\udaf8寨쒿䕈옶䚸쟥䂱셄䈾싾䏘쳅䵮츰伜쿊䣸쥌䩘쬑䯧듧", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 32561, objArr2);
                super(1, obj, d.class, strIntern, ((String) objArr2[0]).intern(), 0);
            }

            public static Object[] b(int i, int i2) throws Throwable {
                Object[] objArr;
                Object[] objArr2;
                CharSequence charSequence;
                String str;
                boolean zEquals;
                boolean zEquals2;
                c = (a + 11) % 128;
                try {
                    Object[] objArr3 = new Object[1];
                    g("\u0be5錰㩖솄棒\uf7f2鼱♂춑咹\uf3d9鬆≖쥡傻ￎ蜈⹖땦", ExpandableListView.getPackedPositionType(0L) + 39119, objArr3);
                    String strIntern = ((String) objArr3[0]).intern();
                    Object[] objArr4 = new Object[1];
                    f(2 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, "\ufffa\u0010\u000b\ufffe\u0000\u0000\u000e\ufffb\ufffe\uffdd\u000b\b\uffdf\u0000\u0007\u0002\r\u0002", (ViewConfiguration.getTouchSlop() >> 8) + 18, 176 - (Process.myTid() >> 22), objArr4);
                    String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                    int i3 = 0;
                    while (true) {
                        if (i3 >= 2) {
                            objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                            int i4 = i2 + 17750668 + (((~i) | 67111077) * 1324) + (((~(106576367 | i)) | (~(621137077 | i))) * (-1324)) + 2049210044;
                            int i5 = (i4 << 13) ^ i4;
                            int i10 = i5 ^ (i5 >>> 17);
                            break;
                        }
                        c = (a + 31) % 128;
                        String str2 = strArr[i3];
                        Object[] objArr5 = new Object[1];
                        g("௭᩹⣞㼯䶏叢扊炟蜻閌뮬쩡\ud8ad\uef31ﶃϾ", ExpandableListView.getPackedPositionChild(0L) + 4508, objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                            int i11 = ~i;
                            int i12 = i2 + (-969618524) + (((~(i11 | 635091354)) | (~((-92622091) | i11)) | 345088) * 464) + (((-92277003) | i) * (-464)) + (((~(i | 635091354)) | 345088) * 464) + 16;
                            int i13 = (i12 << 13) ^ i12;
                            int i14 = i13 ^ (i13 >>> 17);
                            break;
                        }
                        i3++;
                    }
                } catch (Exception unused) {
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                    int iActiveCount = Thread.activeCount();
                    int i15 = i2 + (-1303560556) + (((~(524273020 | iActiveCount)) | 203440424) * (-756)) + (((~iActiveCount) | 524273020) * 756) + 16;
                    int i16 = (i15 << 13) ^ i15;
                    int i17 = i16 ^ (i16 >>> 17);
                    ((int[]) objArr[3])[0] = i17 ^ (i17 << 5);
                }
                if (i != ((int[]) objArr[1])[0]) {
                    return objArr;
                }
                try {
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                    if (objE == null) {
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1916;
                        int i18 = 19 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 51163);
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        Object[] objArr6 = new Object[1];
                        h(b2, b3, b3, objArr6);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, i18, threadPriority, -895790441, false, (String) objArr6[0], new Class[0]);
                    }
                    long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                    long j = -1123814797;
                    long j2 = -1;
                    long j3 = j ^ j2;
                    long j4 = i;
                    long j5 = j4 ^ j2;
                    long j10 = (((long) 55) * j) + (((long) (-107)) * jLongValue) + (((long) (-108)) * (((j3 | jLongValue) ^ j2) | ((j5 | jLongValue) ^ j2)));
                    long j11 = 54;
                    long j12 = ((jLongValue ^ j2) | j) ^ j2;
                    long j13 = j10 + ((((j3 | j4) ^ j2) | j12 | ((j5 | j) ^ j2)) * j11) + (j11 * (j12 | j4)) + ((long) 1473013620);
                    int i19 = (-1838168746) + (((~(519643559 | i)) | (-2130409464) | (~(1956869970 | i))) * (-754));
                    int i20 = ~(2130409463 | i);
                    int i21 = ~i;
                    int i22 = ((int) (j13 >> 32)) & (i19 + ((i20 | (~((-173539494) | i21))) * (-754)) + ((519643559 | i21) * 754));
                    int iNextInt = new Random().nextInt();
                    if ((i22 | (((int) j13) & (((1771465493 + (((~(587811095 | iNextInt)) | (-866733464)) * 576)) + (((~((~iNextInt) | (-278922369))) | 17318149) * 576)) - 1022268928))) == 1) {
                        objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                        int i23 = i2 + (-1269060860) + (((~((-277441051) | i)) | 276826122) * 336) + (((~(i | 450272394)) | (-450887323)) * (-168)) + (((-277441051) | (~(450272394 | i21))) * 168) + 16;
                        int i24 = (i23 << 13) ^ i23;
                        int i25 = i24 ^ (i24 >>> 17);
                    } else {
                        objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i26 = 928474000 | i21;
                        int i27 = i2 + (-1625539421) + (i26 * 495) + (((~i26) | 872424208) * 495);
                        int i28 = (i27 << 13) ^ i27;
                        int i29 = i28 ^ (i28 >>> 17);
                    }
                    if (i != ((int[]) objArr2[1])[0]) {
                        a = (c + 49) % 128;
                        return objArr2;
                    }
                    try {
                        charSequence = ResidentOffersDataFactory.EMPTY_STRING;
                        try {
                            Object[] objArr7 = new Object[1];
                            f(TextUtils.lastIndexOf(charSequence, '0') + 13, true, "ￌ\t\u0002\u000b\u000f\u0002\bￌ\u0010\u0016\u0010ￌ\u000f\u0002\u0000\ufffe\u000f\u0011￼\u0011\u000b\u0002\u000f\u000f\u0012\u0000ￌ\u0004\u000b\u0006\u0000\ufffe\u000f\u0011ￌ\u0004\u0012\uffff\u0002\u0001", View.combineMeasuredStates(0, 0) + 40, 172 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr7);
                            File file = new File(((String) objArr7[0]).intern());
                            if (file.canRead()) {
                                FileReader fileReader = new FileReader(file);
                                BufferedReader bufferedReader = new BufferedReader(fileReader);
                                try {
                                    String line = bufferedReader.readLine();
                                    Object[] objArr8 = new Object[1];
                                    f((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2, true, "\u0000\uffff\u0001", View.MeasureSpec.getSize(0) + 3, 184 - Color.red(0), objArr8);
                                    if (line.equals(((String) objArr8[0]).intern())) {
                                        fileReader.close();
                                        bufferedReader.close();
                                        str = null;
                                    } else {
                                        c = (a + 71) % 128;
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
                        } catch (Exception unused2) {
                        }
                    } catch (Exception unused3) {
                        charSequence = ResidentOffersDataFactory.EMPTY_STRING;
                    }
                    try {
                        Object[] objArr9 = new Object[1];
                        f(15 - Color.green(0), false, "ￍ\u0004\u0012\u0010\uffff\u0001\u0003�\u0003\f\uffff\u0000\n\u0003\u0002ￍ\u000e\u0010\r\u0001ￍ\u0011\u0017\u0011ￍ\t\u0003\u0010\f\u0003\n", KeyEvent.getDeadChar(0, 0) + 31, 171 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr9);
                        File file2 = new File(((String) objArr9[0]).intern());
                        if (file2.canRead()) {
                            FileReader fileReader2 = new FileReader(file2);
                            BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                            try {
                                String line2 = bufferedReader2.readLine();
                                Object[] objArr10 = new Object[1];
                                f((SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), false, "\u0000", -ImageFormat.getBitsPerPixel(0), 123 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr10);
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
                        zEquals = false;
                    }
                    if (zEquals) {
                        try {
                            Object[] objArr11 = new Object[1];
                            f((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1, true, "\u0011ￍ\f\r�\u0005\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\u0013\u0000\u0003\u0002ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017", 37 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 172 - (ViewConfiguration.getZoomControlsTimeout() > r2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r2 ? 0 : -1)), objArr11);
                            File file3 = new File(((String) objArr11[0]).intern());
                            if (file3.canRead()) {
                                FileReader fileReader3 = new FileReader(file3);
                                BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                                try {
                                    String line3 = bufferedReader3.readLine();
                                    Object[] objArr12 = new Object[1];
                                    f(TextUtils.getCapsMode(charSequence, 0, 0) + 1, false, "\u0000", 1 - KeyEvent.getDeadChar(0, 0), 123 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr12);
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
                            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                            int i30 = (-51276740) + (((~((-87072361) | iFreeMemory)) | 17864256 | (~(640641084 | iFreeMemory))) * (-754));
                            int i31 = ~((-17864257) | iFreeMemory);
                            int i32 = ~iFreeMemory;
                            int i33 = i2 + i30 + ((i31 | (~(658505340 | i32))) * (-754)) + ((i32 | (-87072361)) * 754) + 16;
                            int i34 = i33 ^ (i33 << 13);
                            int i35 = i34 ^ (i34 >>> 17);
                            ((int[]) objArr13[3])[0] = i35 ^ (i35 << 5);
                            return objArr13;
                        }
                    }
                    Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i36 = i2 + (((~((-827061976) | i)) | 21753874) * (-566)) + 155504240 + ((~(i | (-805308102))) * 566);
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

            @NotNull
            private List<KeyNumber> d(@NotNull Oid oid) {
                c = (a + 37) % 128;
                Intrinsics.checkNotNullParameter(oid, ResidentOffersDataFactory.EMPTY_STRING);
                d dVar = (d) ((CallableReference) this).receiver;
                Intrinsics.checkNotNullParameter(oid, ResidentOffersDataFactory.EMPTY_STRING);
                List<KeyNumber> listE = dVar.c.e(oid);
                int i = c + 39;
                a = i % 128;
                if (i % 2 == 0) {
                    int i2 = 23 / 0;
                }
                return listE;
            }

            /* JADX WARN: Code duplicated, block: B:37:0x0160  */
            /* JADX WARN: Code duplicated, block: B:38:0x0161  */
            private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
                Throwable cause;
                int i4;
                char[] charArray = str != null ? str.toCharArray() : str;
                m mVar = new m();
                char[] cArr = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i5 = mVar.d;
                    if (i5 >= i2) {
                        break;
                    }
                    char c2 = charArray[i5];
                    mVar.e = c2;
                    char c3 = (char) (i3 + c2);
                    cArr[i5] = c3;
                    try {
                        Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(b)};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                        if (objE == null) {
                            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1274;
                            int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                            char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                            byte b2 = (byte) 0;
                            i4 = 224540892;
                            byte b3 = (byte) (b2 - 1);
                            String str$$e = $$e(b2, b3, (byte) (b3 & 20));
                            Class cls = Integer.TYPE;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, iLastIndexOf, bitsPerPixel, 852698796, false, str$$e, new Class[]{cls, cls});
                        } else {
                            i4 = 224540892;
                        }
                        cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        Object[] objArr3 = {mVar, mVar};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1160 - ImageFormat.getBitsPerPixel(0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 19, (char) (4786 - View.MeasureSpec.getMode(0)), -1425669691, false, $$e(b4, b5, (byte) (b5 & 18)), new Class[]{Object.class, Object.class});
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
                if (i > 0) {
                    mVar.c = i;
                    char[] cArr2 = new char[i2];
                    System.arraycopy(cArr, 0, cArr2, 0, i2);
                    int i10 = mVar.c;
                    System.arraycopy(cArr2, 0, cArr, i2 - i10, i10);
                    int i11 = mVar.c;
                    System.arraycopy(cArr2, i11, cArr, 0, i2 - i11);
                    $11 = ($10 + 3) % 128;
                }
                if (z) {
                    int i12 = $11 + 85;
                    $10 = i12 % 128;
                    int i13 = i12 % 2;
                    char[] cArr3 = new char[i2];
                    mVar.d = 0;
                    while (true) {
                        int i14 = mVar.d;
                        if (i14 >= i2) {
                            break;
                        }
                        $10 = ($11 + 75) % 128;
                        cArr3[i14] = cArr[(i2 - i14) - 1];
                        Object[] objArr4 = {mVar, mVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(0, 0, 0) + 16778377, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19, (char) (4786 - View.MeasureSpec.makeMeasureSpec(0, 0)), -1425669691, false, $$e(b10, b11, (byte) (b11 & 18)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    }
                    cArr = cArr3;
                }
                objArr[0] = new String(cArr);
            }

            /* JADX WARN: Code duplicated, block: B:45:0x021a  */
            /* JADX WARN: Code duplicated, block: B:46:0x021b  */
            private static void g(String str, int i, Object[] objArr) throws Throwable {
                char[] charArray;
                Throwable cause;
                int i2;
                long j;
                if (str != null) {
                    $10 = ($11 + 23) % 128;
                    charArray = str.toCharArray();
                    $10 = ($11 + 11) % 128;
                } else {
                    charArray = str;
                }
                char[] cArr = charArray;
                j jVar = new j();
                jVar.c = i;
                int length = cArr.length;
                long[] jArr = new long[length];
                int i3 = 0;
                jVar.d = 0;
                while (true) {
                    int i4 = jVar.d;
                    if (i4 >= cArr.length) {
                        break;
                    }
                    int i5 = $11 + 23;
                    $10 = i5 % 128;
                    int i10 = i5 % 2;
                    Class cls = Integer.TYPE;
                    if (i10 != 0) {
                        char c2 = cArr[i4];
                        try {
                            Object[] objArr2 = new Object[3];
                            objArr2[2] = jVar;
                            objArr2[1] = jVar;
                            objArr2[i3] = Integer.valueOf(c2);
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                            if (objE == null) {
                                i2 = -1500649909;
                                byte b2 = (byte) i3;
                                j = -7096014240360990763L;
                                byte b3 = (byte) (b2 - 1);
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(1235 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i3), (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), 699471353, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{cls, Object.class, Object.class});
                            } else {
                                i2 = -1500649909;
                                j = -7096014240360990763L;
                            }
                            jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() / (d ^ j);
                            Object[] objArr3 = new Object[2];
                            objArr3[1] = jVar;
                            objArr3[i3] = jVar;
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                            if (objE2 == null) {
                                byte b4 = (byte) i3;
                                byte b5 = (byte) (b4 - 1);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - ((Process.getThreadPriority(i3) + 20) >> 6), 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (8784 - (ViewConfiguration.getFadingEdgeLength() >> 16)), 15327058, false, $$e(b4, b5, (byte) (b5 & 57)), new Class[]{Object.class, Object.class});
                            }
                            ((Method) objE2).invoke(null, objArr3);
                        } catch (Throwable th2) {
                            cause = th2.getCause();
                            if (cause != null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr[i4]), jVar, jVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 1237, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 699471353, false, $$e(b10, b11, (byte) (b11 + 1)), new Class[]{cls, Object.class, Object.class});
                        }
                        jArr[i4] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (d ^ (-7096014240360990763L));
                        Object[] objArr5 = {jVar, jVar};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                        if (objE4 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = (byte) (b12 - 1);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(976 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 19 - (ViewConfiguration.getTouchSlop() >> 8), (char) (View.MeasureSpec.getSize(0) + 8784), 15327058, false, $$e(b12, b13, (byte) (b13 & 57)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                    i3 = 0;
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
                char[] cArr2 = new char[length];
                jVar.d = 0;
                while (true) {
                    int i11 = jVar.d;
                    if (i11 >= cArr.length) {
                        objArr[0] = new String(cArr2);
                        return;
                    }
                    $11 = ($10 + 79) % 128;
                    cArr2[i11] = (char) jArr[i11];
                    Object[] objArr6 = {jVar, jVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE5 == null) {
                        byte b14 = (byte) 0;
                        byte b15 = (byte) (b14 - 1);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(976 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 19 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (8785 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 15327058, false, $$e(b14, b15, (byte) (b15 & 57)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0027  */
            /* JADX WARN: Code duplicated, block: B:8:0x001f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            private static void h(byte r6, int r7, short r8, java.lang.Object[] r9) {
                /*
                    int r6 = r6 * 4
                    int r6 = r6 + 99
                    int r7 = r7 * 3
                    int r0 = r7 + 1
                    int r8 = r8 * 4
                    int r8 = 3 - r8
                    byte[] r1 = com.assaabloy.mobilekeys.api.internal.m.a.c.C0102a.$$a
                    byte[] r0 = new byte[r0]
                    r2 = 0
                    if (r1 != 0) goto L17
                    r3 = r7
                    r6 = r8
                    r4 = r2
                    goto L2e
                L17:
                    r3 = r2
                L18:
                    byte r4 = (byte) r6
                    r0[r3] = r4
                    int r4 = r3 + 1
                    if (r3 != r7) goto L27
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r0, r2)
                    r9[r2] = r6
                    return
                L27:
                    int r8 = r8 + 1
                    r3 = r1[r8]
                    r5 = r8
                    r8 = r6
                    r6 = r5
                L2e:
                    int r8 = r8 + r3
                    r3 = r8
                    r8 = r6
                    r6 = r3
                    r3 = r4
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.m.a.c.C0102a.h(byte, int, short, java.lang.Object[]):void");
            }

            static void init$0() {
                $$a = new byte[]{44, -120, 57, -35};
                $$b = 201;
            }

            static void init$1() {
                $$c = new byte[]{120, 68, 45, -61};
                $$d = 62;
            }

            public final /* synthetic */ Object invoke(Object obj) {
                a = (c + 115) % 128;
                List<KeyNumber> listD = d((Oid) obj);
                int i = c + 113;
                a = i % 128;
                if (i % 2 != 0) {
                    return listD;
                }
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z) {
            super(1);
            this.a = z;
        }

        public final /* synthetic */ Object invoke(Object obj) throws Throwable {
            Session session = (Session) obj;
            Intrinsics.checkNotNullParameter(session, ResidentOffersDataFactory.EMPTY_STRING);
            C0102a c0102a = new C0102a(new d(a.b(a.this)));
            Map mapE = a.e(session, this.a);
            ArrayList arrayList = new ArrayList(mapE.size());
            for (Map.Entry entry : mapE.entrySet()) {
                Oid oid = (Oid) entry.getKey();
                arrayList.add(new MobileKey(oid, (Metadata) entry.getValue(), (List) c0102a.invoke(oid)));
            }
            return arrayList;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, short r8) {
        /*
            int r6 = r6 + 98
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.m.a.$$a
            int r8 = r8 * 2
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r7
            goto L29
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r3 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r3
            r3 = r5
        L29:
            int r7 = -r7
            int r6 = r6 + r7
            int r7 = r0 + 1
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.m.a.$$c(short, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        j = 1;
        b = -1540522593;
        c = 1280141434;
        d = -2103630050;
        e = new byte[]{-97, -57, 41, -57, 118, -111, 60, 55, 32, -112, -40, -39, -5, 118, SeosApduFactory.INS_PUT_DATA, -48, 39, -106, 107, 33, -114, 102, 37, 35, -39, -46, -63, -111, -59, 43, 37, 20, -109, 62, 53, 34, 19, -114, 36, 11, -125, SeosApduFactory.INS_RESPONSE, -58, 60, 55, 36};
    }

    public a(@NotNull com.assaabloy.mobilekeys.api.internal.l.e.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = aVar;
    }

    private static Map<Oid, Metadata> a(Session session, boolean z) throws Throwable {
        j = (f + 97) % 128;
        try {
            CommandResult commandResultExecute = session.execute(Commands.listAdf(true, z));
            Object[] objArr = new Object[1];
            h((byte) (17 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 825209114 - Color.green(0), KeyEvent.normalizeMetaState(0) + 396356173, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (-86) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr);
            com.assaabloy.mobilekeys.api.internal.util.d.e(commandResultExecute, ((String) objArr[0]).intern());
            Object objResponseData = commandResultExecute.responseData();
            Intrinsics.checkNotNullExpressionValue(objResponseData, ResidentOffersDataFactory.EMPTY_STRING);
            Map<Oid, Metadata> map = (Map) objResponseData;
            f = (j + 113) % 128;
            return map;
        } catch (SeosException e2) {
            Object[] objArr2 = new Object[1];
            h((byte) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) - 10), 825209109 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 396356182 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (short) View.resolveSize(0, 0), (Process.myPid() >> 22) - 87, objArr2);
            throw new SecureElementException(((String) objArr2[0]).intern(), e2, MobileKeysApiAdditionalErrorCode.LIST_ADF_FAILED);
        } catch (Exception e3) {
            InternalErrorCode internalErrorCode = InternalErrorCode.UNKNOWN_ERROR;
            Object[] objArr3 = new Object[1];
            h((byte) (19 - KeyEvent.getDeadChar(0, 0)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 825209107, 396356200 - KeyEvent.normalizeMetaState(0), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), Color.green(0) - 87, objArr3);
            throw new ApiException(internalErrorCode, e3, ((String) objArr3[0]).intern(), MobileKeysApiAdditionalErrorCode.LIST_KEYS_FAILED);
        }
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.l.e.a b(a aVar) {
        int i = j + 107;
        int i2 = i % 128;
        f = i2;
        int i3 = i % 2;
        com.assaabloy.mobilekeys.api.internal.l.e.a aVar2 = aVar.a;
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        j = (i2 + 101) % 128;
        return aVar2;
    }

    private final List<MobileKey> c(boolean z) throws SessionException {
        com.assaabloy.mobilekeys.api.internal.l.e.a aVar = this.a;
        SessionParameters sessionParameters = MobileKeys.ADMIN_SESSION_PARAMS;
        Intrinsics.checkNotNullExpressionValue(sessionParameters, ResidentOffersDataFactory.EMPTY_STRING);
        List<MobileKey> list = (List) com.assaabloy.mobilekeys.api.internal.m.c.a(aVar, sessionParameters, new c(z));
        int i = j + 55;
        f = i % 128;
        if (i % 2 == 0) {
            return list;
        }
        throw null;
    }

    public static final /* synthetic */ Map e(Session session, boolean z) throws Throwable {
        f = (j + 97) % 128;
        Map<Oid, Metadata> mapA = a(session, z);
        f = (j + 77) % 128;
        return mapA;
    }

    private static void h(byte b2, int i, int i2, short s, int i3, Object[] objArr) throws Throwable {
        int i4;
        int i5;
        int i10;
        long j2;
        int i11;
        int i12;
        int i13;
        int i14;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i15 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(c)};
            int i16 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            int i17 = 3;
            if (objE == null) {
                int maxKeyCode = 1142 - (KeyEvent.getMaxKeyCode() >> 16);
                int size = View.MeasureSpec.getSize(0) + 19;
                char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                byte b3 = $$a[3];
                objE = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, size, deadChar, -1683136635, false, $$c((byte) 2, b3, b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            int i18 = iIntValue == -1 ? 1 : 0;
            if (i18 != 0) {
                int i19 = ($11 + 111) % 128;
                $10 = i19;
                byte[] bArr = e;
                if (bArr != null) {
                    $11 = (i19 + 117) % 128;
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i20 = 0;
                    while (i20 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i20])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            int threadPriority = 1348 - ((Process.getThreadPriority(i16) + 20) >> 6);
                            int threadPriority2 = ((Process.getThreadPriority(i16) + 20) >> 6) + 19;
                            char windowTouchSlop = (char) (40574 - (ViewConfiguration.getWindowTouchSlop() >> 8));
                            byte b4 = (byte) i17;
                            i14 = i17;
                            byte b5 = $$a[i14];
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, threadPriority2, windowTouchSlop, 174696306, false, $$c(b4, b5, b5), new Class[]{cls});
                        } else {
                            i14 = i17;
                        }
                        bArr2[i20] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i20++;
                        i16 = i16;
                        i15 = i15;
                        i17 = i14;
                    }
                    bArr = bArr2;
                }
                i4 = i15;
                i5 = i16;
                i10 = i17;
                j2 = -4629929882874451924L;
                if (bArr != null) {
                    byte[] bArr3 = e;
                    Object[] objArr4 = new Object[2];
                    objArr4[i4] = Integer.valueOf(b);
                    objArr4[i5] = Integer.valueOf(i2);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 1142;
                        int packedPositionGroup = 19 - ExpandableListView.getPackedPositionGroup(0L);
                        char cMyPid = (char) (Process.myPid() >> 22);
                        byte b10 = $$a[i10];
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, packedPositionGroup, cMyPid, -1683136635, false, $$c((byte) 2, b10, b10), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) c) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) g[i2 + ((int) (((long) b) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) c) ^ (-4629929882874451924L))));
                }
            } else {
                i4 = 1;
                i5 = 0;
                i10 = 3;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) b) ^ j2)) + i18;
                int i21 = d;
                Object[] objArr5 = new Object[4];
                objArr5[i10] = sb;
                objArr5[2] = Integer.valueOf(i21);
                objArr5[i4] = Integer.valueOf(i);
                objArr5[i5] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    int iMyPid = 2158 - (Process.myPid() >> 22);
                    int i22 = i5;
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i22, i22) + 21;
                    char fadingEdgeLength = (char) (9700 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                    byte b11 = $$a[i10];
                    byte b12 = b11;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, iLastIndexOf, fadingEdgeLength, 936435359, false, $$c(b11, b12, b12), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = e;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    loop1: while (true) {
                        int i23 = 0;
                        while (true) {
                            if (i23 >= length2) {
                                break loop1;
                            }
                            int i24 = $10 + 39;
                            $11 = i24 % 128;
                            if (i24 % 2 == 0) {
                                bArr5[i23] = (byte) (((long) bArr4[i23]) & j2);
                            } else {
                                bArr5[i23] = (byte) (((long) bArr4[i23]) ^ j2);
                                i23++;
                            }
                        }
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i11 = i4;
                    i12 = i11;
                } else {
                    i11 = i4;
                    i12 = 0;
                }
                lVar.e = i11;
                $11 = ($10 + 95) % 128;
                while (lVar.e < iIntValue) {
                    if (i12 != 0) {
                        int i25 = $11 + 87;
                        $10 = i25 % 128;
                        if (i25 % 2 != 0) {
                            byte[] bArr6 = e;
                            int i26 = lVar.c;
                            lVar.c = i26;
                            i13 = lVar.a % (((byte) (((byte) (((long) bArr6[i26]) - j2)) % s)) ^ b2);
                        } else {
                            byte[] bArr7 = e;
                            int i27 = lVar.c;
                            lVar.c = i27 - 1;
                            i13 = lVar.a + (((byte) (((byte) (((long) bArr7[i27]) ^ j2)) + s)) ^ b2);
                        }
                        lVar.b = (char) i13;
                    } else {
                        short[] sArr = g;
                        int i28 = lVar.c;
                        lVar.c = i28 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i28]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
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
        $$a = new byte[]{78, 118, -102, 0};
        $$b = 236;
    }

    @NotNull
    public final List<MobileKey> d() throws SessionException {
        int i = f + 85;
        j = i % 128;
        return c(i % 2 != 0);
    }

    @NotNull
    public final List<MobileKey> b() throws SessionException {
        j = (f + 95) % 128;
        List<MobileKey> listC = c(false);
        int i = j + 111;
        f = i % 128;
        if (i % 2 != 0) {
            int i2 = 76 / 0;
        }
        return listC;
    }
}
