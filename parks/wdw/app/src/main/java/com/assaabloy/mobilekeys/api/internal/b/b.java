package com.assaabloy.mobilekeys.api.internal.b;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.DeviceEligibility;
import com.assaabloy.mobilekeys.api.DeviceEligibilityException;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.hce.NfcSupportHelper;
import com.assaabloy.mobilekeys.api.internal.f.c;
import com.assaabloy.mobilekeys.api.internal.r;
import com.assaabloy.mobilekeys.api.internal.statistics.ThunderhoofStatistics;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import com.e.b.o;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class b implements DeviceEligibility {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final ThunderhoofStatistics d;
    private static char[] e;
    private static int f;
    private static int g;
    private static int h;
    private static long i;
    private static int j;
    private static int n;
    private final boolean a;
    private final ThunderhoofStatistics b;
    private final boolean c;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, int r6, byte r7) {
        /*
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r5 = r5 * 4
            int r5 = 1 - r5
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.b.b.$$a
            int r7 = 111 - r7
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r5
            r7 = r6
            r3 = r2
            goto L2a
        L15:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L19:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L28
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L28:
            r4 = r0[r7]
        L2a:
            int r4 = -r4
            int r6 = r6 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.b.b.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        n = 1;
        h = 0;
        g = 1;
        d();
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
        CdmaCellLocation.convertQuartSecToDecDegrees(0);
        KeyEvent.getDeadChar(0, 0);
        d = new ThunderhoofStatistics(Collections.EMPTY_MAP, RssiSensitivity.NORMAL.name());
        int i2 = n + 71;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private b(ThunderhoofStatistics thunderhoofStatistics, boolean z, boolean z2) {
        this.b = thunderhoofStatistics;
        this.c = z;
        this.a = z2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d A[PHI: r0
  0x005d: PHI (r0v18 java.lang.String) = (r0v4 java.lang.String), (r0v24 java.lang.String) binds: [B:18:0x005a, B:10:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x008b  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e A[PHI: r0
  0x008e: PHI (r0v16 java.lang.String) = (r0v4 java.lang.String), (r0v24 java.lang.String) binds: [B:17:0x0058, B:9:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0 A[PHI: r0
  0x00c0: PHI (r0v11 java.lang.String) = (r0v4 java.lang.String), (r0v24 java.lang.String) binds: [B:16:0x0056, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f7 A[PHI: r0
  0x00f7: PHI (r0v9 java.lang.String) = (r0v4 java.lang.String), (r0v24 java.lang.String) binds: [B:15:0x0054, B:7:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0123  */
    /* JADX WARN: Code duplicated, block: B:32:0x0125 A[PHI: r0
  0x0125: PHI (r0v7 java.lang.String) = (r0v4 java.lang.String), (r0v24 java.lang.String) binds: [B:14:0x0052, B:6:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x014e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0150 A[PHI: r0
  0x0150: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v24 java.lang.String) binds: [B:13:0x0050, B:5:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x017a  */
    /* JADX WARN: Code duplicated, block: B:39:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x0197 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0198  */
    private static Region b() throws Throwable {
        String country;
        Object[] objArr;
        byte b;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        Object[] objArr5;
        Object[] objArr6;
        Region region;
        int i2;
        int i3 = h + 29;
        g = i3 % 128;
        if (i3 % 2 != 0) {
            country = Locale.getDefault().getCountry();
            int iHashCode = country.hashCode();
            if (iHashCode == 2155) {
                objArr = new Object[1];
                l(1 - View.resolveSize(0, 0), false, "\u0006\ufffb", (ViewConfiguration.getLongPressTimeout() >> 16) + 2, 109 - Gravity.getAbsoluteGravity(0, 0), objArr);
                if (country.equals(((String) objArr[0]).intern())) {
                    b = 0;
                }
                if (b == 0) {
                }
                region = Region.CN;
                i2 = h + 65;
                g = i2 % 128;
                if (i2 % 2 != 0) {
                    return region;
                }
                throw null;
            }
            if (iHashCode == 2307) {
                objArr2 = new Object[1];
                k(1 - ExpandableListView.getPackedPositionChild(0L), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1), 37 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
                if (country.equals(((String) objArr2[0]).intern())) {
                    b = 1;
                }
                if (b == 0) {
                }
                region = Region.CN;
                i2 = h + 65;
                g = i2 % 128;
                if (i2 % 2 != 0) {
                    return region;
                }
                throw null;
            }
            if (iHashCode == 2466) {
                objArr3 = new Object[1];
                l(1 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), true, "\u0001\uffff", 2 - Color.red(0), ((Process.getThreadPriority(0) + 20) >> 6) + 115, objArr3);
                if (country.equals(((String) objArr3[0]).intern())) {
                    b = 2;
                }
                if (b == 0) {
                }
                region = Region.CN;
                i2 = h + 65;
                g = i2 % 128;
                if (i2 % 2 != 0) {
                    return region;
                }
                throw null;
            }
            if (iHashCode == 48786) {
                objArr4 = new Object[1];
                l(1 - (Process.myTid() >> 22), false, "\u0002�\u0001", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2, 89 - View.MeasureSpec.getMode(0), objArr4);
                if (country.equals(((String) objArr4[0]).intern())) {
                    h = (g + 97) % 128;
                    b = 3;
                }
                if (b == 0) {
                }
                region = Region.CN;
                i2 = h + 65;
                g = i2 % 128;
                if (i2 % 2 != 0) {
                    return region;
                }
                throw null;
            }
            if (iHashCode != 50675) {
                if (iHashCode == 51638) {
                    objArr6 = new Object[1];
                    l(2 - (ViewConfiguration.getScrollDefaultDelay() >> 16), false, "\u0000\u0002\u0000", 4 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 89 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr6);
                    if (country.equals(((String) objArr6[0]).intern())) {
                        b = 5;
                    }
                }
                if (b == 0) {
                }
                region = Region.CN;
                i2 = h + 65;
                g = i2 % 128;
                if (i2 % 2 != 0) {
                    return region;
                }
                throw null;
            }
            objArr5 = new Object[1];
            l((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1, true, "\u0000\u0001\u0001", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 87, objArr5);
            if (country.equals(((String) objArr5[0]).intern())) {
                b = 4;
            }
            if (b == 0) {
            }
            region = Region.CN;
            i2 = h + 65;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return region;
            }
            throw null;
        }
        country = Locale.getDefault().getCountry();
        int iHashCode2 = country.hashCode();
        int i4 = 10 / 0;
        if (iHashCode2 == 2155) {
            objArr = new Object[1];
            l(1 - View.resolveSize(0, 0), false, "\u0006\ufffb", (ViewConfiguration.getLongPressTimeout() >> 16) + 2, 109 - Gravity.getAbsoluteGravity(0, 0), objArr);
            if (country.equals(((String) objArr[0]).intern())) {
                b = 0;
            }
            if (b == 0) {
            }
            region = Region.CN;
            i2 = h + 65;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return region;
            }
            throw null;
        }
        if (iHashCode2 == 2307) {
            objArr2 = new Object[1];
            k(1 - ExpandableListView.getPackedPositionChild(0L), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1), 37 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
            if (country.equals(((String) objArr2[0]).intern())) {
                b = 1;
            }
            if (b == 0) {
            }
            region = Region.CN;
            i2 = h + 65;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return region;
            }
            throw null;
        }
        if (iHashCode2 == 2466) {
            objArr3 = new Object[1];
            l(1 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), true, "\u0001\uffff", 2 - Color.red(0), ((Process.getThreadPriority(0) + 20) >> 6) + 115, objArr3);
            if (country.equals(((String) objArr3[0]).intern())) {
                b = 2;
            }
            if (b == 0) {
            }
            region = Region.CN;
            i2 = h + 65;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return region;
            }
            throw null;
        }
        if (iHashCode2 == 48786) {
            objArr4 = new Object[1];
            l(1 - (Process.myTid() >> 22), false, "\u0002�\u0001", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2, 89 - View.MeasureSpec.getMode(0), objArr4);
            if (country.equals(((String) objArr4[0]).intern())) {
                h = (g + 97) % 128;
                b = 3;
            }
            if (b == 0) {
            }
            region = Region.CN;
            i2 = h + 65;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return region;
            }
            throw null;
        }
        if (iHashCode2 == 50675) {
            objArr5 = new Object[1];
            l((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1, true, "\u0000\u0001\u0001", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 87, objArr5);
            if (country.equals(((String) objArr5[0]).intern())) {
                b = 4;
            }
            if (b == 0) {
            }
            region = Region.CN;
            i2 = h + 65;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return region;
            }
            throw null;
        }
        if (iHashCode2 == 51638) {
            objArr6 = new Object[1];
            l(2 - (ViewConfiguration.getScrollDefaultDelay() >> 16), false, "\u0000\u0002\u0000", 4 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 89 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr6);
            if (country.equals(((String) objArr6[0]).intern())) {
                b = 5;
            }
        }
        if (b == 0 && b != 1 && b != 2 && b != 3 && b != 4 && b != 5) {
            return Region.US;
        }
        region = Region.CN;
        i2 = h + 65;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            return region;
        }
        throw null;
        b = -1;
        if (b == 0) {
        }
        region = Region.CN;
        i2 = h + 65;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            return region;
        }
        throw null;
    }

    public static /* synthetic */ Object c(int i2, int i3, int i4, int i5, Object[] objArr, int i10, int i11) {
        int i12 = ~i2;
        int i13 = ~i5;
        int i14 = i3 | i12 | i13;
        int i15 = ~(i5 | i12);
        int i16 = (~(i12 | i13)) | (~i3);
        int i17 = i3 + i2 + i4 + ((-1537480081) * i10) + ((-1176924877) * i11);
        int i18 = i17 * i17;
        int i19 = (((-324914750) * i3) - 1179058176) + ((-1443770816) * i2) + (1588055615 * i14) + (i15 * (-1588055615)) + ((-1588055615) * i16) + (1263140864 * i4) + (1226178560 * i10) + ((-1044512768) * i11) + (1201733632 * i18);
        int i20 = (i3 * 1018573086) + 1206756779 + (i2 * 1018572224) + (i14 * (-431)) + (i15 * 431) + (i16 * 431) + (i4 * 1018572655) + (i10 * (-758184159)) + (i11 * (-595421667)) + (i18 * (-1647378432));
        return i19 + ((i20 * i20) * 1518272512) != 1 ? d(objArr) : c(objArr);
    }

    public static DeviceEligibility d(Context context) throws UnsupportedOperationException, DeviceEligibilityException {
        Region regionS = new d(context).s();
        if (regionS == null) {
            g = (h + 75) % 128;
            try {
                if (MobileKeysApi.getInstance().getMobileKeys().getEndpointInfo().isPersonalized()) {
                    int i2 = h + 77;
                    g = i2 % 128;
                    if (i2 % 2 == 0) {
                        Region region = Region.US;
                        throw null;
                    }
                    regionS = Region.US;
                }
                g = (h + 7) % 128;
            } catch (MobileKeysException | IllegalStateException unused) {
            }
        }
        if (regionS == null) {
            int i3 = g + 113;
            h = i3 % 128;
            if (i3 % 2 != 0) {
                regionS = b();
                int i4 = 96 / 0;
            } else {
                regionS = b();
            }
        }
        if (regionS == Region.US) {
            Object[] objArr = {context, new com.assaabloy.mobilekeys.api.internal.f.h((byte) 0), r.b()};
            return (DeviceEligibility) c(-1100385204, 1100385205, Thread.activeCount(), (int) Process.getStartElapsedRealtime(), objArr, (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.elapsedRealtime());
        }
        Object[] objArr2 = new Object[1];
        k(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 37, (char) View.getDefaultSize(0, 0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr2);
        throw new UnsupportedOperationException(((String) objArr2[0]).intern());
    }

    static void init$0() {
        $$a = new byte[]{19, -56, 36, 117};
        $$b = 135;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d2  */
    private static void k(int i2, char c, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c2;
        int i5;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(e[i3 + i10])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i4 = -171558535;
                    byte b = (byte) 0;
                    c2 = 1;
                    byte b2 = b;
                    i5 = 2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1218, 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 1794125508, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c2 = 1;
                    i5 = 2;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i10;
                long j3 = i;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c);
                objArr3[i5] = Long.valueOf(j3);
                objArr3[c2] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int iRed = 2099 - Color.red(0);
                    int i11 = 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    char cLastIndexOf = (char) (60985 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    String str$$c = $$c(b3, b4, b4);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, i11, cLastIndexOf, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[i5];
                objArr4[c2] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 2386, ((Process.getThreadPriority(0) + 20) >> 6) + 17, (char) (4679 - View.resolveSizeAndState(0, 0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
            int i12 = oVar.a;
            if (i12 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i13 = $11 + 115;
            $10 = i13 % 128;
            if (i13 % 2 != 0) {
                cArr[i12] = (char) jArr[i12];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 16 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (Drawable.resolveOpacity(0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                int i14 = 3 / 0;
            } else {
                cArr[i12] = (char) jArr[i12];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 2386, 18 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (View.resolveSizeAndState(0, 0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
            $11 = ($10 + 23) % 128;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x016a  */
    /* JADX WARN: Code duplicated, block: B:38:0x016b  */
    private static void l(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        if (str != null) {
            $10 = ($11 + 119) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        m mVar = new m();
        char[] cArr2 = new char[i3];
        mVar.d = 0;
        while (true) {
            int i5 = mVar.d;
            if (i5 >= i3) {
                break;
            }
            $10 = ($11 + 75) % 128;
            char c = cArr[i5];
            mVar.e = c;
            char c2 = (char) (i4 + c);
            cArr2[i5] = c2;
            try {
                Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(f)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iResolveSize = 1274 - View.resolveSize(0, 0);
                    int i10 = 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    char c3 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    byte b = (byte) 0;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, (byte) (b2 | 9));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, i10, c3, 852698796, false, str$$c, new Class[]{cls, cls});
                }
                cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1161, (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)) + 18, (char) (4786 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))), -1425669691, false, $$c(b3, b4, (byte) (b4 | 7)), new Class[]{Object.class, Object.class});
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
            $11 = ($10 + 9) % 128;
            mVar.c = i2;
            char[] cArr3 = new char[i3];
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i11 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i11, i11);
            int i12 = mVar.c;
            System.arraycopy(cArr3, i12, cArr2, 0, i3 - i12);
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = 0;
            while (true) {
                int i13 = mVar.d;
                if (i13 >= i3) {
                    break;
                }
                $10 = ($11 + 19) % 128;
                cArr4[i13] = cArr2[(i3 - i13) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), Color.rgb(0, 0, 0) + 16777235, (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 4786), -1425669691, false, $$c(b5, b10, (byte) (b10 | 7)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    @Override // com.assaabloy.mobilekeys.api.DeviceEligibility
    public final boolean bleVerified() {
        if (verifiedBleOpeningTypes().size() == OpeningType.values().length) {
            g = (h + 9) % 128;
            return true;
        }
        int i2 = h + 71;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 73 / 0;
        }
        return false;
    }

    @Override // com.assaabloy.mobilekeys.api.DeviceEligibility
    public final boolean nfcVerified() {
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return ((Boolean) c(1612669449, -1612669449, Process.myUid(), startUptimeMillis, new Object[]{this}, Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime())).booleanValue();
    }

    @Override // com.assaabloy.mobilekeys.api.DeviceEligibility
    public final RssiSensitivity recommendedRssiSensitivity() {
        int i2 = h + 71;
        g = i2 % 128;
        int i3 = i2 % 2;
        ThunderhoofStatistics thunderhoofStatistics = this.b;
        if (i3 == 0) {
            thunderhoofStatistics.rssiCompensation();
            throw null;
        }
        RssiSensitivity rssiSensitivityRssiCompensation = thunderhoofStatistics.rssiCompensation();
        g = (h + 93) % 128;
        return rssiSensitivityRssiCompensation;
    }

    @Override // com.assaabloy.mobilekeys.api.DeviceEligibility
    public final boolean supportsSeamless() {
        h = (g + 1) % 128;
        boolean zContains = verifiedBleOpeningTypes().contains(OpeningType.SEAMLESS);
        h = (g + 29) % 128;
        return zContains;
    }

    @Override // com.assaabloy.mobilekeys.api.DeviceEligibility
    public final boolean supportsTap() {
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        if (!((Boolean) c(1612669449, -1612669449, Process.myUid(), startUptimeMillis, new Object[]{this}, Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime())).booleanValue()) {
            g = (h + 97) % 128;
            if (!verifiedBleOpeningTypes().contains(OpeningType.PROXIMITY)) {
                h = (g + 1) % 128;
                return false;
            }
        }
        return true;
    }

    @Override // com.assaabloy.mobilekeys.api.DeviceEligibility
    public final boolean supportsTwistAndGo() throws Throwable {
        int i2 = h + 29;
        g = i2 % 128;
        int i3 = i2 % 2;
        Set<OpeningType> setVerifiedBleOpeningTypes = verifiedBleOpeningTypes();
        if (i3 != 0) {
            return setVerifiedBleOpeningTypes.contains(OpeningType.MOTION);
        }
        setVerifiedBleOpeningTypes.contains(OpeningType.MOTION);
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.DeviceEligibility
    public final Set<OpeningType> verifiedBleOpeningTypes() throws Throwable {
        Set<OpeningType> set = Collections.EMPTY_SET;
        int i2 = (g + 93) % 128;
        h = i2;
        if (!this.c) {
            int i3 = i2 + 47;
            int i4 = i3 % 128;
            g = i4;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i5 = i4 + 25;
            h = i5 % 128;
            if (i5 % 2 == 0) {
                return set;
            }
            throw null;
        }
        HashSet hashSet = new HashSet();
        OpeningType[] openingTypeArrValues = OpeningType.values();
        int length = openingTypeArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = g + 27;
            h = i11 % 128;
            if (i11 % 2 != 0) {
                this.b.supportsOpeningType(openingTypeArrValues[i10]);
                throw null;
            }
            OpeningType openingType = openingTypeArrValues[i10];
            if (this.b.supportsOpeningType(openingType)) {
                hashSet.add(openingType);
            }
        }
        return hashSet;
    }

    public static DeviceEligibility c(Context context) {
        b bVar = new b(d, BleSupportHelper.supportsBle(context), NfcSupportHelper.supportsNfc(context));
        h = (g + 35) % 128;
        return bVar;
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        Context context = (Context) objArr[0];
        c cVar = (c) objArr[1];
        String str = (String) objArr[2];
        boolean zSupportsBle = BleSupportHelper.supportsBle(context);
        boolean zSupportsNfc = NfcSupportHelper.supportsNfc(context);
        try {
            URL url = new URL(str);
            String protocol = url.getProtocol();
            String host = url.getHost();
            int port = url.getPort();
            StringBuilder sb = new StringBuilder();
            sb.append(url.getPath());
            sb.append(c());
            String externalForm = new URI(protocol, null, host, port, sb.toString(), null, null).toURL().toExternalForm();
            Object[] objArr2 = new Object[1];
            k(Color.green(0) + 73, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), ExpandableListView.getPackedPositionChild(0L) + 40, objArr2);
            com.assaabloy.mobilekeys.api.internal.f.a aVarD = cVar.d(externalForm, ((String) objArr2[0]).intern(), null, c.e.e, null, new HashMap());
            int i2 = g;
            h = (i2 + 3) % 128;
            int i3 = aVarD.b;
            if (i3 != 200) {
                int i4 = i2 + 49;
                h = i4 % 128;
                if (i4 % 2 == 0 ? i3 != 201 : i3 != 31904) {
                    if (i3 != 202 && i3 != 204) {
                        StringBuilder sb2 = new StringBuilder();
                        Object[] objArr3 = new Object[1];
                        l(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 25, true, "\f\u0014\u000fￆ\u000b\t\u000f\u001c\u000b\nￆ\n\u0007\u0015\u0012ￆ\u0015\u001aￆ\n\u000b\u0012\u000f\u0007￬ￆ￠\u0019\u001b\u001a\u0007\u001a\u0019ￆￒ\u0015", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 35, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 126, objArr3);
                        sb2.append(((String) objArr3[0]).intern());
                        sb2.append(aVarD.b);
                        Object[] objArr4 = new Object[1];
                        l((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 3, true, "%\u0018ￖ￢ￖ\ufff0/\u001a", 8 - ExpandableListView.getPackedPositionGroup(0L), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 110, objArr4);
                        sb2.append(((String) objArr4[0]).intern());
                        sb2.append(aVarD.a);
                        throw new DeviceEligibilityException(sb2.toString());
                    }
                }
            }
            return new b(ThunderhoofStatistics.fromJson(aVarD.a), zSupportsBle, zSupportsNfc);
        } catch (Exception e2) {
            Object[] objArr5 = new Object[1];
            k(View.getDefaultSize(0, 0) + 26, (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), (ViewConfiguration.getEdgeSlop() >> 16) + 112, objArr5);
            throw new DeviceEligibilityException(((String) objArr5[0]).intern(), e2);
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        b bVar = (b) objArr[0];
        int i2 = h + 75;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            boolean z = bVar.a;
            throw null;
        }
        if (bVar.a && bVar.b.supportsNfc()) {
            h = (g + 87) % 128;
            return Boolean.TRUE;
        }
        g = (h + 97) % 128;
        return Boolean.FALSE;
    }

    static void d() {
        e = new char[]{62604, 58895, 53739, 50012, 48747, 43452, 39772, 30349, 24993, 21268, 20208, 14428, 11060, 1687, 61503, 58324, 56976, 51233, 48068, 38576, 32793, 29691, 27978, 22563, 19335, 9597, 4302, 1013, 64776, 59628, 55887, 46381, 41196, 37459, 36147, 30848, 27247, 62603, 58922, 62626, 58897, 53751, 49993, 48674, 43402, 39790, 30425, 25018, 21278, 20217, 14362, 11053, 1687, 61563, 58259, 56962, 51314, 48084, 38564, 32778, 29675, 27971, 22562, 19338, 9535, 4292, 944, 64788, 59626, 55826, 46384, 41196, 37443, 36142, 30857, 27246, 17796, 12476, 8712, 7649, 3911, 64062, 54678, 51070, 45770, 44529, 40720, 35532, 26019, 22286, 17129, 15438, 12132, 6812, 62585, 59346, 53925, 52254, 49126, 43343, 33840, 30620, 24942, 23662, 20432, 14633, 5269, 2016, 61699, 60668, 56898, 51517, 62597, 58880, 53742, 49993, 48686, 43405, 39727, 30425, 25020, 21329, 20219, 14426, 11066, 1693, 61503, 58329, 56966, 51319, 48078, 38566, 32782, 29609, 27974, 22563, 19349, 9598};
        i = 5797390129308296801L;
        f = -2108220275;
    }

    private static String c() throws Throwable {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.MANUFACTURER);
        sb.append('/');
        sb.append(Build.MODEL);
        sb.append('/');
        sb.append(Build.VERSION.RELEASE);
        sb.append('/');
        Object[] objArr = new Object[1];
        l(2 - ((Process.getThreadPriority(0) + 20) >> 6), false, "\u0006\uffff\b�\uffff�\u0001�", (ViewConfiguration.getTouchSlop() >> 8) + 8, Color.blue(0) + 86, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append('/');
        String string = sb.toString();
        int i2 = g + 117;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    private static DeviceEligibility c(Context context, c cVar, String str) throws DeviceEligibilityException {
        Object[] objArr = {context, cVar, str};
        return (DeviceEligibility) c(-1100385204, 1100385205, Thread.activeCount(), (int) Process.getStartElapsedRealtime(), objArr, (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.elapsedRealtime());
    }
}
