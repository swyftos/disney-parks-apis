package com.assaabloy.mobilekeys.api.analytics.c.j;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public interface d {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final a a;
        private static a b;
        private static a c;
        public static final a d;
        private static final /* synthetic */ a[] e;
        private static int f;
        private static int g;
        private static int h;
        private static int i;
        private static long j;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, byte r7, int r8) {
            /*
                int r8 = r8 + 4
                int r6 = r6 * 57
                int r6 = r6 + 65
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.j.d.a.$$a
                int r7 = r7 * 3
                int r7 = 1 - r7
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L16
                r6 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2d
            L16:
                r3 = r2
            L17:
                int r8 = r8 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2d:
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.j.d.a.$$c(int, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            i = 1;
            h = 0;
            f = 1;
            a();
            Object[] objArr = new Object[1];
            k("㼈혁\ued0d", 59658 - ImageFormat.getBitsPerPixel(0), objArr);
            d = new a(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            k("㼟擕袶Ɽ", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 23508, objArr2);
            a = new a(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            k("㼟炿ꁑ", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 20389, objArr3);
            b = new a(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            k("㼋圉\uef05܃鼗㜅", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 26627, objArr4);
            c = new a(((String) objArr4[0]).intern(), 3);
            e = d();
            int i2 = g + 101;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 74 / 0;
            }
        }

        private a(String str, int i2) {
            super(str, i2);
        }

        static void a() {
            j = 5866683327711299738L;
        }

        private static final /* synthetic */ a[] d() {
            int i2 = (f + 25) % 128;
            h = i2;
            a[] aVarArr = {d, a, b, c};
            int i3 = i2 + 31;
            f = i3 % 128;
            if (i3 % 2 != 0) {
                return aVarArr;
            }
            throw null;
        }

        static void init$0() {
            $$a = new byte[]{15, 7, -128, -1};
            $$b = 254;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x019d  */
        /* JADX WARN: Code duplicated, block: B:41:0x019e  */
        private static void k(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            int i3;
            if (str != null) {
                charArray = str.toCharArray();
                $10 = ($11 + 77) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            j jVar = new j();
            jVar.c = i2;
            int length = cArr.length;
            long[] jArr = new long[length];
            jVar.d = 0;
            while (true) {
                int i4 = jVar.d;
                if (i4 >= cArr.length) {
                    break;
                }
                $10 = ($11 + 67) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i4]), jVar, jVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        int iMakeMeasureSpec = 1236 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        int mode = View.MeasureSpec.getMode(0) + 19;
                        char defaultSize = (char) View.getDefaultSize(0, 0);
                        i3 = -1500649909;
                        byte b2 = $$a[3];
                        byte b3 = (byte) (-b2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, mode, defaultSize, 699471353, false, $$c(b3, (byte) (b3 - 1), b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                    } else {
                        i3 = -1500649909;
                    }
                    jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (j ^ (-7096014240360990763L));
                    Object[] objArr3 = {jVar, jVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE2 == null) {
                        int iIndexOf = 975 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 19;
                        char cRed = (char) (8784 - Color.red(0));
                        byte b4 = $$a[3];
                        byte b5 = (byte) (b4 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iMakeMeasureSpec2, cRed, 15327058, false, $$c(b5, b5, b4), new Class[]{Object.class, Object.class});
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
            char[] cArr2 = new char[length];
            jVar.d = 0;
            while (true) {
                int i5 = jVar.d;
                if (i5 >= cArr.length) {
                    objArr[0] = new String(cArr2);
                    return;
                }
                int i10 = $11 + 79;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    cArr2[i5] = (char) jArr[i5];
                    Object[] objArr4 = {jVar, jVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE3 == null) {
                        int scrollDefaultDelay = 976 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int bitsPerPixel = 18 - ImageFormat.getBitsPerPixel(0);
                        char modifierMetaStateMask = (char) (8783 - ((byte) KeyEvent.getModifierMetaStateMask()));
                        byte b10 = $$a[3];
                        byte b11 = (byte) (b10 + 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, bitsPerPixel, modifierMetaStateMask, 15327058, false, $$c(b11, b11, b10), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    throw null;
                }
                cArr2[i5] = (char) jArr[i5];
                Object[] objArr5 = {jVar, jVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE4 == null) {
                    int iRgb = (-16776240) - Color.rgb(0, 0, 0);
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                    char scrollDefaultDelay2 = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 8784);
                    byte b12 = $$a[3];
                    byte b13 = (byte) (b12 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, scrollBarSize, scrollDefaultDelay2, 15327058, false, $$c(b13, b13, b12), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        }

        public static a valueOf(String str) {
            f = (h + 5) % 128;
            a aVar = (a) Enum.valueOf(a.class, str);
            f = (h + 3) % 128;
            return aVar;
        }

        public static a[] values() {
            int i2 = f + 93;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                return (a[]) e.clone();
            }
            int i3 = 67 / 0;
            return (a[]) e.clone();
        }
    }
}
