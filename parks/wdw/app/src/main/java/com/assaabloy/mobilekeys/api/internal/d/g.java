package com.assaabloy.mobilekeys.api.internal.d;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
class g implements Callable<f.e> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger b;
    private static char c;
    private static char e;
    private static int f;
    private static int g;
    private static char h;
    private static char i;
    private static int j;
    private static int m;
    private final b a;
    private final d d;

    private static String $$c(int i2, int i3, int i4) {
        int i5 = (i3 * 2) + 114;
        int i10 = i4 * 3;
        byte[] bArr = $$a;
        int i11 = 3 - (i2 * 4);
        byte[] bArr2 = new byte[1 - i10];
        int i12 = 0 - i10;
        int i13 = -1;
        if (bArr == null) {
            i5 = i11 + i12;
            i11 = i11;
            bArr = bArr;
            i13 = -1;
        }
        while (true) {
            int i14 = i13 + 1;
            bArr2[i14] = (byte) i5;
            int i15 = i11 + 1;
            if (i14 == i12) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i5 = bArr[i15] + i5;
            i11 = i15;
            bArr = bArr3;
            i13 = i14;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        m = 1;
        f = 0;
        g = 1;
        c();
        Intrinsics.checkNotNullParameter(g.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {g.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 43 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            b = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i2 = j + 69;
            m = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    g(d dVar, b bVar) {
        this.d = dVar;
        this.a = bVar;
    }

    private f.e b() throws Exception {
        this.d.b();
        Log4KeysLogger log4KeysLogger = b;
        Object[] objArr = new Object[1];
        k("渧괎⫹㣡\uf1cc쑇臀懚ॅ塋ዃ鋕绐蔞ᆠ烉덹ᮈ柾\uf8ec藲\u0efc㟾용棌곛鵛펶叡\ue97a", 29 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), this.a.getClass().getSimpleName());
        f.e eVar = new f.e(true, this.a.d());
        int i2 = g + 17;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 22 / 0;
        }
        return eVar;
    }

    static void c() {
        e = (char) 12310;
        c = (char) 24379;
        h = (char) 25390;
        i = (char) 28343;
    }

    static void init$0() {
        $$a = new byte[]{52, 17, -59, 1};
        $$b = 83;
    }

    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $11 = ($10 + 9) % 128;
            charArray = str.toCharArray();
            $11 = ($10 + 21) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr3 = new char[2];
        $11 = ($10 + 25) % 128;
        while (true) {
            int i5 = kVar.c;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            cArr3[i3] = cArr[i5];
            char c2 = 1;
            cArr3[1] = cArr[i5 + 1];
            int i10 = 58224;
            int i11 = i3;
            while (i11 < 16) {
                char c3 = cArr3[c2];
                char c4 = cArr3[i3];
                char c5 = c2;
                int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) h) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                int i14 = i4;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(i);
                    objArr2[i14] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i3] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int offsetBefore = 2001 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i3);
                        int absoluteGravity = Gravity.getAbsoluteGravity(i3, i3) + 19;
                        char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 36922);
                        byte b2 = (byte) ($$a[3] - 1);
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, absoluteGravity, packedPositionChild, -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i3];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) e) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c);
                    objArr3[i14] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i3] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2001;
                        int i17 = i3;
                        int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i17, i17);
                        char mirror = (char) (AndroidCharacter.getMirror('0') + 36873);
                        byte b4 = (byte) ($$a[3] - 1);
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iIndexOf, mirror, -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c2 = c5;
                    i4 = i14;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i4;
            char c11 = c2;
            int i19 = kVar.c;
            cArr2[i19] = cArr3[0];
            cArr2[i19 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i18];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - Color.alpha(0), ExpandableListView.getPackedPositionGroup(0L) + 16, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 52122), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = i18;
            i3 = 0;
        }
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ f.e call() throws Exception {
        int i2 = g + 39;
        f = i2 % 128;
        int i3 = i2 % 2;
        f.e eVarB = b();
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        return eVarB;
    }
}
