package com.assaabloy.mobilekeys.api.internal.util;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.util.encoders.Base64;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static int d;
    private static int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, byte r6, short r7) {
        /*
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r7 = r7 + 117
            int r5 = r5 * 3
            int r0 = r5 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.util.b.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r7
            r4 = r2
            r7 = r5
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L23:
            int r6 = r6 + 1
            r3 = r1[r6]
        L27:
            int r7 = r7 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.util.b.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        e = 1;
        a = new char[]{31570};
    }

    @NotNull
    public static final byte[][] b(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        byte[][] bArrE = e(new String(bArr, Charsets.UTF_8));
        int i = e + 15;
        d = i % 128;
        if (i % 2 == 0) {
            return bArrE;
        }
        throw null;
    }

    @NotNull
    public static final byte[] c(@NotNull byte[][] bArr) {
        int i = e + 111;
        d = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullExpressionValue(b(bArr).getBytes(Charsets.UTF_8), ResidentOffersDataFactory.EMPTY_STRING);
            throw null;
        }
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        byte[] bytes = b(bArr).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, ResidentOffersDataFactory.EMPTY_STRING);
        e = (d + 33) % 128;
        return bytes;
    }

    private static final byte[][] d(List<String> list) {
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            d = (e + 87) % 128;
            arrayList.add(Base64.decode((String) it.next()));
        }
        byte[][] bArr = (byte[][]) arrayList.toArray(new byte[0][]);
        int i = e + 73;
        d = i % 128;
        if (i % 2 == 0) {
            return bArr;
        }
        throw null;
    }

    @NotNull
    public static final byte[][] e(@NotNull String str) {
        int i = e + 125;
        d = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            return d(c(str));
        }
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        d(c(str));
        throw null;
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        int i2;
        char[] cArr;
        char c;
        String str2 = str;
        $10 = ($11 + 107) % 128;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i3 = 0;
        int i4 = iArr[0];
        char c2 = 1;
        int i5 = iArr[1];
        int i10 = 2;
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    int i14 = i10;
                    Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) i3;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1934 - (ViewConfiguration.getEdgeSlop() >> 16), View.resolveSize(i3, i3) + 20, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1365535612, false, $$c(b, b2, (byte) (b2 + 3)), new Class[]{cls});
                    }
                    cArr3[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    $11 = ($10 + 79) % 128;
                    i10 = i14;
                    c2 = c2;
                    bArr = bArr;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        byte[] bArr2 = bArr;
        char c3 = c2;
        int i15 = i10;
        char[] cArr4 = new char[i5];
        System.arraycopy(cArr2, i4, cArr4, 0, i5);
        if (bArr2 != null) {
            int i16 = $10 + 119;
            $11 = i16 % 128;
            if (i16 % 2 == 0) {
                cArr = new char[i5];
                sVar.e = 0;
                c = c3;
            } else {
                cArr = new char[i5];
                sVar.e = 0;
                c = 0;
            }
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i5) {
                    break;
                }
                char c4 = c3;
                if (bArr2[i17] == c4) {
                    char c5 = cArr4[i17];
                    Object[] objArr3 = new Object[i15];
                    objArr3[c4] = Integer.valueOf(c);
                    objArr3[0] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1659, 19 - Drawable.resolveOpacity(0, 0), (char) View.MeasureSpec.getSize(0), 1956421081, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls, cls});
                    }
                    cArr[i17] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr4[i17]), Integer.valueOf(c)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1621, View.resolveSize(0, 0) + 18, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), -1206098790, false, $$c(b5, b10, b10), new Class[]{cls, cls});
                    }
                    cArr[i17] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c = cArr[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 421, 55 - View.getDefaultSize(0, 0), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i15 = 2;
                c3 = 1;
            }
            cArr4 = cArr;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr4, 0, cArr5, 0, i5);
            int i18 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr4, i18, i12);
            System.arraycopy(cArr5, i12, cArr4, 0, i18);
        } else {
            i = 0;
        }
        if (z) {
            $10 = ($11 + 85) % 128;
            char[] cArr6 = new char[i5];
            sVar.e = i;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i5) {
                    break;
                }
                $10 = ($11 + 65) % 128;
                cArr6[i19] = cArr4[(i5 - i19) - 1];
                sVar.e = i19 + 1;
            }
            cArr4 = cArr6;
        }
        if (i11 > 0) {
            $11 = ($10 + 63) % 128;
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i5) {
                    break;
                }
                int i21 = $10 + 109;
                $11 = i21 % 128;
                if (i21 % 2 == 0) {
                    cArr4[i20] = (char) (cArr4[i20] % iArr[2]);
                    i2 = i20 >> 1;
                } else {
                    cArr4[i20] = (char) (cArr4[i20] - iArr[2]);
                    i2 = i20 + 1;
                }
                sVar.e = i2;
            }
        }
        objArr[0] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{54, -75, 23, 102};
        $$b = 180;
    }

    @NotNull
    public static final String b(@NotNull byte[][] bArr) throws Throwable {
        e = (d + 81) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        String strC = c(d(bArr));
        int i = d + 67;
        e = i % 128;
        if (i % 2 == 0) {
            int i2 = 84 / 0;
        }
        return strC;
    }

    private static final String c(List<String> list) throws Throwable {
        e = (d + 53) % 128;
        Object[] objArr = new Object[1];
        f(true, null, new int[]{0, 1, 118, 1}, objArr);
        String strJoinToString$default = CollectionsKt.joinToString$default(list, ((String) objArr[0]).intern(), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        e = (d + 41) % 128;
        return strJoinToString$default;
    }

    private static final List<String> c(String str) throws Throwable {
        d = (e + 91) % 128;
        Object[] objArr = new Object[1];
        f(true, null, new int[]{0, 1, 118, 1}, objArr);
        List listSplit$default = StringsKt.split$default(str, new String[]{((String) objArr[0]).intern()}, false, 0, 6, (Object) null);
        if (!listSplit$default.isEmpty()) {
            d = (e + 23) % 128;
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() == 0) {
                    int i = e + 71;
                    d = i % 128;
                    if (i % 2 != 0) {
                    }
                }
                return CollectionsKt.take(listSplit$default, listIterator.nextIndex() + 1);
            }
        }
        return CollectionsKt.emptyList();
    }

    private static final List<String> d(byte[][] bArr) {
        ArrayList arrayList = new ArrayList(bArr.length);
        e = (d + 1) % 128;
        for (byte[] bArr2 : bArr) {
            e = (d + 21) % 128;
            arrayList.add(Base64.toBase64String(bArr2));
        }
        return arrayList;
    }
}
