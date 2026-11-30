package com.assaabloy.mobilekeys.api.internal.o;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.internal.q.m;
import com.assaabloy.mobilekeys.api.internal.q.r;
import com.assaabloy.mobilekeys.api.internal.statistics.h;
import com.assaabloy.mobilekeys.api.internal.statistics.z;
import com.assaabloy.mobilekeys.api.securesession.a;
import com.assaabloy.mobilekeys.api.securesession.c;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import com.e.b.o;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int b;
    private static int[] c;
    private static int d;
    private static char[] e;
    private static int f;
    private static int g;

    static final class e extends Lambda implements Function1<c, Unit> {
        private /* synthetic */ h a;
        private /* synthetic */ Context e;

        /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.o.d$e$e, reason: collision with other inner class name */
        public /* synthetic */ class C0103e {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.SECURE_SESSION_OPENED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.SECURE_SESSION_CLOSED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(h hVar, Context context) {
            super(1);
            this.a = hVar;
            this.e = context;
        }

        public final /* synthetic */ Object invoke(Object obj) {
            c cVar = (c) obj;
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            a aVar = cVar.e;
            int i = aVar == null ? -1 : C0103e.a[aVar.ordinal()];
            if (i == 1) {
                this.a.c(new com.assaabloy.mobilekeys.api.internal.statistics.c());
                this.a.d(z.b.v);
            } else if (i == 2) {
                this.a.c(new com.assaabloy.mobilekeys.api.internal.statistics.b());
            }
            com.assaabloy.mobilekeys.api.internal.a.e.e(this.e).d(cVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r5, short r6, byte r7) {
        /*
            int r6 = r6 * 2
            int r0 = r6 + 1
            int r7 = r7 * 3
            int r7 = r7 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.o.d.$$c
            int r5 = 111 - r5
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r6
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            r3 = r1[r7]
        L24:
            int r5 = r5 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.o.d.$$g(byte, short, byte):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        f = 0;
        g = 1;
        b = 0;
        d = 1;
        b();
        e();
        ExpandableListView.getPackedPositionGroup(0L);
        TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
        Color.red(0);
        int i = g + 73;
        f = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    static void b() {
        c = new int[]{1863659359, 1641384766, -67537972, -899168279, -1129431422, -387598415, -938551980, -266679570, -1333978921, -1465451963, -2136255351, -66081011, 1140562842, 1899682533, 1845681856, -1256650023, 2079110518, -494819751};
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0842  */
    /* JADX WARN: Code duplicated, block: B:15:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:17:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:19:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:22:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:23:0x01be  */
    /* JADX WARN: Code duplicated, block: B:24:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:28:0x0247  */
    /* JADX WARN: Code duplicated, block: B:30:0x024d  */
    /* JADX WARN: Code duplicated, block: B:35:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:97:0x07de  */
    /* JADX WARN: Code duplicated, block: B:99:0x07e7  */
    /* JADX WARN: Type inference failed for: r3v37, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v51, types: [boolean, int] */
    @NotNull
    private static com.assaabloy.seos.c.c.d c(@NotNull Context context, boolean z, @NotNull h hVar) throws Throwable {
        char c2;
        Context applicationContext;
        Object[] objArr;
        Object objE;
        Object objE2;
        Object[] objArr2;
        Context applicationContext2;
        Object[] objArr3;
        Object[] objArr4;
        Object objE3;
        Object objE4;
        Object[] objArr5;
        r.e eVar;
        char c3;
        Integer num = 0;
        Object[] objArr6 = new Object[1];
        h(22 - Color.alpha(0), (char) (10010 - (Process.myPid() >> 22)), ViewConfiguration.getLongPressTimeout() >> 16, objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        h(16 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 22137), 23 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE5 == null) {
            int iIndexOf = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 18;
            char c4 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr8 = new Object[1];
            i(b2, b3, b3, objArr8);
            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, fadingEdgeLength, c4, -335408735, false, (String) objArr8[0], null);
        }
        long j = ((Field) objE5).getLong(null);
        Class cls = Integer.TYPE;
        if (j != -1) {
            d = (b + 25) % 128;
            if (j + 1967 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                d = (b + 91) % 128;
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE6 == null) {
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 18;
                    char mirror = (char) (3234 - AndroidCharacter.getMirror('0'));
                    byte b4 = (byte) 0;
                    c2 = 3;
                    byte b5 = b4;
                    c3 = 0;
                    Object[] objArr9 = new Object[1];
                    i(b4, b5, (byte) (b5 + 3), objArr9);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, deadChar, mirror, -319531486, false, (String) objArr9[0], null);
                } else {
                    c3 = 0;
                    c2 = 3;
                }
                Object[] objArr10 = (Object[]) ((Field) objE6).get(null);
                objArr = new Object[4];
                int[] iArr = new int[1];
                objArr[c3] = iArr;
                int[] iArr2 = new int[1];
                objArr[1] = iArr2;
                objArr[c2] = new int[1];
                int i = ((int[]) objArr10[c3])[c3];
                int i2 = ((int[]) objArr10[1])[c3];
                String str = (String) objArr10[2];
                iArr[c3] = i;
                iArr2[c3] = i2;
                objArr[2] = str;
                int iActiveCount = Thread.activeCount();
                int i3 = ~iActiveCount;
                int i4 = 407090564 + (((~((-341844673) | i3)) | (~(384197312 | iActiveCount))) * 520);
                int i5 = ~((-384197313) | i3);
                int i10 = ~(iActiveCount | 343516132);
                int i11 = i4 + ((i5 | i10) * (-1040)) + ((i10 | (~(i3 | (-343516133))) | 42352640) * 520) + 1081064951;
                int i12 = (i11 << 13) ^ i11;
                int i13 = i12 ^ (i12 >>> 17);
                ((int[]) objArr[c2])[c3] = i13 ^ (i13 << 5);
            } else {
                c2 = 3;
                if (context != null) {
                    applicationContext = context;
                } else if (context instanceof ContextWrapper) {
                    b = (d + 11) % 128;
                    if (((ContextWrapper) context).getBaseContext() != null) {
                        applicationContext = context.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                } else {
                    applicationContext = context.getApplicationContext();
                }
                d = (b + 75) % 128;
                try {
                    Object[] objArr11 = new Object[1];
                    h(Color.red(0) + 90, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), (KeyEvent.getMaxKeyCode() >> 16) + 37, objArr11);
                    Class<?> cls2 = Class.forName(((String) objArr11[0]).intern());
                    byte b10 = (byte) ($$e & 5);
                    byte b11 = (byte) (b10 - 1);
                    Object[] objArr12 = new Object[1];
                    j(b10, b11, b11, objArr12);
                    String str2 = (String) objArr12[0];
                    Object[] objArr13 = new Object[1];
                    k(new int[]{-1268054506, -1871121155, -5640094, 1992794786, -231263165, 1962244378, -1002953493, 352361389, -137243050, 263616360, 161854384, 898261206}, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 24, objArr13);
                    objArr = (Object[]) cls2.getMethod(str2, Class.forName((String) objArr13[0]), cls, cls, cls).invoke(null, applicationContext, num, num, 1081064951);
                    if (applicationContext != null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE == null) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                            int iMyTid = (Process.myTid() >> 22) + 18;
                            char packedPositionType = (char) (3186 - ExpandableListView.getPackedPositionType(r8));
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            Object[] objArr14 = new Object[1];
                            i(b12, b13, (byte) (b13 + 3), objArr14);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, iMyTid, packedPositionType, -319531486, false, (String) objArr14[0], null);
                        }
                        ((Field) objE).set(null, objArr);
                        try {
                            Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE2 == null) {
                                int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1106;
                                int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                                char scrollDefaultDelay = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 3186);
                                byte b14 = (byte) 0;
                                byte b15 = b14;
                                Object[] objArr15 = new Object[1];
                                i(b14, b15, b15, objArr15);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, offsetBefore, scrollDefaultDelay, -335408735, false, (String) objArr15[0], null);
                            }
                            ((Field) objE2).set(null, lValueOf);
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    }
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            }
        } else {
            c2 = 3;
            if (context != null) {
                applicationContext = context;
            } else if (context instanceof ContextWrapper) {
                b = (d + 11) % 128;
                if (((ContextWrapper) context).getBaseContext() != null) {
                    applicationContext = context.getApplicationContext();
                } else {
                    applicationContext = null;
                }
            } else {
                applicationContext = context.getApplicationContext();
            }
            d = (b + 75) % 128;
            Object[] objArr16 = new Object[1];
            h(Color.red(0) + 90, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), (KeyEvent.getMaxKeyCode() >> 16) + 37, objArr16);
            Class<?> cls3 = Class.forName(((String) objArr16[0]).intern());
            byte b16 = (byte) ($$e & 5);
            byte b17 = (byte) (b16 - 1);
            Object[] objArr17 = new Object[1];
            j(b16, b17, b17, objArr17);
            String str3 = (String) objArr17[0];
            Object[] objArr18 = new Object[1];
            k(new int[]{-1268054506, -1871121155, -5640094, 1992794786, -231263165, 1962244378, -1002953493, 352361389, -137243050, 263616360, 161854384, 898261206}, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 24, objArr18);
            objArr = (Object[]) cls3.getMethod(str3, Class.forName((String) objArr18[0]), cls, cls, cls).invoke(null, applicationContext, num, num, 1081064951);
            if (applicationContext != null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE == null) {
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                    int iMyTid2 = (Process.myTid() >> 22) + 18;
                    char packedPositionType2 = (char) (3186 - ExpandableListView.getPackedPositionType(r8));
                    byte b18 = (byte) 0;
                    byte b19 = b18;
                    Object[] objArr19 = new Object[1];
                    i(b18, b19, (byte) (b19 + 3), objArr19);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec2, iMyTid2, packedPositionType2, -319531486, false, (String) objArr19[0], null);
                }
                ((Field) objE).set(null, objArr);
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE2 == null) {
                    int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 1106;
                    int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                    char scrollDefaultDelay2 = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 3186);
                    byte b110 = (byte) 0;
                    byte b111 = b110;
                    Object[] objArr110 = new Object[1];
                    i(b110, b111, b111, objArr110);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask2, offsetBefore2, scrollDefaultDelay2, -335408735, false, (String) objArr110[0], null);
                }
                ((Field) objE2).set(null, lValueOf2);
            }
        }
        if (((int[]) objArr[0])[0] != ((int[]) objArr[1])[0]) {
            throw null;
        }
        Object[] objArr20 = new Object[4];
        objArr20[0] = new int[]{i};
        objArr20[1] = new int[]{i};
        objArr20[c2] = new int[1];
        int i14 = ((int[]) objArr[c2])[0];
        int i15 = ((int[]) objArr[0])[0];
        int i16 = ((int[]) objArr[1])[0];
        objArr20[2] = (String) objArr[2];
        int i17 = (int) Runtime.getRuntime().totalMemory();
        int i18 = ~i17;
        int i19 = i14 + 1680337780 + (((~(390069916 | i18)) | 337643528) * 220) + (((~(i18 | 371452956)) | 356260488) * (-440)) + ((i17 | 390069916) * 220);
        int i20 = (i19 << 13) ^ i19;
        int i21 = i20 ^ (i20 >>> 17);
        ((int[]) objArr20[c2])[0] = i21 ^ (i21 << 5);
        int i22 = d + 21;
        b = i22 % 128;
        if (i22 % 2 != 0) {
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE7 == null) {
                int iBlue = 1105 - Color.blue(0);
                int mode = 18 - View.MeasureSpec.getMode(0);
                char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                byte b20 = (byte) 0;
                byte b21 = b20;
                Object[] objArr21 = new Object[1];
                i(b20, b21, (byte) (b21 + 2), objArr21);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, mode, cLastIndexOf, -320442717, false, (String) objArr21[0], null);
            }
            ((Field) objE7).getLong(null);
            throw null;
        }
        Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE8 == null) {
            int bitsPerPixel = 1104 - ImageFormat.getBitsPerPixel(0);
            int iAxisFromString = 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
            char cIndexOf = (char) (3186 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING));
            byte b22 = (byte) 0;
            byte b23 = b22;
            Object[] objArr22 = new Object[1];
            i(b22, b23, (byte) (b23 + 2), objArr22);
            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, iAxisFromString, cIndexOf, -320442717, false, (String) objArr22[0], null);
        }
        long j2 = ((Field) objE8).getLong(null);
        if (j2 == -1 || j2 + 1951 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            byte b24 = (byte) 0;
            byte b25 = (byte) (b24 + 1);
            Object[] objArr23 = new Object[1];
            j(b24, b25, (byte) (b25 - 1), objArr23);
            Class<?> cls4 = Class.forName((String) objArr23[0]);
            byte b26 = (byte) ($$e & 5);
            byte b27 = (byte) (b26 - 1);
            Object[] objArr24 = new Object[1];
            j(b26, b27, b27, objArr24);
            objArr2 = (Object[]) cls4.getMethod((String) objArr24[0], cls, cls).invoke(null, num, -343607379);
            Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE9 == null) {
                int i23 = 1105 - (AudioTrack.getMinVolume() > 0 ? 1 : (AudioTrack.getMinVolume() == 0 ? 0 : -1));
                int packedPositionType3 = 18 - ExpandableListView.getPackedPositionType(r8);
                char tapTimeout = (char) ((ViewConfiguration.getTapTimeout() >> 16) + 3186);
                Object[] objArr25 = new Object[1];
                i(b24, b24, $$a[2], objArr25);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i23, packedPositionType3, tapTimeout, -323822119, false, (String) objArr25[0], null);
            }
            ((Field) objE9).set(null, objArr2);
            try {
                Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE10 == null) {
                    int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1105;
                    int i24 = (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1)) + 17;
                    char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 3186);
                    byte b28 = b24;
                    Object[] objArr26 = new Object[1];
                    i(b24, b28, (byte) (b28 + 2), objArr26);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, i24, absoluteGravity, -320442717, false, (String) objArr26[0], null);
                }
                ((Field) objE10).set(null, lValueOf3);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            d = (b + 37) % 128;
            Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE11 == null) {
                int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1105;
                int i25 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 17;
                char fadingEdgeLength3 = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 3186);
                byte b29 = (byte) 0;
                Object[] objArr27 = new Object[1];
                i(b29, b29, $$a[2], objArr27);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength2, i25, fadingEdgeLength3, -323822119, false, (String) objArr27[0], null);
            }
            Object[] objArr28 = (Object[]) ((Field) objE11).get(null);
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[c2] = new int[1];
            int i26 = ((int[]) objArr28[0])[0];
            int i27 = ((int[]) objArr28[1])[0];
            objArr2[2] = (String) objArr28[2];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i28 = 1027520560 + (((~((~iMaxMemory) | 126384831)) | (-938015744)) * (-245));
            int i29 = ~(iMaxMemory | 126384831);
            int i30 = ((i28 + (i29 * (-245))) + ((i29 | 854098276) * 245)) - 343607379;
            int i31 = (i30 << 13) ^ i30;
            int i32 = i31 ^ (i31 >>> 17);
            ((int[]) objArr2[c2])[0] = i32 ^ (i32 << 5);
            num = num;
        }
        int i33 = ((int[]) objArr2[1])[0];
        int i34 = ((int[]) objArr2[0])[0];
        if (i34 != i33) {
            new ArrayList().add((String) objArr2[2]);
            throw new RuntimeException(String.valueOf(i34));
        }
        Object[] objArr29 = new Object[4];
        objArr29[0] = new int[]{i};
        objArr29[1] = new int[]{i};
        objArr29[c2] = new int[1];
        int i35 = ((int[]) objArr2[c2])[0];
        int i36 = ((int[]) objArr2[0])[0];
        int i37 = ((int[]) objArr2[1])[0];
        objArr29[2] = (String) objArr2[2];
        int i38 = ~(Process.myUid() | (-166191858));
        int i39 = i35 + ((((-1038609400) | i38) * (-196)) - 171412436) + ((i38 | 872417542) * 196);
        int i40 = (i39 << 13) ^ i39;
        int i41 = i40 ^ (i40 >>> 17);
        ((int[]) objArr29[c2])[0] = i41 ^ (i41 << 5);
        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE12 == null) {
            int edgeSlop = 1105 - (ViewConfiguration.getEdgeSlop() >> 16);
            int longPressTimeout = 18 - (ViewConfiguration.getLongPressTimeout() >> 16);
            char deadChar2 = (char) (3186 - KeyEvent.getDeadChar(0, 0));
            byte b30 = (byte) 0;
            byte b31 = b30;
            Object[] objArr30 = new Object[1];
            i(b30, b31, (byte) (b31 + 1), objArr30);
            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, longPressTimeout, deadChar2, -334464736, false, (String) objArr30[0], null);
        }
        long j3 = ((Field) objE12).getLong(null);
        if (j3 == -1 || j3 + 2034 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            if (context != null) {
                b = (d + 1) % 128;
                if ((context instanceof ContextWrapper) && ((ContextWrapper) context).getBaseContext() == null) {
                    applicationContext2 = null;
                } else {
                    applicationContext2 = context.getApplicationContext();
                }
                Object[] objArr31 = new Object[c2];
                objArr31[2] = -130406377;
                objArr31[1] = num;
                objArr31[0] = applicationContext2;
                Object[] objArr32 = new Object[1];
                h(View.resolveSizeAndState(0, 0, 0) + 43, (char) (30360 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + SignalFilter.MAX_RSSI, objArr32);
                Class<?> cls5 = Class.forName(((String) objArr32[0]).intern());
                byte b32 = (byte) ($$e & 5);
                byte b33 = b32;
                Object[] objArr33 = new Object[1];
                j(b32, b33, b33, objArr33);
                String str4 = (String) objArr33[0];
                Object[] objArr34 = new Object[1];
                k(new int[]{-1268054506, -1871121155, -5640094, 1992794786, -231263165, 1962244378, -1002953493, 352361389, -137243050, 263616360, 161854384, 898261206}, 23 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr34);
                objArr3 = (Object[]) cls5.getMethod(str4, Class.forName((String) objArr34[0]), cls, cls).invoke(null, objArr31);
                if (applicationContext2 != null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE3 == null) {
                        int iResolveSize = 1105 - View.resolveSize(0, 0);
                        int bitsPerPixel2 = 17 - ImageFormat.getBitsPerPixel(0);
                        char longPressTimeout2 = (char) (3186 - (ViewConfiguration.getLongPressTimeout() >> 16));
                        byte b34 = (byte) 0;
                        Object[] objArr35 = new Object[1];
                        i(b34, b34, (byte) $$a.length, objArr35);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, bitsPerPixel2, longPressTimeout2, -319111259, false, (String) objArr35[0], null);
                    }
                    ((Field) objE3).set(null, objArr3);
                    try {
                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE4 == null) {
                            int mirror2 = 1153 - AndroidCharacter.getMirror('0');
                            int iIndexOf3 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            char scrollDefaultDelay3 = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 3186);
                            byte b35 = (byte) 0;
                            byte b36 = b35;
                            Object[] objArr36 = new Object[1];
                            i(b35, b36, (byte) (b36 + 1), objArr36);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(mirror2, iIndexOf3, scrollDefaultDelay3, -334464736, false, (String) objArr36[0], null);
                        }
                        ((Field) objE4).set(null, lValueOf4);
                    } catch (Exception unused3) {
                        throw new RuntimeException();
                    }
                }
                objArr4 = objArr3;
            } else {
                applicationContext2 = context;
            }
            Object[] objArr37 = new Object[c2];
            objArr37[2] = -130406377;
            objArr37[1] = num;
            objArr37[0] = applicationContext2;
            Object[] objArr38 = new Object[1];
            h(View.resolveSizeAndState(0, 0, 0) + 43, (char) (30360 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + SignalFilter.MAX_RSSI, objArr38);
            Class<?> cls6 = Class.forName(((String) objArr38[0]).intern());
            byte b37 = (byte) ($$e & 5);
            byte b38 = b37;
            Object[] objArr39 = new Object[1];
            j(b37, b38, b38, objArr39);
            String str5 = (String) objArr39[0];
            Object[] objArr310 = new Object[1];
            k(new int[]{-1268054506, -1871121155, -5640094, 1992794786, -231263165, 1962244378, -1002953493, 352361389, -137243050, 263616360, 161854384, 898261206}, 23 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr310);
            objArr3 = (Object[]) cls6.getMethod(str5, Class.forName((String) objArr310[0]), cls, cls).invoke(null, objArr37);
            if (applicationContext2 != null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE3 == null) {
                    int iResolveSize2 = 1105 - View.resolveSize(0, 0);
                    int bitsPerPixel3 = 17 - ImageFormat.getBitsPerPixel(0);
                    char longPressTimeout3 = (char) (3186 - (ViewConfiguration.getLongPressTimeout() >> 16));
                    byte b39 = (byte) 0;
                    Object[] objArr311 = new Object[1];
                    i(b39, b39, (byte) $$a.length, objArr311);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize2, bitsPerPixel3, longPressTimeout3, -319111259, false, (String) objArr311[0], null);
                }
                ((Field) objE3).set(null, objArr3);
                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE4 == null) {
                    int mirror3 = 1153 - AndroidCharacter.getMirror('0');
                    int iIndexOf4 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char scrollDefaultDelay4 = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 3186);
                    byte b310 = (byte) 0;
                    byte b311 = b310;
                    Object[] objArr312 = new Object[1];
                    i(b310, b311, (byte) (b311 + 1), objArr312);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(mirror3, iIndexOf4, scrollDefaultDelay4, -334464736, false, (String) objArr312[0], null);
                }
                ((Field) objE4).set(null, lValueOf5);
            }
            objArr4 = objArr3;
        } else {
            Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE13 == null) {
                int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1106;
                int iMakeMeasureSpec3 = 18 - View.MeasureSpec.makeMeasureSpec(0, 0);
                char c5 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                byte b40 = (byte) 0;
                Object[] objArr40 = new Object[1];
                i(b40, b40, (byte) $$a.length, objArr40);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iMakeMeasureSpec3, c5, -319111259, false, (String) objArr40[0], null);
            }
            Object[] objArr41 = (Object[]) ((Field) objE13).get(null);
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[c2] = new int[1];
            int i42 = ((int[]) objArr41[0])[0];
            int i43 = ((int[]) objArr41[1])[0];
            objArr4[2] = (String) objArr41[2];
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i44 = (((((~((-140214273) | startElapsedRealtime)) | 33817666) * 501) - 562941574) + ((~((~startElapsedRealtime) | (-140214273))) * 501)) - 130406377;
            int i45 = (i44 << 13) ^ i44;
            int i46 = i45 ^ (i45 >>> 17);
            ((int[]) objArr4[c2])[0] = i46 ^ (i46 << 5);
        }
        int i47 = ((int[]) objArr4[1])[0];
        int i48 = ((int[]) objArr4[0])[0];
        if (i48 == i47) {
            objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i49 = ((int[]) objArr4[3])[0];
            int i50 = ((int[]) objArr4[0])[0];
            int i51 = ((int[]) objArr4[1])[0];
            String str6 = (String) objArr4[2];
            int iMyPid = Process.myPid();
            int i52 = ~((-542901541) | iMyPid);
            int i53 = i49 + (-1080510540) + ((33812480 | i52) * (-476)) + (i52 * 952) + ((~((~iMyPid) | (-542901541))) * 476);
            int i54 = (i53 << 13) ^ i53;
            int i55 = i54 ^ (i54 >>> 17);
            ((int[]) objArr5[3])[0] = i55 ^ (i55 << 5);
        } else {
            int[] iArr3 = new int[i48];
            int i56 = i48 - 1;
            iArr3[i56] = 1;
            Toast.makeText((Context) null, iArr3[((i48 * i56) % 2) - 1], 1).show();
            objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i57 = ((int[]) objArr4[3])[0];
            int i58 = ((int[]) objArr4[0])[0];
            int i59 = ((int[]) objArr4[1])[0];
            String str7 = (String) objArr4[2];
            int iMyTid3 = Process.myTid();
            int i60 = ~iMyTid3;
            int i61 = i57 + (-2104510284) + (((~(717225636 | i60)) | 10487808) * 220) + (((~(i60 | 682654852)) | 45058592) * (-440)) + ((iMyTid3 | 717225636) * 220);
            int i62 = (i61 << 13) ^ i61;
            int i63 = i62 ^ (i62 >>> 17);
            ((int[]) objArr5[3])[0] = i63 ^ (i63 << 5);
        }
        if (z) {
            int i64 = b + 17;
            d = i64 % 128;
            if (i64 % 2 == 0) {
                r.e eVar2 = r.e.d;
                throw null;
            }
            eVar = r.e.e;
            d = (b + 11) % 128;
        } else {
            eVar = r.e.d;
        }
        m mVar = m.a;
        int i65 = ((int[]) objArr29[3])[0];
        int i66 = i65 * i65;
        int i67 = -(1718554847 * i65);
        int i68 = (i66 ^ i67) + ((i66 & i67) << 1);
        int i69 = -(i65 * 709911229);
        int i70 = (((i68 | i69) << 1) - (i69 ^ i68)) - (-1304388036);
        int i71 = i70 >> 17;
        int i72 = (((-65535) & i71) + (i71 | (-65535))) / 32768;
        int i73 = (i72 ^ 1) + ((i72 & 1) << 1);
        int i74 = ((i70 | i73) << 1) - (i73 ^ i70);
        int i75 = i70 >> 20;
        int i76 = ((i75 ^ (-8191)) + ((i75 & (-8191)) << 1)) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i77 = -(((i76 ^ 1) + ((i76 & 1) << 1)) ^ i74);
        int i78 = (i77 & 7) + (i77 | 7);
        int i79 = i78 >> 15;
        int i80 = (((-262143) ^ i79) + ((i79 & (-262143)) << 1)) / 131072;
        int i81 = (i80 & 1) + (i80 | 1);
        ?? r3 = 0 / (((-((i81 & 1) + (i81 | 1))) & i78) * 1673);
        int i82 = ((int[]) objArr20[3])[0];
        int i83 = ((i82 * i82) - (~(-(739466862 * i82)))) - 1;
        int i84 = -(i82 * 1497254438);
        int i85 = ((i83 | i84) << 1) - (i84 ^ i83);
        int i86 = (i85 ^ 2032837988) + ((2032837988 & i85) << 1);
        int i87 = i86 >> 19;
        int i88 = ((i87 & (-16383)) + (i87 | (-16383))) / 8192;
        int i89 = ((i88 | 1) << 1) - (i88 ^ 1);
        int i90 = (i86 & i89) + (i89 | i86);
        int i91 = i86 >> 25;
        int i92 = ((i91 & (-255)) + (i91 | (-255))) / 128;
        int i93 = -(((i92 & 1) + (i92 | 1)) ^ i90);
        int i94 = (i93 ^ 7) + ((i93 & 7) << 1);
        int i95 = ((i94 >> 25) - 255) / 128;
        int i96 = ((i95 | 1) << 1) - (i95 ^ 1);
        int i97 = 4904942 / (((-((i96 ^ 1) + ((i96 & 1) << 1))) & i94) * 1258);
        int i98 = ((int[]) objArr5[3])[0];
        int i99 = ((i98 * i98) - (~(-(67925371 * i98)))) - 1;
        int i100 = -(i98 * 1879307809);
        int i101 = (i99 & i100) + (i100 | i99);
        int i102 = (i101 ^ (-1070665276)) + (((-1070665276) & i101) << 1);
        int i103 = ((i102 >> 18) - 32767) / 16384;
        int i104 = (i103 & 1) + (i103 | 1);
        int i105 = ((i102 | i104) << 1) - (i104 ^ i102);
        int i106 = i102 >> 29;
        int i107 = ((i106 ^ (-15)) + ((i106 & (-15)) << 1)) / 8;
        int i108 = -(i105 ^ ((i107 ^ 1) + ((i107 & 1) << 1)));
        int i109 = (i108 & 3) + (i108 | 3);
        int i110 = i109 >> 29;
        int i111 = ((i110 ^ (-15)) + ((i110 & (-15)) << 1)) / 8;
        int i112 = (i111 & 1) + (i111 | 1);
        return m.c(context, hVar, r3, i97 + ((-3097476) / (((-((i112 ^ 1) + ((i112 & 1) << 1))) & i109) * 1857)), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:33:0x0352  */
    /* JADX WARN: Code duplicated, block: B:35:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:40:0x0457  */
    /* JADX WARN: Code duplicated, block: B:42:0x0487  */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    @NotNull
    public static final com.assaabloy.mobilekeys.api.internal.l.e.c e(@NotNull Context context, boolean z, @NotNull h hVar) {
        int i;
        Object[] objArr;
        int i2;
        int i3;
        int i4;
        Object[] objArr2;
        b bVar;
        int i5;
        Object[] objArr3;
        Object[] objArr4;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.seos.c.c.d dVarC = c(context, z, hVar);
        EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
        byte[] bArr = new byte[encryptionAlgorithm.keySize()];
        new Random().nextBytes(bArr);
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE == null) {
            int iIndexOf = 1292 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
            int i10 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 18;
            char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
            byte b2 = (byte) 0;
            Object[] objArr5 = new Object[1];
            i(b2, b2, (byte) $$a.length, objArr5);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i10, cLastIndexOf, 844058451, false, (String) objArr5[0], null);
        }
        SymmetricKey symmetricKeyE = null;
        long j = ((Field) objE).getLong(null);
        try {
            try {
                if (j != -1) {
                    d = (b + 49) % 128;
                    long j2 = j + 1900;
                    Object[] objArr6 = new Object[1];
                    h(View.getDefaultSize(0, 0) + 22, (char) (10010 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1, objArr6);
                    Class<?> cls = Class.forName(((String) objArr6[0]).intern());
                    Object[] objArr7 = new Object[1];
                    h((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 14, (char) (Color.green(0) + 22137), 22 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr7);
                    if (j2 >= ((Long) cls.getDeclaredMethod(((String) objArr7[0]).intern(), null).invoke(null, null)).longValue()) {
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE2 == null) {
                            int iIndexOf2 = 1293 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                            int tapTimeout = 19 - (ViewConfiguration.getTapTimeout() >> 16);
                            char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            Object[] objArr8 = new Object[1];
                            i(b3, b4, b4, objArr8);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, tapTimeout, windowTouchSlop, 899096927, false, (String) objArr8[0], null);
                        }
                        Object[] objArr9 = (Object[]) ((Field) objE2).get(null);
                        objArr = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                        int i11 = ((int[]) objArr9[0])[0];
                        int i12 = ((int[]) objArr9[1])[0];
                        int iUptimeMillis = (int) SystemClock.uptimeMillis();
                        int i13 = ~(151127942 | iUptimeMillis);
                        int i14 = ~iUptimeMillis;
                        int i15 = 1736030448 + ((i13 | (~((-132101) | i14))) * (-406)) + ((~(734779383 | i14)) * (-406)) + (((~(iUptimeMillis | (-734647284))) | (~((-151127943) | i14))) * 406) + 2093572184;
                        int i16 = (i15 << 13) ^ i15;
                        int i17 = i16 ^ (i16 >>> 17);
                        ((int[]) objArr[2])[0] = i17 ^ (i17 << 5);
                        i2 = 0;
                    } else {
                        i = 2;
                    }
                    i3 = ((int[]) objArr[1])[i2];
                    i4 = ((int[]) objArr[i2])[i2];
                    if (i4 == i3) {
                        b = (d + 73) % 128;
                        objArr2 = new Object[3];
                        int[] iArr = new int[1];
                        objArr2[i2] = iArr;
                        int[] iArr2 = new int[1];
                        objArr2[1] = iArr2;
                        objArr2[2] = new int[1];
                        int i18 = ((int[]) objArr[2])[i2];
                        int i19 = ((int[]) objArr[i2])[i2];
                        int i20 = ((int[]) objArr[1])[i2];
                        iArr[i2] = i19;
                        iArr2[i2] = i20;
                        int iMyPid = Process.myPid();
                        int i21 = i18 + (-1968068540) + (((~((~iMyPid) | (-520583813))) | 50352256) * 446) + (((~(iMyPid | (-470231557))) | 12583272) * 446) + 982269696;
                        int i22 = (i21 << 13) ^ i21;
                        int i23 = i22 ^ (i22 >>> 17);
                        ((int[]) objArr2[2])[i2] = i23 ^ (i23 << 5);
                    } else {
                        int[] iArr3 = new int[i4];
                        int i24 = i4 - 1;
                        iArr3[i24] = 1;
                        Toast.makeText((Context) null, iArr3[((i4 * i24) % 2) - 1], 1).show();
                        objArr2 = new Object[3];
                        int[] iArr4 = new int[1];
                        objArr2[i2] = iArr4;
                        int[] iArr5 = new int[1];
                        objArr2[1] = iArr5;
                        objArr2[2] = new int[1];
                        int i25 = ((int[]) objArr[2])[i2];
                        int i26 = ((int[]) objArr[i2])[i2];
                        int i27 = ((int[]) objArr[1])[i2];
                        iArr4[i2] = i26;
                        iArr5[i2] = i27;
                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                        int i28 = i25 + (((~((~iFreeMemory) | (-479212137))) * 130) - 1908297836) + (((~(iFreeMemory | (-479212137))) | 2490628) * 130);
                        int i29 = (i28 << 13) ^ i28;
                        int i30 = i29 ^ (i29 >>> 17);
                        ((int[]) objArr2[2])[i2] = i30 ^ (i30 << 5);
                    }
                    if (z) {
                        bVar = new b();
                        i5 = i2;
                        objArr3 = new Object[1];
                        h((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, (char) (51741 - Gravity.getAbsoluteGravity(i5, i5)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 170, objArr3);
                        if (bVar.b(((String) objArr3[i5]).intern())) {
                            Object[] objArr10 = new Object[1];
                            h(18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) ((ViewConfiguration.getZoomControlsTimeout() > r9 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r9 ? 0 : -1)) + 51740), (ExpandableListView.getPackedPositionForGroup(0) > r9 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r9 ? 0 : -1)) + 170, objArr10);
                            bVar.e(((String) objArr10[0]).intern());
                            b = (d + 119) % 128;
                        }
                        objArr4 = new Object[1];
                        h((KeyEvent.getMaxKeyCode() >> 16) + 18, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 51741), View.MeasureSpec.makeMeasureSpec(0, 0) + 170, objArr4);
                        if (bVar.e(((String) objArr4[0]).intern(), bArr)) {
                            d = (b + 9) % 128;
                            Object[] objArr11 = new Object[1];
                            h(19 - (ViewConfiguration.getZoomControlsTimeout() > r9 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r9 ? 0 : -1)), (char) (Gravity.getAbsoluteGravity(0, 0) + 51741), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 170, objArr11);
                            symmetricKeyE = bVar.a(((String) objArr11[0]).intern());
                        }
                    }
                    if (symmetricKeyE == null) {
                        d = (b + 47) % 128;
                        symmetricKeyE = m.a().e(encryptionAlgorithm, bArr);
                    }
                    e eVar = new e(hVar, context);
                    Intrinsics.checkNotNullExpressionValue(symmetricKeyE, ResidentOffersDataFactory.EMPTY_STRING);
                    int i31 = ((int[]) objArr2[2])[0];
                    int i32 = i31 * i31;
                    int i33 = -(1471030075 * i31);
                    int i34 = (i32 ^ i33) + ((i32 & i33) << 1);
                    int i35 = -(i31 * (-1187083289));
                    int i36 = (i34 ^ i35) + ((i35 & i34) << 1);
                    int i37 = (i36 ^ (-408952799)) + (((-408952799) & i36) << 1);
                    int i38 = ((i37 >> 22) - 2047) / 1024;
                    int i39 = (i38 ^ 1) + ((i38 & 1) << 1);
                    int i40 = (i37 & i39) + (i39 | i37);
                    int i41 = i37 >> 28;
                    int i42 = ((i41 ^ (-31)) + ((i41 & (-31)) << 1)) / 16;
                    int i43 = -(i40 ^ ((i42 ^ 1) + ((i42 & 1) << 1)));
                    int i44 = (i43 & 2) + (i43 | 2);
                    int i45 = i44 >> 20;
                    int i46 = (((i45 | (-8191)) << 1) - (i45 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                    int i47 = (i46 ^ 1) + ((i46 & 1) << 1);
                    return new com.assaabloy.mobilekeys.api.internal.l.e.c(dVarC, symmetricKeyE, 0 / (((-((i47 ^ 1) + ((i47 & 1) << 1))) & i44) * 1511), eVar);
                }
                i = 2;
                Object[] objArr12 = new Object[1];
                h((ViewConfiguration.getScrollBarSize() >> 8) + 22, (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 10010), ViewConfiguration.getDoubleTapTimeout() >> 16, objArr12);
                Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                Object[] objArr13 = new Object[1];
                h(15 - (ViewConfiguration.getTouchSlop() >> 8), (char) (22137 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 22 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr13);
                Long lValueOf = Long.valueOf(((Long) cls2.getDeclaredMethod(((String) objArr13[0]).intern(), null).invoke(null, null)).longValue());
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE3 == null) {
                    int i48 = 1294 - (ViewConfiguration.getZoomControlsTimeout() > r9 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r9 ? 0 : -1));
                    int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    byte b5 = (byte) 0;
                    i2 = 0;
                    Object[] objArr14 = new Object[1];
                    i(b5, b5, (byte) $$a.length, objArr14);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i48, iLastIndexOf, maximumFlingVelocity, 844058451, false, (String) objArr14[0], null);
                } else {
                    i2 = 0;
                }
                ((Field) objE3).set(null, lValueOf);
                i3 = ((int[]) objArr[1])[i2];
                i4 = ((int[]) objArr[i2])[i2];
                if (i4 == i3) {
                    b = (d + 73) % 128;
                    objArr2 = new Object[3];
                    int[] iArr6 = new int[1];
                    objArr2[i2] = iArr6;
                    int[] iArr7 = new int[1];
                    objArr2[1] = iArr7;
                    objArr2[2] = new int[1];
                    int i110 = ((int[]) objArr[2])[i2];
                    int i111 = ((int[]) objArr[i2])[i2];
                    int i210 = ((int[]) objArr[1])[i2];
                    iArr6[i2] = i111;
                    iArr7[i2] = i210;
                    int iMyPid2 = Process.myPid();
                    int i211 = i110 + (-1968068540) + (((~((~iMyPid2) | (-520583813))) | 50352256) * 446) + (((~(iMyPid2 | (-470231557))) | 12583272) * 446) + 982269696;
                    int i212 = (i211 << 13) ^ i211;
                    int i213 = i212 ^ (i212 >>> 17);
                    ((int[]) objArr2[2])[i2] = i213 ^ (i213 << 5);
                } else {
                    int[] iArr8 = new int[i4];
                    int i214 = i4 - 1;
                    iArr8[i214] = 1;
                    Toast.makeText((Context) null, iArr8[((i4 * i214) % 2) - 1], 1).show();
                    objArr2 = new Object[3];
                    int[] iArr9 = new int[1];
                    objArr2[i2] = iArr9;
                    int[] iArr10 = new int[1];
                    objArr2[1] = iArr10;
                    objArr2[2] = new int[1];
                    int i215 = ((int[]) objArr[2])[i2];
                    int i216 = ((int[]) objArr[i2])[i2];
                    int i217 = ((int[]) objArr[1])[i2];
                    iArr9[i2] = i216;
                    iArr10[i2] = i217;
                    int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                    int i218 = i215 + (((~((~iFreeMemory2) | (-479212137))) * 130) - 1908297836) + (((~(iFreeMemory2 | (-479212137))) | 2490628) * 130);
                    int i219 = (i218 << 13) ^ i218;
                    int i310 = i219 ^ (i219 >>> 17);
                    ((int[]) objArr2[2])[i2] = i310 ^ (i310 << 5);
                }
                if (z) {
                    bVar = new b();
                    i5 = i2;
                    objArr3 = new Object[1];
                    h((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, (char) (51741 - Gravity.getAbsoluteGravity(i5, i5)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 170, objArr3);
                    if (bVar.b(((String) objArr3[i5]).intern())) {
                        Object[] objArr15 = new Object[1];
                        h(18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) ((ViewConfiguration.getZoomControlsTimeout() > r9 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r9 ? 0 : -1)) + 51740), (ExpandableListView.getPackedPositionForGroup(0) > r9 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r9 ? 0 : -1)) + 170, objArr15);
                        bVar.e(((String) objArr15[0]).intern());
                        b = (d + 119) % 128;
                    }
                    objArr4 = new Object[1];
                    h((KeyEvent.getMaxKeyCode() >> 16) + 18, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 51741), View.MeasureSpec.makeMeasureSpec(0, 0) + 170, objArr4);
                    if (bVar.e(((String) objArr4[0]).intern(), bArr)) {
                        d = (b + 9) % 128;
                        Object[] objArr16 = new Object[1];
                        h(19 - (ViewConfiguration.getZoomControlsTimeout() > r9 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r9 ? 0 : -1)), (char) (Gravity.getAbsoluteGravity(0, 0) + 51741), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 170, objArr16);
                        symmetricKeyE = bVar.a(((String) objArr16[0]).intern());
                    }
                }
                if (symmetricKeyE == null) {
                    d = (b + 47) % 128;
                    symmetricKeyE = m.a().e(encryptionAlgorithm, bArr);
                }
                e eVar2 = new e(hVar, context);
                Intrinsics.checkNotNullExpressionValue(symmetricKeyE, ResidentOffersDataFactory.EMPTY_STRING);
                int i311 = ((int[]) objArr2[2])[0];
                int i312 = i311 * i311;
                int i313 = -(1471030075 * i311);
                int i314 = (i312 ^ i313) + ((i312 & i313) << 1);
                int i315 = -(i311 * (-1187083289));
                int i316 = (i314 ^ i315) + ((i315 & i314) << 1);
                int i317 = (i316 ^ (-408952799)) + (((-408952799) & i316) << 1);
                int i318 = ((i317 >> 22) - 2047) / 1024;
                int i319 = (i318 ^ 1) + ((i318 & 1) << 1);
                int i49 = (i317 & i319) + (i319 | i317);
                int i410 = i317 >> 28;
                int i411 = ((i410 ^ (-31)) + ((i410 & (-31)) << 1)) / 16;
                int i412 = -(i49 ^ ((i411 ^ 1) + ((i411 & 1) << 1)));
                int i413 = (i412 & 2) + (i412 | 2);
                int i414 = i413 >> 20;
                int i415 = (((i414 | (-8191)) << 1) - (i414 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                int i416 = (i415 ^ 1) + ((i415 & 1) << 1);
                return new com.assaabloy.mobilekeys.api.internal.l.e.c(dVarC, symmetricKeyE, 0 / (((-((i416 ^ 1) + ((i416 & 1) << 1))) & i413) * 1511), eVar2);
            } catch (Exception unused) {
                throw new RuntimeException();
            }
            Object[] objArr17 = new Object[i];
            objArr17[1] = 2093572184;
            objArr17[0] = 0;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE4 == null) {
                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1293;
                int i50 = (ViewConfiguration.getScrollFriction() > r14 ? 1 : (ViewConfiguration.getScrollFriction() == r14 ? 0 : -1)) + 18;
                char c2 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                byte b10 = (byte) 0;
                byte b11 = b10;
                Object[] objArr18 = new Object[1];
                i(b10, b11, (byte) (b11 + 1), objArr18);
                String str = (String) objArr18[0];
                Class cls3 = Integer.TYPE;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, i50, c2, -753260241, false, str, new Class[]{cls3, cls3});
            }
            objArr = (Object[]) ((Method) objE4).invoke(null, objArr17);
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE5 == null) {
                int i51 = 1293 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 19;
                char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                byte b12 = (byte) 0;
                byte b13 = b12;
                Object[] objArr19 = new Object[1];
                i(b12, b13, b13, objArr19);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i51, iResolveOpacity, offsetAfter, 899096927, false, (String) objArr19[0], null);
            }
            ((Field) objE5).set(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0292  */
    /* JADX WARN: Code duplicated, block: B:54:0x0293  */
    private static void h(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i];
        int i4 = 0;
        oVar.a = 0;
        $11 = ($10 + 29) % 128;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i) {
                break;
            }
            int i10 = $10 + 33;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i11 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(e[i2 + i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        i3 = 1318219869;
                        int iCombineMeasuredStates = 1217 - View.combineMeasuredStates(i4, i4);
                        int gidForName = 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                        c3 = 3;
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        byte b2 = (byte) ($$f & 1);
                        byte b3 = (byte) (b2 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, gidForName, scrollBarSize, 1794125508, false, $$g(b2, b3, b3), new Class[]{cls2});
                    } else {
                        i3 = 1318219869;
                        c3 = 3;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i5;
                    long j2 = a;
                    Object[] objArr3 = new Object[4];
                    objArr3[c3] = Integer.valueOf(c2);
                    objArr3[r8] = Long.valueOf(j2);
                    objArr3[1] = Long.valueOf(j);
                    objArr3[i4] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE2 == null) {
                        byte b4 = (byte) i4;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 2099, 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (60986 - Color.alpha(i4)), -386512572, false, $$g(b4, b5, b5), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2387, 16 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (4679 - (ViewConfiguration.getEdgeSlop() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr5 = {Integer.valueOf(e[i2 + i5])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1217;
                    int iAxisFromString = 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                    byte b10 = (byte) ($$f & 1);
                    byte b11 = (byte) (b10 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, iAxisFromString, cIndexOf, 1794125508, false, $$g(b10, b11, b11), new Class[]{cls2});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i5), Long.valueOf(a), Integer.valueOf(c2)};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 2099, 19 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (60986 - (ViewConfiguration.getLongPressTimeout() >> 16)), -386512572, false, $$g(b12, b13, b13), new Class[]{cls, cls, cls, cls2});
                }
                jArr[i5] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2385, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 17, (char) (4678 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            i4 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i];
        oVar.a = 0;
        while (true) {
            int i12 = oVar.a;
            if (i12 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i12] = (char) jArr[i12];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - Color.green(0), AndroidCharacter.getMirror('0') - 31, (char) (Color.blue(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void i(int r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 3
            int r5 = r5 + 1
            int r7 = r7 + 97
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.o.d.$$a
            int r6 = r6 * 3
            int r6 = 4 - r6
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r5
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            r4 = r0[r6]
        L27:
            int r7 = r7 + r4
            int r6 = r6 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.o.d.i(int, short, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{87, 87, 8, -84};
        $$b = 70;
    }

    static void init$1() {
        $$d = new byte[]{39, 58, 106, -76, -17, -3, 58, -56, -23, -5, 13, -5, -6, -15, -8, -15, 70, -74, 9, -15, -9, 64, -58, 48, -57, 47, -80, 80, -69};
        $$e = 139;
    }

    static void init$2() {
        $$c = new byte[]{54, -75, 23, 102};
        $$f = 207;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void j(int r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 25
            int r6 = 26 - r6
            int r8 = r8 * 25
            int r8 = r8 + 4
            int r7 = r7 * 2
            int r7 = r7 + 97
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.o.d.$$d
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r8]
        L28:
            int r3 = -r3
            int r8 = r8 + 1
            int r7 = r7 + r3
            int r7 = r7 + (-5)
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.o.d.j(int, byte, int, java.lang.Object[]):void");
    }

    private static void k(int[] iArr, int i, Object[] objArr) throws Throwable {
        n nVar = new n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = c;
        int i3 = 43;
        Class cls = Integer.TYPE;
        int i4 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        byte b3 = (byte) i4;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2217 - (Process.myPid() >> 22), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 21, (char) Color.red(i4), -1131886286, false, $$g(b2, b3, b3), new Class[]{cls});
                    }
                    iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i5++;
                    i2 = i2;
                    i4 = i4;
                    i3 = 43;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        }
        int i10 = i2;
        int i11 = i4;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = c;
        int i12 = 16;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = i11;
            while (i13 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i13])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                if (objE2 == null) {
                    byte b4 = (byte) i11;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(((byte) KeyEvent.getModifierMetaStateMask()) + 2218, 20 - (ViewConfiguration.getPressedStateDuration() >> i12), (char) (ExpandableListView.getPackedPositionForGroup(i11) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i11) == 0L ? 0 : -1)), -1131886286, false, $$g((byte) 43, b4, b4), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i13++;
                i12 = i12;
                cArr = cArr;
                iArr5 = iArr5;
                i11 = 0;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        int i14 = i12;
        char c2 = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i16 = iArr[i15];
            char c3 = (char) (i16 >> 16);
            cArr3[c2] = c3;
            char c4 = (char) i16;
            char c5 = 1;
            cArr3[1] = c4;
            char c10 = (char) (iArr[i15 + 1] >> 16);
            cArr3[i10] = c10;
            char c11 = (char) iArr[i15 + 1];
            cArr3[3] = c11;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c10 << 16) + c11;
            n.a(iArr4);
            int i17 = 0;
            while (i17 < i14) {
                int i18 = nVar.e ^ iArr4[i17];
                nVar.e = i18;
                int iD = n.d(i18);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i10] = nVar;
                objArr4[c5] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 18, (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), -1545368315, false, $$g((byte) 45, b5, b5), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i17++;
                c5 = c5;
                i14 = 16;
            }
            char c12 = c5;
            int i19 = nVar.e;
            int i20 = nVar.b;
            nVar.e = i20;
            nVar.b = i19;
            i14 = 16;
            int i21 = i19 ^ iArr4[16];
            nVar.b = i21;
            int i22 = i20 ^ iArr4[17];
            nVar.e = i22;
            cArr3[0] = (char) (i22 >>> 16);
            cArr3[c12] = (char) i22;
            cArr3[i10] = (char) (i21 >>> 16);
            cArr3[3] = (char) i21;
            n.a(iArr4);
            int i23 = nVar.d;
            cArr2[i23 * 2] = cArr3[0];
            cArr2[(i23 * 2) + 1] = cArr3[c12];
            cArr2[(i23 * 2) + 2] = cArr3[i10];
            cArr2[(i23 * 2) + 3] = cArr3[3];
            int i24 = i10;
            Object[] objArr5 = new Object[i24];
            objArr5[c12] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                byte b10 = (byte) 0;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1247 - AndroidCharacter.getMirror('0'), 18 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), -898472669, false, $$g((byte) 44, b10, b10), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i10 = i24;
            c2 = 0;
        }
    }

    static void e() {
        e = new char[]{54200, 21344, 53779, 20782, 53482, 22403, 54967, 22038, 54542, 21541, 56209, 23223, 55732, 22849, 55407, 24357, 57028, 24029, 56491, 23619, 50038, 16913, 41695, 8705, 41845, 8271, 41365, 9964, 42964, 9993, 42087, 9556, 43696, 11251, 43207, 10300, 43293, 62624, 29819, 62720, 30312, 63486, 28803, 61882, 28995, 61978, 29486, 64713, 32145, 65198, 32262, 65394, 30783, 63964, 31479, 64499, 31575, 58476, 25859, 59100, 26593, 57496, 24594, 57718, 25089, 58154, 27893, 60816, 28324, 60999, 28423, 59491, 27111, 60042, 27556, 60225, 21607, 54581, 22232, 55276, 20669, 53334, 20860, 53764, 21470, 56536, 23937, 56644, 24147, 57111, 22563, 55793, 23187, 56229, 23419, 50192, 17677, 50888, 18325, 49340, 16459, 49517, 16944, 50142, 19618, 52621, 19797, 52863, 20231, 51401, 18943, 51840, 19050, 52082, 13338, 46380, 14067, 47005, 12453, 45169, 12582, 45629, 13257, 48271, 15795, 48456, 15877, 33336, 739, 33688, 240, 33126, 1563, 34594, 2011, 33922, 1462, 35409, 2825, 34870, 2206, 35306, 3751, 36676, 3183, 36203, 3535, 37620, 5019, 36932, 4473, 38400, 5770, 38889, 5273, 38322, 6753, 39680, 6204, 39061, 6563, 40636, 8026, 40003, 7448, 40400, 8936, 41904, 8273, 41327, 16045, 48748, 16159, 48168, 15837, 47774, 15292, 47958, 14346, 47421, 14055, 46978, 13487, 46150, 13635, 45686, 13212, 45217};
        a = 2708482317113717780L;
    }
}
