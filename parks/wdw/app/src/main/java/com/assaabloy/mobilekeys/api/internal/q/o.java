package com.assaabloy.mobilekeys.api.internal.q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class o extends com.assaabloy.mobilekeys.api.internal.q.a {
    private static final byte[] $$h = null;
    private static final int $$i = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static int e;
    private static byte[] f;
    private static short[] g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;

    @NotNull
    private final SharedPreferences d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$j(byte r6, short r7, byte r8) {
        /*
            int r8 = r8 + 98
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.o.$$h
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r6
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r0
            int r8 = r8 + 1
            r0 = r8
            r8 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.o.$$j(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        k = 1;
        h = 0;
        i = 1;
        h();
        ViewConfiguration.getMaximumFlingVelocity();
        ViewConfiguration.getGlobalActionKeyTimeout();
        MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
        Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
        TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
        new a((byte) 0);
        j = (k + 51) % 128;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull Context context, @NotNull SharedPreferences sharedPreferences) {
        super(context);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = sharedPreferences;
    }

    @SuppressLint({"ApplySharedPref"})
    @NotNull
    private byte[] f() throws Throwable {
        byte[] bytes;
        i = (h + 81) % 128;
        SharedPreferences sharedPreferences = this.d;
        Object[] objArr = new Object[1];
        s((byte) Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 836342551, 997261390 - Color.red(0), (short) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (-42) - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr);
        String string = sharedPreferences.getString(((String) objArr[0]).intern(), null);
        if (string != null) {
            int i2 = h + 59;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                bytes = HexUtils.toBytes(string);
                int i3 = 32 / 0;
            } else {
                bytes = HexUtils.toBytes(string);
            }
        } else {
            byte[] bArrB = com.assaabloy.mobilekeys.api.internal.q.a.b();
            SharedPreferences.Editor editorEdit = this.d.edit();
            Object[] objArr2 = new Object[1];
            s((byte) (ViewConfiguration.getEdgeSlop() >> 16), 836342552 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 997261390, (short) (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') - 41, objArr2);
            if (!editorEdit.putString(((String) objArr2[0]).intern(), HexUtils.toHex(bArrB)).commit()) {
                InternalErrorCode internalErrorCode = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
                Object[] objArr3 = new Object[1];
                s((byte) Color.red(0), 836342551 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 997261410 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (short) View.MeasureSpec.getMode(0), Color.alpha(0) - 26, objArr3);
                throw new ApiException(internalErrorCode, ((String) objArr3[0]).intern(), MobileKeysApiAdditionalErrorCode.WRITE_SHARED_PREFERENCE_FAILED);
            }
            bytes = bArrB;
        }
        Intrinsics.checkNotNullExpressionValue(bytes, ResidentOffersDataFactory.EMPTY_STRING);
        h = (i + 47) % 128;
        return bytes;
    }

    static void h() {
        e = -2000447586;
        b = 1280141331;
        a = -2106915565;
        f = new byte[]{-39, 37, -54, 54, -43, 47, 47, SeosApduFactory.INS_GET_DATA, 42, 56, -42, SeosApduFactory.INS_RESPONSE, 52, -43, 41, -43, 44, 35, -61, -41, 34, 46, -39, 37, -33, 33, -45, 45, -33, 14, 28, -112, -45, -33, 61, -43, -39, 127, -98, 41, 101, -105, -35, 39, SeosApduFactory.INS_PUT_DATA, -41, 123, -99, -41, 120, -105, -43, 38, 45, -33, 53, 44, 44};
    }

    static void init$0() {
        $$h = new byte[]{93, 52, 28, 114};
        $$i = 167;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0072  */
    /* JADX WARN: Code duplicated, block: B:56:0x0223 A[PHI: r3
  0x0223: PHI (r3v10 int) = (r3v9 int), (r3v50 int) binds: [B:55:0x0221, B:52:0x0213] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0226 A[PHI: r3
  0x0226: PHI (r3v47 int) = (r3v9 int), (r3v50 int) binds: [B:55:0x0221, B:52:0x0213] A[DONT_GENERATE, DONT_INLINE]] */
    private static void s(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        boolean z;
        int i5;
        long j2;
        int i10;
        int i11;
        int i12;
        int i13;
        char c;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        int i14 = 2;
        try {
            int i15 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(b)};
            int i16 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(0L) + 1142, ImageFormat.getBitsPerPixel(0) + 20, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), -1683136635, false, $$j(b3, b4, (byte) (b4 + 2)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                int i17 = $11 + 5;
                $10 = i17 % 128;
                if (i17 % 2 != 0) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                byte[] bArr = f;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i18 = 0;
                    while (i18 < length) {
                        int i19 = $11 + 57;
                        $10 = i19 % 128;
                        if (i19 % i14 != 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i18])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                byte b5 = (byte) i16;
                                byte b10 = b5;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1348, KeyEvent.normalizeMetaState(i16) + 19, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 40574), 174696306, false, $$j(b5, b10, (byte) (b10 + 3)), new Class[]{cls});
                            }
                            bArr2[i18] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        } else {
                            i15 = i15;
                            int i20 = i16;
                            Object[] objArr4 = {Integer.valueOf(bArr[i18])};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE3 == null) {
                                byte b11 = (byte) i20;
                                byte b12 = b11;
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1348 - (TypedValue.complexToFloat(i20) > 0.0f ? 1 : (TypedValue.complexToFloat(i20) == 0.0f ? 0 : -1)), (KeyEvent.getMaxKeyCode() >> 16) + 19, (char) ((-16736642) - Color.rgb(i20, i20, i20)), 174696306, false, $$j(b11, b12, (byte) (b12 + 3)), new Class[]{cls});
                            }
                            bArr2[i18] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i18++;
                        }
                        i15 = i15;
                        i14 = 2;
                        i16 = 0;
                    }
                    i5 = i15;
                    j2 = -4629929882874451924L;
                    $11 = ($10 + 115) % 128;
                    bArr = bArr2;
                } else {
                    i5 = 1;
                    j2 = -4629929882874451924L;
                }
                if (bArr != null) {
                    byte[] bArr3 = f;
                    Object[] objArr5 = new Object[2];
                    objArr5[i5] = Integer.valueOf(e);
                    objArr5[0] = Integer.valueOf(i3);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE4 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = b13;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 19 - (ViewConfiguration.getEdgeSlop() >> 16), (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), -1683136635, false, $$j(b13, b14, (byte) (b14 + 2)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j2)) + ((int) (((long) b) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) g[i3 + ((int) (((long) e) ^ j2))]) ^ j2)) + ((int) (((long) b) ^ j2)));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i21 = $11 + 59;
                $10 = i21 % 128;
                if (i21 % 2 != 0) {
                    i10 = ((i3 % iIntValue) - 2) % ((int) (((long) e) - j2));
                    if (z) {
                        i11 = i5;
                    } else {
                        i11 = 0;
                    }
                } else {
                    i10 = ((i3 + iIntValue) - 2) + ((int) (((long) e) ^ j2));
                    if (z) {
                        i11 = i5;
                    } else {
                        i11 = 0;
                    }
                }
                lVar.c = i10 + i11;
                int i22 = a;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i22);
                objArr6[i5] = Integer.valueOf(i2);
                objArr6[0] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(0, 0, 0) + 16779374, 20 - View.combineMeasuredStates(0, 0), (char) (9700 - (Process.myTid() >> 22)), 936435359, false, $$j(b15, b16, b16), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = f;
                if (bArr4 != null) {
                    $10 = ($11 + 55) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i23 = 0; i23 < length2; i23++) {
                        $10 = ($11 + 91) % 128;
                        bArr5[i23] = (byte) (((long) bArr4[i23]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i12 = i5;
                    i13 = i12;
                } else {
                    i12 = i5;
                    i13 = 0;
                }
                while (true) {
                    lVar.e = i12;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i13 != 0) {
                        int i24 = $11 + 29;
                        $10 = i24 % 128;
                        if (i24 % 2 != 0) {
                            byte[] bArr6 = f;
                            int i25 = lVar.c;
                            lVar.c = 0;
                            c = (char) (lVar.a << (((byte) (((byte) (((long) bArr6[i25]) & j2)) << s)) ^ b2));
                        } else {
                            byte[] bArr7 = f;
                            int i26 = lVar.c;
                            lVar.c = i26 - 1;
                            c = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i26]) ^ j2)) + s)) ^ b2));
                        }
                        lVar.b = c;
                    } else {
                        short[] sArr = g;
                        int i27 = lVar.c;
                        lVar.c = i27 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i27]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i12 = lVar.e + 1;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.a
    public final /* synthetic */ byte[] d() throws Throwable {
        i = (h + 115) % 128;
        byte[] bArrF = f();
        h = (i + 109) % 128;
        return bArrF;
    }
}
