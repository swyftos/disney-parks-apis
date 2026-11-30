package com.assaabloy.mobilekeys.api.ble.b;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerAction;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class q {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long c;
    private static char[] d;
    private static int i;
    private static int j;

    @NotNull
    private final OpeningTriggerAction a;

    @NotNull
    private final Reader b;

    @NotNull
    private final m e;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, short r7, int r8) {
        /*
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.q.$$c
            int r6 = 122 - r6
            int r8 = r8 * 4
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r6
            r6 = r8
            r4 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r3 = r0[r7]
        L25:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.q.$$e(short, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        j = 0;
        i = 1;
        d = new char[]{31675, 31583, 31544, 31542, 31544, 31541, 31580, 31582, 31540, 31541, 31541, 31539, 31540, 31561, 31559, 31536, 31537, 31546, 31541, 31542, 31547, 31541, 31570, 31573, 31544, 31542, 31544, 31541, 31580, 31555, 31541, 31536, 31537, 31538, 31543, 31565, 31559, 31540, 31541, 31541, 31539, 31540, 31561, 31559, 31536, 31537, 31546, 31541, 31542, 31547, 31557, 31660, 31555, 31526, 31496, 31488, 31519, 31489, 31496, 31508, 31602, 31477, 31517, 31519, 31473, 31499, 31472, 31503, 31503, 31488, 31488, 31475, 31473, 31475, 31503, 31495, 31499, 31503, 31687, 31642, 31642, 31659, 31659, 31646, 31644, 31646, 31642, 31634, 31638, 31642, 31646, 31616, 31656, 31687, 31677, 31646, 31679, 31649, 31617, 31641, 31644, 31617, 31646, 31641, 31672, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31689, 31645, 31636, 31638, 31641};
        c = 8620177607680092296L;
    }

    public q(@NotNull m mVar, @NotNull OpeningTriggerAction openingTriggerAction, @NotNull Reader reader) {
        Intrinsics.checkNotNullParameter(mVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(openingTriggerAction, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = mVar;
        this.a = openingTriggerAction;
        this.b = reader;
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            $10 = ($11 + 83) % 128;
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i3 = 0;
        int i4 = iArr[0];
        byte b = 1;
        int i5 = iArr[1];
        int i10 = 2;
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr = d;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            $10 = ($11 + 111) % 128;
            int i13 = 0;
            while (i13 < length) {
                try {
                    byte b2 = b;
                    Object[] objArr2 = {Integer.valueOf(cArr[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b3 = (byte) i10;
                        byte b4 = (byte) (b3 - 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getFadingEdgeLength() >> 16) + 1934, 20 - Color.argb(i3, i3, i3, i3), (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1365535612, false, $$e(b3, b4, b4), new Class[]{cls});
                    }
                    cArr2[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    b = b2;
                    bArr = bArr;
                    i3 = 0;
                    i10 = 2;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        byte[] bArr2 = bArr;
        byte b5 = b;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            $11 = ($10 + 49) % 128;
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i14 = sVar.e;
                if (i14 >= i5) {
                    break;
                }
                if (bArr2[i14] == b5) {
                    $10 = ($11 + 23) % 128;
                    Object[] objArr3 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1660;
                        int iMyTid = (Process.myTid() >> 22) + 19;
                        char c3 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                        byte length2 = (byte) $$c.length;
                        byte b10 = (byte) (length2 - 4);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iMyTid, c3, 1956421081, false, $$e(length2, b10, b10), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b11 = (byte) 5;
                        byte b12 = (byte) (b11 - 5);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 18 - Color.argb(0, 0, 0, 0), (char) (ViewConfiguration.getTapTimeout() >> 16), -1206098790, false, $$e(b11, b12, b12), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - KeyEvent.normalizeMetaState(0), View.resolveSize(0, 0) + 55, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                b5 = 1;
            }
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i15 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr3, i15, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i15);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                cArr6[i16] = cArr3[(i5 - i16) - 1];
                sVar.e = i16 + 1;
            }
            cArr3 = cArr6;
        }
        if (i11 > 0) {
            sVar.e = 0;
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i5) {
                    break;
                }
                cArr3[i17] = (char) (cArr3[i17] - iArr[2]);
                sVar.e = i17 + 1;
            }
        }
        String str3 = new String(cArr3);
        int i18 = $11 + 5;
        $10 = i18 % 128;
        if (i18 % 2 == 0) {
            objArr[0] = str3;
        } else {
            int i19 = 45 / 0;
            objArr[0] = str3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0209  */
    /* JADX WARN: Code duplicated, block: B:52:0x020a  */
    private static void g(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        if (str != null) {
            int i3 = $10 + 107;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        int i4 = 0;
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= cArr.length) {
                break;
            }
            int i10 = $10 + 93;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            Class cls = Integer.TYPE;
            if (i11 == 0) {
                char c2 = cArr[i5];
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = jVar;
                    objArr2[1] = jVar;
                    objArr2[i4] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        byte b = (byte) i4;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(AndroidCharacter.getMirror('0') + 1188, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 18, (char) ((-16777216) - Color.rgb(i4, i4, i4)), 699471353, false, $$e(b, b2, b2), new Class[]{cls, Object.class, Object.class});
                    }
                    jArr[i5] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() / (c / (-7096014240360990763L));
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = jVar;
                    objArr3[i4] = jVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE2 == null) {
                        int i12 = i4;
                        byte b3 = (byte) i12;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - View.resolveSizeAndState(i12, i12, i12), (ExpandableListView.getPackedPositionForChild(i12, i12) > r13 ? 1 : (ExpandableListView.getPackedPositionForChild(i12, i12) == r13 ? 0 : -1)) + 20, (char) (ExpandableListView.getPackedPositionGroup(0L) + 8784), 15327058, false, $$e((byte) 57, b3, b3), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr4 = {Integer.valueOf(cArr[i5]), jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE3 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1236 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), Color.alpha(0) + 19, (char) ExpandableListView.getPackedPositionGroup(0L), 699471353, false, $$e(b4, b5, b5), new Class[]{cls, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (c ^ (-7096014240360990763L));
                Object[] objArr5 = {jVar, jVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 976, 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (8784 - Color.red(0)), 15327058, false, $$e((byte) 57, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            i4 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i13 = jVar.d;
            if (i13 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            $10 = ($11 + 29) % 128;
            cArr2[i13] = (char) jArr[i13];
            Object[] objArr6 = {jVar, jVar};
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE5 == null) {
                byte b11 = (byte) 0;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 976, 19 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (ExpandableListView.getPackedPositionType(0L) + 8784), 15327058, false, $$e((byte) 57, b11, b11), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
            $11 = ($10 + 7) % 128;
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
    private static void h(short r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 + 98
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.q.$$a
            int r6 = r6 * 4
            int r6 = 4 - r6
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L27
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r0[r6]
        L27:
            int r8 = r8 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.q.h(short, short, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{15, -17, 118, -113};
        $$b = 116;
    }

    static void init$1() {
        $$c = new byte[]{24, -63, -23, 94};
        $$d = 28;
    }

    @NotNull
    public final m a() {
        int i2 = (j + 39) % 128;
        i = i2;
        m mVar = this.e;
        j = (i2 + 33) % 128;
        return mVar;
    }

    @NotNull
    public final OpeningTriggerAction c() {
        int i2 = (i + 51) % 128;
        j = i2;
        OpeningTriggerAction openingTriggerAction = this.a;
        i = (i2 + 121) % 128;
        return openingTriggerAction;
    }

    @NotNull
    public final m d() {
        int i2 = j;
        m mVar = this.e;
        int i3 = i2 + 111;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 27 / 0;
        }
        return mVar;
    }

    @NotNull
    public final OpeningTriggerAction e() {
        int i2 = i + 61;
        int i3 = i2 % 128;
        j = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        OpeningTriggerAction openingTriggerAction = this.a;
        i = (i3 + 67) % 128;
        return openingTriggerAction;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            i = (j + 75) % 128;
            return true;
        }
        if (!(obj instanceof q)) {
            int i2 = j + 69;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            throw null;
        }
        q qVar = (q) obj;
        if (this.e != qVar.e || !Intrinsics.areEqual(this.a, qVar.a)) {
            return false;
        }
        if (Intrinsics.areEqual(this.b, qVar.b)) {
            return true;
        }
        i = (j + 91) % 128;
        return false;
    }

    public final int hashCode() {
        int i2 = j + 59;
        i = i2 % 128;
        return i2 % 2 == 0 ? (((this.e.hashCode() >>> 14) / this.a.hashCode()) % 88) >>> this.b.hashCode() : (((this.e.hashCode() * 31) + this.a.hashCode()) * 31) + this.b.hashCode();
    }

    @NotNull
    public final String toString() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        f(true, "\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{0, 51, 90, 0}, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(this.e);
        Object[] objArr2 = new Object[1];
        g("ά眸쾶⟱븽᙭溬원嵈", 26693 - (Process.myPid() >> 22), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(this.a);
        Object[] objArr3 = new Object[1];
        f(false, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{51, 9, 141, 0}, objArr3);
        sb.append(((String) objArr3[0]).intern());
        sb.append(this.b);
        sb.append(')');
        String string = sb.toString();
        i = (j + 89) % 128;
        return string;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r28, int r29, int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 1412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.q.d(android.content.Context, int, int, int):java.lang.Object[]");
    }
}
