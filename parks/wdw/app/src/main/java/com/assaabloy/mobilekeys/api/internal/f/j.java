package com.assaabloy.mobilekeys.api.internal.f;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public interface j {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final a a;
        private static int b;
        private static a c;
        private static final /* synthetic */ a[] d;
        private static long e;
        private static int g;
        private static int h;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, short r8) {
            /*
                int r7 = r7 * 4
                int r7 = r7 + 4
                int r6 = r6 * 57
                int r6 = 122 - r6
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.f.j.a.$$a
                int r8 = r8 * 2
                int r8 = r8 + 1
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2c
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                r4 = r0[r7]
                r5 = r0
                r0 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L2c:
                int r7 = -r7
                int r6 = r6 + r7
                int r7 = r0 + 1
                r0 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.f.j.a.$$c(short, byte, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            j = 0;
            g = 1;
            b = 0;
            h = 1;
            b();
            Object[] objArr = new Object[1];
            f("鲝⨇\uf1ab뽇", (ViewConfiguration.getFadingEdgeLength() >> 16) + 46747, objArr);
            a = new a(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            f("鲀ꑂ\ued18㛒羃蝋젟ᇴ", 14533 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr2);
            c = new a(((String) objArr2[0]).intern(), 1);
            d = d();
            j = (g + 115) % 128;
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void b() {
            e = 4934055746222091014L;
        }

        private static /* synthetic */ a[] d() {
            a[] aVarArr;
            int i = h;
            int i2 = i + 71;
            b = i2 % 128;
            if (i2 % 2 != 0) {
                aVarArr = new a[3];
                aVarArr[0] = a;
                aVarArr[1] = c;
            } else {
                aVarArr = new a[]{a, c};
            }
            int i3 = i + 57;
            b = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 56 / 0;
            }
            return aVarArr;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0158  */
        /* JADX WARN: Code duplicated, block: B:35:0x0159  */
        private static void f(String str, int i, Object[] objArr) throws Throwable {
            Throwable cause;
            int i2;
            int i3 = $11 + 47;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.j jVar = new com.e.b.j();
            jVar.c = i;
            int length = charArray.length;
            long[] jArr = new long[length];
            int i4 = 0;
            jVar.d = 0;
            while (true) {
                int i5 = jVar.d;
                if (i5 >= charArray.length) {
                    break;
                }
                $11 = ($10 + 43) % 128;
                char c2 = charArray[i5];
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = jVar;
                    objArr2[1] = jVar;
                    objArr2[i4] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        i2 = -1500649909;
                        byte b2 = (byte) i4;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4), 19 - (TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 699471353, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                    } else {
                        i2 = -1500649909;
                    }
                    jArr[i5] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (e ^ (-7096014240360990763L));
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = jVar;
                    objArr3[i4] = jVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                    if (objE2 == null) {
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 976;
                        int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                        char keyRepeatDelay = (char) (8784 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                        byte b4 = (byte) ($$b & 1);
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, iLastIndexOf, keyRepeatDelay, 15327058, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i4 = i4;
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
            jVar.d = i4;
            while (true) {
                int i10 = jVar.d;
                if (i10 >= charArray.length) {
                    objArr[0] = new String(cArr);
                    return;
                }
                $10 = ($11 + 119) % 128;
                cArr[i10] = (char) jArr[i10];
                Object[] objArr4 = {jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 976;
                    int iAlpha = Color.alpha(0) + 19;
                    char cMyPid = (char) (8784 - (Process.myPid() >> 22));
                    byte b10 = (byte) ($$b & 1);
                    byte b11 = (byte) (b10 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iAlpha, cMyPid, 15327058, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        }

        static void init$0() {
            $$a = new byte[]{11, -103, 88, 68};
            $$b = 15;
        }

        public static a valueOf(String str) {
            int i = h + 103;
            b = i % 128;
            int i2 = i % 2;
            a aVar = (a) Enum.valueOf(a.class, str);
            if (i2 != 0) {
                int i3 = 82 / 0;
            }
            int i4 = b + 105;
            h = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 69 / 0;
            }
            return aVar;
        }

        public static a[] values() {
            h = (b + 33) % 128;
            a[] aVarArr = (a[]) d.clone();
            b = (h + 89) % 128;
            return aVarArr;
        }
    }
}
