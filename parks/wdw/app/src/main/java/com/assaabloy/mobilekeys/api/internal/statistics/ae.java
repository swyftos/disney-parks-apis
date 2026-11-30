package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class ae {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    public static final ae a;
    private static ae b;
    private static ae c;
    public static final ae d;
    private static ae e;
    private static int f;
    private static final /* synthetic */ ae[] g;
    private static ae i;
    private static ae j;
    private static int l;
    private static int m;
    private static int n;
    private static int o;
    private final OpeningType h;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, int r8) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r7 = r7 + 4
            int r6 = r6 * 2
            int r6 = r6 + 102
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ae.$$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r6 = r7
            r4 = r8
            r3 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ae.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        l = 0;
        m = 1;
        n = 0;
        o = 1;
        d();
        Object[] objArr = new Object[1];
        k(((Process.getThreadPriority(0) + 20) >> 6) + 3, false, "\u0007\uffff￼", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 3, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 186, objArr);
        a = new ae(((String) objArr[0]).intern(), 0, null);
        Object[] objArr2 = new Object[1];
        k(2 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), true, "\u0005\ufff6\uffff￼\u0003\u0000\b", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 8, 193 - View.resolveSize(0, 0), objArr2);
        d = new ae(((String) objArr2[0]).intern(), 1, null);
        Object[] objArr3 = new Object[1];
        k(5 - ((byte) KeyEvent.getModifierMetaStateMask()), false, "\u0000\ufff9\u0013\b\ufff5\u0004\ufff6", 7 - Color.argb(0, 0, 0, 0), View.resolveSizeAndState(0, 0, 0) + 190, objArr3);
        b = new ae(((String) objArr3[0]).intern(), 2, OpeningType.PROXIMITY);
        Object[] objArr4 = new Object[1];
        k(7 - KeyEvent.getDeadChar(0, 0), false, "\u0004\ufffe\ufff7\u0004\ufff9\ufffb\ufffa\ufff8\u0002\ufffb\u0015\n\ufff7\u0006\u0015\ufffb", View.resolveSize(0, 0) + 16, (Process.myPid() >> 22) + 188, objArr4);
        e = new ae(((String) objArr4[0]).intern(), 3, OpeningType.PROXIMITY_ENHANCED);
        Object[] objArr5 = new Object[1];
        k(6 - View.resolveSizeAndState(0, 0, 0), false, "\ufff6\u0000\ufff9\u0013\b\ufffb", 6 - Color.alpha(0), 190 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr5);
        c = new ae(((String) objArr5[0]).intern(), 4, OpeningType.MOTION);
        Object[] objArr6 = new Object[1];
        k(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 12, false, "\u0001\ufffa\u0014\b\ufffa\ufff6\u0002\u0001\ufffa\b\b\ufff7", (ViewConfiguration.getJumpTapTimeout() >> 16) + 12, 189 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr6);
        j = new ae(((String) objArr6[0]).intern(), 5, OpeningType.SEAMLESS);
        Object[] objArr7 = new Object[1];
        k((ViewConfiguration.getFadingEdgeLength() >> 16) + 3, false, "\ufff6\u0005\u0005\ufff7\u0001\ufffa\u0014", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 7, 189 - KeyEvent.normalizeMetaState(0), objArr7);
        i = new ae(((String) objArr7[0]).intern(), 6, OpeningType.APPLICATION_SPECIFIC);
        g = c();
        m = (l + 119) % 128;
    }

    private ae(String str, int i2, OpeningType openingType) {
        super(str, i2);
        this.h = openingType;
    }

    public static ae a(OpeningType openingType) throws CloneNotSupportedException {
        for (ae aeVar : values()) {
            int i2 = n;
            o = (i2 + 71) % 128;
            if (openingType == aeVar.h) {
                int i3 = i2 + 9;
                o = i3 % 128;
                if (i3 % 2 != 0) {
                    return aeVar;
                }
                throw null;
            }
        }
        throw new EnumConstantNotPresentException(ae.class, openingType.name());
    }

    private static /* synthetic */ ae[] c() {
        int i2 = (n + 113) % 128;
        o = i2;
        ae[] aeVarArr = {a, d, b, e, c, j, i};
        int i3 = i2 + 115;
        n = i3 % 128;
        if (i3 % 2 == 0) {
            return aeVarArr;
        }
        throw null;
    }

    static void d() {
        f = -2108220198;
    }

    static void init$0() {
        $$a = new byte[]{17, -25, 102, 56};
        $$b = 131;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x017b  */
    /* JADX WARN: Code duplicated, block: B:43:0x017c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    private static void k(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        Object charArray;
        int i5;
        Throwable cause;
        int i10;
        int i11 = $10;
        int i12 = i11 + 105;
        $11 = i12 % 128;
        int i13 = 0;
        if (i12 % 2 == 0) {
            int i14 = 56 / 0;
            if (str != null) {
                $11 = (i11 + 15) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            $11 = (i11 + 15) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = (char[]) charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i3];
        mVar.d = 0;
        while (true) {
            int i15 = mVar.d;
            if (i15 >= i3) {
                break;
            }
            char c2 = cArr[i15];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i15] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(f);
                objArr2[i13] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 1274;
                    int trimmedLength = 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    char c4 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(i13, i13) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i13, i13) == 0L ? 0 : -1)));
                    i10 = 224540892;
                    byte b2 = (byte) i13;
                    byte b3 = (byte) (b2 - 1);
                    String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, trimmedLength, c4, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr2[i15] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i13] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                if (objE2 == null) {
                    int gidForName = 1160 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int jumpTapTimeout = 19 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int i16 = i13;
                    char cMakeMeasureSpec = (char) (4786 - View.MeasureSpec.makeMeasureSpec(i16, i16));
                    byte b4 = (byte) ($$b & 5);
                    byte b5 = (byte) (-b4);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, jumpTapTimeout, cMakeMeasureSpec, -1425669691, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i13 = 0;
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
            char[] cArr3 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i17 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i17, i17);
            int i18 = mVar.c;
            System.arraycopy(cArr3, i18, cArr2, 0, i3 - i18);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = i5;
            $11 = ($10 + 79) % 128;
            while (true) {
                int i19 = mVar.d;
                if (i19 >= i3) {
                    break;
                }
                cArr4[i19] = cArr2[(i3 - i19) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1162;
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                    char cIndexOf = (char) (4786 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING));
                    byte b10 = (byte) ($$b & 5);
                    byte b11 = (byte) (-b10);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, scrollBarFadeDuration, cIndexOf, -1425669691, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    public static ae valueOf(String str) {
        n = (o + 73) % 128;
        ae aeVar = (ae) Enum.valueOf(ae.class, str);
        int i2 = o + 7;
        n = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return aeVar;
    }

    public static ae[] values() throws CloneNotSupportedException {
        int i2 = o + 37;
        n = i2 % 128;
        if (i2 % 2 != 0) {
            g.clone();
            throw null;
        }
        ae[] aeVarArr = (ae[]) g.clone();
        int i3 = o + 31;
        n = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 14 / 0;
        }
        return aeVarArr;
    }
}
