package com.assaabloy.seos.c.c;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.crypto.EccPublicKeyBc;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import com.e.b.s;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;

/* JADX INFO: loaded from: classes13.dex */
public interface a {
    public static final a e = new a() { // from class: com.assaabloy.seos.c.c.a.3
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final byte[] $$d = null;
        private static final int $$e = 0;
        private static final int $$f = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static char b;
        private static int c;
        private static int[] h;
        private static int i;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$g(int r5, short r6, short r7) {
            /*
                int r5 = r5 * 2
                int r5 = r5 + 4
                byte[] r0 = com.assaabloy.seos.c.c.a.AnonymousClass3.$$c
                int r7 = r7 * 2
                int r1 = 1 - r7
                int r6 = r6 + 66
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L17
                r6 = r5
                r3 = r7
                r4 = r2
                goto L2a
            L17:
                r3 = r6
                r6 = r5
                r5 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L28
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L28:
                r3 = r0[r6]
            L2a:
                int r5 = r5 + r3
                int r6 = r6 + 1
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.a.AnonymousClass3.$$g(int, short, short):java.lang.String");
        }

        static {
            init$2();
            $10 = 0;
            $11 = 1;
            init$1();
            init$0();
            j = 0;
            i = 1;
            a();
            a = -5063132714524906105L;
            c = 739601799;
            b = (char) 8548;
        }

        private static void f(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
            if (str2 != null) {
                charArray = str2.toCharArray();
                $10 = ($11 + 81) % 128;
            } else {
                charArray = str2;
            }
            char[] cArr = charArray;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            com.e.b.h hVar = new com.e.b.h();
            int length = charArray2.length;
            char[] cArr2 = new char[length];
            int length2 = charArray3.length;
            char[] cArr3 = new char[length2];
            int i3 = 0;
            System.arraycopy(charArray2, 0, cArr2, 0, length);
            System.arraycopy(charArray3, 0, cArr3, 0, length2);
            cArr2[0] = (char) (cArr2[0] ^ c2);
            int i4 = 2;
            cArr3[2] = (char) (cArr3[2] + ((char) i2));
            int length3 = cArr.length;
            char[] cArr4 = new char[length3];
            hVar.d = 0;
            $11 = ($10 + 77) % 128;
            while (hVar.d < length3) {
                $11 = ($10 + 91) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 839, 15 - ExpandableListView.getPackedPositionChild(0L), (char) (59308 - (CdmaCellLocation.convertQuartSecToDecDegrees(i3) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i3) == 0.0d ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(i3) + 1199, 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 1884845281, false, $$g(b2, (byte) (b2 | 47), b2), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i5 = cArr2[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i4] = Integer.valueOf(cArr3[iIntValue]);
                    objArr4[1] = Integer.valueOf(i5);
                    objArr4[i3] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b3 = (byte) i3;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 2138, (ViewConfiguration.getJumpTapTimeout() >> 16) + 20, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), -668933860, false, $$g(b3, (byte) (b3 | 46), b3), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i10 = cArr2[iIntValue2] * 32718;
                    int i11 = i4;
                    Object[] objArr5 = new Object[i11];
                    objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                    objArr5[i3] = Integer.valueOf(i10);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b4 = (byte) i3;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1)) + 19, (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), 1325999519, false, $$g(b4, (byte) (b4 | 55), b4), new Class[]{cls, cls});
                    }
                    cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr2[iIntValue2] = c3;
                    int i12 = hVar.d;
                    cArr4[i12] = (char) (((((long) (c3 ^ cArr[i12])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                    hVar.d = i12 + 1;
                    i4 = i11;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr4);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(byte r6, int r7, int r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 2
                int r7 = r7 + 4
                byte[] r0 = com.assaabloy.seos.c.c.a.AnonymousClass3.$$a
                int r8 = r8 * 3
                int r1 = 1 - r8
                int r6 = r6 + 97
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L18
                r6 = r8
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2f
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L26:
                int r3 = r3 + 1
                r4 = r0[r7]
                r5 = r0
                r0 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L2f:
                int r6 = r6 + r7
                int r7 = r0 + 1
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.a.AnonymousClass3.g(byte, int, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{10, -106, 126, 55};
            $$b = 205;
        }

        static void init$1() {
            $$d = new byte[]{34, -4, 47, 77, -18, -4, 57, -57, -24, -6, 12, -6, -7, -16, -9, -16, 69, -69, -8, 7, -13, -9, 1, -12, 0, SeosApduFactory.INS_FS_OPS, 0, 63, -59, -18, -4, -6, -8, -5, 58, -59, 47, -61, 49, -58, -18, -4, 57, -57, -24, -6, 12, -6, -7, -16, -9, -16, 69, -69, -8, 7, -13, -9, 1, -12, 0, SeosApduFactory.INS_FS_OPS, 0, 63, -57, -21, 1, 53, -58, -16, 1, 49, -58, 46, -60, 48, -60, 48, -60, 58, -69};
            $$e = 50;
        }

        static void init$2() {
            $$c = new byte[]{60, 109, -67, SeosApduFactory.INS_GET_DATA};
            $$f = 168;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001e  */
        /* JADX WARN: Code duplicated, block: B:8:0x0016  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001e -> B:11:0x0022). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001e
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void k(int r5, short r6, short r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 + 4
                byte[] r0 = com.assaabloy.seos.c.c.a.AnonymousClass3.$$d
                int r1 = r6 + 1
                int r7 = r7 + 98
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L10
                r4 = r6
                r3 = r2
                goto L22
            L10:
                r3 = r2
            L11:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r6) goto L1e
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L1e:
                int r3 = r3 + 1
                r4 = r0[r5]
            L22:
                int r4 = -r4
                int r7 = r7 + r4
                int r5 = r5 + 1
                int r7 = r7 + (-6)
                goto L11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.a.AnonymousClass3.k(int, short, short, java.lang.Object[]):void");
        }

        private static void l(int[] iArr, int i2, Object[] objArr) throws Throwable {
            n nVar = new n();
            char[] cArr = new char[4];
            int i3 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr2 = h;
            int i4 = 451735595;
            Class cls = Integer.TYPE;
            int i5 = 0;
            if (iArr2 != null) {
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                int i10 = 0;
                while (i10 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                        if (objE == null) {
                            int mirror = 2265 - AndroidCharacter.getMirror('0');
                            int iCombineMeasuredStates = 20 - View.combineMeasuredStates(i5, i5);
                            char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5);
                            byte b2 = (byte) i5;
                            byte b3 = (byte) (b2 + 2);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(mirror, iCombineMeasuredStates, cIndexOf, -1131886286, false, $$g(b2, b3, (byte) (b3 - 2)), new Class[]{cls});
                        }
                        iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i10++;
                        i4 = i4;
                        i3 = i3;
                        i5 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr2 = iArr3;
            }
            int i11 = i3;
            int i12 = i4;
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = h;
            if (iArr5 != null) {
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i13 = 0;
                while (i13 < length3) {
                    Object[] objArr3 = {Integer.valueOf(iArr5[i13])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - (ViewConfiguration.getWindowTouchSlop() >> 8), View.MeasureSpec.makeMeasureSpec(0, 0) + 20, (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), -1131886286, false, $$g(b4, b5, (byte) (b5 - 2)), new Class[]{cls});
                    }
                    iArr6[i13] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i13++;
                    cArr = cArr;
                    iArr5 = iArr5;
                }
                iArr5 = iArr6;
            }
            char[] cArr3 = cArr;
            char c2 = 0;
            System.arraycopy(iArr5, 0, iArr4, 0, length2);
            nVar.d = 0;
            while (true) {
                int i14 = nVar.d;
                if (i14 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i2);
                    return;
                }
                int i15 = iArr[i14];
                char c3 = (char) (i15 >> 16);
                cArr3[c2] = c3;
                char c4 = (char) i15;
                char c5 = 1;
                cArr3[1] = c4;
                char c10 = (char) (iArr[i14 + 1] >> 16);
                cArr3[i11] = c10;
                char c11 = (char) iArr[i14 + 1];
                cArr3[3] = c11;
                nVar.e = (c3 << 16) + c4;
                nVar.b = (c10 << 16) + c11;
                n.a(iArr4);
                int i16 = 0;
                while (i16 < 16) {
                    int i17 = nVar.e ^ iArr4[i16];
                    nVar.e = i17;
                    int iD = n.d(i17);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i11] = nVar;
                    objArr4[c5] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - View.getDefaultSize(0, 0), KeyEvent.normalizeMetaState(0) + 18, (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), -1545368315, false, $$g(b10, b11, b11), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i16++;
                    c5 = c5;
                }
                char c12 = c5;
                int i18 = nVar.e;
                int i19 = nVar.b;
                nVar.e = i19;
                nVar.b = i18;
                int i20 = i18 ^ iArr4[16];
                nVar.b = i20;
                int i21 = i19 ^ iArr4[17];
                nVar.e = i21;
                cArr3[0] = (char) (i21 >>> 16);
                cArr3[c12] = (char) i21;
                cArr3[i11] = (char) (i20 >>> 16);
                cArr3[3] = (char) i20;
                n.a(iArr4);
                int i22 = nVar.d;
                cArr2[i22 * 2] = cArr3[0];
                cArr2[(i22 * 2) + 1] = cArr3[c12];
                cArr2[(i22 * 2) + 2] = cArr3[i11];
                cArr2[(i22 * 2) + 3] = cArr3[3];
                int i23 = i11;
                Object[] objArr5 = new Object[i23];
                objArr5[c12] = nVar;
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = (byte) (b12 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getWindowTouchSlop() >> 8) + 18, (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), -898472669, false, $$g(b12, b13, (byte) (b13 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i11 = i23;
                c2 = 0;
            }
        }

        @Override // com.assaabloy.seos.c.c.a
        public final EccPublicKey a(byte[] bArr) {
            ECDomainParameters eCDomainParameters = com.assaabloy.seos.c.a.b.c;
            EccPublicKeyBc eccPublicKeyBc = new EccPublicKeyBc(new ECPublicKeyParameters(eCDomainParameters.getCurve().decodePoint(bArr), eCDomainParameters));
            j = (i + 37) % 128;
            return eccPublicKeyBc;
        }

        @Override // com.assaabloy.seos.c.c.a
        public final SymmetricKey c(byte[] bArr) {
            com.assaabloy.seos.c.a.j jVar = new com.assaabloy.seos.c.a.j(bArr);
            i = (j + 65) % 128;
            return jVar;
        }

        @Override // com.assaabloy.seos.c.c.a
        public final SymmetricKey e(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
            SymmetricKeyBc symmetricKeyBc = new SymmetricKeyBc(encryptionAlgorithm, bArr);
            j = (i + 25) % 128;
            return symmetricKeyBc;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0269  */
        /* JADX WARN: Code duplicated, block: B:28:0x026b  */
        @Override // com.assaabloy.seos.c.c.a
        public final EccPrivateKey e(byte[] bArr) throws Throwable {
            int i2;
            Object[] objArr;
            Long lValueOf;
            Object objE;
            int fadingEdgeLength;
            String str;
            Class[] clsArr;
            int i3;
            boolean z;
            int i4;
            char c2;
            Object[] objArr2;
            int i5;
            Object[] objArr3;
            Object[] objArr4;
            Object[] objArr5;
            i = (j + 83) % 128;
            Object[] objArr6 = new Object[1];
            f(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1, "\u0000\u0000\u0000\u0000", "癌ﳻ柚鷐\u1cfc癒ⵙ쬣䬥眸頍礝\uf64e같灝ڒ粭킊冢̇븽뽆", (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), "鼢恪\udf1c꩒", objArr6);
            String strIntern = ((String) objArr6[0]).intern();
            Object[] objArr7 = new Object[1];
            f((-758858536) - (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u0000\u0000\u0000\u0000", "㼍刼器왒䎆䧭\uf661渚\uf595꽨舓彩돩▝\ud8ae", (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 34557), "\ud86f쒼\ufdd2劆", objArr7);
            String strIntern2 = ((String) objArr7[0]).intern();
            Object[] objArr8 = new Object[1];
            f(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1, "\u0000\u0000\u0000\u0000", "꜆羄칃℆켞斯ꃟས\u0e71䅪㸺伎늊뜰ᤷ婸", (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 9154), "닻\uf40e썘젣", objArr8);
            String strIntern3 = ((String) objArr8[0]).intern();
            Object[] objArr9 = new Object[1];
            f(Color.green(0), "\u0000\u0000\u0000\u0000", "ۑ\uf23a䜰옼\uf085귡䅲\ue4a3扊折◴㫮╋\ufaf0ﻢ甞", (char) (View.MeasureSpec.getMode(0) + 39483), "뽲휄㮝꒚", objArr9);
            String strIntern4 = ((String) objArr9[0]).intern();
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
            if (objE2 == null) {
                int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1105;
                int longPressTimeout = 18 - (ViewConfiguration.getLongPressTimeout() >> 16);
                char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr10 = new Object[1];
                g(b2, b3, b3, objArr10);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, longPressTimeout, deadChar, -335408735, false, (String) objArr10[0], null);
            }
            long j2 = ((Field) objE2).getLong(null);
            Class cls = Integer.TYPE;
            if (j2 == -1 || j2 + 1911 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                i2 = 2;
                Object[] objArr11 = new Object[1];
                f(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "°\ue671꾰Փ籾僧廋뙗̅숪\uaad1撵⢙\ued44㢒\uddf2耻\u0e76捥\uea85ᡮ汐컃捯㐒믠", (char) (View.MeasureSpec.getMode(0) + 3969), "\uf6c8૽臍阏", objArr11);
                Class<?> cls2 = Class.forName(((String) objArr11[0]).intern());
                Object[] objArr12 = new Object[1];
                f(1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "\u0000\u0000\u0000\u0000", "ꅃ\u0081있뛻䌮巎\uf6da狐\uea1f쵚뤉摚쨶锎လ⋂伨鋃", (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 908), "氃\ue7f4貉䰃", objArr12);
                Context applicationContext = (Context) cls2.getMethod(((String) objArr12[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        int i10 = j + 97;
                        i = i10 % 128;
                        if (i10 % 2 == 0) {
                            int i11 = 17 / 0;
                            if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                applicationContext = applicationContext.getApplicationContext();
                            } else {
                                applicationContext = null;
                            }
                        } else if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                j = (i + 11) % 128;
                try {
                    Object[] objArr13 = {applicationContext, Integer.valueOf(iIntValue), 0, -791245826};
                    byte[] bArr2 = $$d;
                    byte b4 = bArr2[r11];
                    Object[] objArr14 = new Object[1];
                    k(b4, (byte) (b4 | 36), bArr2[22], objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    byte b5 = bArr2[r11];
                    Object[] objArr15 = new Object[1];
                    k((byte) 36, b5, (byte) (b5 + 2), objArr15);
                    String str2 = (String) objArr15[0];
                    Object[] objArr16 = new Object[1];
                    l(new int[]{-900964294, 370102034, -1007242762, 839243520, -1137518921, -271933398, 2066595055, -1619252744, 900816812, -1738906433, -1851172271, 555992628}, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 23, objArr16);
                    objArr = (Object[]) cls3.getMethod(str2, Class.forName((String) objArr16[0]), cls, cls, cls).invoke(null, objArr13);
                    if (applicationContext != null) {
                        int i12 = j + 119;
                        i = i12 % 128;
                        try {
                            if (i12 % 2 == 0) {
                                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE3 == null) {
                                    int i13 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1104;
                                    int iResolveSize = View.resolveSize(0, 0) + 18;
                                    char cResolveOpacity = (char) (3186 - Drawable.resolveOpacity(0, 0));
                                    byte b10 = (byte) 3;
                                    byte b11 = (byte) (b10 - 3);
                                    Object[] objArr17 = new Object[1];
                                    g(b10, b11, b11, objArr17);
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i13, iResolveSize, cResolveOpacity, -319531486, false, (String) objArr17[0], null);
                                }
                                ((Field) objE3).set(null, objArr);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue());
                                objE = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE == null) {
                                    int iLastIndexOf = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                    fadingEdgeLength = 17 - ((byte) KeyEvent.getModifierMetaStateMask());
                                    char cArgb = (char) (3186 - Color.argb(0, 0, 0, 0));
                                    byte b12 = (byte) 0;
                                    byte b13 = b12;
                                    Object[] objArr18 = new Object[1];
                                    g(b12, b13, b13, objArr18);
                                    str = (String) objArr18[0];
                                    clsArr = null;
                                    i3 = -335408735;
                                    z = false;
                                    i4 = iLastIndexOf;
                                    c2 = cArgb;
                                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i4, fadingEdgeLength, c2, i3, z, str, clsArr);
                                }
                            } else {
                                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE4 == null) {
                                    int i14 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                                    int defaultSize = 18 - View.getDefaultSize(0, 0);
                                    char tapTimeout = (char) (3186 - (ViewConfiguration.getTapTimeout() >> 16));
                                    byte b14 = (byte) 3;
                                    byte b15 = (byte) (b14 - 3);
                                    Object[] objArr19 = new Object[1];
                                    g(b14, b15, b15, objArr19);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i14, defaultSize, tapTimeout, -319531486, false, (String) objArr19[0], null);
                                }
                                ((Field) objE4).set(null, objArr);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE = com.assaabloy.mobilekeys.api.internal.e.e(r9);
                                if (objE == null) {
                                    int iResolveSize2 = View.resolveSize(0, 0) + 1105;
                                    fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 18;
                                    char cIndexOf = (char) (3186 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING));
                                    byte b16 = (byte) 0;
                                    byte b17 = b16;
                                    Object[] objArr20 = new Object[1];
                                    g(b16, b17, b17, objArr20);
                                    str = (String) objArr20[0];
                                    clsArr = null;
                                    i3 = -335408735;
                                    z = false;
                                    i4 = iResolveSize2;
                                    c2 = cIndexOf;
                                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i4, fadingEdgeLength, c2, i3, z, str, clsArr);
                                }
                            }
                            ((Field) objE).set(null, lValueOf);
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    }
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            } else {
                i = (j + 9) % 128;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE5 == null) {
                    int iResolveOpacity = 1105 - Drawable.resolveOpacity(0, 0);
                    int iIndexOf = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    char doubleTapTimeout = (char) (3186 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                    byte b18 = (byte) 3;
                    i2 = 2;
                    byte b19 = (byte) (b18 - 3);
                    Object[] objArr21 = new Object[1];
                    g(b18, b19, b19, objArr21);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, iIndexOf, doubleTapTimeout, -319531486, false, (String) objArr21[0], null);
                } else {
                    i2 = 2;
                }
                Object[] objArr22 = (Object[]) ((Field) objE5).get(null);
                objArr = new Object[4];
                objArr[0] = new int[]{i};
                objArr[1] = new int[]{i};
                objArr[r12] = new int[1];
                int i15 = ((int[]) objArr22[0])[0];
                int i16 = ((int[]) objArr22[1])[0];
                objArr[i2] = (String) objArr22[i2];
                int iUptimeMillis = (int) SystemClock.uptimeMillis();
                int i17 = (((1680895958 + ((~((-541971) | iUptimeMillis)) * 623)) + (((~iUptimeMillis) | 139952128) * (-623))) + (((~(iUptimeMillis | 433561801)) | ((~((-294151644) | iUptimeMillis)) | 541970)) * 623)) - 791245826;
                int i18 = (i17 << 13) ^ i17;
                int i19 = i18 ^ (i18 >>> 17);
                ((int[]) objArr[3])[0] = i19 ^ (i19 << 5);
            }
            int i20 = ((int[]) objArr[1])[0];
            int i21 = ((int[]) objArr[0])[0];
            if (i21 != i20) {
                throw new RuntimeException(String.valueOf(i21));
            }
            Object[] objArr23 = new Object[4];
            objArr23[0] = new int[]{i};
            objArr23[1] = new int[]{i};
            objArr23[3] = new int[1];
            int i22 = ((int[]) objArr[3])[0];
            int i23 = ((int[]) objArr[0])[0];
            int i24 = ((int[]) objArr[1])[0];
            objArr23[i2] = (String) objArr[i2];
            int iIdentityHashCode = System.identityHashCode(this);
            int i25 = ~iIdentityHashCode;
            int i26 = (~(116775047 | i25)) | (-922083248) | (~(844488492 | i25));
            int i27 = i22 + 517907916 + (((~(iIdentityHashCode | (-39180293))) | i26) * 590) + (i26 * (-1180)) + (((~((-844488493) | i25)) | (~(i25 | (-116775048)))) * 590);
            int i28 = (i27 << 13) ^ i27;
            int i29 = i28 ^ (i28 >>> 17);
            ((int[]) objArr23[3])[0] = i29 ^ (i29 << 5);
            i = (j + 1) % 128;
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE6 == null) {
                int iAlpha = Color.alpha(0) + 1105;
                int i30 = 19 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                char jumpTapTimeout = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 3186);
                byte b20 = (byte) i2;
                byte b21 = (byte) (b20 - 2);
                Object[] objArr24 = new Object[1];
                g(b20, b21, b21, objArr24);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, i30, jumpTapTimeout, -320442717, false, (String) objArr24[0], null);
            }
            long j3 = ((Field) objE6).getLong(null);
            char c3 = 6;
            if (j3 == -1 || j3 + 1900 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object[] objArr25 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1149941710};
                Object[] objArr26 = new Object[1];
                f(ViewConfiguration.getEdgeSlop() >> 16, "\u0000\u0000\u0000\u0000", "\uf475尟㏰먔\ufff1隣膰䁅ꑚ\ue33e⺟⳻왊㋙簸ᔤ莾遗ꛁ䭵낙楲⽳祃\ue137\ue525昍公೨픾䐈\ueeee鮓ꊝ⃐꜖դ냜", (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "硢瓧퀗囋", objArr26);
                Class<?> cls4 = Class.forName(((String) objArr26[0]).intern());
                byte b22 = $$d[r11];
                Object[] objArr27 = new Object[1];
                k((byte) 36, b22, b22, objArr27);
                objArr2 = (Object[]) cls4.getMethod((String) objArr27[0], cls, cls).invoke(null, objArr25);
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE7 == null) {
                    int defaultSize2 = View.getDefaultSize(0, 0) + 1105;
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18;
                    char edgeSlop = (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 3186);
                    byte b23 = (byte) 0;
                    Object[] objArr28 = new Object[1];
                    g((byte) ($$b & 58), b23, b23, objArr28);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize2, maximumFlingVelocity, edgeSlop, -323822119, false, (String) objArr28[0], null);
                }
                ((Field) objE7).set(null, objArr2);
                try {
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE8 == null) {
                        int maximumDrawingCacheSize2 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int iMakeMeasureSpec = 18 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        char mirror = (char) (AndroidCharacter.getMirror('0') + 3138);
                        byte b24 = (byte) 2;
                        byte b25 = (byte) (b24 - 2);
                        Object[] objArr29 = new Object[1];
                        g(b24, b25, b25, objArr29);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize2, iMakeMeasureSpec, mirror, -320442717, false, (String) objArr29[0], null);
                    }
                    ((Field) objE8).set(null, lValueOf2);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            } else {
                j = (i + 29) % 128;
                Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE9 == null) {
                    int iIndexOf2 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int i31 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 19;
                    char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                    byte b26 = (byte) 0;
                    Object[] objArr30 = new Object[1];
                    g((byte) ($$b & 58), b26, b26, objArr30);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, i31, threadPriority, -323822119, false, (String) objArr30[0], null);
                }
                Object[] objArr31 = (Object[]) ((Field) objE9).get(null);
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i32 = ((int[]) objArr31[0])[0];
                int i33 = ((int[]) objArr31[1])[0];
                String str3 = (String) objArr31[2];
                int iIdentityHashCode2 = System.identityHashCode(this);
                int i34 = (-973939732) + ((~(719323038 | iIdentityHashCode2)) * (-301)) + (((~((-546526983) | iIdentityHashCode2)) | (~((~iIdentityHashCode2) | 181186462))) * (-301)) + (((~(iIdentityHashCode2 | (-181186463))) | (-546526983)) * 301) + 1149941710;
                int i35 = (i34 << 13) ^ i34;
                int i36 = i35 ^ (i35 >>> 17);
                ((int[]) objArr2[3])[0] = i36 ^ (i36 << 5);
                c3 = 6;
            }
            int i37 = ((int[]) objArr2[1])[0];
            int i38 = ((int[]) objArr2[0])[0];
            if (i38 == i37) {
                Object[] objArr32 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i39 = ((int[]) objArr2[3])[0];
                int i40 = ((int[]) objArr2[0])[0];
                int i41 = ((int[]) objArr2[1])[0];
                String str4 = (String) objArr2[2];
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i42 = i39 + 827558558 + (((~((-738206534) | (~iFreeMemory))) | 10493088) * (-591)) + ((iFreeMemory | (-738206534)) * 591);
                int i43 = (i42 << 13) ^ i42;
                int i44 = i43 ^ (i43 >>> 17);
                ((int[]) objArr32[3])[0] = i44 ^ (i44 << 5);
                i5 = 0;
            } else {
                new ArrayList().add((String) objArr2[2]);
                int[] iArr = new int[i38];
                int i45 = i38 - 1;
                iArr[i45] = 1;
                Toast.makeText((Context) null, iArr[((i38 * i45) % 2) - 1], 1).show();
                Object[] objArr33 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i46 = ((int[]) objArr2[3])[0];
                int i47 = ((int[]) objArr2[0])[0];
                int i48 = ((int[]) objArr2[1])[0];
                String str5 = (String) objArr2[2];
                int iIdentityHashCode3 = System.identityHashCode(this);
                int i49 = ~iIdentityHashCode3;
                int i50 = (~((-449302538) | i49)) | 172474368;
                int i51 = ~(iIdentityHashCode3 | (-1582739));
                int i52 = i46 + (-1980605950) + ((i50 | i51) * (-713)) + (i51 * 1426) + ((~((-278410908) | i49)) * 713);
                int i53 = (i52 << 13) ^ i52;
                int i54 = i53 ^ (i53 >>> 17);
                i5 = 0;
                ((int[]) objArr33[3])[0] = i54 ^ (i54 << 5);
            }
            Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
            if (objE10 == null) {
                int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1105;
                int offsetBefore = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i5);
                char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                byte b27 = (byte) ($$b & 3);
                byte b28 = (byte) (b27 - 1);
                Object[] objArr34 = new Object[1];
                g(b27, b28, b28, objArr34);
                objE10 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout2, offsetBefore, packedPositionGroup, -334464736, false, (String) objArr34[0], null);
            }
            long j4 = ((Field) objE10).getLong(null);
            if (j4 == -1 || j4 + 1880 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object[] objArr35 = new Object[1];
                f(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "°\ue671꾰Փ籾僧廋뙗̅숪\uaad1撵⢙\ued44㢒\uddf2耻\u0e76捥\uea85ᡮ汐컃捯㐒믠", (char) (3969 - Color.green(0)), "\uf6c8૽臍阏", objArr35);
                Class<?> cls5 = Class.forName(((String) objArr35[0]).intern());
                Object[] objArr36 = new Object[1];
                f(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u0000\u0000\u0000\u0000", "ꅃ\u0081있뛻䌮巎\uf6da狐\uea1f쵚뤉摚쨶锎လ⋂伨鋃", (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 908), "氃\ue7f4貉䰃", objArr36);
                Context applicationContext2 = (Context) cls5.getMethod(((String) objArr36[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
                }
                Object[] objArr37 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 410219310};
                byte b29 = (byte) 36;
                byte[] bArr3 = $$d;
                Object[] objArr38 = new Object[1];
                k(b29, (byte) (b29 + 5), bArr3[22], objArr38);
                Class<?> cls6 = Class.forName((String) objArr38[0]);
                Object[] objArr39 = new Object[1];
                k(bArr3[3], bArr3[24], bArr3[22], objArr39);
                String str6 = (String) objArr39[0];
                Object[] objArr40 = new Object[1];
                l(new int[]{-900964294, 370102034, -1007242762, 839243520, -1137518921, -271933398, 2066595055, -1619252744, 900816812, -1738906433, -1851172271, 555992628}, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 22, objArr40);
                objArr3 = (Object[]) cls6.getMethod(str6, Class.forName((String) objArr40[0]), cls, cls).invoke(null, objArr37);
                if (applicationContext2 != null) {
                    Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE11 == null) {
                        int iIndexOf3 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        int iCombineMeasuredStates = 18 - View.combineMeasuredStates(0, 0);
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
                        byte length = (byte) $$a.length;
                        byte b30 = (byte) (length - 4);
                        Object[] objArr41 = new Object[1];
                        g(length, b30, b30, objArr41);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, iCombineMeasuredStates, cLastIndexOf, -319111259, false, (String) objArr41[0], null);
                    }
                    ((Field) objE11).set(null, objArr3);
                    try {
                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE12 == null) {
                            int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 1105;
                            int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                            char bitsPerPixel = (char) (3185 - ImageFormat.getBitsPerPixel(0));
                            byte b31 = (byte) ($$b & 3);
                            byte b32 = (byte) (b31 - 1);
                            Object[] objArr42 = new Object[1];
                            g(b31, b32, b32, objArr42);
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, iIndexOf4, bitsPerPixel, -334464736, false, (String) objArr42[0], null);
                        }
                        ((Field) objE12).set(null, lValueOf3);
                    } catch (Exception unused3) {
                        throw new RuntimeException();
                    }
                }
            } else {
                Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE13 == null) {
                    int gidForName = 1104 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int iIndexOf5 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    char c4 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 3185);
                    byte length2 = (byte) $$a.length;
                    byte b33 = (byte) (length2 - 4);
                    Object[] objArr43 = new Object[1];
                    g(length2, b33, b33, objArr43);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, iIndexOf5, c4, -319111259, false, (String) objArr43[0], null);
                }
                Object[] objArr44 = (Object[]) ((Field) objE13).get(null);
                objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i55 = ((int[]) objArr44[0])[0];
                int i56 = ((int[]) objArr44[1])[0];
                String str7 = (String) objArr44[2];
                int iIdentityHashCode4 = System.identityHashCode(this);
                int i57 = ~iIdentityHashCode4;
                int i58 = 290918400 + (((~(532039650 | i57)) | 636928) * (-1188));
                int i59 = (~(iIdentityHashCode4 | (-532039651))) | 636928;
                int i60 = ~(195673794 | i57);
                int i61 = i58 + ((i59 | i60) * 594) + (((~((-532039651) | i57)) | 337002784 | i60) * 594) + 410219310;
                int i62 = (i61 << 13) ^ i61;
                int i63 = i62 ^ (i62 >>> 17);
                ((int[]) objArr3[3])[0] = i63 ^ (i63 << 5);
            }
            if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
                throw null;
            }
            Object[] objArr45 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i64 = ((int[]) objArr3[3])[0];
            int i65 = ((int[]) objArr3[0])[0];
            int i66 = ((int[]) objArr3[1])[0];
            String str8 = (String) objArr3[2];
            int iIdentityHashCode5 = System.identityHashCode(this);
            int i67 = ~iIdentityHashCode5;
            int i68 = i64 + 1752089220 + (((~((-365869073) | i67)) | 360712208 | (~((-361844373) | i67))) * (-1136)) + (((~((-365869073) | iIdentityHashCode5)) | (~((-361844373) | iIdentityHashCode5)) | (~(367001236 | i67))) * (-568)) + (((~(iIdentityHashCode5 | (-360712209))) | (~(i67 | 361844372)) | (~(365869072 | i67))) * 568);
            int i69 = (i68 << 13) ^ i68;
            int i70 = i69 ^ (i69 >>> 17);
            ((int[]) objArr45[3])[0] = i70 ^ (i70 << 5);
            Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
            if (objE14 == null) {
                int iArgb = Color.argb(0, 0, 0, 0) + 1293;
                int deadChar2 = KeyEvent.getDeadChar(0, 0) + 19;
                char c5 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                byte length3 = (byte) $$a.length;
                byte b34 = (byte) (length3 - 4);
                Object[] objArr46 = new Object[1];
                g(length3, b34, b34, objArr46);
                objE14 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, deadChar2, c5, 844058451, false, (String) objArr46[0], null);
            }
            long j5 = ((Field) objE14).getLong(null);
            if (j5 == -1 || j5 + 1920 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                try {
                    Object[] objArr47 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1384808743};
                    Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE15 == null) {
                        int iBlue = 1293 - Color.blue(0);
                        int iArgb2 = 19 - Color.argb(0, 0, 0, 0);
                        char c10 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1);
                        byte b35 = (byte) ($$b & 3);
                        byte b36 = (byte) (b35 - 1);
                        Object[] objArr48 = new Object[1];
                        g(b35, b36, b36, objArr48);
                        objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, iArgb2, c10, -753260241, false, (String) objArr48[0], new Class[]{cls, cls});
                    }
                    objArr4 = (Object[]) ((Method) objE15).invoke(null, objArr47);
                    Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE16 == null) {
                        int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                        int size = 19 - View.MeasureSpec.getSize(0);
                        char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                        byte b37 = (byte) 0;
                        byte b38 = b37;
                        Object[] objArr49 = new Object[1];
                        g(b37, b38, b38, objArr49);
                        objE16 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, size, absoluteGravity, 899096927, false, (String) objArr49[0], null);
                    }
                    ((Field) objE16).set(null, objArr4);
                    try {
                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE17 == null) {
                            int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1293;
                            int iMyPid = (Process.myPid() >> 22) + 19;
                            char cLastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                            byte length4 = (byte) $$a.length;
                            byte b39 = (byte) (length4 - 4);
                            Object[] objArr50 = new Object[1];
                            g(length4, b39, b39, objArr50);
                            objE17 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity2, iMyPid, cLastIndexOf2, 844058451, false, (String) objArr50[0], null);
                        }
                        ((Field) objE17).set(null, lValueOf4);
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                } catch (Throwable th3) {
                    Throwable cause2 = th3.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                    throw th3;
                }
            } else {
                j = (i + 37) % 128;
                Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE18 == null) {
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1293;
                    int i71 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                    char defaultSize3 = (char) View.getDefaultSize(0, 0);
                    byte b40 = (byte) 0;
                    byte b41 = b40;
                    Object[] objArr51 = new Object[1];
                    g(b40, b41, b41, objArr51);
                    objE18 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, i71, defaultSize3, 899096927, false, (String) objArr51[0], null);
                }
                Object[] objArr52 = (Object[]) ((Field) objE18).get(null);
                objArr4 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i72 = ((int[]) objArr52[0])[0];
                int i73 = ((int[]) objArr52[1])[0];
                int iMyPid2 = Process.myPid();
                int i74 = (((-1666750278) + (((~((-562589276) | iMyPid2)) | 20930065) * (-366))) + (((~(iMyPid2 | (-545267787))) | 3608576) * 366)) - 1384808743;
                int i75 = (i74 << 13) ^ i74;
                int i76 = i75 ^ (i75 >>> 17);
                ((int[]) objArr4[2])[0] = i76 ^ (i76 << 5);
            }
            Object obj = objArr4[1];
            int i77 = ((int[]) obj)[0];
            Object obj2 = objArr4[0];
            int i78 = ((int[]) obj2)[0];
            if (i78 == i77) {
                j = (i + 125) % 128;
                Object[] objArr53 = {new int[1], new int[1], new int[1]};
                int i79 = ((int[]) objArr4[2])[0];
                int i80 = ((int[]) obj2)[0];
                int i81 = ((int[]) obj)[0];
                ((int[]) objArr53[0])[0] = i80;
                ((int[]) objArr53[1])[0] = i81;
                int iIdentityHashCode6 = System.identityHashCode(this);
                int i82 = i79 + ((((-1468639156) + (((~((-168352291) | iIdentityHashCode6)) | (-415167051)) * (-948))) + ((~((~iIdentityHashCode6) | (-134795779))) * (-948))) - 1746803252);
                int i83 = (i82 << 13) ^ i82;
                int i84 = i83 ^ (i83 >>> 17);
                ((int[]) objArr53[2])[0] = i84 ^ (i84 << 5);
            } else {
                Toast.makeText((Context) null, i78 / (((i78 - 1) * i78) % 2), 0).show();
                Object[] objArr54 = {new int[1], new int[1], new int[1]};
                int i85 = ((int[]) objArr4[2])[0];
                int i86 = ((int[]) objArr4[0])[0];
                int i87 = ((int[]) objArr4[1])[0];
                ((int[]) objArr54[0])[0] = i86;
                ((int[]) objArr54[1])[0] = i87;
                int iMyPid3 = Process.myPid();
                int i88 = ~((-604492306) | iMyPid3);
                int i89 = ~iMyPid3;
                int i90 = i85 + 616638540 + ((i88 | (~(669515709 | i89))) * 920) + (((~((-648542746) | i89)) | 604492305) * 920) + (((~(iMyPid3 | 669515709)) | (~((-604492306) | i89)) | (~((-44050441) | iMyPid3))) * 920);
                int i91 = (i90 << 13) ^ i90;
                int i92 = i91 ^ (i91 >>> 17);
                ((int[]) objArr54[2])[0] = i92 ^ (i92 << 5);
            }
            Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE19 == null) {
                int edgeSlop2 = 1217 - (ViewConfiguration.getEdgeSlop() >> 16);
                int pressedStateDuration = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                byte b42 = (byte) 0;
                byte b43 = b42;
                Object[] objArr55 = new Object[1];
                g(b42, b43, b43, objArr55);
                objE19 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop2, pressedStateDuration, cMakeMeasureSpec, 1663354293, false, (String) objArr55[0], null);
            }
            long j10 = ((Field) objE19).getLong(null);
            if (j10 == -1 || j10 + 2050 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object[] objArr56 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 970801744};
                Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE20 == null) {
                    int i93 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1217;
                    int iIndexOf6 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                    char deadChar3 = (char) KeyEvent.getDeadChar(0, 0);
                    byte b44 = (byte) ($$b & 3);
                    byte b45 = (byte) (b44 - 1);
                    Object[] objArr57 = new Object[1];
                    g(b44, b45, b45, objArr57);
                    objE20 = com.assaabloy.mobilekeys.api.internal.e.a(i93, iIndexOf6, deadChar3, -1463968880, false, (String) objArr57[0], new Class[]{cls, cls, cls});
                }
                objArr5 = (Object[]) ((Method) objE20).invoke(null, objArr56);
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE21 == null) {
                    int packedPositionChild = 1216 - ExpandableListView.getPackedPositionChild(0L);
                    int i94 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18;
                    char cResolveOpacity2 = (char) Drawable.resolveOpacity(0, 0);
                    byte length5 = (byte) $$a.length;
                    byte b46 = (byte) (length5 - 4);
                    Object[] objArr58 = new Object[1];
                    g(length5, b46, b46, objArr58);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, i94, cResolveOpacity2, 1662870441, false, (String) objArr58[0], null);
                }
                ((Field) objE21).set(null, objArr5);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE22 == null) {
                        int maximumFlingVelocity3 = 1217 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        int i95 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte b47 = (byte) 0;
                        byte b48 = b47;
                        Object[] objArr59 = new Object[1];
                        g(b47, b48, b48, objArr59);
                        objE22 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity3, i95, keyRepeatTimeout, 1663354293, false, (String) objArr59[0], null);
                    }
                    ((Field) objE22).set(null, lValueOf5);
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            } else {
                i = (j + 87) % 128;
                Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE23 == null) {
                    int bitsPerPixel2 = ImageFormat.getBitsPerPixel(0) + 1218;
                    int iNormalizeMetaState = 19 - KeyEvent.normalizeMetaState(0);
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    byte length6 = (byte) $$a.length;
                    byte b49 = (byte) (length6 - 4);
                    Object[] objArr60 = new Object[1];
                    g(length6, b49, b49, objArr60);
                    objE23 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel2, iNormalizeMetaState, cCombineMeasuredStates, 1662870441, false, (String) objArr60[0], null);
                }
                Object[] objArr61 = (Object[]) ((Field) objE23).get(null);
                objArr5 = new Object[10];
                objArr5[4] = new int[]{i};
                objArr5[8] = new int[]{i};
                objArr5[9] = new int[1];
                int i96 = ((int[]) objArr61[4])[0];
                int i97 = ((int[]) objArr61[8])[0];
                String str9 = (String) objArr61[5];
                String str10 = (String) objArr61[3];
                String str11 = (String) objArr61[7];
                String str12 = (String) objArr61[1];
                String str13 = (String) objArr61[0];
                String str14 = (String) objArr61[c3];
                String str15 = (String) objArr61[2];
                objArr5[5] = str9;
                objArr5[3] = str10;
                objArr5[7] = str11;
                objArr5[1] = str12;
                objArr5[0] = str13;
                objArr5[c3] = str14;
                objArr5[2] = str15;
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i98 = (-1089866478) + (((-202547718) | (~iMaxMemory)) * (-490)) + (((~(iMaxMemory | (-785558062))) | 583010344) * 490) + 377676212;
                int i99 = (i98 << 13) ^ i98;
                int i100 = i99 ^ (i99 >>> 17);
                ((int[]) objArr5[9])[0] = i100 ^ (i100 << 5);
            }
            if (((int[]) objArr5[4])[0] != ((int[]) objArr5[8])[0]) {
                ArrayList arrayList = new ArrayList();
                arrayList.add((String) objArr5[5]);
                arrayList.add((String) objArr5[3]);
                arrayList.add((String) objArr5[7]);
                arrayList.add((String) objArr5[1]);
                arrayList.add((String) objArr5[0]);
                arrayList.add((String) objArr5[c3]);
                arrayList.add((String) objArr5[2]);
                throw null;
            }
            Object[] objArr62 = new Object[10];
            objArr62[4] = new int[]{i};
            objArr62[8] = new int[]{i};
            objArr62[9] = new int[1];
            int i101 = ((int[]) objArr5[9])[0];
            int i102 = ((int[]) objArr5[4])[0];
            int i103 = ((int[]) objArr5[8])[0];
            String str16 = (String) objArr5[5];
            String str17 = (String) objArr5[3];
            String str18 = (String) objArr5[7];
            String str19 = (String) objArr5[1];
            String str20 = (String) objArr5[0];
            String str21 = (String) objArr5[c3];
            String str22 = (String) objArr5[2];
            objArr62[5] = str16;
            objArr62[3] = str17;
            objArr62[7] = str18;
            objArr62[1] = str19;
            objArr62[0] = str20;
            objArr62[c3] = str21;
            objArr62[2] = str22;
            int iIdentityHashCode7 = System.identityHashCode(this);
            int i104 = ~((-102661) | iIdentityHashCode7);
            int i105 = ~iIdentityHashCode7;
            int i106 = i101 + (-2073035438) + ((i104 | (~((-33818161) | i105))) * 920) + (((~((-954448207) | i105)) | 102660) * 920) + (((~(iIdentityHashCode7 | (-33818161))) | (~((-102661) | i105)) | (~((-954345547) | iIdentityHashCode7))) * 920);
            int i107 = (i106 << 13) ^ i106;
            int i108 = i107 ^ (i107 >>> 17);
            ((int[]) objArr62[9])[0] = i108 ^ (i108 << 5);
            return new com.assaabloy.seos.c.a.b(bArr);
        }

        static void a() {
            h = new int[]{-2096677983, -1440801918, 111843366, 1564659538, -23601504, 2021937372, -226381433, 1709889602, 1817022834, 82566899, 1583289999, -1453519351, 249057318, -182034109, -1761089671, 1135049822, -1466744256, 1793558976};
        }

        @Override // com.assaabloy.seos.c.c.a
        public final EccKeyPair e() {
            ECKeyPairGenerator eCKeyPairGenerator = new ECKeyPairGenerator();
            eCKeyPairGenerator.init(new ECKeyGenerationParameters(com.assaabloy.seos.c.a.b.c, com.assaabloy.seos.c.j.l.b));
            AsymmetricCipherKeyPair asymmetricCipherKeyPairGenerateKeyPair = eCKeyPairGenerator.generateKeyPair();
            com.assaabloy.seos.c.a.e eVar = new com.assaabloy.seos.c.a.e(new EccPublicKeyBc(asymmetricCipherKeyPairGenerateKeyPair.getPublic()), new com.assaabloy.seos.c.a.b(asymmetricCipherKeyPairGenerateKeyPair.getPrivate()));
            int i2 = j + 39;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                return eVar;
            }
            throw null;
        }
    };
    public static final a d = new a() { // from class: com.assaabloy.seos.c.c.a.1
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final byte[] $$d = null;
        private static final int $$e = 0;
        private static final int $$f = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static int f;
        private static int h;
        private static char[] i;
        private static char j;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$g(short r6, short r7, short r8) {
            /*
                int r6 = r6 + 4
                byte[] r0 = com.assaabloy.seos.c.c.a.AnonymousClass1.$$c
                int r7 = r7 * 4
                int r1 = 1 - r7
                int r8 = 120 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L15
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2c
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r6 = r6 + 1
                if (r3 != r7) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L23:
                r4 = r0[r6]
                int r3 = r3 + 1
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2c:
                int r8 = -r8
                int r8 = r8 + r0
                r0 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.a.AnonymousClass1.$$g(short, short, short):java.lang.String");
        }

        static {
            init$2();
            $10 = 0;
            $11 = 1;
            init$1();
            init$0();
            f = 0;
            h = 1;
            a();
            c = (char) 25827;
            a = (char) 2622;
            b = (char) 51848;
            j = (char) 19593;
        }

        private static void g(String str, int i2, Object[] objArr) throws Throwable {
            int i3 = $11 + 75;
            $10 = i3 % 128;
            int i4 = 2;
            if (i3 % 2 != 0) {
                throw null;
            }
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr = new char[charArray.length];
            int i5 = 0;
            kVar.c = 0;
            char[] cArr2 = new char[2];
            while (true) {
                int i10 = kVar.c;
                if (i10 >= charArray.length) {
                    int i11 = i5;
                    objArr[i11] = new String(cArr, i11, i2);
                    return;
                }
                $10 = ($11 + 61) % 128;
                cArr2[i5] = charArray[i10];
                char c2 = 1;
                cArr2[1] = charArray[i10 + 1];
                int i12 = 58224;
                int i13 = i5;
                while (i13 < 16) {
                    $10 = ($11 + 37) % 128;
                    char c3 = cArr2[c2];
                    char c4 = cArr2[i5];
                    char c5 = c2;
                    int i14 = (c4 + i12) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i15 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(j);
                        objArr2[i4] = Integer.valueOf(i15);
                        objArr2[c5] = Integer.valueOf(i14);
                        objArr2[i5] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            int windowTouchSlop = 2001 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                            int iGreen = 19 - Color.green(i5);
                            char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 36921);
                            byte b2 = (byte) ($$c[i4] + 1);
                            byte b3 = (byte) (b2 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, iGreen, touchSlop, -1173732311, false, $$g(b2, b3, (byte) (b3 | 6)), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr2[c5] = cCharValue;
                        char c10 = cArr2[i5];
                        int i16 = (cCharValue + i12) ^ ((cCharValue << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                        int i17 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(a);
                        objArr3[i4] = Integer.valueOf(i17);
                        objArr3[c5] = Integer.valueOf(i16);
                        objArr3[i5] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 2001;
                            int i18 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                            char maxKeyCode = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 36921);
                            byte b4 = (byte) ($$c[i4] + 1);
                            byte b5 = (byte) (b4 + 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, i18, maxKeyCode, -1173732311, false, $$g(b4, b5, (byte) (b5 | 6)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[i5] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i12 -= 40503;
                        i13++;
                        c2 = c5;
                        i5 = i5;
                        i4 = i4;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i19 = i4;
                int i20 = i5;
                char c11 = c2;
                int i21 = kVar.c;
                cArr[i21] = cArr2[i20];
                cArr[i21 + 1] = cArr2[c11];
                i4 = i19;
                Object[] objArr4 = new Object[i4];
                objArr4[c11] = kVar;
                objArr4[i20] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - ExpandableListView.getPackedPositionType(0L), 15 - ImageFormat.getBitsPerPixel(i20), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 52120), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i5 = i20;
            }
        }

        static void init$0() {
            $$a = new byte[]{42, 76, SeosApduFactory.INS_SELECT_ADF, -56};
            $$b = 204;
        }

        static void init$1() {
            $$d = new byte[]{24, -63, -23, 94, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 64, 10, 11, -10, 18, 1, -8, 16, -57, 74, 6, -14, 24, -6, 15, 6, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 75, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 74, -9, 15, 9, SeosApduFactory.INS_RESPONSE, 58, -48, 57, -47, 77, -77, 67, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 57, 15, -2, -50, 57, -47, 69, -69, 70};
            $$e = 174;
        }

        static void init$2() {
            $$c = new byte[]{91, -36, -2, 23};
            $$f = 136;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void k(short r5, short r6, byte r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 * 2
                int r0 = 1 - r5
                int r6 = r6 * 2
                int r6 = r6 + 4
                byte[] r1 = com.assaabloy.seos.c.c.a.AnonymousClass1.$$a
                int r7 = 105 - r7
                byte[] r0 = new byte[r0]
                r2 = 0
                int r5 = 0 - r5
                if (r1 != 0) goto L16
                r4 = r5
                r3 = r2
                goto L28
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r5) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                r8[r2] = r5
                return
            L24:
                int r3 = r3 + 1
                r4 = r1[r6]
            L28:
                int r4 = -r4
                int r7 = r7 + r4
                int r6 = r6 + 1
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.a.AnonymousClass1.k(short, short, byte, java.lang.Object[]):void");
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void l(short r6, short r7, byte r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 + 4
                int r6 = 101 - r6
                byte[] r0 = com.assaabloy.seos.c.c.a.AnonymousClass1.$$d
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L11
                r3 = r7
                r6 = r8
                r4 = r2
                goto L26
            L11:
                r3 = r8
                r8 = r6
                r6 = r3
                r3 = r2
            L15:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L24:
                r3 = r0[r6]
            L26:
                int r8 = r8 + r3
                int r8 = r8 + (-5)
                int r6 = r6 + 1
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.c.a.AnonymousClass1.l(short, short, byte, java.lang.Object[]):void");
        }

        private static void m(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
            int i2;
            long j2;
            int i3;
            int i4;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i5 = 0;
            int i10 = iArr[0];
            byte b2 = 1;
            int i11 = iArr[1];
            int i12 = iArr[2];
            int i13 = iArr[3];
            char[] cArr = i;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                j2 = 0;
                int length = cArr.length;
                char[] cArr2 = new char[length];
                i2 = 2;
                int i14 = 0;
                while (i14 < length) {
                    try {
                        byte b3 = b2;
                        Object[] objArr2 = {Integer.valueOf(cArr[i14])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            i4 = i5;
                            int iBlue = Color.blue(i4) + 1934;
                            int mode = View.MeasureSpec.getMode(i4) + 20;
                            char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                            byte b4 = (byte) ($$c[2] + 1);
                            byte b5 = (byte) (b4 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, mode, packedPositionGroup, -1365535612, false, $$g(b4, b5, b5), new Class[]{cls});
                        } else {
                            i4 = i5;
                        }
                        cArr2[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i14++;
                        b2 = b3;
                        i5 = i4;
                        bArr = bArr;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr = cArr2;
            } else {
                i2 = 2;
                j2 = 0;
            }
            byte[] bArr2 = bArr;
            int i15 = i5;
            byte b10 = b2;
            char[] cArr3 = new char[i11];
            System.arraycopy(cArr, i10, cArr3, i15, i11);
            if (bArr2 != null) {
                char[] cArr4 = new char[i11];
                sVar.e = i15;
                char c2 = 0;
                while (true) {
                    int i16 = sVar.e;
                    if (i16 >= i11) {
                        break;
                    }
                    byte b11 = b10;
                    if (bArr2[i16] == b11) {
                        char c3 = cArr3[i16];
                        Object[] objArr3 = new Object[i2];
                        objArr3[b11] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1659;
                            int i17 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1));
                            char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                            byte b12 = $$c[2];
                            byte b13 = (byte) (b12 + 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, i17, cIndexOf, 1956421081, false, $$g(b13, (byte) (b13 + 1), (byte) (-b12)), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE3 == null) {
                            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1621;
                            int size = 18 - View.MeasureSpec.getSize(0);
                            char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                            byte b14 = (byte) ($$c[2] + 1);
                            byte b15 = (byte) (b14 + 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, size, pressedStateDuration, -1206098790, false, $$g(b14, b15, (byte) (b15 + 3)), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                    c2 = cArr4[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - Gravity.getAbsoluteGravity(0, 0), (Process.myPid() >> 22) + 55, (char) (1 - (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1))), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    i2 = 2;
                    b10 = 1;
                }
                cArr3 = cArr4;
            }
            if (i13 > 0) {
                char[] cArr5 = new char[i11];
                i3 = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i11);
                int i18 = i11 - i13;
                System.arraycopy(cArr5, 0, cArr3, i18, i13);
                System.arraycopy(cArr5, i13, cArr3, 0, i18);
            } else {
                i3 = 0;
            }
            if (z) {
                char[] cArr6 = new char[i11];
                sVar.e = i3;
                while (true) {
                    int i19 = sVar.e;
                    if (i19 >= i11) {
                        break;
                    }
                    cArr6[i19] = cArr3[(i11 - i19) - 1];
                    sVar.e = i19 + 1;
                }
                cArr3 = cArr6;
            }
            if (i12 > 0) {
                sVar.e = 0;
                while (true) {
                    int i20 = sVar.e;
                    if (i20 >= i11) {
                        break;
                    }
                    cArr3[i20] = (char) (cArr3[i20] - iArr[2]);
                    sVar.e = i20 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        @Override // com.assaabloy.seos.c.c.a
        public final EccPublicKey a(byte[] bArr) {
            com.assaabloy.seos.c.a.e.a aVar = new com.assaabloy.seos.c.a.e.a(bArr);
            int i2 = f + 5;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                return aVar;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.c.a
        public final SymmetricKey c(byte[] bArr) throws Throwable {
            EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
            Object[] objArr = new Object[1];
            g("\udc58뎳Ṍ邁\uf412ᄆ㡐\uf3d3", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 8, objArr);
            com.assaabloy.seos.c.a.e.c cVar = new com.assaabloy.seos.c.a.e.c(encryptionAlgorithm, ((String) objArr[0]).intern(), bArr);
            int i2 = h + 105;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                return cVar;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.c.a
        public final SymmetricKey e(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
            com.assaabloy.seos.c.a.e.c cVar = new com.assaabloy.seos.c.a.e.c(encryptionAlgorithm, bArr);
            h = (f + 69) % 128;
            return cVar;
        }

        static void a() {
            i = new char[]{31690, 31644, 31641, 31617, 31649, 31688, 31657, 31646, 31617, 31644, 31646, 31622, 31642, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31672, 31641, 31646};
        }

        @Override // com.assaabloy.seos.c.c.a
        public final EccPrivateKey e(byte[] bArr) {
            com.assaabloy.seos.c.a.e.d dVar = new com.assaabloy.seos.c.a.e.d(bArr);
            int i2 = h + 103;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                return dVar;
            }
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:107:0x09fc  */
        /* JADX WARN: Code duplicated, block: B:111:0x0a7f  */
        /* JADX WARN: Code duplicated, block: B:116:0x0ad3  */
        /* JADX WARN: Code duplicated, block: B:120:0x0b1d  */
        /* JADX WARN: Code duplicated, block: B:122:0x0b86  */
        /* JADX WARN: Code duplicated, block: B:131:0x0c94  */
        /* JADX WARN: Code duplicated, block: B:133:0x0cd2  */
        /* JADX WARN: Code duplicated, block: B:135:0x0cd6  */
        /* JADX WARN: Code duplicated, block: B:139:0x0ce2  */
        /* JADX WARN: Code duplicated, block: B:143:0x0d77  */
        /* JADX WARN: Code duplicated, block: B:145:0x0d80  */
        /* JADX WARN: Code duplicated, block: B:150:0x0dda  */
        /* JADX WARN: Code duplicated, block: B:156:0x0e2c  */
        /* JADX WARN: Code duplicated, block: B:157:0x0e95  */
        /* JADX WARN: Code duplicated, block: B:160:0x0f1d  */
        /* JADX WARN: Code duplicated, block: B:163:0x0f5b  */
        /* JADX WARN: Code duplicated, block: B:174:0x1053  */
        /* JADX WARN: Code duplicated, block: B:177:0x108c A[Catch: all -> 0x128b, TryCatch #4 {all -> 0x128b, blocks: (B:24:0x0217, B:26:0x0233, B:28:0x0272, B:175:0x1070, B:177:0x108c, B:178:0x10c0), top: B:221:0x0217 }] */
        /* JADX WARN: Code duplicated, block: B:181:0x10d2  */
        /* JADX WARN: Code duplicated, block: B:186:0x1128  */
        /* JADX WARN: Code duplicated, block: B:190:0x1170  */
        /* JADX WARN: Code duplicated, block: B:191:0x11dc  */
        /* JADX WARN: Code duplicated, block: B:196:0x1267  */
        /* JADX WARN: Code duplicated, block: B:40:0x0330  */
        /* JADX WARN: Code duplicated, block: B:41:0x03cf  */
        /* JADX WARN: Code duplicated, block: B:44:0x04be  */
        /* JADX WARN: Code duplicated, block: B:53:0x05c2  */
        /* JADX WARN: Code duplicated, block: B:55:0x0602  */
        /* JADX WARN: Code duplicated, block: B:57:0x060e  */
        /* JADX WARN: Code duplicated, block: B:60:0x0619  */
        /* JADX WARN: Code duplicated, block: B:62:0x061d  */
        /* JADX WARN: Code duplicated, block: B:65:0x0627  */
        /* JADX WARN: Code duplicated, block: B:70:0x06be  */
        /* JADX WARN: Code duplicated, block: B:72:0x06ca  */
        /* JADX WARN: Code duplicated, block: B:74:0x06d3  */
        /* JADX WARN: Code duplicated, block: B:79:0x072f  */
        /* JADX WARN: Code duplicated, block: B:82:0x0772  */
        /* JADX WARN: Code duplicated, block: B:84:0x077b  */
        /* JADX WARN: Code duplicated, block: B:89:0x07d6  */
        /* JADX WARN: Code duplicated, block: B:94:0x0810  */
        /* JADX WARN: Code duplicated, block: B:95:0x0871  */
        /* JADX WARN: Code duplicated, block: B:98:0x08ef  */
        @Override // com.assaabloy.seos.c.c.a
        public final EccKeyPair e() throws Throwable {
            int i2;
            float f2;
            Object[] objArr;
            int i3;
            int i4;
            int i5;
            Object objE;
            long j2;
            Context applicationContext;
            Object[] objArr2;
            int i10;
            Object objE2;
            Long lValueOf;
            Object objE3;
            int deadChar;
            int size;
            char c2;
            Object obj;
            Object objE4;
            int i11;
            int i12;
            int i13;
            int i14;
            Object objE5;
            long j3;
            Object[] objArr3;
            Object objE6;
            Object objE7;
            Object objE8;
            long j4;
            Context applicationContext2;
            Object[] objArr4;
            Object objE9;
            Object objE10;
            int i15;
            int i16;
            int i17;
            Object objE11;
            long j5;
            Object objE12;
            Object[] objArr5;
            Object objE13;
            Object objE14;
            Object obj2;
            int i18;
            Object obj3;
            int i19;
            int i20;
            int iIntValue;
            char c3;
            h = (f + 81) % 128;
            Object[] objArr6 = new Object[1];
            g("⎧㣕孻쓖\uf4f2墎浄ᨩㄌ魧䖱䞧㻛ຏ䲸梮記幹豫ᅴ寯⟅", 21 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr6);
            String strIntern = ((String) objArr6[0]).intern();
            Object[] objArr7 = new Object[1];
            g("搫没確䥿㯨꽓ഈ\ue21a斃䐽炔냛숲몭갤鎠", 14 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr7);
            String strIntern2 = ((String) objArr7[0]).intern();
            Object[] objArr8 = new Object[1];
            g("䱨ᨼ㌮끸\ue8a8㰀⎧㣕孔搜䪴섍늖╼ﲟꝓ", 16 - (KeyEvent.getMaxKeyCode() >> 16), objArr8);
            String strIntern3 = ((String) objArr8[0]).intern();
            Object[] objArr9 = new Object[1];
            g("鋇杶ꝯ䊙ཪ\udef8獵ἠ捽܇ᯆᨥ淆Ⓟ䓜ꬦ", 16 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr9);
            String strIntern4 = ((String) objArr9[0]).intern();
            Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE15 == null) {
                int i21 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr10 = new Object[1];
                k(b2, b3, (byte) (b3 | 8), objArr10);
                objE15 = com.assaabloy.mobilekeys.api.internal.e.a(i21, iIndexOf, scrollBarSize, 1663354293, false, (String) objArr10[0], null);
            }
            long j10 = ((Field) objE15).getLong(null);
            int i22 = 3;
            try {
                try {
                    if (j10 != -1) {
                        int i23 = f + 121;
                        i2 = 2;
                        h = i23 % 128;
                        if (i23 % 2 != 0 ? j10 + 1949 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j10 * 1949 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                            Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                            if (objE16 == null) {
                                int i24 = 1217 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                int iMyPid = (Process.myPid() >> 22) + 19;
                                char cGreen = (char) Color.green(0);
                                byte b4 = (byte) 0;
                                f2 = 0.0f;
                                c3 = 0;
                                Object[] objArr11 = new Object[1];
                                k(b4, b4, (byte) $$a.length, objArr11);
                                objE16 = com.assaabloy.mobilekeys.api.internal.e.a(i24, iMyPid, cGreen, 1662870441, false, (String) objArr11[0], null);
                            } else {
                                c3 = 0;
                                f2 = 0.0f;
                            }
                            Object[] objArr12 = (Object[]) ((Field) objE16).get(null);
                            objArr = new Object[10];
                            int[] iArr = new int[1];
                            objArr[4] = iArr;
                            int[] iArr2 = new int[1];
                            objArr[r12] = iArr2;
                            objArr[9] = new int[1];
                            int i25 = ((int[]) objArr12[4])[c3];
                            int i26 = ((int[]) objArr12[8])[c3];
                            String str = (String) objArr12[5];
                            String str2 = (String) objArr12[3];
                            String str3 = (String) objArr12[7];
                            String str4 = (String) objArr12[1];
                            String str5 = (String) objArr12[c3];
                            String str6 = (String) objArr12[6];
                            String str7 = (String) objArr12[2];
                            iArr[c3] = i25;
                            iArr2[c3] = i26;
                            objArr[5] = str;
                            objArr[3] = str2;
                            objArr[7] = str3;
                            objArr[1] = str4;
                            objArr[c3] = str5;
                            objArr[6] = str6;
                            objArr[2] = str7;
                            int iActiveCount = Thread.activeCount();
                            int i27 = ~iActiveCount;
                            int i28 = ~(295880785 | i27);
                            int i29 = ((((-94963838) + ((675545120 | i28) * (-712))) + (((~(iActiveCount | 971425905)) | (~(i27 | (-675545121)))) * (-712))) + (((-692488242) | i28) * 712)) - 1298859486;
                            int i30 = (i29 << 13) ^ i29;
                            int i31 = i30 ^ (i30 >>> 17);
                            ((int[]) objArr[9])[c3] = i31 ^ (i31 << 5);
                            i22 = 3;
                        }
                        i3 = ((int[]) objArr[r12])[0];
                        i4 = ((int[]) objArr[4])[0];
                        if (i4 == i3) {
                            h = (f + 123) % 128;
                            Object[] objArr13 = new Object[10];
                            objArr13[4] = new int[]{i};
                            objArr13[r12] = new int[]{i};
                            objArr13[9] = new int[1];
                            int i32 = ((int[]) objArr[9])[0];
                            int i33 = ((int[]) objArr[4])[0];
                            int i34 = ((int[]) objArr[r12])[0];
                            String str8 = (String) objArr[5];
                            String str9 = (String) objArr[i22];
                            String str10 = (String) objArr[7];
                            String str11 = (String) objArr[1];
                            String str12 = (String) objArr[0];
                            String str13 = (String) objArr[6];
                            String str14 = (String) objArr[i2];
                            objArr13[5] = str8;
                            objArr13[i22] = str9;
                            objArr13[7] = str10;
                            objArr13[1] = str11;
                            objArr13[0] = str12;
                            objArr13[6] = str13;
                            objArr13[i2] = str14;
                            int iIdentityHashCode = System.identityHashCode(this);
                            int i35 = ~iIdentityHashCode;
                            int i36 = i32 + 2086196138 + (((~((-590347643) | i35)) | (-398021385) | (~(590347642 | iIdentityHashCode))) * (-564)) + ((~(iIdentityHashCode | (-344982017))) * 1128) + (((~((-398021385) | i35)) | (-935329659)) * 564);
                            int i37 = (i36 << 13) ^ i36;
                            int i38 = i37 ^ (i37 >>> 17);
                            ((int[]) objArr13[9])[0] = i38 ^ (i38 << 5);
                            i5 = 0;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add((String) objArr[5]);
                            arrayList.add((String) objArr[i22]);
                            arrayList.add((String) objArr[7]);
                            arrayList.add((String) objArr[1]);
                            arrayList.add((String) objArr[0]);
                            arrayList.add((String) objArr[6]);
                            arrayList.add((String) objArr[i2]);
                            int[] iArr3 = new int[i4];
                            int i39 = i4 - 1;
                            iArr3[i39] = 1;
                            Toast.makeText((Context) null, iArr3[((i4 * i39) % 2) - 1], 1).show();
                            Object[] objArr14 = new Object[10];
                            objArr14[4] = new int[]{i};
                            objArr14[r12] = new int[]{i};
                            objArr14[9] = new int[1];
                            int i40 = ((int[]) objArr[9])[0];
                            int i41 = ((int[]) objArr[4])[0];
                            int i42 = ((int[]) objArr[r12])[0];
                            String str15 = (String) objArr[5];
                            String str16 = (String) objArr[i22];
                            String str17 = (String) objArr[7];
                            String str18 = (String) objArr[1];
                            String str19 = (String) objArr[0];
                            String str20 = (String) objArr[6];
                            String str21 = (String) objArr[i2];
                            objArr14[5] = str15;
                            objArr14[i22] = str16;
                            objArr14[7] = str17;
                            objArr14[1] = str18;
                            objArr14[0] = str19;
                            objArr14[6] = str20;
                            objArr14[i2] = str21;
                            int iMyTid = Process.myTid();
                            int i43 = ~((-17043973) | iMyTid);
                            int i44 = ~iMyTid;
                            int i45 = i40 + (-2073035438) + ((i43 | (~((-402664473) | i44))) * 920) + (((~((-568660583) | i44)) | 17043972) * 920) + (((~(iMyTid | (-402664473))) | (~((-17043973) | i44)) | (~((-551616611) | iMyTid))) * 920);
                            int i46 = (i45 << 13) ^ i45;
                            int i47 = i46 ^ (i46 >>> 17);
                            i5 = 0;
                            ((int[]) objArr14[9])[0] = i47 ^ (i47 << 5);
                        }
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE == null) {
                            int iIndexOf2 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5);
                            int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5) + 18;
                            char deadChar2 = (char) (3186 - KeyEvent.getDeadChar(i5, i5));
                            byte b5 = (byte) i5;
                            byte b10 = b5;
                            Object[] objArr15 = new Object[1];
                            k(b5, b10, (byte) (b10 | 8), objArr15);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, iIndexOf3, deadChar2, -335408735, false, (String) objArr15[i5], null);
                        }
                        j2 = ((Field) objE).getLong(null);
                        if (j2 == -1 && j2 + 1859 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                            if (objE17 == null) {
                                int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                                float f3 = f2;
                                int i48 = (PointF.length(f3, f3) > f3 ? 1 : (PointF.length(f3, f3) == f3 ? 0 : -1)) + 18;
                                char cRgb = (char) ((-16774030) - Color.rgb(0, 0, 0));
                                byte b11 = (byte) 0;
                                byte b12 = b11;
                                Object[] objArr16 = new Object[1];
                                k(b11, b12, (byte) (b12 + 5), objArr16);
                                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, i48, cRgb, -319531486, false, (String) objArr16[0], null);
                            }
                            Object[] objArr17 = (Object[]) ((Field) objE17).get(null);
                            objArr2 = new Object[4];
                            objArr2[0] = new int[]{i};
                            objArr2[1] = new int[]{i};
                            objArr2[i22] = new int[1];
                            int i49 = ((int[]) objArr17[0])[0];
                            int i50 = ((int[]) objArr17[1])[0];
                            objArr2[i2] = (String) objArr17[i2];
                            int i51 = ~System.identityHashCode(this);
                            int i52 = 12572036 + (((~(i51 | 880240346)) | 150994981) * (-160)) + (((~(i51 | 152526901)) | 880240346) * 160) + 242427945;
                            int i53 = (i52 << 13) ^ i52;
                            int i54 = i53 ^ (i53 >>> 17);
                            ((int[]) objArr2[i22])[0] = i54 ^ (i54 << 5);
                        } else {
                            Object[] objArr18 = new Object[1];
                            g("⎧㣕孻쓖\uf4f2墎浄ᨩ確䥿瀌鯊譫⢇ཪ\udef8鱡\f獵ἠ\ue47f≕䔢囁暰䉑", Color.alpha(0) + 26, objArr18);
                            Class<?> cls = Class.forName(((String) objArr18[0]).intern());
                            Object[] objArr19 = new Object[1];
                            g("㜒\uf656⧏쪒ꝯ䊙圬\u0ad5덊\uddfc큶ᦒ껳頋ཪ\udef8꒝Ꭰ", (ViewConfiguration.getFadingEdgeLength() >> 16) + 18, objArr19);
                            applicationContext = (Context) cls.getMethod(((String) objArr19[0]).intern(), null).invoke(null, null);
                            if (applicationContext != null) {
                                i11 = h + 59;
                                f = i11 % 128;
                                if (i11 % 2 != 0) {
                                    int i55 = 44 / 0;
                                    if (applicationContext instanceof ContextWrapper) {
                                        if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                            applicationContext = null;
                                        }
                                    }
                                } else if (applicationContext instanceof ContextWrapper) {
                                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                        applicationContext = null;
                                    }
                                }
                                applicationContext = applicationContext.getApplicationContext();
                            }
                            int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                            try {
                                Object[] objArr20 = new Object[4];
                                objArr20[i22] = 242427945;
                                objArr20[i2] = 0;
                                objArr20[1] = Integer.valueOf(iIntValue2);
                                objArr20[0] = applicationContext;
                                byte[] bArr = $$d;
                                Object[] objArr21 = new Object[1];
                                l((byte) (-bArr[22]), (byte) 49, (byte) (bArr[37] - 1), objArr21);
                                Class<?> cls2 = Class.forName((String) objArr21[0]);
                                byte b13 = bArr[5];
                                byte b14 = (byte) (b13 - 3);
                                Object[] objArr22 = new Object[1];
                                l(b13, b14, (byte) (b14 | 49), objArr22);
                                String str22 = (String) objArr22[0];
                                Object[] objArr23 = new Object[1];
                                m(new int[]{0, 23, 0, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr23);
                                Class<?> cls3 = Class.forName((String) objArr23[0]);
                                Class cls4 = Integer.TYPE;
                                objArr2 = (Object[]) cls2.getMethod(str22, cls3, cls4, cls4, cls4).invoke(null, objArr20);
                                if (applicationContext != null) {
                                    i10 = h + 77;
                                    f = i10 % 128;
                                    try {
                                        if (i10 % 2 != 0) {
                                            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                            if (objE4 == null) {
                                                int iIndexOf4 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                                int modifierMetaStateMask = 17 - ((byte) KeyEvent.getModifierMetaStateMask());
                                                char capsMode2 = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                                                byte b15 = (byte) 0;
                                                byte b16 = b15;
                                                Object[] objArr24 = new Object[1];
                                                k(b15, b16, (byte) (b16 + 5), objArr24);
                                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, modifierMetaStateMask, capsMode2, -319531486, false, (String) objArr24[0], null);
                                            }
                                            ((Field) objE4).set(null, objArr2);
                                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue());
                                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                            if (objE3 == null) {
                                                deadChar = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1105;
                                                size = (-16777198) - Color.rgb(0, 0, 0);
                                                c2 = (char) ((ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)) + 3185);
                                                byte b17 = (byte) 0;
                                                byte b18 = b17;
                                                Object[] objArr25 = new Object[1];
                                                k(b17, b18, (byte) (b18 | 8), objArr25);
                                                obj = objArr25[0];
                                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, size, c2, -335408735, false, (String) obj, null);
                                            }
                                        } else {
                                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                            if (objE2 == null) {
                                                int edgeSlop = 1105 - (ViewConfiguration.getEdgeSlop() >> 16);
                                                int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 18;
                                                char cResolveSize = (char) (View.resolveSize(0, 0) + 3186);
                                                byte b19 = (byte) 0;
                                                byte b20 = b19;
                                                Object[] objArr26 = new Object[1];
                                                k(b19, b20, (byte) (b20 + 5), objArr26);
                                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, jumpTapTimeout, cResolveSize, -319531486, false, (String) objArr26[0], null);
                                            }
                                            ((Field) objE2).set(null, objArr2);
                                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                            if (objE3 == null) {
                                                deadChar = KeyEvent.getDeadChar(0, 0) + 1105;
                                                size = View.MeasureSpec.getSize(0) + 18;
                                                c2 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 3185);
                                                byte b21 = (byte) 0;
                                                byte b22 = b21;
                                                Object[] objArr27 = new Object[1];
                                                k(b21, b22, (byte) (b22 | 8), objArr27);
                                                obj = objArr27[0];
                                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, size, c2, -335408735, false, (String) obj, null);
                                            }
                                        }
                                        ((Field) objE3).set(null, lValueOf);
                                    } catch (Exception unused) {
                                        throw new RuntimeException();
                                    }
                                }
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        }
                        i12 = ((int[]) objArr2[1])[0];
                        i13 = ((int[]) objArr2[0])[0];
                        if (i13 == i12) {
                            Object[] objArr28 = new Object[4];
                            objArr28[0] = new int[]{i};
                            objArr28[1] = new int[]{i};
                            objArr28[i22] = new int[1];
                            int i56 = ((int[]) objArr2[i22])[0];
                            int i57 = ((int[]) objArr2[0])[0];
                            int i58 = ((int[]) objArr2[1])[0];
                            objArr28[i2] = (String) objArr2[i2];
                            int iMyTid2 = Process.myTid();
                            int i59 = i56 + 107836808 + (((~((-586303224) | iMyTid2)) | (-141410222)) * (-964)) + (((~((~iMyTid2) | (-586303224))) | 580010066) * (-964));
                            int i60 = (i59 << 13) ^ i59;
                            int i61 = i60 ^ (i60 >>> 17);
                            ((int[]) objArr28[i22])[0] = i61 ^ (i61 << 5);
                            i14 = 0;
                        } else {
                            int[] iArr4 = new int[i13];
                            int i62 = i13 - 1;
                            iArr4[i62] = 1;
                            Toast.makeText((Context) null, iArr4[((i13 * i62) % 2) - 1], 1).show();
                            Object[] objArr29 = new Object[4];
                            objArr29[0] = new int[]{i};
                            objArr29[1] = new int[]{i};
                            objArr29[i22] = new int[1];
                            int i63 = ((int[]) objArr2[i22])[0];
                            int i64 = ((int[]) objArr2[0])[0];
                            int i65 = ((int[]) objArr2[1])[0];
                            objArr29[i2] = (String) objArr2[i2];
                            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                            int i66 = i63 + ((((~((-371080595) | iFreeMemory)) | 35533952) * (-283)) - 2101080028) + ((~(iFreeMemory | (-335546643))) * 283);
                            int i67 = (i66 << 13) ^ i66;
                            int i68 = i67 ^ (i67 >>> 17);
                            i14 = 0;
                            ((int[]) objArr29[i22])[0] = i68 ^ (i68 << 5);
                        }
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE5 == null) {
                            int deadChar3 = 1105 - KeyEvent.getDeadChar(i14, i14);
                            int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i14) + 18;
                            char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                            byte b23 = (byte) i14;
                            byte b24 = b23;
                            Object[] objArr30 = new Object[1];
                            k(b23, b24, (byte) (b24 | 6), objArr30);
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar3, offsetBefore, cAxisFromString, -320442717, false, (String) objArr30[i14], null);
                        }
                        j3 = ((Field) objE5).getLong(null);
                        if (j3 == -1 && j3 + 2043 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                            if (objE18 == null) {
                                int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                int threadPriority = 18 - ((Process.getThreadPriority(0) + 20) >> 6);
                                char size2 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                byte b25 = (byte) 0;
                                byte b26 = b25;
                                Object[] objArr31 = new Object[1];
                                k(b25, b26, b26, objArr31);
                                objE18 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout2, threadPriority, size2, -323822119, false, (String) objArr31[0], null);
                            }
                            Object[] objArr32 = (Object[]) ((Field) objE18).get(null);
                            objArr3 = new Object[4];
                            objArr3[0] = new int[]{i};
                            objArr3[1] = new int[]{i};
                            objArr3[i22] = new int[1];
                            int i69 = ((int[]) objArr32[0])[0];
                            int i70 = ((int[]) objArr32[1])[0];
                            objArr3[i2] = (String) objArr32[i2];
                            int i71 = (int) Runtime.getRuntime().totalMemory();
                            int i72 = 1039913852 + (((~((-159905024) | i71)) | 8908964) * (-140)) + ((~((-150996060) | i71)) * 70) + (((~(i71 | 887618468)) | (-1029705564)) * 70) + 406038226;
                            int i73 = (i72 << 13) ^ i72;
                            int i74 = i73 ^ (i73 >>> 17);
                            ((int[]) objArr3[i22])[0] = i74 ^ (i74 << 5);
                        } else {
                            int iIntValue3 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                            Object[] objArr33 = new Object[i2];
                            objArr33[1] = 406038226;
                            objArr33[0] = Integer.valueOf(iIntValue3);
                            byte[] bArr2 = $$d;
                            Object[] objArr34 = new Object[1];
                            l((byte) (-bArr2[22]), bArr2[25], (byte) 49, objArr34);
                            Class<?> cls5 = Class.forName((String) objArr34[0]);
                            byte b27 = (byte) (-bArr2[22]);
                            Object[] objArr35 = new Object[1];
                            l(b27, (byte) (b27 - 2), bArr2[41], objArr35);
                            String str23 = (String) objArr35[0];
                            Class cls6 = Integer.TYPE;
                            objArr3 = (Object[]) cls5.getMethod(str23, cls6, cls6).invoke(null, objArr33);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                            if (objE6 == null) {
                                int gidForName = 1104 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                                int i75 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                char cCombineMeasuredStates = (char) (3186 - View.combineMeasuredStates(0, 0));
                                byte b28 = (byte) 0;
                                byte b29 = b28;
                                Object[] objArr36 = new Object[1];
                                k(b28, b29, b29, objArr36);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, i75, cCombineMeasuredStates, -323822119, false, (String) objArr36[0], null);
                            }
                            ((Field) objE6).set(null, objArr3);
                            try {
                                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                                if (objE7 == null) {
                                    int i76 = 1105 - (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1));
                                    int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                                    char cIndexOf = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                                    byte b30 = (byte) 0;
                                    byte b31 = b30;
                                    Object[] objArr37 = new Object[1];
                                    k(b30, b31, (byte) (b31 | 6), objArr37);
                                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i76, iAxisFromString, cIndexOf, -320442717, false, (String) objArr37[0], null);
                                }
                                ((Field) objE7).set(null, lValueOf2);
                            } catch (Exception unused2) {
                                throw new RuntimeException();
                            }
                        }
                        if (((int[]) objArr3[0])[0] == ((int[]) objArr3[1])[0]) {
                            Object[] objArr38 = new Object[4];
                            objArr38[0] = new int[]{i};
                            objArr38[1] = new int[]{i};
                            objArr38[i22] = new int[1];
                            int i77 = ((int[]) objArr3[i22])[0];
                            int i78 = ((int[]) objArr3[0])[0];
                            int i79 = ((int[]) objArr3[1])[0];
                            objArr38[2] = (String) objArr3[2];
                            int i80 = ~(Process.myUid() | (-126794420));
                            int i81 = i77 + 158644604 + (((-854507865) | i80) * (-220)) + ((i80 | 83901091) * 220) + 277528728;
                            int i82 = (i81 << 13) ^ i81;
                            int i83 = i82 ^ (i82 >>> 17);
                            ((int[]) objArr38[i22])[0] = i83 ^ (i83 << 5);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE8 == null) {
                                int iArgb = Color.argb(0, 0, 0, 0) + 1105;
                                int touchSlop = 18 - (ViewConfiguration.getTouchSlop() >> 8);
                                char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 3186);
                                byte b32 = (byte) 0;
                                byte b33 = b32;
                                Object[] objArr39 = new Object[1];
                                k(b32, b33, (byte) (b33 | 7), objArr39);
                                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, touchSlop, cNormalizeMetaState, -334464736, false, (String) objArr39[0], null);
                            }
                            j4 = ((Field) objE8).getLong(null);
                            if (j4 == -1 && j4 + 1925 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE19 == null) {
                                    int packedPositionChild = ExpandableListView.getPackedPositionChild(r10) + 1106;
                                    int i84 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17;
                                    char c4 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)) + 3186);
                                    byte b34 = (byte) 0;
                                    Object[] objArr40 = new Object[1];
                                    k(b34, b34, (byte) $$a.length, objArr40);
                                    objE19 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, i84, c4, -319111259, false, (String) objArr40[0], null);
                                }
                                Object[] objArr41 = (Object[]) ((Field) objE19).get(null);
                                objArr4 = new Object[4];
                                objArr4[0] = new int[]{i};
                                objArr4[1] = new int[]{i};
                                objArr4[i22] = new int[1];
                                int i85 = ((int[]) objArr41[0])[0];
                                int i86 = ((int[]) objArr41[1])[0];
                                objArr4[2] = (String) objArr41[2];
                                int iIdentityHashCode2 = System.identityHashCode(this);
                                int i87 = (-506646092) + ((325051480 | iIdentityHashCode2) * 614);
                                int i88 = ~iIdentityHashCode2;
                                int i89 = ((i87 + ((((~((-219452799) | i88)) | 18121816) | (~(508260646 | i88))) * (-1228))) + (((~(i88 | 526382462)) | (~((-201330983) | i88))) * 614)) - 699049221;
                                int i90 = (i89 << 13) ^ i89;
                                int i91 = i90 ^ (i90 >>> 17);
                                ((int[]) objArr4[i22])[0] = i91 ^ (i91 << 5);
                            } else {
                                Object[] objArr42 = new Object[1];
                                g("⎧㣕孻쓖\uf4f2墎浄ᨩ確䥿瀌鯊譫⢇ཪ\udef8鱡\f獵ἠ\ue47f≕䔢囁暰䉑", View.MeasureSpec.getSize(0) + 26, objArr42);
                                Class<?> cls7 = Class.forName(((String) objArr42[0]).intern());
                                Object[] objArr43 = new Object[1];
                                g("㜒\uf656⧏쪒ꝯ䊙圬\u0ad5덊\uddfc큶ᦒ껳頋ཪ\udef8꒝Ꭰ", 18 - View.MeasureSpec.getSize(0), objArr43);
                                applicationContext2 = (Context) cls7.getMethod(((String) objArr43[0]).intern(), null).invoke(null, null);
                                if (applicationContext2 != null) {
                                    if ((applicationContext2 instanceof ContextWrapper) || ((ContextWrapper) applicationContext2).getBaseContext() != null) {
                                        applicationContext2 = applicationContext2.getApplicationContext();
                                    } else {
                                        applicationContext2 = null;
                                    }
                                }
                                int iIntValue4 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                                Object[] objArr44 = new Object[i22];
                                objArr44[2] = -699049221;
                                objArr44[1] = Integer.valueOf(iIntValue4);
                                objArr44[0] = applicationContext2;
                                byte[] bArr3 = $$d;
                                Object[] objArr45 = new Object[1];
                                l((byte) (-bArr3[22]), (byte) 37, bArr3[41], objArr45);
                                Class<?> cls8 = Class.forName((String) objArr45[0]);
                                byte b35 = (byte) (bArr3[37] - 1);
                                byte b36 = b35;
                                Object[] objArr46 = new Object[1];
                                l(b35, b36, (byte) (b36 | 111), objArr46);
                                String str24 = (String) objArr46[0];
                                Object[] objArr47 = new Object[1];
                                m(new int[]{0, 23, 0, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr47);
                                Class<?> cls9 = Class.forName((String) objArr47[0]);
                                Class cls10 = Integer.TYPE;
                                objArr4 = (Object[]) cls8.getMethod(str24, cls9, cls10, cls10).invoke(null, objArr44);
                                if (applicationContext2 != null) {
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE9 == null) {
                                        int iResolveSize = 1105 - View.resolveSize(0, 0);
                                        int i92 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 18;
                                        char cIndexOf2 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                                        byte b37 = (byte) 0;
                                        Object[] objArr48 = new Object[1];
                                        k(b37, b37, (byte) $$a.length, objArr48);
                                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, i92, cIndexOf2, -319111259, false, (String) objArr48[0], null);
                                    }
                                    ((Field) objE9).set(null, objArr4);
                                    try {
                                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                        if (objE10 == null) {
                                            int i93 = (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)) + 1105;
                                            int i94 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18;
                                            char cKeyCodeFromString = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                            byte b38 = (byte) 0;
                                            byte b39 = b38;
                                            Object[] objArr49 = new Object[1];
                                            k(b38, b39, (byte) (b39 | 7), objArr49);
                                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i93, i94, cKeyCodeFromString, -334464736, false, (String) objArr49[0], null);
                                        }
                                        ((Field) objE10).set(null, lValueOf3);
                                    } catch (Exception unused3) {
                                        throw new RuntimeException();
                                    }
                                }
                            }
                            i15 = ((int[]) objArr4[1])[0];
                            i16 = ((int[]) objArr4[0])[0];
                            if (i16 == i15) {
                                Object[] objArr50 = {new int[]{i}, new int[]{i}, str, new int[1]};
                                int i95 = ((int[]) objArr4[3])[0];
                                int i96 = ((int[]) objArr4[0])[0];
                                int i97 = ((int[]) objArr4[1])[0];
                                String str25 = (String) objArr4[2];
                                int iIdentityHashCode3 = System.identityHashCode(this);
                                int i98 = ~iIdentityHashCode3;
                                int i99 = i95 + 333279032 + ((~(153619195 | i98)) * 979) + ((iIdentityHashCode3 | 881332640) * (-979)) + (((~(iIdentityHashCode3 | 153619195)) | (~(i98 | 881332640))) * 979);
                                int i100 = (i99 << 13) ^ i99;
                                int i101 = i100 ^ (i100 >>> 17);
                                i17 = 0;
                                ((int[]) objArr50[3])[0] = i101 ^ (i101 << 5);
                            } else {
                                Toast.makeText((Context) null, i16 / (((i16 - 1) * i16) % 2), 0).show();
                                Object[] objArr51 = {new int[]{i}, new int[]{i}, str, new int[1]};
                                int i102 = ((int[]) objArr4[3])[0];
                                int i103 = ((int[]) objArr4[0])[0];
                                int i104 = ((int[]) objArr4[1])[0];
                                String str26 = (String) objArr4[2];
                                int iIdentityHashCode4 = System.identityHashCode(this);
                                int i105 = ~iIdentityHashCode4;
                                int i106 = i102 + (((~((-37814277) | i105)) | (~(652211836 | iIdentityHashCode4))) * 988) + 580970304 + (((~(iIdentityHashCode4 | (-113315885))) | 75501608 | (~(i105 | 652211836))) * 988);
                                int i107 = (i106 << 13) ^ i106;
                                int i108 = i107 ^ (i107 >>> 17);
                                i17 = 0;
                                ((int[]) objArr51[3])[0] = i108 ^ (i108 << 5);
                            }
                            objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                            if (objE11 == null) {
                                int packedPositionChild2 = ExpandableListView.getPackedPositionChild(r10) + 1294;
                                int jumpTapTimeout3 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                                char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i17, i17) + 1);
                                byte b40 = (byte) i17;
                                Object[] objArr52 = new Object[1];
                                k(b40, b40, (byte) $$a.length, objArr52);
                                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild2, jumpTapTimeout3, cLastIndexOf, 844058451, false, (String) objArr52[i17], null);
                            }
                            j5 = ((Field) objE11).getLong(null);
                            if (j5 != -1) {
                                i20 = h + 117;
                                f = i20 % 128;
                                if (i20 % 2 != 0 ? j5 + 1884 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (j5 ^ 1884) >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, null)).longValue()) {
                                    h = (f + 39) % 128;
                                    Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                    if (objE20 == null) {
                                        int bitsPerPixel = 1292 - ImageFormat.getBitsPerPixel(0);
                                        int iBlue = Color.blue(0) + 19;
                                        char c5 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                                        byte b41 = (byte) 0;
                                        byte b42 = b41;
                                        Object[] objArr53 = new Object[1];
                                        k(b41, b42, (byte) (b42 | 8), objArr53);
                                        objE20 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, iBlue, c5, 899096927, false, (String) objArr53[0], null);
                                    }
                                    Object[] objArr54 = (Object[]) ((Field) objE20).get(null);
                                    objArr5 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                                    int i109 = ((int[]) objArr54[0])[0];
                                    int i110 = ((int[]) objArr54[1])[0];
                                    int priority = Thread.currentThread().getPriority();
                                    int i111 = ~priority;
                                    int i112 = (((((~((-411246665) | i111)) | (~(515341404 | priority))) * 988) + 1709584312) + ((((~(priority | (-479424601))) | 68177936) | (~(i111 | 515341404))) * 988)) - 1765759494;
                                    int i113 = (i112 << 13) ^ i112;
                                    int i114 = i113 ^ (i113 >>> 17);
                                    ((int[]) objArr5[2])[0] = i114 ^ (i114 << 5);
                                } else {
                                    Object[] objArr55 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1765759494};
                                    objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                                    if (objE12 == null) {
                                        int i115 = (SystemClock.elapsedRealtimeNanos() > r10 ? 1 : (SystemClock.elapsedRealtimeNanos() == r10 ? 0 : -1)) + 1292;
                                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                                        char mode = (char) View.MeasureSpec.getMode(0);
                                        byte b43 = (byte) 0;
                                        byte b44 = b43;
                                        Object[] objArr56 = new Object[1];
                                        k(b43, b44, (byte) (b44 | 7), objArr56);
                                        String str27 = (String) objArr56[0];
                                        Class cls11 = Integer.TYPE;
                                        objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i115, keyRepeatTimeout, mode, -753260241, false, str27, new Class[]{cls11, cls11});
                                    }
                                    objArr5 = (Object[]) ((Method) objE12).invoke(null, objArr55);
                                    objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                    if (objE13 == null) {
                                        int fadingEdgeLength = 1293 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                                        char fadingEdgeLength2 = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                                        byte b45 = (byte) 0;
                                        byte b46 = b45;
                                        Object[] objArr57 = new Object[1];
                                        k(b45, b46, (byte) (b46 | 8), objArr57);
                                        objE13 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, scrollDefaultDelay, fadingEdgeLength2, 899096927, false, (String) objArr57[0], null);
                                    }
                                    ((Field) objE13).set(null, objArr5);
                                    try {
                                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                        objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                                        if (objE14 == null) {
                                            int keyRepeatDelay = 1293 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                                            int edgeSlop2 = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                                            char cRed = (char) Color.red(0);
                                            byte b47 = (byte) 0;
                                            Object[] objArr58 = new Object[1];
                                            k(b47, b47, (byte) $$a.length, objArr58);
                                            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, edgeSlop2, cRed, 844058451, false, (String) objArr58[0], null);
                                        }
                                        ((Field) objE14).set(null, lValueOf4);
                                    } catch (Exception unused4) {
                                        throw new RuntimeException();
                                    }
                                }
                            } else {
                                Object[] objArr59 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1765759494};
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                                if (objE12 == null) {
                                    int i116 = (SystemClock.elapsedRealtimeNanos() > r10 ? 1 : (SystemClock.elapsedRealtimeNanos() == r10 ? 0 : -1)) + 1292;
                                    int keyRepeatTimeout2 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                                    char mode2 = (char) View.MeasureSpec.getMode(0);
                                    byte b48 = (byte) 0;
                                    byte b49 = b48;
                                    Object[] objArr510 = new Object[1];
                                    k(b48, b49, (byte) (b49 | 7), objArr510);
                                    String str28 = (String) objArr510[0];
                                    Class cls12 = Integer.TYPE;
                                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i116, keyRepeatTimeout2, mode2, -753260241, false, str28, new Class[]{cls12, cls12});
                                }
                                objArr5 = (Object[]) ((Method) objE12).invoke(null, objArr59);
                                objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                if (objE13 == null) {
                                    int fadingEdgeLength3 = 1293 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                    int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                                    char fadingEdgeLength4 = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                                    byte b410 = (byte) 0;
                                    byte b411 = b410;
                                    Object[] objArr511 = new Object[1];
                                    k(b410, b411, (byte) (b411 | 8), objArr511);
                                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength3, scrollDefaultDelay2, fadingEdgeLength4, 899096927, false, (String) objArr511[0], null);
                                }
                                ((Field) objE13).set(null, objArr5);
                                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                                if (objE14 == null) {
                                    int keyRepeatDelay2 = 1293 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                                    int edgeSlop3 = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                                    char cRed2 = (char) Color.red(0);
                                    byte b412 = (byte) 0;
                                    Object[] objArr512 = new Object[1];
                                    k(b412, b412, (byte) $$a.length, objArr512);
                                    objE14 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay2, edgeSlop3, cRed2, 844058451, false, (String) objArr512[0], null);
                                }
                                ((Field) objE14).set(null, lValueOf5);
                            }
                            obj2 = objArr5[1];
                            i18 = ((int[]) obj2)[0];
                            obj3 = objArr5[0];
                            i19 = ((int[]) obj3)[0];
                            if (i19 == i18) {
                                f = (h + 57) % 128;
                                Object[] objArr60 = {new int[1], new int[1], new int[1]};
                                int i117 = ((int[]) objArr5[2])[0];
                                int i118 = ((int[]) obj3)[0];
                                int i119 = ((int[]) obj2)[0];
                                ((int[]) objArr60[0])[0] = i118;
                                ((int[]) objArr60[1])[0] = i119;
                                int iMyTid3 = Process.myTid();
                                int i120 = i117 + 1377925360 + (((-281510801) | iMyTid3) * (-627)) + (((~(318757776 | iMyTid3)) | 902277117) * (-627)) + (((~(iMyTid3 | 902277117)) | (~((~iMyTid3) | (-318757777)))) * 627);
                                int i121 = (i120 << 13) ^ i120;
                                int i122 = i121 ^ (i121 >>> 17);
                                ((int[]) objArr60[2])[0] = i122 ^ (i122 << 5);
                            } else {
                                int[] iArr5 = new int[i19];
                                int i123 = i19 - 1;
                                iArr5[i123] = 1;
                                Toast.makeText((Context) null, iArr5[((i19 * i123) % 2) - 1], 1).show();
                                Object[] objArr61 = {new int[1], new int[1], new int[1]};
                                int i124 = ((int[]) objArr5[2])[0];
                                int i125 = ((int[]) objArr5[0])[0];
                                int i126 = ((int[]) objArr5[1])[0];
                                ((int[]) objArr61[0])[0] = i125;
                                ((int[]) objArr61[1])[0] = i126;
                                int i127 = (int) Runtime.getRuntime().totalMemory();
                                int i128 = ~i127;
                                int i129 = i124 + 486528676 + (((~((-104347673) | i128)) | 687867013) * 220) + (((~(i128 | (-381548859))) | 965068199) * (-440)) + ((i127 | (-104347673)) * 220);
                                int i130 = (i129 << 13) ^ i129;
                                int i131 = i130 ^ (i130 >>> 17);
                                ((int[]) objArr61[2])[0] = i131 ^ (i131 << 5);
                            }
                            return new com.assaabloy.seos.c.a.e.b();
                        }
                        new ArrayList().add((String) objArr3[2]);
                        throw null;
                    }
                    i2 = 2;
                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE21 == null) {
                        int i132 = 1217 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                        int i133 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                        char edgeSlop4 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        byte b50 = (byte) 0;
                        byte b51 = b50;
                        Object[] objArr62 = new Object[1];
                        k(b50, b51, (byte) (b51 | 8), objArr62);
                        objE21 = com.assaabloy.mobilekeys.api.internal.e.a(i132, i133, edgeSlop4, 1663354293, false, (String) objArr62[0], null);
                    }
                    ((Field) objE21).set(null, lValueOf6);
                    i3 = ((int[]) objArr[r12])[0];
                    i4 = ((int[]) objArr[4])[0];
                    if (i4 == i3) {
                        h = (f + 123) % 128;
                        Object[] objArr110 = new Object[10];
                        objArr110[4] = new int[]{i33};
                        objArr110[r12] = new int[]{i34};
                        objArr110[9] = new int[1];
                        int i310 = ((int[]) objArr[9])[0];
                        int i311 = ((int[]) objArr[4])[0];
                        int i312 = ((int[]) objArr[r12])[0];
                        String str29 = (String) objArr[5];
                        String str30 = (String) objArr[i22];
                        String str110 = (String) objArr[7];
                        String str111 = (String) objArr[1];
                        String str112 = (String) objArr[0];
                        String str113 = (String) objArr[6];
                        String str114 = (String) objArr[i2];
                        objArr110[5] = str29;
                        objArr110[i22] = str30;
                        objArr110[7] = str110;
                        objArr110[1] = str111;
                        objArr110[0] = str112;
                        objArr110[6] = str113;
                        objArr110[i2] = str114;
                        int iIdentityHashCode5 = System.identityHashCode(this);
                        int i313 = ~iIdentityHashCode5;
                        int i314 = i310 + 2086196138 + (((~((-590347643) | i313)) | (-398021385) | (~(590347642 | iIdentityHashCode5))) * (-564)) + ((~(iIdentityHashCode5 | (-344982017))) * 1128) + (((~((-398021385) | i313)) | (-935329659)) * 564);
                        int i315 = (i314 << 13) ^ i314;
                        int i316 = i315 ^ (i315 >>> 17);
                        ((int[]) objArr110[9])[0] = i316 ^ (i316 << 5);
                        i5 = 0;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((String) objArr[5]);
                        arrayList2.add((String) objArr[i22]);
                        arrayList2.add((String) objArr[7]);
                        arrayList2.add((String) objArr[1]);
                        arrayList2.add((String) objArr[0]);
                        arrayList2.add((String) objArr[6]);
                        arrayList2.add((String) objArr[i2]);
                        int[] iArr6 = new int[i4];
                        int i317 = i4 - 1;
                        iArr6[i317] = 1;
                        Toast.makeText((Context) null, iArr6[((i4 * i317) % 2) - 1], 1).show();
                        Object[] objArr111 = new Object[10];
                        objArr111[4] = new int[]{i41};
                        objArr111[r12] = new int[]{i42};
                        objArr111[9] = new int[1];
                        int i410 = ((int[]) objArr[9])[0];
                        int i411 = ((int[]) objArr[4])[0];
                        int i412 = ((int[]) objArr[r12])[0];
                        String str115 = (String) objArr[5];
                        String str116 = (String) objArr[i22];
                        String str117 = (String) objArr[7];
                        String str118 = (String) objArr[1];
                        String str119 = (String) objArr[0];
                        String str210 = (String) objArr[6];
                        String str211 = (String) objArr[i2];
                        objArr111[5] = str115;
                        objArr111[i22] = str116;
                        objArr111[7] = str117;
                        objArr111[1] = str118;
                        objArr111[0] = str119;
                        objArr111[6] = str210;
                        objArr111[i2] = str211;
                        int iMyTid4 = Process.myTid();
                        int i413 = ~((-17043973) | iMyTid4);
                        int i414 = ~iMyTid4;
                        int i415 = i410 + (-2073035438) + ((i413 | (~((-402664473) | i414))) * 920) + (((~((-568660583) | i414)) | 17043972) * 920) + (((~(iMyTid4 | (-402664473))) | (~((-17043973) | i414)) | (~((-551616611) | iMyTid4))) * 920);
                        int i416 = (i415 << 13) ^ i415;
                        int i417 = i416 ^ (i416 >>> 17);
                        i5 = 0;
                        ((int[]) objArr111[9])[0] = i417 ^ (i417 << 5);
                    }
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                    if (objE == null) {
                        int iIndexOf5 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5);
                        int iIndexOf6 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5) + 18;
                        char deadChar4 = (char) (3186 - KeyEvent.getDeadChar(i5, i5));
                        byte b52 = (byte) i5;
                        byte b110 = b52;
                        Object[] objArr112 = new Object[1];
                        k(b52, b110, (byte) (b110 | 8), objArr112);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf5, iIndexOf6, deadChar4, -335408735, false, (String) objArr112[i5], null);
                    }
                    j2 = ((Field) objE).getLong(null);
                    if (j2 == -1) {
                        Object[] objArr113 = new Object[1];
                        g("⎧㣕孻쓖\uf4f2墎浄ᨩ確䥿瀌鯊譫⢇ཪ\udef8鱡\f獵ἠ\ue47f≕䔢囁暰䉑", Color.alpha(0) + 26, objArr113);
                        Class<?> cls13 = Class.forName(((String) objArr113[0]).intern());
                        Object[] objArr114 = new Object[1];
                        g("㜒\uf656⧏쪒ꝯ䊙圬\u0ad5덊\uddfc큶ᦒ껳頋ཪ\udef8꒝Ꭰ", (ViewConfiguration.getFadingEdgeLength() >> 16) + 18, objArr114);
                        applicationContext = (Context) cls13.getMethod(((String) objArr114[0]).intern(), null).invoke(null, null);
                        if (applicationContext != null) {
                            i11 = h + 59;
                            f = i11 % 128;
                            if (i11 % 2 != 0) {
                                int i510 = 44 / 0;
                                if (applicationContext instanceof ContextWrapper) {
                                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                        applicationContext = null;
                                    }
                                }
                            } else if (applicationContext instanceof ContextWrapper) {
                                if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                    applicationContext = null;
                                }
                            }
                            applicationContext = applicationContext.getApplicationContext();
                        }
                        int iIntValue5 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                        Object[] objArr210 = new Object[4];
                        objArr210[i22] = 242427945;
                        objArr210[i2] = 0;
                        objArr210[1] = Integer.valueOf(iIntValue5);
                        objArr210[0] = applicationContext;
                        byte[] bArr4 = $$d;
                        Object[] objArr211 = new Object[1];
                        l((byte) (-bArr4[22]), (byte) 49, (byte) (bArr4[37] - 1), objArr211);
                        Class<?> cls14 = Class.forName((String) objArr211[0]);
                        byte b111 = bArr4[5];
                        byte b112 = (byte) (b111 - 3);
                        Object[] objArr212 = new Object[1];
                        l(b111, b112, (byte) (b112 | 49), objArr212);
                        String str212 = (String) objArr212[0];
                        Object[] objArr213 = new Object[1];
                        m(new int[]{0, 23, 0, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr213);
                        Class<?> cls15 = Class.forName((String) objArr213[0]);
                        Class cls16 = Integer.TYPE;
                        objArr2 = (Object[]) cls14.getMethod(str212, cls15, cls16, cls16, cls16).invoke(null, objArr210);
                        if (applicationContext != null) {
                            i10 = h + 77;
                            f = i10 % 128;
                            if (i10 % 2 != 0) {
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE4 == null) {
                                    int iIndexOf7 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                    int modifierMetaStateMask2 = 17 - ((byte) KeyEvent.getModifierMetaStateMask());
                                    char capsMode3 = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                                    byte b113 = (byte) 0;
                                    byte b114 = b113;
                                    Object[] objArr214 = new Object[1];
                                    k(b113, b114, (byte) (b114 + 5), objArr214);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf7, modifierMetaStateMask2, capsMode3, -319531486, false, (String) objArr214[0], null);
                                }
                                ((Field) objE4).set(null, objArr2);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue());
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE3 == null) {
                                    deadChar = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1105;
                                    size = (-16777198) - Color.rgb(0, 0, 0);
                                    c2 = (char) ((ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)) + 3185);
                                    byte b115 = (byte) 0;
                                    byte b116 = b115;
                                    Object[] objArr215 = new Object[1];
                                    k(b115, b116, (byte) (b116 | 8), objArr215);
                                    obj = objArr215[0];
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, size, c2, -335408735, false, (String) obj, null);
                                }
                            } else {
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE2 == null) {
                                    int edgeSlop5 = 1105 - (ViewConfiguration.getEdgeSlop() >> 16);
                                    int jumpTapTimeout4 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 18;
                                    char cResolveSize2 = (char) (View.resolveSize(0, 0) + 3186);
                                    byte b117 = (byte) 0;
                                    byte b210 = b117;
                                    Object[] objArr216 = new Object[1];
                                    k(b117, b210, (byte) (b210 + 5), objArr216);
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop5, jumpTapTimeout4, cResolveSize2, -319531486, false, (String) objArr216[0], null);
                                }
                                ((Field) objE2).set(null, objArr2);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE3 == null) {
                                    deadChar = KeyEvent.getDeadChar(0, 0) + 1105;
                                    size = View.MeasureSpec.getSize(0) + 18;
                                    c2 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 3185);
                                    byte b211 = (byte) 0;
                                    byte b212 = b211;
                                    Object[] objArr217 = new Object[1];
                                    k(b211, b212, (byte) (b212 | 8), objArr217);
                                    obj = objArr217[0];
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, size, c2, -335408735, false, (String) obj, null);
                                }
                            }
                            ((Field) objE3).set(null, lValueOf);
                        }
                    } else {
                        Object[] objArr115 = new Object[1];
                        g("⎧㣕孻쓖\uf4f2墎浄ᨩ確䥿瀌鯊譫⢇ཪ\udef8鱡\f獵ἠ\ue47f≕䔢囁暰䉑", Color.alpha(0) + 26, objArr115);
                        Class<?> cls17 = Class.forName(((String) objArr115[0]).intern());
                        Object[] objArr116 = new Object[1];
                        g("㜒\uf656⧏쪒ꝯ䊙圬\u0ad5덊\uddfc큶ᦒ껳頋ཪ\udef8꒝Ꭰ", (ViewConfiguration.getFadingEdgeLength() >> 16) + 18, objArr116);
                        applicationContext = (Context) cls17.getMethod(((String) objArr116[0]).intern(), null).invoke(null, null);
                        if (applicationContext != null) {
                            i11 = h + 59;
                            f = i11 % 128;
                            if (i11 % 2 != 0) {
                                int i511 = 44 / 0;
                                if (applicationContext instanceof ContextWrapper) {
                                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                        applicationContext = null;
                                    }
                                }
                            } else if (applicationContext instanceof ContextWrapper) {
                                if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                                    applicationContext = null;
                                }
                            }
                            applicationContext = applicationContext.getApplicationContext();
                        }
                        int iIntValue6 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                        Object[] objArr218 = new Object[4];
                        objArr218[i22] = 242427945;
                        objArr218[i2] = 0;
                        objArr218[1] = Integer.valueOf(iIntValue6);
                        objArr218[0] = applicationContext;
                        byte[] bArr5 = $$d;
                        Object[] objArr219 = new Object[1];
                        l((byte) (-bArr5[22]), (byte) 49, (byte) (bArr5[37] - 1), objArr219);
                        Class<?> cls18 = Class.forName((String) objArr219[0]);
                        byte b118 = bArr5[5];
                        byte b119 = (byte) (b118 - 3);
                        Object[] objArr2110 = new Object[1];
                        l(b118, b119, (byte) (b119 | 49), objArr2110);
                        String str213 = (String) objArr2110[0];
                        Object[] objArr2111 = new Object[1];
                        m(new int[]{0, 23, 0, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr2111);
                        Class<?> cls19 = Class.forName((String) objArr2111[0]);
                        Class cls110 = Integer.TYPE;
                        objArr2 = (Object[]) cls18.getMethod(str213, cls19, cls110, cls110, cls110).invoke(null, objArr218);
                        if (applicationContext != null) {
                            i10 = h + 77;
                            f = i10 % 128;
                            if (i10 % 2 != 0) {
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE4 == null) {
                                    int iIndexOf8 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                    int modifierMetaStateMask3 = 17 - ((byte) KeyEvent.getModifierMetaStateMask());
                                    char capsMode4 = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                                    byte b1110 = (byte) 0;
                                    byte b1111 = b1110;
                                    Object[] objArr2112 = new Object[1];
                                    k(b1110, b1111, (byte) (b1111 + 5), objArr2112);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf8, modifierMetaStateMask3, capsMode4, -319531486, false, (String) objArr2112[0], null);
                                }
                                ((Field) objE4).set(null, objArr2);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue());
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE3 == null) {
                                    deadChar = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1105;
                                    size = (-16777198) - Color.rgb(0, 0, 0);
                                    c2 = (char) ((ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)) + 3185);
                                    byte b1112 = (byte) 0;
                                    byte b1113 = b1112;
                                    Object[] objArr2113 = new Object[1];
                                    k(b1112, b1113, (byte) (b1113 | 8), objArr2113);
                                    obj = objArr2113[0];
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, size, c2, -335408735, false, (String) obj, null);
                                }
                            } else {
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE2 == null) {
                                    int edgeSlop6 = 1105 - (ViewConfiguration.getEdgeSlop() >> 16);
                                    int jumpTapTimeout5 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 18;
                                    char cResolveSize3 = (char) (View.resolveSize(0, 0) + 3186);
                                    byte b1114 = (byte) 0;
                                    byte b213 = b1114;
                                    Object[] objArr2114 = new Object[1];
                                    k(b1114, b213, (byte) (b213 + 5), objArr2114);
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop6, jumpTapTimeout5, cResolveSize3, -319531486, false, (String) objArr2114[0], null);
                                }
                                ((Field) objE2).set(null, objArr2);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE3 == null) {
                                    deadChar = KeyEvent.getDeadChar(0, 0) + 1105;
                                    size = View.MeasureSpec.getSize(0) + 18;
                                    c2 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 3185);
                                    byte b214 = (byte) 0;
                                    byte b215 = b214;
                                    Object[] objArr2115 = new Object[1];
                                    k(b214, b215, (byte) (b215 | 8), objArr2115);
                                    obj = objArr2115[0];
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, size, c2, -335408735, false, (String) obj, null);
                                }
                            }
                            ((Field) objE3).set(null, lValueOf);
                        }
                    }
                    i12 = ((int[]) objArr2[1])[0];
                    i13 = ((int[]) objArr2[0])[0];
                    if (i13 == i12) {
                        Object[] objArr220 = new Object[4];
                        objArr220[0] = new int[]{i57};
                        objArr220[1] = new int[]{i58};
                        objArr220[i22] = new int[1];
                        int i512 = ((int[]) objArr2[i22])[0];
                        int i513 = ((int[]) objArr2[0])[0];
                        int i514 = ((int[]) objArr2[1])[0];
                        objArr220[i2] = (String) objArr2[i2];
                        int iMyTid5 = Process.myTid();
                        int i515 = i512 + 107836808 + (((~((-586303224) | iMyTid5)) | (-141410222)) * (-964)) + (((~((~iMyTid5) | (-586303224))) | 580010066) * (-964));
                        int i610 = (i515 << 13) ^ i515;
                        int i611 = i610 ^ (i610 >>> 17);
                        ((int[]) objArr220[i22])[0] = i611 ^ (i611 << 5);
                        i14 = 0;
                    } else {
                        int[] iArr7 = new int[i13];
                        int i612 = i13 - 1;
                        iArr7[i612] = 1;
                        Toast.makeText((Context) null, iArr7[((i13 * i612) % 2) - 1], 1).show();
                        Object[] objArr221 = new Object[4];
                        objArr221[0] = new int[]{i64};
                        objArr221[1] = new int[]{i65};
                        objArr221[i22] = new int[1];
                        int i613 = ((int[]) objArr2[i22])[0];
                        int i614 = ((int[]) objArr2[0])[0];
                        int i615 = ((int[]) objArr2[1])[0];
                        objArr221[i2] = (String) objArr2[i2];
                        int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                        int i616 = i613 + ((((~((-371080595) | iFreeMemory2)) | 35533952) * (-283)) - 2101080028) + ((~(iFreeMemory2 | (-335546643))) * 283);
                        int i617 = (i616 << 13) ^ i616;
                        int i618 = i617 ^ (i617 >>> 17);
                        i14 = 0;
                        ((int[]) objArr221[i22])[0] = i618 ^ (i618 << 5);
                    }
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE5 == null) {
                        int deadChar5 = 1105 - KeyEvent.getDeadChar(i14, i14);
                        int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i14) + 18;
                        char cAxisFromString2 = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                        byte b216 = (byte) i14;
                        byte b217 = b216;
                        Object[] objArr310 = new Object[1];
                        k(b216, b217, (byte) (b217 | 6), objArr310);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar5, offsetBefore2, cAxisFromString2, -320442717, false, (String) objArr310[i14], null);
                    }
                    j3 = ((Field) objE5).getLong(null);
                    if (j3 == -1) {
                        int iIntValue7 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                        Object[] objArr311 = new Object[i2];
                        objArr311[1] = 406038226;
                        objArr311[0] = Integer.valueOf(iIntValue7);
                        byte[] bArr6 = $$d;
                        Object[] objArr312 = new Object[1];
                        l((byte) (-bArr6[22]), bArr6[25], (byte) 49, objArr312);
                        Class<?> cls20 = Class.forName((String) objArr312[0]);
                        byte b218 = (byte) (-bArr6[22]);
                        Object[] objArr313 = new Object[1];
                        l(b218, (byte) (b218 - 2), bArr6[41], objArr313);
                        String str214 = (String) objArr313[0];
                        Class cls21 = Integer.TYPE;
                        objArr3 = (Object[]) cls20.getMethod(str214, cls21, cls21).invoke(null, objArr311);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE6 == null) {
                            int gidForName2 = 1104 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                            int i710 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            char cCombineMeasuredStates2 = (char) (3186 - View.combineMeasuredStates(0, 0));
                            byte b219 = (byte) 0;
                            byte b220 = b219;
                            Object[] objArr314 = new Object[1];
                            k(b219, b220, b220, objArr314);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName2, i710, cCombineMeasuredStates2, -323822119, false, (String) objArr314[0], null);
                        }
                        ((Field) objE6).set(null, objArr3);
                        Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE7 == null) {
                            int i711 = 1105 - (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1));
                            int iAxisFromString2 = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char cIndexOf3 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                            byte b310 = (byte) 0;
                            byte b311 = b310;
                            Object[] objArr315 = new Object[1];
                            k(b310, b311, (byte) (b311 | 6), objArr315);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i711, iAxisFromString2, cIndexOf3, -320442717, false, (String) objArr315[0], null);
                        }
                        ((Field) objE7).set(null, lValueOf7);
                    } else {
                        int iIntValue8 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                        Object[] objArr316 = new Object[i2];
                        objArr316[1] = 406038226;
                        objArr316[0] = Integer.valueOf(iIntValue8);
                        byte[] bArr7 = $$d;
                        Object[] objArr317 = new Object[1];
                        l((byte) (-bArr7[22]), bArr7[25], (byte) 49, objArr317);
                        Class<?> cls22 = Class.forName((String) objArr317[0]);
                        byte b2110 = (byte) (-bArr7[22]);
                        Object[] objArr318 = new Object[1];
                        l(b2110, (byte) (b2110 - 2), bArr7[41], objArr318);
                        String str215 = (String) objArr318[0];
                        Class cls23 = Integer.TYPE;
                        objArr3 = (Object[]) cls22.getMethod(str215, cls23, cls23).invoke(null, objArr316);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE6 == null) {
                            int gidForName3 = 1104 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                            int i712 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            char cCombineMeasuredStates3 = (char) (3186 - View.combineMeasuredStates(0, 0));
                            byte b2111 = (byte) 0;
                            byte b221 = b2111;
                            Object[] objArr319 = new Object[1];
                            k(b2111, b221, b221, objArr319);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName3, i712, cCombineMeasuredStates3, -323822119, false, (String) objArr319[0], null);
                        }
                        ((Field) objE6).set(null, objArr3);
                        Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE7 == null) {
                            int i713 = 1105 - (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1));
                            int iAxisFromString3 = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char cIndexOf4 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                            byte b312 = (byte) 0;
                            byte b313 = b312;
                            Object[] objArr3110 = new Object[1];
                            k(b312, b313, (byte) (b313 | 6), objArr3110);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i713, iAxisFromString3, cIndexOf4, -320442717, false, (String) objArr3110[0], null);
                        }
                        ((Field) objE7).set(null, lValueOf8);
                    }
                    if (((int[]) objArr3[0])[0] == ((int[]) objArr3[1])[0]) {
                        Object[] objArr320 = new Object[4];
                        objArr320[0] = new int[]{i78};
                        objArr320[1] = new int[]{i79};
                        objArr320[i22] = new int[1];
                        int i714 = ((int[]) objArr3[i22])[0];
                        int i715 = ((int[]) objArr3[0])[0];
                        int i716 = ((int[]) objArr3[1])[0];
                        objArr320[2] = (String) objArr3[2];
                        int i810 = ~(Process.myUid() | (-126794420));
                        int i811 = i714 + 158644604 + (((-854507865) | i810) * (-220)) + ((i810 | 83901091) * 220) + 277528728;
                        int i812 = (i811 << 13) ^ i811;
                        int i813 = i812 ^ (i812 >>> 17);
                        ((int[]) objArr320[i22])[0] = i813 ^ (i813 << 5);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE8 == null) {
                            int iArgb2 = Color.argb(0, 0, 0, 0) + 1105;
                            int touchSlop2 = 18 - (ViewConfiguration.getTouchSlop() >> 8);
                            char cNormalizeMetaState2 = (char) (KeyEvent.normalizeMetaState(0) + 3186);
                            byte b314 = (byte) 0;
                            byte b315 = b314;
                            Object[] objArr321 = new Object[1];
                            k(b314, b315, (byte) (b315 | 7), objArr321);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb2, touchSlop2, cNormalizeMetaState2, -334464736, false, (String) objArr321[0], null);
                        }
                        j4 = ((Field) objE8).getLong(null);
                        if (j4 == -1) {
                            Object[] objArr410 = new Object[1];
                            g("⎧㣕孻쓖\uf4f2墎浄ᨩ確䥿瀌鯊譫⢇ཪ\udef8鱡\f獵ἠ\ue47f≕䔢囁暰䉑", View.MeasureSpec.getSize(0) + 26, objArr410);
                            Class<?> cls24 = Class.forName(((String) objArr410[0]).intern());
                            Object[] objArr411 = new Object[1];
                            g("㜒\uf656⧏쪒ꝯ䊙圬\u0ad5덊\uddfc큶ᦒ껳頋ཪ\udef8꒝Ꭰ", 18 - View.MeasureSpec.getSize(0), objArr411);
                            applicationContext2 = (Context) cls24.getMethod(((String) objArr411[0]).intern(), null).invoke(null, null);
                            if (applicationContext2 != null) {
                                if (applicationContext2 instanceof ContextWrapper) {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                } else {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                }
                            }
                            int iIntValue9 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                            Object[] objArr412 = new Object[i22];
                            objArr412[2] = -699049221;
                            objArr412[1] = Integer.valueOf(iIntValue9);
                            objArr412[0] = applicationContext2;
                            byte[] bArr8 = $$d;
                            Object[] objArr413 = new Object[1];
                            l((byte) (-bArr8[22]), (byte) 37, bArr8[41], objArr413);
                            Class<?> cls25 = Class.forName((String) objArr413[0]);
                            byte b316 = (byte) (bArr8[37] - 1);
                            byte b317 = b316;
                            Object[] objArr414 = new Object[1];
                            l(b316, b317, (byte) (b317 | 111), objArr414);
                            String str216 = (String) objArr414[0];
                            Object[] objArr415 = new Object[1];
                            m(new int[]{0, 23, 0, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr415);
                            Class<?> cls26 = Class.forName((String) objArr415[0]);
                            Class cls111 = Integer.TYPE;
                            objArr4 = (Object[]) cls25.getMethod(str216, cls26, cls111, cls111).invoke(null, objArr412);
                            if (applicationContext2 != null) {
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE9 == null) {
                                    int iResolveSize2 = 1105 - View.resolveSize(0, 0);
                                    int i910 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 18;
                                    char cIndexOf5 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                                    byte b318 = (byte) 0;
                                    Object[] objArr416 = new Object[1];
                                    k(b318, b318, (byte) $$a.length, objArr416);
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize2, i910, cIndexOf5, -319111259, false, (String) objArr416[0], null);
                                }
                                ((Field) objE9).set(null, objArr4);
                                Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                if (objE10 == null) {
                                    int i911 = (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)) + 1105;
                                    int i912 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18;
                                    char cKeyCodeFromString2 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                    byte b319 = (byte) 0;
                                    byte b320 = b319;
                                    Object[] objArr417 = new Object[1];
                                    k(b319, b320, (byte) (b320 | 7), objArr417);
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i911, i912, cKeyCodeFromString2, -334464736, false, (String) objArr417[0], null);
                                }
                                ((Field) objE10).set(null, lValueOf9);
                            }
                        } else {
                            Object[] objArr418 = new Object[1];
                            g("⎧㣕孻쓖\uf4f2墎浄ᨩ確䥿瀌鯊譫⢇ཪ\udef8鱡\f獵ἠ\ue47f≕䔢囁暰䉑", View.MeasureSpec.getSize(0) + 26, objArr418);
                            Class<?> cls27 = Class.forName(((String) objArr418[0]).intern());
                            Object[] objArr419 = new Object[1];
                            g("㜒\uf656⧏쪒ꝯ䊙圬\u0ad5덊\uddfc큶ᦒ껳頋ཪ\udef8꒝Ꭰ", 18 - View.MeasureSpec.getSize(0), objArr419);
                            applicationContext2 = (Context) cls27.getMethod(((String) objArr419[0]).intern(), null).invoke(null, null);
                            if (applicationContext2 != null) {
                                if (applicationContext2 instanceof ContextWrapper) {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                } else {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                }
                            }
                            int iIntValue10 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                            Object[] objArr4110 = new Object[i22];
                            objArr4110[2] = -699049221;
                            objArr4110[1] = Integer.valueOf(iIntValue10);
                            objArr4110[0] = applicationContext2;
                            byte[] bArr9 = $$d;
                            Object[] objArr4111 = new Object[1];
                            l((byte) (-bArr9[22]), (byte) 37, bArr9[41], objArr4111);
                            Class<?> cls28 = Class.forName((String) objArr4111[0]);
                            byte b3110 = (byte) (bArr9[37] - 1);
                            byte b3111 = b3110;
                            Object[] objArr4112 = new Object[1];
                            l(b3110, b3111, (byte) (b3111 | 111), objArr4112);
                            String str217 = (String) objArr4112[0];
                            Object[] objArr4113 = new Object[1];
                            m(new int[]{0, 23, 0, 12}, false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", objArr4113);
                            Class<?> cls29 = Class.forName((String) objArr4113[0]);
                            Class cls112 = Integer.TYPE;
                            objArr4 = (Object[]) cls28.getMethod(str217, cls29, cls112, cls112).invoke(null, objArr4110);
                            if (applicationContext2 != null) {
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE9 == null) {
                                    int iResolveSize3 = 1105 - View.resolveSize(0, 0);
                                    int i913 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 18;
                                    char cIndexOf6 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                                    byte b3112 = (byte) 0;
                                    Object[] objArr4114 = new Object[1];
                                    k(b3112, b3112, (byte) $$a.length, objArr4114);
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize3, i913, cIndexOf6, -319111259, false, (String) objArr4114[0], null);
                                }
                                ((Field) objE9).set(null, objArr4);
                                Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                if (objE10 == null) {
                                    int i914 = (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)) + 1105;
                                    int i915 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18;
                                    char cKeyCodeFromString3 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                    byte b3113 = (byte) 0;
                                    byte b321 = b3113;
                                    Object[] objArr4115 = new Object[1];
                                    k(b3113, b321, (byte) (b321 | 7), objArr4115);
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i914, i915, cKeyCodeFromString3, -334464736, false, (String) objArr4115[0], null);
                                }
                                ((Field) objE10).set(null, lValueOf10);
                            }
                        }
                        i15 = ((int[]) objArr4[1])[0];
                        i16 = ((int[]) objArr4[0])[0];
                        if (i16 == i15) {
                            Object[] objArr513 = {new int[]{i96}, new int[]{i97}, str25, new int[1]};
                            int i916 = ((int[]) objArr4[3])[0];
                            int i917 = ((int[]) objArr4[0])[0];
                            int i918 = ((int[]) objArr4[1])[0];
                            String str218 = (String) objArr4[2];
                            int iIdentityHashCode6 = System.identityHashCode(this);
                            int i919 = ~iIdentityHashCode6;
                            int i920 = i916 + 333279032 + ((~(153619195 | i919)) * 979) + ((iIdentityHashCode6 | 881332640) * (-979)) + (((~(iIdentityHashCode6 | 153619195)) | (~(i919 | 881332640))) * 979);
                            int i1010 = (i920 << 13) ^ i920;
                            int i1011 = i1010 ^ (i1010 >>> 17);
                            i17 = 0;
                            ((int[]) objArr513[3])[0] = i1011 ^ (i1011 << 5);
                        } else {
                            Toast.makeText((Context) null, i16 / (((i16 - 1) * i16) % 2), 0).show();
                            Object[] objArr514 = {new int[]{i103}, new int[]{i104}, str26, new int[1]};
                            int i1012 = ((int[]) objArr4[3])[0];
                            int i1013 = ((int[]) objArr4[0])[0];
                            int i1014 = ((int[]) objArr4[1])[0];
                            String str219 = (String) objArr4[2];
                            int iIdentityHashCode7 = System.identityHashCode(this);
                            int i1015 = ~iIdentityHashCode7;
                            int i1016 = i1012 + (((~((-37814277) | i1015)) | (~(652211836 | iIdentityHashCode7))) * 988) + 580970304 + (((~(iIdentityHashCode7 | (-113315885))) | 75501608 | (~(i1015 | 652211836))) * 988);
                            int i1017 = (i1016 << 13) ^ i1016;
                            int i1018 = i1017 ^ (i1017 >>> 17);
                            i17 = 0;
                            ((int[]) objArr514[3])[0] = i1018 ^ (i1018 << 5);
                        }
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE11 == null) {
                            int packedPositionChild3 = ExpandableListView.getPackedPositionChild(r10) + 1294;
                            int jumpTapTimeout6 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                            char cLastIndexOf2 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i17, i17) + 1);
                            byte b413 = (byte) i17;
                            Object[] objArr515 = new Object[1];
                            k(b413, b413, (byte) $$a.length, objArr515);
                            objE11 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild3, jumpTapTimeout6, cLastIndexOf2, 844058451, false, (String) objArr515[i17], null);
                        }
                        j5 = ((Field) objE11).getLong(null);
                        if (j5 != -1) {
                            i20 = h + 117;
                            f = i20 % 128;
                            if (i20 % 2 != 0) {
                                Object[] objArr516 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1765759494};
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                                if (objE12 == null) {
                                    int i1110 = (SystemClock.elapsedRealtimeNanos() > r10 ? 1 : (SystemClock.elapsedRealtimeNanos() == r10 ? 0 : -1)) + 1292;
                                    int keyRepeatTimeout3 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                                    char mode3 = (char) View.MeasureSpec.getMode(0);
                                    byte b414 = (byte) 0;
                                    byte b415 = b414;
                                    Object[] objArr517 = new Object[1];
                                    k(b414, b415, (byte) (b415 | 7), objArr517);
                                    String str220 = (String) objArr517[0];
                                    Class cls113 = Integer.TYPE;
                                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i1110, keyRepeatTimeout3, mode3, -753260241, false, str220, new Class[]{cls113, cls113});
                                }
                                objArr5 = (Object[]) ((Method) objE12).invoke(null, objArr516);
                                objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                if (objE13 == null) {
                                    int fadingEdgeLength5 = 1293 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                    int scrollDefaultDelay3 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                                    char fadingEdgeLength6 = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                                    byte b416 = (byte) 0;
                                    byte b417 = b416;
                                    Object[] objArr518 = new Object[1];
                                    k(b416, b417, (byte) (b417 | 8), objArr518);
                                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength5, scrollDefaultDelay3, fadingEdgeLength6, 899096927, false, (String) objArr518[0], null);
                                }
                                ((Field) objE13).set(null, objArr5);
                                Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                                if (objE14 == null) {
                                    int keyRepeatDelay3 = 1293 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                                    int edgeSlop7 = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                                    char cRed3 = (char) Color.red(0);
                                    byte b418 = (byte) 0;
                                    Object[] objArr519 = new Object[1];
                                    k(b418, b418, (byte) $$a.length, objArr519);
                                    objE14 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay3, edgeSlop7, cRed3, 844058451, false, (String) objArr519[0], null);
                                }
                                ((Field) objE14).set(null, lValueOf11);
                            } else {
                                Object[] objArr5110 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1765759494};
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                                if (objE12 == null) {
                                    int i1111 = (SystemClock.elapsedRealtimeNanos() > r10 ? 1 : (SystemClock.elapsedRealtimeNanos() == r10 ? 0 : -1)) + 1292;
                                    int keyRepeatTimeout4 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                                    char mode4 = (char) View.MeasureSpec.getMode(0);
                                    byte b419 = (byte) 0;
                                    byte b4110 = b419;
                                    Object[] objArr5111 = new Object[1];
                                    k(b419, b4110, (byte) (b4110 | 7), objArr5111);
                                    String str221 = (String) objArr5111[0];
                                    Class cls114 = Integer.TYPE;
                                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i1111, keyRepeatTimeout4, mode4, -753260241, false, str221, new Class[]{cls114, cls114});
                                }
                                objArr5 = (Object[]) ((Method) objE12).invoke(null, objArr5110);
                                objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                if (objE13 == null) {
                                    int fadingEdgeLength7 = 1293 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                    int scrollDefaultDelay4 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                                    char fadingEdgeLength8 = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                                    byte b4111 = (byte) 0;
                                    byte b4112 = b4111;
                                    Object[] objArr5112 = new Object[1];
                                    k(b4111, b4112, (byte) (b4112 | 8), objArr5112);
                                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength7, scrollDefaultDelay4, fadingEdgeLength8, 899096927, false, (String) objArr5112[0], null);
                                }
                                ((Field) objE13).set(null, objArr5);
                                Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                                if (objE14 == null) {
                                    int keyRepeatDelay4 = 1293 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                                    int edgeSlop8 = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                                    char cRed4 = (char) Color.red(0);
                                    byte b4113 = (byte) 0;
                                    Object[] objArr5113 = new Object[1];
                                    k(b4113, b4113, (byte) $$a.length, objArr5113);
                                    objE14 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay4, edgeSlop8, cRed4, 844058451, false, (String) objArr5113[0], null);
                                }
                                ((Field) objE14).set(null, lValueOf12);
                            }
                        } else {
                            Object[] objArr5114 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1765759494};
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                            if (objE12 == null) {
                                int i1112 = (SystemClock.elapsedRealtimeNanos() > r10 ? 1 : (SystemClock.elapsedRealtimeNanos() == r10 ? 0 : -1)) + 1292;
                                int keyRepeatTimeout5 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                                char mode5 = (char) View.MeasureSpec.getMode(0);
                                byte b4114 = (byte) 0;
                                byte b4115 = b4114;
                                Object[] objArr5115 = new Object[1];
                                k(b4114, b4115, (byte) (b4115 | 7), objArr5115);
                                String str222 = (String) objArr5115[0];
                                Class cls115 = Integer.TYPE;
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i1112, keyRepeatTimeout5, mode5, -753260241, false, str222, new Class[]{cls115, cls115});
                            }
                            objArr5 = (Object[]) ((Method) objE12).invoke(null, objArr5114);
                            objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE13 == null) {
                                int fadingEdgeLength9 = 1293 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                int scrollDefaultDelay5 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                                char fadingEdgeLength10 = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                                byte b4116 = (byte) 0;
                                byte b4117 = b4116;
                                Object[] objArr5116 = new Object[1];
                                k(b4116, b4117, (byte) (b4117 | 8), objArr5116);
                                objE13 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength9, scrollDefaultDelay5, fadingEdgeLength10, 899096927, false, (String) objArr5116[0], null);
                            }
                            ((Field) objE13).set(null, objArr5);
                            Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                            if (objE14 == null) {
                                int keyRepeatDelay5 = 1293 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                                int edgeSlop9 = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                                char cRed5 = (char) Color.red(0);
                                byte b4118 = (byte) 0;
                                Object[] objArr5117 = new Object[1];
                                k(b4118, b4118, (byte) $$a.length, objArr5117);
                                objE14 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay5, edgeSlop9, cRed5, 844058451, false, (String) objArr5117[0], null);
                            }
                            ((Field) objE14).set(null, lValueOf13);
                        }
                        obj2 = objArr5[1];
                        i18 = ((int[]) obj2)[0];
                        obj3 = objArr5[0];
                        i19 = ((int[]) obj3)[0];
                        if (i19 == i18) {
                            f = (h + 57) % 128;
                            Object[] objArr63 = {new int[1], new int[1], new int[1]};
                            int i1113 = ((int[]) objArr5[2])[0];
                            int i1114 = ((int[]) obj3)[0];
                            int i1115 = ((int[]) obj2)[0];
                            ((int[]) objArr63[0])[0] = i1114;
                            ((int[]) objArr63[1])[0] = i1115;
                            int iMyTid6 = Process.myTid();
                            int i1210 = i1113 + 1377925360 + (((-281510801) | iMyTid6) * (-627)) + (((~(318757776 | iMyTid6)) | 902277117) * (-627)) + (((~(iMyTid6 | 902277117)) | (~((~iMyTid6) | (-318757777)))) * 627);
                            int i1211 = (i1210 << 13) ^ i1210;
                            int i1212 = i1211 ^ (i1211 >>> 17);
                            ((int[]) objArr63[2])[0] = i1212 ^ (i1212 << 5);
                        } else {
                            int[] iArr8 = new int[i19];
                            int i1213 = i19 - 1;
                            iArr8[i1213] = 1;
                            Toast.makeText((Context) null, iArr8[((i19 * i1213) % 2) - 1], 1).show();
                            Object[] objArr64 = {new int[1], new int[1], new int[1]};
                            int i1214 = ((int[]) objArr5[2])[0];
                            int i1215 = ((int[]) objArr5[0])[0];
                            int i1216 = ((int[]) objArr5[1])[0];
                            ((int[]) objArr64[0])[0] = i1215;
                            ((int[]) objArr64[1])[0] = i1216;
                            int i1217 = (int) Runtime.getRuntime().totalMemory();
                            int i1218 = ~i1217;
                            int i1219 = i1214 + 486528676 + (((~((-104347673) | i1218)) | 687867013) * 220) + (((~(i1218 | (-381548859))) | 965068199) * (-440)) + ((i1217 | (-104347673)) * 220);
                            int i134 = (i1219 << 13) ^ i1219;
                            int i135 = i134 ^ (i134 >>> 17);
                            ((int[]) objArr64[2])[0] = i135 ^ (i135 << 5);
                        }
                        return new com.assaabloy.seos.c.a.e.b();
                    }
                    new ArrayList().add((String) objArr3[2]);
                    throw null;
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
                Object[] objArr65 = new Object[3];
                objArr65[i2] = -1298859486;
                objArr65[1] = 0;
                objArr65[r0] = Integer.valueOf(iIntValue);
                Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE22 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1218;
                    int i136 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 18;
                    char cArgb = (char) Color.argb(0, 0, 0, 0);
                    byte b53 = (byte) 0;
                    byte b54 = b53;
                    Object[] objArr66 = new Object[1];
                    k(b53, b54, (byte) (b54 | 7), objArr66);
                    String str31 = (String) objArr66[0];
                    Class cls30 = Integer.TYPE;
                    objE22 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, i136, cArgb, -1463968880, false, str31, new Class[]{cls30, cls30, cls30});
                }
                objArr = (Object[]) ((Method) objE22).invoke(null, objArr65);
                Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE23 == null) {
                    int offsetBefore3 = 1217 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int packedPositionType = 19 - ExpandableListView.getPackedPositionType(r10);
                    char c10 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1);
                    byte b55 = (byte) 0;
                    Object[] objArr67 = new Object[1];
                    k(b55, b55, (byte) $$a.length, objArr67);
                    objE23 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore3, packedPositionType, c10, 1662870441, false, (String) objArr67[0], null);
                }
                ((Field) objE23).set(null, objArr);
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
            f2 = 0.0f;
            iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
        }
    };

    EccPublicKey a(byte[] bArr);

    SymmetricKey c(byte[] bArr);

    EccKeyPair e();

    EccPrivateKey e(byte[] bArr);

    SymmetricKey e(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr);
}
