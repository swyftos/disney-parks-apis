package com.assaabloy.mobilekeys.api.internal.a;

import android.content.Context;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.EventReceiver;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static e a;
    private static final Log4KeysLogger c;
    private static final Object d;
    private static final Map<Class<?>, Set<EventReceiver>> e;
    private static int f;
    private static char[] g;
    private static char h;
    private static int i;
    private static int j;
    private static int l;
    private final Handler b;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.a.e$e, reason: collision with other inner class name */
    static class C0096e {
        Object e;

        private C0096e() {
        }

        /* synthetic */ C0096e(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, byte r6, byte r7) {
        /*
            int r7 = 70 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.a.e.$$a
            int r5 = r5 * 3
            int r1 = r5 + 1
            int r6 = r6 * 3
            int r6 = 3 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r5
            goto L27
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            int r3 = r3 + 1
            r4 = r0[r6]
        L27:
            int r7 = r7 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.a.e.$$c(int, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        l = 1;
        j = 0;
        f = 1;
        e();
        Intrinsics.checkNotNullParameter(e.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 704, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 42, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 4771), -1006623861, false, "b", new Class[]{Class.class});
            }
            c = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            d = new Object();
            e = new HashMap();
            int i2 = i + 49;
            l = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 83 / 0;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private e(Context context) {
        this.b = new Handler(context.getMainLooper()) { // from class: com.assaabloy.mobilekeys.api.internal.a.e.3
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (e.c((C0096e) message.obj)) {
                    return;
                }
                super.handleMessage(message);
            }
        };
    }

    public static void a(EventReceiver eventReceiver, Class<?> cls) {
        Map<Class<?>, Set<EventReceiver>> map = e;
        synchronized (map) {
            try {
                Log4KeysLogger log4KeysLogger = c;
                Object[] objArr = new Object[1];
                k((byte) (97 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 22, "\u0014\u0000\u0002\u000f\u000b\u0007\u0015\u000f\u0017\u000f\u000b\u000f\u0015\n\u0016\u000f\u0000\u0015\u000f\u000b\u0002\u0017", objArr);
                log4KeysLogger.debug(((String) objArr[0]).intern(), eventReceiver);
                Set<EventReceiver> hashSet = map.get(cls);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    map.put(cls, hashSet);
                }
                hashSet.add(eventReceiver);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static boolean b(C0096e c0096e) {
        boolean z;
        Map<Class<?>, Set<EventReceiver>> map = e;
        synchronized (map) {
            try {
                Set<EventReceiver> set = map.get(c0096e.e.getClass());
                z = false;
                if (set != null && !set.isEmpty()) {
                    ArrayList arrayList = new ArrayList(set);
                    Log4KeysLogger log4KeysLogger = c;
                    Object[] objArr = new Object[1];
                    k((byte) (79 - View.resolveSizeAndState(0, 0, 0)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 35, "\u0014\u0015\b\u000f\u000f\u0007\u0005\u000f\u000e\u0010㙅㙅\u000e\u0018\r\u0015\r\u0000\u0014\f\t\u000b\r\u0000\u0014\f\u000f\u0015\n\u0015\u0010\u0002\u0015\u000f㘸", objArr);
                    log4KeysLogger.trace(((String) objArr[0]).intern(), c0096e.e.getClass().getSimpleName(), Integer.valueOf(map.size()));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((EventReceiver) it.next()).onEvent(c0096e.e);
                        z = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    static /* synthetic */ boolean c(C0096e c0096e) {
        j = (f + 1) % 128;
        boolean zB = b(c0096e);
        j = (f + 43) % 128;
        return zB;
    }

    public static e e(Context context) {
        e eVar;
        synchronized (d) {
            try {
                if (a == null) {
                    a = new e(context.getApplicationContext());
                }
                eVar = a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    static void init$0() {
        $$a = new byte[]{2, 1, -97, -52};
        $$b = 235;
    }

    private static void k(byte b, int i2, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        int i4 = ($10 + 39) % 128;
        $11 = i4;
        int i5 = 0;
        if (str != null) {
            int i10 = i4 + 55;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                charArray = str.toCharArray();
                int i11 = 91 / 0;
            } else {
                charArray = str.toCharArray();
            }
            $10 = ($11 + 111) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        f fVar = new f();
        char[] cArr2 = g;
        Class cls = Integer.TYPE;
        int i12 = -725354824;
        int i13 = 1;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                int i15 = $10 + 63;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i14])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                        if (objE == null) {
                            int i16 = 2119 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                            int offsetBefore = 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i5);
                            char cKeyCodeFromString = (char) (15338 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                            byte b2 = (byte) ($$a[i13] - 1);
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(i16, offsetBefore, cKeyCodeFromString, 1923600289, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        cArr3[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    i12 = i12;
                    i13 = i13;
                    Object[] objArr3 = {Integer.valueOf(cArr2[i14])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                    if (objE2 == null) {
                        int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 2118;
                        int scrollDefaultDelay = 20 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        char c2 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 15338);
                        byte b4 = (byte) ($$a[i13] - 1);
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, scrollDefaultDelay, c2, 1923600289, false, $$c(b4, b5, b5), new Class[]{cls});
                    }
                    cArr3[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i14++;
                }
                i12 = i12;
                i13 = i13;
                i5 = 0;
            }
            cArr2 = cArr3;
        }
        int i17 = i12;
        int i18 = i13;
        Object[] objArr4 = {Integer.valueOf(h)};
        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i17);
        if (objE3 == null) {
            int offsetBefore2 = 2118 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 21;
            char keyRepeatDelay = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 15338);
            byte b10 = (byte) ($$a[i18] - 1);
            byte b11 = b10;
            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore2, iLastIndexOf, keyRepeatDelay, 1923600289, false, $$c(b10, b11, b11), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            $10 = ($11 + 125) % 128;
            i3 = i2 - 1;
            cArr4[i3] = (char) (cArr[i3] - b);
        } else {
            i3 = i2;
        }
        if (i3 > i18) {
            int i19 = 0;
            while (true) {
                fVar.a = i19;
                int i20 = fVar.a;
                if (i20 >= i3) {
                    break;
                }
                char c3 = cArr[i20];
                fVar.c = c3;
                char c4 = cArr[i20 + 1];
                fVar.d = c4;
                if (c3 == c4) {
                    cArr4[i20] = (char) (c3 - b);
                    cArr4[i20 + 1] = (char) (c4 - b);
                } else {
                    Object[] objArr5 = {fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE4 == null) {
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 2386;
                        int i21 = 18 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        char packedPositionType = (char) (4679 - ExpandableListView.getPackedPositionType(0L));
                        Class cls2 = Integer.TYPE;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, i21, packedPositionType, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    int i22 = fVar.j;
                    if (iIntValue == i22) {
                        Object[] objArr6 = {fVar, fVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), fVar, Integer.valueOf(cCharValue), fVar};
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE5 == null) {
                            int i23 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1198;
                            int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                            char keyRepeatDelay2 = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                            byte b12 = $$a[1];
                            byte b13 = (byte) (b12 - 1);
                            String str$$c = $$c(b13, b13, b12);
                            Class cls3 = Integer.TYPE;
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i23, offsetAfter, keyRepeatDelay2, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                        int i24 = (fVar.e * cCharValue) + fVar.j;
                        int i25 = fVar.a;
                        cArr4[i25] = cArr2[iIntValue2];
                        cArr4[i25 + 1] = cArr2[i24];
                    } else {
                        int i26 = fVar.b;
                        int i27 = fVar.e;
                        if (i26 == i27) {
                            $10 = ($11 + 31) % 128;
                            int i28 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i28;
                            int i29 = ((i22 + cCharValue) - 1) % cCharValue;
                            fVar.j = i29;
                            int i30 = (i27 * cCharValue) + i29;
                            int i31 = fVar.a;
                            cArr4[i31] = cArr2[(i26 * cCharValue) + i28];
                            cArr4[i31 + 1] = cArr2[i30];
                        } else {
                            int i32 = (i26 * cCharValue) + i22;
                            int i33 = (i27 * cCharValue) + fVar.h;
                            int i34 = fVar.a;
                            cArr4[i34] = cArr2[i32];
                            cArr4[i34 + 1] = cArr2[i33];
                        }
                    }
                }
                i19 = fVar.a + 2;
            }
        }
        for (int i35 = 0; i35 < i2; i35++) {
            cArr4[i35] = (char) (cArr4[i35] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    public final void d(Object obj) {
        Map<Class<?>, Set<EventReceiver>> map = e;
        synchronized (map) {
            try {
                if (map.get(obj.getClass()) != null) {
                    C0096e c0096e = new C0096e((byte) 0);
                    c0096e.e = obj;
                    this.b.sendMessageAtFrontOfQueue(this.b.obtainMessage(0, c0096e));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void c(EventReceiver eventReceiver, Class<?> cls) {
        Map<Class<?>, Set<EventReceiver>> map = e;
        synchronized (map) {
            try {
                Log4KeysLogger log4KeysLogger = c;
                Object[] objArr = new Object[1];
                k((byte) (111 - ExpandableListView.getPackedPositionGroup(0L)), ((byte) KeyEvent.getModifierMetaStateMask()) + 25, "\u0014\u0006\u000f\u0015\u0002\u000f\u000b\u0007\u0015\u000f\u0017\u000f\u000b\u000f\u0015\n\u0016\u000f\u0000\u0015\u000f\u000b\u0002\u0017", objArr);
                log4KeysLogger.debug(((String) objArr[0]).intern(), eventReceiver);
                Set<EventReceiver> set = map.get(cls);
                if (set != null) {
                    set.remove(eventReceiver);
                    if (set.isEmpty()) {
                        map.remove(cls);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static void e() {
        g = new char[]{62964, 62949, 62975, 62952, 62986, 62973, 62951, 62984, 62985, 62961, 62899, 62960, 62944, 62987, 62972, 62913, 62945, 62970, 62967, 62962, 62966, 62918, 62958, 62968, 62912};
        h = (char) 49164;
    }
}
