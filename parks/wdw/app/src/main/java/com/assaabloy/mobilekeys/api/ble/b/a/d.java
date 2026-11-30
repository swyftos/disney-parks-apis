package com.assaabloy.mobilekeys.api.ble.b.a;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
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
        private static final /* synthetic */ a[] a;
        public static final a b;
        public static final a c;
        private static a d;
        private static int e;
        private static int f;
        private static int g;
        private static int h;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, int r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.a.$$a
                int r6 = r6 * 2
                int r6 = r6 + 4
                int r8 = r8 * 2
                int r8 = r8 + 102
                int r7 = r7 * 2
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2b
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                r3 = r0[r6]
                r5 = r0
                r0 = r8
                r8 = r3
                r3 = r5
            L2b:
                int r8 = -r8
                int r6 = r6 + 1
                int r8 = r8 + r0
                r0 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.$$c(short, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            h = 0;
            j = 1;
            g = 0;
            f = 1;
            d();
            Object[] objArr = new Object[1];
            i((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 7, true, "�\ufffe\u0005\ufffb\ufffa\f\u0002�", 7 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 201, objArr);
            d = new a(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            i((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 10, true, "\u0004\u0004\u0005\ufff9\u0015\ufffb\b\u0005￼\ufffb\ufff8\ufffa\ufffb\n\ufff9\ufffb", ImageFormat.getBitsPerPixel(0) + 17, ExpandableListView.getPackedPositionGroup(0L) + 203, objArr2);
            b = new a(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            i((ViewConfiguration.getScrollBarSize() >> 8) + 3, false, "\n\ufffb\ufffa\ufff7￼\n\ufffb\b\u0015\ufff9\u0005\u0004\u0004\ufffb\ufff9", 14 - ExpandableListView.getPackedPositionChild(0L), View.MeasureSpec.getMode(0) + 203, objArr3);
            c = new a(((String) objArr3[0]).intern(), 2);
            a = a();
            j = (h + 37) % 128;
        }

        private a(String str, int i) {
            super(str, i);
        }

        private static /* synthetic */ a[] a() {
            a[] aVarArr;
            int i = g + 73;
            int i2 = i % 128;
            f = i2;
            if (i % 2 == 0) {
                aVarArr = new a[5];
                aVarArr[0] = d;
                aVarArr[1] = b;
                aVarArr[5] = c;
            } else {
                aVarArr = new a[]{d, b, c};
            }
            g = (i2 + 101) % 128;
            return aVarArr;
        }

        static void d() {
            e = -2108220375;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:46:0x01b1  */
        private static void i(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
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
                $10 = ($11 + 119) % 128;
                char c2 = charArray[i5];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr[i5] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(e)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1275;
                        int keyRepeatTimeout = 19 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                        byte b2 = (byte) 0;
                        i4 = 224540892;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, keyRepeatTimeout, cLastIndexOf, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i4 = 224540892;
                    }
                    cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 1161, 19 - Color.argb(0, 0, 0, 0), (char) (4787 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), -1425669691, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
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
                $10 = ($11 + 45) % 128;
            }
            if (z) {
                int i12 = $10 + 85;
                $11 = i12 % 128;
                int i13 = i12 % 2;
                char[] cArr3 = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i14 = mVar.d;
                    if (i14 >= i2) {
                        break;
                    }
                    int i15 = $11 + 3;
                    $10 = i15 % 128;
                    if (i15 % 2 != 0) {
                        cArr3[i14] = cArr[(i2 % i14) >> 1];
                        Object[] objArr4 = {mVar, mVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 19 - (ViewConfiguration.getTapTimeout() >> 16), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 4787), -1425669691, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } else {
                        cArr3[i14] = cArr[(i2 - i14) - 1];
                        Object[] objArr5 = {mVar, mVar};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE4 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 19 - (ViewConfiguration.getTapTimeout() >> 16), (char) (4785 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1425669691, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                }
                cArr = cArr3;
            }
            objArr[0] = new String(cArr);
        }

        static void init$0() {
            $$a = new byte[]{38, SeosApduFactory.INS_GET_DATA, -39, 62};
            $$b = 215;
        }

        public static a valueOf(String str) {
            int i = f + 9;
            g = i % 128;
            if (i % 2 == 0) {
                return (a) Enum.valueOf(a.class, str);
            }
            Enum.valueOf(a.class, str);
            throw null;
        }

        public static a[] values() throws CloneNotSupportedException {
            int i = f + 63;
            g = i % 128;
            if (i % 2 == 0) {
                return (a[]) a.clone();
            }
            a.clone();
            throw null;
        }
    }

    boolean autoConnect();

    int getApduFragmentTimeout();

    int getApduTimeout();

    int getConnectionPriority();

    int getConnectionTimeout();

    int getDisconnectionTimeout();

    byte[] getEotPayload();

    int physicalFlags();

    boolean shouldNegotiateMtu();

    int transportFlags();
}
