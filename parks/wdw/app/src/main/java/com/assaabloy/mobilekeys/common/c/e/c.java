package com.assaabloy.mobilekeys.common.c.e;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char b;
    private static char c;
    private static char d;
    private static int e;
    private static int h;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, byte r6, byte r7) {
        /*
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.mobilekeys.common.c.e.c.$$a
            int r5 = r5 * 3
            int r5 = r5 + 1
            int r7 = r7 * 3
            int r7 = 114 - r7
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r6 = r6 + 1
            r4 = r0[r6]
        L26:
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.common.c.e.c.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        h = 1;
        d = (char) 21971;
        b = (char) 22822;
        c = (char) 35027;
        a = (char) 10890;
    }

    private static final List<byte[]> b(int i, byte[] bArr, List<byte[]> list, int i2, int i3) {
        while (i3 > 0) {
            int iMin = Math.min(i3, i);
            int i4 = i2 + iMin;
            list.add(ArraysKt.sliceArray(bArr, RangesKt.until(i2, i4)));
            i3 -= iMin;
            e = (h + 31) % 128;
            i2 = i4;
        }
        h = (e + 75) % 128;
        return list;
    }

    @NotNull
    public static final byte[] c(@NotNull byte[]... bArr) {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        int length2 = 0;
        while (i2 < length) {
            int i3 = e + 119;
            h = i3 % 128;
            if (i3 % 2 == 0) {
                length2 /= bArr[i2].length;
                i2 += SignalFilter.MAX_RSSI;
            } else {
                length2 += bArr[i2].length;
                i2++;
            }
        }
        byte[] bArr2 = new byte[length2];
        int length3 = bArr.length;
        int length4 = 0;
        while (i < length3) {
            byte[] bArr3 = bArr[i];
            ArraysKt.copyInto$default(bArr3, bArr2, length4, 0, 0, 12, (Object) null);
            length4 += bArr3.length;
            i++;
            h = (e + 17) % 128;
        }
        return bArr2;
    }

    @NotNull
    private static List<byte[]> e(@NotNull byte[] bArr, int i) throws Throwable {
        e = (h + 81) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        if (i > 0) {
            e = (h + 101) % 128;
            return CollectionsKt.toList(b(i, bArr, new ArrayList(), 0, bArr.length));
        }
        e = (h + 43) % 128;
        Object[] objArr = new Object[1];
        f("䧮瞷ּ誉ϔ\uf7cc䒳ꓰ攐ꮉⵐᔦ咷浜ꎏ藓떪촐㰶╓覬ⶁ", Drawable.resolveOpacity(0, 0) + 22, objArr);
        throw new IllegalArgumentException(((String) objArr[0]).intern());
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 11) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr2 = new char[cArr.length];
        int i2 = 0;
        kVar.c = 0;
        int i3 = 2;
        char[] cArr3 = new char[2];
        $11 = ($10 + 95) % 128;
        while (true) {
            int i4 = kVar.c;
            if (i4 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i5 = $10 + 69;
            $11 = i5 % 128;
            char c2 = 1;
            if (i5 % i3 == 0) {
                cArr3[1] = cArr[i4];
                cArr3[i2] = cArr[i4 % 0];
            } else {
                cArr3[i2] = cArr[i4];
                cArr3[1] = cArr[i4 + 1];
            }
            int i10 = 58224;
            int i11 = i2;
            while (i11 < 16) {
                $10 = ($11 + 53) % 128;
                char c3 = cArr3[c2];
                char c4 = cArr3[i2];
                char c5 = c2;
                int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(a);
                    objArr2[i3] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i2] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int scrollDefaultDelay = 2001 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int i14 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 36922);
                        byte b2 = $$a[c5];
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, i14, gidForName, -1173732311, false, $$c(b3, (byte) (b3 - 1), b2), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i2];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(b);
                    objArr3[i3] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i2] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i17 = i2;
                        int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i17) + 2001;
                        int iResolveSizeAndState = 19 - View.resolveSizeAndState(i17, i17, i17);
                        char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i17, i17) + 36921);
                        byte b4 = $$a[c5];
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, iResolveSizeAndState, cIndexOf, -1173732311, false, $$c(b5, (byte) (b5 - 1), b4), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c2 = c5;
                    i3 = i3;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i3;
            char c11 = c2;
            int i19 = kVar.c;
            cArr2[i19] = cArr3[0];
            cArr2[i19 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i18];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 16 - ExpandableListView.getPackedPositionGroup(0L), (char) (52121 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i3 = i18;
            i2 = 0;
        }
    }

    static void init$0() {
        $$a = new byte[]{69, 0, -57, -62};
        $$b = 172;
    }

    @NotNull
    public static final List<byte[]> b(@NotNull byte[] bArr) throws Throwable {
        h = (e + 35) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        List<byte[]> listE = e(bArr, (int) Math.ceil(((double) bArr.length) / 2.0d));
        h = (e + 61) % 128;
        return listE;
    }
}
