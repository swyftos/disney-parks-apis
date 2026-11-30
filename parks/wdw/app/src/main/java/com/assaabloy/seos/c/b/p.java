package com.assaabloy.seos.c.b;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class p implements z {
    private static int c = 0;
    private static int d = 1;

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) {
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c();
        int i = c;
        d = ((-2) - (((i & 4) + (i | 4)) ^ (-1))) % 128;
        return cVar;
    }

    public static class d implements ac<p> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static int d;
        private static char e;
        private static int h;

        /* JADX WARN: Code duplicated, block: B:10:0x002a  */
        /* JADX WARN: Code duplicated, block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r5, short r6, byte r7) {
            /*
                byte[] r0 = com.assaabloy.seos.c.b.p.d.$$c
                int r6 = r6 * 2
                int r6 = 1 - r6
                int r5 = r5 * 2
                int r5 = 3 - r5
                int r7 = r7 * 3
                int r7 = 114 - r7
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L17
                r7 = r5
                r4 = r6
                r3 = r2
                goto L2c
            L17:
                r3 = r7
                r7 = r5
                r5 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r5
                int r7 = r7 + 1
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L2a
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L2a:
                r4 = r0[r7]
            L2c:
                int r4 = -r4
                int r5 = r5 + r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.p.d.$$e(byte, short, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            h = 1;
            b = (char) 39498;
            c = (char) 21383;
            a = (char) 24768;
            e = (char) 21293;
        }

        private static p a() {
            p pVar = new p();
            d = (h + 121) % 128;
            return pVar;
        }

        private static void f(String str, int i, Object[] objArr) throws Throwable {
            $11 = ($10 + 77) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr = new char[charArray.length];
            int i2 = 0;
            kVar.c = 0;
            int i3 = 2;
            char[] cArr2 = new char[2];
            while (true) {
                int i4 = kVar.c;
                if (i4 >= charArray.length) {
                    objArr[0] = new String(cArr, 0, i);
                    return;
                }
                int i5 = $11 + 83;
                $10 = i5 % 128;
                int i10 = 58224;
                char c2 = 1;
                if (i5 % i3 != 0) {
                    cArr2[i2] = charArray[i4];
                    cArr2[i2] = charArray[i2];
                } else {
                    cArr2[i2] = charArray[i4];
                    cArr2[1] = charArray[i4 + 1];
                }
                int i11 = i2;
                while (i11 < 16) {
                    char c3 = cArr2[c2];
                    char c4 = cArr2[i2];
                    char c5 = c2;
                    int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                    int i13 = c4 >>> 5;
                    int i14 = i3;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(e);
                        objArr2[i14] = Integer.valueOf(i13);
                        objArr2[c5] = Integer.valueOf(i12);
                        objArr2[i2] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i2;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (ViewConfiguration.getLongPressTimeout() >> 16), 19 - Color.red(i2), (char) (36922 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr2[c5] = cCharValue;
                        char c10 = cArr2[i2];
                        int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                        int i16 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(c);
                        objArr3[i14] = Integer.valueOf(i16);
                        objArr3[c5] = Integer.valueOf(i15);
                        objArr3[i2] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            byte b4 = (byte) i2;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 2002, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (Color.alpha(i2) + 36921), -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10 -= 40503;
                        i11++;
                        c2 = c5;
                        i3 = i14;
                        i2 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i17 = i3;
                char c11 = c2;
                int i18 = kVar.c;
                cArr[i18] = cArr2[0];
                cArr[i18 + 1] = cArr2[c11];
                Object[] objArr4 = new Object[i17];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(874 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 52122), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i3 = i17;
                i2 = 0;
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(byte r6, short r7, int r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 4
                int r7 = 4 - r7
                byte[] r0 = com.assaabloy.seos.c.b.p.d.$$a
                int r8 = 100 - r8
                int r6 = r6 * 4
                int r1 = 1 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                int r6 = 0 - r6
                if (r0 != 0) goto L17
                r4 = r6
                r8 = r7
                r3 = r2
                goto L2f
            L17:
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r6) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L28:
                int r3 = r3 + 1
                r4 = r0[r8]
                r5 = r8
                r8 = r7
                r7 = r5
            L2f:
                int r7 = r7 + 1
                int r8 = r8 + r4
                r5 = r8
                r8 = r7
                r7 = r5
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.p.d.g(byte, short, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{88, -42, SeosApduFactory.INS_GET_DATA, 62};
            $$b = 148;
        }

        static void init$1() {
            $$c = new byte[]{53, -94, -48, SeosApduFactory.INS_CORE_ADMINISTRATION};
            $$d = 129;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            int i = h + 15;
            d = i % 128;
            if (i % 2 != 0) {
                bVar.l();
                throw null;
            }
            if (bVar.l()) {
                int i2 = h + 49;
                d = i2 % 128;
                if (i2 % 2 == 0 ? bVar.c() == -26 : bVar.c() == 32) {
                    if (bVar.b() == 0) {
                        h = (d + 115) % 128;
                        return true;
                    }
                }
            }
            int i3 = h + 125;
            d = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            p pVarA;
            int i = d + 101;
            h = i % 128;
            if (i % 2 == 0) {
                pVarA = a();
                int i2 = 13 / 0;
            } else {
                pVarA = a();
            }
            h = (d + 11) % 128;
            return pVarA;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0149  */
        /* JADX WARN: Code duplicated, block: B:35:0x028c  */
        /* JADX WARN: Code duplicated, block: B:37:0x0292  */
        /* JADX WARN: Code duplicated, block: B:46:0x02f0 A[Catch: Exception -> 0x03ee, TRY_LEAVE, TryCatch #0 {Exception -> 0x03ee, blocks: (B:44:0x02ea, B:62:0x03f9, B:69:0x0457, B:70:0x0471, B:72:0x0477, B:73:0x0478, B:46:0x02f0, B:54:0x03b6, B:58:0x03f1, B:60:0x03f7, B:61:0x03f8, B:47:0x0306, B:49:0x0313, B:52:0x034c, B:63:0x040f, B:65:0x041c, B:68:0x0451), top: B:91:0x02ea, inners: #2, #4 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0313 A[Catch: all -> 0x0349, TryCatch #2 {all -> 0x0349, blocks: (B:47:0x0306, B:49:0x0313, B:52:0x034c), top: B:94:0x0306, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:57:0x03ee  */
        public static Object[] b(Context context, int i, int i2, int i3) throws Throwable {
            Object[] objArr;
            boolean zEquals;
            Object objE;
            int i4;
            int i5;
            int priority;
            int i10;
            int i11 = 4;
            if (context == null) {
                Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i12 = i3 + (-198335300) + (((~((-721282242) | iFreeMemory)) | (-6431204)) * (-948)) + ((~((~iFreeMemory) | (-6299842))) * (-948)) + 801516620;
                int i13 = i12 ^ (i12 << 13);
                int i14 = i13 ^ (i13 >>> 17);
                ((int[]) objArr2[3])[0] = i14 ^ (i14 << 5);
                return objArr2;
            }
            d = (h + 9) % 128;
            try {
                Object[] objArr3 = new Object[1];
                f("籷\u2fde붉嫍ꗕ\u0b31И甦Ꮇ쌶\ue825됸寈큔䋢鼺\ue5d4ꑉ\ue825됸\u2455孄娫䞱", 23 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr3);
                Class<?> cls = Class.forName(((String) objArr3[0]).intern());
                Object[] objArr4 = new Object[1];
                f("Თ㊱ꀍ휪▃㼾\udbf7갠觥᪐瑠\u180e⟱쀊㞆ᮔ펯羊", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, objArr4);
                Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
                Object[] objArr5 = new Object[1];
                f("籷\u2fde붉嫍ꗕ\u0b31И甦Ꮇ쌶\ue825됸寈큔䋢鼺㶺\udfc9㌎쏀▃㼾\udbf7갠觥᪐瑠\u180e⟱쀊㞆ᮔ펯羊", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 34, objArr5);
                Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
                Object[] objArr6 = new Object[1];
                f("랡\u0ffa䛛䅥湻\ue5ca", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 6, objArr6);
                if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                    int i15 = h + 17;
                    int i16 = i15 % 128;
                    d = i16;
                    if (i15 % 2 != 0) {
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                        int iNextInt = new Random().nextInt();
                        int i17 = ~iNextInt;
                        int i18 = i3 + (-1565040296) + ((iNextInt | 5024896) * (-859)) + (((~(iNextInt | (-2049))) | (~(5024896 | i17))) * 859) + (((~((-722688549) | i17)) | 722686500) * 859);
                        int i19 = (i18 << 13) ^ i18;
                        int i20 = i19 ^ (i19 >>> 17);
                        ((int[]) objArr[3])[0] = i20 ^ (i20 << 5);
                    } else {
                        h = (i16 + 119) % 128;
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                        int i21 = i3 + 1645299664 + (((~((-274728998) | i)) | (~((~i) | 452984447))) * (-318)) + (((~(409685629 | i)) | 43298818) * (-318)) + (((~((-409685630) | i)) | (-318027816)) * 318) + 16;
                        int i22 = (i21 << 13) ^ i21;
                        int i23 = i22 ^ (i22 >>> 17);
                    }
                } else {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int iNextInt2 = new Random().nextInt();
                    int i110 = ~iNextInt2;
                    int i111 = i3 + (-1565040296) + ((iNextInt2 | 5024896) * (-859)) + (((~(iNextInt2 | (-2049))) | (~(5024896 | i110))) * 859) + (((~((-722688549) | i110)) | 722686500) * 859);
                    int i112 = (i111 << 13) ^ i111;
                    int i24 = i112 ^ (i112 >>> 17);
                    ((int[]) objArr[3])[0] = i24 ^ (i24 << 5);
                }
                if (((int[]) objArr[1])[0] != i) {
                    return objArr;
                }
                try {
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1423865670);
                    if (objE2 == null) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1796;
                        int i25 = 21 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        Object[] objArr7 = new Object[1];
                        g(b2, b3, (byte) (b3 + 1), objArr7);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, i25, cIndexOf, -222671265, false, (String) objArr7[0], new Class[0]);
                    }
                    Set set = (Set) ((Method) objE2).invoke(null, null);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1759989526);
                    if (objE3 == null) {
                        int iRed = 1796 - Color.red(0);
                        int maximumFlingVelocity = 20 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        Object[] objArr8 = new Object[1];
                        g(b4, b5, (byte) (b5 + 2), objArr8);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, maximumFlingVelocity, touchSlop, 830245363, false, (String) objArr8[0], null);
                    }
                    if (!set.contains(((Field) objE3).get(null))) {
                        h = (d + 17) % 128;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                        if (objE4 == null) {
                            int defaultSize = View.getDefaultSize(0, 0) + 1796;
                            int iAlpha = Color.alpha(0) + 20;
                            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            Object[] objArr9 = new Object[1];
                            g(b10, b11, b11, objArr9);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, iAlpha, edgeSlop, 827385589, false, (String) objArr9[0], null);
                        }
                        if (set.contains(((Field) objE4).get(null))) {
                            if (Build.VERSION.SDK_INT == 30) {
                                Object[] objArr10 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                                int i26 = ~i;
                                int i27 = i3 + (-927560732) + (((~(324345374 | i26)) | 134930560) * 184) + ((i | 55907864) * (-184)) + ((~((-403368071) | i26)) * 184);
                                int i28 = i27 ^ (i27 << 13);
                                int i29 = i28 ^ (i28 >>> 17);
                                return objArr10;
                            }
                        }
                    } else if (Build.VERSION.SDK_INT == 30) {
                        Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[]{i29 ^ (i29 << 5)}};
                        int i210 = ~i;
                        int i211 = i3 + (-927560732) + (((~(324345374 | i210)) | 134930560) * 184) + ((i | 55907864) * (-184)) + ((~((-403368071) | i210)) * 184);
                        int i212 = i211 ^ (i211 << 13);
                        int i213 = i212 ^ (i212 >>> 17);
                        return objArr11;
                    }
                    if ((i2 & 32) == 0) {
                        int i30 = h + 83;
                        d = i30 % 128;
                        if (i30 % 2 != 0) {
                            Object[] objArr12 = new Object[1];
                            f("ꕠ噎┑ᚐز洠칥롛\ue83a㋜\ud88b酾霑薗㴠莍꼃䶬䊦쩬샤㖗旗ꐘᷓ阉뽪㾗", View.resolveSizeAndState(0, 0, 0) + 28, objArr12);
                            try {
                                Object[] objArr13 = {((String) objArr12[0]).intern()};
                                objE = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                if (objE == null) {
                                    int mode = View.MeasureSpec.getMode(0) + 2099;
                                    int i31 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                    char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(0L) + 60986);
                                    byte b12 = (byte) 0;
                                    byte b13 = b12;
                                    Object[] objArr14 = new Object[1];
                                    g(b12, b13, (byte) (b13 + 1), objArr14);
                                    objE = com.assaabloy.mobilekeys.api.internal.e.a(mode, i31, packedPositionGroup, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE).invoke(null, objArr13)).longValue();
                                long j = -78181671;
                                long j2 = -1;
                                long j3 = j ^ j2;
                                long j4 = (jLongValue | ((long) i)) ^ j2;
                                long j5 = (((long) (-109)) * j) + (((long) 111) * jLongValue) + (((long) (-220)) * (j3 | j4)) + (((long) 220) * (((j | jLongValue) ^ j2) | j4)) + (((long) 110) * ((((jLongValue ^ j2) | j) ^ j2) | ((j3 | jLongValue) ^ j2))) + ((long) 986716119);
                                int i32 = ~(1893848037 | i);
                                i4 = ((int) (j5 >> 32)) & ((((-2004115606) + ((456621626 | i32) * (-220))) + ((i32 | 186002458) * 220)) - 1446950464);
                                i5 = (int) j5;
                                priority = Thread.currentThread().getPriority();
                                i10 = ~priority;
                                if ((i4 | (i5 & (47408329 + ((2052783807 | priority) * (-676)) + (((~(441998997 | i10)) | (-2052783808)) * 676) + (((~(priority | (-1610784811))) | (~(i10 | 1879225407)) | 173558400) * 676)))) == 1) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        } else {
                            try {
                                if (Build.VERSION.SDK_INT > 33) {
                                    Object[] objArr15 = new Object[1];
                                    f("ꕠ噎┑ᚐز洠칥롛\ue83a㋜\ud88b酾霑薗㴠莍꼃䶬䊦쩬샤㖗旗ꐘᷓ阉뽪㾗", View.resolveSizeAndState(0, 0, 0) + 28, objArr15);
                                    Object[] objArr16 = {((String) objArr15[0]).intern()};
                                    objE = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                    if (objE == null) {
                                        int mode2 = View.MeasureSpec.getMode(0) + 2099;
                                        int i33 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                        char packedPositionGroup2 = (char) (ExpandableListView.getPackedPositionGroup(0L) + 60986);
                                        byte b14 = (byte) 0;
                                        byte b15 = b14;
                                        Object[] objArr17 = new Object[1];
                                        g(b14, b15, (byte) (b15 + 1), objArr17);
                                        objE = com.assaabloy.mobilekeys.api.internal.e.a(mode2, i33, packedPositionGroup2, -2008793813, false, (String) objArr17[0], new Class[]{String.class});
                                    }
                                    long jLongValue2 = ((Long) ((Method) objE).invoke(null, objArr16)).longValue();
                                    long j10 = -78181671;
                                    long j11 = -1;
                                    long j12 = j10 ^ j11;
                                    long j13 = (jLongValue2 | ((long) i)) ^ j11;
                                    long j14 = (((long) (-109)) * j10) + (((long) 111) * jLongValue2) + (((long) (-220)) * (j12 | j13)) + (((long) 220) * (((j10 | jLongValue2) ^ j11) | j13)) + (((long) 110) * ((((jLongValue2 ^ j11) | j10) ^ j11) | ((j12 | jLongValue2) ^ j11))) + ((long) 986716119);
                                    int i34 = ~(1893848037 | i);
                                    i4 = ((int) (j14 >> 32)) & ((((-2004115606) + ((456621626 | i34) * (-220))) + ((i34 | 186002458) * 220)) - 1446950464);
                                    i5 = (int) j14;
                                    priority = Thread.currentThread().getPriority();
                                    i10 = ~priority;
                                    if ((i4 | (i5 & (47408329 + ((2052783807 | priority) * (-676)) + (((~(441998997 | i10)) | (-2052783808)) * 676) + (((~(priority | (-1610784811))) | (~(i10 | 1879225407)) | 173558400) * 676)))) == 1) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else {
                                    Object[] objArr18 = new Object[1];
                                    f("ᩛ⯩瑩甸꼃䶬䊦쩬샤㖗旗ꐘ\uf7da⿌", 13 - Drawable.resolveOpacity(0, 0), objArr18);
                                    try {
                                        Object[] objArr19 = {((String) objArr18[0]).intern()};
                                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                        if (objE5 == null) {
                                            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 976;
                                            int i35 = 20 - (ViewConfiguration.getZoomControlsTimeout() > r12 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r12 ? 0 : -1));
                                            char mirror = (char) (AndroidCharacter.getMirror('0') + 8736);
                                            byte b16 = (byte) 0;
                                            byte b17 = b16;
                                            Object[] objArr20 = new Object[1];
                                            g(b16, b17, (byte) (b17 + 2), objArr20);
                                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, i35, mirror, 396302935, false, (String) objArr20[0], new Class[]{String.class});
                                        }
                                        Object objInvoke2 = ((Method) objE5).invoke(null, objArr19);
                                        Object[] objArr21 = new Object[1];
                                        f("\uee44ﺖ", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1, objArr21);
                                        zEquals = objInvoke2.equals(((String) objArr21[0]).intern());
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
                        }
                        if (zEquals) {
                            d = (h + 93) % 128;
                            Object[] objArr22 = {new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                            int i36 = ~i;
                            int i37 = i3 + (-325848764) + (((~((-427651831) | i36)) | (-300061615) | (~(427651830 | i))) * (-564)) + ((~(i | (-8552713))) * 1128) + (((~(i36 | (-300061615))) | (-436204543)) * 564) + 16;
                            int i38 = i37 ^ (i37 << 13);
                            int i39 = i38 ^ (i38 >>> 17);
                            return objArr22;
                        }
                        i11 = 4;
                    }
                    Object[] objArr23 = new Object[i11];
                    objArr23[0] = new int[]{i};
                    objArr23[1] = new int[]{i};
                    objArr23[r3] = new int[1];
                    objArr23[r4] = null;
                    int i40 = ~Process.myTid();
                    int i41 = i3 + (-1604820796) + (((-570937667) | i40) * 184) + (((~(i40 | 148384957)) | (-710931803)) * 184);
                    int i42 = i41 ^ (i41 << 13);
                    int i43 = i42 ^ (i42 >>> 17);
                    ((int[]) objArr23[r3])[0] = i43 ^ (i43 << 5);
                    return objArr23;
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
    }
}
