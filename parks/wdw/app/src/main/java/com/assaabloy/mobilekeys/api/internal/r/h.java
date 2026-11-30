package com.assaabloy.mobilekeys.api.internal.r;

import android.graphics.Color;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.endpointApi.dto.AkeCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.Personalize;
import com.assaabloy.mobilekeys.endpointApi.dto.PollForMoreData;
import com.assaabloy.mobilekeys.endpointApi.dto.RunCdmSession;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommand;
import com.assaabloy.mobilekeys.endpointApi.dto.SetupCommandType;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
final class h {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Map<SetupCommandType, Class<? extends SetupCommand>> a;
    private static int b;
    private static char c;
    private static char[] d;
    private static int e;
    private static int f;
    private static int i;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, short r8) {
        /*
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.h.$$a
            int r6 = 70 - r6
            int r8 = r8 * 4
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r6 = r7
            r3 = r8
            r4 = r2
            goto L28
        L13:
            r3 = r2
        L14:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r3 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L28:
            int r7 = r7 + r3
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.h.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        f = 1;
        e = 0;
        b = 1;
        a();
        SystemClock.elapsedRealtime();
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
        EnumMap enumMap = new EnumMap(SetupCommandType.class);
        a = enumMap;
        enumMap.put(SetupCommandType.PERSONALIZE, Personalize.class);
        enumMap.put(SetupCommandType.CDM, RunCdmSession.class);
        enumMap.put(SetupCommandType.POLL, PollForMoreData.class);
        enumMap.put(SetupCommandType.AKE, AkeCommand.class);
        int i2 = i + 67;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static SetupCommandType a(String str) throws Throwable {
        e = (b + 19) % 128;
        JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
        Object[] objArr = new Object[1];
        g((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 59), 12 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "\u0011\u0017㘳㘳\u0012\u0016\u0002\u0006\u0016\u0015㘻", objArr);
        SetupCommandType setupCommandTypeValueOf = SetupCommandType.valueOf(asJsonObject.get(((String) objArr[0]).intern()).getAsString());
        int i2 = b + 123;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            return setupCommandTypeValueOf;
        }
        throw null;
    }

    public static SetupCommand e(String str) throws Throwable {
        b = (e + 9) % 128;
        SetupCommandType setupCommandTypeA = a(str);
        Class<? extends SetupCommand> cls = a.get(setupCommandTypeA);
        if (cls != null) {
            SetupCommand setupCommand = (SetupCommand) GsonInstrumentation.fromJson(new Gson(), str, cls);
            int i2 = b + 115;
            e = i2 % 128;
            if (i2 % 2 == 0) {
                return setupCommand;
            }
            throw null;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        g((byte) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 83), (ViewConfiguration.getTapTimeout() >> 16) + 50, "\u0011\u0018㙉㙉\u0012\u0016\u0006\u0015\u000b\u0001\u0000\u000f\u0012\u0015\u0015\u0007\u0011\u000b\u000f\u0016\u0000\u000f\u0006\u0015\u0007\u0015\u0011\u0012\u0013\u000b\u000b\u0005\u0005\u0000\u0011\u0013\u0002\u0011\u0011\u0016\u0015\u0003\u0011\u0013\u0010\u0012㘻㘻\u0015\u0013", objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(setupCommandTypeA);
        throw new IllegalArgumentException(sb.toString());
    }

    private static void g(byte b2, int i2, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        char c2 = 2;
        int i4 = 0;
        if (str != null) {
            int i5 = $10 + 79;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                charArray = str.toCharArray();
                int i10 = 95 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = d;
        Class cls = Integer.TYPE;
        int i11 = -725354824;
        char c3 = '\b';
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i11);
                    if (objE == null) {
                        byte b3 = (byte) i4;
                        byte b4 = (byte) (b3 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(i4) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i4) == 0.0d ? 0 : -1)) + 2118, 20 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 15338), 1923600289, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                    }
                    cArr3[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    $10 = ($11 + 91) % 128;
                    i11 = i11;
                    c2 = c2;
                    c3 = c3;
                    i4 = i4;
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
        char c4 = c2;
        int i13 = i4;
        int i14 = i11;
        char c5 = c3;
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i14);
        char c10 = '0';
        if (objE2 == null) {
            byte b5 = (byte) i13;
            byte b10 = (byte) (b5 - 1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.green(i13) + 2118, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i13) + 21, (char) (Color.green(i13) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            int i15 = $11 + 81;
            $10 = i15 % 128;
            if (i15 % 2 != 0) {
                i3 = i2 + 95;
                cArr4[i3] = (char) (cArr[i3] % b2);
            } else {
                i3 = i2 - 1;
                cArr4[i3] = (char) (cArr[i3] - b2);
            }
        } else {
            i3 = i2;
        }
        int i16 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i17 = fVar.a;
                if (i17 >= i3) {
                    break;
                }
                $10 = ($11 + 53) % 128;
                char c11 = cArr[i17];
                fVar.c = c11;
                char c12 = cArr[i17 + 1];
                fVar.d = c12;
                if (c11 == c12) {
                    cArr4[i17] = (char) (c11 - b2);
                    cArr4[i17 + 1] = (char) (c12 - b2);
                    i16 = i16;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[c5] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[c4] = Integer.valueOf(cCharValue);
                    objArr4[i16] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int modifierMetaStateMask = 2385 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 17;
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c10, 0, 0) + 4680);
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, iNormalizeMetaState, cLastIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i18 = fVar.j;
                    if (iIntValue == i18) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[c5] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c4] = Integer.valueOf(cCharValue);
                        objArr5[i16] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c10) + 1200;
                            int i19 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 17;
                            char trimmedLength = (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                            byte b11 = (byte) i16;
                            byte b12 = (byte) (-b11);
                            String str$$c = $$c(b11, b12, (byte) (b12 + 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, i19, trimmedLength, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i20 = (fVar.e * cCharValue) + fVar.j;
                        int i21 = fVar.a;
                        cArr4[i21] = cArr2[iIntValue2];
                        cArr4[i21 + 1] = cArr2[i20];
                        $10 = ($11 + 53) % 128;
                    } else {
                        i16 = i16;
                        int i22 = fVar.b;
                        int i23 = fVar.e;
                        if (i22 == i23) {
                            int i24 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i24;
                            int i25 = ((i18 + cCharValue) - 1) % cCharValue;
                            fVar.j = i25;
                            int i26 = (i22 * cCharValue) + i24;
                            int i27 = fVar.a;
                            cArr4[i27] = cArr2[i26];
                            cArr4[i27 + 1] = cArr2[(i23 * cCharValue) + i25];
                        } else {
                            int i28 = (i23 * cCharValue) + fVar.h;
                            int i29 = fVar.a;
                            cArr4[i29] = cArr2[(i22 * cCharValue) + i18];
                            cArr4[i29 + 1] = cArr2[i28];
                        }
                    }
                }
                fVar.a += 2;
                i16 = i16;
                c10 = '0';
            }
        }
        int i30 = 0;
        while (i30 < i2) {
            int i31 = $10 + 65;
            $11 = i31 % 128;
            if (i31 % 2 == 0) {
                cArr4[i30] = (char) (cArr4[i30] ^ 18839);
                i30 += 31;
            } else {
                cArr4[i30] = (char) (cArr4[i30] ^ 13722);
                i30++;
            }
        }
        String str2 = new String(cArr4);
        int i32 = $11 + 73;
        $10 = i32 % 128;
        if (i32 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    static void init$0() {
        $$a = new byte[]{54, -75, 23, 102};
        $$b = 48;
    }

    static void a() {
        d = new char[]{62950, 62967, 62963, 62971, 62965, 62969, 62951, 62919, 62961, 62968, 62966, 62964, 62974, 62970, 62944, 62975, 62899, 62962, 62960, 62928, 62947, 62954, 62972, 62973, 62889};
        c = (char) 49164;
    }
}
