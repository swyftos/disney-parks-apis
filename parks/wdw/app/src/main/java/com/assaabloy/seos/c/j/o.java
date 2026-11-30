package com.assaabloy.seos.c.j;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.DataObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes13.dex */
public final class o {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char[] b;
    private static int c;
    private static int d;
    private static char e;
    private static int i;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, short r8) {
        /*
            int r6 = 70 - r6
            byte[] r0 = com.assaabloy.seos.c.j.o.$$a
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r8 = r8 * 3
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L18
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r6 = r6 + r7
            int r7 = r0 + 1
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.o.$$c(int, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        i = 1;
        d = 0;
        a = 1;
        e();
        ViewConfiguration.getDoubleTapTimeout();
        ViewConfiguration.getMinimumFlingVelocity();
        int i2 = i + 123;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static WritableSeosObject b(com.assaabloy.seos.c.d.a aVar, byte[] bArr) throws Throwable {
        d = (a + 109) % 128;
        r<WritableSeosObject> dataForTag = aVar.getDataForTag(c(bArr));
        if (dataForTag.b()) {
            return dataForTag.c();
        }
        int i2 = a + 85;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = new Object[1];
            f((byte) (61 / (ViewConfiguration.getTouchSlop() + 92)), 77 / ExpandableListView.getPackedPositionType(0L), "\u0010\f\u0000#\u0014\u0015 \u001e \u0013!\u0007\u0019\"\u0007\u0014\u0016\u0010\r \u001d\u001a\u0015\u0007\r\u001c\u0017\u001f\u000f\u001c\n\t", objArr);
            throw x.a(((String) objArr[0]).intern());
        }
        Object[] objArr2 = new Object[1];
        f((byte) (90 - (ViewConfiguration.getTouchSlop() >> 8)), ExpandableListView.getPackedPositionType(0L) + 32, "\u0010\f\u0000#\u0014\u0015 \u001e \u0013!\u0007\u0019\"\u0007\u0014\u0016\u0010\r \u001d\u001a\u0015\u0007\r\u001c\u0017\u001f\u000f\u001c\n\t", objArr2);
        throw x.a(((String) objArr2[0]).intern());
    }

    public static r<byte[]> c(com.assaabloy.seos.c.g gVar, final com.assaabloy.seos.c.d.a aVar, SeosTag seosTag, com.assaabloy.seos.c.b.l.a aVar2) {
        r<WritableSeosObject> dataForTag = aVar.getDataForTag(seosTag);
        if (!dataForTag.b()) {
            return r.e();
        }
        com.assaabloy.seos.c.d.c cVar = (com.assaabloy.seos.c.d.c) dataForTag.c();
        if (aVar2.d.size() < 2) {
            int i2 = d + 77;
            a = i2 % 128;
            if (i2 % 2 == 0) {
                Object[] objArr = new Object[1];
                f((byte) ((SystemClock.elapsedRealtimeNanos() > 1L ? 1 : (SystemClock.elapsedRealtimeNanos() == 1L ? 0 : -1)) * 53), 66 % (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "\u0017\u000b\u001f\u0012\u0013 \u0003!\u0002\u0015#\u0013\u0016\u0001\u0007\u0015\u0002\n\t\u0002\u001b\u0001\u000f\n\u0000\u0016\u0019\u001f\u0000\u0010", objArr);
                throw x.a(((String) objArr[0]).intern());
            }
            Object[] objArr2 = new Object[1];
            f((byte) (103 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 31 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "\u0017\u000b\u001f\u0012\u0013 \u0003!\u0002\u0015#\u0013\u0016\u0001\u0007\u0015\u0002\n\t\u0002\u001b\u0001\u000f\n\u0000\u0016\u0019\u001f\u0000\u0010", objArr2);
            throw x.a(((String) objArr2[0]).intern());
        }
        int i3 = aVar2.d.get(1).d;
        if (i3 == 129) {
            return r.e();
        }
        if (i3 != 143) {
            return r.a((byte[]) com.assaabloy.seos.c.b.l.a(-546456763, Process.myTid(), new Object[]{(byte[]) com.assaabloy.seos.c.d.c.e(-270663990, Process.myPid(), new Object[]{cVar}, new Random().nextInt(), 270663992, (int) Process.getStartUptimeMillis(), (int) Process.getStartUptimeMillis()), p.e(aVar2.d), Integer.valueOf(aVar2.c)}, Process.myPid(), 546456763, (int) Runtime.getRuntime().totalMemory(), Process.myTid()));
        }
        byte[] bArrC = j.c((byte[]) d(1972771079, Process.myTid(), (int) Runtime.getRuntime().maxMemory(), new Random().nextInt(), new Object[]{aVar, cVar.d}, (int) Runtime.getRuntime().freeMemory(), -1972771079));
        SymmetricKey symmetricKeyD = d(aVar, cVar.c, gVar.e(), gVar.b().c());
        r<R> rVarC = cVar.b.c(new n() { // from class: com.assaabloy.seos.c.j.v
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return o.d(aVar, (com.assaabloy.seos.c.d.c.d) obj);
            }
        });
        int iE = !rVarC.b() ? 0 : j.e((byte[]) rVarC.c());
        if (iE != 0 && (iE < 6 || iE > 9)) {
            Object[] objArr3 = new Object[1];
            f((byte) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 100), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 22, "\u0003\u0007\n\u0000\u0015\u0000\u0007\u0014\"\u0011\u0017\u001a\u0001\u001c\u0015\u0001\u0007\u0015\u0010\f\u0000#", objArr3);
            throw x.a(((String) objArr3[0]).intern());
        }
        byte[] bArr = (byte[]) d(1324682506, (int) SystemClock.uptimeMillis(), (int) SystemClock.uptimeMillis(), Thread.activeCount(), new Object[]{Integer.valueOf(iE), c(symmetricKeyD, bArrC)}, (int) Thread.currentThread().getId(), -1324682505);
        WritableSeosObject dataObject = new DataObject(new SeosTag(cVar.d.c()), bArrC);
        if (!cVar.d.e()) {
            com.assaabloy.seos.c.d.c cVar2 = new com.assaabloy.seos.c.d.c(new com.assaabloy.seos.c.d.c.d(dataObject), cVar.c, cVar.b, cVar.e);
            d = (a + 111) % 128;
            dataObject = cVar2;
        }
        c(gVar, aVar, dataObject);
        return r.a(bArr);
    }

    public static /* synthetic */ Object d(int i2, int i3, int i4, int i5, Object[] objArr, int i10, int i11) {
        int i12 = ~(i2 | i11 | i3);
        int i13 = ~i2;
        int i14 = ~i11;
        int i15 = ~(i13 | i14);
        int i16 = ~i3;
        int i17 = (~(i13 | i16)) | i15 | (~(i14 | i16));
        int i18 = i16 | i15;
        int i19 = i2 + i11 + i5 + (105149790 * i10) + ((-719480883) * i4);
        int i20 = i19 * i19;
        int i21 = (i2 * (-424837635)) + 281018368 + ((-424837635) * i11) + (1798143484 * i12) + (i17 * (-1798143484)) + ((-1798143484) * i18) + (2071986176 * i5) + ((-654311424) * i10) + (1702887424 * i4) + ((-155189248) * i20);
        int i22 = (i2 * 910058005) + 1460508013 + (i11 * 910058005) + (i12 * (-484)) + (i17 * 484) + (i18 * 484) + (i5 * 910058489) + (i10 * (-759332242)) + (i4 * (-1121784475)) + (i20 * 1086324736);
        return i21 + ((i22 * i22) * (-1925185536)) != 1 ? a(objArr) : d(objArr);
    }

    public static SymmetricKey e(byte[] bArr, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.i iVar) {
        a = (d + 29) % 128;
        SymmetricKey symmetricKeyC = iVar.b(bArr).c(aVar.c(bArr));
        int i2 = d + 9;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            return symmetricKeyC;
        }
        throw null;
    }

    private static void f(byte b2, int i2, String str, Object[] objArr) throws Throwable {
        int i3;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr = b;
        Class cls = Integer.TYPE;
        int i4 = -725354824;
        int i5 = 8;
        int i10 = 0;
        if (cArr != null) {
            $10 = ($11 + 119) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        byte b3 = (byte) i10;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2118 - (ViewConfiguration.getWindowTouchSlop() >> i5), 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (AndroidCharacter.getMirror('0') + 15290), 1923600289, false, $$c(b3, b4, b4), new Class[]{cls});
                    }
                    cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    i4 = i4;
                    i5 = i5;
                    i10 = 0;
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
        int i12 = i4;
        int i13 = i5;
        Object[] objArr3 = {Integer.valueOf(e)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2118, 20 - Gravity.getAbsoluteGravity(0, 0), (char) (Gravity.getAbsoluteGravity(0, 0) + 15338), 1923600289, false, $$c(b5, b10, b10), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr3[i3] = (char) (charArray[i3] - b2);
            $10 = ($11 + 115) % 128;
        } else {
            i3 = i2;
        }
        int i14 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i15 = fVar.a;
                if (i15 >= i3) {
                    break;
                }
                char c2 = charArray[i15];
                fVar.c = c2;
                char c3 = charArray[i15 + 1];
                fVar.d = c3;
                if (c2 == c3) {
                    cArr3[i15] = (char) (c2 - b2);
                    cArr3[i15 + 1] = (char) (c3 - b2);
                    $10 = ($11 + 103) % 128;
                    i14 = i14;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[i13] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[i14] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 2386;
                        int iAlpha = 17 - Color.alpha(0);
                        char tapTimeout = (char) ((ViewConfiguration.getTapTimeout() >> 16) + 4679);
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, iAlpha, tapTimeout, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i16 = fVar.j;
                    if (iIntValue == i16) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[i13] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[2] = Integer.valueOf(cCharValue);
                        objArr5[i14] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int size = 1199 - View.MeasureSpec.getSize(0);
                            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 18;
                            char cGreen = (char) Color.green(0);
                            byte b11 = (byte) i14;
                            byte b12 = (byte) (b11 - 1);
                            String str$$c = $$c(b11, b12, b12);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(size, absoluteGravity, cGreen, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i17 = (fVar.e * cCharValue) + fVar.j;
                        int i18 = fVar.a;
                        cArr3[i18] = cArr[iIntValue2];
                        cArr3[i18 + 1] = cArr[i17];
                    } else {
                        i14 = i14;
                        int i19 = fVar.b;
                        int i20 = fVar.e;
                        if (i19 == i20) {
                            $11 = ($10 + 75) % 128;
                            int i21 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i21;
                            int i22 = ((i16 + cCharValue) - 1) % cCharValue;
                            fVar.j = i22;
                            int i23 = (i20 * cCharValue) + i22;
                            int i24 = fVar.a;
                            cArr3[i24] = cArr[(i19 * cCharValue) + i21];
                            cArr3[i24 + 1] = cArr[i23];
                        } else {
                            int i25 = (i19 * cCharValue) + i16;
                            int i26 = (i20 * cCharValue) + fVar.h;
                            int i27 = fVar.a;
                            cArr3[i27] = cArr[i25];
                            cArr3[i27 + 1] = cArr[i26];
                        }
                    }
                }
                fVar.a += 2;
                i14 = i14;
            }
        }
        for (int i28 = 0; i28 < i2; i28++) {
            cArr3[i28] = (char) (cArr3[i28] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{26, -22, -76, SeosApduFactory.INS_FS_OPS};
        $$b = 18;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        com.assaabloy.seos.c.d.a aVar = (com.assaabloy.seos.c.d.a) objArr[0];
        com.assaabloy.seos.c.d.c.d dVar = (com.assaabloy.seos.c.d.c.d) objArr[1];
        if (!dVar.e()) {
            byte[] bArrD = dVar.d();
            d = (a + 99) % 128;
            return bArrD;
        }
        int i2 = d + 55;
        a = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArrD2 = dVar.d();
        if (i3 != 0) {
            return b(aVar, bArrD2).seosData();
        }
        byte[] bArrSeosData = b(aVar, bArrD2).seosData();
        int i4 = 52 / 0;
        return bArrSeosData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] d(com.assaabloy.seos.c.d.a aVar, com.assaabloy.seos.c.d.c.d dVar) {
        d = (a + 31) % 128;
        int iMyTid = Process.myTid();
        int iNextInt = new Random().nextInt();
        byte[] bArr = (byte[]) d(1972771079, iMyTid, (int) Runtime.getRuntime().maxMemory(), iNextInt, new Object[]{aVar, dVar}, (int) Runtime.getRuntime().freeMemory(), -1972771079);
        int i2 = d + 97;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 45 / 0;
        }
        return bArr;
    }

    private static byte[] a(int i2, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i2), bArr};
        return (byte[]) d(1324682506, (int) SystemClock.uptimeMillis(), (int) SystemClock.uptimeMillis(), Thread.activeCount(), objArr, (int) Thread.currentThread().getId(), -1324682505);
    }

    public static r<byte[]> d(com.assaabloy.seos.c.g gVar, com.assaabloy.seos.c.d.a aVar, SeosTag seosTag, com.assaabloy.seos.c.b.l.a aVar2) {
        int i2 = d + 69;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            r<WritableSeosObject> dataForTag = aVar.getDataForTag(seosTag);
            if (!dataForTag.b()) {
                d = (a + 49) % 128;
                return r.e();
            }
            WritableSeosObject writableSeosObjectC = dataForTag.c();
            if (!(writableSeosObjectC instanceof com.assaabloy.seos.c.d.h)) {
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                int iMyPid = Process.myPid();
                r<byte[]> rVar = (r) com.assaabloy.seos.c.b.l.a(-489322849, new Random().nextInt(), new Object[]{aVar, seosTag, aVar2}, iMyPid, 489322851, iMaxMemory, startElapsedRealtime);
                int i3 = d + 55;
                a = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 93 / 0;
                }
                return rVar;
            }
            com.assaabloy.seos.c.d.h hVar = (com.assaabloy.seos.c.d.h) writableSeosObjectC;
            byte[] bArrC = j.c(hVar.b);
            byte[] bArrC2 = c(e(hVar.c, gVar.e(), gVar.b().c()), bArrC);
            c(gVar, aVar, new com.assaabloy.seos.c.d.h(bArrC, hVar.c));
            return r.a(bArrC2);
        }
        aVar.getDataForTag(seosTag).b();
        throw null;
    }

    static void e() {
        b = new char[]{49162, 62938, 49165, 62970, 62962, 62919, 62949, 62934, 62967, 62973, 62961, 62930, 62964, 49164, 62969, 62939, 62972, 62940, 62975, 62899, 62945, 49163, 62928, 62944, 62942, 62951, 62882, 62950, 62960, 62974, 62915, 62966, 49160, 62946, 62912, 62965};
        e = (char) 49167;
    }

    private static byte[] b(com.assaabloy.seos.c.d.a aVar, com.assaabloy.seos.c.d.c.d dVar) {
        Object[] objArr = {aVar, dVar};
        return (byte[]) d(1972771079, Process.myTid(), (int) Runtime.getRuntime().maxMemory(), new Random().nextInt(), objArr, (int) Runtime.getRuntime().freeMemory(), -1972771079);
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        byte[] bArr = (byte[]) objArr[1];
        int i2 = (d + 107) % 128;
        a = i2;
        if (iIntValue == 0) {
            d = (i2 + 117) % 128;
            return bArr;
        }
        int i3 = bArr[19] & 15;
        int iRound = (int) (((long) ((bArr[i3 + 3] & 255) | ((((bArr[i3] & 127) << 24) | ((bArr[i3 + 1] & 255) << 16)) | ((bArr[i3 + 2] & 255) << 8)))) % Math.round(Math.pow(10.0d, iIntValue)));
        byte[] bArr2 = new byte[iIntValue];
        for (int i4 = 0; i4 < iIntValue; i4++) {
            a = (d + 25) % 128;
            bArr2[(iIntValue - i4) - 1] = (byte) (iRound % 10);
            iRound /= 10;
        }
        int i5 = d + 11;
        a = i5 % 128;
        if (i5 % 2 != 0) {
            return bArr2;
        }
        throw null;
    }

    private static void c(com.assaabloy.seos.c.g gVar, com.assaabloy.seos.c.d.a aVar, WritableSeosObject writableSeosObject) throws Throwable {
        int i2 = d + 101;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            com.assaabloy.seos.c.c.g gVarH = gVar.h();
            gVarH.a(aVar, writableSeosObject);
            gVar.a(gVarH);
            int i3 = 21 / 0;
            return;
        }
        com.assaabloy.seos.c.c.g gVarH2 = gVar.h();
        gVarH2.a(aVar, writableSeosObject);
        gVar.a(gVarH2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        return e(r3.d(), r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        return ((com.assaabloy.seos.c.d.i) b(r2, r3.d())).d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r3.e() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r3.e() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        com.assaabloy.seos.c.j.o.d = (com.assaabloy.seos.c.j.o.a + 65) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.assaabloy.seos.access.crypto.SymmetricKey d(com.assaabloy.seos.c.d.a r2, com.assaabloy.seos.c.d.c.d r3, com.assaabloy.seos.c.c.a r4, com.assaabloy.seos.c.c.i r5) {
        /*
            int r0 = com.assaabloy.seos.c.j.o.a
            int r0 = r0 + 11
            int r1 = r0 % 128
            com.assaabloy.seos.c.j.o.d = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L17
            boolean r0 = r3.e()
            r1 = 39
            int r1 = r1 / 0
            if (r0 != 0) goto L2e
            goto L1d
        L17:
            boolean r0 = r3.e()
            if (r0 != 0) goto L2e
        L1d:
            int r2 = com.assaabloy.seos.c.j.o.a
            int r2 = r2 + 65
            int r2 = r2 % 128
            com.assaabloy.seos.c.j.o.d = r2
            byte[] r2 = r3.d()
            com.assaabloy.seos.access.crypto.SymmetricKey r2 = e(r2, r4, r5)
            return r2
        L2e:
            byte[] r3 = r3.d()
            com.assaabloy.seos.access.domain.WritableSeosObject r2 = b(r2, r3)
            com.assaabloy.seos.c.d.i r2 = (com.assaabloy.seos.c.d.i) r2
            com.assaabloy.seos.access.crypto.SymmetricKey r2 = r2.d()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.o.d(com.assaabloy.seos.c.d.a, com.assaabloy.seos.c.d.c$d, com.assaabloy.seos.c.c.a, com.assaabloy.seos.c.c.i):com.assaabloy.seos.access.crypto.SymmetricKey");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0074 A[Catch: InvalidKeyException | NoSuchAlgorithmException -> 0x0037, InvalidKeyException | NoSuchAlgorithmException -> 0x0037, PHI: r0
  0x0074: PHI (r0v17 javax.crypto.Mac) = (r0v16 javax.crypto.Mac), (r0v25 javax.crypto.Mac) binds: [B:10:0x005b, B:5:0x0034] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {InvalidKeyException | NoSuchAlgorithmException -> 0x0037, blocks: (B:4:0x000f, B:12:0x0065, B:12:0x0065, B:15:0x009c, B:15:0x009c, B:14:0x0074, B:14:0x0074, B:9:0x0039), top: B:19:0x000d }] */
    private static byte[] c(SymmetricKey symmetricKey, byte[] bArr) throws Throwable {
        Mac mac;
        Key secretKeySpec;
        int i2 = d + 1;
        a = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Object[] objArr = new Object[1];
                f((byte) (115 % Drawable.resolveOpacity(0, 1)), 39 >>> (Process.myPid() * 101), "\u0011\u001b\n\"!\u0010\b\u001d", objArr);
                mac = Mac.getInstance(((String) objArr[0]).intern());
                if (symmetricKey instanceof com.assaabloy.seos.c.a.c) {
                    d = (a + 65) % 128;
                    secretKeySpec = ((com.assaabloy.seos.c.a.c) symmetricKey).b();
                    d = (a + 31) % 128;
                } else {
                    byte[] bytes = symmetricKey.getBytes();
                    Object[] objArr2 = new Object[1];
                    f((byte) (11 - ExpandableListView.getPackedPositionType(0L)), 8 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u0011\u001b\n\"!\u0010\b\u001d", objArr2);
                    secretKeySpec = new SecretKeySpec(bytes, ((String) objArr2[0]).intern());
                }
            } else {
                Object[] objArr3 = new Object[1];
                f((byte) (Drawable.resolveOpacity(0, 0) + 11), 8 - (Process.myPid() >> 22), "\u0011\u001b\n\"!\u0010\b\u001d", objArr3);
                mac = Mac.getInstance(((String) objArr3[0]).intern());
                if (symmetricKey instanceof com.assaabloy.seos.c.a.c) {
                    d = (a + 65) % 128;
                    secretKeySpec = ((com.assaabloy.seos.c.a.c) symmetricKey).b();
                    d = (a + 31) % 128;
                } else {
                    byte[] bytes2 = symmetricKey.getBytes();
                    Object[] objArr4 = new Object[1];
                    f((byte) (11 - ExpandableListView.getPackedPositionType(0L)), 8 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u0011\u001b\n\"!\u0010\b\u001d", objArr4);
                    secretKeySpec = new SecretKeySpec(bytes2, ((String) objArr4[0]).intern());
                }
            }
            mac.init(secretKeySpec);
            return mac.doFinal(bArr);
        } catch (InvalidKeyException | NoSuchAlgorithmException e2) {
            Object[] objArr5 = new Object[1];
            f((byte) ((Process.myPid() >> 22) + 33), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 17, "\b\u0013\u0016\u000e\u0015\u0014\u0015\u001a㘕㘕\t\u000f\r\u0012\f\u001b\n\u0017", objArr5);
            throw new com.assaabloy.seos.c.a(((String) objArr5[0]).intern(), StatusWord.UNKNOWN, e2);
        }
    }

    private static SeosTag c(byte[] bArr) {
        SeosTag seosTag = new SeosTag(j.e(bArr));
        d = (a + 95) % 128;
        return seosTag;
    }
}
