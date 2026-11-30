package com.assaabloy.mobilekeys.api.internal.q.e;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public interface d {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.q.e.d$d, reason: collision with other inner class name */
    public static final class EnumC0104d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final EnumC0104d a;
        private static long b;
        public static final EnumC0104d c;
        public static final EnumC0104d d;
        private static final /* synthetic */ EnumC0104d[] e;
        private static int f;
        private static int g;
        private static char h;
        private static int i;
        private static int j;
        private static int o;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, byte r7, int r8) {
            /*
                int r6 = r6 * 4
                int r6 = 4 - r6
                int r7 = r7 * 4
                int r7 = 1 - r7
                int r8 = r8 + 112
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.$$a
                byte[] r1 = new byte[r7]
                r2 = 0
                r3 = r8
                if (r0 != 0) goto L15
                r4 = r2
                r8 = r6
                goto L27
            L15:
                r8 = r6
                r6 = r3
                r3 = r2
            L18:
                int r4 = r3 + 1
                byte r5 = (byte) r6
                r1[r3] = r5
                if (r4 != r7) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                r3 = r0[r8]
            L27:
                int r3 = -r3
                int r6 = r6 + r3
                int r8 = r8 + 1
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.$$c(int, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            f = 0;
            o = 1;
            j = 0;
            i = 1;
            a();
            Object[] objArr = new Object[1];
            k((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 339621857, "띃ᤏ僇宷", "飙姀砱횻꤀㋌∡", (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), "\ue2c3㸷鐔\ued4a", objArr);
            c = new EnumC0104d(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            k(View.resolveSizeAndState(0, 0, 0), "띃ᤏ僇宷", "痻쯩", (char) (13240 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), "ៃᱷ뢺ﰳ", objArr2);
            d = new EnumC0104d(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            k(1218847341 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), "띃ᤏ僇宷", "໕鉛͊厌享", (char) (12127 - Color.red(0)), "溑꘢彈訯", objArr3);
            a = new EnumC0104d(((String) objArr3[0]).intern(), 2);
            e = d();
            o = (f + 67) % 128;
        }

        private EnumC0104d(String str, int i2) {
            super(str, i2);
        }

        static void a() {
            b = -2158504773708752188L;
            g = 739601799;
            h = (char) 28039;
        }

        private static final /* synthetic */ EnumC0104d[] d() {
            int i2 = j + 107;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                return new EnumC0104d[]{c, d, a};
            }
            EnumC0104d[] enumC0104dArr = new EnumC0104d[2];
            enumC0104dArr[0] = c;
            enumC0104dArr[1] = d;
            enumC0104dArr[2] = a;
            return enumC0104dArr;
        }

        static void init$0() {
            $$a = new byte[]{15, -17, 118, -113};
            $$b = 33;
        }

        private static void k(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            int i3 = 2;
            Object obj = null;
            if (str3 != null) {
                int i4 = $10 + 93;
                $11 = i4 % 128;
                if (i4 % 2 == 0) {
                    str3.toCharArray();
                    throw null;
                }
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
            if (str != null) {
                $10 = ($11 + 49) % 128;
                charArray2 = str.toCharArray();
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            h hVar = new h();
            int length = cArr.length;
            char[] cArr3 = new char[length];
            int length2 = cArr2.length;
            char[] cArr4 = new char[length2];
            int i5 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(cArr2, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            cArr4[2] = (char) (cArr4[2] + ((char) i2));
            int length3 = charArray3.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $10 = ($11 + 87) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(839 - ((byte) KeyEvent.getModifierMetaStateMask()), 16 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (((Process.getThreadPriority(i5) + 20) >> 6) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i5;
                        byte b3 = b2;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 1199, (ViewConfiguration.getTapTimeout() >> 16) + 18, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1884845281, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                    int i10 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i10);
                    objArr4[i5] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b4 = (byte) i5;
                        byte b5 = b4;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - Color.blue(i5), (Process.myPid() >> 22) + 20, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -668933860, false, $$c(b4, b5, b5), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i11 = cArr3[iIntValue2] * 32718;
                    int i12 = i3;
                    Object[] objArr5 = new Object[i12];
                    objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                    objArr5[0] = Integer.valueOf(i11);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - View.MeasureSpec.getSize(0), (KeyEvent.getMaxKeyCode() >> 16) + 20, (char) Color.blue(0), 1325999519, false, $$c(b10, b11, (byte) (b11 | 9)), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr3[iIntValue2] = c3;
                    int i13 = hVar.d;
                    cArr5[i13] = (char) (((((long) (c3 ^ charArray3[i13])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) g) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) h) ^ (-5063132714524906105L)))));
                    hVar.d = i13 + 1;
                    $11 = ($10 + 85) % 128;
                    obj = null;
                    i3 = i12;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr5);
        }

        public static EnumC0104d valueOf(String str) {
            i = (j + 39) % 128;
            EnumC0104d enumC0104d = (EnumC0104d) Enum.valueOf(EnumC0104d.class, str);
            int i2 = i + 85;
            j = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 72 / 0;
            }
            return enumC0104d;
        }

        public static EnumC0104d[] values() {
            int i2 = i + 67;
            j = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            EnumC0104d[] enumC0104dArr = (EnumC0104d[]) e.clone();
            j = (i + 11) % 128;
            return enumC0104dArr;
        }
    }

    @NotNull
    EnumC0104d b() throws ApiException;
}
