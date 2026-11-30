package com.assaabloy.mobilekeys.api.internal;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.SeosResource;
import com.assaabloy.mobilekeys.api.SeosResourceException;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class q {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char b;
    private static int c;
    private static char[] e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, short r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r0 = 1 - r8
            int r7 = r7 + 69
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L18
            r7 = r6
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2e
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2e:
            int r6 = -r6
            int r6 = r6 + r1
            int r7 = r7 + 1
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        a = 1;
        e = new char[]{62971, 62967, 62965, 62960, 62944, 62950, 62964, 62962, 62972, 62961, 62948, 62951, 62912, 62945, 62975, 62973, 62947, 62955, 62899, 62963, 62966, 62985, 62913, 62970, 62974};
        b = (char) 49164;
    }

    public static final boolean b(@NotNull MobileKeys mobileKeys, @NotNull s sVar, @NotNull SeosResource seosResource, @NotNull b bVar) {
        Unit unit;
        Intrinsics.checkNotNullParameter(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(sVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(seosResource, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.common.c.e.f fVar = new com.assaabloy.mobilekeys.common.c.e.f();
        try {
            Intrinsics.checkNotNullParameter(seosResource, ResidentOffersDataFactory.EMPTY_STRING);
            fVar.b.add(seosResource);
            m mVarC = c(mobileKeys, sVar, bVar);
            Intrinsics.checkNotNullParameter(mVarC, ResidentOffersDataFactory.EMPTY_STRING);
            fVar.b.add(mVarC);
            boolean z = true;
            try {
                seosResource.open();
                do {
                    ApduCommand apduCommand = seosResource.read();
                    if (apduCommand != null) {
                        seosResource.write(mVarC.process(apduCommand));
                        unit = Unit.INSTANCE;
                        a = (c + 103) % 128;
                    } else {
                        unit = null;
                    }
                } while (unit != null);
            } catch (SeosResourceException e2) {
                Log4KeysLogger logger = sVar.getLogger();
                Object[] objArr = new Object[1];
                d((byte) (125 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 33, "\n\u0016\t\u0003\u0017\u0015\u0003\t\b\n\u0000\u0017\u0011\u0003\b\u0016\n\u0018\u0003\u0010\r\u0014\n\u0001\u000f\u0017\u0012\u0002\u0015\u000f\r\u0015\u0005\u0012", objArr);
                logger.warn(((String) objArr[0]).intern(), (Throwable) e2);
                StatusWord statusWord = StatusWord.UNKNOWN;
                Intrinsics.checkNotNullExpressionValue(statusWord, ResidentOffersDataFactory.EMPTY_STRING);
                Object objOnSessionInfoEvent = sVar.onSessionInfoEvent(statusWord);
                if (objOnSessionInfoEvent != null) {
                    sVar.getEventBroadcaster().d(objOnSessionInfoEvent);
                }
                c = (a + 91) % 128;
                z = false;
            }
            CloseableKt.closeFinally(fVar, (Throwable) null);
            return z;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(fVar, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public static final m c(@NotNull MobileKeys mobileKeys, @NotNull s sVar, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(sVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        m mVar = new m(mobileKeys, sVar, bVar);
        a = (c + 75) % 128;
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private static void d(byte b2, int i, String str, Object[] objArr) throws Throwable {
        Object charArray;
        int i2;
        int i3 = $10 + 1;
        $11 = i3 % 128;
        char c2 = 2;
        int i4 = 0;
        if (i3 % 2 == 0) {
            int i5 = 47 / 0;
            if (str != null) {
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = (char[]) charArray;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = e;
        Class cls = Integer.TYPE;
        int i10 = -725354824;
        float f = 0.0f;
        if (cArr2 != null) {
            $11 = ($10 + 93) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                    Object objE = e.e(i10);
                    if (objE == null) {
                        int i12 = (PointF.length(f, f) > f ? 1 : (PointF.length(f, f) == f ? 0 : -1)) + 2118;
                        int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i4) + 20;
                        char cCombineMeasuredStates = (char) (15338 - View.combineMeasuredStates(i4, i4));
                        byte b3 = (byte) i4;
                        byte b4 = (byte) (b3 + 1);
                        objE = e.a(i12, offsetAfter, cCombineMeasuredStates, 1923600289, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls});
                    }
                    cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    i10 = i10;
                    c2 = c2;
                    i4 = i4;
                    f = 0.0f;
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
        char c3 = c2;
        int i13 = i4;
        int i14 = i10;
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = e.e(i14);
        if (objE2 == null) {
            byte b5 = (byte) i13;
            byte b10 = (byte) (b5 + 1);
            objE2 = e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 2118, 20 - Color.blue(i13), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b2);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            $10 = ($11 + 119) % 128;
            fVar.a = 0;
            while (true) {
                int i15 = fVar.a;
                if (i15 >= i2) {
                    break;
                }
                char c4 = cArr[i15];
                fVar.c = c4;
                char c5 = cArr[i15 + 1];
                fVar.d = c5;
                if (c4 == c5) {
                    cArr4[i15] = (char) (c4 - b2);
                    cArr4[i15 + 1] = (char) (c5 - b2);
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[c3] = Integer.valueOf(cCharValue);
                    objArr4[1] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = e.e(1841057700);
                    if (objE3 == null) {
                        int edgeSlop = 2386 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 17;
                        char cLastIndexOf = (char) (4678 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                        Class cls2 = Integer.TYPE;
                        objE3 = e.a(edgeSlop, iCombineMeasuredStates, cLastIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i16 = fVar.j;
                    if (iIntValue == i16) {
                        $10 = ($11 + 61) % 128;
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c3] = Integer.valueOf(cCharValue);
                        objArr5[1] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = e.e(484423241);
                        if (objE4 == null) {
                            int iLastIndexOf = 1198 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                            int gidForName = 17 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                            char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            String str$$c = $$c(b11, b12, b12);
                            Class cls3 = Integer.TYPE;
                            objE4 = e.a(iLastIndexOf, gidForName, packedPositionGroup, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i17 = (fVar.e * cCharValue) + fVar.j;
                        int i18 = fVar.a;
                        cArr4[i18] = cArr2[iIntValue2];
                        cArr4[i18 + 1] = cArr2[i17];
                    } else {
                        int i19 = fVar.b;
                        int i20 = fVar.e;
                        if (i19 == i20) {
                            int i21 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i21;
                            int i22 = ((i16 + cCharValue) - 1) % cCharValue;
                            fVar.j = i22;
                            int i23 = (i20 * cCharValue) + i22;
                            int i24 = fVar.a;
                            cArr4[i24] = cArr2[(i19 * cCharValue) + i21];
                            cArr4[i24 + 1] = cArr2[i23];
                        } else {
                            int i25 = (i19 * cCharValue) + i16;
                            int i26 = (i20 * cCharValue) + fVar.h;
                            int i27 = fVar.a;
                            cArr4[i27] = cArr2[i25];
                            cArr4[i27 + 1] = cArr2[i26];
                        }
                        fVar.a += 2;
                    }
                }
                fVar.a += 2;
            }
        }
        for (int i28 = 0; i28 < i; i28++) {
            cArr4[i28] = (char) (cArr4[i28] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{44, -120, 57, -35};
        $$b = ApduCommand.APDU_DATA_MAX_LENGTH;
    }
}
