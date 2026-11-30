package com.assaabloy.seos.c;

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
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.c.b.z;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class g {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static char q;
    private static char s;
    private static char t;
    private static char u;
    private static int v;
    private static int w;
    private static int x;
    private static int y;
    private final com.assaabloy.seos.c.d.a a;
    private final n b;
    private final byte[] c;
    private final boolean d;
    private final com.assaabloy.seos.c.c.d e;
    private final l f;
    private final com.assaabloy.seos.c.j.l i;
    private final com.assaabloy.seos.c.g.e k;
    private final byte[] l;
    private final com.assaabloy.seos.c.b.i n;
    private final String o;
    private boolean r;
    private final c g = new c();
    private o h = o.e;
    private com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.a> j = com.assaabloy.seos.c.j.r.e();
    private boolean m = false;
    private boolean p = false;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r6, byte r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = 114 - r8
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.seos.c.g.$$c
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r7
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.$$g(byte, byte, byte):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        y = 0;
        v = 1;
        w();
        q = (char) 36933;
        s = (char) 65035;
        t = (char) 11501;
        u = (char) 36133;
        x = -2108220163;
    }

    public g(byte[] bArr, n nVar, com.assaabloy.seos.c.c.d dVar, com.assaabloy.seos.c.d.a aVar, SymmetricKey symmetricKey, boolean z, boolean z2, int i, String str, byte[] bArr2) {
        this.c = (byte[]) bArr.clone();
        this.b = nVar;
        this.e = dVar;
        this.a = aVar;
        this.d = z;
        this.n = new com.assaabloy.seos.c.b.i(z2);
        this.k = new com.assaabloy.seos.c.g.e(this, i);
        this.f = new l(dVar.e(), symmetricKey);
        this.o = str;
        this.l = bArr2;
        this.i = new com.assaabloy.seos.c.j.l(z, dVar.e());
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0165  */
    /* JADX WARN: Code duplicated, block: B:39:0x0166  */
    private static void A(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        Throwable cause;
        int i5;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr = new char[i2];
        int i10 = 0;
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i2) {
                break;
            }
            char c = charArray[i11];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr[i11] = c2;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(x);
                objArr2[i10] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i12 = 1275 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char cBlue = (char) Color.blue(i10);
                    i5 = 224540892;
                    byte b = (byte) i10;
                    byte b2 = (byte) (b - 1);
                    String str$$g = $$g(b, b2, (byte) (b2 & 6));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i12, trimmedLength, cBlue, 852698796, false, str$$g, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i10] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    byte b3 = (byte) i10;
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionGroup(0L) + 1161, 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 4786), -1425669691, false, $$g(b3, b4, (byte) (b4 & 5)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i10 = 0;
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
            i4 = 0;
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            int i13 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i2 - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr2, i14, cArr, 0, i2 - i14);
        } else {
            i4 = 0;
        }
        if (z) {
            char[] cArr3 = new char[i2];
            mVar.d = i4;
            $11 = ($10 + 5) % 128;
            while (true) {
                int i15 = mVar.d;
                if (i15 >= i2) {
                    break;
                }
                $10 = ($11 + 65) % 128;
                cArr3[i15] = cArr[(i2 - i15) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = (byte) (b5 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 1161, (Process.myTid() >> 22) + 19, (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4786), -1425669691, false, $$g(b5, b10, (byte) (b10 & 5)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            $11 = ($10 + 51) % 128;
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    private com.assaabloy.seos.c.d.a B() {
        int i = v;
        com.assaabloy.seos.c.d.a aVar = this.a;
        int i2 = i + 85;
        y = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a C() throws Throwable {
        v = (y + 83) % 128;
        Object[] objArr = new Object[1];
        A(Color.argb(0, 0, 0, 0) + 34, true, "\uffef￭￪\uffc9\r\u000e\u001d\f\u000e\u0015\u000e\u001c\uffc9\u001c\u001c\u000e\f\f\n\uffc9\u0018\u001d\uffc9\u0010\u0017\u0012\"\u001b�\uffc9￣\ufff0\ufffe￫\r\u000e\u001d\f\u000e\u0015\u000e\u001c\uffc9\u001c\u0012\uffc9￭\ufff2￪\uffc9\u000e\u001b\u0018\u000f\u000e\u000b\uffc9", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 57, 171 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr);
        a aVarB = com.assaabloy.seos.c.j.x.b(((String) objArr[0]).intern());
        int i = y + 25;
        v = i % 128;
        if (i % 2 == 0) {
            int i2 = 69 / 0;
        }
        return aVarB;
    }

    private static void D(short s2, short s3, short s4, Object[] objArr) {
        int i = 3 - (s3 * 4);
        int i2 = s2 * 2;
        byte[] bArr = $$a;
        int i3 = 105 - s4;
        byte[] bArr2 = new byte[i2 + 1];
        int i4 = -1;
        if (bArr == null) {
            i3 = i + i3;
            i = i;
        }
        while (true) {
            int i5 = i + 1;
            i4++;
            bArr2[i4] = (byte) i3;
            if (i4 == i2) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i3 += bArr[i5];
                i = i5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void E(short r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r0 = 46 - r7
            int r8 = r8 + 97
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.seos.c.g.$$d
            byte[] r0 = new byte[r0]
            int r7 = 45 - r7
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r6
            goto L2c
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L22:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r1 = r1 + r6
            int r6 = r1 + (-3)
            int r8 = r8 + 1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.E(short, byte, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x014d  */
    /* JADX WARN: Code duplicated, block: B:38:0x014e  */
    private static void F(String str, int i, boolean z, int i2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr = new char[i];
        mVar.d = 0;
        while (true) {
            int i4 = mVar.d;
            if (i4 >= i) {
                break;
            }
            char c = charArray[i4];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr[i4] = c2;
            try {
                Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(w)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i5 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1273;
                    int i10 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    String str$$g = $$g(b, b2, (byte) (b2 & 6));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i5, i10, touchSlop, 852698796, false, str$$g, new Class[]{cls, cls});
                }
                cArr[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - Color.argb(0, 0, 0, 0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 20, (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4786), -1425669691, false, $$g(b3, b4, (byte) (b4 & 5)), new Class[]{Object.class, Object.class});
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
            mVar.c = i2;
            char[] cArr2 = new char[i];
            System.arraycopy(cArr, 0, cArr2, 0, i);
            int i11 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i - i11, i11);
            int i12 = mVar.c;
            System.arraycopy(cArr2, i12, cArr, 0, i - i12);
        }
        if (z) {
            char[] cArr3 = new char[i];
            mVar.d = 0;
            while (true) {
                int i13 = mVar.d;
                if (i13 >= i) {
                    break;
                }
                cArr3[i13] = cArr[(i - i13) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = (byte) (b5 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), ExpandableListView.getPackedPositionChild(0L) + 20, (char) (View.combineMeasuredStates(0, 0) + 4786), -1425669691, false, $$g(b5, b10, (byte) (b10 & 5)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    public static /* synthetic */ Object e(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
        boolean z;
        int i11 = ~i2;
        int i12 = ~i4;
        int i13 = ~(i11 | i12);
        int i14 = ~(i5 | i4);
        int i15 = i13 | i14;
        int i16 = ~i5;
        int i17 = i13 | (~(i16 | i2)) | i14;
        int i18 = (~(i4 | i5 | i2)) | (~(i11 | i16 | i12));
        int i19 = i5 + i2 + i + (1322235619 * i3) + (440487356 * i10);
        int i20 = i19 * i19;
        int i21 = (((-1102165783) * i5) - 2100690944) + ((-281430247) * i2) + ((-820735536) * i15) + (i17 * 410367768) + (410367768 * i18) + ((-691798016) * i) + ((-942931968) * i3) + ((-1410334720) * i10) + (1251606528 * i20);
        int i22 = (i5 * 157034417) + 1376579869 + (i2 * 157036385) + (i15 * (-1968)) + (i17 * 984) + (i18 * 984) + (i * 157035401) + (i3 * (-982187909)) + (i10 * (-1869533796)) + (i20 * (-899022848));
        int i23 = i21 + (i22 * i22 * (-511311872));
        boolean z2 = true;
        if (i23 == 1) {
            return e(objArr);
        }
        if (i23 == 2) {
            return b(objArr);
        }
        if (i23 != 3) {
            if (i23 != 4) {
                return i23 != 5 ? d(objArr) : a(objArr);
            }
            g gVar = (g) objArr[0];
            v = (y + 107) % 128;
            e(new Random().nextInt(), new Object[]{gVar}, -445780491, (int) Process.getStartElapsedRealtime(), Thread.activeCount(), 445780493, Process.myPid());
            gVar.j = com.assaabloy.seos.c.j.r.e();
            gVar.g.f();
            gVar.e.b();
            v = (y + 19) % 128;
            return null;
        }
        g gVar2 = (g) objArr[0];
        com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
        if (gVar2.j != null) {
            y = (v + 65) % 128;
            z = true;
        } else {
            y = (v + 115) % 128;
            z = false;
        }
        if (gVar2.p() instanceof com.assaabloy.seos.c.d.j) {
            v = (y + 101) % 128;
            z2 = false;
        }
        return gVar2.n.e(bVar, gVar2, z, z2);
    }

    static void init$0() {
        $$a = new byte[]{78, 74, -83, -43};
        $$b = 46;
    }

    static void init$1() {
        $$d = new byte[]{87, 1, 126, SeosApduFactory.INS_SELECT_ADF, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 56, -50, 55, -49, SeosApduFactory.INS_AMR, -69, 20, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 56, -50, 63, -57, 55, -59, 67, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 55, 13, -4, -52, 55, -49, 57, -51, 57, -51, 55, -59, 66, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, 57, -51, 54, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 55, 13, -4, -52, 55, -49, 54, -48, 57, -51, 57, -51, 57, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 54, 16, -10, 14, 16, -2, -8, -3, 19, -66, 56, -50, 57, -51, 54, -58, 67};
        $$e = 144;
    }

    static void init$2() {
        $$c = new byte[]{32, 60, 4, SeosApduFactory.INS_FS_OPS};
        $$f = 203;
    }

    static void w() {
        w = -2108220252;
    }

    private void x() {
        e(new Random().nextInt(), new Object[]{this}, -445780491, (int) Process.getStartElapsedRealtime(), Thread.activeCount(), 445780493, Process.myPid());
    }

    public final byte[] a() throws CloneNotSupportedException {
        int i = y + 3;
        v = i % 128;
        int i2 = i % 2;
        byte[] bArr = this.c;
        if (i2 == 0) {
            bArr.clone();
            throw null;
        }
        byte[] bArr2 = (byte[]) bArr.clone();
        int i3 = y + 21;
        v = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 35 / 0;
        }
        return bArr2;
    }

    public final com.assaabloy.seos.c.c.d b() {
        int i = v + 91;
        y = i % 128;
        if (i % 2 == 0) {
            return this.e;
        }
        throw null;
    }

    public final n c() {
        int i = (v + 19) % 128;
        y = i;
        n nVar = this.b;
        int i2 = i + 89;
        v = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 19 / 0;
        }
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    public final ApduResult d(com.assaabloy.seos.c.g.a aVar, boolean z, int i) {
        int i2 = y + 121;
        v = i2 % 128;
        if (i2 % 2 == 0) {
            this.k.b(aVar, z, i).status();
            StatusWord statusWord = StatusWord.NO_ERROR;
            throw null;
        }
        ApduResult apduResultB = this.k.b(aVar, z, i);
        boolean z2 = apduResultB.status() == StatusWord.SECURE_MESSAGING_INCORRECT || apduResultB.status() == StatusWord.SECURE_MESSAGING_OBJECT_MISSING;
        if (this.r) {
            if (z2) {
                s();
            }
            this.g.f();
            this.r = false;
        } else {
            v = (y + 13) % 128;
            if (z2) {
                if (z2) {
                    s();
                }
                this.g.f();
                this.r = false;
            }
        }
        if (this.m) {
            int i3 = v + 87;
            y = i3 % 128;
            int i4 = i3 % 2;
            this.m = false;
            this.g.j();
        }
        y = (v + 73) % 128;
        return apduResultB;
    }

    public final boolean f() {
        int i = y + 33;
        int i2 = i % 128;
        v = i2;
        int i3 = i % 2;
        boolean z = this.d;
        if (i3 == 0) {
            int i4 = 52 / 0;
        }
        y = (i2 + 29) % 128;
        return z;
    }

    public final c g() {
        int i = y;
        c cVar = this.g;
        v = (i + 91) % 128;
        return cVar;
    }

    public final com.assaabloy.seos.c.c.g h() {
        y = (v + 81) % 128;
        com.assaabloy.seos.c.c.g gVarF = this.e.f();
        y = (v + 21) % 128;
        return gVarF;
    }

    public final com.assaabloy.seos.c.d.a i() throws Throwable {
        v = (y + 87) % 128;
        com.assaabloy.seos.c.d.a aVarC = this.j.c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.s
            @Override // com.assaabloy.seos.c.j.q
            public final Object get() {
                return g.C();
            }
        });
        int i = v + 67;
        y = i % 128;
        if (i % 2 != 0) {
            int i2 = 37 / 0;
        }
        return aVarC;
    }

    public final void j() {
        int i = v;
        this.r = true;
        int i2 = i + 49;
        y = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
    }

    public final boolean k() {
        int i = (y + 113) % 128;
        v = i;
        boolean z = this.p;
        y = (i + 15) % 128;
        return z;
    }

    public final List<com.assaabloy.seos.c.d.a> l() {
        return (List) e(new Random().nextInt(534482234), new Object[]{this}, 1061460840, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(395874858), -1061460839, (int) Runtime.getRuntime().totalMemory());
    }

    public final o m() {
        int i = y + 89;
        v = i % 128;
        if (i % 2 != 0) {
            return this.h;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0d19  */
    public final com.assaabloy.seos.c.c.e n() throws Throwable {
        int i;
        int i2;
        Object[] objArr;
        int i3;
        Object[] objArr2;
        int i4;
        Object[] objArr3;
        Object[] objArr4;
        Object[] objArr5;
        Object[] objArr6 = new Object[1];
        z("ꠔ菖ᛁ䈽虮ﯿ層ᛁୄ\ude36ᓐ䡙⑂㥟퍒夒挹\ueb94흟劆ꦂ쏊", 22 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        A(15 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), false, "\u0005\ufffa\t\f\ufffe�￫\ufffe\ufffa\u0005\r\u0002\u0006\ufffe\ufffe", Color.alpha(0) + 15, KeyEvent.normalizeMetaState(0) + 188, objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        A((-16777207) - Color.rgb(0, 0, 0), true, "\u0005\f\uffff\nￌ\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 17, 182 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr8);
        String strIntern3 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        z("陝차蛇䀴蔾\uda40珵⎬⨬괢\ud965ᐻ䰂ྡྷ똽㦅", 16 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr9);
        String strIntern4 = ((String) objArr9[0]).intern();
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE == null) {
            int iArgb = Color.argb(0, 0, 0, 0) + 1217;
            int i5 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
            char defaultSize = (char) View.getDefaultSize(0, 0);
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr10 = new Object[1];
            D(b, b2, (byte) (b2 | 8), objArr10);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, i5, defaultSize, 1663354293, false, (String) objArr10[0], null);
        }
        long j = ((Field) objE).getLong(null);
        int i10 = 3;
        if (j == -1 || j + 1948 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i = 2;
            i2 = 4;
            try {
                Object[] objArr11 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1473207993};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE2 == null) {
                    int i11 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > r6 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r6 ? 0 : -1));
                    int i12 = 19 - (ExpandableListView.getPackedPositionForGroup(0) > r6 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r6 ? 0 : -1));
                    char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(r6));
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    Object[] objArr12 = new Object[1];
                    D(b3, b4, (byte) (b4 | 7), objArr12);
                    String str = (String) objArr12[0];
                    Class cls = Integer.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i11, i12, packedPositionChild, -1463968880, false, str, new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE2).invoke(null, objArr11);
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE3 == null) {
                    int i13 = 1217 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int packedPositionGroup = ExpandableListView.getPackedPositionGroup(r6) + 19;
                    char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    byte b5 = (byte) 0;
                    Object[] objArr13 = new Object[1];
                    D(b5, b5, (byte) $$a.length, objArr13);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i13, packedPositionGroup, jumpTapTimeout, 1662870441, false, (String) objArr13[0], null);
                }
                ((Field) objE3).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE4 == null) {
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1217;
                        int i14 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                        char c = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > r6 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r6 ? 0 : -1)) - 1);
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        i3 = 0;
                        Object[] objArr14 = new Object[1];
                        D(b10, b11, (byte) (b11 | 8), objArr14);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, i14, c, 1663354293, false, (String) objArr14[0], null);
                    } else {
                        i3 = 0;
                    }
                    ((Field) objE4).set(null, lValueOf);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            y = (v + 17) % 128;
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE5 == null) {
                int iNormalizeMetaState = 1217 - KeyEvent.normalizeMetaState(0);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 19;
                char offsetBefore = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                byte b12 = (byte) 0;
                i = 2;
                i2 = 4;
                Object[] objArr15 = new Object[1];
                D(b12, b12, (byte) $$a.length, objArr15);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, iMakeMeasureSpec, offsetBefore, 1662870441, false, (String) objArr15[0], null);
            } else {
                i = 2;
                i2 = 4;
            }
            Object[] objArr16 = (Object[]) ((Field) objE5).get(null);
            objArr = new Object[10];
            objArr[i2] = new int[]{i};
            objArr[8] = new int[]{i};
            objArr[9] = new int[1];
            int i15 = ((int[]) objArr16[i2])[0];
            int i16 = ((int[]) objArr16[8])[0];
            String str2 = (String) objArr16[5];
            String str3 = (String) objArr16[3];
            String str4 = (String) objArr16[7];
            String str5 = (String) objArr16[1];
            String str6 = (String) objArr16[0];
            String str7 = (String) objArr16[6];
            String str8 = (String) objArr16[i];
            objArr[5] = str2;
            objArr[3] = str3;
            objArr[7] = str4;
            objArr[1] = str5;
            objArr[0] = str6;
            objArr[6] = str7;
            objArr[i] = str8;
            int iNextInt = new Random().nextInt();
            int i17 = (((-246160798) + (((-487227530) | (~iNextInt)) * (-490))) + (((~(iNextInt | (-499826858))) | 12599328) * 490)) - 1689254027;
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr[9])[0] = i19 ^ (i19 << 5);
            i3 = 0;
            i10 = 3;
        }
        int i20 = ((int[]) objArr[8])[i3];
        int i21 = ((int[]) objArr[i2])[i3];
        if (i21 == i20) {
            Object[] objArr17 = new Object[10];
            int[] iArr = new int[1];
            objArr17[i2] = iArr;
            int[] iArr2 = new int[1];
            objArr17[8] = iArr2;
            objArr17[9] = new int[1];
            int i22 = ((int[]) objArr[9])[i3];
            int i23 = ((int[]) objArr[i2])[i3];
            int i24 = ((int[]) objArr[8])[i3];
            String str9 = (String) objArr[5];
            String str10 = (String) objArr[i10];
            String str11 = (String) objArr[7];
            String str12 = (String) objArr[1];
            String str13 = (String) objArr[i3];
            String str14 = (String) objArr[6];
            String str15 = (String) objArr[i];
            iArr[i3] = i23;
            iArr2[i3] = i24;
            objArr17[5] = str9;
            objArr17[i10] = str10;
            objArr17[7] = str11;
            objArr17[1] = str12;
            objArr17[i3] = str13;
            objArr17[6] = str14;
            objArr17[i] = str15;
            int iIdentityHashCode = System.identityHashCode(this);
            int i25 = ~iIdentityHashCode;
            int i26 = i22 + (-1479163888) + ((903895692 | i25) * (-757)) + ((~((-566643) | iIdentityHashCode)) * 1514) + (((~(iIdentityHashCode | 904462334)) | (~(i25 | (-84473335))) | 83906692) * 757);
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr17[9])[i3] = i28 ^ (i28 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[i10]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[i3]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[i]);
            Toast.makeText((Context) null, i21 / (((i21 - 1) * i21) % 2), i3).show();
            Object[] objArr18 = new Object[10];
            objArr18[i2] = new int[]{i};
            objArr18[8] = new int[]{i};
            objArr18[9] = new int[1];
            int i29 = ((int[]) objArr[9])[0];
            int i30 = ((int[]) objArr[i2])[0];
            int i31 = ((int[]) objArr[8])[0];
            String str16 = (String) objArr[5];
            String str17 = (String) objArr[i10];
            String str18 = (String) objArr[7];
            String str19 = (String) objArr[1];
            String str20 = (String) objArr[0];
            String str21 = (String) objArr[6];
            String str22 = (String) objArr[i];
            objArr18[5] = str16;
            objArr18[i10] = str17;
            objArr18[7] = str18;
            objArr18[1] = str19;
            objArr18[0] = str20;
            objArr18[6] = str21;
            objArr18[i] = str22;
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i32 = i29 + 430320014 + (((~((-454119940) | iMaxMemory)) | (~(534249087 | iMaxMemory))) * 69) + (((~(iMaxMemory | 467105395)) | (~((-521263632) | iMaxMemory)) | 67143692) * (-69)) + 895996464;
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr18[9])[0] = i34 ^ (i34 << 5);
        }
        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE6 == null) {
            int packedPositionChild2 = 1104 - ExpandableListView.getPackedPositionChild(0L);
            int maximumFlingVelocity = 18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            char c2 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3186);
            byte b13 = (byte) 0;
            byte b14 = b13;
            Object[] objArr19 = new Object[1];
            D(b13, b14, (byte) (b14 | 8), objArr19);
            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild2, maximumFlingVelocity, c2, -335408735, false, (String) objArr19[0], null);
        }
        long j2 = ((Field) objE6).getLong(null);
        if (j2 == -1 || j2 + 1981 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr20 = new Object[1];
            A(ImageFormat.getBitsPerPixel(0) + 19, true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", 25 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 183, objArr20);
            Class<?> cls2 = Class.forName(((String) objArr20[0]).intern());
            Object[] objArr21 = new Object[1];
            z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18, objArr21);
            Context applicationContext = (Context) cls2.getMethod(((String) objArr21[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                applicationContext = ((applicationContext instanceof ContextWrapper) && ((ContextWrapper) applicationContext).getBaseContext() == null) ? null : applicationContext.getApplicationContext();
            }
            int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr22 = new Object[4];
            objArr22[i10] = 407518240;
            objArr22[i] = 0;
            objArr22[1] = Integer.valueOf(iIntValue);
            objArr22[0] = applicationContext;
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1377738401);
            if (objE7 == null) {
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 236;
                int i35 = 47 - (SystemClock.elapsedRealtime() > r6 ? 1 : (SystemClock.elapsedRealtime() == r6 ? 0 : -1));
                char tapTimeout = (char) (41137 - (ViewConfiguration.getTapTimeout() >> 16));
                byte[] bArr = $$d;
                short s2 = (short) (-bArr[i10]);
                Object[] objArr23 = new Object[1];
                E(s2, (byte) (s2 >>> 1), (byte) (-bArr[209]), objArr23);
                String str23 = (String) objArr23[0];
                Class cls3 = Integer.TYPE;
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, i35, tapTimeout, -193288264, false, str23, new Class[]{Context.class, cls3, cls3, cls3});
            }
            objArr2 = (Object[]) ((Method) objE7).invoke(null, objArr22);
            if (applicationContext != null) {
                Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE8 == null) {
                    int windowTouchSlop = 1105 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int iLastIndexOf = 17 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char fadingEdgeLength = (char) (3186 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    Object[] objArr24 = new Object[1];
                    D(b15, b16, (byte) (b16 + 5), objArr24);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, iLastIndexOf, fadingEdgeLength, -319531486, false, (String) objArr24[0], null);
                }
                ((Field) objE8).set(null, objArr2);
                try {
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                    if (objE9 == null) {
                        int iMyTid = (Process.myTid() >> 22) + 1105;
                        int i36 = 18 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                        char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 3186);
                        byte b17 = (byte) 0;
                        byte b18 = b17;
                        Object[] objArr25 = new Object[1];
                        D(b17, b18, (byte) (b18 | 8), objArr25);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, i36, absoluteGravity, -335408735, false, (String) objArr25[0], null);
                    }
                    ((Field) objE9).set(null, lValueOf2);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
            if (objE10 == null) {
                int iAxisFromString = 1104 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                int trimmedLength = 18 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                char scrollDefaultDelay = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                byte b19 = (byte) 0;
                byte b20 = b19;
                Object[] objArr26 = new Object[1];
                D(b19, b20, (byte) (b20 + 5), objArr26);
                objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, trimmedLength, scrollDefaultDelay, -319531486, false, (String) objArr26[0], null);
            }
            Object[] objArr27 = (Object[]) ((Field) objE10).get(null);
            objArr2 = new Object[i2];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[i10] = new int[1];
            int i37 = ((int[]) objArr27[0])[0];
            int i38 = ((int[]) objArr27[1])[0];
            objArr2[i] = (String) objArr27[i];
            int iMyPid = Process.myPid();
            int i39 = (((~((-195434181) | iMyPid)) | 397316) * (-283)) + 840153872 + ((~(iMyPid | (-195036865))) * 283) + 407518240;
            int i40 = (i39 << 13) ^ i39;
            int i41 = i40 ^ (i40 >>> 17);
            ((int[]) objArr2[i10])[0] = i41 ^ (i41 << 5);
        }
        int i42 = ((int[]) objArr2[1])[0];
        int i43 = ((int[]) objArr2[0])[0];
        if (i43 == i42) {
            Object[] objArr28 = new Object[4];
            objArr28[0] = new int[]{i};
            objArr28[1] = new int[]{i};
            objArr28[i10] = new int[1];
            int i44 = ((int[]) objArr2[i10])[0];
            int i45 = ((int[]) objArr2[0])[0];
            int i46 = ((int[]) objArr2[1])[0];
            objArr28[i] = (String) objArr2[i];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i47 = ~iIdentityHashCode2;
            int i48 = i44 + 1752089220 + (((~((-193584050) | i47)) | 192940721 | (~((-534129396) | i47))) * (-1136)) + (((~((-193584050) | iIdentityHashCode2)) | (~((-534129396) | iIdentityHashCode2)) | (~(534772723 | i47))) * (-568)) + (((~(iIdentityHashCode2 | (-192940722))) | (~(i47 | 534129395)) | (~(193584049 | i47))) * 568);
            int i49 = (i48 << 13) ^ i48;
            int i50 = i49 ^ (i49 >>> 17);
            ((int[]) objArr28[i10])[0] = i50 ^ (i50 << 5);
            i4 = 0;
        } else {
            int[] iArr3 = new int[i43];
            int i51 = i43 - 1;
            iArr3[i51] = 1;
            Toast.makeText((Context) null, iArr3[((i43 * i51) % 2) - 1], 1).show();
            Object[] objArr29 = new Object[4];
            objArr29[0] = new int[]{i};
            objArr29[1] = new int[]{i};
            objArr29[i10] = new int[1];
            int i52 = ((int[]) objArr2[i10])[0];
            int i53 = ((int[]) objArr2[0])[0];
            int i54 = ((int[]) objArr2[1])[0];
            objArr29[i] = (String) objArr2[i];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i55 = i52 + (-1709935380) + (((~((~iIdentityHashCode3) | (-456664807))) | 270534310) * 446) + (((~(iIdentityHashCode3 | (-186130497))) | 514328) * 446) + 399217972;
            int i56 = (i55 << 13) ^ i55;
            int i57 = i56 ^ (i56 >>> 17);
            i4 = 0;
            ((int[]) objArr29[i10])[0] = i57 ^ (i57 << 5);
        }
        Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE11 == null) {
            int iRgb = Color.rgb(i4, i4, i4) + 16778321;
            int minimumFlingVelocity = 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            char c3 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
            byte b21 = (byte) i4;
            byte b22 = b21;
            Object[] objArr30 = new Object[1];
            D(b21, b22, (byte) (b22 | 6), objArr30);
            objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, minimumFlingVelocity, c3, -320442717, false, (String) objArr30[i4], null);
        }
        long j3 = ((Field) objE11).getLong(null);
        if (j3 == -1 || j3 + 1996 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            v = (y + 81) % 128;
            try {
                Object[] objArr31 = new Object[i];
                objArr31[1] = -1607445122;
                objArr31[0] = Integer.valueOf(iIntValue2);
                byte[] bArr2 = $$d;
                Object[] objArr32 = new Object[1];
                E((short) (-bArr2[i10]), bArr2[68], (byte) (-bArr2[209]), objArr32);
                Class<?> cls4 = Class.forName((String) objArr32[0]);
                short s3 = (short) (-bArr2[23]);
                Object[] objArr33 = new Object[1];
                E(s3, (byte) (s3 - 5), (byte) (bArr2[1] - 1), objArr33);
                String str24 = (String) objArr33[0];
                Class cls5 = Integer.TYPE;
                objArr3 = (Object[]) cls4.getMethod(str24, cls5, cls5).invoke(null, objArr31);
                Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE12 == null) {
                    int trimmedLength2 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1105;
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 18;
                    char keyRepeatTimeout = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                    byte b23 = (byte) 0;
                    byte b24 = b23;
                    Object[] objArr34 = new Object[1];
                    D(b23, b24, b24, objArr34);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength2, deadChar, keyRepeatTimeout, -323822119, false, (String) objArr34[0], null);
                }
                ((Field) objE12).set(null, objArr3);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE13 == null) {
                        int i58 = 1106 - (ViewConfiguration.getZoomControlsTimeout() > r6 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r6 ? 0 : -1));
                        int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 18;
                        char packedPositionType = (char) (ExpandableListView.getPackedPositionType(r6) + 3186);
                        byte b25 = (byte) 0;
                        byte b26 = b25;
                        Object[] objArr35 = new Object[1];
                        D(b25, b26, (byte) (b26 | 6), objArr35);
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.a(i58, iCombineMeasuredStates, packedPositionType, -320442717, false, (String) objArr35[0], null);
                    }
                    ((Field) objE13).set(null, lValueOf3);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        } else {
            y = (v + 71) % 128;
            Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE14 == null) {
                int modifierMetaStateMask = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                char c4 = (char) (3186 - (ExpandableListView.getPackedPositionForGroup(0) > r6 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r6 ? 0 : -1)));
                byte b27 = (byte) 0;
                byte b28 = b27;
                Object[] objArr36 = new Object[1];
                D(b27, b28, b28, objArr36);
                objE14 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, pressedStateDuration, c4, -323822119, false, (String) objArr36[0], null);
            }
            Object[] objArr37 = (Object[]) ((Field) objE14).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i10] = new int[1];
            int i59 = ((int[]) objArr37[0])[0];
            int i60 = ((int[]) objArr37[1])[0];
            objArr3[i] = (String) objArr37[i];
            int priority = Thread.currentThread().getPriority();
            int i61 = ~priority;
            int i62 = (~((-1045066685) | i61)) | 738202280;
            int i63 = ~(priority | (-10488836));
            int i64 = ((1938070548 + ((i62 | i63) * (-502))) + ((i63 | (~(i61 | (-306864405)))) * 502)) - 1607445122;
            int i65 = (i64 << 13) ^ i64;
            int i66 = i65 ^ (i65 >>> 17);
            ((int[]) objArr3[i10])[0] = i66 ^ (i66 << 5);
        }
        int i67 = ((int[]) objArr3[1])[0];
        int i68 = ((int[]) objArr3[0])[0];
        if (i68 == i67) {
            v = (y + 99) % 128;
            Object[] objArr38 = new Object[4];
            objArr38[0] = new int[]{i};
            objArr38[1] = new int[]{i};
            objArr38[i10] = new int[1];
            int i69 = ((int[]) objArr3[i10])[0];
            int i70 = ((int[]) objArr3[0])[0];
            int i71 = ((int[]) objArr3[1])[0];
            objArr38[2] = (String) objArr3[2];
            int iIdentityHashCode4 = System.identityHashCode(this);
            int i72 = i69 + (((~((-701975822) | iIdentityHashCode4)) | 677377178) * 398) + 1274376710 + (((~((~iIdentityHashCode4) | (-701975822))) | 677377178) * 398);
            int i73 = (i72 << 13) ^ i72;
            int i74 = i73 ^ (i73 >>> 17);
            ((int[]) objArr38[i10])[0] = i74 ^ (i74 << 5);
        } else {
            new ArrayList().add((String) objArr3[2]);
            Toast.makeText((Context) null, i68 / (((i68 - 1) * i68) % 2), 0).show();
            Object[] objArr39 = new Object[4];
            objArr39[0] = new int[]{i};
            objArr39[1] = new int[]{i};
            objArr39[i10] = new int[1];
            int i75 = ((int[]) objArr3[i10])[0];
            int i76 = ((int[]) objArr3[0])[0];
            int i77 = ((int[]) objArr3[1])[0];
            objArr39[2] = (String) objArr3[2];
            int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
            int i78 = i75 + 1985365444 + ((727742885 | iMaxMemory2) * 376) + (((~((~iMaxMemory2) | 738149413)) | 14720) * (-376)) + (((~(iMaxMemory2 | (-738149414))) | (-10435969)) * 376);
            int i79 = (i78 << 13) ^ i78;
            int i80 = i79 ^ (i79 >>> 17);
            ((int[]) objArr39[i10])[0] = i80 ^ (i80 << 5);
        }
        Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE15 == null) {
            int i81 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
            int i82 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17;
            char keyRepeatTimeout2 = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
            byte b29 = (byte) 0;
            byte b30 = b29;
            Object[] objArr40 = new Object[1];
            D(b29, b30, (byte) (b30 | 7), objArr40);
            objE15 = com.assaabloy.mobilekeys.api.internal.e.a(i81, i82, keyRepeatTimeout2, -334464736, false, (String) objArr40[0], null);
        }
        long j4 = ((Field) objE15).getLong(null);
        if (j4 == -1 || j4 + 2007 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr41 = new Object[1];
            A(18 - (Process.myPid() >> 22), true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 26, 184 - (Process.myTid() >> 22), objArr41);
            Class<?> cls6 = Class.forName(((String) objArr41[0]).intern());
            Object[] objArr42 = new Object[1];
            z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", (Process.getElapsedCpuTime() > r6 ? 1 : (Process.getElapsedCpuTime() == r6 ? 0 : -1)) + 17, objArr42);
            Context applicationContext2 = (Context) cls6.getMethod(((String) objArr42[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                if (applicationContext2 instanceof ContextWrapper) {
                    int i83 = y + 47;
                    v = i83 % 128;
                    if (i83 % 2 == 0) {
                        ((ContextWrapper) applicationContext2).getBaseContext();
                        throw null;
                    }
                    if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        y = (v + 67) % 128;
                        applicationContext2 = null;
                    }
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            int iIntValue3 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr43 = new Object[i10];
            objArr43[2] = 455509038;
            objArr43[1] = Integer.valueOf(iIntValue3);
            objArr43[0] = applicationContext2;
            byte[] bArr3 = $$d;
            Object[] objArr44 = new Object[1];
            E((short) 131, bArr3[12], (byte) (-bArr3[209]), objArr44);
            Class<?> cls7 = Class.forName((String) objArr44[0]);
            Object[] objArr45 = new Object[1];
            E((short) 172, (byte) 45, bArr3[12], objArr45);
            String str25 = (String) objArr45[0];
            Object[] objArr46 = new Object[1];
            F("\uffc9\uffff\u0004\n\r\uffff\t￼\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe", 23 - Color.alpha(0), true, View.resolveSizeAndState(0, 0, 0) + 8, (ViewConfiguration.getLongPressTimeout() >> 16) + 113, objArr46);
            Class<?> cls8 = Class.forName((String) objArr46[0]);
            Class cls9 = Integer.TYPE;
            objArr4 = (Object[]) cls7.getMethod(str25, cls8, cls9, cls9).invoke(null, objArr43);
            if (applicationContext2 != null) {
                y = (v + 79) % 128;
                Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE16 == null) {
                    int mirror = AndroidCharacter.getMirror('0') + 1057;
                    int iArgb2 = 18 - Color.argb(0, 0, 0, 0);
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
                    byte b31 = (byte) 0;
                    Object[] objArr47 = new Object[1];
                    D(b31, b31, (byte) $$a.length, objArr47);
                    objE16 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, iArgb2, cLastIndexOf, -319111259, false, (String) objArr47[0], null);
                }
                ((Field) objE16).set(null, objArr4);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE17 == null) {
                        int packedPositionGroup2 = 1105 - ExpandableListView.getPackedPositionGroup(r6);
                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                        char packedPositionType2 = (char) (3186 - ExpandableListView.getPackedPositionType(r6));
                        byte b32 = (byte) 0;
                        byte b33 = b32;
                        Object[] objArr48 = new Object[1];
                        D(b32, b33, (byte) (b33 | 7), objArr48);
                        objE17 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup2, pressedStateDuration2, packedPositionType2, -334464736, false, (String) objArr48[0], null);
                    }
                    ((Field) objE17).set(null, lValueOf4);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE18 == null) {
                int packedPositionType3 = 1105 - ExpandableListView.getPackedPositionType(r6);
                int iResolveOpacity = 18 - Drawable.resolveOpacity(0, 0);
                char jumpTapTimeout2 = (char) (3186 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                byte b34 = (byte) 0;
                Object[] objArr49 = new Object[1];
                D(b34, b34, (byte) $$a.length, objArr49);
                objE18 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType3, iResolveOpacity, jumpTapTimeout2, -319111259, false, (String) objArr49[0], null);
            }
            Object[] objArr50 = (Object[]) ((Field) objE18).get(null);
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[i10] = new int[1];
            int i84 = ((int[]) objArr50[0])[0];
            int i85 = ((int[]) objArr50[1])[0];
            objArr4[2] = (String) objArr50[2];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i86 = 396120944 + ((727708674 | iUptimeMillis) * 614);
            int i87 = ~iUptimeMillis;
            int i88 = i86 + (((~((-38316372) | i87)) | 38313986 | (~(689397073 | i87))) * (-1228)) + (((~(i87 | 727711059)) | (~((-2386) | i87))) * 614) + 455509038;
            int i89 = (i88 << 13) ^ i88;
            int i90 = i89 ^ (i89 >>> 17);
            ((int[]) objArr4[i10])[0] = i90 ^ (i90 << 5);
        }
        if (((int[]) objArr4[0])[0] != ((int[]) objArr4[1])[0]) {
            throw null;
        }
        Object[] objArr51 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i91 = ((int[]) objArr4[3])[0];
        int i92 = ((int[]) objArr4[0])[0];
        int i93 = ((int[]) objArr4[1])[0];
        String str26 = (String) objArr4[2];
        int iIdentityHashCode5 = System.identityHashCode(this);
        int i94 = i91 + (-858930262) + (((~((~iIdentityHashCode5) | 661908588)) | (-671088253)) * 529) + (((~(iIdentityHashCode5 | 661908588)) | (-65804857)) * 529);
        int i95 = (i94 << 13) ^ i94;
        int i96 = i95 ^ (i95 >>> 17);
        ((int[]) objArr51[3])[0] = i96 ^ (i96 << 5);
        Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE19 == null) {
            int iIndexOf = 1292 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
            int i97 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
            char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
            byte b35 = (byte) 0;
            Object[] objArr52 = new Object[1];
            D(b35, b35, (byte) $$a.length, objArr52);
            objE19 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i97, bitsPerPixel, 844058451, false, (String) objArr52[0], null);
        }
        long j5 = ((Field) objE19).getLong(null);
        if (j5 == -1 || j5 + 1971 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr53 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1379035781};
            Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE20 == null) {
                int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1294;
                int modifierMetaStateMask2 = 18 - ((byte) KeyEvent.getModifierMetaStateMask());
                char cMyPid = (char) (Process.myPid() >> 22);
                byte b36 = (byte) 0;
                byte b37 = b36;
                Object[] objArr54 = new Object[1];
                D(b36, b37, (byte) (b37 | 7), objArr54);
                String str27 = (String) objArr54[0];
                Class cls10 = Integer.TYPE;
                objE20 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, modifierMetaStateMask2, cMyPid, -753260241, false, str27, new Class[]{cls10, cls10});
            }
            objArr5 = (Object[]) ((Method) objE20).invoke(null, objArr53);
            Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE21 == null) {
                int modifierMetaStateMask3 = 1292 - ((byte) KeyEvent.getModifierMetaStateMask());
                int mode = 19 - View.MeasureSpec.getMode(0);
                char c5 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > r6 ? 1 : (SystemClock.elapsedRealtimeNanos() == r6 ? 0 : -1)));
                byte b38 = (byte) 0;
                byte b39 = b38;
                Object[] objArr55 = new Object[1];
                D(b38, b39, (byte) (b39 | 8), objArr55);
                objE21 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask3, mode, c5, 899096927, false, (String) objArr55[0], null);
            }
            ((Field) objE21).set(null, objArr5);
            try {
                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE22 == null) {
                    int edgeSlop = 1293 - (ViewConfiguration.getEdgeSlop() >> 16);
                    int iRed = Color.red(0) + 19;
                    char cLastIndexOf2 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                    byte b40 = (byte) 0;
                    Object[] objArr56 = new Object[1];
                    D(b40, b40, (byte) $$a.length, objArr56);
                    objE22 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, iRed, cLastIndexOf2, 844058451, false, (String) objArr56[0], null);
                }
                ((Field) objE22).set(null, lValueOf5);
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
        } else {
            Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE23 == null) {
                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1293;
                int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                byte b41 = (byte) 0;
                byte b42 = b41;
                Object[] objArr57 = new Object[1];
                D(b41, b42, (byte) (b42 | 8), objArr57);
                objE23 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, iLastIndexOf2, cNormalizeMetaState, 899096927, false, (String) objArr57[0], null);
            }
            Object[] objArr58 = (Object[]) ((Field) objE23).get(null);
            objArr5 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i98 = ((int[]) objArr58[0])[0];
            int i99 = ((int[]) objArr58[1])[0];
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i100 = ~iIdentityHashCode6;
            int i101 = (~(345682045 | i100)) | 593513602;
            int i102 = ~(iIdentityHashCode6 | (-9994262));
            int i103 = (((i101 | i102) * (-252)) - 174908316) + ((i102 | (~(i100 | 939195647))) * 252) + 1379035781;
            int i104 = (i103 << 13) ^ i103;
            int i105 = i104 ^ (i104 >>> 17);
            ((int[]) objArr5[2])[0] = i105 ^ (i105 << 5);
        }
        Object obj = objArr5[1];
        int i106 = ((int[]) obj)[0];
        Object obj2 = objArr5[0];
        int i107 = ((int[]) obj2)[0];
        if (i107 != i106) {
            throw new RuntimeException(String.valueOf(i107));
        }
        Object[] objArr59 = {new int[1], new int[1], new int[1]};
        int i108 = ((int[]) objArr5[2])[0];
        int i109 = ((int[]) obj2)[0];
        int i110 = ((int[]) obj)[0];
        ((int[]) objArr59[0])[0] = i109;
        ((int[]) objArr59[1])[0] = i110;
        int iMyPid2 = Process.myPid();
        int i111 = i108 + 1839299704 + ((~((-22616484) | iMyPid2)) * (-301)) + (((~(291183083 | iMyPid2)) | (~((~iMyPid2) | 874702424))) * (-301)) + (((~(iMyPid2 | (-874702425))) | 291183083) * 301);
        int i112 = (i111 << 13) ^ i111;
        int i113 = i112 ^ (i112 >>> 17);
        ((int[]) objArr59[2])[0] = i113 ^ (i113 << 5);
        return this.e.d();
    }

    public final void o() {
        e((int) Process.getElapsedCpuTime(), new Object[]{this}, 437514843, new Random().nextInt(), new Random().nextInt(), -437514838, (int) Process.getElapsedCpuTime());
    }

    public final com.assaabloy.seos.c.d.a p() {
        y = (v + 85) % 128;
        int iNextInt = new Random().nextInt(395874858);
        List list = (List) e(new Random().nextInt(534482234), new Object[]{this}, 1061460840, (int) Runtime.getRuntime().freeMemory(), iNextInt, -1061460839, (int) Runtime.getRuntime().totalMemory());
        if (!list.isEmpty()) {
            return (com.assaabloy.seos.c.d.a) list.get(0);
        }
        com.assaabloy.seos.c.d.a aVarB = B();
        v = (y + 69) % 128;
        return aVarB;
    }

    public final boolean q() {
        y = (v + 49) % 128;
        boolean zBooleanValue = ((Boolean) this.j.c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.t
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.b((com.assaabloy.seos.c.d.a) obj));
            }
        }).c(Boolean.FALSE)).booleanValue();
        int i = v + 73;
        y = i % 128;
        if (i % 2 == 0) {
            return zBooleanValue;
        }
        throw null;
    }

    public final byte[] r() {
        int i = y + 91;
        int i2 = i % 128;
        v = i2;
        if (i % 2 == 0) {
            throw null;
        }
        byte[] bArr = this.l;
        y = (i2 + 77) % 128;
        return bArr;
    }

    public final void s() {
        int i = v + 45;
        y = i % 128;
        if (i % 2 != 0) {
            this.j = com.assaabloy.seos.c.j.r.a(this.f);
            throw null;
        }
        this.j = com.assaabloy.seos.c.j.r.a(this.f);
        int i2 = v + 29;
        y = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 38 / 0;
        }
    }

    public final String t() {
        int i = (y + 93) % 128;
        v = i;
        String str = this.o;
        y = (i + 109) % 128;
        return str;
    }

    public final com.assaabloy.seos.c.j.l u() {
        int i = y;
        com.assaabloy.seos.c.j.l lVar = this.i;
        v = (i + 103) % 128;
        return lVar;
    }

    public final boolean v() {
        return ((Boolean) e(new Random().nextInt(952572419), new Object[]{this}, -1567719302, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().freeMemory(), 1567719302, Thread.activeCount())).booleanValue();
    }

    public final void y() {
        e(new Random().nextInt(340857123), new Object[]{this}, -813129747, Process.myPid(), (int) Thread.currentThread().getId(), 813129751, new Random().nextInt());
    }

    private static void z(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2 = 2;
        if (str != null) {
            int i3 = $11 + 25;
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
                String str2 = new String(cArr2, 0, i);
                $10 = ($11 + 67) % 128;
                objArr[0] = str2;
                return;
            }
            cArr3[i4] = cArr[i5];
            char c = 1;
            cArr3[1] = cArr[i5 + 1];
            $11 = ($10 + 43) % 128;
            int i10 = 58224;
            int i11 = i4;
            while (i11 < 16) {
                char c2 = cArr3[c];
                char c3 = cArr3[i4];
                char c4 = c;
                int i12 = (c3 + i10) ^ ((c3 << 4) + ((char) (((long) t) ^ (-6802317001536085062L))));
                int i13 = c3 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(u);
                    objArr2[i2] = Integer.valueOf(i13);
                    objArr2[c4] = Integer.valueOf(i12);
                    objArr2[i4] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int i14 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2000;
                        int mirror = AndroidCharacter.getMirror('0') - 29;
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i4, i4) + 36922);
                        byte b = (byte) i4;
                        byte b2 = (byte) (b - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i14, mirror, cLastIndexOf, -1173732311, false, $$g(b, b2, (byte) (b2 + 1)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c4] = cCharValue;
                    char c5 = cArr3[i4];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) q) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(s);
                    objArr3[i2] = Integer.valueOf(i16);
                    objArr3[c4] = Integer.valueOf(i15);
                    objArr3[i4] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        byte b3 = (byte) i4;
                        byte b4 = (byte) (b3 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (CdmaCellLocation.convertQuartSecToDecDegrees(i4) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i4) == 0.0d ? 0 : -1)), 19 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 36921), -1173732311, false, $$g(b3, b4, (byte) (b4 + 1)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c = c4;
                    i2 = i2;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i17 = i2;
            char c10 = c;
            int i18 = kVar.c;
            cArr2[i18] = cArr3[0];
            cArr2[i18 + 1] = cArr3[c10];
            i2 = i17;
            Object[] objArr4 = new Object[i2];
            objArr4[c10] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 873, 16 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (View.combineMeasuredStates(0, 0) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x099b  */
    /* JADX WARN: Code duplicated, block: B:101:0x099e  */
    /* JADX WARN: Code duplicated, block: B:103:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:106:0x09da  */
    /* JADX WARN: Code duplicated, block: B:109:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0af9  */
    /* JADX WARN: Code duplicated, block: B:119:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:124:0x0bd8  */
    /* JADX WARN: Code duplicated, block: B:125:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:129:0x0c28  */
    /* JADX WARN: Code duplicated, block: B:130:0x0c9f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0d2a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:138:0x0d8b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0d94  */
    /* JADX WARN: Code duplicated, block: B:142:0x0e39  */
    /* JADX WARN: Code duplicated, block: B:145:0x0e72 A[Catch: all -> 0x13b3, TryCatch #1 {all -> 0x13b3, blocks: (B:172:0x11ad, B:174:0x11cd, B:175:0x120a, B:143:0x0e57, B:145:0x0e72, B:146:0x0eac), top: B:211:0x0e57 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0ebf  */
    /* JADX WARN: Code duplicated, block: B:154:0x0f18  */
    /* JADX WARN: Code duplicated, block: B:158:0x0f6a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0fd3  */
    /* JADX WARN: Code duplicated, block: B:162:0x1059  */
    /* JADX WARN: Code duplicated, block: B:165:0x1099  */
    /* JADX WARN: Code duplicated, block: B:171:0x118f  */
    /* JADX WARN: Code duplicated, block: B:174:0x11cd A[Catch: all -> 0x13b3, TryCatch #1 {all -> 0x13b3, blocks: (B:172:0x11ad, B:174:0x11cd, B:175:0x120a, B:143:0x0e57, B:145:0x0e72, B:146:0x0eac), top: B:211:0x0e57 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x121d  */
    /* JADX WARN: Code duplicated, block: B:183:0x127e  */
    /* JADX WARN: Code duplicated, block: B:187:0x12c2  */
    /* JADX WARN: Code duplicated, block: B:189:0x1361  */
    /* JADX WARN: Code duplicated, block: B:202:0x13c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:49:0x0439  */
    /* JADX WARN: Code duplicated, block: B:50:0x0477  */
    /* JADX WARN: Code duplicated, block: B:60:0x055c A[PHI: r8 r24
  0x055c: PHI (r8v111 java.lang.Object[]) = (r8v30 java.lang.Object[]), (r8v113 java.lang.Object[]) binds: [B:72:0x0673, B:59:0x04ec] A[DONT_GENERATE, DONT_INLINE]
  0x055c: PHI (r24v2 char) = (r24v0 char), (r24v4 char) binds: [B:72:0x0673, B:59:0x04ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0560  */
    /* JADX WARN: Code duplicated, block: B:63:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x0675  */
    /* JADX WARN: Code duplicated, block: B:75:0x0686  */
    /* JADX WARN: Code duplicated, block: B:80:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x071f  */
    /* JADX WARN: Code duplicated, block: B:87:0x073e  */
    /* JADX WARN: Code duplicated, block: B:88:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x082e  */
    /* JADX WARN: Code duplicated, block: B:94:0x083c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0983  */
    public final void a(com.assaabloy.seos.c.c.g gVar) throws Throwable {
        int i;
        Object[] objArr;
        int i2;
        int i3;
        Object[] objArr2;
        com.assaabloy.seos.c.c.g.b bVarC;
        Object objE;
        long j;
        char c;
        Context applicationContext;
        Context context;
        Object[] objArr3;
        Object objE2;
        Object objE3;
        int i4;
        int i5;
        Object[] objArr4;
        com.assaabloy.seos.c.c.g.b bVar;
        char c2;
        Oid oid;
        Object objE4;
        long j2;
        Object[] objArr5;
        Object objE5;
        Object objE6;
        int i10;
        int i11;
        int i12;
        Object objE7;
        long j3;
        Object objE8;
        Object[] objArr6;
        Object objE9;
        Object objE10;
        Object obj;
        int i13;
        Object obj2;
        int i14;
        int i15;
        Object objE11;
        long j4;
        Object objE12;
        Object[] objArr7;
        Object objE13;
        Object objE14;
        int i16;
        int i17;
        Object objE15;
        com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.a> rVarE;
        Context applicationContext2;
        int iIntValue;
        char c3;
        v = (y + 9) % 128;
        Object[] objArr8 = new Object[1];
        z("ꠔ菖ᛁ䈽虮ﯿ層ᛁୄ\ude36ᓐ䡙⑂㥟퍒夒挹\ueb94흟劆ꦂ쏊", 'F' - AndroidCharacter.getMirror('0'), objArr8);
        String strIntern = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        A(14 - (ViewConfiguration.getScrollBarSize() >> 8), false, "\u0005\ufffa\t\f\ufffe�￫\ufffe\ufffa\u0005\r\u0002\u0006\ufffe\ufffe", 15 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 188, objArr9);
        String strIntern2 = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        A(9 - (ViewConfiguration.getEdgeSlop() >> 16), true, "\u0005\f\uffff\nￌ\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ", 15 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), 183 - Color.argb(0, 0, 0, 0), objArr10);
        String strIntern3 = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        z("陝차蛇䀴蔾\uda40珵⎬⨬괢\ud965ᐻ䰂ྡྷ똽㦅", 16 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr11);
        String strIntern4 = ((String) objArr11[0]).intern();
        Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE16 == null) {
            int iLastIndexOf = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
            int i18 = 18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            char modifierMetaStateMask = (char) (3185 - ((byte) KeyEvent.getModifierMetaStateMask()));
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr12 = new Object[1];
            D(b, b2, (byte) (b2 | 8), objArr12);
            objE16 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, i18, modifierMetaStateMask, -335408735, false, (String) objArr12[0], null);
        }
        long j5 = ((Field) objE16).getLong(null);
        try {
            if (j5 != -1) {
                int i19 = v + 49;
                i = 2;
                y = i19 % 128;
                if (i19 % 2 == 0 ? j5 + 1873 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (j5 | 1873) >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue()) {
                    Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE17 == null) {
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1106;
                        int iKeyCodeFromString = 18 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        char fadingEdgeLength = (char) (3186 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        c3 = 0;
                        Object[] objArr13 = new Object[1];
                        D(b3, b4, (byte) (b4 + 5), objArr13);
                        objE17 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iKeyCodeFromString, fadingEdgeLength, -319531486, false, (String) objArr13[0], null);
                    } else {
                        c3 = 0;
                    }
                    Object[] objArr14 = (Object[]) ((Field) objE17).get(null);
                    objArr = new Object[4];
                    int[] iArr = new int[1];
                    objArr[c3] = iArr;
                    int[] iArr2 = new int[1];
                    objArr[1] = iArr2;
                    objArr[3] = new int[1];
                    int i20 = ((int[]) objArr14[c3])[c3];
                    int i21 = ((int[]) objArr14[1])[c3];
                    String str = (String) objArr14[2];
                    iArr[c3] = i20;
                    iArr2[c3] = i21;
                    objArr[2] = str;
                    int iIdentityHashCode = System.identityHashCode(this);
                    int i22 = ~iIdentityHashCode;
                    int i23 = ~(532416989 | i22);
                    int i24 = (((1216061812 + ((259074 | i23) * (-712))) + (((~(iIdentityHashCode | 532676063)) | (~(i22 | (-259075)))) * (-712))) + (((-195296456) | i23) * 712)) - 20666832;
                    int i25 = (i24 << 13) ^ i24;
                    int i26 = i25 ^ (i25 >>> 17);
                    ((int[]) objArr[3])[c3] = i26 ^ (i26 << 5);
                }
                i2 = ((int[]) objArr[1])[0];
                i3 = ((int[]) objArr[0])[0];
                if (i3 == i2) {
                    throw new RuntimeException(String.valueOf(i3));
                }
                y = (v + 67) % 128;
                objArr2 = new Object[4];
                objArr2[0] = new int[]{i};
                objArr2[1] = new int[]{i};
                objArr2[3] = new int[1];
                int i27 = ((int[]) objArr[3])[0];
                int i28 = ((int[]) objArr[0])[0];
                int i29 = ((int[]) objArr[1])[0];
                objArr2[i] = (String) objArr[i];
                int i30 = ~((int) SystemClock.elapsedRealtime());
                int i31 = i27 + (-563413668) + (((-173588483) | i30) * 494) + (((~(i30 | 554120593)) | (-727704707)) * 494);
                int i32 = (i31 << 13) ^ i31;
                int i33 = i32 ^ (i32 >>> 17);
                ((int[]) objArr2[3])[0] = i33 ^ (i33 << 5);
                y = (v + 93) % 128;
                bVarC = this.e.c(gVar);
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE == null) {
                    int mirror = 1153 - AndroidCharacter.getMirror('0');
                    int keyRepeatTimeout = 18 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    char pressedStateDuration = (char) (3186 - (ViewConfiguration.getPressedStateDuration() >> 16));
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    Object[] objArr15 = new Object[1];
                    D(b5, b10, (byte) (b10 | 7), objArr15);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(mirror, keyRepeatTimeout, pressedStateDuration, -334464736, false, (String) objArr15[0], null);
                }
                j = ((Field) objE).getLong(null);
                if (j != -1 || j + 2041 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    c = 7;
                    Object[] objArr16 = new Object[1];
                    A((ViewConfiguration.getFadingEdgeLength() >> 16) + 18, true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", Drawable.resolveOpacity(0, 0) + 26, 184 - KeyEvent.normalizeMetaState(0), objArr16);
                    Class<?> cls = Class.forName(((String) objArr16[0]).intern());
                    Object[] objArr17 = new Object[1];
                    z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18, objArr17);
                    applicationContext = (Context) cls.getMethod(((String) objArr17[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    }
                    int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr18 = new Object[3];
                    objArr18[i] = -1926844779;
                    objArr18[1] = Integer.valueOf(iIntValue2);
                    objArr18[0] = applicationContext;
                    byte[] bArr = $$d;
                    context = applicationContext;
                    Object[] objArr19 = new Object[1];
                    E((short) 25, bArr[28], (byte) (-bArr[209]), objArr19);
                    Class<?> cls2 = Class.forName((String) objArr19[0]);
                    short s2 = (short) (-bArr[23]);
                    Object[] objArr20 = new Object[1];
                    E(s2, (byte) (s2 - 5), (byte) (bArr[1] - 1), objArr20);
                    String str2 = (String) objArr20[0];
                    Object[] objArr21 = new Object[1];
                    F("\uffc9\uffff\u0004\n\r\uffff\t￼\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe", 23 - (Process.myTid() >> 22), true, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 7, 113 - View.combineMeasuredStates(0, 0), objArr21);
                    Class<?> cls3 = Class.forName((String) objArr21[0]);
                    Class cls4 = Integer.TYPE;
                    objArr3 = (Object[]) cls2.getMethod(str2, cls3, cls4, cls4).invoke(null, objArr18);
                    if (context != null) {
                        v = (y + 25) % 128;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                        if (objE2 == null) {
                            int iResolveOpacity = 1105 - Drawable.resolveOpacity(0, 0);
                            int i34 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                            byte b11 = (byte) 0;
                            Object[] objArr22 = new Object[1];
                            D(b11, b11, (byte) $$a.length, objArr22);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, i34, deadChar, -319111259, false, (String) objArr22[0], null);
                        }
                        ((Field) objE2).set(null, objArr3);
                        try {
                            Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE3 == null) {
                                int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
                                int iMyTid = 18 - (Process.myTid() >> 22);
                                char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                byte b12 = (byte) 0;
                                byte b13 = b12;
                                Object[] objArr23 = new Object[1];
                                D(b12, b13, (byte) (b13 | 7), objArr23);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, iMyTid, cLastIndexOf, -334464736, false, (String) objArr23[0], null);
                            }
                            ((Field) objE3).set(null, lValueOf);
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    }
                    i4 = ((int[]) objArr3[1])[0];
                    i5 = ((int[]) objArr3[0])[0];
                    if (i5 == i4) {
                        objArr4 = new Object[4];
                        objArr4[0] = new int[]{i};
                        objArr4[1] = new int[]{i};
                        objArr4[3] = new int[1];
                        int i35 = ((int[]) objArr3[3])[0];
                        int i36 = ((int[]) objArr3[0])[0];
                        int i37 = ((int[]) objArr3[1])[0];
                        objArr4[i] = (String) objArr3[i];
                        int iIdentityHashCode2 = System.identityHashCode(this);
                        int i38 = i35 + ((((~((-152339459) | iIdentityHashCode2)) | 575357264) * 449) - 227974014) + (((~((~iIdentityHashCode2) | (-152339459))) | 575357264) * 449);
                        int i39 = (i38 << 13) ^ i38;
                        int i40 = i39 ^ (i39 >>> 17);
                        ((int[]) objArr4[3])[0] = i40 ^ (i40 << 5);
                    } else {
                        Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                        Object[] objArr24 = new Object[4];
                        objArr24[0] = new int[]{i};
                        objArr24[1] = new int[]{i};
                        objArr24[3] = new int[1];
                        int i41 = ((int[]) objArr3[3])[0];
                        int i42 = ((int[]) objArr3[0])[0];
                        int i43 = ((int[]) objArr3[1])[0];
                        objArr24[i] = (String) objArr3[i];
                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                        int i44 = 1165417060 + (((~((-733749889) | iFreeMemory)) | 731914240 | (~(6036443 | iFreeMemory))) * (-880));
                        int i45 = (~((-733749889) | (~iFreeMemory))) | (-6036444);
                        int i46 = ~(iFreeMemory | 733749888);
                        int i47 = i41 + i44 + ((i45 | i46) * (-880)) + (i46 * 880);
                        int i48 = (i47 << 13) ^ i47;
                        int i49 = i48 ^ (i48 >>> 17);
                        ((int[]) objArr24[3])[0] = i49 ^ (i49 << 5);
                        objArr4 = objArr24;
                    }
                    bVar = com.assaabloy.seos.c.c.g.b.c;
                    c2 = 5;
                    if (bVarC != bVar) {
                        y = (v + 61) % 128;
                        if (bVarC != com.assaabloy.seos.c.c.g.b.d) {
                            StringBuilder sb = new StringBuilder();
                            Object[] objArr25 = new Object[1];
                            A(5 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, "\u0004\u0003�\u0002\u0002�\u0001�", 8 - Drawable.resolveOpacity(0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 131, objArr25);
                            String strIntern5 = ((String) objArr25[0]).intern();
                            Object[] objArr26 = new Object[1];
                            A(7 - ExpandableListView.getPackedPositionType(0L), false, "\u001c\u0016\u0017\b\u0010\uffddￃ￦\u0012\u0018\u000f\u0007ￃ\u0011\u0012\u0017ￃ\u0018\u0013\u0007\u0004\u0017\bￃ\t\f\u000f\bￃ\u0016", 30 - KeyEvent.getDeadChar(0, 0), 179 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr26);
                            String strConcat = strIntern5.concat(((String) objArr26[0]).intern());
                            int i50 = ((int[]) objArr2[3])[0];
                            int i51 = i50 * i50;
                            int i52 = -(1161753568 * i50);
                            int i53 = (i51 ^ i52) + ((i51 & i52) << 1);
                            int i54 = -(i50 * (-1739265202));
                            int i55 = (i53 ^ i54) + ((i54 & i53) << 1);
                            int i56 = (i55 ^ (-547796207)) + (((-547796207) & i55) << 1);
                            int i57 = i56 >> 21;
                            int i58 = ((i57 ^ (-4095)) + ((i57 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                            int i59 = (i58 & 1) + (i58 | 1);
                            int i60 = (i56 & i59) + (i59 | i56);
                            int i61 = i56 >> 17;
                            int i62 = (((-65535) & i61) + (i61 | (-65535))) / 32768;
                            int i63 = -(((i62 & 1) + (i62 | 1)) ^ i60);
                            int i64 = (i63 ^ 1) + ((i63 & 1) << 1);
                            int i65 = ((i64 >> 16) - 131071) / 65536;
                            int i66 = 887519 / (((-(((i65 ^ 1) + ((i65 & 1) << 1)) + 1)) & i64) * 1411);
                            int i67 = ((int[]) objArr4[3])[0];
                            int i68 = i67 * i67;
                            int i69 = -(1029440066 * i67);
                            int i70 = ((i68 | i69) << 1) - (i68 ^ i69);
                            int i71 = -(i67 * (-1539146088));
                            int i72 = (((i70 | i71) << 1) - (i71 ^ i70)) - 1602441623;
                            int i73 = i72 >> 26;
                            int i74 = (((i73 | SignalFilter.MIN_RSSI) << 1) - (i73 ^ SignalFilter.MIN_RSSI)) / 64;
                            int i75 = (i72 - (~((i74 & 1) + (i74 | 1)))) - 1;
                            int i76 = i72 >> 22;
                            int i77 = ((i76 ^ (-2047)) + ((i76 & (-2047)) << 1)) / 1024;
                            int i78 = -(i75 ^ ((i77 & 1) + (i77 | 1)));
                            int i79 = ((i78 | 1) << 1) - (i78 ^ 1);
                            int i80 = i79 >> 26;
                            int i81 = (((i80 | SignalFilter.MIN_RSSI) << 1) - (i80 ^ SignalFilter.MIN_RSSI)) / 64;
                            sb.append(strConcat.substring(i66 + ((-301806) / (((-(((i81 ^ 1) + ((i81 & 1) << 1)) + 1)) & i79) * 486))));
                            sb.append(bVarC);
                            throw com.assaabloy.seos.c.j.x.b(sb.toString());
                        }
                    }
                    oid = i().oid();
                    if (gVar.e(oid)) {
                        v = (y + 73) % 128;
                        rVarE = this.e.e(oid.seosData());
                        if (rVarE.b()) {
                            this.j = rVarE;
                        } else {
                            this.r = true;
                            this.j = com.assaabloy.seos.c.j.r.a(p());
                        }
                    }
                    if (bVarC == bVar) {
                        e(new Random().nextInt(), new Object[]{this}, -445780491, (int) Process.getStartElapsedRealtime(), Thread.activeCount(), 445780493, Process.myPid());
                    }
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE4 == null) {
                        int iMyTid2 = (Process.myTid() >> 22) + 1105;
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 19;
                        char cCombineMeasuredStates = (char) (3186 - View.combineMeasuredStates(0, 0));
                        byte b14 = (byte) 0;
                        byte b15 = b14;
                        Object[] objArr27 = new Object[1];
                        D(b14, b15, (byte) (b15 | 6), objArr27);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid2, packedPositionChild, cCombineMeasuredStates, -320442717, false, (String) objArr27[0], null);
                    }
                    j2 = ((Field) objE4).getLong(null);
                    if (j2 != -1 || j2 + 1952 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        int iIntValue3 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                        Object[] objArr28 = new Object[i];
                        objArr28[1] = -114503842;
                        objArr28[0] = Integer.valueOf(iIntValue3);
                        byte[] bArr2 = $$d;
                        Object[] objArr29 = new Object[1];
                        E((short) (-bArr2[23]), bArr2[12], (byte) (-bArr2[209]), objArr29);
                        Class<?> cls5 = Class.forName((String) objArr29[0]);
                        short s3 = (short) (-bArr2[23]);
                        Object[] objArr30 = new Object[1];
                        E(s3, (byte) (s3 - 5), (byte) (bArr2[1] - 1), objArr30);
                        String str3 = (String) objArr30[0];
                        Class cls6 = Integer.TYPE;
                        objArr5 = (Object[]) cls5.getMethod(str3, cls6, cls6).invoke(null, objArr28);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE5 == null) {
                            int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 18;
                            char touchSlop = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                            byte b16 = (byte) 0;
                            byte b17 = b16;
                            Object[] objArr31 = new Object[1];
                            D(b16, b17, b17, objArr31);
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, packedPositionGroup, touchSlop, -323822119, false, (String) objArr31[0], null);
                        }
                        ((Field) objE5).set(null, objArr5);
                        try {
                            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                            if (objE6 == null) {
                                int iIndexOf2 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                int packedPositionType = 18 - ExpandableListView.getPackedPositionType(0L);
                                char touchSlop2 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                                byte b18 = (byte) 0;
                                byte b19 = b18;
                                Object[] objArr32 = new Object[1];
                                D(b18, b19, (byte) (b19 | 6), objArr32);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, packedPositionType, touchSlop2, -320442717, false, (String) objArr32[0], null);
                            }
                            ((Field) objE6).set(null, lValueOf2);
                        } catch (Exception unused2) {
                            throw new RuntimeException();
                        }
                    } else {
                        Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE18 == null) {
                            int i82 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1104;
                            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                            char c4 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3185);
                            byte b20 = (byte) 0;
                            byte b21 = b20;
                            Object[] objArr33 = new Object[1];
                            D(b20, b21, b21, objArr33);
                            objE18 = com.assaabloy.mobilekeys.api.internal.e.a(i82, tapTimeout, c4, -323822119, false, (String) objArr33[0], null);
                        }
                        Object[] objArr34 = (Object[]) ((Field) objE18).get(null);
                        objArr5 = new Object[4];
                        objArr5[0] = new int[]{i};
                        objArr5[1] = new int[]{i};
                        objArr5[3] = new int[1];
                        int i83 = ((int[]) objArr34[0])[0];
                        int i84 = ((int[]) objArr34[1])[0];
                        objArr5[i] = (String) objArr34[i];
                        int i85 = (int) Runtime.getRuntime().totalMemory();
                        int i86 = (~((-257589919) | i85)) | 201359366;
                        int i87 = ~i85;
                        int i88 = ((((-28454568) + ((i86 | (~(526354078 | i87))) * 886)) + (((~(i87 | 257589918)) | 470123526) * (-1772))) + ((~(i87 | 470123526)) * 886)) - 114503842;
                        int i89 = (i88 << 13) ^ i88;
                        int i90 = i89 ^ (i89 >>> 17);
                        ((int[]) objArr5[3])[0] = i90 ^ (i90 << 5);
                        c2 = 5;
                    }
                    i10 = ((int[]) objArr5[1])[0];
                    i11 = ((int[]) objArr5[0])[0];
                    if (i11 == i10) {
                        Object[] objArr35 = {new int[]{i}, new int[]{i}, str, new int[1]};
                        int i91 = ((int[]) objArr5[3])[0];
                        int i92 = ((int[]) objArr5[0])[0];
                        int i93 = ((int[]) objArr5[1])[0];
                        String str4 = (String) objArr5[2];
                        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                        int i94 = ~elapsedCpuTime;
                        int i95 = i91 + (-1681291308) + (((~((-30460305) | i94)) | (-697253141) | (~(30460304 | elapsedCpuTime))) * (-564)) + ((~(elapsedCpuTime | (-672084997))) * 1128) + (((~((-697253141) | i94)) | (-702545301)) * 564);
                        int i96 = (i95 << 13) ^ i95;
                        int i97 = i96 ^ (i96 >>> 17);
                        ((int[]) objArr35[3])[0] = i97 ^ (i97 << 5);
                        i12 = 0;
                    } else {
                        new ArrayList().add((String) objArr5[2]);
                        Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                        Object[] objArr36 = {new int[]{i}, new int[]{i}, str, new int[1]};
                        int i98 = ((int[]) objArr5[3])[0];
                        int i99 = ((int[]) objArr5[0])[0];
                        int i100 = ((int[]) objArr5[1])[0];
                        String str5 = (String) objArr5[2];
                        int iMyPid = Process.myPid();
                        int i101 = i98 + 1425832002 + (((~(84327238 | iMyPid)) | 812040683) * (-366)) + (((~(iMyPid | 895941615)) | 426306) * 366);
                        int i102 = (i101 << 13) ^ i101;
                        int i103 = i102 ^ (i102 >>> 17);
                        i12 = 0;
                        ((int[]) objArr36[3])[0] = i103 ^ (i103 << 5);
                    }
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE7 == null) {
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(i12) + 1294;
                        int trimmedLength = 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                        char bitsPerPixel2 = (char) (ImageFormat.getBitsPerPixel(i12) + 1);
                        byte b22 = (byte) i12;
                        Object[] objArr37 = new Object[1];
                        D(b22, b22, (byte) $$a.length, objArr37);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, trimmedLength, bitsPerPixel2, 844058451, false, (String) objArr37[i12], null);
                    }
                    j3 = ((Field) objE7).getLong(null);
                    if (j3 != -1) {
                        y = (v + 31) % 128;
                        if (j3 + 1947 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE15 == null) {
                                int capsMode = 1293 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                int i104 = 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                                char cMyPid = (char) (Process.myPid() >> 22);
                                byte b23 = (byte) 0;
                                byte b24 = b23;
                                Object[] objArr38 = new Object[1];
                                D(b23, b24, (byte) (b24 | 8), objArr38);
                                objE15 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, i104, cMyPid, 899096927, false, (String) objArr38[0], null);
                            }
                            Object[] objArr39 = (Object[]) ((Field) objE15).get(null);
                            objArr6 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                            int i105 = ((int[]) objArr39[0])[0];
                            int i106 = ((int[]) objArr39[1])[0];
                            int iIdentityHashCode3 = System.identityHashCode(this);
                            int i107 = ~iIdentityHashCode3;
                            int i108 = 944016108 + (((~(i107 | 736455098)) | (~(152935757 | i107)) | (-738065920)) * 464) + (((-585130163) | iIdentityHashCode3) * (-464)) + (((~(iIdentityHashCode3 | 736455098)) | (-738065920)) * 464) + 1416047203;
                            int i109 = (i108 << 13) ^ i108;
                            int i110 = i109 ^ (i109 >>> 17);
                            ((int[]) objArr6[2])[0] = i110 ^ (i110 << 5);
                        } else {
                            try {
                                Object[] objArr40 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1416047203};
                                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                                if (objE8 == null) {
                                    int i111 = 1294 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                    int bitsPerPixel3 = 18 - ImageFormat.getBitsPerPixel(0);
                                    char c5 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                    byte b25 = (byte) 0;
                                    byte b26 = b25;
                                    Object[] objArr41 = new Object[1];
                                    D(b25, b26, (byte) (b26 | 7), objArr41);
                                    String str6 = (String) objArr41[0];
                                    Class cls7 = Integer.TYPE;
                                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i111, bitsPerPixel3, c5, -753260241, false, str6, new Class[]{cls7, cls7});
                                }
                                objArr6 = (Object[]) ((Method) objE8).invoke(null, objArr40);
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                if (objE9 == null) {
                                    int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                                    int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                                    byte b27 = (byte) 0;
                                    byte b28 = b27;
                                    Object[] objArr42 = new Object[1];
                                    D(b27, b28, (byte) (b28 | 8), objArr42);
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, iIndexOf3, cIndexOf, 899096927, false, (String) objArr42[0], null);
                                }
                                ((Field) objE9).set(null, objArr6);
                                try {
                                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                                    if (objE10 == null) {
                                        int touchSlop3 = (ViewConfiguration.getTouchSlop() >> 8) + 1293;
                                        int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                                        char c10 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                                        byte b29 = (byte) 0;
                                        Object[] objArr43 = new Object[1];
                                        D(b29, b29, (byte) $$a.length, objArr43);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop3, maximumFlingVelocity, c10, 844058451, false, (String) objArr43[0], null);
                                    }
                                    ((Field) objE10).set(null, lValueOf3);
                                } catch (Exception unused3) {
                                    throw new RuntimeException();
                                }
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause == null) {
                                    throw th2;
                                }
                                throw cause;
                            }
                        }
                    } else {
                        Object[] objArr44 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1416047203};
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                        if (objE8 == null) {
                            int i112 = 1294 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                            int bitsPerPixel4 = 18 - ImageFormat.getBitsPerPixel(0);
                            char c11 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            byte b210 = (byte) 0;
                            byte b211 = b210;
                            Object[] objArr45 = new Object[1];
                            D(b210, b211, (byte) (b211 | 7), objArr45);
                            String str7 = (String) objArr45[0];
                            Class cls8 = Integer.TYPE;
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i112, bitsPerPixel4, c11, -753260241, false, str7, new Class[]{cls8, cls8});
                        }
                        objArr6 = (Object[]) ((Method) objE8).invoke(null, objArr44);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE9 == null) {
                            int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                            int iIndexOf4 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                            byte b212 = (byte) 0;
                            byte b213 = b212;
                            Object[] objArr46 = new Object[1];
                            D(b212, b213, (byte) (b213 | 8), objArr46);
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf3, iIndexOf4, cIndexOf2, 899096927, false, (String) objArr46[0], null);
                        }
                        ((Field) objE9).set(null, objArr6);
                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE10 == null) {
                            int touchSlop4 = (ViewConfiguration.getTouchSlop() >> 8) + 1293;
                            int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                            char c12 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                            byte b214 = (byte) 0;
                            Object[] objArr47 = new Object[1];
                            D(b214, b214, (byte) $$a.length, objArr47);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop4, maximumFlingVelocity2, c12, 844058451, false, (String) objArr47[0], null);
                        }
                        ((Field) objE10).set(null, lValueOf4);
                    }
                    obj = objArr6[1];
                    i13 = ((int[]) obj)[0];
                    obj2 = objArr6[0];
                    i14 = ((int[]) obj2)[0];
                    if (i14 == i13) {
                        Object[] objArr48 = {new int[1], new int[1], new int[1]};
                        int i113 = ((int[]) objArr6[2])[0];
                        int i114 = ((int[]) obj2)[0];
                        int i115 = ((int[]) obj)[0];
                        ((int[]) objArr48[0])[0] = i114;
                        ((int[]) objArr48[1])[0] = i115;
                        int iUptimeMillis = (int) SystemClock.uptimeMillis();
                        int i116 = ~iUptimeMillis;
                        int i117 = i113 + (-1615307400) + (((~((-475324374) | i116)) | 108194967) * 519) + (((~(i116 | (-402920257))) | (~(511115223 | iUptimeMillis))) * (-519)) + (((~(iUptimeMillis | 108194967)) | 475324373) * 519);
                        int i118 = (i117 << 13) ^ i117;
                        int i119 = i118 ^ (i118 >>> 17);
                        ((int[]) objArr48[2])[0] = i119 ^ (i119 << 5);
                        i15 = 0;
                    } else {
                        int[] iArr3 = new int[i14];
                        int i120 = i14 - 1;
                        iArr3[i120] = 1;
                        Toast.makeText((Context) null, iArr3[((i14 * i120) % 2) - 1], 1).show();
                        Object[] objArr49 = {new int[1], new int[1], new int[1]};
                        int i121 = ((int[]) objArr6[2])[0];
                        int i122 = ((int[]) objArr6[0])[0];
                        int i123 = ((int[]) objArr6[1])[0];
                        ((int[]) objArr49[0])[0] = i122;
                        ((int[]) objArr49[1])[0] = i123;
                        int iNextInt = new Random().nextInt();
                        int i124 = i121 + (-545251636) + ((~((~iNextInt) | (-270827521))) * 433) + (((~((-240860775) | iNextInt)) | (-342658567)) * (-433)) + (((~(iNextInt | (-342658567))) | (-511688295)) * 433);
                        int i125 = (i124 << 13) ^ i124;
                        int i126 = i125 ^ (i125 >>> 17);
                        i15 = 0;
                        ((int[]) objArr49[2])[0] = i126 ^ (i126 << 5);
                    }
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE11 == null) {
                        int defaultSize = View.getDefaultSize(i15, i15) + 1217;
                        int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 19;
                        char c13 = (char) (ExpandableListView.getPackedPositionForGroup(i15) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i15) == 0L ? 0 : -1));
                        byte b30 = (byte) i15;
                        byte b31 = b30;
                        Object[] objArr50 = new Object[1];
                        D(b30, b31, (byte) (b31 | 8), objArr50);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, packedPositionGroup2, c13, 1663354293, false, (String) objArr50[i15], null);
                    }
                    j4 = ((Field) objE11).getLong(null);
                    if (j4 != -1 || j4 + 1912 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        Object[] objArr51 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1888902803};
                        objE12 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                        if (objE12 == null) {
                            int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 1217;
                            int touchSlop5 = (ViewConfiguration.getTouchSlop() >> 8) + 19;
                            char c14 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            byte b32 = (byte) 0;
                            byte b33 = b32;
                            Object[] objArr52 = new Object[1];
                            D(b32, b33, (byte) (b33 | 7), objArr52);
                            String str8 = (String) objArr52[0];
                            Class cls9 = Integer.TYPE;
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, touchSlop5, c14, -1463968880, false, str8, new Class[]{cls9, cls9, cls9});
                        }
                        objArr7 = (Object[]) ((Method) objE12).invoke(null, objArr51);
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE13 == null) {
                            int threadPriority = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                            int i127 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18;
                            char cLastIndexOf2 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                            byte b34 = (byte) 0;
                            Object[] objArr53 = new Object[1];
                            D(b34, b34, (byte) $$a.length, objArr53);
                            objE13 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, i127, cLastIndexOf2, 1662870441, false, (String) objArr53[0], null);
                        }
                        ((Field) objE13).set(null, objArr7);
                        try {
                            Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                            if (objE14 == null) {
                                int packedPositionGroup3 = 1217 - ExpandableListView.getPackedPositionGroup(0L);
                                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                                char packedPositionGroup4 = (char) ExpandableListView.getPackedPositionGroup(0L);
                                byte b35 = (byte) 0;
                                byte b36 = b35;
                                Object[] objArr54 = new Object[1];
                                D(b35, b36, (byte) (b36 | 8), objArr54);
                                objE14 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup3, longPressTimeout, packedPositionGroup4, 1663354293, false, (String) objArr54[0], null);
                            }
                            ((Field) objE14).set(null, lValueOf5);
                        } catch (Exception unused4) {
                            throw new RuntimeException();
                        }
                    } else {
                        y = (v + 121) % 128;
                        Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE19 == null) {
                            int trimmedLength2 = 1217 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                            int i128 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 18;
                            char fadingEdgeLength2 = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                            byte b37 = (byte) 0;
                            Object[] objArr55 = new Object[1];
                            D(b37, b37, (byte) $$a.length, objArr55);
                            objE19 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength2, i128, fadingEdgeLength2, 1662870441, false, (String) objArr55[0], null);
                        }
                        Object[] objArr56 = (Object[]) ((Field) objE19).get(null);
                        objArr7 = new Object[10];
                        objArr7[4] = new int[]{i};
                        objArr7[r9] = new int[]{i};
                        objArr7[r3] = new int[1];
                        int i129 = ((int[]) objArr56[4])[0];
                        int i130 = ((int[]) objArr56[8])[0];
                        String str9 = (String) objArr56[c2];
                        String str10 = (String) objArr56[3];
                        String str11 = (String) objArr56[c];
                        String str12 = (String) objArr56[1];
                        String str13 = (String) objArr56[0];
                        String str14 = (String) objArr56[6];
                        String str15 = (String) objArr56[2];
                        objArr7[c2] = str9;
                        objArr7[3] = str10;
                        objArr7[c] = str11;
                        objArr7[1] = str12;
                        objArr7[0] = str13;
                        objArr7[6] = str14;
                        objArr7[2] = str15;
                        int priority = Thread.currentThread().getPriority();
                        int i131 = ~((-706019413) | priority);
                        int i132 = (-1137539406) + ((268447272 | i131) * (-476)) + (i131 * 952) + ((~((~priority) | (-706019413))) * 476) + 1888902803;
                        int i133 = (i132 << 13) ^ i132;
                        int i134 = i133 ^ (i133 >>> 17);
                        ((int[]) objArr7[r3])[0] = i134 ^ (i134 << 5);
                    }
                    i16 = ((int[]) objArr7[r9])[0];
                    i17 = ((int[]) objArr7[4])[0];
                    if (i17 != i16) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((String) objArr7[c2]);
                        arrayList.add((String) objArr7[3]);
                        arrayList.add((String) objArr7[c]);
                        arrayList.add((String) objArr7[1]);
                        arrayList.add((String) objArr7[0]);
                        arrayList.add((String) objArr7[6]);
                        arrayList.add((String) objArr7[2]);
                        throw new RuntimeException(String.valueOf(i17));
                    }
                    Object[] objArr57 = new Object[10];
                    objArr57[4] = new int[]{i};
                    objArr57[r9] = new int[]{i};
                    objArr57[r3] = new int[1];
                    int i135 = ((int[]) objArr7[r3])[0];
                    int i136 = ((int[]) objArr7[4])[0];
                    int i137 = ((int[]) objArr7[r9])[0];
                    String str16 = (String) objArr7[c2];
                    String str17 = (String) objArr7[3];
                    String str18 = (String) objArr7[c];
                    String str19 = (String) objArr7[1];
                    String str20 = (String) objArr7[0];
                    String str21 = (String) objArr7[6];
                    String str22 = (String) objArr7[2];
                    objArr57[c2] = str16;
                    objArr57[3] = str17;
                    objArr57[c] = str18;
                    objArr57[1] = str19;
                    objArr57[0] = str20;
                    objArr57[6] = str21;
                    objArr57[2] = str22;
                    int i138 = ~Process.myPid();
                    int i139 = i135 + 1285870210 + ((~(970444673 | i138)) * 52) + (((~(160941825 | i138)) | (~((-827427202) | i138)) | 809502848) * (-52)) + (((~(i138 | (-160941826))) | 143017472) * 52);
                    int i140 = (i139 << 13) ^ i139;
                    int i141 = i140 ^ (i140 >>> 17);
                    ((int[]) objArr57[r3])[0] = i141 ^ (i141 << 5);
                    return;
                }
                Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE20 == null) {
                    int i142 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1104;
                    int i143 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18;
                    char edgeSlop = (char) (3186 - (ViewConfiguration.getEdgeSlop() >> 16));
                    byte b38 = (byte) 0;
                    c = 7;
                    Object[] objArr58 = new Object[1];
                    D(b38, b38, (byte) $$a.length, objArr58);
                    objE20 = com.assaabloy.mobilekeys.api.internal.e.a(i142, i143, edgeSlop, -319111259, false, (String) objArr58[0], null);
                } else {
                    c = 7;
                }
                Object[] objArr59 = (Object[]) ((Field) objE20).get(null);
                objArr3 = new Object[4];
                objArr3[0] = new int[]{i};
                objArr3[1] = new int[]{i};
                objArr3[3] = new int[1];
                int i144 = ((int[]) objArr59[0])[0];
                int i145 = ((int[]) objArr59[1])[0];
                objArr3[i] = (String) objArr59[i];
                int i146 = ~System.identityHashCode(this);
                int i147 = (-27574076) + (((~(i146 | (-537800725))) | (~((-173131841) | i146))) * (-184)) + ((8390440 | (~((-181522281) | i146)) | (~((-546191165) | i146))) * 184) + 1579569077;
                int i148 = (i147 << 13) ^ i147;
                int i149 = i148 ^ (i148 >>> 17);
                ((int[]) objArr3[3])[0] = i149 ^ (i149 << 5);
                strIntern = strIntern;
                i4 = ((int[]) objArr3[1])[0];
                i5 = ((int[]) objArr3[0])[0];
                if (i5 == i4) {
                    objArr4 = new Object[4];
                    objArr4[0] = new int[]{i36};
                    objArr4[1] = new int[]{i37};
                    objArr4[3] = new int[1];
                    int i310 = ((int[]) objArr3[3])[0];
                    int i311 = ((int[]) objArr3[0])[0];
                    int i312 = ((int[]) objArr3[1])[0];
                    objArr4[i] = (String) objArr3[i];
                    int iIdentityHashCode4 = System.identityHashCode(this);
                    int i313 = i310 + ((((~((-152339459) | iIdentityHashCode4)) | 575357264) * 449) - 227974014) + (((~((~iIdentityHashCode4) | (-152339459))) | 575357264) * 449);
                    int i314 = (i313 << 13) ^ i313;
                    int i410 = i314 ^ (i314 >>> 17);
                    ((int[]) objArr4[3])[0] = i410 ^ (i410 << 5);
                } else {
                    Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                    Object[] objArr210 = new Object[4];
                    objArr210[0] = new int[]{i42};
                    objArr210[1] = new int[]{i43};
                    objArr210[3] = new int[1];
                    int i411 = ((int[]) objArr3[3])[0];
                    int i412 = ((int[]) objArr3[0])[0];
                    int i413 = ((int[]) objArr3[1])[0];
                    objArr210[i] = (String) objArr3[i];
                    int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                    int i414 = 1165417060 + (((~((-733749889) | iFreeMemory2)) | 731914240 | (~(6036443 | iFreeMemory2))) * (-880));
                    int i415 = (~((-733749889) | (~iFreeMemory2))) | (-6036444);
                    int i416 = ~(iFreeMemory2 | 733749888);
                    int i417 = i411 + i414 + ((i415 | i416) * (-880)) + (i416 * 880);
                    int i418 = (i417 << 13) ^ i417;
                    int i419 = i418 ^ (i418 >>> 17);
                    ((int[]) objArr210[3])[0] = i419 ^ (i419 << 5);
                    objArr4 = objArr210;
                }
                bVar = com.assaabloy.seos.c.c.g.b.c;
                c2 = 5;
                if (bVarC != bVar) {
                    y = (v + 61) % 128;
                    if (bVarC != com.assaabloy.seos.c.c.g.b.d) {
                        StringBuilder sb2 = new StringBuilder();
                        Object[] objArr211 = new Object[1];
                        A(5 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, "\u0004\u0003�\u0002\u0002�\u0001�", 8 - Drawable.resolveOpacity(0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 131, objArr211);
                        String strIntern6 = ((String) objArr211[0]).intern();
                        Object[] objArr212 = new Object[1];
                        A(7 - ExpandableListView.getPackedPositionType(0L), false, "\u001c\u0016\u0017\b\u0010\uffddￃ￦\u0012\u0018\u000f\u0007ￃ\u0011\u0012\u0017ￃ\u0018\u0013\u0007\u0004\u0017\bￃ\t\f\u000f\bￃ\u0016", 30 - KeyEvent.getDeadChar(0, 0), 179 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr212);
                        String strConcat2 = strIntern6.concat(((String) objArr212[0]).intern());
                        int i510 = ((int[]) objArr2[3])[0];
                        int i511 = i510 * i510;
                        int i512 = -(1161753568 * i510);
                        int i513 = (i511 ^ i512) + ((i511 & i512) << 1);
                        int i514 = -(i510 * (-1739265202));
                        int i515 = (i513 ^ i514) + ((i514 & i513) << 1);
                        int i516 = (i515 ^ (-547796207)) + (((-547796207) & i515) << 1);
                        int i517 = i516 >> 21;
                        int i518 = ((i517 ^ (-4095)) + ((i517 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                        int i519 = (i518 & 1) + (i518 | 1);
                        int i610 = (i516 & i519) + (i519 | i516);
                        int i611 = i516 >> 17;
                        int i612 = (((-65535) & i611) + (i611 | (-65535))) / 32768;
                        int i613 = -(((i612 & 1) + (i612 | 1)) ^ i610);
                        int i614 = (i613 ^ 1) + ((i613 & 1) << 1);
                        int i615 = ((i614 >> 16) - 131071) / 65536;
                        int i616 = 887519 / (((-(((i615 ^ 1) + ((i615 & 1) << 1)) + 1)) & i614) * 1411);
                        int i617 = ((int[]) objArr4[3])[0];
                        int i618 = i617 * i617;
                        int i619 = -(1029440066 * i617);
                        int i710 = ((i618 | i619) << 1) - (i618 ^ i619);
                        int i711 = -(i617 * (-1539146088));
                        int i712 = (((i710 | i711) << 1) - (i711 ^ i710)) - 1602441623;
                        int i713 = i712 >> 26;
                        int i714 = (((i713 | SignalFilter.MIN_RSSI) << 1) - (i713 ^ SignalFilter.MIN_RSSI)) / 64;
                        int i715 = (i712 - (~((i714 & 1) + (i714 | 1)))) - 1;
                        int i716 = i712 >> 22;
                        int i717 = ((i716 ^ (-2047)) + ((i716 & (-2047)) << 1)) / 1024;
                        int i718 = -(i715 ^ ((i717 & 1) + (i717 | 1)));
                        int i719 = ((i718 | 1) << 1) - (i718 ^ 1);
                        int i810 = i719 >> 26;
                        int i811 = (((i810 | SignalFilter.MIN_RSSI) << 1) - (i810 ^ SignalFilter.MIN_RSSI)) / 64;
                        sb2.append(strConcat2.substring(i616 + ((-301806) / (((-(((i811 ^ 1) + ((i811 & 1) << 1)) + 1)) & i719) * 486))));
                        sb2.append(bVarC);
                        throw com.assaabloy.seos.c.j.x.b(sb2.toString());
                    }
                }
                oid = i().oid();
                if (gVar.e(oid)) {
                    v = (y + 73) % 128;
                    rVarE = this.e.e(oid.seosData());
                    if (rVarE.b()) {
                        this.j = rVarE;
                    } else {
                        this.r = true;
                        this.j = com.assaabloy.seos.c.j.r.a(p());
                    }
                }
                if (bVarC == bVar) {
                    e(new Random().nextInt(), new Object[]{this}, -445780491, (int) Process.getStartElapsedRealtime(), Thread.activeCount(), 445780493, Process.myPid());
                }
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE4 == null) {
                    int iMyTid3 = (Process.myTid() >> 22) + 1105;
                    int packedPositionChild2 = ExpandableListView.getPackedPositionChild(0L) + 19;
                    char cCombineMeasuredStates2 = (char) (3186 - View.combineMeasuredStates(0, 0));
                    byte b110 = (byte) 0;
                    byte b111 = b110;
                    Object[] objArr213 = new Object[1];
                    D(b110, b111, (byte) (b111 | 6), objArr213);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid3, packedPositionChild2, cCombineMeasuredStates2, -320442717, false, (String) objArr213[0], null);
                }
                j2 = ((Field) objE4).getLong(null);
                if (j2 != -1) {
                    int iIntValue4 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr214 = new Object[i];
                    objArr214[1] = -114503842;
                    objArr214[0] = Integer.valueOf(iIntValue4);
                    byte[] bArr3 = $$d;
                    Object[] objArr215 = new Object[1];
                    E((short) (-bArr3[23]), bArr3[12], (byte) (-bArr3[209]), objArr215);
                    Class<?> cls10 = Class.forName((String) objArr215[0]);
                    short s4 = (short) (-bArr3[23]);
                    Object[] objArr310 = new Object[1];
                    E(s4, (byte) (s4 - 5), (byte) (bArr3[1] - 1), objArr310);
                    String str23 = (String) objArr310[0];
                    Class cls11 = Integer.TYPE;
                    objArr5 = (Object[]) cls10.getMethod(str23, cls11, cls11).invoke(null, objArr214);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE5 == null) {
                        int offsetAfter2 = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                        int packedPositionGroup5 = ExpandableListView.getPackedPositionGroup(0L) + 18;
                        char touchSlop6 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                        byte b112 = (byte) 0;
                        byte b113 = b112;
                        Object[] objArr311 = new Object[1];
                        D(b112, b113, b113, objArr311);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter2, packedPositionGroup5, touchSlop6, -323822119, false, (String) objArr311[0], null);
                    }
                    ((Field) objE5).set(null, objArr5);
                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE6 == null) {
                        int iIndexOf5 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        int packedPositionType2 = 18 - ExpandableListView.getPackedPositionType(0L);
                        char touchSlop7 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                        byte b114 = (byte) 0;
                        byte b115 = b114;
                        Object[] objArr312 = new Object[1];
                        D(b114, b115, (byte) (b115 | 6), objArr312);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf5, packedPositionType2, touchSlop7, -320442717, false, (String) objArr312[0], null);
                    }
                    ((Field) objE6).set(null, lValueOf6);
                } else {
                    int iIntValue5 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr216 = new Object[i];
                    objArr216[1] = -114503842;
                    objArr216[0] = Integer.valueOf(iIntValue5);
                    byte[] bArr4 = $$d;
                    Object[] objArr217 = new Object[1];
                    E((short) (-bArr4[23]), bArr4[12], (byte) (-bArr4[209]), objArr217);
                    Class<?> cls12 = Class.forName((String) objArr217[0]);
                    short s10 = (short) (-bArr4[23]);
                    Object[] objArr313 = new Object[1];
                    E(s10, (byte) (s10 - 5), (byte) (bArr4[1] - 1), objArr313);
                    String str24 = (String) objArr313[0];
                    Class cls13 = Integer.TYPE;
                    objArr5 = (Object[]) cls12.getMethod(str24, cls13, cls13).invoke(null, objArr216);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE5 == null) {
                        int offsetAfter3 = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                        int packedPositionGroup6 = ExpandableListView.getPackedPositionGroup(0L) + 18;
                        char touchSlop8 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                        byte b116 = (byte) 0;
                        byte b117 = b116;
                        Object[] objArr314 = new Object[1];
                        D(b116, b117, b117, objArr314);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter3, packedPositionGroup6, touchSlop8, -323822119, false, (String) objArr314[0], null);
                    }
                    ((Field) objE5).set(null, objArr5);
                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE6 == null) {
                        int iIndexOf6 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        int packedPositionType3 = 18 - ExpandableListView.getPackedPositionType(0L);
                        char touchSlop9 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                        byte b118 = (byte) 0;
                        byte b119 = b118;
                        Object[] objArr315 = new Object[1];
                        D(b118, b119, (byte) (b119 | 6), objArr315);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf6, packedPositionType3, touchSlop9, -320442717, false, (String) objArr315[0], null);
                    }
                    ((Field) objE6).set(null, lValueOf7);
                }
                i10 = ((int[]) objArr5[1])[0];
                i11 = ((int[]) objArr5[0])[0];
                if (i11 == i10) {
                    Object[] objArr316 = {new int[]{i92}, new int[]{i93}, str4, new int[1]};
                    int i910 = ((int[]) objArr5[3])[0];
                    int i911 = ((int[]) objArr5[0])[0];
                    int i912 = ((int[]) objArr5[1])[0];
                    String str25 = (String) objArr5[2];
                    int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                    int i913 = ~elapsedCpuTime2;
                    int i914 = i910 + (-1681291308) + (((~((-30460305) | i913)) | (-697253141) | (~(30460304 | elapsedCpuTime2))) * (-564)) + ((~(elapsedCpuTime2 | (-672084997))) * 1128) + (((~((-697253141) | i913)) | (-702545301)) * 564);
                    int i915 = (i914 << 13) ^ i914;
                    int i916 = i915 ^ (i915 >>> 17);
                    ((int[]) objArr316[3])[0] = i916 ^ (i916 << 5);
                    i12 = 0;
                } else {
                    new ArrayList().add((String) objArr5[2]);
                    Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                    Object[] objArr317 = {new int[]{i99}, new int[]{i100}, str5, new int[1]};
                    int i917 = ((int[]) objArr5[3])[0];
                    int i918 = ((int[]) objArr5[0])[0];
                    int i1010 = ((int[]) objArr5[1])[0];
                    String str26 = (String) objArr5[2];
                    int iMyPid2 = Process.myPid();
                    int i1011 = i917 + 1425832002 + (((~(84327238 | iMyPid2)) | 812040683) * (-366)) + (((~(iMyPid2 | 895941615)) | 426306) * 366);
                    int i1012 = (i1011 << 13) ^ i1011;
                    int i1013 = i1012 ^ (i1012 >>> 17);
                    i12 = 0;
                    ((int[]) objArr317[3])[0] = i1013 ^ (i1013 << 5);
                }
                objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE7 == null) {
                    int bitsPerPixel5 = ImageFormat.getBitsPerPixel(i12) + 1294;
                    int trimmedLength3 = 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    char bitsPerPixel6 = (char) (ImageFormat.getBitsPerPixel(i12) + 1);
                    byte b215 = (byte) i12;
                    Object[] objArr318 = new Object[1];
                    D(b215, b215, (byte) $$a.length, objArr318);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel5, trimmedLength3, bitsPerPixel6, 844058451, false, (String) objArr318[i12], null);
                }
                j3 = ((Field) objE7).getLong(null);
                if (j3 != -1) {
                    y = (v + 31) % 128;
                    if (j3 + 1947 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE15 == null) {
                            int capsMode2 = 1293 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            int i1014 = 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                            char cMyPid2 = (char) (Process.myPid() >> 22);
                            byte b216 = (byte) 0;
                            byte b217 = b216;
                            Object[] objArr319 = new Object[1];
                            D(b216, b217, (byte) (b217 | 8), objArr319);
                            objE15 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode2, i1014, cMyPid2, 899096927, false, (String) objArr319[0], null);
                        }
                        Object[] objArr320 = (Object[]) ((Field) objE15).get(null);
                        objArr6 = new Object[]{new int[]{i105}, new int[]{i106}, new int[1]};
                        int i1015 = ((int[]) objArr320[0])[0];
                        int i1016 = ((int[]) objArr320[1])[0];
                        int iIdentityHashCode5 = System.identityHashCode(this);
                        int i1017 = ~iIdentityHashCode5;
                        int i1018 = 944016108 + (((~(i1017 | 736455098)) | (~(152935757 | i1017)) | (-738065920)) * 464) + (((-585130163) | iIdentityHashCode5) * (-464)) + (((~(iIdentityHashCode5 | 736455098)) | (-738065920)) * 464) + 1416047203;
                        int i1019 = (i1018 << 13) ^ i1018;
                        int i1110 = i1019 ^ (i1019 >>> 17);
                        ((int[]) objArr6[2])[0] = i1110 ^ (i1110 << 5);
                    } else {
                        Object[] objArr410 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1416047203};
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                        if (objE8 == null) {
                            int i1111 = 1294 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                            int bitsPerPixel7 = 18 - ImageFormat.getBitsPerPixel(0);
                            char c15 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            byte b218 = (byte) 0;
                            byte b219 = b218;
                            Object[] objArr411 = new Object[1];
                            D(b218, b219, (byte) (b219 | 7), objArr411);
                            String str27 = (String) objArr411[0];
                            Class cls14 = Integer.TYPE;
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i1111, bitsPerPixel7, c15, -753260241, false, str27, new Class[]{cls14, cls14});
                        }
                        objArr6 = (Object[]) ((Method) objE8).invoke(null, objArr410);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE9 == null) {
                            int iLastIndexOf4 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                            int iIndexOf7 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char cIndexOf3 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                            byte b2110 = (byte) 0;
                            byte b2111 = b2110;
                            Object[] objArr412 = new Object[1];
                            D(b2110, b2111, (byte) (b2111 | 8), objArr412);
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf4, iIndexOf7, cIndexOf3, 899096927, false, (String) objArr412[0], null);
                        }
                        ((Field) objE9).set(null, objArr6);
                        Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE10 == null) {
                            int touchSlop10 = (ViewConfiguration.getTouchSlop() >> 8) + 1293;
                            int maximumFlingVelocity3 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                            char c16 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                            byte b2112 = (byte) 0;
                            Object[] objArr413 = new Object[1];
                            D(b2112, b2112, (byte) $$a.length, objArr413);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop10, maximumFlingVelocity3, c16, 844058451, false, (String) objArr413[0], null);
                        }
                        ((Field) objE10).set(null, lValueOf8);
                    }
                } else {
                    Object[] objArr414 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1416047203};
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE8 == null) {
                        int i1112 = 1294 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int bitsPerPixel8 = 18 - ImageFormat.getBitsPerPixel(0);
                        char c17 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        byte b2113 = (byte) 0;
                        byte b2114 = b2113;
                        Object[] objArr415 = new Object[1];
                        D(b2113, b2114, (byte) (b2114 | 7), objArr415);
                        String str28 = (String) objArr415[0];
                        Class cls15 = Integer.TYPE;
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i1112, bitsPerPixel8, c17, -753260241, false, str28, new Class[]{cls15, cls15});
                    }
                    objArr6 = (Object[]) ((Method) objE8).invoke(null, objArr414);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE9 == null) {
                        int iLastIndexOf5 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                        int iIndexOf8 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                        char cIndexOf4 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                        byte b2115 = (byte) 0;
                        byte b2116 = b2115;
                        Object[] objArr416 = new Object[1];
                        D(b2115, b2116, (byte) (b2116 | 8), objArr416);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf5, iIndexOf8, cIndexOf4, 899096927, false, (String) objArr416[0], null);
                    }
                    ((Field) objE9).set(null, objArr6);
                    Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE10 == null) {
                        int touchSlop11 = (ViewConfiguration.getTouchSlop() >> 8) + 1293;
                        int maximumFlingVelocity4 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                        char c18 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                        byte b2117 = (byte) 0;
                        Object[] objArr417 = new Object[1];
                        D(b2117, b2117, (byte) $$a.length, objArr417);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop11, maximumFlingVelocity4, c18, 844058451, false, (String) objArr417[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf9);
                }
                obj = objArr6[1];
                i13 = ((int[]) obj)[0];
                obj2 = objArr6[0];
                i14 = ((int[]) obj2)[0];
                if (i14 == i13) {
                    Object[] objArr418 = {new int[1], new int[1], new int[1]};
                    int i1113 = ((int[]) objArr6[2])[0];
                    int i1114 = ((int[]) obj2)[0];
                    int i1115 = ((int[]) obj)[0];
                    ((int[]) objArr418[0])[0] = i1114;
                    ((int[]) objArr418[1])[0] = i1115;
                    int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
                    int i1116 = ~iUptimeMillis2;
                    int i1117 = i1113 + (-1615307400) + (((~((-475324374) | i1116)) | 108194967) * 519) + (((~(i1116 | (-402920257))) | (~(511115223 | iUptimeMillis2))) * (-519)) + (((~(iUptimeMillis2 | 108194967)) | 475324373) * 519);
                    int i1118 = (i1117 << 13) ^ i1117;
                    int i1119 = i1118 ^ (i1118 >>> 17);
                    ((int[]) objArr418[2])[0] = i1119 ^ (i1119 << 5);
                    i15 = 0;
                } else {
                    int[] iArr4 = new int[i14];
                    int i1210 = i14 - 1;
                    iArr4[i1210] = 1;
                    Toast.makeText((Context) null, iArr4[((i14 * i1210) % 2) - 1], 1).show();
                    Object[] objArr419 = {new int[1], new int[1], new int[1]};
                    int i1211 = ((int[]) objArr6[2])[0];
                    int i1212 = ((int[]) objArr6[0])[0];
                    int i1213 = ((int[]) objArr6[1])[0];
                    ((int[]) objArr419[0])[0] = i1212;
                    ((int[]) objArr419[1])[0] = i1213;
                    int iNextInt2 = new Random().nextInt();
                    int i1214 = i1211 + (-545251636) + ((~((~iNextInt2) | (-270827521))) * 433) + (((~((-240860775) | iNextInt2)) | (-342658567)) * (-433)) + (((~(iNextInt2 | (-342658567))) | (-511688295)) * 433);
                    int i1215 = (i1214 << 13) ^ i1214;
                    int i1216 = i1215 ^ (i1215 >>> 17);
                    i15 = 0;
                    ((int[]) objArr419[2])[0] = i1216 ^ (i1216 << 5);
                }
                objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE11 == null) {
                    int defaultSize2 = View.getDefaultSize(i15, i15) + 1217;
                    int packedPositionGroup7 = ExpandableListView.getPackedPositionGroup(0L) + 19;
                    char c19 = (char) (ExpandableListView.getPackedPositionForGroup(i15) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i15) == 0L ? 0 : -1));
                    byte b39 = (byte) i15;
                    byte b310 = b39;
                    Object[] objArr510 = new Object[1];
                    D(b39, b310, (byte) (b310 | 8), objArr510);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize2, packedPositionGroup7, c19, 1663354293, false, (String) objArr510[i15], null);
                }
                j4 = ((Field) objE11).getLong(null);
                if (j4 != -1) {
                    Object[] objArr511 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1888902803};
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                    if (objE12 == null) {
                        int tapTimeout3 = (ViewConfiguration.getTapTimeout() >> 16) + 1217;
                        int touchSlop12 = (ViewConfiguration.getTouchSlop() >> 8) + 19;
                        char c110 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        byte b311 = (byte) 0;
                        byte b312 = b311;
                        Object[] objArr512 = new Object[1];
                        D(b311, b312, (byte) (b312 | 7), objArr512);
                        String str29 = (String) objArr512[0];
                        Class cls16 = Integer.TYPE;
                        objE12 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout3, touchSlop12, c110, -1463968880, false, str29, new Class[]{cls16, cls16, cls16});
                    }
                    objArr7 = (Object[]) ((Method) objE12).invoke(null, objArr511);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE13 == null) {
                        int threadPriority2 = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                        int i1217 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18;
                        char cLastIndexOf3 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                        byte b313 = (byte) 0;
                        Object[] objArr513 = new Object[1];
                        D(b313, b313, (byte) $$a.length, objArr513);
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority2, i1217, cLastIndexOf3, 1662870441, false, (String) objArr513[0], null);
                    }
                    ((Field) objE13).set(null, objArr7);
                    Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE14 == null) {
                        int packedPositionGroup8 = 1217 - ExpandableListView.getPackedPositionGroup(0L);
                        int longPressTimeout2 = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                        char packedPositionGroup9 = (char) ExpandableListView.getPackedPositionGroup(0L);
                        byte b314 = (byte) 0;
                        byte b315 = b314;
                        Object[] objArr514 = new Object[1];
                        D(b314, b315, (byte) (b315 | 8), objArr514);
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup8, longPressTimeout2, packedPositionGroup9, 1663354293, false, (String) objArr514[0], null);
                    }
                    ((Field) objE14).set(null, lValueOf10);
                } else {
                    Object[] objArr515 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1888902803};
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                    if (objE12 == null) {
                        int tapTimeout4 = (ViewConfiguration.getTapTimeout() >> 16) + 1217;
                        int touchSlop13 = (ViewConfiguration.getTouchSlop() >> 8) + 19;
                        char c111 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        byte b316 = (byte) 0;
                        byte b317 = b316;
                        Object[] objArr516 = new Object[1];
                        D(b316, b317, (byte) (b317 | 7), objArr516);
                        String str210 = (String) objArr516[0];
                        Class cls17 = Integer.TYPE;
                        objE12 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout4, touchSlop13, c111, -1463968880, false, str210, new Class[]{cls17, cls17, cls17});
                    }
                    objArr7 = (Object[]) ((Method) objE12).invoke(null, objArr515);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE13 == null) {
                        int threadPriority3 = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                        int i1218 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18;
                        char cLastIndexOf4 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                        byte b318 = (byte) 0;
                        Object[] objArr517 = new Object[1];
                        D(b318, b318, (byte) $$a.length, objArr517);
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority3, i1218, cLastIndexOf4, 1662870441, false, (String) objArr517[0], null);
                    }
                    ((Field) objE13).set(null, objArr7);
                    Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE14 == null) {
                        int packedPositionGroup10 = 1217 - ExpandableListView.getPackedPositionGroup(0L);
                        int longPressTimeout3 = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                        char packedPositionGroup11 = (char) ExpandableListView.getPackedPositionGroup(0L);
                        byte b319 = (byte) 0;
                        byte b3110 = b319;
                        Object[] objArr518 = new Object[1];
                        D(b319, b3110, (byte) (b3110 | 8), objArr518);
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup10, longPressTimeout3, packedPositionGroup11, 1663354293, false, (String) objArr518[0], null);
                    }
                    ((Field) objE14).set(null, lValueOf11);
                }
                i16 = ((int[]) objArr7[r9])[0];
                i17 = ((int[]) objArr7[4])[0];
                if (i17 != i16) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add((String) objArr7[c2]);
                    arrayList2.add((String) objArr7[3]);
                    arrayList2.add((String) objArr7[c]);
                    arrayList2.add((String) objArr7[1]);
                    arrayList2.add((String) objArr7[0]);
                    arrayList2.add((String) objArr7[6]);
                    arrayList2.add((String) objArr7[2]);
                    throw new RuntimeException(String.valueOf(i17));
                }
                Object[] objArr519 = new Object[10];
                objArr519[4] = new int[]{i136};
                objArr519[r9] = new int[]{i137};
                objArr519[r3] = new int[1];
                int i1310 = ((int[]) objArr7[r3])[0];
                int i1311 = ((int[]) objArr7[4])[0];
                int i1312 = ((int[]) objArr7[r9])[0];
                String str110 = (String) objArr7[c2];
                String str111 = (String) objArr7[3];
                String str112 = (String) objArr7[c];
                String str113 = (String) objArr7[1];
                String str211 = (String) objArr7[0];
                String str212 = (String) objArr7[6];
                String str213 = (String) objArr7[2];
                objArr519[c2] = str110;
                objArr519[3] = str111;
                objArr519[c] = str112;
                objArr519[1] = str113;
                objArr519[0] = str211;
                objArr519[6] = str212;
                objArr519[2] = str213;
                int i1313 = ~Process.myPid();
                int i1314 = i1310 + 1285870210 + ((~(970444673 | i1313)) * 52) + (((~(160941825 | i1313)) | (~((-827427202) | i1313)) | 809502848) * (-52)) + (((~(i1313 | (-160941826))) | 143017472) * 52);
                int i1410 = (i1314 << 13) ^ i1314;
                int i1411 = i1410 ^ (i1410 >>> 17);
                ((int[]) objArr519[r3])[0] = i1411 ^ (i1411 << 5);
                return;
            }
            i = 2;
            Object[] objArr60 = new Object[4];
            objArr60[3] = -20666832;
            objArr60[i] = 0;
            objArr60[1] = Integer.valueOf(iIntValue);
            objArr60[0] = applicationContext2;
            byte[] bArr5 = $$d;
            Object[] objArr61 = new Object[1];
            E((short) (bArr5[1] - 1), bArr5[28], (byte) (-bArr5[209]), objArr61);
            Class<?> cls18 = Class.forName((String) objArr61[0]);
            Object[] objArr62 = new Object[1];
            E((short) 25, (byte) 45, bArr5[9], objArr62);
            String str30 = (String) objArr62[0];
            Object[] objArr63 = new Object[1];
            F("\uffc9\uffff\u0004\n\r\uffff\t￼\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe", 23 - (Process.myTid() >> 22), true, (Process.myPid() >> 22) + 8, (ViewConfiguration.getPressedStateDuration() >> 16) + 113, objArr63);
            Class<?> cls19 = Class.forName((String) objArr63[0]);
            Class cls20 = Integer.TYPE;
            objArr = (Object[]) cls18.getMethod(str30, cls19, cls20, cls20, cls20).invoke(null, objArr60);
            if (applicationContext2 != null) {
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE21 == null) {
                    int iAxisFromString = 1104 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    int iLastIndexOf6 = 17 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    char edgeSlop2 = (char) (3186 - (ViewConfiguration.getEdgeSlop() >> 16));
                    byte b40 = (byte) 0;
                    byte b41 = b40;
                    Object[] objArr64 = new Object[1];
                    D(b40, b41, (byte) (b41 + 5), objArr64);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, iLastIndexOf6, edgeSlop2, -319531486, false, (String) objArr64[0], null);
                }
                ((Field) objE21).set(null, objArr);
                try {
                    Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                    if (objE22 == null) {
                        int edgeSlop3 = (ViewConfiguration.getEdgeSlop() >> 16) + 1105;
                        int absoluteGravity = 18 - Gravity.getAbsoluteGravity(0, 0);
                        char cLastIndexOf5 = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                        byte b42 = (byte) 0;
                        byte b43 = b42;
                        Object[] objArr65 = new Object[1];
                        D(b42, b43, (byte) (b43 | 8), objArr65);
                        objE22 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop3, absoluteGravity, cLastIndexOf5, -335408735, false, (String) objArr65[0], null);
                    }
                    ((Field) objE22).set(null, lValueOf12);
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            }
            i2 = ((int[]) objArr[1])[0];
            i3 = ((int[]) objArr[0])[0];
            if (i3 == i2) {
                throw new RuntimeException(String.valueOf(i3));
            }
            y = (v + 67) % 128;
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i28};
            objArr2[1] = new int[]{i29};
            objArr2[3] = new int[1];
            int i210 = ((int[]) objArr[3])[0];
            int i211 = ((int[]) objArr[0])[0];
            int i212 = ((int[]) objArr[1])[0];
            objArr2[i] = (String) objArr[i];
            int i315 = ~((int) SystemClock.elapsedRealtime());
            int i316 = i210 + (-563413668) + (((-173588483) | i315) * 494) + (((~(i315 | 554120593)) | (-727704707)) * 494);
            int i317 = (i316 << 13) ^ i316;
            int i318 = i317 ^ (i317 >>> 17);
            ((int[]) objArr2[3])[0] = i318 ^ (i318 << 5);
            y = (v + 93) % 128;
            bVarC = this.e.c(gVar);
            objE = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
            if (objE == null) {
                int mirror2 = 1153 - AndroidCharacter.getMirror('0');
                int keyRepeatTimeout2 = 18 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                char pressedStateDuration2 = (char) (3186 - (ViewConfiguration.getPressedStateDuration() >> 16));
                byte b44 = (byte) 0;
                byte b120 = b44;
                Object[] objArr110 = new Object[1];
                D(b44, b120, (byte) (b120 | 7), objArr110);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(mirror2, keyRepeatTimeout2, pressedStateDuration2, -334464736, false, (String) objArr110[0], null);
            }
            j = ((Field) objE).getLong(null);
            if (j != -1) {
                c = 7;
                Object[] objArr111 = new Object[1];
                A((ViewConfiguration.getFadingEdgeLength() >> 16) + 18, true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", Drawable.resolveOpacity(0, 0) + 26, 184 - KeyEvent.normalizeMetaState(0), objArr111);
                Class<?> cls21 = Class.forName(((String) objArr111[0]).intern());
                Object[] objArr112 = new Object[1];
                z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18, objArr112);
                applicationContext = (Context) cls21.getMethod(((String) objArr112[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                int iIntValue6 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr113 = new Object[3];
                objArr113[i] = -1926844779;
                objArr113[1] = Integer.valueOf(iIntValue6);
                objArr113[0] = applicationContext;
                byte[] bArr6 = $$d;
                context = applicationContext;
                Object[] objArr114 = new Object[1];
                E((short) 25, bArr6[28], (byte) (-bArr6[209]), objArr114);
                Class<?> cls22 = Class.forName((String) objArr114[0]);
                short s11 = (short) (-bArr6[23]);
                Object[] objArr218 = new Object[1];
                E(s11, (byte) (s11 - 5), (byte) (bArr6[1] - 1), objArr218);
                String str31 = (String) objArr218[0];
                Object[] objArr219 = new Object[1];
                F("\uffc9\uffff\u0004\n\r\uffff\t￼\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe", 23 - (Process.myTid() >> 22), true, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 7, 113 - View.combineMeasuredStates(0, 0), objArr219);
                Class<?> cls23 = Class.forName((String) objArr219[0]);
                Class cls24 = Integer.TYPE;
                objArr3 = (Object[]) cls22.getMethod(str31, cls23, cls24, cls24).invoke(null, objArr113);
                if (context != null) {
                    v = (y + 25) % 128;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE2 == null) {
                        int iResolveOpacity2 = 1105 - Drawable.resolveOpacity(0, 0);
                        int i319 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        char deadChar2 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                        byte b121 = (byte) 0;
                        Object[] objArr220 = new Object[1];
                        D(b121, b121, (byte) $$a.length, objArr220);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity2, i319, deadChar2, -319111259, false, (String) objArr220[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE3 == null) {
                        int gidForName2 = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
                        int iMyTid4 = 18 - (Process.myTid() >> 22);
                        char cLastIndexOf6 = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                        byte b122 = (byte) 0;
                        byte b123 = b122;
                        Object[] objArr221 = new Object[1];
                        D(b122, b123, (byte) (b123 | 7), objArr221);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName2, iMyTid4, cLastIndexOf6, -334464736, false, (String) objArr221[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf13);
                } else {
                    strIntern = strIntern;
                }
            } else {
                c = 7;
                Object[] objArr115 = new Object[1];
                A((ViewConfiguration.getFadingEdgeLength() >> 16) + 18, true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", Drawable.resolveOpacity(0, 0) + 26, 184 - KeyEvent.normalizeMetaState(0), objArr115);
                Class<?> cls25 = Class.forName(((String) objArr115[0]).intern());
                Object[] objArr116 = new Object[1];
                z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18, objArr116);
                applicationContext = (Context) cls25.getMethod(((String) objArr116[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                int iIntValue7 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr117 = new Object[3];
                objArr117[i] = -1926844779;
                objArr117[1] = Integer.valueOf(iIntValue7);
                objArr117[0] = applicationContext;
                byte[] bArr7 = $$d;
                context = applicationContext;
                Object[] objArr118 = new Object[1];
                E((short) 25, bArr7[28], (byte) (-bArr7[209]), objArr118);
                Class<?> cls26 = Class.forName((String) objArr118[0]);
                short s12 = (short) (-bArr7[23]);
                Object[] objArr2110 = new Object[1];
                E(s12, (byte) (s12 - 5), (byte) (bArr7[1] - 1), objArr2110);
                String str32 = (String) objArr2110[0];
                Object[] objArr2111 = new Object[1];
                F("\uffc9\uffff\u0004\n\r\uffff\t￼\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe", 23 - (Process.myTid() >> 22), true, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 7, 113 - View.combineMeasuredStates(0, 0), objArr2111);
                Class<?> cls27 = Class.forName((String) objArr2111[0]);
                Class cls28 = Integer.TYPE;
                objArr3 = (Object[]) cls26.getMethod(str32, cls27, cls28, cls28).invoke(null, objArr117);
                if (context != null) {
                    v = (y + 25) % 128;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE2 == null) {
                        int iResolveOpacity3 = 1105 - Drawable.resolveOpacity(0, 0);
                        int i3110 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        char deadChar3 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                        byte b124 = (byte) 0;
                        Object[] objArr222 = new Object[1];
                        D(b124, b124, (byte) $$a.length, objArr222);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity3, i3110, deadChar3, -319111259, false, (String) objArr222[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf14 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE3 == null) {
                        int gidForName3 = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
                        int iMyTid5 = 18 - (Process.myTid() >> 22);
                        char cLastIndexOf7 = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                        byte b125 = (byte) 0;
                        byte b126 = b125;
                        Object[] objArr223 = new Object[1];
                        D(b125, b126, (byte) (b126 | 7), objArr223);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName3, iMyTid5, cLastIndexOf7, -334464736, false, (String) objArr223[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf14);
                } else {
                    strIntern = strIntern;
                }
            }
            i4 = ((int[]) objArr3[1])[0];
            i5 = ((int[]) objArr3[0])[0];
            if (i5 == i4) {
                objArr4 = new Object[4];
                objArr4[0] = new int[]{i311};
                objArr4[1] = new int[]{i312};
                objArr4[3] = new int[1];
                int i3111 = ((int[]) objArr3[3])[0];
                int i3112 = ((int[]) objArr3[0])[0];
                int i3113 = ((int[]) objArr3[1])[0];
                objArr4[i] = (String) objArr3[i];
                int iIdentityHashCode6 = System.identityHashCode(this);
                int i3114 = i3111 + ((((~((-152339459) | iIdentityHashCode6)) | 575357264) * 449) - 227974014) + (((~((~iIdentityHashCode6) | (-152339459))) | 575357264) * 449);
                int i3115 = (i3114 << 13) ^ i3114;
                int i4110 = i3115 ^ (i3115 >>> 17);
                ((int[]) objArr4[3])[0] = i4110 ^ (i4110 << 5);
            } else {
                Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                Object[] objArr2112 = new Object[4];
                objArr2112[0] = new int[]{i412};
                objArr2112[1] = new int[]{i413};
                objArr2112[3] = new int[1];
                int i4111 = ((int[]) objArr3[3])[0];
                int i4112 = ((int[]) objArr3[0])[0];
                int i4113 = ((int[]) objArr3[1])[0];
                objArr2112[i] = (String) objArr3[i];
                int iFreeMemory3 = (int) Runtime.getRuntime().freeMemory();
                int i4114 = 1165417060 + (((~((-733749889) | iFreeMemory3)) | 731914240 | (~(6036443 | iFreeMemory3))) * (-880));
                int i4115 = (~((-733749889) | (~iFreeMemory3))) | (-6036444);
                int i4116 = ~(iFreeMemory3 | 733749888);
                int i4117 = i4111 + i4114 + ((i4115 | i4116) * (-880)) + (i4116 * 880);
                int i4118 = (i4117 << 13) ^ i4117;
                int i4119 = i4118 ^ (i4118 >>> 17);
                ((int[]) objArr2112[3])[0] = i4119 ^ (i4119 << 5);
                objArr4 = objArr2112;
            }
            bVar = com.assaabloy.seos.c.c.g.b.c;
            c2 = 5;
            if (bVarC != bVar) {
                y = (v + 61) % 128;
                if (bVarC != com.assaabloy.seos.c.c.g.b.d) {
                    StringBuilder sb3 = new StringBuilder();
                    Object[] objArr2113 = new Object[1];
                    A(5 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), true, "\u0004\u0003�\u0002\u0002�\u0001�", 8 - Drawable.resolveOpacity(0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 131, objArr2113);
                    String strIntern7 = ((String) objArr2113[0]).intern();
                    Object[] objArr2114 = new Object[1];
                    A(7 - ExpandableListView.getPackedPositionType(0L), false, "\u001c\u0016\u0017\b\u0010\uffddￃ￦\u0012\u0018\u000f\u0007ￃ\u0011\u0012\u0017ￃ\u0018\u0013\u0007\u0004\u0017\bￃ\t\f\u000f\bￃ\u0016", 30 - KeyEvent.getDeadChar(0, 0), 179 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr2114);
                    String strConcat3 = strIntern7.concat(((String) objArr2114[0]).intern());
                    int i5110 = ((int[]) objArr2[3])[0];
                    int i5111 = i5110 * i5110;
                    int i5112 = -(1161753568 * i5110);
                    int i5113 = (i5111 ^ i5112) + ((i5111 & i5112) << 1);
                    int i5114 = -(i5110 * (-1739265202));
                    int i5115 = (i5113 ^ i5114) + ((i5114 & i5113) << 1);
                    int i5116 = (i5115 ^ (-547796207)) + (((-547796207) & i5115) << 1);
                    int i5117 = i5116 >> 21;
                    int i5118 = ((i5117 ^ (-4095)) + ((i5117 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                    int i5119 = (i5118 & 1) + (i5118 | 1);
                    int i6110 = (i5116 & i5119) + (i5119 | i5116);
                    int i6111 = i5116 >> 17;
                    int i6112 = (((-65535) & i6111) + (i6111 | (-65535))) / 32768;
                    int i6113 = -(((i6112 & 1) + (i6112 | 1)) ^ i6110);
                    int i6114 = (i6113 ^ 1) + ((i6113 & 1) << 1);
                    int i6115 = ((i6114 >> 16) - 131071) / 65536;
                    int i6116 = 887519 / (((-(((i6115 ^ 1) + ((i6115 & 1) << 1)) + 1)) & i6114) * 1411);
                    int i6117 = ((int[]) objArr4[3])[0];
                    int i6118 = i6117 * i6117;
                    int i6119 = -(1029440066 * i6117);
                    int i7110 = ((i6118 | i6119) << 1) - (i6118 ^ i6119);
                    int i7111 = -(i6117 * (-1539146088));
                    int i7112 = (((i7110 | i7111) << 1) - (i7111 ^ i7110)) - 1602441623;
                    int i7113 = i7112 >> 26;
                    int i7114 = (((i7113 | SignalFilter.MIN_RSSI) << 1) - (i7113 ^ SignalFilter.MIN_RSSI)) / 64;
                    int i7115 = (i7112 - (~((i7114 & 1) + (i7114 | 1)))) - 1;
                    int i7116 = i7112 >> 22;
                    int i7117 = ((i7116 ^ (-2047)) + ((i7116 & (-2047)) << 1)) / 1024;
                    int i7118 = -(i7115 ^ ((i7117 & 1) + (i7117 | 1)));
                    int i7119 = ((i7118 | 1) << 1) - (i7118 ^ 1);
                    int i812 = i7119 >> 26;
                    int i813 = (((i812 | SignalFilter.MIN_RSSI) << 1) - (i812 ^ SignalFilter.MIN_RSSI)) / 64;
                    sb3.append(strConcat3.substring(i6116 + ((-301806) / (((-(((i813 ^ 1) + ((i813 & 1) << 1)) + 1)) & i7119) * 486))));
                    sb3.append(bVarC);
                    throw com.assaabloy.seos.c.j.x.b(sb3.toString());
                }
            }
            oid = i().oid();
            if (gVar.e(oid)) {
                v = (y + 73) % 128;
                rVarE = this.e.e(oid.seosData());
                if (rVarE.b()) {
                    this.j = rVarE;
                } else {
                    this.r = true;
                    this.j = com.assaabloy.seos.c.j.r.a(p());
                }
            }
            if (bVarC == bVar) {
                e(new Random().nextInt(), new Object[]{this}, -445780491, (int) Process.getStartElapsedRealtime(), Thread.activeCount(), 445780493, Process.myPid());
            }
            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE4 == null) {
                int iMyTid6 = (Process.myTid() >> 22) + 1105;
                int packedPositionChild3 = ExpandableListView.getPackedPositionChild(0L) + 19;
                char cCombineMeasuredStates3 = (char) (3186 - View.combineMeasuredStates(0, 0));
                byte b1110 = (byte) 0;
                byte b1111 = b1110;
                Object[] objArr2115 = new Object[1];
                D(b1110, b1111, (byte) (b1111 | 6), objArr2115);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid6, packedPositionChild3, cCombineMeasuredStates3, -320442717, false, (String) objArr2115[0], null);
            }
            j2 = ((Field) objE4).getLong(null);
            if (j2 != -1) {
                int iIntValue8 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr2116 = new Object[i];
                objArr2116[1] = -114503842;
                objArr2116[0] = Integer.valueOf(iIntValue8);
                byte[] bArr8 = $$d;
                Object[] objArr2117 = new Object[1];
                E((short) (-bArr8[23]), bArr8[12], (byte) (-bArr8[209]), objArr2117);
                Class<?> cls110 = Class.forName((String) objArr2117[0]);
                short s13 = (short) (-bArr8[23]);
                Object[] objArr3110 = new Object[1];
                E(s13, (byte) (s13 - 5), (byte) (bArr8[1] - 1), objArr3110);
                String str214 = (String) objArr3110[0];
                Class cls111 = Integer.TYPE;
                objArr5 = (Object[]) cls110.getMethod(str214, cls111, cls111).invoke(null, objArr2116);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE5 == null) {
                    int offsetAfter4 = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                    int packedPositionGroup12 = ExpandableListView.getPackedPositionGroup(0L) + 18;
                    char touchSlop14 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                    byte b1112 = (byte) 0;
                    byte b1113 = b1112;
                    Object[] objArr3111 = new Object[1];
                    D(b1112, b1113, b1113, objArr3111);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter4, packedPositionGroup12, touchSlop14, -323822119, false, (String) objArr3111[0], null);
                }
                ((Field) objE5).set(null, objArr5);
                Long lValueOf15 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE6 == null) {
                    int iIndexOf9 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    int packedPositionType4 = 18 - ExpandableListView.getPackedPositionType(0L);
                    char touchSlop15 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                    byte b1114 = (byte) 0;
                    byte b1115 = b1114;
                    Object[] objArr3112 = new Object[1];
                    D(b1114, b1115, (byte) (b1115 | 6), objArr3112);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf9, packedPositionType4, touchSlop15, -320442717, false, (String) objArr3112[0], null);
                }
                ((Field) objE6).set(null, lValueOf15);
            } else {
                int iIntValue9 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr2118 = new Object[i];
                objArr2118[1] = -114503842;
                objArr2118[0] = Integer.valueOf(iIntValue9);
                byte[] bArr9 = $$d;
                Object[] objArr2119 = new Object[1];
                E((short) (-bArr9[23]), bArr9[12], (byte) (-bArr9[209]), objArr2119);
                Class<?> cls112 = Class.forName((String) objArr2119[0]);
                short s14 = (short) (-bArr9[23]);
                Object[] objArr3113 = new Object[1];
                E(s14, (byte) (s14 - 5), (byte) (bArr9[1] - 1), objArr3113);
                String str215 = (String) objArr3113[0];
                Class cls113 = Integer.TYPE;
                objArr5 = (Object[]) cls112.getMethod(str215, cls113, cls113).invoke(null, objArr2118);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE5 == null) {
                    int offsetAfter5 = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                    int packedPositionGroup13 = ExpandableListView.getPackedPositionGroup(0L) + 18;
                    char touchSlop16 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                    byte b1116 = (byte) 0;
                    byte b1117 = b1116;
                    Object[] objArr3114 = new Object[1];
                    D(b1116, b1117, b1117, objArr3114);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter5, packedPositionGroup13, touchSlop16, -323822119, false, (String) objArr3114[0], null);
                }
                ((Field) objE5).set(null, objArr5);
                Long lValueOf16 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE6 == null) {
                    int iIndexOf10 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    int packedPositionType5 = 18 - ExpandableListView.getPackedPositionType(0L);
                    char touchSlop17 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                    byte b1118 = (byte) 0;
                    byte b1119 = b1118;
                    Object[] objArr3115 = new Object[1];
                    D(b1118, b1119, (byte) (b1119 | 6), objArr3115);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf10, packedPositionType5, touchSlop17, -320442717, false, (String) objArr3115[0], null);
                }
                ((Field) objE6).set(null, lValueOf16);
            }
            i10 = ((int[]) objArr5[1])[0];
            i11 = ((int[]) objArr5[0])[0];
            if (i11 == i10) {
                Object[] objArr3116 = {new int[]{i911}, new int[]{i912}, str25, new int[1]};
                int i919 = ((int[]) objArr5[3])[0];
                int i9110 = ((int[]) objArr5[0])[0];
                int i9111 = ((int[]) objArr5[1])[0];
                String str216 = (String) objArr5[2];
                int elapsedCpuTime3 = (int) Process.getElapsedCpuTime();
                int i9112 = ~elapsedCpuTime3;
                int i9113 = i919 + (-1681291308) + (((~((-30460305) | i9112)) | (-697253141) | (~(30460304 | elapsedCpuTime3))) * (-564)) + ((~(elapsedCpuTime3 | (-672084997))) * 1128) + (((~((-697253141) | i9112)) | (-702545301)) * 564);
                int i9114 = (i9113 << 13) ^ i9113;
                int i9115 = i9114 ^ (i9114 >>> 17);
                ((int[]) objArr3116[3])[0] = i9115 ^ (i9115 << 5);
                i12 = 0;
            } else {
                new ArrayList().add((String) objArr5[2]);
                Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                Object[] objArr3117 = {new int[]{i918}, new int[]{i1010}, str26, new int[1]};
                int i9116 = ((int[]) objArr5[3])[0];
                int i9117 = ((int[]) objArr5[0])[0];
                int i10110 = ((int[]) objArr5[1])[0];
                String str217 = (String) objArr5[2];
                int iMyPid3 = Process.myPid();
                int i10111 = i9116 + 1425832002 + (((~(84327238 | iMyPid3)) | 812040683) * (-366)) + (((~(iMyPid3 | 895941615)) | 426306) * 366);
                int i10112 = (i10111 << 13) ^ i10111;
                int i10113 = i10112 ^ (i10112 >>> 17);
                i12 = 0;
                ((int[]) objArr3117[3])[0] = i10113 ^ (i10113 << 5);
            }
            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
            if (objE7 == null) {
                int bitsPerPixel9 = ImageFormat.getBitsPerPixel(i12) + 1294;
                int trimmedLength4 = 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                char bitsPerPixel10 = (char) (ImageFormat.getBitsPerPixel(i12) + 1);
                byte b2118 = (byte) i12;
                Object[] objArr3118 = new Object[1];
                D(b2118, b2118, (byte) $$a.length, objArr3118);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel9, trimmedLength4, bitsPerPixel10, 844058451, false, (String) objArr3118[i12], null);
            }
            j3 = ((Field) objE7).getLong(null);
            if (j3 != -1) {
                y = (v + 31) % 128;
                if (j3 + 1947 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE15 == null) {
                        int capsMode3 = 1293 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        int i10114 = 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        char cMyPid3 = (char) (Process.myPid() >> 22);
                        byte b2119 = (byte) 0;
                        byte b2120 = b2119;
                        Object[] objArr3119 = new Object[1];
                        D(b2119, b2120, (byte) (b2120 | 8), objArr3119);
                        objE15 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode3, i10114, cMyPid3, 899096927, false, (String) objArr3119[0], null);
                    }
                    Object[] objArr321 = (Object[]) ((Field) objE15).get(null);
                    objArr6 = new Object[]{new int[]{i1015}, new int[]{i1016}, new int[1]};
                    int i10115 = ((int[]) objArr321[0])[0];
                    int i10116 = ((int[]) objArr321[1])[0];
                    int iIdentityHashCode7 = System.identityHashCode(this);
                    int i10117 = ~iIdentityHashCode7;
                    int i10118 = 944016108 + (((~(i10117 | 736455098)) | (~(152935757 | i10117)) | (-738065920)) * 464) + (((-585130163) | iIdentityHashCode7) * (-464)) + (((~(iIdentityHashCode7 | 736455098)) | (-738065920)) * 464) + 1416047203;
                    int i10119 = (i10118 << 13) ^ i10118;
                    int i11110 = i10119 ^ (i10119 >>> 17);
                    ((int[]) objArr6[2])[0] = i11110 ^ (i11110 << 5);
                } else {
                    Object[] objArr4110 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1416047203};
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE8 == null) {
                        int i11111 = 1294 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int bitsPerPixel11 = 18 - ImageFormat.getBitsPerPixel(0);
                        char c112 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        byte b21110 = (byte) 0;
                        byte b21111 = b21110;
                        Object[] objArr4111 = new Object[1];
                        D(b21110, b21111, (byte) (b21111 | 7), objArr4111);
                        String str218 = (String) objArr4111[0];
                        Class cls114 = Integer.TYPE;
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i11111, bitsPerPixel11, c112, -753260241, false, str218, new Class[]{cls114, cls114});
                    }
                    objArr6 = (Object[]) ((Method) objE8).invoke(null, objArr4110);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE9 == null) {
                        int iLastIndexOf7 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                        int iIndexOf11 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                        char cIndexOf5 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                        byte b21112 = (byte) 0;
                        byte b21113 = b21112;
                        Object[] objArr4112 = new Object[1];
                        D(b21112, b21113, (byte) (b21113 | 8), objArr4112);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf7, iIndexOf11, cIndexOf5, 899096927, false, (String) objArr4112[0], null);
                    }
                    ((Field) objE9).set(null, objArr6);
                    Long lValueOf17 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE10 == null) {
                        int touchSlop18 = (ViewConfiguration.getTouchSlop() >> 8) + 1293;
                        int maximumFlingVelocity5 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                        char c113 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                        byte b21114 = (byte) 0;
                        Object[] objArr4113 = new Object[1];
                        D(b21114, b21114, (byte) $$a.length, objArr4113);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop18, maximumFlingVelocity5, c113, 844058451, false, (String) objArr4113[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf17);
                }
            } else {
                Object[] objArr4114 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1416047203};
                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                if (objE8 == null) {
                    int i11112 = 1294 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    int bitsPerPixel12 = 18 - ImageFormat.getBitsPerPixel(0);
                    char c114 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b21115 = (byte) 0;
                    byte b21116 = b21115;
                    Object[] objArr4115 = new Object[1];
                    D(b21115, b21116, (byte) (b21116 | 7), objArr4115);
                    String str219 = (String) objArr4115[0];
                    Class cls115 = Integer.TYPE;
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i11112, bitsPerPixel12, c114, -753260241, false, str219, new Class[]{cls115, cls115});
                }
                objArr6 = (Object[]) ((Method) objE8).invoke(null, objArr4114);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE9 == null) {
                    int iLastIndexOf8 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                    int iIndexOf12 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char cIndexOf6 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                    byte b21117 = (byte) 0;
                    byte b21118 = b21117;
                    Object[] objArr4116 = new Object[1];
                    D(b21117, b21118, (byte) (b21118 | 8), objArr4116);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf8, iIndexOf12, cIndexOf6, 899096927, false, (String) objArr4116[0], null);
                }
                ((Field) objE9).set(null, objArr6);
                Long lValueOf18 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE10 == null) {
                    int touchSlop19 = (ViewConfiguration.getTouchSlop() >> 8) + 1293;
                    int maximumFlingVelocity6 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                    char c115 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                    byte b21119 = (byte) 0;
                    Object[] objArr4117 = new Object[1];
                    D(b21119, b21119, (byte) $$a.length, objArr4117);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop19, maximumFlingVelocity6, c115, 844058451, false, (String) objArr4117[0], null);
                }
                ((Field) objE10).set(null, lValueOf18);
            }
            obj = objArr6[1];
            i13 = ((int[]) obj)[0];
            obj2 = objArr6[0];
            i14 = ((int[]) obj2)[0];
            if (i14 == i13) {
                Object[] objArr4118 = {new int[1], new int[1], new int[1]};
                int i11113 = ((int[]) objArr6[2])[0];
                int i11114 = ((int[]) obj2)[0];
                int i11115 = ((int[]) obj)[0];
                ((int[]) objArr4118[0])[0] = i11114;
                ((int[]) objArr4118[1])[0] = i11115;
                int iUptimeMillis3 = (int) SystemClock.uptimeMillis();
                int i11116 = ~iUptimeMillis3;
                int i11117 = i11113 + (-1615307400) + (((~((-475324374) | i11116)) | 108194967) * 519) + (((~(i11116 | (-402920257))) | (~(511115223 | iUptimeMillis3))) * (-519)) + (((~(iUptimeMillis3 | 108194967)) | 475324373) * 519);
                int i11118 = (i11117 << 13) ^ i11117;
                int i11119 = i11118 ^ (i11118 >>> 17);
                ((int[]) objArr4118[2])[0] = i11119 ^ (i11119 << 5);
                i15 = 0;
            } else {
                int[] iArr5 = new int[i14];
                int i1219 = i14 - 1;
                iArr5[i1219] = 1;
                Toast.makeText((Context) null, iArr5[((i14 * i1219) % 2) - 1], 1).show();
                Object[] objArr4119 = {new int[1], new int[1], new int[1]};
                int i12110 = ((int[]) objArr6[2])[0];
                int i12111 = ((int[]) objArr6[0])[0];
                int i12112 = ((int[]) objArr6[1])[0];
                ((int[]) objArr4119[0])[0] = i12111;
                ((int[]) objArr4119[1])[0] = i12112;
                int iNextInt3 = new Random().nextInt();
                int i12113 = i12110 + (-545251636) + ((~((~iNextInt3) | (-270827521))) * 433) + (((~((-240860775) | iNextInt3)) | (-342658567)) * (-433)) + (((~(iNextInt3 | (-342658567))) | (-511688295)) * 433);
                int i12114 = (i12113 << 13) ^ i12113;
                int i12115 = i12114 ^ (i12114 >>> 17);
                i15 = 0;
                ((int[]) objArr4119[2])[0] = i12115 ^ (i12115 << 5);
            }
            objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE11 == null) {
                int defaultSize3 = View.getDefaultSize(i15, i15) + 1217;
                int packedPositionGroup14 = ExpandableListView.getPackedPositionGroup(0L) + 19;
                char c116 = (char) (ExpandableListView.getPackedPositionForGroup(i15) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i15) == 0L ? 0 : -1));
                byte b320 = (byte) i15;
                byte b3111 = b320;
                Object[] objArr5110 = new Object[1];
                D(b320, b3111, (byte) (b3111 | 8), objArr5110);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize3, packedPositionGroup14, c116, 1663354293, false, (String) objArr5110[i15], null);
            }
            j4 = ((Field) objE11).getLong(null);
            if (j4 != -1) {
                Object[] objArr5111 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1888902803};
                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE12 == null) {
                    int tapTimeout5 = (ViewConfiguration.getTapTimeout() >> 16) + 1217;
                    int touchSlop110 = (ViewConfiguration.getTouchSlop() >> 8) + 19;
                    char c117 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b3112 = (byte) 0;
                    byte b3113 = b3112;
                    Object[] objArr5112 = new Object[1];
                    D(b3112, b3113, (byte) (b3113 | 7), objArr5112);
                    String str2110 = (String) objArr5112[0];
                    Class cls116 = Integer.TYPE;
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout5, touchSlop110, c117, -1463968880, false, str2110, new Class[]{cls116, cls116, cls116});
                }
                objArr7 = (Object[]) ((Method) objE12).invoke(null, objArr5111);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE13 == null) {
                    int threadPriority4 = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                    int i12116 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18;
                    char cLastIndexOf8 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                    byte b3114 = (byte) 0;
                    Object[] objArr5113 = new Object[1];
                    D(b3114, b3114, (byte) $$a.length, objArr5113);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority4, i12116, cLastIndexOf8, 1662870441, false, (String) objArr5113[0], null);
                }
                ((Field) objE13).set(null, objArr7);
                Long lValueOf19 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE14 == null) {
                    int packedPositionGroup15 = 1217 - ExpandableListView.getPackedPositionGroup(0L);
                    int longPressTimeout4 = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                    char packedPositionGroup16 = (char) ExpandableListView.getPackedPositionGroup(0L);
                    byte b3115 = (byte) 0;
                    byte b3116 = b3115;
                    Object[] objArr5114 = new Object[1];
                    D(b3115, b3116, (byte) (b3116 | 8), objArr5114);
                    objE14 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup15, longPressTimeout4, packedPositionGroup16, 1663354293, false, (String) objArr5114[0], null);
                }
                ((Field) objE14).set(null, lValueOf19);
            } else {
                Object[] objArr5115 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1888902803};
                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE12 == null) {
                    int tapTimeout6 = (ViewConfiguration.getTapTimeout() >> 16) + 1217;
                    int touchSlop111 = (ViewConfiguration.getTouchSlop() >> 8) + 19;
                    char c118 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b3117 = (byte) 0;
                    byte b3118 = b3117;
                    Object[] objArr5116 = new Object[1];
                    D(b3117, b3118, (byte) (b3118 | 7), objArr5116);
                    String str2111 = (String) objArr5116[0];
                    Class cls117 = Integer.TYPE;
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout6, touchSlop111, c118, -1463968880, false, str2111, new Class[]{cls117, cls117, cls117});
                }
                objArr7 = (Object[]) ((Method) objE12).invoke(null, objArr5115);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE13 == null) {
                    int threadPriority5 = 1217 - ((Process.getThreadPriority(0) + 20) >> 6);
                    int i12117 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18;
                    char cLastIndexOf9 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                    byte b3119 = (byte) 0;
                    Object[] objArr5117 = new Object[1];
                    D(b3119, b3119, (byte) $$a.length, objArr5117);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority5, i12117, cLastIndexOf9, 1662870441, false, (String) objArr5117[0], null);
                }
                ((Field) objE13).set(null, objArr7);
                Long lValueOf110 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE14 == null) {
                    int packedPositionGroup17 = 1217 - ExpandableListView.getPackedPositionGroup(0L);
                    int longPressTimeout5 = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                    char packedPositionGroup18 = (char) ExpandableListView.getPackedPositionGroup(0L);
                    byte b31110 = (byte) 0;
                    byte b31111 = b31110;
                    Object[] objArr5118 = new Object[1];
                    D(b31110, b31111, (byte) (b31111 | 8), objArr5118);
                    objE14 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup17, longPressTimeout5, packedPositionGroup18, 1663354293, false, (String) objArr5118[0], null);
                }
                ((Field) objE14).set(null, lValueOf110);
            }
            i16 = ((int[]) objArr7[r9])[0];
            i17 = ((int[]) objArr7[4])[0];
            if (i17 != i16) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add((String) objArr7[c2]);
                arrayList3.add((String) objArr7[3]);
                arrayList3.add((String) objArr7[c]);
                arrayList3.add((String) objArr7[1]);
                arrayList3.add((String) objArr7[0]);
                arrayList3.add((String) objArr7[6]);
                arrayList3.add((String) objArr7[2]);
                throw new RuntimeException(String.valueOf(i17));
            }
            Object[] objArr5119 = new Object[10];
            objArr5119[4] = new int[]{i1311};
            objArr5119[r9] = new int[]{i1312};
            objArr5119[r3] = new int[1];
            int i1315 = ((int[]) objArr7[r3])[0];
            int i1316 = ((int[]) objArr7[4])[0];
            int i1317 = ((int[]) objArr7[r9])[0];
            String str114 = (String) objArr7[c2];
            String str115 = (String) objArr7[3];
            String str116 = (String) objArr7[c];
            String str117 = (String) objArr7[1];
            String str2112 = (String) objArr7[0];
            String str2113 = (String) objArr7[6];
            String str2114 = (String) objArr7[2];
            objArr5119[c2] = str114;
            objArr5119[3] = str115;
            objArr5119[c] = str116;
            objArr5119[1] = str117;
            objArr5119[0] = str2112;
            objArr5119[6] = str2113;
            objArr5119[2] = str2114;
            int i1318 = ~Process.myPid();
            int i1319 = i1315 + 1285870210 + ((~(970444673 | i1318)) * 52) + (((~(160941825 | i1318)) | (~((-827427202) | i1318)) | 809502848) * (-52)) + (((~(i1318 | (-160941826))) | 143017472) * 52);
            int i1412 = (i1319 << 13) ^ i1319;
            int i1413 = i1412 ^ (i1412 >>> 17);
            ((int[]) objArr5119[r3])[0] = i1413 ^ (i1413 << 5);
            return;
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 == null) {
                throw th3;
            }
            throw cause2;
        }
        Object[] objArr66 = new Object[1];
        A(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18, true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 26, 184 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr66);
        Class<?> cls29 = Class.forName(((String) objArr66[0]).intern());
        Object[] objArr67 = new Object[1];
        z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", (-16777198) - Color.rgb(0, 0, 0), objArr67);
        applicationContext2 = (Context) cls29.getMethod(((String) objArr67[0]).intern(), null).invoke(null, null);
        if (applicationContext2 != null) {
            applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
        }
        iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025 A[PHI: r0
  0x0025: PHI (r0v5 com.assaabloy.seos.access.domain.Oid$State) = (r0v4 com.assaabloy.seos.access.domain.Oid$State), (r0v7 com.assaabloy.seos.access.domain.Oid$State) binds: [B:8:0x0023, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(com.assaabloy.seos.c.d.a aVar, boolean z, boolean z2) throws Throwable {
        Oid.State stateOidState;
        int i = v + 47;
        y = i % 128;
        if (i % 2 != 0) {
            stateOidState = aVar.oid().oidState();
            int i2 = 44 / 0;
            if (!z2) {
                if (stateOidState == Oid.State.DISABLED) {
                    Object[] objArr = new Object[1];
                    z("䂡嗯\uf3da\udbc2챊頗ꠔ菖첗ﮕ붃扤\ueacb產蕇帏殶楷픧鈑谟⮁脰逾햳堦慏뮨멪朵", 30 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr);
                    throw new IllegalStateException(((String) objArr[0]).intern());
                }
            }
        } else {
            stateOidState = aVar.oid().oidState();
            if (!z2) {
                if (stateOidState == Oid.State.DISABLED) {
                    Object[] objArr2 = new Object[1];
                    z("䂡嗯\uf3da\udbc2챊頗ꠔ菖첗ﮕ붃扤\ueacb產蕇帏殶楷픧鈑谟⮁脰逾햳堦慏뮨멪朵", 30 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr2);
                    throw new IllegalStateException(((String) objArr2[0]).intern());
                }
            }
        }
        this.r = z;
        this.j = com.assaabloy.seos.c.j.r.a(aVar);
        y = (v + 99) % 128;
    }

    public final void c(o oVar) {
        int i = y + 123;
        int i2 = i % 128;
        v = i2;
        if (i % 2 == 0) {
            this.h = oVar;
            throw null;
        }
        this.h = oVar;
        y = (i2 + 11) % 128;
    }

    public final z c(com.assaabloy.seos.c.d.b bVar) {
        int iActiveCount = Thread.activeCount();
        return (z) e(Process.myTid(), new Object[]{this, bVar}, 1929308353, Process.myPid(), iActiveCount, -1929308350, new Random().nextInt());
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        g gVar = (g) objArr[0];
        int i = v;
        y = (i + 83) % 128;
        gVar.p = true;
        int i2 = i + 25;
        y = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 20 / 0;
        }
        return null;
    }

    public final boolean b(com.assaabloy.seos.c.d.a aVar) {
        int i = v + 27;
        y = i % 128;
        if (i % 2 == 0) {
            int iNextInt = new Random().nextInt(395874858);
            List list = (List) e(new Random().nextInt(534482234), new Object[]{this}, 1061460840, (int) Runtime.getRuntime().freeMemory(), iNextInt, -1061460839, (int) Runtime.getRuntime().totalMemory());
            if (list.isEmpty()) {
                int i2 = y + 107;
                v = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 25 / 0;
                    if (aVar == B()) {
                        return true;
                    }
                } else if (aVar == B()) {
                    return true;
                }
                v = (y + 87) % 128;
                return false;
            }
            return Arrays.equals(aVar.oid().seosData(), ((com.assaabloy.seos.c.d.a) list.get(0)).oid().seosData());
        }
        int iNextInt2 = new Random().nextInt(395874858);
        ((List) e(new Random().nextInt(534482234), new Object[]{this}, 1061460840, (int) Runtime.getRuntime().freeMemory(), iNextInt2, -1061460839, (int) Runtime.getRuntime().totalMemory())).isEmpty();
        throw null;
    }

    public final com.assaabloy.seos.c.c.a e() {
        v = (y + 87) % 128;
        com.assaabloy.seos.c.c.a aVarE = this.e.e();
        v = (y + 5) % 128;
        return aVarE;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0c06  */
    /* JADX WARN: Code duplicated, block: B:136:0x0d5e A[Catch: all -> 0x1251, TryCatch #0 {all -> 0x1251, blocks: (B:171:0x1074, B:173:0x1090, B:174:0x10c3, B:134:0x0d3f, B:136:0x0d5e, B:137:0x0d98, B:30:0x0267, B:32:0x0285, B:33:0x02cf), top: B:208:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0dab  */
    /* JADX WARN: Code duplicated, block: B:141:0x0de2  */
    /* JADX WARN: Code duplicated, block: B:146:0x0e09  */
    /* JADX WARN: Code duplicated, block: B:147:0x0e41  */
    /* JADX WARN: Code duplicated, block: B:15:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:166:0x0fb8  */
    /* JADX WARN: Code duplicated, block: B:168:0x0fc1  */
    /* JADX WARN: Code duplicated, block: B:17:0x0222  */
    /* JADX WARN: Code duplicated, block: B:186:0x1176  */
    /* JADX WARN: Code duplicated, block: B:188:0x11ed  */
    /* JADX WARN: Code duplicated, block: B:19:0x022e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0237  */
    /* JADX WARN: Code duplicated, block: B:24:0x023b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0245  */
    /* JADX WARN: Code duplicated, block: B:32:0x0285 A[Catch: all -> 0x1251, TryCatch #0 {all -> 0x1251, blocks: (B:171:0x1074, B:173:0x1090, B:174:0x10c3, B:134:0x0d3f, B:136:0x0d5e, B:137:0x0d98, B:30:0x0267, B:32:0x0285, B:33:0x02cf), top: B:208:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x02da  */
    /* JADX WARN: Code duplicated, block: B:37:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:42:0x0342  */
    private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
        int i;
        Context applicationContext;
        Object objE;
        Object[] objArr2;
        Object objE2;
        Object objE3;
        int i2;
        int i3;
        Object[] objArr3;
        int i4;
        Object[] objArr4;
        int i5;
        char c;
        Object objE4;
        Object[] objArr5;
        Object objE5;
        Object objE6;
        Class<?>[] clsArr;
        long j;
        Object[] objArr6;
        Object obj;
        int i10;
        Object obj2;
        int i11;
        Object objE7;
        char c2;
        g gVar = (g) objArr[0];
        y = (v + 95) % 128;
        Object[] objArr7 = new Object[1];
        z("ꠔ菖ᛁ䈽虮ﯿ層ᛁୄ\ude36ᓐ䡙⑂㥟퍒夒挹\ueb94흟劆ꦂ쏊", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 22, objArr7);
        String strIntern = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        A(Drawable.resolveOpacity(0, 0) + 14, false, "\u0005\ufffa\t\f\ufffe�￫\ufffe\ufffa\u0005\r\u0002\u0006\ufffe\ufffe", 14 - ExpandableListView.getPackedPositionChild(0L), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 188, objArr8);
        String strIntern2 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        A(9 - View.MeasureSpec.makeMeasureSpec(0, 0), true, "\u0005\f\uffff\nￌ\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ", 16 - Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 183, objArr9);
        String strIntern3 = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        z("陝차蛇䀴蔾\uda40珵⎬⨬괢\ud965ᐻ䰂ྡྷ똽㦅", 17 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr10);
        String strIntern4 = ((String) objArr10[0]).intern();
        Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE8 == null) {
            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
            int iGreen = Color.green(0) + 18;
            char c3 = (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 3185);
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr11 = new Object[1];
            D(b, b2, (byte) (b2 | 8), objArr11);
            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iGreen, c3, -335408735, false, (String) objArr11[0], null);
        }
        long j2 = ((Field) objE8).getLong(null);
        if (j2 != -1) {
            y = (v + 123) % 128;
            if (j2 + 1901 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE9 == null) {
                    int i12 = 1106 - (Process.getElapsedCpuTime() > r12 ? 1 : (Process.getElapsedCpuTime() == r12 ? 0 : -1));
                    int i13 = 19 - (ViewConfiguration.getZoomControlsTimeout() > r12 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r12 ? 0 : -1));
                    char c4 = (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 3185);
                    byte b3 = (byte) 0;
                    i = 2;
                    byte b4 = b3;
                    c2 = 0;
                    Object[] objArr12 = new Object[1];
                    D(b3, b4, (byte) (b4 + 5), objArr12);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i12, i13, c4, -319531486, false, (String) objArr12[0], null);
                } else {
                    c2 = 0;
                    i = 2;
                }
                Object[] objArr13 = (Object[]) ((Field) objE9).get(null);
                objArr2 = new Object[4];
                int[] iArr = new int[1];
                objArr2[c2] = iArr;
                int[] iArr2 = new int[1];
                objArr2[1] = iArr2;
                objArr2[3] = new int[1];
                int i14 = ((int[]) objArr13[c2])[c2];
                int i15 = ((int[]) objArr13[1])[c2];
                String str = (String) objArr13[i];
                iArr[c2] = i14;
                iArr2[c2] = i15;
                objArr2[i] = str;
                int iNextInt = new Random().nextInt(1559155476);
                int i16 = ~iNextInt;
                int i17 = (~((-113707656) | i16)) | 75499525;
                int i18 = ~(iNextInt | 652213919);
                int i19 = (((i17 | i18) * (-252)) - 1721242736) + ((i18 | (~(i16 | (-38208131)))) * 252) + 593985719;
                int i20 = (i19 << 13) ^ i19;
                int i21 = i20 ^ (i20 >>> 17);
                ((int[]) objArr2[3])[c2] = i21 ^ (i21 << 5);
            } else {
                i = 2;
                Object[] objArr14 = new Object[1];
                A(18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", 26 - (TypedValue.complexToFloat(0) > r5 ? 1 : (TypedValue.complexToFloat(0) == r5 ? 0 : -1)), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 184, objArr14);
                Class<?> cls = Class.forName(((String) objArr14[0]).intern());
                Object[] objArr15 = new Object[1];
                z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", 18 - (Process.myTid() >> 22), objArr15);
                applicationContext = (Context) cls.getMethod(((String) objArr15[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    i2 = y + 91;
                    v = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i22 = 70 / 0;
                        if (applicationContext instanceof ContextWrapper) {
                            if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                applicationContext = null;
                            }
                        }
                    } else if (applicationContext instanceof ContextWrapper) {
                        if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = null;
                        }
                    }
                    applicationContext = applicationContext.getApplicationContext();
                }
                try {
                    Object[] objArr16 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, gVar)).intValue()), 0, 593985719};
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1377738401);
                    if (objE == null) {
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 237;
                        int longPressTimeout = 46 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        char c5 = (char) (41138 - (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1)));
                        byte[] bArr = $$d;
                        short s2 = (short) (-bArr[3]);
                        Object[] objArr17 = new Object[1];
                        E(s2, (byte) (s2 >>> 1), (byte) (-bArr[209]), objArr17);
                        String str2 = (String) objArr17[0];
                        Class cls2 = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, longPressTimeout, c5, -193288264, false, str2, new Class[]{Context.class, cls2, cls2, cls2});
                    }
                    objArr2 = (Object[]) ((Method) objE).invoke(null, objArr16);
                    if (applicationContext != null) {
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE2 == null) {
                            int i23 = 1106 - (ViewConfiguration.getScrollFriction() > r5 ? 1 : (ViewConfiguration.getScrollFriction() == r5 ? 0 : -1));
                            int i24 = (ExpandableListView.getPackedPositionForGroup(0) > r12 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r12 ? 0 : -1)) + 18;
                            char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                            byte b5 = (byte) 0;
                            byte b10 = b5;
                            Object[] objArr18 = new Object[1];
                            D(b5, b10, (byte) (b10 + 5), objArr18);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i23, i24, cLastIndexOf, -319531486, false, (String) objArr18[0], null);
                        }
                        ((Field) objE2).set(null, objArr2);
                        try {
                            Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE3 == null) {
                                int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 1106;
                                int i25 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 18;
                                char cAxisFromString = (char) (3185 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                byte b11 = (byte) 0;
                                byte b12 = b11;
                                Object[] objArr19 = new Object[1];
                                D(b11, b12, (byte) (b12 | 8), objArr19);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, i25, cAxisFromString, -335408735, false, (String) objArr19[0], null);
                            }
                            ((Field) objE3).set(null, lValueOf);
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
            i = 2;
            Object[] objArr110 = new Object[1];
            A(18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", 26 - (TypedValue.complexToFloat(0) > r5 ? 1 : (TypedValue.complexToFloat(0) == r5 ? 0 : -1)), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 184, objArr110);
            Class<?> cls3 = Class.forName(((String) objArr110[0]).intern());
            Object[] objArr111 = new Object[1];
            z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", 18 - (Process.myTid() >> 22), objArr111);
            applicationContext = (Context) cls3.getMethod(((String) objArr111[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                i2 = y + 91;
                v = i2 % 128;
                if (i2 % 2 == 0) {
                    int i26 = 70 / 0;
                    if (applicationContext instanceof ContextWrapper) {
                        if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = null;
                        }
                    }
                } else if (applicationContext instanceof ContextWrapper) {
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = null;
                    }
                }
                applicationContext = applicationContext.getApplicationContext();
            }
            Object[] objArr112 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, gVar)).intValue()), 0, 593985719};
            objE = com.assaabloy.mobilekeys.api.internal.e.e(1377738401);
            if (objE == null) {
                int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 237;
                int longPressTimeout2 = 46 - (ViewConfiguration.getLongPressTimeout() >> 16);
                char c10 = (char) (41138 - (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1)));
                byte[] bArr2 = $$d;
                short s3 = (short) (-bArr2[3]);
                Object[] objArr113 = new Object[1];
                E(s3, (byte) (s3 >>> 1), (byte) (-bArr2[209]), objArr113);
                String str3 = (String) objArr113[0];
                Class cls4 = Integer.TYPE;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, longPressTimeout2, c10, -193288264, false, str3, new Class[]{Context.class, cls4, cls4, cls4});
            }
            objArr2 = (Object[]) ((Method) objE).invoke(null, objArr112);
            if (applicationContext != null) {
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE2 == null) {
                    int i27 = 1106 - (ViewConfiguration.getScrollFriction() > r5 ? 1 : (ViewConfiguration.getScrollFriction() == r5 ? 0 : -1));
                    int i28 = (ExpandableListView.getPackedPositionForGroup(0) > r12 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r12 ? 0 : -1)) + 18;
                    char cLastIndexOf2 = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    Object[] objArr114 = new Object[1];
                    D(b13, b14, (byte) (b14 + 5), objArr114);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i27, i28, cLastIndexOf2, -319531486, false, (String) objArr114[0], null);
                }
                ((Field) objE2).set(null, objArr2);
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE3 == null) {
                    int bitsPerPixel2 = ImageFormat.getBitsPerPixel(0) + 1106;
                    int i29 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 18;
                    char cAxisFromString2 = (char) (3185 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    Object[] objArr115 = new Object[1];
                    D(b15, b16, (byte) (b16 | 8), objArr115);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel2, i29, cAxisFromString2, -335408735, false, (String) objArr115[0], null);
                }
                ((Field) objE3).set(null, lValueOf2);
            }
        }
        int i30 = ((int[]) objArr2[1])[0];
        int i31 = ((int[]) objArr2[0])[0];
        if (i31 == i30) {
            Object[] objArr20 = new Object[4];
            objArr20[0] = new int[]{i};
            objArr20[1] = new int[]{i};
            objArr20[3] = new int[1];
            int i32 = ((int[]) objArr2[3])[0];
            int i33 = ((int[]) objArr2[0])[0];
            int i34 = ((int[]) objArr2[1])[0];
            objArr20[i] = (String) objArr2[i];
            int iNextInt2 = new Random().nextInt(856623064);
            int i35 = i32 + (-1709935380) + (((~((~iNextInt2) | (-689220648))) | 2085) * 446) + (((~(iNextInt2 | (-689218563))) | 38490712) * 446) + 929910;
            int i36 = (i35 << 13) ^ i35;
            int i37 = i36 ^ (i36 >>> 17);
            i3 = 0;
            ((int[]) objArr20[3])[0] = i37 ^ (i37 << 5);
        } else {
            Toast.makeText((Context) null, i31 / (((i31 - 1) * i31) % 2), 0).show();
            Object[] objArr21 = new Object[4];
            objArr21[0] = new int[]{i};
            objArr21[1] = new int[]{i};
            objArr21[3] = new int[1];
            int i38 = ((int[]) objArr2[3])[0];
            int i39 = ((int[]) objArr2[0])[0];
            int i40 = ((int[]) objArr2[1])[0];
            objArr21[i] = (String) objArr2[i];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i41 = ~iMaxMemory;
            int i42 = i38 + (-441812338) + ((iMaxMemory | 195677249) * (-859)) + (((~(iMaxMemory | (-195037250))) | (~(195677249 | i41))) * 859) + (((~((-532036196) | i41)) | 336998946) * 859);
            int i43 = (i42 << 13) ^ i42;
            int i44 = i43 ^ (i43 >>> 17);
            i3 = 0;
            ((int[]) objArr21[3])[0] = i44 ^ (i44 << 5);
        }
        Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        char c11 = '\b';
        if (objE10 == null) {
            int iCombineMeasuredStates = View.combineMeasuredStates(i3, i3) + 1105;
            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 18;
            char c12 = (char) ((ViewConfiguration.getScrollFriction() > r5 ? 1 : (ViewConfiguration.getScrollFriction() == r5 ? 0 : -1)) + 3185);
            byte b17 = (byte) i3;
            byte b18 = b17;
            Object[] objArr22 = new Object[1];
            D(b17, b18, (byte) (b18 | 6), objArr22);
            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, windowTouchSlop, c12, -320442717, false, (String) objArr22[i3], null);
        }
        long j3 = ((Field) objE10).getLong(null);
        if (j3 != -1 && j3 + 2027 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE11 == null) {
                int scrollDefaultDelay = 1105 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 18;
                char cMyTid = (char) (3186 - (Process.myTid() >> 22));
                byte b19 = (byte) 0;
                byte b20 = b19;
                Object[] objArr23 = new Object[1];
                D(b19, b20, b20, objArr23);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, edgeSlop, cMyTid, -323822119, false, (String) objArr23[0], null);
            }
            Object[] objArr24 = (Object[]) ((Field) objE11).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[3] = new int[1];
            int i45 = ((int[]) objArr24[0])[0];
            int i46 = ((int[]) objArr24[1])[0];
            objArr3[i] = (String) objArr24[i];
            int i47 = (int) Runtime.getRuntime().totalMemory();
            int i48 = ~i47;
            int i49 = (~(217178629 | i48)) | 805308586;
            int i50 = ~(i47 | (-77595142));
            int i51 = ((((i49 | i50) * (-252)) + 1802014204) + ((i50 | (~(i48 | 1022487215))) * 252)) - 1056438791;
            int i52 = (i51 << 13) ^ i51;
            int i53 = i52 ^ (i52 >>> 17);
            ((int[]) objArr3[3])[0] = i53 ^ (i53 << 5);
            c11 = '\b';
        } else {
            int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, gVar)).intValue();
            v = (y + 125) % 128;
            try {
                Object[] objArr25 = new Object[i];
                objArr25[1] = -1056438791;
                objArr25[0] = Integer.valueOf(iIntValue);
                byte[] bArr3 = $$d;
                Object[] objArr26 = new Object[1];
                E((short) 172, (byte) (bArr3[1] - 1), (byte) (-bArr3[209]), objArr26);
                Class<?> cls5 = Class.forName((String) objArr26[0]);
                Object[] objArr27 = new Object[1];
                E((short) 25, (byte) 45, bArr3[r8], objArr27);
                String str4 = (String) objArr27[0];
                Class cls6 = Integer.TYPE;
                objArr3 = (Object[]) cls5.getMethod(str4, cls6, cls6).invoke(null, objArr25);
                Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE12 == null) {
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1106;
                    int iIndexOf3 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char touchSlop = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                    byte b21 = (byte) 0;
                    byte b22 = b21;
                    Object[] objArr28 = new Object[1];
                    D(b21, b22, b22, objArr28);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, iIndexOf3, touchSlop, -323822119, false, (String) objArr28[0], null);
                }
                ((Field) objE12).set(null, objArr3);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE13 == null) {
                        int i54 = (AudioTrack.getMaxVolume() > r5 ? 1 : (AudioTrack.getMaxVolume() == r5 ? 0 : -1)) + 1104;
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 18;
                        char cLastIndexOf3 = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                        byte b23 = (byte) 0;
                        byte b24 = b23;
                        Object[] objArr29 = new Object[1];
                        D(b23, b24, (byte) (b24 | 6), objArr29);
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.a(i54, absoluteGravity, cLastIndexOf3, -320442717, false, (String) objArr29[0], null);
                    }
                    ((Field) objE13).set(null, lValueOf3);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        }
        int i55 = ((int[]) objArr3[1])[0];
        int i56 = ((int[]) objArr3[0])[0];
        if (i56 == i55) {
            Object[] objArr30 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i57 = ((int[]) objArr3[3])[0];
            int i58 = ((int[]) objArr3[0])[0];
            int i59 = ((int[]) objArr3[1])[0];
            String str5 = (String) objArr3[2];
            int i60 = ~((int) Process.getStartElapsedRealtime());
            int i61 = i57 + (((~((-50505617) | i60)) | 1808) * (-241)) + 730255600 + (((~(i60 | (-50503809))) | 677206020) * 241);
            int i62 = (i61 << 13) ^ i61;
            int i63 = i62 ^ (i62 >>> 17);
            ((int[]) objArr30[3])[0] = i63 ^ (i63 << 5);
            y = (v + 13) % 128;
            i4 = 0;
        } else {
            new ArrayList().add((String) objArr3[2]);
            Toast.makeText((Context) null, i56 / (((i56 - 1) * i56) % 2), 0).show();
            Object[] objArr31 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i64 = ((int[]) objArr3[3])[0];
            int i65 = ((int[]) objArr3[0])[0];
            int i66 = ((int[]) objArr3[1])[0];
            String str6 = (String) objArr3[2];
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i67 = ~startElapsedRealtime;
            int i68 = i64 + (-909611004) + ((~(871511193 | i67)) * (-560)) + ((~(startElapsedRealtime | 1005731325)) * (-560)) + (((~((-143797749) | i67)) | 9577616) * 560);
            int i69 = (i68 << 13) ^ i68;
            int i70 = i69 ^ (i69 >>> 17);
            i4 = 0;
            ((int[]) objArr31[3])[0] = i70 ^ (i70 << 5);
        }
        Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE14 == null) {
            int iMyTid = (Process.myTid() >> 22) + 1105;
            int size = 18 - View.MeasureSpec.getSize(i4);
            char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
            byte b25 = (byte) i4;
            byte b26 = b25;
            Object[] objArr32 = new Object[1];
            D(b25, b26, (byte) (b26 | 7), objArr32);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, size, gidForName, -334464736, false, (String) objArr32[i4], null);
        }
        long j4 = ((Field) objE14).getLong(null);
        if (j4 != -1 && j4 + 1923 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            y = (v + 3) % 128;
            Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE15 == null) {
                int iIndexOf4 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                int iResolveOpacity = 18 - Drawable.resolveOpacity(0, 0);
                char scrollDefaultDelay2 = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 3186);
                byte b27 = (byte) 0;
                Object[] objArr33 = new Object[1];
                D(b27, b27, (byte) $$a.length, objArr33);
                objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, iResolveOpacity, scrollDefaultDelay2, -319111259, false, (String) objArr33[0], null);
            }
            Object[] objArr34 = (Object[]) ((Field) objE15).get(null);
            objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i71 = ((int[]) objArr34[0])[0];
            int i72 = ((int[]) objArr34[1])[0];
            String str7 = (String) objArr34[2];
            int i73 = ~Process.myPid();
            int i74 = (((-27574076) + (((~(i73 | (-721960961))) | (~((-5744155) | i73))) * (-184))) + (((4165 | (~((-5748320) | i73))) | (~((-721965126) | i73))) * 184)) - 1947733770;
            int i75 = (i74 << 13) ^ i74;
            int i76 = i75 ^ (i75 >>> 17);
            ((int[]) objArr4[3])[0] = i76 ^ (i76 << 5);
        } else {
            Object[] objArr35 = new Object[1];
            A(18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), true, "\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011", (SystemClock.elapsedRealtimeNanos() > r12 ? 1 : (SystemClock.elapsedRealtimeNanos() == r12 ? 0 : -1)) + 25, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 185, objArr35);
            Class<?> cls7 = Class.forName(((String) objArr35[0]).intern());
            Object[] objArr36 = new Object[1];
            z("涆㠭\udcef\uf4ed蛇䀴᳣\udbbdⲮ댍诚⬸ꖠ\udeb4蔾\uda40\uef7a殥", 18 - View.MeasureSpec.getSize(0), objArr36);
            Context applicationContext2 = (Context) cls7.getMethod(((String) objArr36[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            Object[] objArr37 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, gVar)).intValue()), 1592712366};
            Object[] objArr38 = new Object[1];
            z("⸹ഌᖸ㞢\ue93a⋰谟⮁卟剉흟劆㭊ﺿ틎ᔳୄ\ude36悫ᒀ\ue050뷫맾網\uedc6ᵅދ䏴沖膊\ue9e1㆕실\uf706祌妕똏\ue00fⱩ푝䝿眥\ueb50舿캕遠䷪鳬", View.resolveSize(0, 0) + 47, objArr38);
            Class<?> cls8 = Class.forName(((String) objArr38[0]).intern());
            Object[] objArr39 = new Object[1];
            E((short) 25, (byte) 45, $$d[r8], objArr39);
            String str8 = (String) objArr39[0];
            Object[] objArr40 = new Object[1];
            F("\uffc9\uffff\u0004\n\r\uffff\t￼\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe", 23 - (ViewConfiguration.getJumpTapTimeout() >> 16), true, 9 - (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1)), 112 - ImageFormat.getBitsPerPixel(0), objArr40);
            Class<?> cls9 = Class.forName((String) objArr40[0]);
            Class cls10 = Integer.TYPE;
            objArr4 = (Object[]) cls8.getMethod(str8, cls9, cls10, cls10).invoke(null, objArr37);
            if (applicationContext2 != null) {
                Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE16 == null) {
                    int packedPositionType = 1105 - ExpandableListView.getPackedPositionType(r12);
                    int iRed = 18 - Color.red(0);
                    char c13 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3186);
                    byte b28 = (byte) 0;
                    Object[] objArr41 = new Object[1];
                    D(b28, b28, (byte) $$a.length, objArr41);
                    objE16 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, iRed, c13, -319111259, false, (String) objArr41[0], null);
                }
                ((Field) objE16).set(null, objArr4);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE17 == null) {
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                        int iRed2 = Color.red(0) + 18;
                        char cAxisFromString3 = (char) (3185 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b29 = (byte) 0;
                        byte b30 = b29;
                        Object[] objArr42 = new Object[1];
                        D(b29, b30, (byte) (b30 | 7), objArr42);
                        objE17 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, iRed2, cAxisFromString3, -334464736, false, (String) objArr42[0], null);
                    }
                    ((Field) objE17).set(null, lValueOf4);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
        }
        int i77 = ((int[]) objArr4[1])[0];
        int i78 = ((int[]) objArr4[0])[0];
        if (i78 == i77) {
            Object[] objArr43 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i79 = ((int[]) objArr4[3])[0];
            int i80 = ((int[]) objArr4[0])[0];
            int i81 = ((int[]) objArr4[1])[0];
            String str9 = (String) objArr4[2];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i82 = (-1896290664) + (((~((~iElapsedRealtime) | (-691580709))) | 689481764) * (-245));
            int i83 = ~(iElapsedRealtime | (-691580709));
            int i84 = i79 + i82 + (i83 * (-245)) + ((i83 | 36132736) * 245);
            int i85 = (i84 << 13) ^ i84;
            int i86 = i85 ^ (i85 >>> 17);
            i5 = 0;
            ((int[]) objArr43[3])[0] = i86 ^ (i86 << 5);
        } else {
            Toast.makeText((Context) null, i78 / (((i78 - 1) * i78) % 2), 0).show();
            Object[] objArr44 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i87 = ((int[]) objArr4[3])[0];
            int i88 = ((int[]) objArr4[0])[0];
            int i89 = ((int[]) objArr4[1])[0];
            String str10 = (String) objArr4[2];
            int i90 = ~((int) Runtime.getRuntime().freeMemory());
            int i91 = i87 + 1655955332 + (((~(i90 | 959729682)) | 79694189) * (-160)) + (((~(i90 | 232016237)) | 959729682) * 160);
            int i92 = (i91 << 13) ^ i91;
            int i93 = i92 ^ (i92 >>> 17);
            i5 = 0;
            ((int[]) objArr44[3])[0] = i93 ^ (i93 << 5);
        }
        Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE18 == null) {
            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1217;
            int iResolveSize = View.resolveSize(i5, i5) + 19;
            char cResolveSizeAndState = (char) View.resolveSizeAndState(i5, i5, i5);
            byte b31 = (byte) i5;
            byte b32 = b31;
            Object[] objArr45 = new Object[1];
            D(b31, b32, (byte) (b32 | 8), objArr45);
            objE18 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, iResolveSize, cResolveSizeAndState, 1663354293, false, (String) objArr45[i5], null);
        }
        long j5 = ((Field) objE18).getLong(null);
        char c14 = 7;
        char c15 = 5;
        if (j5 != -1) {
            int i94 = y + 111;
            v = i94 % 128;
            if (i94 % 2 != 0 ? j5 + 1951 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (j5 ^ 1951) >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE19 == null) {
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(r12) + 1218;
                    int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19;
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    byte b33 = (byte) 0;
                    c = 6;
                    Object[] objArr46 = new Object[1];
                    D(b33, b33, (byte) $$a.length, objArr46);
                    objE19 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, doubleTapTimeout2, pressedStateDuration, 1662870441, false, (String) objArr46[0], null);
                } else {
                    c = 6;
                }
                Object[] objArr47 = (Object[]) ((Field) objE19).get(null);
                objArr5 = new Object[10];
                objArr5[4] = new int[]{i};
                objArr5[c11] = new int[]{i};
                objArr5[r8] = new int[1];
                int i95 = ((int[]) objArr47[4])[0];
                int i96 = ((int[]) objArr47[c11])[0];
                String str11 = (String) objArr47[5];
                String str12 = (String) objArr47[3];
                String str13 = (String) objArr47[7];
                String str14 = (String) objArr47[1];
                String str15 = (String) objArr47[0];
                String str16 = (String) objArr47[c];
                String str17 = (String) objArr47[2];
                objArr5[5] = str11;
                objArr5[3] = str12;
                objArr5[7] = str13;
                objArr5[1] = str14;
                objArr5[0] = str15;
                objArr5[c] = str16;
                objArr5[2] = str17;
                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                int i97 = ~startUptimeMillis;
                int i98 = ((((-1089144632) + (((~((-1014963888) | i97)) | (~(26594860 | i97))) * (-867))) + ((((~((-1014963888) | startUptimeMillis)) | 1013584003) | (~(26594860 | startUptimeMillis))) * (-1734))) + (((~(startUptimeMillis | 1040178863)) | ((~(i97 | (-1013584004))) | (~((-1379885) | startUptimeMillis)))) * 867)) - 2025344793;
                int i99 = (i98 << 13) ^ i98;
                int i100 = i99 ^ (i99 >>> 17);
                ((int[]) objArr5[9])[0] = i100 ^ (i100 << 5);
                c14 = 7;
                c15 = 5;
            } else {
                c = 6;
                Object[] objArr48 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, gVar)).intValue()), 0, -2025344793};
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE4 == null) {
                    int iLastIndexOf2 = 1216 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                    int bitsPerPixel3 = ImageFormat.getBitsPerPixel(0) + 20;
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    byte b34 = (byte) 0;
                    byte b35 = b34;
                    Object[] objArr49 = new Object[1];
                    D(b34, b35, (byte) (b35 | 7), objArr49);
                    String str18 = (String) objArr49[0];
                    Class cls11 = Integer.TYPE;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, bitsPerPixel3, scrollBarSize, -1463968880, false, str18, new Class[]{cls11, cls11, cls11});
                }
                objArr5 = (Object[]) ((Method) objE4).invoke(null, objArr48);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE5 == null) {
                    int longPressTimeout3 = 1217 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int size2 = 19 - View.MeasureSpec.getSize(0);
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    byte b36 = (byte) 0;
                    Object[] objArr50 = new Object[1];
                    D(b36, b36, (byte) $$a.length, objArr50);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout3, size2, cCombineMeasuredStates, 1662870441, false, (String) objArr50[0], null);
                }
                ((Field) objE5).set(null, objArr5);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE6 == null) {
                        int iCombineMeasuredStates2 = 1217 - View.combineMeasuredStates(0, 0);
                        int i101 = 20 - (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1));
                        char cMyPid = (char) (Process.myPid() >> 22);
                        byte b37 = (byte) 0;
                        byte b38 = b37;
                        Object[] objArr51 = new Object[1];
                        D(b37, b38, (byte) (b38 | 8), objArr51);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates2, i101, cMyPid, 1663354293, false, (String) objArr51[0], null);
                    }
                    ((Field) objE6).set(null, lValueOf5);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
        } else {
            c = 6;
            Object[] objArr410 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, gVar)).intValue()), 0, -2025344793};
            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
            if (objE4 == null) {
                int iLastIndexOf3 = 1216 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                int bitsPerPixel4 = ImageFormat.getBitsPerPixel(0) + 20;
                char scrollBarSize2 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                byte b39 = (byte) 0;
                byte b310 = b39;
                Object[] objArr411 = new Object[1];
                D(b39, b310, (byte) (b310 | 7), objArr411);
                String str19 = (String) objArr411[0];
                Class cls12 = Integer.TYPE;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf3, bitsPerPixel4, scrollBarSize2, -1463968880, false, str19, new Class[]{cls12, cls12, cls12});
            }
            objArr5 = (Object[]) ((Method) objE4).invoke(null, objArr410);
            objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE5 == null) {
                int longPressTimeout4 = 1217 - (ViewConfiguration.getLongPressTimeout() >> 16);
                int size3 = 19 - View.MeasureSpec.getSize(0);
                char cCombineMeasuredStates2 = (char) View.combineMeasuredStates(0, 0);
                byte b311 = (byte) 0;
                Object[] objArr52 = new Object[1];
                D(b311, b311, (byte) $$a.length, objArr52);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout4, size3, cCombineMeasuredStates2, 1662870441, false, (String) objArr52[0], null);
            }
            ((Field) objE5).set(null, objArr5);
            Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE6 == null) {
                int iCombineMeasuredStates3 = 1217 - View.combineMeasuredStates(0, 0);
                int i102 = 20 - (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1));
                char cMyPid2 = (char) (Process.myPid() >> 22);
                byte b312 = (byte) 0;
                byte b313 = b312;
                Object[] objArr53 = new Object[1];
                D(b312, b313, (byte) (b313 | 8), objArr53);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates3, i102, cMyPid2, 1663354293, false, (String) objArr53[0], null);
            }
            ((Field) objE6).set(null, lValueOf6);
        }
        if (((int[]) objArr5[4])[0] == ((int[]) objArr5[c11])[0]) {
            Object[] objArr54 = new Object[10];
            objArr54[4] = new int[]{i};
            objArr54[c11] = new int[]{i};
            objArr54[r8] = new int[1];
            int i103 = ((int[]) objArr5[r8])[0];
            int i104 = ((int[]) objArr5[4])[0];
            int i105 = ((int[]) objArr5[c11])[0];
            String str20 = (String) objArr5[c15];
            String str21 = (String) objArr5[3];
            String str22 = (String) objArr5[c14];
            String str23 = (String) objArr5[1];
            String str24 = (String) objArr5[0];
            String str25 = (String) objArr5[c];
            String str26 = (String) objArr5[2];
            objArr54[c15] = str20;
            objArr54[3] = str21;
            objArr54[c14] = str22;
            objArr54[1] = str23;
            objArr54[0] = str24;
            objArr54[c] = str25;
            objArr54[2] = str26;
            int id = (int) Thread.currentThread().getId();
            int i106 = i103 + ((((-533897078) + (((-469782660) | (~id)) * (-490))) + (((~(id | (-478207368))) | 8424708) * 490)) - 871110232);
            int i107 = (i106 << 13) ^ i106;
            int i108 = i107 ^ (i107 >>> 17);
            ((int[]) objArr54[r8])[0] = i108 ^ (i108 << 5);
            int i109 = y + 113;
            v = i109 % 128;
            try {
                if (i109 % 2 == 0) {
                    Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE20 == null) {
                        int i110 = 1294 - (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1));
                        int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                        char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
                        byte b40 = (byte) 0;
                        Object[] objArr55 = new Object[1];
                        D(b40, b40, (byte) $$a.length, objArr55);
                        objE20 = com.assaabloy.mobilekeys.api.internal.e.a(i110, iIndexOf5, cRgb, 844058451, false, (String) objArr55[0], null);
                    }
                    j = ((Field) objE20).getLong(null);
                    int i111 = 19 / 0;
                    if (j != -1) {
                        clsArr = null;
                        if (j + 1860 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, clsArr).invoke(clsArr, clsArr)).longValue()) {
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE7 == null) {
                                int packedPositionChild2 = 1292 - ExpandableListView.getPackedPositionChild(r12);
                                int iGreen2 = 19 - Color.green(0);
                                char trimmedLength = (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                                byte b41 = (byte) 0;
                                byte b42 = b41;
                                Object[] objArr56 = new Object[1];
                                D(b41, b42, (byte) (b42 | 8), objArr56);
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild2, iGreen2, trimmedLength, 899096927, false, (String) objArr56[0], null);
                            }
                            Object[] objArr57 = (Object[]) ((Field) objE7).get(null);
                            objArr6 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                            int i112 = ((int[]) objArr57[0])[0];
                            int i113 = ((int[]) objArr57[1])[0];
                            int priority = Thread.currentThread().getPriority();
                            int i114 = (((~(386377704 | priority)) | (-784913342)) * 262) + 685195222 + (((~((~priority) | 386377704)) | (-784913342)) * 262) + 1708713144;
                            int i115 = (i114 << 13) ^ i114;
                            int i116 = i115 ^ (i115 >>> 17);
                            ((int[]) objArr6[2])[0] = i116 ^ (i116 << 5);
                        }
                    }
                    obj = objArr6[1];
                    i10 = ((int[]) obj)[0];
                    obj2 = objArr6[0];
                    i11 = ((int[]) obj2)[0];
                    if (i11 == i10) {
                        Object[] objArr58 = {new int[1], new int[1], new int[1]};
                        int i117 = ((int[]) objArr6[2])[0];
                        int i118 = ((int[]) obj2)[0];
                        int i119 = ((int[]) obj)[0];
                        ((int[]) objArr58[0])[0] = i118;
                        ((int[]) objArr58[1])[0] = i119;
                        int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                        int i120 = ~startElapsedRealtime2;
                        int i121 = i117 + (-710459644) + ((939028213 | startElapsedRealtime2) * (-676)) + (((~(900738769 | i120)) | (-939028214)) * 676) + (((~(startElapsedRealtime2 | (-38289445))) | (~(i120 | 317219428)) | 621808785) * 676);
                        int i122 = (i121 << 13) ^ i121;
                        int i123 = i122 ^ (i122 >>> 17);
                        ((int[]) objArr58[2])[0] = i123 ^ (i123 << 5);
                        v = (y + 29) % 128;
                        return gVar.e.a();
                    }
                    throw new RuntimeException(String.valueOf(i11));
                }
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE21 == null) {
                    int maximumDrawingCacheSize = 1293 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 20;
                    char modifierMetaStateMask3 = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                    byte b43 = (byte) 0;
                    Object[] objArr59 = new Object[1];
                    D(b43, b43, (byte) $$a.length, objArr59);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, modifierMetaStateMask2, modifierMetaStateMask3, 844058451, false, (String) objArr59[0], null);
                }
                clsArr = null;
                j = ((Field) objE21).getLong(null);
                if (j != -1) {
                    if (j + 1860 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, clsArr).invoke(clsArr, clsArr)).longValue()) {
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE7 == null) {
                            int packedPositionChild3 = 1292 - ExpandableListView.getPackedPositionChild(r12);
                            int iGreen3 = 19 - Color.green(0);
                            char trimmedLength2 = (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                            byte b44 = (byte) 0;
                            byte b45 = b44;
                            Object[] objArr510 = new Object[1];
                            D(b44, b45, (byte) (b45 | 8), objArr510);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild3, iGreen3, trimmedLength2, 899096927, false, (String) objArr510[0], null);
                        }
                        Object[] objArr511 = (Object[]) ((Field) objE7).get(null);
                        objArr6 = new Object[]{new int[]{i112}, new int[]{i113}, new int[1]};
                        int i1110 = ((int[]) objArr511[0])[0];
                        int i1111 = ((int[]) objArr511[1])[0];
                        int priority2 = Thread.currentThread().getPriority();
                        int i1112 = (((~(386377704 | priority2)) | (-784913342)) * 262) + 685195222 + (((~((~priority2) | 386377704)) | (-784913342)) * 262) + 1708713144;
                        int i1113 = (i1112 << 13) ^ i1112;
                        int i1114 = i1113 ^ (i1113 >>> 17);
                        ((int[]) objArr6[2])[0] = i1114 ^ (i1114 << 5);
                    }
                }
                obj = objArr6[1];
                i10 = ((int[]) obj)[0];
                obj2 = objArr6[0];
                i11 = ((int[]) obj2)[0];
                if (i11 == i10) {
                    Object[] objArr512 = {new int[1], new int[1], new int[1]};
                    int i1115 = ((int[]) objArr6[2])[0];
                    int i1116 = ((int[]) obj2)[0];
                    int i1117 = ((int[]) obj)[0];
                    ((int[]) objArr512[0])[0] = i1116;
                    ((int[]) objArr512[1])[0] = i1117;
                    int startElapsedRealtime3 = (int) Process.getStartElapsedRealtime();
                    int i124 = ~startElapsedRealtime3;
                    int i125 = i1115 + (-710459644) + ((939028213 | startElapsedRealtime3) * (-676)) + (((~(900738769 | i124)) | (-939028214)) * 676) + (((~(startElapsedRealtime3 | (-38289445))) | (~(i124 | 317219428)) | 621808785) * 676);
                    int i126 = (i125 << 13) ^ i125;
                    int i127 = i126 ^ (i126 >>> 17);
                    ((int[]) objArr512[2])[0] = i127 ^ (i127 << 5);
                    v = (y + 29) % 128;
                    return gVar.e.a();
                }
                throw new RuntimeException(String.valueOf(i11));
                Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE22 == null) {
                    int scrollBarFadeDuration = 1293 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 19;
                    char longPressTimeout5 = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                    byte b46 = (byte) 0;
                    Object[] objArr60 = new Object[1];
                    D(b46, b46, (byte) $$a.length, objArr60);
                    objE22 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iNormalizeMetaState, longPressTimeout5, 844058451, false, (String) objArr60[0], null);
                }
                ((Field) objE22).set(null, lValueOf7);
                obj = objArr6[1];
                i10 = ((int[]) obj)[0];
                obj2 = objArr6[0];
                i11 = ((int[]) obj2)[0];
                if (i11 == i10) {
                    Object[] objArr513 = {new int[1], new int[1], new int[1]};
                    int i1118 = ((int[]) objArr6[2])[0];
                    int i1119 = ((int[]) obj2)[0];
                    int i11110 = ((int[]) obj)[0];
                    ((int[]) objArr513[0])[0] = i1119;
                    ((int[]) objArr513[1])[0] = i11110;
                    int startElapsedRealtime4 = (int) Process.getStartElapsedRealtime();
                    int i128 = ~startElapsedRealtime4;
                    int i129 = i1118 + (-710459644) + ((939028213 | startElapsedRealtime4) * (-676)) + (((~(900738769 | i128)) | (-939028214)) * 676) + (((~(startElapsedRealtime4 | (-38289445))) | (~(i128 | 317219428)) | 621808785) * 676);
                    int i1210 = (i129 << 13) ^ i129;
                    int i1211 = i1210 ^ (i1210 >>> 17);
                    ((int[]) objArr513[2])[0] = i1211 ^ (i1211 << 5);
                    v = (y + 29) % 128;
                    return gVar.e.a();
                }
                throw new RuntimeException(String.valueOf(i11));
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
            Object[] objArr61 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, gVar)).intValue()), 1708713144};
            Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE23 == null) {
                int scrollDefaultDelay3 = 1293 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int i130 = (SystemClock.elapsedRealtime() > r12 ? 1 : (SystemClock.elapsedRealtime() == r12 ? 0 : -1)) + 18;
                char cBlue = (char) Color.blue(0);
                byte b47 = (byte) 0;
                byte b48 = b47;
                Object[] objArr62 = new Object[1];
                D(b47, b48, (byte) (b48 | 7), objArr62);
                String str27 = (String) objArr62[0];
                Class cls13 = Integer.TYPE;
                objE23 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay3, i130, cBlue, -753260241, false, str27, new Class[]{cls13, cls13});
            }
            objArr6 = (Object[]) ((Method) objE23).invoke(null, objArr61);
            Object objE24 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE24 == null) {
                int threadPriority = 1293 - ((Process.getThreadPriority(0) + 20) >> 6);
                int i131 = (ViewConfiguration.getGlobalActionKeyTimeout() > r12 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r12 ? 0 : -1)) + 18;
                char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                byte b49 = (byte) 0;
                byte b50 = b49;
                Object[] objArr63 = new Object[1];
                D(b49, b50, (byte) (b50 | 8), objArr63);
                objE24 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, i131, tapTimeout, 899096927, false, (String) objArr63[0], null);
            }
            ((Field) objE24).set(null, objArr6);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr5[c15]);
            arrayList.add((String) objArr5[3]);
            arrayList.add((String) objArr5[c14]);
            arrayList.add((String) objArr5[1]);
            arrayList.add((String) objArr5[0]);
            arrayList.add((String) objArr5[c]);
            arrayList.add((String) objArr5[2]);
            throw null;
        }
    }

    public final l d() {
        int i = (v + 109) % 128;
        y = i;
        l lVar = this.f;
        int i2 = i + 113;
        v = i2 % 128;
        if (i2 % 2 != 0) {
            return lVar;
        }
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        g gVar = (g) objArr[0];
        int i = y + 11;
        v = i % 128;
        int i2 = i % 2;
        boolean zB = gVar.g.b();
        if (i2 == 0) {
            int i3 = 54 / 0;
        }
        v = (y + 17) % 128;
        return Boolean.valueOf(zB);
    }

    public final com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.a> e(byte[] bArr) {
        int i = y + 23;
        v = i % 128;
        int i2 = i % 2;
        com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.a> rVarE = this.e.e(bArr);
        if (i2 == 0) {
            int i3 = 48 / 0;
        }
        return rVarE;
    }

    public final boolean e(Oid oid) {
        boolean zB;
        int i = v + 63;
        y = i % 128;
        int i2 = i % 2;
        com.assaabloy.seos.c.c.d dVar = this.e;
        byte[] bArrSeosData = oid.seosData();
        if (i2 != 0) {
            zB = dVar.b(bArrSeosData);
            int i3 = 14 / 0;
        } else {
            zB = dVar.b(bArrSeosData);
        }
        v = (y + 95) % 128;
        return zB;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        g gVar = (g) objArr[0];
        int i = v + 15;
        int i2 = i % 128;
        y = i2;
        if (i % 2 != 0) {
            gVar.m = false;
        } else {
            gVar.m = true;
        }
        int i3 = i2 + 35;
        v = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 81 / 0;
        }
        return null;
    }
}
