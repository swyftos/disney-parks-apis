package com.assaabloy.mobilekeys.common.c.e;

import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.Closeable;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class h {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static char c;
    private static long d;
    private static int e;

    private static String $$c(byte b2, short s, short s2) {
        int i = s + 112;
        byte[] bArr = $$a;
        int i2 = 3 - (b2 * 3);
        int i3 = s2 * 2;
        byte[] bArr2 = new byte[i3 + 1];
        int i4 = -1;
        if (bArr == null) {
            i = (-i) + i3;
            bArr = bArr;
            i4 = -1;
        }
        while (true) {
            i2++;
            int i5 = i4 + 1;
            bArr2[i5] = (byte) i;
            if (i5 == i3) {
                return new String(bArr2, 0);
            }
            i = (-bArr[i2]) + i;
            bArr = bArr;
            i4 = i5;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        e = 1;
        d = -5063132714524906105L;
        b = 739601799;
        c = (char) 11234;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 function1, Object obj) {
        int i = e + 27;
        a = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        function1.invoke(obj);
        int i2 = e + 57;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public static final <T> boolean c(T t, @NotNull T... tArr) {
        int i = e + 65;
        a = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(tArr, ResidentOffersDataFactory.EMPTY_STRING);
            return ArraysKt.contains(tArr, t);
        }
        Intrinsics.checkNotNullParameter(tArr, ResidentOffersDataFactory.EMPTY_STRING);
        boolean zContains = ArraysKt.contains(tArr, t);
        int i2 = 13 / 0;
        return zContains;
    }

    @NotNull
    public static final <T> Iterable<T> d(T t) {
        int i = e + 103;
        a = i % 128;
        int i2 = i % 2;
        List listListOf = CollectionsKt.listOf(t);
        if (i2 == 0) {
            return listListOf;
        }
        throw null;
    }

    @NotNull
    public static final String e(@NotNull Object obj) {
        e = (a + 5) % 128;
        Intrinsics.checkNotNullParameter(obj, ResidentOffersDataFactory.EMPTY_STRING);
        return obj.getClass().getSimpleName();
    }

    private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        int i2 = ($10 + 97) % 128;
        $11 = i2;
        int i3 = 2;
        Object obj = null;
        if (str3 != null) {
            int i4 = i2 + 47;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str3.toCharArray();
                throw null;
            }
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != null) {
            $10 = ($11 + 17) % 128;
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = charArray3.length;
        char[] cArr4 = new char[length2];
        int i5 = 0;
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(charArray3, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr2.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        $11 = ($10 + 89) % 128;
        while (hVar.d < length3) {
            $11 = ($10 + 109) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 840, 16 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (Gravity.getAbsoluteGravity(i5, i5) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i5;
                    byte b3 = (byte) (b2 + 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1198, 19 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1884845281, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{Object.class});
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
                    int bitsPerPixel = 2137 - ImageFormat.getBitsPerPixel(i5);
                    int i11 = 21 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1));
                    char size = (char) View.MeasureSpec.getSize(i5);
                    byte b4 = (byte) i5;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, i11, size, -668933860, false, $$c(b4, b5, b5), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr3[iIntValue2] * 32718;
                char c3 = cArr4[iIntValue];
                int i13 = i3;
                Object[] objArr5 = new Object[i13];
                objArr5[1] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 2040, 'D' - AndroidCharacter.getMirror('0'), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 1325999519, false, $$c(b10, (byte) (b10 | 9), b10), new Class[]{cls, cls});
                }
                obj = null;
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i14 = hVar.d;
                cArr5[i14] = (char) (((((long) (c4 ^ cArr2[i14])) ^ (d ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) b) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) c) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                length3 = length3;
                i3 = i13;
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

    static void init$0() {
        $$a = new byte[]{29, -127, -46, 6};
        $$b = 67;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [int, java.io.Closeable] */
    public static final <T, R> R b(final T t, @NotNull final Function1<? super T, ? extends Object> function1, @NotNull Function1<? super T, ? extends R> function2) {
        int i = a + 101;
        e = i % 128;
        ?? r0 = i % 2;
        try {
            if (r0 != 0) {
                Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullParameter(function2, ResidentOffersDataFactory.EMPTY_STRING);
                Closeable closeable = new Closeable() { // from class: com.assaabloy.mobilekeys.common.c.e.k
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        h.a(function1, t);
                    }
                };
                R r = (R) function2.invoke(t);
                CloseableKt.closeFinally(closeable, (Throwable) null);
                return r;
            }
            Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(function2, ResidentOffersDataFactory.EMPTY_STRING);
            Closeable closeable2 = new Closeable() { // from class: com.assaabloy.mobilekeys.common.c.e.k
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    h.a(function1, t);
                }
            };
            function2.invoke(t);
            CloseableKt.closeFinally(closeable2, (Throwable) null);
            throw null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally((Closeable) r0, th2);
                throw th3;
            }
        }
    }

    public static final boolean e(@Nullable CharSequence charSequence) {
        int i = e;
        a = (i + 69) % 128;
        if (charSequence == null) {
            return true;
        }
        a = (i + 37) % 128;
        return charSequence.length() == 0;
    }
}
