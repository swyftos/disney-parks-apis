package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.TuplesKt;

/* JADX INFO: loaded from: classes13.dex */
public final class x extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long b;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, int r6, byte r7) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.x.$$a
            int r7 = r7 * 2
            int r7 = 1 - r7
            int r5 = r5 + 107
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r5
            r5 = r7
            r3 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            r4 = r0[r6]
        L25:
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.x.$$c(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = -7404384666596777600L;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public x(int i) throws Throwable {
        z.b bVar = z.b.q;
        Object[] objArr = new Object[1];
        f("瓉畴穚\uf502璌づ\uf0c7┍慌\u2e7f\udad4\u135b彷ѐ첌ओ㕈\uf275뛉\ue707⍐\ue874飚\udd4fᤍ왲苃쭂", Color.green(0) + 1, objArr);
        super(bVar, TuplesKt.to(((String) objArr[0]).intern(), Integer.valueOf(i)));
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        int i2 = $10 + 29;
        $11 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(b ^ (-8505602535158831873L), charArray, i);
        int i3 = 4;
        qVar.b = 4;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, i3, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 119) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(b)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int i10 = 1982 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    int i11 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 18;
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b2 = (byte) 1;
                    byte b3 = (byte) (b2 - 1);
                    String str$$c = $$c(b2, b3, b3);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, i11, cLastIndexOf, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 2080, 20 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (56879 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i3 = i3;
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
        $$a = new byte[]{41, 93, 5, -111};
        $$b = 32;
    }
}
