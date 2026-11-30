package com.assaabloy.mobilekeys.api.internal.q;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.List;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class l extends com.assaabloy.mobilekeys.api.internal.q.b {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;

    @NotNull
    public static final a e;
    private static long f;
    private static char[] g;

    @NotNull
    private static final Lazy<KeyStore> h;
    private static long i;
    private static int j;
    private static int k;
    private static char l;
    private static int m;
    private static int n;
    private static int o;

    @NotNull
    private final Log4KeysLogger a;

    @NotNull
    private final SharedPreferences b;
    private final int c;

    @NotNull
    private final List<d> d;

    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char[] b;
        private static int c;
        private static int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, int r7, byte r8) {
            /*
                int r8 = r8 + 69
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.l.a.$$a
                int r7 = r7 * 4
                int r1 = r7 + 1
                int r6 = r6 * 2
                int r6 = r6 + 4
                byte[] r1 = new byte[r1]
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
                if (r3 != r7) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                int r3 = r3 + 1
                r4 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L2c:
                int r6 = r6 + r0
                int r8 = r8 + 1
                r0 = r8
                r8 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.l.a.$$c(byte, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = 0;
            d = 1;
            b = new char[]{49160, 62954, 62972, 49165, 49162, 62930, 49163, 62936, 62970, 62966, 62945, 62973, 62967, 62912, 62951, 49164};
            a = (char) 49165;
        }

        private a() {
        }

        private static KeyStore b() throws Throwable {
            KeyStore keyStore;
            int i = d + 91;
            c = i % 128;
            try {
                if (i % 2 != 0) {
                    Object[] objArr = new Object[1];
                    f((byte) (53 / View.MeasureSpec.getMode(0)), 77 % TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '*', 0), "\u0007\t\u000e\b\u0000\n\u000f\u0004\r\u0005\u000e\u000f\u0006\u000e㙵", objArr);
                    keyStore = KeyStore.getInstance(((String) objArr[0]).intern());
                } else {
                    Object[] objArr2 = new Object[1];
                    f((byte) (118 - View.MeasureSpec.getMode(0)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 16, "\u0007\t\u000e\b\u0000\n\u000f\u0004\r\u0005\u000e\u000f\u0006\u000e㙵", objArr2);
                    keyStore = KeyStore.getInstance(((String) objArr2[0]).intern());
                }
                keyStore.load(null);
                Intrinsics.checkNotNullExpressionValue(keyStore, ResidentOffersDataFactory.EMPTY_STRING);
                int i2 = d + 115;
                c = i2 % 128;
                if (i2 % 2 == 0) {
                    return keyStore;
                }
                throw null;
            } catch (Exception e) {
                throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e, (MobileKeysApiAdditionalErrorCode) null);
            }
        }

        public static final /* synthetic */ KeyStore c() {
            c = (d + 97) % 128;
            KeyStore keyStoreE = e();
            int i = c + 97;
            d = i % 128;
            if (i % 2 != 0) {
                return keyStoreE;
            }
            throw null;
        }

        public static final /* synthetic */ KeyStore d() throws Throwable {
            c = (d + 125) % 128;
            KeyStore keyStoreB = b();
            d = (c + 23) % 128;
            return keyStoreB;
        }

        private static KeyStore e() {
            int i = d + 69;
            c = i % 128;
            if (i % 2 == 0) {
                return (KeyStore) l.b().getValue();
            }
            int i2 = 61 / 0;
            return (KeyStore) l.b().getValue();
        }

        private static void f(byte b2, int i, String str, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2;
            int length;
            char[] cArr;
            int i3 = ($11 + 41) % 128;
            $10 = i3;
            char c2 = 2;
            if (str != null) {
                int i4 = i3 + 17;
                $11 = i4 % 128;
                if (i4 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr3 = b;
            Class cls = Integer.TYPE;
            int i5 = -725354824;
            int i10 = 0;
            if (cArr3 != null) {
                int i11 = $10 + 13;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    length = cArr3.length;
                    cArr = new char[length];
                } else {
                    length = cArr3.length;
                    cArr = new char[length];
                }
                int i12 = 0;
                while (i12 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i12])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                        if (objE == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2118, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 20, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 15338), 1923600289, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                        }
                        cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i12++;
                        $11 = ($10 + 105) % 128;
                        i5 = i5;
                        c2 = c2;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr3 = cArr;
            }
            char c3 = c2;
            int i13 = i5;
            Object[] objArr3 = {Integer.valueOf(a)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i13);
            if (objE2 == null) {
                byte b5 = (byte) 0;
                byte b10 = b5;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - View.resolveSize(0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 20, (char) (15338 - View.MeasureSpec.getSize(0)), 1923600289, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                $10 = ($11 + 19) % 128;
                i2 = i - 1;
                cArr4[i2] = (char) (cArr2[i2] - b2);
            } else {
                i2 = i;
            }
            char c4 = 1;
            if (i2 > 1) {
                fVar.a = 0;
                while (true) {
                    int i14 = fVar.a;
                    if (i14 >= i2) {
                        break;
                    }
                    char c5 = cArr2[i14];
                    fVar.c = c5;
                    char c10 = cArr2[i14 + 1];
                    fVar.d = c10;
                    if (c5 == c10) {
                        cArr4[i14] = (char) (c5 - b2);
                        cArr4[i14 + 1] = (char) (c10 - b2);
                        c4 = c4;
                        i10 = i10;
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
                        objArr4[c4] = fVar;
                        objArr4[i10] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int iIndexOf = 2385 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                            int iBlue = Color.blue(i10) + 17;
                            char c11 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 4678);
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iBlue, c11, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i15 = fVar.j;
                        if (iIntValue == i15) {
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
                            objArr5[c4] = fVar;
                            objArr5[i10] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int size = 1199 - View.MeasureSpec.getSize(i10);
                                int iResolveOpacity = Drawable.resolveOpacity(i10, i10) + 18;
                                char c12 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1);
                                byte b11 = (byte) i10;
                                byte b12 = b11;
                                String str$$c = $$c(b11, b12, b12);
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(size, iResolveOpacity, c12, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i16 = (fVar.e * cCharValue) + fVar.j;
                            int i17 = fVar.a;
                            cArr4[i17] = cArr3[iIntValue2];
                            cArr4[i17 + 1] = cArr3[i16];
                            $11 = ($10 + 11) % 128;
                        } else {
                            i10 = i10;
                            int i18 = fVar.b;
                            int i19 = fVar.e;
                            if (i18 == i19) {
                                $10 = ($11 + 25) % 128;
                                int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i20;
                                int i21 = ((i15 + cCharValue) - 1) % cCharValue;
                                fVar.j = i21;
                                int i22 = (i19 * cCharValue) + i21;
                                int i23 = fVar.a;
                                cArr4[i23] = cArr3[(i18 * cCharValue) + i20];
                                cArr4[i23 + 1] = cArr3[i22];
                            } else {
                                int i24 = (i18 * cCharValue) + i15;
                                int i25 = (i19 * cCharValue) + fVar.h;
                                int i26 = fVar.a;
                                cArr4[i26] = cArr3[i24];
                                cArr4[i26 + 1] = cArr3[i25];
                            }
                        }
                    }
                    fVar.a += 2;
                    c4 = c4;
                    i10 = i10;
                }
            }
            int i27 = i10;
            for (int i28 = i27; i28 < i; i28++) {
                cArr4[i28] = (char) (cArr4[i28] ^ 13722);
            }
            objArr[i27] = new String(cArr4);
        }

        static void init$0() {
            $$a = new byte[]{26, -22, -76, SeosApduFactory.INS_FS_OPS};
            $$b = 57;
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    static final class b extends Lambda implements Function0<Boolean> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        public static final b c;
        private static int d;
        private static int e;
        private static int f;

        private static String $$c(byte b2, int i, short s) {
            int i2 = s * 3;
            int i3 = (i * 2) + 102;
            int i4 = 4 - (b2 * 3);
            byte[] bArr = $$a;
            byte[] bArr2 = new byte[i2 + 1];
            int i5 = -1;
            if (bArr == null) {
                i3 = i2 + i3;
                i4++;
            }
            while (true) {
                i5++;
                bArr2[i5] = (byte) i3;
                if (i5 == i2) {
                    return new String(bArr2, 0);
                }
                i3 += bArr[i4];
                i4++;
            }
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            f = 1;
            d = 0;
            b = 1;
            b();
            c = new b();
            int i = f + 125;
            a = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        b() {
            super(0);
        }

        @NotNull
        private static Boolean a() {
            b = (d + 19) % 128;
            return false;
        }

        static void b() {
            e = -2108220213;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0168  */
        /* JADX WARN: Code duplicated, block: B:42:0x0169  */
        private static void g(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            int i4;
            Throwable cause;
            int i5 = 0;
            if (str != null) {
                int i10 = $11 + 27;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    charArray = str.toCharArray();
                    int i11 = 46 / 0;
                } else {
                    charArray = str.toCharArray();
                }
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr2 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i12 = mVar.d;
                if (i12 >= i2) {
                    break;
                }
                $11 = ($10 + 109) % 128;
                char c2 = cArr[i12];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr2[i12] = c3;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(e);
                    objArr2[i5] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int i13 = (ExpandableListView.getPackedPositionForChild(i5, i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i5, i5) == 0L ? 0 : -1)) + 1275;
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19;
                        char c4 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        byte b2 = (byte) i5;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i13, keyRepeatDelay, c4, 852698796, false, str$$c, new Class[]{cls, cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i5] = mVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE2 == null) {
                        int i14 = i5;
                        byte b4 = (byte) i14;
                        byte b5 = (byte) (b4 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - KeyEvent.getDeadChar(i14, i14), View.MeasureSpec.makeMeasureSpec(i14, i14) + 19, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 4786), -1425669691, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i5 = 0;
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            if (i > 0) {
                mVar.c = i;
                char[] cArr3 = new char[i2];
                i4 = 0;
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i15 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i2 - i15, i15);
                int i16 = mVar.c;
                System.arraycopy(cArr3, i16, cArr2, 0, i2 - i16);
            } else {
                i4 = 0;
            }
            if (z) {
                char[] cArr4 = new char[i2];
                mVar.d = i4;
                while (true) {
                    int i17 = mVar.d;
                    if (i17 >= i2) {
                        break;
                    }
                    cArr4[i17] = cArr2[(i2 - i17) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 + 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 19 - Color.alpha(0), (char) (4787 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), -1425669691, false, $$c(b10, b11, (byte) (b11 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            String str2 = new String(cArr2);
            int i18 = $10 + 11;
            $11 = i18 % 128;
            if (i18 % 2 == 0) {
                throw null;
            }
            objArr[0] = str2;
        }

        static void init$0() {
            $$a = new byte[]{123, 37, 23, 109};
            $$b = 168;
        }

        public final /* synthetic */ Object invoke() {
            b = (d + 69) % 128;
            Boolean boolA = a();
            int i = b + 27;
            d = i % 128;
            if (i % 2 == 0) {
                return boolA;
            }
            throw null;
        }
    }

    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int c;
        private static long d;
        private static int f;
        private static char h;
        private static int i;
        private final int b;

        @NotNull
        private final Function0<Boolean> e;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r5, int r6, int r7) {
            /*
                int r6 = r6 * 3
                int r6 = r6 + 1
                int r7 = r7 * 4
                int r7 = 4 - r7
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.l.d.$$c
                int r5 = r5 + 102
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L15
                r4 = r5
                r5 = r6
                r3 = r2
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L23:
                r4 = r0[r7]
            L25:
                int r5 = r5 + r4
                int r7 = r7 + 1
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.l.d.$$e(int, int, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            f = 0;
            i = 1;
            c = -2108220368;
            d = -5063132714524906105L;
            a = 739601799;
            h = (char) 8809;
        }

        public d(@NotNull Function0<Boolean> function0) {
            Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
            this.e = function0;
            this.b = RecyclerView.n.FLAG_MOVED;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v119 */
        /* JADX WARN: Type inference failed for: r0v32 */
        /* JADX WARN: Type inference failed for: r0v33 */
        /* JADX WARN: Type inference failed for: r0v88 */
        /* JADX WARN: Type inference failed for: r0v92 */
        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] d(android.content.Context r31, int r32, int r33, int r34) {
            /*
                Method dump skipped, instruction units count: 1535
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.l.d.d(android.content.Context, int, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0169  */
        /* JADX WARN: Code duplicated, block: B:40:0x016a  */
        private static void g(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
            int i5;
            Throwable cause;
            int i10;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr = new char[i3];
            int i11 = 0;
            mVar.d = 0;
            while (true) {
                int i12 = mVar.d;
                if (i12 >= i3) {
                    break;
                }
                $11 = ($10 + 115) % 128;
                char c2 = charArray[i12];
                mVar.e = c2;
                char c3 = (char) (i4 + c2);
                cArr[i12] = c3;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(c);
                    objArr2[i11] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int iIndexOf = 1274 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11);
                        int scrollDefaultDelay = 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        char c4 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        i10 = 224540892;
                        byte b = (byte) i11;
                        byte b2 = b;
                        String str$$e = $$e(b, b2, b2);
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, scrollDefaultDelay, c4, 852698796, false, str$$e, new Class[]{cls, cls});
                    } else {
                        i10 = 224540892;
                    }
                    cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i11] = mVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                    if (objE2 == null) {
                        int iAxisFromString = 1160 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i11) + 20;
                        char cKeyCodeFromString = (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 4786);
                        byte b3 = (byte) ($$d & 11);
                        byte b4 = (byte) (b3 - 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, iLastIndexOf, cKeyCodeFromString, -1425669691, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i11 = 0;
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            if (i2 > 0) {
                mVar.c = i2;
                char[] cArr2 = new char[i3];
                i5 = 0;
                System.arraycopy(cArr, 0, cArr2, 0, i3);
                int i13 = mVar.c;
                System.arraycopy(cArr2, 0, cArr, i3 - i13, i13);
                int i14 = mVar.c;
                System.arraycopy(cArr2, i14, cArr, 0, i3 - i14);
            } else {
                i5 = 0;
            }
            if (z) {
                char[] cArr3 = new char[i3];
                mVar.d = i5;
                while (true) {
                    int i15 = mVar.d;
                    if (i15 >= i3) {
                        break;
                    }
                    $11 = ($10 + 29) % 128;
                    cArr3[i15] = cArr[(i3 - i15) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        int packedPositionChild = 1160 - ExpandableListView.getPackedPositionChild(0L);
                        int i16 = 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        char c5 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4786);
                        byte b5 = (byte) ($$d & 11);
                        byte b10 = (byte) (b5 - 2);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, i16, c5, -1425669691, false, $$e(b5, b10, b10), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                $10 = ($11 + 41) % 128;
                cArr = cArr3;
            }
            objArr[0] = new String(cArr);
        }

        static void init$0() {
            $$a = new byte[]{57, -58, 124, 45};
            $$b = 136;
        }

        static void init$1() {
            $$c = new byte[]{83, 27, 107, -117};
            $$d = 86;
        }

        private static void j(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            String str4 = ResidentOffersDataFactory.EMPTY_STRING;
            if (str3 != null) {
                $10 = ($11 + 123) % 128;
                charArray = str3.toCharArray();
                $11 = ($10 + 87) % 128;
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            if (str2 != null) {
                $10 = ($11 + 59) % 128;
                charArray2 = str2.toCharArray();
            } else {
                charArray2 = str2;
            }
            char[] cArr2 = charArray2;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr3 = new char[length];
            int length2 = charArray3.length;
            char[] cArr4 = new char[length2];
            int i3 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(charArray3, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            int i4 = 2;
            cArr4[2] = (char) (cArr4[2] + ((char) i2));
            int length3 = cArr2.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $10 = ($11 + 73) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(AndroidCharacter.getMirror('0') + 792, AndroidCharacter.getMirror('0') - ' ', (char) (59308 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b = (byte) i3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 18 - TextUtils.indexOf(str4, str4), (char) (ExpandableListView.getPackedPositionForGroup(i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i3) == 0L ? 0 : -1)), 1884845281, false, $$e((byte) 11, b, b), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i5 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i4] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i5);
                    objArr4[i3] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b2 = (byte) i3;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2138, (ViewConfiguration.getEdgeSlop() >> 16) + 20, (char) Color.red(i3), -668933860, false, $$e((byte) 10, b2, b2), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i10 = cArr3[iIntValue2] * 32718;
                    int i11 = i4;
                    Object[] objArr5 = new Object[i11];
                    objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                    objArr5[0] = Integer.valueOf(i10);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b3 = (byte) 0;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionGroup(0L) + 2040, 'D' - AndroidCharacter.getMirror('0'), (char) (ViewConfiguration.getTouchSlop() >> 8), 1325999519, false, $$e((byte) 19, b3, b3), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr3[iIntValue2] = c3;
                    int i12 = hVar.d;
                    cArr5[i12] = (char) (((((long) (c3 ^ cArr2[i12])) ^ (d ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) a) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) h) ^ (-5063132714524906105L)))));
                    hVar.d = i12 + 1;
                    i4 = i11;
                    str4 = str4;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr5);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void k(int r6, int r7, short r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 * 2
                int r8 = 3 - r8
                int r7 = r7 * 2
                int r7 = r7 + 1
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.l.d.$$a
                int r6 = r6 + 98
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r6
                r6 = r7
                r5 = r2
                goto L29
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r6
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r7) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L25:
                int r8 = r8 + 1
                r3 = r0[r8]
            L29:
                int r6 = r6 + r3
                r3 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.l.d.k(int, int, short, java.lang.Object[]):void");
        }

        @NotNull
        public final Function0<Boolean> a() {
            int i2 = f;
            int i3 = i2 + 107;
            i = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            Function0<Boolean> function0 = this.e;
            int i4 = i2 + 5;
            i = i4 % 128;
            if (i4 % 2 != 0) {
                return function0;
            }
            throw null;
        }

        public final int e() {
            int i2 = (i + 87) % 128;
            f = i2;
            int i3 = this.b;
            i = (i2 + 31) % 128;
            return i3;
        }

        public final boolean equals(@Nullable Object obj) {
            int i2 = f + 11;
            int i3 = i2 % 128;
            i = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                d dVar = (d) obj;
                return Intrinsics.areEqual(this.e, dVar.e) && this.b == dVar.b;
            }
            f = (i3 + 25) % 128;
            return false;
        }

        public final int hashCode() {
            int i2 = i + 71;
            f = i2 % 128;
            return i2 % 2 != 0 ? (this.e.hashCode() / 9) << Integer.hashCode(this.b) : (this.e.hashCode() * 31) + Integer.hashCode(this.b);
        }

        @NotNull
        public final String toString() throws Throwable {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            g((Process.myPid() >> 22) + 15, true, "ￅ\u0002\t\u0012\uffef\u0002\u0017\u0006\ufff0\u000f\u0002\u0003\u0003\u0012\uffdfￚ\u000b\f\u0006\u0011\u0006\u0001\u000b\f\u0000", 24 - ((byte) KeyEvent.getModifierMetaStateMask()), ExpandableListView.getPackedPositionGroup(0L) + 251, objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(this.e);
            Object[] objArr2 = new Object[1];
            j((-1518601159) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "\ue9f0簥℣咀\uf334⎅Ꭶ\uf75f\ue752䓳뎌䰦檞", (char) (40333 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), "㤨篼趥媝", objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(this.b);
            sb.append(')');
            String string = sb.toString();
            int i2 = f + 1;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }
    }

    static final class e extends Lambda implements Function0<KeyStore> {
        private static int a = 0;
        private static int e = 1;
        public static final e b = new e();
        private static int d = 1;
        private static int c = (d + 107) % 128;

        e() {
            super(0);
        }

        @NotNull
        private static KeyStore e() throws Throwable {
            int i = e;
            a = ((i & 75) + (i | 75)) % 128;
            a aVar = l.e;
            KeyStore keyStoreD = a.d();
            int i2 = a;
            int i3 = (i2 & 67) + (i2 | 67);
            e = i3 % 128;
            if (i3 % 2 != 0) {
                return keyStoreD;
            }
            throw null;
        }

        public final /* synthetic */ Object invoke() {
            int i = e + 83;
            a = i % 128;
            if (i % 2 == 0) {
                return e();
            }
            int i2 = 24 / 0;
            return e();
        }
    }

    private static String $$f(byte b2, byte b3, short s) {
        int i2 = 121 - s;
        int i3 = 3 - (b2 * 2);
        int i4 = b3 * 3;
        byte[] bArr = $$d;
        byte[] bArr2 = new byte[1 - i4];
        int i5 = 0 - i4;
        int i10 = -1;
        if (bArr == null) {
            i2 = i5 + i2;
        }
        while (true) {
            i10++;
            bArr2[i10] = (byte) i2;
            i3++;
            if (i10 == i5) {
                return new String(bArr2, 0);
            }
            i2 += bArr[i3];
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        o = 0;
        n = 1;
        k = 0;
        m = 1;
        a();
        Drawable.resolveOpacity(0, 0);
        SystemClock.uptimeMillis();
        e = new a((byte) 0);
        h = LazyKt.lazy(e.b);
        o = (n + 69) % 128;
    }

    public l(@NotNull SharedPreferences sharedPreferences) throws Throwable {
        Intrinsics.checkNotNullParameter(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = sharedPreferences;
        try {
            Object[] objArr = {l.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            Object obj = null;
            this.a = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(0, 0) + 704, (KeyEvent.getMaxKeyCode() >> 16) + 42, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 4769), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            List<d> listListOf = CollectionsKt.listOf(new d(b.c));
            this.d = listListOf;
            for (Object obj2 : listListOf) {
                if (((Boolean) ((d) obj2).a().invoke()).booleanValue()) {
                    obj = obj2;
                    break;
                }
            }
            d dVar = (d) obj;
            this.c = dVar != null ? dVar.e() : 16384;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static boolean a(@NotNull String str) {
        boolean zContainsAlias;
        int i2 = k + 53;
        m = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
                a.c().containsAlias(str);
                throw null;
            }
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            zContainsAlias = a.c().containsAlias(str);
            m = (k + 65) % 128;
            return zContainsAlias;
        } catch (KeyStoreException unused) {
            zContainsAlias = false;
        }
    }

    public static final /* synthetic */ Lazy b() {
        Lazy<KeyStore> lazy;
        int i2 = k + 79;
        int i3 = i2 % 128;
        m = i3;
        if (i2 % 2 == 0) {
            lazy = h;
            int i4 = 79 / 0;
        } else {
            lazy = h;
        }
        int i5 = i3 + 103;
        k = i5 % 128;
        if (i5 % 2 == 0) {
            return lazy;
        }
        throw null;
    }

    public static /* synthetic */ Object d(Object[] objArr, int i2, int i3, int i4, int i5, int i10, int i11) {
        int i12 = (~((~i5) | i2)) | (~(i2 | i3));
        int i13 = (~i2) | (~i3);
        int i14 = i12 | (~(i13 | i5));
        int i15 = (~i13) | i5;
        int i16 = ~(i3 | i5);
        int i17 = i5 + i2 + i10 + ((-417414852) * i11) + (1247522396 * i4);
        int i18 = i17 * i17;
        int i19 = (i5 * (-1219797419)) + 1526988800 + ((-1219797419) * i2) + (825712212 * i14) + ((-1651424424) * i15) + ((-825712212) * i16) + ((-2045509632) * i10) + ((-2135949312) * i11) + ((-953155584) * i4) + ((-430374912) * i18);
        int i20 = ((i5 * 184508743) - 476012450) + (i2 * 184508743) + (i14 * (-996)) + (i15 * 1992) + (i16 * 996) + (i10 * 184509739) + (i11 * (-953474796)) + (i4 * (-288057996)) + (i18 * (-839712768));
        return i19 + ((i20 * i20) * 1709113344) != 1 ? c(objArr) : b(objArr);
    }

    @NotNull
    private static Key e(@NotNull String str) throws Throwable {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        r(832689973 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), "蓪䛘䪱팪", "ፑᬲꤊ", (char) (61746 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "㖋ꇗ㈱헱", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        q(15 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((Process.getThreadPriority(0) + 20) >> 6), 59 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr2);
        KeyGenerator keyGenerator = KeyGenerator.getInstance(strIntern, ((String) objArr2[0]).intern());
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 3);
        Object[] objArr3 = new Object[1];
        r(Color.green(0) - 2019837826, "蓪䛘䪱팪", "\udfd0獢\uf413", (char) (3029 - (ViewConfiguration.getTapTimeout() >> 16)), "绿鮸햇⠋", objArr3);
        KeyGenParameterSpec.Builder blockModes = builder.setBlockModes(((String) objArr3[0]).intern());
        Object[] objArr4 = new Object[1];
        r((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "蓪䛘䪱팪", "ࠎ⾩ㅦ镮뵮ᨯ\ue6c6㘒婷Ṕ䅚ᝏ", (char) (ViewConfiguration.getWindowTouchSlop() >> 8), "㉢趸韼⑾", objArr4);
        keyGenerator.init(blockModes.setEncryptionPaddings(((String) objArr4[0]).intern()).setUserAuthenticationRequired(false).setRandomizedEncryptionRequired(false).setKeySize(128).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, ResidentOffersDataFactory.EMPTY_STRING);
        int i2 = m + 59;
        k = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
        }
        return secretKeyGenerateKey;
    }

    static void init$0() {
        $$d = new byte[]{94, 7, -74, -45};
        $$e = 212;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0174  */
    /* JADX WARN: Code duplicated, block: B:36:0x0175  */
    private static void q(int i2, char c, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c2;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(g[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i4 = -171558535;
                    byte b3 = b2;
                    c2 = 1;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(0, 0, 0) + 16778433, (ViewConfiguration.getFadingEdgeLength() >> 16) + 19, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1794125508, false, $$f(b2, b3, (byte) (b3 | 11)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c2 = 1;
                }
                Long l2 = (Long) ((Method) objE).invoke(null, objArr2);
                l2.longValue();
                long j2 = i5;
                long j3 = i;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c);
                objArr3[2] = Long.valueOf(j3);
                objArr3[c2] = Long.valueOf(j2);
                objArr3[0] = l2;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int i10 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2099;
                    int iResolveSize = 19 - View.resolveSize(0, 0);
                    char capsMode = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 60986);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    String str$$f = $$f(b4, b5, (byte) (b5 | 10));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i10, iResolveSize, capsMode, -386512572, false, str$$f, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c2] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.red(0) + 2386, 17 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 43) % 128;
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            $10 = ($11 + 23) % 128;
            cArr[i11] = (char) jArr[i11];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - KeyEvent.getDeadChar(0, 0), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 17, (char) (4679 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
        }
    }

    private static void r(int i2, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char c2;
        int i3 = 2;
        Object obj = null;
        if (str3 != null) {
            int i4 = $10 + 7;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str3.toCharArray();
                throw null;
            }
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i5 = 0;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $10 = ($11 + 11) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i5) + 840, 17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (59308 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    c2 = 1;
                    byte b2 = (byte) i5;
                    byte b3 = b2;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 1199, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 17, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 1884845281, false, $$f(b2, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                } else {
                    c2 = 1;
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i10 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[c2] = Integer.valueOf(i10);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int i11 = i5;
                    byte b4 = (byte) i11;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i11), 20 - (ExpandableListView.getPackedPositionForGroup(i11) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i11) == 0L ? 0 : -1)), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), -668933860, false, $$f(b4, b5, (byte) (b5 | 9)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr2[iIntValue2] * 32718;
                char c3 = cArr3[iIntValue];
                int i13 = i3;
                Object[] objArr5 = new Object[i13];
                objArr5[c2] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 1325999519, false, $$f(b10, b11, b11), new Class[]{cls, cls});
                }
                obj = null;
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i14 = hVar.d;
                cArr4[i14] = (char) (((((long) (c4 ^ charArray2[i14])) ^ (f ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) j) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) l) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                $10 = ($11 + 89) % 128;
                i3 = i13;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr4);
        $10 = ($11 + 7) % 128;
        objArr[0] = str4;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.s
    public final void c() throws Throwable {
        s.c[] cVarArrValues;
        int length;
        int i2 = k + 125;
        m = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                cVarArrValues = s.c.values();
                length = cVarArrValues.length;
            } else {
                cVarArrValues = s.c.values();
                length = cVarArrValues.length;
            }
            int i3 = 0;
            while (i3 < length) {
                d(new Object[]{this, cVarArrValues[i3].name()}, 269945883, (int) Runtime.getRuntime().totalMemory(), Process.myUid(), -269945882, Process.myUid(), (int) Runtime.getRuntime().freeMemory());
                i3++;
                m = (k + 45) % 128;
            }
            SharedPreferences.Editor editorEdit = this.b.edit();
            Object[] objArr = new Object[1];
            r((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1818599472, "蓪䛘䪱팪", "骇涋ᢧ亂蕟屷ꁭ烎쨇思뒴", (char) (ViewConfiguration.getEdgeSlop() >> 16), "톴驟ₓ蔶", objArr);
            editorEdit.remove(((String) objArr[0]).intern()).commit();
        } catch (Exception e2) {
            InternalErrorCode internalErrorCode = InternalErrorCode.INTERNAL_ERROR;
            Object[] objArr2 = new Object[1];
            r((-16777216) - Color.rgb(0, 0, 0), "蓪䛘䪱팪", "曁綇팬㳘鑑砬勏汈\u0602ꊁﰊ⤪࠱瑒笈艪쀺幻♰꿮⥝⒂酀㙌\ua4caᯎ뤔幙१궖祔⭌\ue97a㟧銠㠈Ꙟ\ue852愗\udfe1퇑\ua97fೠ\uf580켰䏆㻽\u245d", (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), "뻟ļ燮汸", objArr2);
            throw new ApiException(internalErrorCode, e2, ((String) objArr2[0]).intern(), MobileKeysApiAdditionalErrorCode.REMOVE_FAILED);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.s
    @NotNull
    public final String b(@Nullable String str) throws Throwable {
        k = (m + 101) % 128;
        try {
            String strName = s.c.b(str, s.c.d).e().name();
            d(new Object[]{this, strName}, 269945883, (int) Runtime.getRuntime().totalMemory(), Process.myUid(), -269945882, Process.myUid(), (int) Runtime.getRuntime().freeMemory());
            d(strName);
            m = (k + 111) % 128;
            return strName;
        } catch (Exception e2) {
            InternalErrorCode internalErrorCode = InternalErrorCode.INTERNAL_ERROR;
            Object[] objArr = new Object[1];
            q(24 - View.getDefaultSize(0, 0), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 60459), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 35, objArr);
            throw new ApiException(internalErrorCode, e2, ((String) objArr[0]).intern(), MobileKeysApiAdditionalErrorCode.CREATE_KEY_FAILED);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.s
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.q.e d(@NotNull byte[] bArr, @Nullable String str) throws Throwable {
        m = (k + 75) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            String strName = s.c.b(str, s.c.d).name();
            com.assaabloy.mobilekeys.api.internal.q.e eVar = (com.assaabloy.mobilekeys.api.internal.q.e) d(new Object[]{this, bArr, d(strName), strName}, -773089831, new Random().nextInt(), (int) SystemClock.uptimeMillis(), 773089831, (int) Thread.currentThread().getId(), (int) Process.getElapsedCpuTime());
            k = (m + 77) % 128;
            return eVar;
        } catch (Exception e2) {
            InternalErrorCode internalErrorCode = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
            Object[] objArr = new Object[1];
            q(34 - (ViewConfiguration.getTouchSlop() >> 8), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr);
            throw new ApiException(internalErrorCode, e2, ((String) objArr[0]).intern(), MobileKeysApiAdditionalErrorCode.ENCRYPT_ALIAS_FAILED);
        }
    }

    static void a() {
        g = new char[]{62597, 55771, 44632, 31940, 16706, 6138, 58421, 51960, 40804, 28066, 12828, 158, 54540, 48020, 34852, 24228, 8999, 61930, 50725, 43865, 31171, 20047, 7301, 57705, 47080, 33915, 27367, 16231, 3551, 53783, 41089, 29965, 23426, 10281, 6319, 13809, 17010, 37102, 44392, 64464, 2079, 9938, 29518, 33160, 56880, 60584, 14624, 22445, 25603, 45723, 53081, 7566, 10766, 18277, 38333, 41583, 61674, 3407, 62594, 55764, 44629, 31962, 16712, 6135, 58481, 51911, 40814, 28155, 12842, 132, 54528, 48020, 34872, 17977, 27491, 7405, 52784, 62452, 42307, 22228, 30740, 11678, 57114, 32896, 45604, 26558, 2367, 14998, 60502, 62703, 55706, 44637, 31949, 16713, 6137, 58465, 51940, 40753, 62629, 55771, 44632, 31940, 16722, 6124, 58480, 51884, 40808, 28142, 12822, 131, 54534, 48008, 34874, 24308, 8992, 61886, 50739, 43869, 31190, 20035};
        i = 7051232183651916218L;
        f = 7680441862608251245L;
        j = 739601799;
        l = (char) 28039;
    }

    private static /* synthetic */ Object b(Object[] objArr) throws Throwable {
        l lVar = (l) objArr[0];
        String str = (String) objArr[1];
        int i2 = k + 93;
        m = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
                if (a(str)) {
                    int i3 = m + 13;
                    k = i3 % 128;
                    if (i3 % 2 != 0) {
                        a.c().deleteEntry(str);
                        int i4 = 58 / 0;
                        return null;
                    }
                    a.c().deleteEntry(str);
                    return null;
                }
                return null;
            }
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            a(str);
            throw null;
        } catch (KeyStoreException e2) {
            Log4KeysLogger log4KeysLogger = lVar.a;
            Object[] objArr2 = new Object[1];
            r(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "蓪䛘䪱팪", "㫓\uf3ff刃岿붠憾梹壪鹺惫啜㤷唇ﾹ䘵\ue2a9ཤ샣蓮\uda63", (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "嫀対꒩艸", objArr2);
            log4KeysLogger.warn(((String) objArr2[0]).intern(), (Throwable) e2);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.s
    @NotNull
    public final byte[] d(@NotNull com.assaabloy.mobilekeys.api.internal.q.e eVar) throws Throwable {
        k = (m + 121) % 128;
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            String str = (String) com.assaabloy.mobilekeys.api.internal.q.e.b(-1351764305, new Object[]{eVar}, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(), (int) Runtime.getRuntime().totalMemory(), Process.myUid(), 1351764305);
            Intrinsics.checkNotNullExpressionValue(str, ResidentOffersDataFactory.EMPTY_STRING);
            Key keyD = d(str);
            byte[] bArr = (byte[]) com.assaabloy.mobilekeys.api.internal.q.e.b(-2117353304, new Object[]{eVar}, new Random().nextInt(), Thread.activeCount(), (int) Runtime.getRuntime().maxMemory(), Thread.currentThread().getPriority(), 2117353307);
            Intrinsics.checkNotNullExpressionValue(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            byte[] bArrC = eVar.c();
            Intrinsics.checkNotNullExpressionValue(bArrC, ResidentOffersDataFactory.EMPTY_STRING);
            byte[] bArrC2 = c(bArr, keyD, bArrC);
            k = (m + 113) % 128;
            return bArrC2;
        } catch (Exception e2) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e2, (MobileKeysApiAdditionalErrorCode) null);
        }
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        String strIntern;
        l lVar = (l) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        Key key = (Key) objArr[2];
        String str = (String) objArr[3];
        try {
            Cipher cipherE = e();
            cipherE.init(1, key);
            Intrinsics.checkNotNullExpressionValue(cipherE, ResidentOffersDataFactory.EMPTY_STRING);
            return new com.assaabloy.mobilekeys.api.internal.q.e(lVar.c(cipherE, bArr), cipherE.getIV(), str);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        } catch (InvalidKeyException e3) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            q(17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 45752), (-16777143) - Color.rgb(0, 0, 0), objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(str);
            Object[] objArr3 = new Object[1];
            r((-723187199) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), "蓪䛘䪱팪", "枥啅ﲒ縁龃㰝\uf384", (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), "Ɋ\ue50a䃔㙫", objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(key.getAlgorithm());
            Object[] objArr4 = new Object[1];
            r(ExpandableListView.getPackedPositionType(0L) + 2131335569, "蓪䛘䪱팪", "쥴⽴ᷡ穊曏碟ᐎ谅䒱", (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "酃ঙ⽿ධ", objArr4);
            sb.append(((String) objArr4[0]).intern());
            sb.append(key.getFormat());
            Object[] objArr5 = new Object[1];
            q(View.resolveSizeAndState(0, 0, 0) + 9, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 88 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr5);
            sb.append(((String) objArr5[0]).intern());
            byte[] encoded = key.getEncoded();
            if (encoded == null || (strIntern = Integer.valueOf(encoded.length).toString()) == null) {
                Object[] objArr6 = new Object[1];
                r(311246105 - ((Process.getThreadPriority(0) + 20) >> 6), "蓪䛘䪱팪", "⤋", (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 26731), "ᥩ贽欒\u2d68", objArr6);
                strIntern = ((String) objArr6[0]).intern();
                k = (m + 39) % 128;
            }
            sb.append(strIntern);
            throw new RuntimeException(sb.toString(), e3);
        } catch (GeneralSecurityException e4) {
            throw new RuntimeException(e4);
        }
    }

    private static Cipher e() throws Throwable {
        m = (k + 81) % 128;
        Object[] objArr = new Object[1];
        r(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1, "蓪䛘䪱팪", "鹳去邙욖\uf7f4궚鳮뾿굓荸Ⴧ\uf531鷧\ue530钂\uedd0\ud8e2\uf654呴궀", (char) (ViewConfiguration.getLongPressTimeout() >> 16), "퉫\ue692Ꮡ\ud94c", objArr);
        Cipher cipher = Cipher.getInstance(((String) objArr[0]).intern());
        int i2 = m + 25;
        k = i2 % 128;
        if (i2 % 2 == 0) {
            return cipher;
        }
        throw null;
    }

    @NotNull
    private static Key d(@NotNull String str) throws Throwable {
        m = (k + 65) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Key key = a.c().getKey(str, null);
        if (key == null || !a.c().containsAlias(str)) {
            key = e(str);
        }
        int i2 = m + 71;
        k = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return key;
    }

    private final com.assaabloy.mobilekeys.api.internal.q.e e(byte[] bArr, Key key, String str) {
        return (com.assaabloy.mobilekeys.api.internal.q.e) d(new Object[]{this, bArr, key, str}, -773089831, new Random().nextInt(), (int) SystemClock.uptimeMillis(), 773089831, (int) Thread.currentThread().getId(), (int) Process.getElapsedCpuTime());
    }

    private final byte[] c(byte[] bArr, Key key, byte[] bArr2) throws Throwable {
        try {
            Cipher cipherE = e();
            cipherE.init(2, key, new IvParameterSpec(bArr2));
            Intrinsics.checkNotNullExpressionValue(cipherE, ResidentOffersDataFactory.EMPTY_STRING);
            byte[] bArrC = c(cipherE, bArr);
            m = (k + 25) % 128;
            return bArrC;
        } catch (IOException e2) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e2, (MobileKeysApiAdditionalErrorCode) null);
        } catch (GeneralSecurityException e3) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e3, (MobileKeysApiAdditionalErrorCode) null);
        }
    }

    private final byte[] c(Cipher cipher, byte[] bArr) throws Throwable {
        CipherOutputStream cipherOutputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CipherOutputStream cipherOutputStream2 = new CipherOutputStream(byteArrayOutputStream, cipher);
            try {
                ByteStreamsKt.copyTo(byteArrayInputStream, cipherOutputStream2, this.c);
                byteArrayInputStream.close();
                cipherOutputStream2.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, ResidentOffersDataFactory.EMPTY_STRING);
                m = (k + 117) % 128;
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                cipherOutputStream = cipherOutputStream2;
                if (cipherOutputStream != null) {
                    try {
                        cipherOutputStream.close();
                    } catch (IOException e2) {
                        Log4KeysLogger log4KeysLogger = this.a;
                        Object[] objArr = new Object[1];
                        q(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 22, (char) KeyEvent.getDeadChar(0, 0), 97 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr);
                        log4KeysLogger.error(((String) objArr[0]).intern(), (Throwable) e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private void c(@NotNull String str) {
        d(new Object[]{this, str}, 269945883, (int) Runtime.getRuntime().totalMemory(), Process.myUid(), -269945882, Process.myUid(), (int) Runtime.getRuntime().freeMemory());
    }
}
