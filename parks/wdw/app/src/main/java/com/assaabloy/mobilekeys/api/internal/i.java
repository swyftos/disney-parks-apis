package com.assaabloy.mobilekeys.api.internal;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class i {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long e;
    private static int f;
    private static int i;

    @Nullable
    private Object a;
    private long b;

    @NotNull
    private final c c;
    private long d;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, int r8, byte r9) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.i.$$a
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r8 = r8 * 2
            int r8 = 3 - r8
            int r9 = r9 + 107
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r9 = r8
            r3 = r0
            r5 = r2
            r0 = r7
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r9
            int r8 = r8 + 1
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2d:
            int r8 = -r8
            int r8 = r8 + r0
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.i.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        f = 1;
        e = -5766492163349251821L;
    }

    public /* synthetic */ i(byte b) {
        this(new p());
    }

    private final void d(long j) throws Throwable {
        if (j < this.b || j <= this.d + 20000) {
            int i2 = f + 33;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 13 / 0;
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        g("\uf093\u2e79\uf0fd珺뢜̳윞蜃\udee0", Color.alpha(0), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(j);
        Object[] objArr2 = new Object[1];
        g("베派벌ヲ騼ↈ뒌쭳룉괧꧑㰷厁\u2006ㄾꐣ", ViewConfiguration.getMaximumDrawingCacheSize() >> 24, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(this.d);
        Object[] objArr3 = new Object[1];
        g("勴⁝勘綑ୟ냫矇┧\uf5aa湬㢲ｼ뷁浿ꀓ朡㖈\ue49b⦗", View.resolveSizeAndState(0, 0, 0), objArr3);
        sb.append(((String) objArr3[0]).intern());
        sb.append(this.b);
        Object[] objArr4 = new Object[1];
        g("ꙭ\udb49ꙁ蚅즹爊⺞톤\u0eef㜿﨑", ViewConfiguration.getTouchSlop() >> 8, objArr4);
        sb.append(((String) objArr4[0]).intern());
        sb.append(this.a);
        throw new IllegalStateException(sb.toString());
    }

    private static void g(String str, int i2, Object[] objArr) throws Throwable {
        int i3 = $11 + 21;
        $10 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(e ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 39) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(e)};
                Object objE = e.e(-783806121);
                if (objE == null) {
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1982;
                    int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 19;
                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                    byte b = $$a[2];
                    byte b2 = (byte) (b - 1);
                    String str$$c = $$c(b2, b2, b);
                    Class cls = Long.TYPE;
                    objE = e.a(iNormalizeMetaState, iCombineMeasuredStates, deadChar, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = e.e(-113631497);
                if (objE2 == null) {
                    int iRgb = Color.rgb(0, 0, 0) + 16779295;
                    int offsetAfter = 20 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char c = (char) (56879 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                    byte b3 = (byte) ($$a[2] - 1);
                    byte b4 = b3;
                    objE2 = e.a(iRgb, offsetAfter, c, 1600006126, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 17) % 128;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{31, -41, 1, -40};
        $$b = 77;
    }

    @JvmOverloads
    public final synchronized boolean b(@NotNull Object obj, long j) {
        i = (f + 1) % 128;
        Intrinsics.checkNotNullParameter(obj, ResidentOffersDataFactory.EMPTY_STRING);
        if (this.a != obj) {
            return false;
        }
        i = (f + 79) % 128;
        this.b = this.c.c() + j;
        this.a = null;
        return true;
    }

    public final synchronized boolean c(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, ResidentOffersDataFactory.EMPTY_STRING);
        long jC = this.c.c();
        if (this.a == null) {
            int i2 = i;
            f = (i2 + 77) % 128;
            if (jC >= this.b) {
                f = (i2 + 113) % 128;
                this.a = obj;
                this.d = jC;
                return true;
            }
        }
        d(jC);
        f = (i + 89) % 128;
        return false;
    }

    private i(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = cVar;
    }

    public i() {
        this((byte) 0);
    }

    public static /* synthetic */ boolean d(i iVar, Object obj) {
        i = (f + 125) % 128;
        boolean zB = iVar.b(obj, 0L);
        i = (f + 77) % 128;
        return zB;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        com.assaabloy.mobilekeys.api.internal.i.i = (com.assaabloy.mobilekeys.api.internal.i.f + 9) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r3.a == r4) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r3.a == r4) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        com.assaabloy.mobilekeys.api.internal.i.f = (com.assaabloy.mobilekeys.api.internal.i.i + 79) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = com.assaabloy.mobilekeys.api.internal.i.i
            int r0 = r0 + 103
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.i.f = r1
            int r0 = r0 % 2
            r1 = 0
            java.lang.String r2 = ""
            if (r0 != 0) goto L19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.Object r3 = r3.a
            r0 = 4
            int r0 = r0 / r1
            if (r3 != r4) goto L2a
            goto L20
        L19:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.Object r3 = r3.a
            if (r3 != r4) goto L2a
        L20:
            int r3 = com.assaabloy.mobilekeys.api.internal.i.i
            int r3 = r3 + 79
            int r3 = r3 % 128
            com.assaabloy.mobilekeys.api.internal.i.f = r3
            r3 = 1
            return r3
        L2a:
            int r3 = com.assaabloy.mobilekeys.api.internal.i.f
            int r3 = r3 + 9
            int r3 = r3 % 128
            com.assaabloy.mobilekeys.api.internal.i.i = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.i.b(java.lang.Object):boolean");
    }
}
