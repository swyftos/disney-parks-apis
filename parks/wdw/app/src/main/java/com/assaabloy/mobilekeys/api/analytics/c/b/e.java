package com.assaabloy.mobilekeys.api.analytics.c.b;

import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.lang.reflect.Method;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char c;
    private static int f;
    private static int g;
    private static char h;
    private static char i;

    @NotNull
    private final com.assaabloy.mobilekeys.api.analytics.c.a.e b;

    @NotNull
    private final JSONObject d;

    @NotNull
    private final String[] e;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 114
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r6 = r6 * 2
            int r6 = 3 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.b.e.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L18
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r6
            goto L2f
        L18:
            r3 = r2
        L19:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L28:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L2f:
            int r6 = -r6
            int r6 = r6 + r1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.b.e.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        g = 1;
        c = (char) 22127;
        a = (char) 65052;
        i = (char) 60196;
        h = (char) 12116;
    }

    public e(@NotNull String[] strArr, @NotNull JSONObject jSONObject, @NotNull com.assaabloy.mobilekeys.api.analytics.c.a.e eVar) {
        Intrinsics.checkNotNullParameter(strArr, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(jSONObject, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = strArr;
        this.d = jSONObject;
        this.b = eVar;
    }

    private final int e() throws Throwable {
        JSONObject jSONObject;
        String str;
        int i2 = f + 91;
        g = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                jSONObject = this.d;
                Object[] objArr = new Object[1];
                j("픎ꋍٯṢ糯靉䟝甊韋\u1ad3毎즉⟱膢ꟴ耍\udc29哋", 39 / TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '%'), objArr);
                str = (String) objArr[0];
            } else {
                jSONObject = this.d;
                Object[] objArr2 = new Object[1];
                j("픎ꋍٯṢ糯靉䟝甊韋\u1ad3毎즉⟱膢ꟴ耍\udc29哋", 16 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr2);
                str = (String) objArr2[0];
            }
            int i3 = jSONObject.getInt(str.intern());
            g = (f + 63) % 128;
            return i3;
        } catch (JSONException unused) {
            return -1;
        }
    }

    static void init$0() {
        $$a = new byte[]{53, 95, -118, -67};
        $$b = 34;
    }

    private static void j(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 95) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $11 = ($10 + 111) % 128;
            cArr3[i3] = cArr[i5];
            char c2 = 1;
            cArr3[1] = cArr[i5 + 1];
            int i10 = 58224;
            int i11 = i3;
            while (i11 < 16) {
                char c3 = cArr3[c2];
                char c4 = cArr3[i3];
                char c5 = c2;
                int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) i) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                int i14 = i4;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(h);
                    objArr2[i14] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i3] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2001;
                        int edgeSlop = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                        char mode = (char) (36921 - View.MeasureSpec.getMode(i3));
                        byte b = (byte) i3;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, edgeSlop, mode, -1173732311, false, $$c(b, b2, b2), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i3];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(a);
                    objArr3[i14] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i3] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int maximumDrawingCacheSize = 2001 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int edgeSlop2 = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int i17 = i3;
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i17) + 36922);
                        byte b3 = (byte) i17;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, edgeSlop2, cLastIndexOf, -1173732311, false, $$c(b3, b4, b4), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    $10 = ($11 + 73) % 128;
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
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - KeyEvent.getDeadChar(0, 0), (Process.myTid() >> 22) + 16, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 52122), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = i18;
            i3 = 0;
        }
    }

    @NotNull
    public final String[] a() throws Throwable {
        g = (f + 49) % 128;
        if (e() == 0) {
            g = (f + 67) % 128;
            return this.e;
        }
        if (e() == -1 || e() == this.b.e()) {
            return new String[0];
        }
        Object[] objArrPlus = new String[0];
        Object[] objArrPlus2 = new Integer[0];
        try {
            JSONObject jSONObject = this.d;
            Object[] objArr = new Object[1];
            j("䟝甊韋\u1ad3毎즉뮯\ue85b", View.resolveSize(0, 0) + 7, objArr);
            JSONArray jSONArray = jSONObject.getJSONArray(((String) objArr[0]).intern());
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = new JSONObject(jSONArray.get(i2).toString());
                Object[] objArr2 = new Object[1];
                j("\ud9d7璦౾શ姵躥涗瑨", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 8, objArr2);
                objArrPlus2 = ArraysKt.plus(objArrPlus2, Integer.valueOf(jSONObject2.getInt(((String) objArr2[0]).intern())));
            }
            int length2 = this.e.length;
            for (int i3 = 0; i3 < length2; i3++) {
                f = (g + 61) % 128;
                if (!ArraysKt.contains(objArrPlus2, Integer.valueOf(i3))) {
                    g = (f + 89) % 128;
                    objArrPlus = ArraysKt.plus(objArrPlus, this.e[i3]);
                }
            }
        } catch (JSONException unused) {
        }
        return (String[]) objArrPlus;
    }
}
