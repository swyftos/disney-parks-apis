package com.assaabloy.mobilekeys.api.internal.m;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.EndpointSetupConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.h;
import com.assaabloy.mobilekeys.api.internal.t;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.seos.access.Select;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.auth.GenesisPrivacyKeyset;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.Commands;
import com.assaabloy.seos.access.commands.SeosObjects;
import com.assaabloy.seos.access.domain.DataObject;
import com.assaabloy.seos.access.domain.EndpointParameters;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.m;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import kotlin.Unit;

/* JADX INFO: loaded from: classes13.dex */
public class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char d;
    private static char e;
    private static int f;
    private static char g;
    private static char h;
    private static int i;
    private static int j;
    private final Environment a;
    private final com.assaabloy.mobilekeys.api.internal.b.a b;
    private final com.assaabloy.mobilekeys.api.internal.l.e.a c;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, int r6, int r7) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 102
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.m.b.$$a
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r7 = r7 * 4
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L18
            r4 = r7
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r6 = r6 + 1
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L26:
            int r3 = r3 + 1
            r4 = r0[r6]
        L2a:
            int r5 = r5 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.m.b.$$c(short, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        i = 1;
        d = (char) 26249;
        e = (char) 34479;
        g = (char) 18036;
        h = (char) 21839;
        f = -2108220164;
    }

    public b(com.assaabloy.mobilekeys.api.internal.l.e.a aVar, com.assaabloy.mobilekeys.api.internal.b.a aVar2, Environment environment) {
        this.c = aVar;
        this.b = aVar2;
        this.a = environment;
    }

    public static Object[] a(Context context, int i2, int i3) {
        char c;
        int i4;
        int i5 = 4;
        if (context == null) {
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[1]};
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i10 = ~startElapsedRealtime;
            int i11 = i3 + (-592565524) + (((~(startElapsedRealtime | 531467865)) | (~((-195037258) | i10)) | (-532676188)) * (-68)) + ((~((-1208323) | i10)) * (-68)) + (((~((-531467866) | i10)) | (-196245580)) * 68);
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[3])[0] = i13 ^ (i13 << 5);
            return objArr;
        }
        try {
            Object[] objArr2 = new Object[1];
            k("䑮朄퇔꣎섘뒙㺵\ue857龎ﴽᙫ꼻낊勷椫ō\ue2dc\uf2a0齕\u07b4嘌塳\ue824眂\uf63e儆뭬\udd7b➯嶐ᙫ꼻\ud960\ueae5\ua7cc읶丿第", 38 - Color.alpha(0), objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
            Object[] objArr4 = new Object[1];
            l(13 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), false, "￨￬\u0019\u000f\u001d\u001a\u0014\u000fￗ￮￨\u0000\ufffe￮\ufff9￨￬\u0019\u000f\u001d\u001a\u0014\u000fￋ\uffef\u0010\r \u0012ￗ\ufffa", 31 - Color.blue(0), 168 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr4);
            try {
                try {
                    Object[] objArr5 = {((String) objArr4[0]).intern()};
                    Object[] objArr6 = new Object[1];
                    k("䑮朄퇔꣎섘뒙㺵\ue857龎ﴽᙫ꼻낊勷椫ō\ue2dc\uf2a0齕\u07b4嘌塳\ue824眂\uf63e儆뭬\udd7b➯嶐ᙫ꼻\ud960\ueae5\ua7cc읶丿第", 37 - ExpandableListView.getPackedPositionChild(0L), objArr6);
                    objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    k("趑ꆁ讘ﬣ⩞･뿥砓㝚\uf5a8羨ꕋƫ嶞䁿\ud9a2떙㠈쫢时\ufb10\ued7f쌐\ue5f4怏蘍\udeb7珋ꈣ띮\ueb21弓", 31 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr7);
                    try {
                        Object[] objArr8 = {((String) objArr7[0]).intern()};
                        Object[] objArr9 = new Object[1];
                        k("䑮朄퇔꣎섘뒙㺵\ue857龎ﴽᙫ꼻낊勷椫ō\ue2dc\uf2a0齕\u07b4嘌塳\ue824眂\uf63e儆뭬\udd7b➯嶐ᙫ꼻\ud960\ueae5\ua7cc읶丿第", 39 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr9);
                        objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            float f2 = 0.0f;
                            Object[] objArr10 = new Object[1];
                            l(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 15, false, "\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n\t\u000f\u0000\u0013\u000f￼\t\uffff\r\n\u0004\uffff\uffc9", 23 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 185, objArr10);
                            Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                            c = 3;
                            try {
                                Object[] objArr11 = new Object[1];
                                l((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 4, true, "�￬\u0010\u0001\u0003\u000e\u0001\u0003�\n�￩\u0001\u0003�\u0007\uffff", 17 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 184, objArr11);
                                Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                try {
                                    Object[] objArr12 = new Object[1];
                                    l(15 - (Process.myPid() >> 22), false, "\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n\t\u000f\u0000\u0013\u000f￼\t\uffff\r\n\u0004\uffff\uffc9", ((Process.getThreadPriority(0) + 20) >> 6) + 23, 186 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr12);
                                    Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                    Object[] objArr13 = new Object[1];
                                    l(10 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), true, "\u0002\u0004\ufffe\b\u0000\ufffe￭\u0011\u0002\u0004\u0002\n\ufffe￫", Color.green(0) + 14, 182 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                        Object[] objArr15 = new Object[1];
                                        k("ꈵ\ufe75\ufb10\ued7f쌐\ue5f4웈⪒\ue795먢ࣽ\u0bbb\ue8bf搜\ue16f砧ⶦ镳䯧ᝑ忡쏒櫜튬ꎯ⑩違ᘬዏ聛ꎯ⑩\uec7b鷾", (ViewConfiguration.getEdgeSlop() >> 16) + 33, objArr15);
                                        Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                        Object[] objArr16 = new Object[1];
                                        k("ꎯ⑩ჭ녚忡쏒櫜튬ꎯ⑩㴥⤃ა\ude25", (ViewConfiguration.getEdgeSlop() >> 16) + 14, objArr16);
                                        Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        Object[] objArr17 = new Object[1];
                                        l(8 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), false, "\u0000\u0006\u0004￨\r\u0005\u000e\u0000\r\u0003\u0011\u000e\b\u0003ￍ\u0002\u000e\r\u0013\u0004\r\u0013ￍ\u000f\fￍ\uffef\u0000\u0002\n", 30 - (ViewConfiguration.getPressedStateDuration() >> 16), KeyEvent.normalizeMetaState(0) + 181, objArr17);
                                        Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                        Object[] objArr18 = new Object[1];
                                        l(10 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), false, "\u0006￼\ufffa\u0001\ufff4\u0007\b\u0005\ufff8\u0006", Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 11, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 192, objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i14 = 0;
                                        while (i14 < length) {
                                            Object obj = objArr19[i14];
                                            Object[] objArr20 = new Object[1];
                                            k("䬪ˬ뭬\udd7bͲꔎ", (PointF.length(f2, f2) > f2 ? 1 : (PointF.length(f2, f2) == f2 ? 0 : -1)) + 5, objArr20);
                                            try {
                                                Object[] objArr21 = {((String) objArr20[0]).intern()};
                                                Object[] objArr22 = new Object[1];
                                                l(12 - (TypedValue.complexToFraction(0, f2, f2) > f2 ? 1 : (TypedValue.complexToFraction(0, f2, f2) == f2 ? 0 : -1)), true, "\u0010\u0005\u000e\u0011\uffff\u0001\u000fￊ�\u0012�\u0006\u0015\u000e\u000b\u0010\uffff�￢\u0001\u0010�\uffff\u0005\u0002\u0005\u0010\u000e\u0001\uffdfￊ\u0010\u000e\u0001\uffffￊ\u0015", 37 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 184 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr22);
                                                Class<?> cls5 = Class.forName(((String) objArr22[0]).intern());
                                                Object[] objArr23 = new Object[1];
                                                k("ꎯ⑩\ue085곡ㆹ䨂侩㮂\ud960\ueae5蛋Ệ", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 11, objArr23);
                                                Object objInvoke3 = cls5.getMethod(((String) objArr23[0]).intern(), String.class).invoke(null, objArr21);
                                                try {
                                                    Object[] objArr24 = new Object[1];
                                                    l(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 24, false, "\u000b\u0005\u0000ￊ\uffff\u000b\n\u0010\u0001\n\u0010ￊ\f\tￊ\uffef\u0005\u0003\n�\u0010\u0011\u000e\u0001�\n\u0000\u000e", 28 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), ExpandableListView.getPackedPositionChild(0L) + 185, objArr24);
                                                    Class<?> cls6 = Class.forName(((String) objArr24[0]).intern());
                                                    Object[] objArr25 = new Object[1];
                                                    k("ﳎ朊ᆵ鴷뿂ῦ\ue631\u0adaꏍЪ\ufb0c靷", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 11, objArr25);
                                                    try {
                                                        Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[0]).intern(), null).invoke(obj, null))};
                                                        Object[] objArr27 = new Object[1];
                                                        l(12 - View.resolveSize(0, 0), true, "\u0010\u0005\u000e\u0011\uffff\u0001\u000fￊ�\u0012�\u0006\u0015\u000e\u000b\u0010\uffff�￢\u0001\u0010�\uffff\u0005\u0002\u0005\u0010\u000e\u0001\uffdfￊ\u0010\u000e\u0001\uffffￊ\u0015", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 38, 184 - (ViewConfiguration.getEdgeSlop() >> 16), objArr27);
                                                        Class<?> cls7 = Class.forName(((String) objArr27[0]).intern());
                                                        Object[] objArr28 = new Object[1];
                                                        k("ꎯ⑩鐤鐉ꏍЪ뿂ῦ\uf342ȸ\uec6a阩\ue3eb炏螅\u0ba7桔ኲ蛋Ệ", (Process.myPid() >> 22) + 19, objArr28);
                                                        Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                        for (int i15 = 0; i15 < 2; i15++) {
                                                            Object obj2 = objArr3[i15];
                                                            try {
                                                                Object[] objArr29 = new Object[1];
                                                                l(29 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, "\u0007\n\u0015\u0013\u0006￤ￚ\uffd1ￖ\ufff9ￏ\u0015\u0013\u0006\u0004ￏ\u001a\u0015\n\u0013\u0016\u0004\u0006\u0014ￏ\u0002\u0017\u0002\u000b\u0006\u0015\u0002\u0004\n", 34 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (Process.myPid() >> 22) + 179, objArr29);
                                                                Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                                Object[] objArr30 = new Object[1];
                                                                l((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 12, true, "\uffd1ￖ\ufff9\u0015\u0004\u0006\u000b\u0003\u0016\ufff4\u0015\u0006\b\r\u0002\u0011\n\u0004\u000f\n\u0013\ufff1\uffd1", 23 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 179 - Color.green(0), objArr30);
                                                                if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr31 = {new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                                                                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                                                    int i16 = i3 + ((((~((-304062386) | iMaxMemory)) | 35625216) * (-566)) - 583250780) + ((~(iMaxMemory | (-268437170))) * 566) + 16;
                                                                    int i17 = (i16 << 13) ^ i16;
                                                                    int i18 = i17 ^ (i17 >>> 17);
                                                                    ((int[]) objArr31[c])[0] = i18 ^ (i18 << 5);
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
                                                        i14++;
                                                        f2 = 0.0f;
                                                        i5 = 4;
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
                                        i4 = i5;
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
                                th = th8;
                                Throwable cause7 = th.getCause();
                                if (cause7 != null) {
                                    throw cause7;
                                }
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        Throwable cause8 = th10.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th10;
                    }
                } catch (Throwable th11) {
                    Throwable cause9 = th11.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th11;
                }
            } catch (Throwable unused) {
                i4 = 4;
                Object[] objArr32 = new Object[i4];
                objArr32[0] = new int[]{i2};
                objArr32[1] = new int[]{i2};
                objArr32[c] = new int[1];
                objArr32[2] = null;
                int id = (int) Thread.currentThread().getId();
                int i19 = i3 + 17750668 + (((~id) | 203425798) * 1324) + (((~(id | 239012870)) | (~(488700574 | id))) * (-1324)) + 1957145872;
                int i20 = i19 ^ (i19 << 13);
                int i21 = i20 ^ (i20 >>> 17);
                ((int[]) objArr32[c])[0] = i21 ^ (i21 << 5);
                return objArr32;
            }
        } catch (Throwable unused2) {
            c = 3;
        }
        Object[] objArr33 = new Object[i4];
        objArr33[0] = new int[]{i2};
        objArr33[1] = new int[]{i2};
        objArr33[c] = new int[1];
        objArr33[2] = null;
        int id2 = (int) Thread.currentThread().getId();
        int i110 = i3 + 17750668 + (((~id2) | 203425798) * 1324) + (((~(id2 | 239012870)) | (~(488700574 | id2))) * (-1324)) + 1957145872;
        int i22 = i110 ^ (i110 << 13);
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr33[c])[0] = i23 ^ (i23 << 5);
        return objArr33;
    }

    private EndpointInfo b(Session session) throws Throwable {
        t tVarA;
        Environment environmentD;
        i = (j + 105) % 128;
        CommandResult commandResultExecute = session.execute(Commands.getSeosObject(SeosObjects.ENDPOINT_PARAMETERS));
        Object[] objArr = new Object[1];
        k("틸欤ᓜ䘾\ue8bf搜卂ﲰ쌐\ue5f4ࣽ\u0bbb믡ꚏ뫓ऍ\uf5ff\ue0eb", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 17, objArr);
        com.assaabloy.mobilekeys.api.internal.util.d.e(commandResultExecute, ((String) objArr[0]).intern());
        CommandResult commandResultExecute2 = session.execute(Commands.getSeosObject(SeosObjects.dataObject(t.c)));
        Object[] objArr2 = new Object[1];
        k("틸欤ᓜ䘾㺵\ue857괚ꝑ荽\udf4b䜤\uf484桔ኲ旦棈", 15 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr2);
        com.assaabloy.mobilekeys.api.internal.util.d.e(commandResultExecute2, ((String) objArr2[0]).intern());
        if (commandResultExecute2.hasResponseData()) {
            tVarA = t.a(((DataObject) commandResultExecute2.responseData()).seosData());
            Region regionS = this.b.s();
            if (regionS == null) {
                regionS = EndpointSetupConfiguration.DEFAULT_REGION;
                i = (j + 97) % 128;
            }
            environmentD = d(tVarA, regionS);
        } else {
            tVarA = t.d;
            i = (j + 103) % 128;
            environmentD = null;
        }
        t tVar = tVarA;
        Environment environment = environmentD;
        if (commandResultExecute.hasResponseData()) {
            return new h(tVar, environment, (EndpointParameters) commandResultExecute.responseData(), session.selectionResult(), this.b.b(), this.b);
        }
        Object[] objArr3 = new Object[1];
        l((ViewConfiguration.getTapTimeout() >> 16) + 35, true, "ﾾ\u0012\f\u0007\r\u000e\u0002\f\u0003ﾾ\u0005\f\u0007\u0002\uffff\u0003\u0010ﾾ\u0002\u0003\u0007\f\u0003\u0002ﾾ\f\r\u0007\u0011\u0011\u0007\u000b\u0010\u0003￮\r\u0004\f\u0007", 39 - (ViewConfiguration.getWindowTouchSlop() >> 8), 183 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr3);
        throw new SecureElementException(((String) objArr3[0]).intern(), MobileKeysApiAdditionalErrorCode.PERMISSION_DENIED_FOR_READING_ENDPOINT);
    }

    static void init$0() {
        $$a = new byte[]{102, -23, -93, -18};
        $$b = 119;
    }

    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 123) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $10 = ($11 + 89) % 128;
            cArr3[i3] = cArr[i5];
            char c = 1;
            cArr3[1] = cArr[i5 + 1];
            int i10 = 58224;
            int i11 = i3;
            while (i11 < 16) {
                char c2 = cArr3[c];
                char c3 = cArr3[i3];
                char c4 = c;
                int i12 = i4;
                char[] cArr4 = cArr3;
                int i13 = (c3 + i10) ^ ((c3 << 4) + ((char) (((long) g) ^ (-6802317001536085062L))));
                int i14 = c3 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(h);
                    objArr2[i12] = Integer.valueOf(i14);
                    objArr2[c4] = Integer.valueOf(i13);
                    objArr2[i3] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b = (byte) i3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2000 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 18, (char) (36921 - KeyEvent.getDeadChar(i3, i3)), -1173732311, false, $$c((byte) ($$b & 14), b, b), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr4[c4] = cCharValue;
                    char c5 = cArr4[i3];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e);
                    objArr3[i12] = Integer.valueOf(i16);
                    objArr3[c4] = Integer.valueOf(i15);
                    objArr3[i3] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i17 = i3;
                        byte b2 = (byte) i17;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - Color.argb(i17, i17, i17, i17), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i17) + 20, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i17) + 36922), -1173732311, false, $$c((byte) ($$b & 14), b2, b2), new Class[]{cls, cls, cls, cls});
                    }
                    cArr4[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c = c4;
                    i4 = i12;
                    cArr3 = cArr4;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i4;
            char[] cArr5 = cArr3;
            char c10 = c;
            int i19 = kVar.c;
            cArr2[i19] = cArr5[0];
            cArr2[i19 + 1] = cArr5[c10];
            Object[] objArr4 = new Object[i18];
            objArr4[c10] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 873, 16 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (KeyEvent.normalizeMetaState(0) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = i18;
            cArr3 = cArr5;
            i3 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x01b6  */
    private static void l(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i5;
        if (str != null) {
            charArray = str.toCharArray();
            $11 = ($10 + 115) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        m mVar = new m();
        char[] cArr2 = new char[i3];
        mVar.d = 0;
        while (true) {
            int i10 = mVar.d;
            if (i10 >= i3) {
                break;
            }
            char c = cArr[i10];
            mVar.e = c;
            char c2 = (char) (i4 + c);
            cArr2[i10] = c2;
            try {
                Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(f)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1274;
                    int i11 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                    char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                    byte b = (byte) 0;
                    i5 = 224540892;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, i11, cMakeMeasureSpec, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    int edgeSlop = 1161 - (ViewConfiguration.getEdgeSlop() >> 16);
                    int i12 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19;
                    char pressedStateDuration = (char) (4786 - (ViewConfiguration.getPressedStateDuration() >> 16));
                    byte b3 = (byte) ($$b & 1);
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, i12, pressedStateDuration, -1425669691, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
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
            $10 = ($11 + 109) % 128;
            mVar.c = i2;
            char[] cArr3 = new char[i3];
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i13 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr3, i14, cArr2, 0, i3 - i14);
        }
        if (z) {
            $11 = ($10 + 67) % 128;
            char[] cArr4 = new char[i3];
            mVar.d = 0;
            while (true) {
                int i15 = mVar.d;
                if (i15 >= i3) {
                    break;
                }
                int i16 = $10 + 93;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    cArr4[i15] = cArr2[i3 / i15];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1161;
                        int longPressTimeout2 = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        char keyRepeatDelay = (char) (4786 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                        byte b5 = (byte) ($$b & 1);
                        byte b10 = (byte) (b5 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop, longPressTimeout2, keyRepeatDelay, -1425669691, false, $$c(b5, b10, b10), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr4[i15] = cArr2[(i3 - i15) - 1];
                    Object[] objArr5 = {mVar, mVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE4 == null) {
                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 1161;
                        int defaultSize = View.getDefaultSize(0, 0) + 19;
                        char cAlpha = (char) (Color.alpha(0) + 4786);
                        byte b11 = (byte) ($$b & 1);
                        byte b12 = (byte) (b11 - 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration2, defaultSize, cAlpha, -1425669691, false, $$c(b11, b12, b12), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    public final EndpointInfo d() throws SessionException {
        i = (j + 57) % 128;
        Session sessionB = null;
        try {
            try {
                sessionB = this.c.b(MobileKeys.ADMIN_SESSION_PARAMS);
            } catch (SessionException unused) {
                sessionB = this.c.b(new SessionParameters.Builder().setSelection(Select.selectEmptySeos()).setPrivacyKeyset(new GenesisPrivacyKeyset()).build());
            }
            EndpointInfo endpointInfoB = b(sessionB);
            if (sessionB != null) {
                int i2 = j + 53;
                i = i2 % 128;
                if (i2 % 2 == 0) {
                    sessionB.close();
                    Unit unit = Unit.INSTANCE;
                    int i3 = 71 / 0;
                } else {
                    sessionB.close();
                    Unit unit2 = Unit.INSTANCE;
                }
                i = (j + 65) % 128;
            }
            return endpointInfoB;
        } catch (Throwable th2) {
            if (sessionB != null) {
                sessionB.close();
                Unit unit3 = Unit.INSTANCE;
            }
            throw th2;
        }
    }

    private Environment d(t tVar, Region region) throws Throwable {
        int i2;
        int iD = tVar.d();
        Environment environment = this.a;
        if (environment != null) {
            i = (j + 53) % 128;
            if (environment.code() != iD) {
                InternalErrorCode internalErrorCode = InternalErrorCode.ENDPOINT_ERROR;
                Object[] objArr = new Object[1];
                k("껆⽵\ue8e8欬羨ꕋᗏ㕨\ue8bf搜ᓜ䘾\ue0ea㼩䈷ᵙ씃㬥㑳兹\u0bc3\udc9e桔ኲ氹폑", 25 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr);
                throw new ApiException(internalErrorCode, ((String) objArr[0]).intern(), MobileKeysApiAdditionalErrorCode.ENVIRONMENT_MISMATCH);
            }
        }
        Environment environmentC = this.a;
        if (environmentC == null) {
            int i3 = j + 27;
            i = i3 % 128;
            if (i3 % 2 != 0 ? iD == 4 : iD == 5) {
                InternalErrorCode internalErrorCode2 = InternalErrorCode.ENDPOINT_ERROR;
                Object[] objArr2 = new Object[1];
                k("㴥⤃퇔꣎덻泧怏蘍\ue8bf搜\ue8e8欬羨ꕋᗏ㕨\ue8bf搜\uecefᒯ", KeyEvent.getDeadChar(0, 0) + 19, objArr2);
                throw new ApiException(internalErrorCode2, ((String) objArr2[0]).intern(), MobileKeysApiAdditionalErrorCode.INVALID_ENVIRONMENT);
            }
        }
        if (iD == 4) {
            i2 = i + 113;
        } else {
            environmentC = com.assaabloy.mobilekeys.api.internal.r.a.c(tVar.d(), region);
            i2 = i + 99;
        }
        j = i2 % 128;
        int i4 = i + 75;
        j = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
        return environmentC;
    }
}
