package com.assaabloy.seos.c.a.e;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.crypto.EcdsaSignature;
import com.assaabloy.seos.access.crypto.InvalidSignatureException;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.c.j.x;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import org.bouncycastle.util.BigIntegers;

/* JADX INFO: loaded from: classes13.dex */
public final class a implements EccPublicKey {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static int c;
    private static byte[] d;
    private static int f;
    private static int g;
    private static int h;
    private static short[] i;
    private static int j;
    private final ECPublicKey e;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r7, byte r8, short r9) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r8 = r8 * 3
            int r8 = 1 - r8
            int r9 = 101 - r9
            byte[] r0 = com.assaabloy.seos.c.a.e.a.$$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L29
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r7]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L29:
            int r7 = r7 + 1
            int r9 = -r9
            int r9 = r9 + r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.e.a.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        j = 1;
        h = 0;
        g = 1;
        c();
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
        Drawable.resolveOpacity(0, 0);
        AndroidCharacter.getMirror('0');
        ExpandableListView.getPackedPositionChild(0L);
        ViewConfiguration.getTouchSlop();
        int i2 = f + 79;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 80 / 0;
        }
    }

    public a(ECPublicKey eCPublicKey) {
        this.e = eCPublicKey;
    }

    static void c() {
        a = 1533135845;
        b = 1280141427;
        c = 1449742767;
        d = new byte[]{-100, -62, 35, 45, -46, -15, -40, 39, -34, 109, 45, 47, -35, -43, -39, -27, -62, 35, 45, -46, -15, -40, 39, -34, 109, 45, 47, -35, -43, -39, 31, -54, -6, -45, -35, 46, 47, -45, 44, -41, 46, 127, -128, 41, 45, 98, -97, 41, -40, 39, SeosApduFactory.INS_PUT_DATA, 47, 36, -41, 7, -97, 56, -42, 103, -111, -42, -47, 38, -63, 41, 124, -112, -41, -47, 39, -57, 36, 9, -98, -33, -47, 45, 63, -33, 43, -46, -38, 127, -112, -41, -47, 39, -57, 36, 9, -105, -57, 57, 59, 6, -105, -33, 47, 0, 15, -127, 40, 38, 62, 31, -98, 41, 101, -112, -45, -34, -46, 121, -128, 41, 13, -113, 40, -101, 56, -42, 103, -15, 44, -46, 9, -111, -42, -47, 38, -63, 41, 124, -112, -41, -47, 39, -57, 36, 9};
    }

    public static ECPublicKey d(byte[] bArr) throws Throwable {
        try {
            ECPublicKey eCPublicKey = (ECPublicKey) b.d.generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 1, 33)), new BigInteger(1, Arrays.copyOfRange(bArr, 33, 65))), b.a));
            h = (g + 103) % 128;
            return eCPublicKey;
        } catch (InvalidKeySpecException unused) {
            Object[] objArr = new Object[1];
            k((byte) (ViewConfiguration.getScrollDefaultDelay() >> 16), (-438581561) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (-388801363) - KeyEvent.getDeadChar(0, 0), (short) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), (-95) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr);
            throw x.d(((String) objArr[0]).intern());
        }
    }

    static void init$0() {
        $$a = new byte[]{123, 37, 23, 109};
        $$b = 114;
    }

    private static void k(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        long j2;
        int i11;
        int i12;
        int length;
        byte[] bArr;
        int i13;
        byte b3;
        long j3;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i14 = 2;
        try {
            int i15 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(b)};
            int i16 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b4 = (byte) 0;
                byte b5 = b4;
                objE = e.a(1142 - (Process.myTid() >> 22), 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), -1683136635, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 71) % 128;
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (i5 != 0) {
                byte[] bArr2 = d;
                if (bArr2 != null) {
                    $11 = ($10 + 27) % 128;
                    int length2 = bArr2.length;
                    byte[] bArr3 = new byte[length2];
                    int i17 = 0;
                    while (i17 < length2) {
                        int i18 = $10 + 109;
                        $11 = i18 % 128;
                        if (i18 % i14 == 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr2[i17])};
                            Object objE2 = e.e(-1408393621);
                            if (objE2 == null) {
                                byte b10 = (byte) i16;
                                byte b11 = b10;
                                objE2 = e.a((ViewConfiguration.getEdgeSlop() >> 16) + 1348, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (40574 - View.MeasureSpec.getMode(i16)), 174696306, false, $$c(b10, b11, b11), new Class[]{cls});
                            }
                            bArr3[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        } else {
                            i14 = i14;
                            i15 = i15;
                            Object[] objArr4 = {Integer.valueOf(bArr2[i17])};
                            Object objE3 = e.e(-1408393621);
                            if (objE3 == null) {
                                byte b12 = (byte) 0;
                                byte b13 = b12;
                                objE3 = e.a(1348 - View.resolveSize(0, 0), 19 - (Process.myPid() >> 22), (char) (40574 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), 174696306, false, $$c(b12, b13, b13), new Class[]{cls});
                            }
                            bArr3[i17] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i17++;
                        }
                        i15 = i15;
                        i14 = i14;
                        i16 = 0;
                    }
                    bArr2 = bArr3;
                }
                int i19 = i14;
                i10 = i15;
                j2 = -4629929882874451924L;
                if (bArr2 != null) {
                    int i20 = $11 + 59;
                    $10 = i20 % 128;
                    if (i20 % 2 != 0) {
                        byte[] bArr4 = d;
                        Object[] objArr5 = new Object[i19];
                        objArr5[i10] = Integer.valueOf(a);
                        objArr5[0] = Integer.valueOf(i3);
                        Object objE4 = e.e(1036609180);
                        if (objE4 == null) {
                            byte b14 = (byte) 0;
                            byte b15 = b14;
                            objE4 = e.a(View.MeasureSpec.makeMeasureSpec(0, 0) + 1142, 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), -1683136635, false, $$c(b14, b15, (byte) (b15 + 1)), new Class[]{cls, cls});
                        }
                        b3 = (byte) (((long) bArr4[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) | (-4629929882874451924L));
                        j3 = ((long) b) & (-4629929882874451924L);
                    } else {
                        byte[] bArr5 = d;
                        Object[] objArr6 = new Object[2];
                        objArr6[i10] = Integer.valueOf(a);
                        objArr6[0] = Integer.valueOf(i3);
                        Object objE5 = e.e(r2);
                        if (objE5 == null) {
                            byte b16 = (byte) 0;
                            byte b17 = b16;
                            objE5 = e.a((ViewConfiguration.getZoomControlsTimeout() > r9 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r9 ? 0 : -1)) + 1141, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 18, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -1683136635, false, $$c(b16, b17, (byte) (b17 + 1)), new Class[]{cls, cls});
                        }
                        b3 = (byte) (((long) bArr5[((Integer) ((Method) objE5).invoke(null, objArr6)).intValue()]) ^ (-4629929882874451924L));
                        j3 = ((long) b) ^ (-4629929882874451924L);
                    }
                    iIntValue = (byte) (b3 + ((int) j3));
                } else {
                    iIntValue = (short) (((short) (((long) i[i3 + ((int) (((long) a) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) b) ^ (-4629929882874451924L))));
                }
            } else {
                i10 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) a) ^ j2)) + i5;
                int i21 = c;
                Object[] objArr7 = new Object[4];
                objArr7[3] = sb;
                objArr7[2] = Integer.valueOf(i21);
                objArr7[i10] = Integer.valueOf(i2);
                objArr7[0] = lVar;
                Object objE6 = e.e(-1850415226);
                if (objE6 == null) {
                    byte b18 = (byte) 0;
                    byte b19 = b18;
                    objE6 = e.a(2158 - (ViewConfiguration.getDoubleTapTimeout() >> 16), View.getDefaultSize(0, 0) + 20, (char) (Color.alpha(0) + 9700), 936435359, false, $$c(b18, b19, (byte) (b19 + 3)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE6).invoke(null, objArr7)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr6 = d;
                if (bArr6 != null) {
                    int i22 = $10 + 7;
                    $11 = i22 % 128;
                    if (i22 % 2 == 0) {
                        length = bArr6.length;
                        bArr = new byte[length];
                        i13 = i10;
                    } else {
                        length = bArr6.length;
                        bArr = new byte[length];
                        i13 = 0;
                    }
                    while (i13 < length) {
                        $10 = ($11 + 109) % 128;
                        bArr[i13] = (byte) (((long) bArr6[i13]) ^ j2);
                        i13++;
                    }
                    bArr6 = bArr;
                }
                if (bArr6 != null) {
                    $11 = ($10 + 49) % 128;
                    i11 = i10;
                    i12 = i11;
                } else {
                    i11 = i10;
                    i12 = 0;
                }
                lVar.e = i11;
                while (lVar.e < iIntValue) {
                    int i23 = $11 + 29;
                    $10 = i23 % 128;
                    if (i23 % 2 != 0) {
                        throw null;
                    }
                    if (i12 != 0) {
                        byte[] bArr7 = d;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i24]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = i;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
                    $11 = ($10 + 125) % 128;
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

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public final byte[] getQ() throws Throwable {
        Object[] objArr = new Object[1];
        k((byte) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), (-438581557) + TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) - 388801391, (short) (Process.myTid() >> 22), (ViewConfiguration.getScrollBarSize() >> 8) - 96, objArr);
        throw new UnsupportedOperationException(((String) objArr[0]).intern());
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public final byte[] getX() {
        int i2 = h + 83;
        g = i2 % 128;
        int i3 = i2 % 2;
        return BigIntegers.asUnsignedByteArray(i3 == 0 ? 65 : 32, this.e.getW().getAffineX());
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public final byte[] getY() {
        int i2 = h + 17;
        g = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArrAsUnsignedByteArray = BigIntegers.asUnsignedByteArray(i3 == 0 ? 122 : 32, this.e.getW().getAffineY());
        g = (h + 19) % 128;
        return bArrAsUnsignedByteArray;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public final byte[] uncompressedPoint() throws Throwable {
        h = (g + 81) % 128;
        com.assaabloy.seos.c.j.a.d dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime());
        Object[] objArr = new Object[1];
        k((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (-438581586) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (-388801365) - Gravity.getAbsoluteGravity(0, 0), (short) (ViewConfiguration.getJumpTapTimeout() >> 16), (-96) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr);
        byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getElapsedCpuTime(), new Object[]{dVar, HexUtils.toBytes(((String) objArr[0]).intern())}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), getX()}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory()), getY()}, 254970047, -254970034, (int) Runtime.getRuntime().totalMemory(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        h = (g + 123) % 128;
        return bArr;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public final void verify(byte[] bArr, EcdsaSignature ecdsaSignature) throws Throwable {
        g = (h + 37) % 128;
        try {
            Object[] objArr = new Object[1];
            k((byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (-438581552) + View.resolveSizeAndState(0, 0, 0), (-388801481) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (ViewConfiguration.getScrollBarSize() >> 8) - 96, objArr);
            Signature signature = Signature.getInstance(((String) objArr[0]).intern());
            signature.initVerify(this.e);
            signature.update(bArr);
            signature.verify(ecdsaSignature.encodeAsn1());
            h = (g + 123) % 128;
        } catch (InvalidKeyException unused) {
            Object[] objArr2 = new Object[1];
            k((byte) Drawable.resolveOpacity(0, 0), (-438581562) - View.resolveSize(0, 0), (-388801427) - ExpandableListView.getPackedPositionChild(0L), (short) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (-96) - View.combineMeasuredStates(0, 0), objArr2);
            throw new InvalidSignatureException(((String) objArr2[0]).intern());
        } catch (NoSuchAlgorithmException unused2) {
            Object[] objArr3 = new Object[1];
            k((byte) (ViewConfiguration.getDoubleTapTimeout() >> 16), (-438581570) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (-388801465) - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (short) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (-96) - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr3);
            throw new UnsupportedOperationException(((String) objArr3[0]).intern());
        } catch (SignatureException unused3) {
            Object[] objArr4 = new Object[1];
            k((byte) (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') - 438581561, (-388801408) - View.getDefaultSize(0, 0), (short) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (-96) - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr4);
            throw new InvalidSignatureException(((String) objArr4[0]).intern());
        }
    }

    public a(byte[] bArr) {
        this.e = d(bArr);
    }
}
