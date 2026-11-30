package com.assaabloy.seos.c.j;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class i {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char b;
    private static char c;
    private static char d;
    private static int e;
    private static int h;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r5, byte r6, int r7) {
        /*
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r7 = r7 * 3
            int r7 = 114 - r7
            byte[] r0 = com.assaabloy.seos.c.j.i.$$c
            int r5 = r5 * 2
            int r5 = r5 + 1
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r5
            r4 = r6
            r3 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r4 = r0[r6]
        L27:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.i.$$e(int, byte, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        h = 1;
        d = (char) 21457;
        c = (char) 7819;
        b = (char) 15337;
        a = (char) 56139;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x026b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0271  */
    public static Object[] a(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        boolean zEquals;
        char c2;
        int i4 = 4;
        if (context == null) {
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iMyTid = Process.myTid();
            int i5 = ~iMyTid;
            int i10 = i3 + (((~(i5 | 524398284)) | (~((-203315161) | i5)) | 1986832) * (-397)) + 1317959792 + ((iMyTid | 325056788) * 397);
            int i11 = i10 ^ (i10 << 13);
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr2[3])[0] = i12 ^ (i12 << 5);
            return objArr2;
        }
        try {
            Object[] objArr3 = new Object[1];
            f("搦웵ᑬ⇸慞\uee63\ue352ᚖ\uffd0露铅묟\ua8cc홣㮏\udacc䈬체铅묟매蜝杸䀛", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 22, objArr3);
            Class<?> cls = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            f("灖享當숼ⱥ믌겼嘿\udfcc\uf473ᇙ渵\uf54f窐뾄窂㔞⮧", (ViewConfiguration.getJumpTapTimeout() >> 16) + 18, objArr4);
            Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
            Object[] objArr5 = new Object[1];
            f("搦웵ᑬ⇸慞\uee63\ue352ᚖ\uffd0露铅묟\ua8cc홣㮏\udaccﳊ괕䮹\uf3b6ⱥ믌겼嘿\udfcc\uf473ᇙ渵\uf54f窐뾄窂㔞⮧", 35 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr5);
            Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            f("\u2d76坫အ驔ꂦ繂", 5 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr6);
            if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                int i13 = (h + 99) % 128;
                e = i13;
                h = (i13 + 19) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                int i14 = ~((-703612452) | i);
                int i15 = 1370037052 + ((680527394 | i14) * (-280)) + ((i14 | (~((-24100994) | i))) * 140);
                int i16 = ~((-23085058) | i);
                int i17 = ~i;
                int i18 = i3 + i15 + ((i16 | (~((-680527395) | i17)) | (~(i17 | (-1015937)))) * 140) + 16;
                int i19 = (i18 << 13) ^ i18;
                int i20 = i19 ^ (i19 >>> 17);
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i21 = ~i;
                int i22 = i3 + 224261868 + (((~((-2250) | i21)) | (-727711196) | (~(51752153 | i))) * (-68)) + ((~((-675959043) | i21)) * (-68)) + (((~(i21 | (-51752154))) | (-675961292)) * 68);
                int i23 = (i22 << 13) ^ i22;
                int i24 = i23 ^ (i23 >>> 17);
            }
            if (((int[]) objArr[1])[0] != i) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1423865670);
                if (objE == null) {
                    int iAxisFromString = 1795 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    int i25 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20;
                    char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr7 = new Object[1];
                    g(b2, b3, (byte) (b3 + 1), objArr7);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, i25, gidForName, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1759989526);
                if (objE2 == null) {
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1796;
                    int i26 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20;
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    Object[] objArr8 = new Object[1];
                    g(b4, b5, b5, objArr8);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity, i26, cResolveSize, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                    if (objE3 == null) {
                        int mirror = AndroidCharacter.getMirror('0') + 1748;
                        int iRed = 20 - Color.red(0);
                        char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        Object[] objArr9 = new Object[1];
                        g(b10, b11, (byte) (b11 + 2), objArr9);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, iRed, offsetAfter, 827385589, false, (String) objArr9[0], null);
                    }
                    if (set.contains(((Field) objE3).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            Object[] objArr10 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                            int i27 = ~((~i) | 94586059);
                            int i28 = i3 + (((197634 | i27) * (-970)) - 443040610) + ((i27 | 94388425) * 970);
                            int i29 = i28 ^ (i28 << 13);
                            int i30 = i29 ^ (i29 >>> 17);
                            return objArr10;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[]{i30 ^ (i30 << 5)}};
                    int i210 = ~((~i) | 94586059);
                    int i211 = i3 + (((197634 | i210) * (-970)) - 443040610) + ((i210 | 94388425) * 970);
                    int i212 = i211 ^ (i211 << 13);
                    int i31 = i212 ^ (i212 >>> 17);
                    return objArr11;
                }
                if ((i2 & 32) == 0) {
                    try {
                        if (Build.VERSION.SDK_INT > 33) {
                            e = (h + 59) % 128;
                            Object[] objArr12 = new Object[1];
                            f("\uea60鷌을푕괫䧨笈\ue9d0愛咑飳ڙ\ue64f\uf157吢颺糣ｬߊ॓䫨\ue2eaꃶ䉤啹\ue249孛訹", (Process.myTid() >> 22) + 28, objArr12);
                            try {
                                Object[] objArr13 = {((String) objArr12[0]).intern()};
                                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                if (objE4 == null) {
                                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 2099;
                                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19;
                                    char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(0L) + 60986);
                                    byte b12 = (byte) 0;
                                    byte b13 = b12;
                                    Object[] objArr14 = new Object[1];
                                    g(b12, b13, (byte) (b13 + 1), objArr14);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, keyRepeatDelay, packedPositionGroup, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE4).invoke(null, objArr13)).longValue();
                                long j = 598746232;
                                long j2 = -344;
                                long j3 = (j2 * j) + (j2 * jLongValue);
                                long j4 = 345;
                                long j5 = -1;
                                long j10 = j ^ j5;
                                long j11 = jLongValue ^ j5;
                                long j12 = j10 | j11;
                                long jMyPid = Process.myPid();
                                long j13 = j3 + (((j12 ^ j5) | ((j10 | jMyPid) ^ j5)) * j4) + ((((j10 | (jMyPid ^ j5)) ^ j5) | ((j11 | j) ^ j5)) * j4) + (j4 * (j5 ^ (j12 | jMyPid))) + ((long) 309788216);
                                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                int i32 = ((int) (j13 >> 32)) & (635053320 + (((-1052709) | iFreeMemory) * (-627)) + (((~(1194684 | iFreeMemory)) | 1438421095) * (-627)) + (((~(iFreeMemory | 1438421095)) | (~((~iFreeMemory) | (-1194685)))) * 627));
                                int i33 = ~i;
                                zEquals = (i32 | (((int) j13) & ((((-1381162907) + (((~(i33 | (-1727499851))) | ((~((-290273441) | i33)) | 4524032)) * 464)) + (((-285749409) | i) * (-464))) + (((~((-1727499851) | i)) | 4524032) * 464)))) == 1;
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        } else {
                            Object[] objArr15 = new Object[1];
                            f("ݔ鷍튇햀糣ｬߊ॓䫨\ue2eaꃶ䉤硛裏", 13 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr15);
                            try {
                                Object[] objArr16 = {((String) objArr15[0]).intern()};
                                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                if (objE5 == null) {
                                    int offsetAfter2 = 976 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                    int iResolveSize = View.resolveSize(0, 0) + 19;
                                    char c3 = (char) ((AudioTrack.getMinVolume() > 0 ? 1 : (AudioTrack.getMinVolume() == 0 ? 0 : -1)) + 8784);
                                    byte b14 = (byte) 0;
                                    byte b15 = b14;
                                    Object[] objArr17 = new Object[1];
                                    g(b14, b15, b15, objArr17);
                                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter2, iResolveSize, c3, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                }
                                Object objInvoke2 = ((Method) objE5).invoke(null, objArr16);
                                Object[] objArr18 = new Object[1];
                                f("닦砄", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1, objArr18);
                                zEquals = objInvoke2.equals(((String) objArr18[0]).intern());
                            } catch (Throwable th3) {
                                Throwable cause2 = th3.getCause();
                                if (cause2 != null) {
                                    throw cause2;
                                }
                                throw th3;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (zEquals) {
                        Object[] objArr19 = {new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                        int i34 = ~startElapsedRealtime;
                        int i35 = i3 + (-1328965368) + (((-144704108) | i34) * (-369)) + (((~((-923556241) | i34)) | (-195842796)) * (-369)) + (((~(startElapsedRealtime | 923556240)) | (-1068260348) | (~(i34 | (-51138689)))) * 369) + 16;
                        int i36 = i35 ^ (i35 << 13);
                        int i37 = i36 ^ (i36 >>> 17);
                        ((int[]) objArr19[r4])[0] = i37 ^ (i37 << 5);
                        return objArr19;
                    }
                    c2 = 0;
                    i4 = 4;
                } else {
                    c2 = 0;
                }
                Object[] objArr20 = new Object[i4];
                int[] iArr = new int[1];
                objArr20[c2] = iArr;
                int[] iArr2 = new int[1];
                objArr20[1] = iArr2;
                objArr20[r4] = new int[1];
                iArr[c2] = i;
                iArr2[c2] = i;
                objArr20[2] = null;
                int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                int i38 = ~startElapsedRealtime2;
                int i39 = i3 + 1001558056 + (((~((-749426483) | i38)) | (-21713038)) * 519) + (((~(i38 | (-741377))) | (~((-20971662) | startElapsedRealtime2))) * (-519)) + (((~(startElapsedRealtime2 | (-21713038))) | 749426482) * 519);
                int i40 = i39 ^ (i39 << 13);
                int i41 = i40 ^ (i40 >>> 17);
                ((int[]) objArr20[3])[0] = i41 ^ (i41 << 5);
                return objArr20;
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

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0021 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:15:0x002f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0030 A[RETURN] */
    public static boolean e(int i, int i2, boolean z) {
        int i3;
        int i4 = i2 & 112;
        int i5 = i & 15;
        int i10 = i & 48;
        if (i5 != 0) {
            int i11 = h + 65;
            e = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 51 / 0;
                if (z) {
                    if (i5 == 12) {
                        if (i10 == i4) {
                            i3 = h + 15;
                            e = i3 % 128;
                            if (i3 % 2 != 0) {
                                return false;
                            }
                            return true;
                        }
                    }
                }
            } else if (z) {
                if (i5 == 12) {
                    if (i10 == i4) {
                        i3 = h + 15;
                        e = i3 % 128;
                        if (i3 % 2 != 0) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        } else if (i10 == i4) {
            i3 = h + 15;
            e = i3 % 128;
            if (i3 % 2 != 0) {
                return false;
            }
            return true;
        }
        h = (e + 65) % 128;
        return false;
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Object obj = null;
        int i2 = 2;
        if (str != null) {
            int i3 = $11 + 17;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr2 = new char[cArr.length];
        int i4 = 0;
        kVar.c = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            cArr3[i4] = cArr[i5];
            char c2 = 1;
            cArr3[1] = cArr[i5 + 1];
            int i10 = 58224;
            int i11 = i4;
            while (i11 < 16) {
                $10 = ($11 + 115) % 128;
                char c3 = cArr3[c2];
                char c4 = cArr3[i4];
                char c5 = c2;
                int i12 = i2;
                char[] cArr4 = cArr;
                int i13 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                int i14 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(a);
                    objArr2[i12] = Integer.valueOf(i14);
                    objArr2[c5] = Integer.valueOf(i13);
                    objArr2[i4] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i4;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2002 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (ViewConfiguration.getPressedStateDuration() >> 16) + 19, (char) (36921 - (ViewConfiguration.getTouchSlop() >> 8)), -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(obj, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i4];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c);
                    objArr3[i12] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i4] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i17 = i4;
                        byte b4 = (byte) i17;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i17, i17), 19 - KeyEvent.normalizeMetaState(i17), (char) (36920 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c2 = c5;
                    i2 = i12;
                    cArr = cArr4;
                    obj = null;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i2;
            char[] cArr5 = cArr;
            char c11 = c2;
            int i19 = kVar.c;
            cArr2[i19] = cArr3[0];
            cArr2[i19 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i18];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (ViewConfiguration.getEdgeSlop() >> 16), Color.rgb(0, 0, 0) + 16777232, (char) (52120 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i2 = i18;
            obj = null;
            cArr = cArr5;
            i4 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(byte r5, int r6, short r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 3
            int r5 = 3 - r5
            int r6 = r6 * 3
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.seos.c.j.i.$$a
            int r7 = r7 + 98
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L17
            r7 = r5
            r4 = r6
            r3 = r2
            goto L2e
        L17:
            r3 = r7
            r7 = r5
            r5 = r3
            r3 = r2
        L1b:
            int r7 = r7 + 1
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r6) goto L2a
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L2a:
            r4 = r1[r7]
            int r3 = r3 + 1
        L2e:
            int r4 = -r4
            int r5 = r5 + r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.i.g(byte, int, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{93, 52, 28, 114};
        $$b = 38;
    }

    static void init$1() {
        $$c = new byte[]{19, 98, 20, 5};
        $$d = 216;
    }
}
