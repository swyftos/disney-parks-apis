package com.assaabloy.seos.c;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static int b;
    private static char c;
    private static char d;
    private static char e;
    private static int i;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(int r6, short r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.seos.c.b.$$c
            int r8 = r8 * 3
            int r1 = 1 - r8
            int r6 = r6 * 4
            int r6 = 114 - r6
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L19
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2f
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2f:
            int r6 = r6 + r7
            int r7 = r0 + 1
            r0 = r3
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.$$g(int, short, short):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        b = 0;
        i = 1;
        e = (char) 44354;
        c = (char) 41360;
        a = (char) 20641;
        d = (char) 21874;
    }

    public static boolean b(byte[] bArr, byte[] bArr2, SymmetricKey symmetricKey) {
        int i2 = b + 67;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return com.assaabloy.seos.c.j.j.b(bArr2, symmetricKey.cmac(bArr));
        }
        boolean zB = com.assaabloy.seos.c.j.j.b(bArr2, symmetricKey.cmac(bArr));
        int i3 = 5 / 0;
        return zB;
    }

    public static byte[] d(SymmetricKey symmetricKey, byte[] bArr) {
        com.assaabloy.seos.c.a.e.c cVar;
        byte b2 = $$d[5];
        byte b3 = (byte) (b2 - 1);
        byte b4 = (byte) (-b2);
        Object[] objArr = new Object[1];
        f(b3, b4, (byte) (b4 + 1), objArr);
        if (Class.forName((String) objArr[0]).isInstance(symmetricKey)) {
            int i2 = i + 37;
            b = i2 % 128;
            if (i2 % 2 == 0) {
                return ((SymmetricKeyBc) symmetricKey).unprotectRaw(bArr);
            }
            ((SymmetricKeyBc) symmetricKey).unprotectRaw(bArr);
            throw null;
        }
        if (symmetricKey instanceof com.assaabloy.seos.c.a.e.c) {
            int i3 = b + 7;
            i = i3 % 128;
            if (i3 % 2 == 0) {
                cVar = (com.assaabloy.seos.c.a.e.c) symmetricKey;
                int i4 = 81 / 0;
            } else {
                cVar = (com.assaabloy.seos.c.a.e.c) symmetricKey;
            }
        } else {
            com.assaabloy.seos.c.a.e.c cVar2 = new com.assaabloy.seos.c.a.e.c(symmetricKey.algorithm(), symmetricKey.getBytes());
            i = (b + 19) % 128;
            cVar = cVar2;
        }
        return cVar.b(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(short r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 + 4
            int r5 = r5 * 3
            int r5 = 99 - r5
            int r7 = r7 * 3
            int r0 = r7 + 47
            byte[] r1 = com.assaabloy.seos.c.b.$$d
            byte[] r0 = new byte[r0]
            int r7 = r7 + 46
            r2 = 0
            if (r1 != 0) goto L16
            r4 = r7
            r3 = r2
            goto L2a
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2a:
            int r5 = r5 + r4
            int r5 = r5 + (-3)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.f(short, short, byte, java.lang.Object[]):void");
    }

    private static void g(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        if (str != null) {
            $11 = ($10 + 81) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr2 = new char[cArr.length];
        int i4 = 0;
        kVar.c = 0;
        int i5 = 2;
        char[] cArr3 = new char[2];
        $10 = ($11 + 55) % 128;
        while (true) {
            int i10 = kVar.c;
            if (i10 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            cArr3[i4] = cArr[i10];
            char c2 = 1;
            cArr3[1] = cArr[i10 + 1];
            int i11 = 58224;
            int i12 = i4;
            while (i12 < 16) {
                char c3 = cArr3[c2];
                char c4 = cArr3[i4];
                char c5 = c2;
                int i13 = i12;
                int i14 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                int i15 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(d);
                    objArr2[i5] = Integer.valueOf(i15);
                    objArr2[c5] = Integer.valueOf(i14);
                    objArr2[i4] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        i3 = 36921;
                        byte b2 = (byte) i4;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(i4) + 2001, 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4, i4), (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 36921), -1173732311, false, $$g(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    } else {
                        i3 = 36921;
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i4];
                    int i16 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) e) ^ (-6802317001536085062L))));
                    int i17 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c);
                    objArr3[i5] = Integer.valueOf(i17);
                    objArr3[c5] = Integer.valueOf(i16);
                    objArr3[i4] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i18 = i4;
                        int iIndexOf = 2001 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i18, i18);
                        int i19 = 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        char cMakeMeasureSpec = (char) (View.MeasureSpec.makeMeasureSpec(i18, i18) + i3);
                        byte b4 = (byte) i18;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i19, cMakeMeasureSpec, -1173732311, false, $$g(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i12 = i13 + 1;
                    c2 = c5;
                    i5 = i5;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i20 = i5;
            char c11 = c2;
            int i21 = kVar.c;
            cArr2[i21] = cArr3[0];
            cArr2[i21 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i20];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(872 - ImageFormat.getBitsPerPixel(0), 16 - KeyEvent.normalizeMetaState(0), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i5 = i20;
            i4 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void h(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 4
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.seos.c.b.$$a
            int r7 = r7 * 4
            int r7 = r7 + 4
            int r8 = 100 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L18
            r8 = r7
            r3 = r1
            r4 = r2
            r1 = r6
            goto L30
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L30:
            int r7 = -r7
            int r8 = r8 + 1
            int r7 = r7 + r1
            r1 = r8
            r8 = r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.h(short, int, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{83, -75, 117, 11};
        $$b = 18;
    }

    static void init$1() {
        $$d = new byte[]{31, 35, 35, -21, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 54, 5, 3, 5, 17, 3, -66, 56, 18, 10, -6, 7, -2, -62, 40, 41, -9, 3, -5, 18, 1, -6, -3, -21, 29, 23, -52, 36};
        $$e = 67;
    }

    static void init$2() {
        $$c = new byte[]{123, 37, 23, 109};
        $$f = 232;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x02fe A[Catch: Exception -> 0x0416, TRY_LEAVE, TryCatch #1 {Exception -> 0x0416, blocks: (B:44:0x02f8, B:46:0x02fe, B:55:0x0372, B:64:0x0419, B:66:0x041f, B:67:0x0420, B:68:0x0421, B:75:0x0485, B:76:0x04a0, B:78:0x04a6, B:79:0x04a7, B:69:0x0439, B:71:0x0446, B:74:0x047e, B:47:0x0316, B:49:0x0323, B:53:0x0362), top: B:102:0x02f8, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0323 A[Catch: all -> 0x035d, TryCatch #4 {all -> 0x035d, blocks: (B:47:0x0316, B:49:0x0323, B:53:0x0362), top: B:107:0x0316, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0360  */
    /* JADX WARN: Code duplicated, block: B:58:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x040b  */
    /* JADX WARN: Code duplicated, block: B:62:0x040e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0421 A[Catch: Exception -> 0x0416, TRY_LEAVE, TryCatch #1 {Exception -> 0x0416, blocks: (B:44:0x02f8, B:46:0x02fe, B:55:0x0372, B:64:0x0419, B:66:0x041f, B:67:0x0420, B:68:0x0421, B:75:0x0485, B:76:0x04a0, B:78:0x04a6, B:79:0x04a7, B:69:0x0439, B:71:0x0446, B:74:0x047e, B:47:0x0316, B:49:0x0323, B:53:0x0362), top: B:102:0x02f8, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0446 A[Catch: all -> 0x047c, TryCatch #2 {all -> 0x047c, blocks: (B:69:0x0439, B:71:0x0446, B:74:0x047e), top: B:103:0x0439, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:83:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0500  */
    public static Object[] d(Context context, int i2, int i3, int i4) throws Throwable {
        Object[] objArr;
        int i5;
        boolean zEquals;
        Object objE;
        Object objE2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = i;
        int i16 = i15 + 93;
        int i17 = i16 % 128;
        b = i17;
        if (i16 % 2 != 0) {
            throw null;
        }
        if (context == null) {
            i = (i17 + 17) % 128;
            Object[] objArr2 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
            int i18 = (int) Runtime.getRuntime().totalMemory();
            int i19 = ~((-698806718) | i18);
            int i20 = ~i18;
            int i21 = i4 + 726915668 + ((i19 | (~(28906727 | i20))) * (-1808)) + (((~((-27267238) | i18)) | (~(i20 | 700446207))) * 904) + (((~(i18 | (-28906728))) | 671539480 | (~(698806717 | i20))) * 904);
            int i22 = i21 ^ (i21 << 13);
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr2[3])[0] = i23 ^ (i23 << 5);
            return objArr2;
        }
        b = (i15 + 117) % 128;
        try {
            Object[] objArr3 = new Object[1];
            g("\ud87f咝ꖖ㟴ꆥ\ud9fe園坎Ǝቇ\uda25䤆㞁겅沭킄\ue053풟\uda25䤆\u0badᦌ>翽", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 23, objArr3);
            Class<?> cls = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            g("녞᫇꙳\ueb8cᧄ癡\uf058깈暧㺊뼮㓉멌\ue3daᴛ\ued49元\u20fa", (ViewConfiguration.getPressedStateDuration() >> 16) + 18, objArr4);
            Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
            long j = 0;
            Object[] objArr5 = new Object[1];
            g("\ud87f咝ꖖ㟴ꆥ\ud9fe園坎Ǝቇ\uda25䤆㞁겅沭킄왅秀㚡唢ᧄ癡\uf058깈暧㺊뼮㓉멌\ue3daᴛ\ued49元\u20fa", 35 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr5);
            Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            g("㱎촹\uf33e㇖ⲁ䒄", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 5, objArr6);
            if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                int i24 = (int) Runtime.getRuntime().totalMemory();
                int i25 = i4 + (((~((-799034900) | i24)) | 67126786) * (-566)) + 66768656 + ((~(i24 | (-731908114))) * 566) + 16;
                int i26 = (i25 << 13) ^ i25;
                int i27 = i26 ^ (i26 >>> 17);
                ((int[]) objArr[3])[0] = i27 ^ (i27 << 5);
            } else {
                objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                int i28 = ~i2;
                int i29 = i4 + 1970389735 + (((~((-658640236) | i28)) | (~(i2 | 69073209))) * 333) + (((~(i28 | 69073209)) | (~((-658640236) | i2))) * 333);
                int i30 = (i29 << 13) ^ i29;
                int i31 = i30 ^ (i30 >>> 17);
            }
            if (((int[]) objArr[1])[0] != i2) {
                return objArr;
            }
            try {
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1423865670);
                if (objE3 == null) {
                    int i32 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1795;
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 20;
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr7 = new Object[1];
                    h(b2, b3, (byte) (b3 + 1), objArr7);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i32, iIndexOf, cLastIndexOf, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE3).invoke(null, null);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1759989526);
                if (objE4 == null) {
                    int i33 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1797;
                    int scrollBarSize = 20 - (ViewConfiguration.getScrollBarSize() >> 8);
                    char trimmedLength = (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    Object[] objArr8 = new Object[1];
                    h(b4, b5, (byte) (b5 + 2), objArr8);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i33, scrollBarSize, trimmedLength, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE4).get(null))) {
                    b = (i + 99) % 128;
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                    if (objE5 == null) {
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1797;
                        int iArgb = 20 - Color.argb(0, 0, 0, 0);
                        char c2 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1);
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        Object[] objArr9 = new Object[1];
                        h(b10, b11, b11, objArr9);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, iArgb, c2, 827385589, false, (String) objArr9[0], null);
                    }
                    if (set.contains(((Field) objE5).get(null))) {
                    }
                    if ((i3 & 32) == 0) {
                        b = (i + 87) % 128;
                        try {
                            if (Build.VERSION.SDK_INT > 33) {
                                Object[] objArr10 = new Object[1];
                                g("浕惌ꚸ觩崔媿ᵓ뷓蠰\uf7faỽ᯳䂘ચ霟\ue743詈芍\u139a햓큐⽰\ue295\uf0e0稉䍱\ueb81秇", 28 - (Process.myPid() >> 22), objArr10);
                                try {
                                    Object[] objArr11 = {((String) objArr10[0]).intern()};
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                    if (objE2 == null) {
                                        int i34 = 2100 - (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1));
                                        int iGreen = 19 - Color.green(0);
                                        char fadingEdgeLength = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 60986);
                                        byte b12 = (byte) 0;
                                        byte b13 = b12;
                                        Object[] objArr12 = new Object[1];
                                        h(b12, b13, (byte) (b13 + 1), objArr12);
                                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i34, iGreen, fadingEdgeLength, -2008793813, false, (String) objArr12[0], new Class[]{String.class});
                                    }
                                    long jLongValue = ((Long) ((Method) objE2).invoke(null, objArr11)).longValue();
                                    long j2 = -26554991;
                                    long j3 = 628;
                                    long j4 = (j3 * j2) + (j3 * jLongValue);
                                    long j5 = -627;
                                    long jNextInt = new Random().nextInt(1341841830);
                                    long j10 = -1;
                                    long j11 = j4 + ((jLongValue | jNextInt | (j2 ^ j10)) * j5) + (j5 * (j2 | (((jLongValue ^ j10) | jNextInt) ^ j10))) + (((long) 627) * (((j2 | jNextInt) ^ j10) | (((jNextInt ^ j10) | jLongValue) ^ j10))) + ((long) 935089439);
                                    int id = (int) Thread.currentThread().getId();
                                    i10 = ((int) (j11 >> 32)) & ((-1116331642) + (((~(1982659574 | id)) | 875081310) * (-964)) + (((~((~id) | 1982659574)) | 1032) * (-964)));
                                    i11 = (int) j11;
                                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                    i12 = (-1953674467) + ((~(1010108696 | iUptimeMillis)) * 216);
                                    i13 = ~iUptimeMillis;
                                    if ((i10 | (i11 & (i12 + (((-1107337254) | i13) * (-216)) + (((~(i13 | 1010108696)) | 1847632189) * 216)))) == 1) {
                                        i14 = i + 43;
                                        b = i14 % 128;
                                        if (i14 % 2 != 0) {
                                            zEquals = true;
                                        }
                                    } else {
                                        i = (b + 103) % 128;
                                    }
                                    zEquals = false;
                                } catch (Throwable th2) {
                                    Throwable cause = th2.getCause();
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th2;
                                }
                            } else {
                                Object[] objArr13 = new Object[1];
                                g("㙠籧౹ｵ詈芍\u139a햓큐⽰\ue295\uf0e0덣\uecad", 13 - (KeyEvent.getMaxKeyCode() >> 16), objArr13);
                                try {
                                    Object[] objArr14 = {((String) objArr13[0]).intern()};
                                    objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                    if (objE == null) {
                                        int i35 = 977 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19;
                                        char cGreen = (char) (8784 - Color.green(0));
                                        byte b14 = (byte) 0;
                                        byte b15 = b14;
                                        Object[] objArr15 = new Object[1];
                                        h(b14, b15, (byte) (b15 + 2), objArr15);
                                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i35, keyRepeatDelay, cGreen, 396302935, false, (String) objArr15[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE).invoke(null, objArr14);
                                    Object[] objArr16 = new Object[1];
                                    g("뜘뒼", (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)), objArr16);
                                    zEquals = objInvoke2.equals(((String) objArr16[0]).intern());
                                } catch (Throwable th3) {
                                    Throwable cause2 = th3.getCause();
                                    if (cause2 != null) {
                                        throw cause2;
                                    }
                                    throw th3;
                                }
                            }
                        } catch (Exception unused) {
                        }
                        if (zEquals) {
                            b = (i + 105) % 128;
                            Object[] objArr17 = {new int[]{i2}, new int[]{i2 ^ 10}, null, new int[1]};
                            int i36 = ~(Process.myPid() | 344786879);
                            int i37 = i4 + 827315280 + (((-382926566) | i36) * (-220)) + ((i36 | (-383778816)) * 220) + 87893180;
                            int i38 = i37 ^ (i37 << 13);
                            int i39 = i38 ^ (i38 >>> 17);
                            ((int[]) objArr17[3])[0] = i39 ^ (i39 << 5);
                            return objArr17;
                        }
                        i5 = 4;
                    } else {
                        i5 = 4;
                    }
                    Object[] objArr18 = new Object[i5];
                    objArr18[0] = new int[]{i2};
                    objArr18[1] = new int[]{i2};
                    objArr18[r7] = new int[1];
                    objArr18[r5] = null;
                    int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                    int i40 = i4 + (((~(223123421 | startElapsedRealtime)) | (-903874912)) * 398) + 389069320 + (((~((~startElapsedRealtime) | 223123421)) | (-903874912)) * 398);
                    int i41 = i40 ^ (i40 << 13);
                    int i42 = i41 ^ (i41 >>> 17);
                    ((int[]) objArr18[r7])[0] = i42 ^ (i42 << 5);
                    return objArr18;
                }
                j = 0;
                if (Build.VERSION.SDK_INT == 30) {
                    Object[] objArr19 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                    int id2 = (int) Thread.currentThread().getId();
                    int i43 = i4 + 1737509456 + (((-6152211) | id2) * (-627)) + (((~(16640626 | id2)) | 744354071) * (-627)) + (((~(id2 | 744354071)) | (~((~id2) | (-16640627)))) * 627);
                    int i44 = i43 ^ (i43 << 13);
                    int i45 = i44 ^ (i44 >>> 17);
                    ((int[]) objArr19[r7])[0] = i45 ^ (i45 << 5);
                    return objArr19;
                }
                if ((i3 & 32) == 0) {
                    b = (i + 87) % 128;
                    if (Build.VERSION.SDK_INT > 33) {
                        Object[] objArr110 = new Object[1];
                        g("浕惌ꚸ觩崔媿ᵓ뷓蠰\uf7faỽ᯳䂘ચ霟\ue743詈芍\u139a햓큐⽰\ue295\uf0e0稉䍱\ueb81秇", 28 - (Process.myPid() >> 22), objArr110);
                        Object[] objArr111 = {((String) objArr110[0]).intern()};
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                        if (objE2 == null) {
                            int i310 = 2100 - (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1));
                            int iGreen2 = 19 - Color.green(0);
                            char fadingEdgeLength2 = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 60986);
                            byte b16 = (byte) 0;
                            byte b17 = b16;
                            Object[] objArr112 = new Object[1];
                            h(b16, b17, (byte) (b17 + 1), objArr112);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i310, iGreen2, fadingEdgeLength2, -2008793813, false, (String) objArr112[0], new Class[]{String.class});
                        }
                        long jLongValue2 = ((Long) ((Method) objE2).invoke(null, objArr111)).longValue();
                        long j12 = -26554991;
                        long j13 = 628;
                        long j14 = (j13 * j12) + (j13 * jLongValue2);
                        long j15 = -627;
                        long jNextInt2 = new Random().nextInt(1341841830);
                        long j16 = -1;
                        long j17 = j14 + ((jLongValue2 | jNextInt2 | (j12 ^ j16)) * j15) + (j15 * (j12 | (((jLongValue2 ^ j16) | jNextInt2) ^ j16))) + (((long) 627) * (((j12 | jNextInt2) ^ j16) | (((jNextInt2 ^ j16) | jLongValue2) ^ j16))) + ((long) 935089439);
                        int id3 = (int) Thread.currentThread().getId();
                        i10 = ((int) (j17 >> 32)) & ((-1116331642) + (((~(1982659574 | id3)) | 875081310) * (-964)) + (((~((~id3) | 1982659574)) | 1032) * (-964)));
                        i11 = (int) j17;
                        int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
                        i12 = (-1953674467) + ((~(1010108696 | iUptimeMillis2)) * 216);
                        i13 = ~iUptimeMillis2;
                        if ((i10 | (i11 & (i12 + (((-1107337254) | i13) * (-216)) + (((~(i13 | 1010108696)) | 1847632189) * 216)))) == 1) {
                            i14 = i + 43;
                            b = i14 % 128;
                            if (i14 % 2 != 0) {
                                zEquals = true;
                            }
                        } else {
                            i = (b + 103) % 128;
                        }
                        zEquals = false;
                    } else {
                        Object[] objArr113 = new Object[1];
                        g("㙠籧౹ｵ詈芍\u139a햓큐⽰\ue295\uf0e0덣\uecad", 13 - (KeyEvent.getMaxKeyCode() >> 16), objArr113);
                        Object[] objArr114 = {((String) objArr113[0]).intern()};
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                        if (objE == null) {
                            int i311 = 977 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                            int keyRepeatDelay2 = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19;
                            char cGreen2 = (char) (8784 - Color.green(0));
                            byte b18 = (byte) 0;
                            byte b19 = b18;
                            Object[] objArr115 = new Object[1];
                            h(b18, b19, (byte) (b19 + 2), objArr115);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(i311, keyRepeatDelay2, cGreen2, 396302935, false, (String) objArr115[0], new Class[]{String.class});
                        }
                        Object objInvoke3 = ((Method) objE).invoke(null, objArr114);
                        Object[] objArr116 = new Object[1];
                        g("뜘뒼", (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)), objArr116);
                        zEquals = objInvoke3.equals(((String) objArr116[0]).intern());
                    }
                    if (zEquals) {
                        b = (i + 105) % 128;
                        Object[] objArr117 = {new int[]{i2}, new int[]{i2 ^ 10}, null, new int[1]};
                        int i312 = ~(Process.myPid() | 344786879);
                        int i313 = i4 + 827315280 + (((-382926566) | i312) * (-220)) + ((i312 | (-383778816)) * 220) + 87893180;
                        int i314 = i313 ^ (i313 << 13);
                        int i315 = i314 ^ (i314 >>> 17);
                        ((int[]) objArr117[3])[0] = i315 ^ (i315 << 5);
                        return objArr117;
                    }
                    i5 = 4;
                } else {
                    i5 = 4;
                }
                Object[] objArr118 = new Object[i5];
                objArr118[0] = new int[]{i2};
                objArr118[1] = new int[]{i2};
                objArr118[r7] = new int[1];
                objArr118[r5] = null;
                int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                int i46 = i4 + (((~(223123421 | startElapsedRealtime2)) | (-903874912)) * 398) + 389069320 + (((~((~startElapsedRealtime2) | 223123421)) | (-903874912)) * 398);
                int i47 = i46 ^ (i46 << 13);
                int i48 = i47 ^ (i47 >>> 17);
                ((int[]) objArr118[r7])[0] = i48 ^ (i48 << 5);
                return objArr118;
            } catch (Throwable th4) {
                Throwable cause3 = th4.getCause();
                if (cause3 != null) {
                    throw cause3;
                }
                throw th4;
            }
        } catch (Throwable th5) {
            Throwable cause4 = th5.getCause();
            if (cause4 != null) {
                throw cause4;
            }
            throw th5;
        }
    }
}
