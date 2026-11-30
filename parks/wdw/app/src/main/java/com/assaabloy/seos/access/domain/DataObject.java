package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.h;
import com.e.b.i;
import java.io.IOException;
import java.lang.reflect.Method;
import org.bouncycastle.asn1.ASN1InputStream;

/* JADX INFO: loaded from: classes13.dex */
public class DataObject extends WritableSeosObjectBase {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static long b;
    private static int c;
    private static int d;
    private static int e;

    /* JADX INFO: renamed from: com.assaabloy.seos.access.domain.DataObject$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$seos$access$domain$DataObject$Verifier;

        static {
            int[] iArr = new int[Verifier.values().length];
            $SwitchMap$com$assaabloy$seos$access$domain$DataObject$Verifier = iArr;
            try {
                iArr[Verifier.SeosInputStream.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$domain$DataObject$Verifier[Verifier.Asn1InputStream.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$domain$DataObject$Verifier[Verifier.AllowEverything.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class Parser implements Parsable<DataObject> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static boolean a;
        private static int b;
        private static boolean c;
        private static char[] d;
        private static char[] e;
        private static int g;
        private static char h;
        private static int j;
        private final Verifier verifier;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, int r7, byte r8) {
            /*
                int r6 = r6 * 4
                int r6 = 3 - r6
                int r7 = r7 * 3
                int r0 = r7 + 1
                int r8 = 103 - r8
                byte[] r1 = com.assaabloy.seos.access.domain.DataObject.Parser.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L16
                r3 = r1
                r4 = r2
                r1 = r8
                r8 = r6
                goto L2e
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r8
                r0[r3] = r4
                int r6 = r6 + 1
                if (r3 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L24:
                int r3 = r3 + 1
                r4 = r1[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L2e:
                int r6 = r6 + r1
                r1 = r8
                r8 = r6
                r6 = r1
                r1 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DataObject.Parser.$$c(short, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            j = 1;
            e = new char[]{10325, 10350, 10305, 10311, 10265, 10332, 10322, 10348, 10306, 10333, 10326, 10307, 10310, 10327, 10242, 10271, 10343, 10367, 10329, 10335, 10331, 10252, 10361, 10250, 10254, 10323, 10328, 10287, 10355, 10349, 10320, 10267, 10360, 10338, 10364, 10330, 10324, 10362, 10358, 10321, 10246, 10253};
            b = 359803087;
            c = true;
            a = true;
            d = new char[]{62940, 62933, 62932, 62953, 62951, 62883, 62930, 62935, 62886, 62947, 62929, 62961, 62962, 62969, 62894, 62964, 62970, 62966, 62956, 62911, 62957, 62945, 62943, 62972, 62952, 62938, 62941, 62944, 62923, 62967, 62950, 62954, 62928, 62915, 62960, 62918, 62974, 62965, 62955, 62968, 62934, 62949, 62899, 62973, 62890, 62942, 62912, 62909, 62931};
            h = (char) 49166;
        }

        Parser() {
            this(Verifier.Asn1InputStream);
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] c(android.content.Context r30, int r31, int r32) {
            /*
                Method dump skipped, instruction units count: 2685
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DataObject.Parser.c(android.content.Context, int, int):java.lang.Object[]");
        }

        private static void f(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
            char[] charArray;
            String str3 = str2;
            boolean z = true;
            int i2 = $10 + 1;
            $11 = i2 % 128;
            Object bytes = str3;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            if (str != null) {
                int i3 = $10 + 109;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            i iVar = new i();
            char[] cArr2 = e;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i4 = 0;
                while (i4 < length) {
                    try {
                        boolean z2 = z;
                        Object[] objArr2 = {Integer.valueOf(cArr2[i4])};
                        Object objE = e.e(-1324525669);
                        if (objE == null) {
                            objE = e.a(282 - (ViewConfiguration.getPressedStateDuration() >> 16), 47 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr3[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i4++;
                        z = z2;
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
            boolean z3 = z;
            Object[] objArr3 = {Integer.valueOf(b)};
            Object objE2 = e.e(-1931699853);
            if (objE2 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE2 = e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1677, View.resolveSizeAndState(0, 0, 0) + 20, (char) (8384 - View.combineMeasuredStates(0, 0)), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (a) {
                $11 = ($10 + 59) % 128;
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr4 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i5 = iVar.a;
                    int i10 = iVar.d;
                    if (i5 >= i10) {
                        String str4 = new String(cArr4);
                        $10 = ($11 + 31) % 128;
                        objArr[0] = str4;
                        return;
                    }
                    cArr4[i5] = (char) (cArr2[bArr[(i10 - 1) - i5] + i] - iIntValue);
                    Object[] objArr4 = new Object[2];
                    objArr4[z3 ? 1 : 0] = iVar;
                    objArr4[0] = iVar;
                    Object objE3 = e.e(451187971);
                    if (objE3 == null) {
                        objE3 = e.a(236 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 46 - View.MeasureSpec.getMode(0), (char) (41137 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            } else if (c) {
                int length3 = cArr.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                $10 = ($11 + 55) % 128;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    cArr5[i11] = (char) (cArr2[cArr[(i12 - 1) - i11] - i] - iIntValue);
                    Object[] objArr5 = new Object[2];
                    objArr5[z3 ? 1 : 0] = iVar;
                    objArr5[0] = iVar;
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a((ViewConfiguration.getEdgeSlop() >> 16) + 236, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 46, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr6 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i13] = (char) (cArr2[iArr[(i14 - 1) - i13] - i] - iIntValue);
                        iVar.a = i13 + 1;
                    }
                }
            }
        }

        private static void i(String str, byte b2, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2;
            char c2;
            int i3;
            int length;
            char[] cArr;
            int i4 = $11;
            $10 = (i4 + 113) % 128;
            if (str != null) {
                int i5 = i4 + 75;
                $10 = i5 % 128;
                if (i5 % 2 != 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            f fVar = new f();
            char[] cArr3 = d;
            Class cls = Integer.TYPE;
            char c3 = '0';
            char c4 = '\t';
            int i10 = 0;
            if (cArr3 != null) {
                int i11 = $11 + 9;
                $10 = i11 % 128;
                if (i11 % 2 != 0) {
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
                        Object objE = e.e(-725354824);
                        if (objE == null) {
                            byte b3 = (byte) i10;
                            byte b4 = b3;
                            objE = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c3) + 2119, 20 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 15337), 1923600289, false, $$c(b3, b4, (byte) (b4 | 33)), new Class[]{cls});
                        }
                        cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i12++;
                        c4 = c4;
                        i10 = i10;
                        c3 = '0';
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
            char c5 = c4;
            int i13 = i10;
            Object[] objArr3 = {Integer.valueOf(h)};
            Object objE2 = e.e(-725354824);
            if (objE2 == null) {
                byte b5 = (byte) i13;
                byte b10 = b5;
                objE2 = e.a(View.MeasureSpec.getSize(i13) + 2118, 21 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((Process.myPid() >> 22) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 | 33)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr2[i2] - b2);
            } else {
                i2 = i;
            }
            char c10 = 1;
            if (i2 > 1) {
                int i14 = $11 + 101;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    fVar.a = 1;
                } else {
                    fVar.a = 0;
                }
                while (true) {
                    int i15 = fVar.a;
                    if (i15 >= i2) {
                        break;
                    }
                    char c11 = cArr2[i15];
                    fVar.c = c11;
                    char c12 = cArr2[i15 + 1];
                    fVar.d = c12;
                    if (c11 == c12) {
                        $11 = ($10 + 37) % 128;
                        cArr4[i15] = (char) (c11 - b2);
                        cArr4[i15 + 1] = (char) (c12 - b2);
                        c2 = c10;
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = fVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = fVar;
                        objArr4[c5] = fVar;
                        objArr4[8] = Integer.valueOf(cCharValue);
                        objArr4[7] = fVar;
                        objArr4[6] = fVar;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = fVar;
                        objArr4[3] = fVar;
                        objArr4[r3] = Integer.valueOf(cCharValue);
                        objArr4[c10] = fVar;
                        c2 = c10;
                        objArr4[0] = fVar;
                        Object objE3 = e.e(1841057700);
                        if (objE3 == null) {
                            int i16 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2385;
                            int i17 = 17 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 4680);
                            Class cls2 = Integer.TYPE;
                            objE3 = e.a(i16, i17, cIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i18 = fVar.j;
                        if (iIntValue == i18) {
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[c5] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[2] = Integer.valueOf(cCharValue);
                            objArr5[c2] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = e.e(484423241);
                            if (objE4 == null) {
                                int i19 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1198;
                                int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 18;
                                char c13 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                byte b11 = (byte) 0;
                                byte b12 = b11;
                                String str$$c = $$c(b11, b12, (byte) (b12 | 34));
                                Class cls3 = Integer.TYPE;
                                objE4 = e.a(i19, jumpTapTimeout, c13, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i20 = (fVar.e * cCharValue) + fVar.j;
                            int i21 = fVar.a;
                            cArr4[i21] = cArr3[iIntValue2];
                            cArr4[i21 + 1] = cArr3[i20];
                        } else {
                            int i22 = fVar.b;
                            int i23 = fVar.e;
                            if (i22 == i23) {
                                int i24 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i24;
                                int i25 = ((i18 + cCharValue) - 1) % cCharValue;
                                fVar.j = i25;
                                int i26 = (i23 * cCharValue) + i25;
                                int i27 = fVar.a;
                                cArr4[i27] = cArr3[(i22 * cCharValue) + i24];
                                cArr4[i27 + 1] = cArr3[i26];
                                i3 = $11 + 13;
                            } else {
                                int i28 = (i22 * cCharValue) + i18;
                                int i29 = (i23 * cCharValue) + fVar.h;
                                int i30 = fVar.a;
                                cArr4[i30] = cArr3[i28];
                                cArr4[i30 + 1] = cArr3[i29];
                                i3 = $11 + 57;
                            }
                            $10 = i3 % 128;
                        }
                    }
                    fVar.a += 2;
                    c10 = c2;
                }
            }
            for (int i31 = 0; i31 < i; i31++) {
                cArr4[i31] = (char) (cArr4[i31] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        }

        static void init$0() {
            $$a = new byte[]{123, 88, -28, 122};
            $$b = 234;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            g = (j + 43) % 128;
            if (!seosTag.isInSeosReservedRange()) {
                return true;
            }
            int i = j + 3;
            g = i % 128;
            if (i % 2 == 0) {
                return false;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = j + 119;
            g = i % 128;
            int i2 = i % 2;
            DataObject dataObject = parse(seosTag, seosTag2, bArr);
            if (i2 != 0) {
                int i3 = 50 / 0;
            }
            return dataObject;
        }

        Parser(Verifier verifier) {
            this.verifier = verifier;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public DataObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            DataObject dataObject = new DataObject(seosTag2, bArr, this.verifier);
            int i = g + 55;
            j = i % 128;
            if (i % 2 != 0) {
                return dataObject;
            }
            throw null;
        }
    }

    public enum Verifier {
        SeosInputStream,
        Asn1InputStream,
        AllowEverything
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(int r5, short r6, byte r7) {
        /*
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r7 = r7 * 4
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.seos.access.domain.DataObject.$$c
            int r5 = r5 + 112
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            r3 = r1[r6]
        L24:
            int r3 = -r3
            int r5 = r5 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DataObject.$$g(int, short, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        d = 1;
        b = -3720000454520186991L;
        c = 739601799;
        a = (char) 28039;
    }

    public DataObject(SeosTag seosTag, byte[] bArr) {
        this(seosTag, bArr, Verifier.Asn1InputStream);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] a(int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 2666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DataObject.a(int, int):java.lang.Object[]");
    }

    private void close(ASN1InputStream aSN1InputStream) {
        if (aSN1InputStream != null) {
            d = (e + 49) % 128;
            try {
                aSN1InputStream.close();
                int i = d + 121;
                e = i % 128;
                if (i % 2 != 0) {
                    int i2 = 92 / 0;
                }
            } catch (IOException unused) {
            }
        }
    }

    private static void h(String str, char c2, String str2, int i, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        int i2 = ($11 + 111) % 128;
        $10 = i2;
        if (str3 != null) {
            $11 = (i2 + 111) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        int i3 = 2;
        int i4 = 0;
        if (str2 != null) {
            int i5 = $11 + 19;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                charArray2 = str2.toCharArray();
                int i10 = 37 / 0;
            } else {
                charArray2 = str2.toCharArray();
            }
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(840 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 16 - Color.argb(i4, i4, i4, i4), (char) (ExpandableListView.getPackedPositionType(0L) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(i4) + 1199;
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                    byte b2 = (byte) ($$f & 1);
                    byte b3 = (byte) (b2 - 1);
                    objE2 = e.a(iNormalizeMetaState, minimumFlingVelocity, cIndexOf, 1884845281, false, $$g(b2, b3, b3), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i11 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i11);
                objArr4[i4] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i4;
                    byte b5 = b4;
                    objE3 = e.a(2138 - ExpandableListView.getPackedPositionGroup(0L), (AudioTrack.getMaxVolume() > 0 ? 1 : (AudioTrack.getMaxVolume() == 0 ? 0 : -1)) + 19, (char) (ViewConfiguration.getEdgeSlop() >> 16), -668933860, false, $$g(b4, b5, b5), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr3[iIntValue2] * 32718;
                char c3 = cArr4[iIntValue];
                int i13 = i3;
                Object[] objArr5 = new Object[i13];
                objArr5[1] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2041, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21, (char) View.combineMeasuredStates(0, 0), 1325999519, false, $$g((byte) 9, b10, b10), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i14 = hVar.d;
                cArr5[i14] = (char) (((((long) (c4 ^ charArray3[i14])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) a) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                length3 = length3;
                i3 = i13;
                i4 = 0;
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

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void i(short r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 4
            int r8 = 99 - r8
            byte[] r0 = com.assaabloy.seos.access.domain.DataObject.$$a
            int r6 = r6 * 3
            int r1 = 1 - r6
            int r7 = r7 * 4
            int r7 = 3 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L1a
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r7
            goto L34
        L1a:
            r3 = r2
        L1b:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L2a:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L34:
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DataObject.i(short, short, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{123, 88, -28, 122};
        $$b = 230;
    }

    static void init$1() {
        $$c = new byte[]{119, 80, -28, -78};
        $$f = 55;
    }

    private void verifyConstructedData(byte[] bArr, Verifier verifier) {
        try {
            int i = AnonymousClass1.$SwitchMap$com$assaabloy$seos$access$domain$DataObject$Verifier[verifier.ordinal()];
            if (i == 1) {
                verifyConstructedData(new SeosInputStream(bArr));
                int i2 = d + 65;
                e = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("Unexpected value: ".concat(String.valueOf(verifier)));
                }
            } else {
                verifyConstructedData(new ASN1InputStream(bArr));
                e = (d + 41) % 128;
            }
        } catch (Exception e2) {
            StringBuilder sb = new StringBuilder("SeosTag is constructed, but the data is not well formed TLV. ASN.1 parser error message: ");
            sb.append(e2.getMessage());
            throw new IllegalArgumentException(sb.toString(), e2);
        }
    }

    private static void verifyTagNotInReservedRange(SeosTag seosTag) {
        int i = e + 33;
        d = i % 128;
        if (i % 2 == 0) {
            seosTag.isInSeosReservedRange();
            throw null;
        }
        if (seosTag.isInSeosReservedRange()) {
            throw new IllegalArgumentException("Proprietary tag range (primitive DF30 - DF7F and constructed FF30 - FF7F) is reserved for internal use");
        }
        int i2 = d + 101;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        int i = d + 109;
        e = i % 128;
        if (i % 2 == 0) {
            return super.amrObjectPriority();
        }
        super.amrObjectPriority();
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        int i = d + 43;
        e = i % 128;
        int i2 = i % 2;
        boolean zEquals = super.equals(obj);
        if (i2 != 0) {
            int i3 = 53 / 0;
        }
        return zEquals;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        d = (e + 117) % 128;
        int iHashCode = super.hashCode();
        int i = d + 117;
        e = i % 128;
        if (i % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* synthetic */ byte[] seosData() {
        int i = e + 109;
        d = i % 128;
        if (i % 2 != 0) {
            return super.seosData();
        }
        super.seosData();
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        d = (e + 111) % 128;
        SeosTag seosTag = super.seosTag();
        int i = e + 31;
        d = i % 128;
        if (i % 2 != 0) {
            return seosTag;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ byte[] tlvEncode() {
        e = (d + 109) % 128;
        byte[] bArrTlvEncode = super.tlvEncode();
        int i = e + 93;
        d = i % 128;
        if (i % 2 != 0) {
            return bArrTlvEncode;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* synthetic */ String toString() {
        int i = e + 87;
        d = i % 128;
        if (i % 2 != 0) {
            return super.toString();
        }
        super.toString();
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ boolean writeEmpty() {
        d = (e + 105) % 128;
        boolean zWriteEmpty = super.writeEmpty();
        e = (d + 77) % 128;
        return zWriteEmpty;
    }

    DataObject(SeosTag seosTag, byte[] bArr, Verifier verifier) {
        super(seosTag, bArr, true, AmrObjectPriority.DATA_PRIORITY);
        verifyTagNotInReservedRange(seosTag);
        if (seosTag.isConstructed()) {
            verifyConstructedData(bArr, verifier);
        }
    }

    private ASN1InputStream verifyConstructedData(ASN1InputStream aSN1InputStream) throws IOException {
        do {
            try {
            } catch (Throwable th2) {
                aSN1InputStream.close();
                throw th2;
            }
        } while (aSN1InputStream.readObject() != null);
        e = (d + 71) % 128;
        aSN1InputStream.close();
        d = (e + 111) % 128;
        return aSN1InputStream;
    }

    private SeosInputStream verifyConstructedData(SeosInputStream seosInputStream) throws IOException {
        do {
            try {
            } catch (Throwable th2) {
                seosInputStream.close();
                throw th2;
            }
        } while (seosInputStream.readObject() != null);
        int i = e + 59;
        d = i % 128;
        if (i % 2 == 0) {
            seosInputStream.close();
            int i2 = 32 / 0;
            return seosInputStream;
        }
        seosInputStream.close();
        return seosInputStream;
    }
}
