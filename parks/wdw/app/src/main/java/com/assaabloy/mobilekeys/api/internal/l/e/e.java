package com.assaabloy.mobilekeys.api.internal.l.e;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.commands.Command;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.o;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class e implements Session {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static char b;
    private static char[] e;
    private static char f;
    private static char g;
    private static int h;
    private static int i;
    private static char j;

    @NotNull
    private final ReaderSession c;

    @NotNull
    private final Session d;

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001f -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, short r7, short r8) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r8 = r8 + 110
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.l.e.e.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L1f
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L1f:
            int r6 = r6 + 1
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r8 = -r8
            int r8 = r8 + r1
            r1 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.e.$$c(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        h = 1;
        e = new char[]{62633, 63108, 61689, 62160, 64547, 65107, 63572, 64428, 58768, 59360, 57805, 58120, 60799, 61268, 60153, 54424, 54998, 53297, 53767, 56383, 56899, 55784, 56247, 50585, 51069, 49453, 49962, 52977, 51419, 51933, 46277, 46640, 45165, 45638, 48550, 49025, 47610, 48081, 17971, 17432, 16897, 16451, 20102, 19626, 19174, 18709, 22313, 21826, 21292, 20886, 24541, 24060, 22545, 26157, 25660, 25273, 24801, 28387, 27878, 27402, 26950, 30581, 30089, 29602, 29056, 31793, 31333, 30827, 1623, 64606, 65146, 63489, 64027, 62656, 63204, 61622, 62290, 60782, 61194, 59659, 60410, 58780, 59314, 43812, 43277, 44909, 44357, 41906, 41362, 42949, 42081, 47638, 47228, 48727, 48275, 45800, 45253, 46373, 35665, 35157, 36782, 36295, 33735, 33244, 34360, 33898, 39502, 39090, 40598, 40148, 37158, 38659, 38250, 60246, 59834, 61431, 1760, 1225, 681, 129, 3702, 3158, 2561, 2469, 6098, 5560, 5011, 4439, 7980, 7425, 6369, 9877, 9361, 8810, 8195, 11779, 11288, 11260, 10670, 14218, 13686, 13138, 12564, 15597, 15055, 14496, 30708, 30152, 29612, 29083, 32638, 32077, 31510, 30975, 26322, 25762, 62626, 63115, 61675, 62147, 64564, 65044, 63555, 64487, 58768, 59386, 57809, 58133, 60782, 61251, 60067, 54487, 54995, 53288, 53825, 56386, 56914, 55738, 56297, 50632, 50983, 49408, 50029, 52900, 62633, 63108, 61689, 62160, 64629, 65038, 63554, 64426, 58758, 59367, 57814, 58133, 60786, 61187, 60084, 54428, 54993, 53297, 53825, 56393, 56846, 55789, 56254, 50666, 50998, 49415, 50027, 52904, 51341, 51940, 46292, 46648, 45175, 45632};
        a = 1421727696287102693L;
        b = (char) 42432;
        f = (char) 48128;
        j = (char) 56706;
        g = (char) 14232;
    }

    public e(@NotNull Session session, @NotNull ReaderSession readerSession) {
        Intrinsics.checkNotNullParameter(session, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(readerSession, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = session;
        this.c = readerSession;
    }

    public static Object[] e(Context context, int i2, int i3) {
        char c;
        int i4 = 0;
        if (context == null) {
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
            int i5 = ~i2;
            int i10 = i3 + (-502652382) + ((502048949 | i5) * (-757)) + ((~((-1267019) | i2)) * 1514) + (((~(i2 | 503315967)) | (~(i5 | (-225664496))) | 224397477) * 757);
            int i11 = i10 ^ (i10 << 13);
            int i12 = i11 ^ (i11 >>> 17);
            return objArr;
        }
        float f2 = 0.0f;
        try {
            Object[] objArr2 = new Object[1];
            k((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 38, (char) KeyEvent.getDeadChar(0, 0), Color.argb(0, 0, 0, 0), objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
            c = 3;
            try {
                Object[] objArr4 = new Object[1];
                k(31 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 45748), 38 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr4);
                try {
                    Object[] objArr5 = {((String) objArr4[0]).intern()};
                    Object[] objArr6 = new Object[1];
                    k(38 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), (-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr6);
                    objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    l("唓憌\ue6eb姿뎊怢⠞鋧聳묹ӫ蹫馑㤄囬ㄌ鉬㱂寄黋垛ꎙ\uddefꔴ罖㯠\ue05f㞤쪃\uec07蒶\uef1b", 31 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr7);
                    try {
                        Object[] objArr8 = {((String) objArr7[0]).intern()};
                        Object[] objArr9 = new Object[1];
                        k(((Process.getThreadPriority(0) + 20) >> 6) + 38, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), 1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr9);
                        objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            Object[] objArr10 = new Object[1];
                            l("嘠邤垛ꎙ\uddefꔴ乫\uf018敡囹玗訢휮ꏄꕪ㘦⊛肢玗訢絽偿䳁굛", (Process.myTid() >> 22) + 23, objArr10);
                            Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                            Object[] objArr11 = new Object[1];
                            l("⧿쵉狨쬎婫\ue73fら\ue8d6⧿쵉抯ᡄ㖪쏰⧿쵉䍡\uf278", ImageFormat.getBitsPerPixel(0) + 18, objArr11);
                            Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                l("嘠邤垛ꎙ\uddefꔴ乫\uf018敡囹玗訢휮ꏄꕪ㘦⊛肢玗訢絽偿䳁굛", (Process.myPid() >> 22) + 23, objArr12);
                                Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                Object[] objArr13 = new Object[1];
                                k(14 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2299), 69 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                    Object[] objArr15 = new Object[1];
                                    k(33 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 24454), 84 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr15);
                                    Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                    Object[] objArr16 = new Object[1];
                                    l("⧿쵉狨쬎婫\ue73fら\ue8d6⧿쵉+룽ﴵ䌹", 15 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr16);
                                    Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    k(30 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (62018 - Color.blue(0)), 116 - KeyEvent.getDeadChar(0, 0), objArr17);
                                    Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                    Object[] objArr18 = new Object[1];
                                    k(10 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (33604 - Color.blue(0)), 146 - Color.red(0), objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i13 = 0;
                                    while (i13 < length) {
                                        Object obj = objArr19[i13];
                                        Object[] objArr20 = new Object[1];
                                        l("̎哶웢↥匨暚", 5 - (PointF.length(f2, f2) > f2 ? 1 : (PointF.length(f2, f2) == f2 ? 0 : -1)), objArr20);
                                        try {
                                            Object[] objArr21 = {((String) objArr20[i4]).intern()};
                                            Object[] objArr22 = new Object[1];
                                            l("\uf7aeꗯﵯС\ud8ad攵ﰴ\ue49bĊ弄唙䲵靌ꋎꚁ權ཋ컠䬂ﱆ렸讯\uf2cf흙過\udc00儔\uf23dत厴磸\ue4d3襶崨ⰲ홿䩂㙞", 37 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4), objArr22);
                                            Class<?> cls5 = Class.forName(((String) objArr22[i4]).intern());
                                            int iIndexOf = 11 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4);
                                            int i14 = i4;
                                            Object[] objArr23 = new Object[1];
                                            l("⧿쵉⇱\ude83鷒匍︥✴昘唲洝꺑", iIndexOf, objArr23);
                                            Object objInvoke3 = cls5.getMethod(((String) objArr23[i14]).intern(), String.class).invoke(null, objArr21);
                                            try {
                                                int edgeSlop = 28 - (ViewConfiguration.getEdgeSlop() >> 16);
                                                char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                                                int i15 = (PointF.length(f2, f2) > f2 ? 1 : (PointF.length(f2, f2) == f2 ? 0 : -1)) + 156;
                                                Object[] objArr24 = new Object[1];
                                                k(edgeSlop, jumpTapTimeout, i15, objArr24);
                                                Class<?> cls6 = Class.forName(((String) objArr24[i14]).intern());
                                                Object[] objArr25 = new Object[1];
                                                l("議㴹链웅त厴컈浻鎌켛䩂㙞", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 11, objArr25);
                                                try {
                                                    Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i14]).intern(), null).invoke(obj, null))};
                                                    Object[] objArr27 = new Object[1];
                                                    l("\uf7aeꗯﵯС\ud8ad攵ﰴ\ue49bĊ弄唙䲵靌ꋎꚁ權ཋ컠䬂ﱆ렸讯\uf2cf흙過\udc00儔\uf23dत厴磸\ue4d3襶崨ⰲ홿䩂㙞", 37 - KeyEvent.getDeadChar(i14, i14), objArr27);
                                                    Class<?> cls7 = Class.forName(((String) objArr27[i14]).intern());
                                                    Object[] objArr28 = new Object[1];
                                                    l("⧿쵉쯥촔鎌켛त厴鸵⣳ཋ컠\uf31d\udbf53࿓쟌엷洝꺑", 19 - Color.red(i14), objArr28);
                                                    Object objInvoke4 = cls7.getMethod(((String) objArr28[i14]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                    for (int i16 = 0; i16 < 2; i16++) {
                                                        Object obj2 = objArr3[i16];
                                                        try {
                                                            Object[] objArr29 = new Object[1];
                                                            k((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 33, (char) KeyEvent.getDeadChar(0, 0), KeyEvent.getDeadChar(0, 0) + 184, objArr29);
                                                            Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                            Object[] objArr30 = new Object[1];
                                                            l("⧿쵉\uee9d鵥冷䜮惼ਇ襶崨百ʌ糓멞떇讱詞ᛸ\u0014藦Ꞟ쫊ൌ䵓", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 23, objArr30);
                                                            if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                Object[] objArr31 = {new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                                                                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                                                int i17 = i3 + ((~((~iFreeMemory) | (-5890393))) * 130) + 1957531376 + (((~(iFreeMemory | (-5890393))) | 50725890) * 130) + 16;
                                                                int i18 = (i17 << 13) ^ i17;
                                                                int i19 = i18 ^ (i18 >>> 17);
                                                                ((int[]) objArr31[3])[0] = i19 ^ (i19 << 5);
                                                                return objArr31;
                                                            }
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    i13++;
                                                    i4 = 0;
                                                    f2 = 0.0f;
                                                } catch (Throwable th3) {
                                                    Throwable cause2 = th3.getCause();
                                                    if (cause2 != null) {
                                                        throw cause2;
                                                    }
                                                    throw th3;
                                                }
                                            } catch (Throwable th4) {
                                                Throwable cause3 = th4.getCause();
                                                if (cause3 != null) {
                                                    throw cause3;
                                                }
                                                throw th4;
                                            }
                                        } catch (Throwable th5) {
                                            Throwable cause4 = th5.getCause();
                                            if (cause4 != null) {
                                                throw cause4;
                                            }
                                            throw th5;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    Throwable cause5 = th6.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                Throwable cause6 = th7.getCause();
                                if (cause6 != null) {
                                    throw cause6;
                                }
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            Throwable cause7 = th8.getCause();
                            if (cause7 != null) {
                                throw cause7;
                            }
                            throw th8;
                        }
                    } catch (Throwable th9) {
                        Throwable cause8 = th9.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th9;
                    }
                } catch (Throwable th10) {
                    Throwable cause9 = th10.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th10;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            c = 3;
        }
        Object[] objArr32 = new Object[4];
        objArr32[0] = new int[]{i2};
        objArr32[1] = new int[]{i2};
        objArr32[c] = new int[1];
        objArr32[2] = null;
        int iMyUid = Process.myUid();
        int i20 = i3 + 1473817016 + (((~((-8390825) | (~iMyUid))) | (-719322621)) * (-591)) + ((iMyUid | (-8390825)) * 591);
        int i21 = i20 ^ (i20 << 13);
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr32[c])[0] = i22 ^ (i22 << 5);
        return objArr32;
    }

    static void init$0() {
        $$a = new byte[]{120, 68, 45, -61};
        $$b = 74;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x017f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0180  */
    private static void k(int i2, char c, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c2;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        $11 = ($10 + 51) % 128;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(e[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i4 = -171558535;
                    c2 = 1;
                    byte b2 = (byte) (-1);
                    byte b3 = (byte) (b2 + 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1218 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20, (char) View.MeasureSpec.getMode(0), 1794125508, false, $$c(b2, b3, b3), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c2 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i5;
                long j3 = a;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c);
                objArr3[2] = Long.valueOf(j3);
                objArr3[c2] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int i10 = 2100 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1));
                    int iNormalizeMetaState = 19 - KeyEvent.normalizeMetaState(0);
                    char edgeSlop = (char) (60986 - (ViewConfiguration.getEdgeSlop() >> 16));
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (b4 + 1);
                    String str$$c = $$c(b4, b5, (byte) (b5 + 1));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i10, iNormalizeMetaState, edgeSlop, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c2] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2387 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 18 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (KeyEvent.getDeadChar(0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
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
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i11] = (char) jArr[i11];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 2386, (ViewConfiguration.getWindowTouchSlop() >> 8) + 17, (char) (4679 - View.resolveSize(0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $11 = ($10 + 111) % 128;
        }
    }

    private static void l(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = 2;
        if (str != null) {
            int i4 = $11 + 11;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i5 = 0;
        kVar.c = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = kVar.c;
            if (i10 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $11 = ($10 + 33) % 128;
            cArr3[i5] = cArr[i10];
            char c = 1;
            cArr3[1] = cArr[i10 + 1];
            int i11 = 58224;
            int i12 = i5;
            while (i12 < 16) {
                $10 = ($11 + 19) % 128;
                char c2 = cArr3[c];
                char c3 = cArr3[i5];
                char c4 = c;
                int i13 = (c3 + i11) ^ ((c3 << 4) + ((char) (((long) j) ^ (-6802317001536085062L))));
                int i14 = c3 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(g);
                    objArr2[i3] = Integer.valueOf(i14);
                    objArr2[c4] = Integer.valueOf(i13);
                    objArr2[i5] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) (-1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (Process.myPid() >> 22), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5) + 20, (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 36921), -1173732311, false, $$c(b2, (byte) (b2 + 1), (byte) $$a.length), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c4] = cCharValue;
                    char c5 = cArr3[i5];
                    int i15 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(f);
                    objArr3[i3] = Integer.valueOf(i16);
                    objArr3[c4] = Integer.valueOf(i15);
                    objArr3[i5] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i17 = i5;
                        byte b3 = (byte) (-1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(i17, i17) + 2001, 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (36921 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i17)), -1173732311, false, $$c(b3, (byte) (b3 + 1), (byte) $$a.length), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i12++;
                    $10 = ($11 + 93) % 128;
                    c = c4;
                    i3 = i3;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i3;
            char c10 = c;
            int i19 = kVar.c;
            cArr2[i19] = cArr3[0];
            cArr2[i19 + 1] = cArr3[c10];
            i3 = i18;
            Object[] objArr4 = new Object[i3];
            objArr4[c10] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 15, (char) (52121 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i5 = 0;
        }
    }

    @Override // com.assaabloy.seos.access.Session
    public final void close() {
        i = (h + 19) % 128;
        this.d.close();
        this.c.close();
        int i2 = i + 31;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.seos.access.Session
    public final <T> CommandResult<T> execute(Command<T> command) {
        int i2 = i + 65;
        h = i2 % 128;
        int i3 = i2 % 2;
        CommandResult<T> commandResultExecute = this.d.execute(command);
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        int i5 = h + 81;
        i = i5 % 128;
        if (i5 % 2 == 0) {
            return commandResultExecute;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.Session
    public final boolean isOpen() {
        int i2 = h + 45;
        i = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsOpen = this.d.isOpen();
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        int i5 = i + 93;
        h = i5 % 128;
        if (i5 % 2 != 0) {
            return zIsOpen;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.Session
    public final void reSelect(SessionParameters sessionParameters) throws SessionException {
        h = (i + 85) % 128;
        this.d.reSelect(sessionParameters);
        int i2 = h + 3;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
    }

    @Override // com.assaabloy.seos.access.Session
    public final SelectionResult selectionResult() {
        int i2 = h + 105;
        i = i2 % 128;
        int i3 = i2 % 2;
        Session session = this.d;
        if (i3 != 0) {
            session.selectionResult();
            throw null;
        }
        SelectionResult selectionResult = session.selectionResult();
        i = (h + 37) % 128;
        return selectionResult;
    }
}
