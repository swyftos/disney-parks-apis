package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.o;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import org.bouncycastle.asn1.ASN1InputStream;

/* JADX INFO: loaded from: classes13.dex */
public final class EndpointParameters extends SeosObjectBase {
    private static final int BYTES_IN_INTEGER = 4;
    private static final int DEBUG_FIELD_LENGTH = 2;
    public static final SeosTag ENDPOINT_PARAM_TAG = new SeosTag(65348);
    private static final int EXTENDED_DEBUG_FIELD_LENGTH = 4;
    private static final int HALF_BYTE_IN_BITS = 4;
    private static final byte PERSONALIZED = -127;
    private static final int VERSION_BUILD_NUMBER_FILTER = 127;
    private static final int VERSION_MINOR_FILTER = 15;
    private static final int VERSION_SNAPSHOT_FILTER = 128;
    private Integer allocatedFileSystemSize;
    private Integer currentTopOfFileSystem;
    private String fileSystemAppletVersion;
    private String javaCardVersion;
    private String optionFlags;
    private Integer remainingEpromSize;
    private Integer remainingTransientObjectSpace;
    private String seosAppletVersion;
    private Integer snmpBufferSize;
    private byte[] snmpEngineId;
    private byte[] snmpUserName;
    private boolean snmpUserStatus;
    private String toolsAppletVersion;

    static class InsufficientDataException extends RuntimeException {
        private InsufficientDataException() {
        }
    }

    public static class Parser implements Parsable<EndpointParameters> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char[] b;
        private static char[] c;
        private static long d;
        private static int e;
        private static int g;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r7, int r8, short r9) {
            /*
                int r8 = r8 * 4
                int r8 = r8 + 1
                byte[] r0 = com.assaabloy.seos.access.domain.EndpointParameters.Parser.$$a
                int r7 = r7 * 3
                int r7 = 3 - r7
                int r9 = 111 - r9
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L16
                r9 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2d
            L16:
                r3 = r2
            L17:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                int r7 = r7 + 1
                if (r4 != r8) goto L26
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L26:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r0
                r0 = r6
            L2d:
                int r7 = -r7
                int r7 = r7 + r0
                r0 = r9
                r9 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.EndpointParameters.Parser.$$c(byte, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            e = 0;
            g = 1;
            b = new char[]{36628, 15674, 60226, 39280, 18322, 62953, 41939, 20504, 7733, 52294, 31358, 10368, 54966, 34022, 12630, 65332, 44379, 23423, 2444, 47087, 26082, 4674, 49248, 36381, 15400, 60091, 39049, 18089, 62274, 41247, 28506, 7532, 52144, 31192, 10237, 54273, 33323, 12363, 62626, 18056, 37101, 58078, 15416, 36371, 55417, 11246, 25992, 47073, 479, 21280, 44314, 65356, 19121, 33990, 54992, 8409, 29239, 52232, 7746, 27058, 48025, 62628, 18051, 37117, 58108, 15414, 36377, 55414, 11169, 25996, 47083, 511, 21301, 44306, 65351, 63197, 17655, 37522, 57505, 15943, 35948, 55814, 10641, 26615, 46494, 928, 20831, 44901, 64819, 18638, 34489, 54428, 8868, 28680, 52819, 7225, 27606, 47609, 63374, 17827, 37700, 57651, 16186, 35550, 55532, 5773, 25762, 45678, 62633, 18055, 37119, 58061, 15481, 36361, 55416, 11171, 26014, 47100, 472, 21280, 44294, 65292, 19110, 33933, 55009, 8386, 29303, 52287, 7746, 27064, 48025, 62969, 18397, 37175, 58210, 15685, 35003, 55959, 5331, 26329, 45056, 626, 23622, 44990, 63886, 27307, 55436, 3826, 31978, 41526, 4102, 18022, 46510, 64394, 10722, 40923, 21013, 57407, 13914, 17513, 39567, 10404, 32462, 36185, 49983, 4438, 42856, 62871, 2989, 23035, 60422, 8817, 28756, 34412, 54464, 27288, 47353, 53018, 7476, 21318, 57720, 14236, 17860, 39926, 31401, 51351, 7893, 27851, 45629, 1, 22082, 42412, 60295, 14833, 36822};
            d = 946644904867022566L;
            c = new char[]{62973, 62987, 62890, 62968, 62961, 62923, 62940, 62967, 62986, 62935, 62883, 62962, 62945, 62928, 62941, 62947, 62985, 62970, 62964, 62965, 62938, 62894, 62963, 62930, 62969, 62909, 62886, 62989, 62918, 62974, 62944, 62915, 62949, 62975, 62899, 62991, 62966, 62977, 62972, 62984, 62912, 62954, 62988, 62990, 62942, 62911, 62950, 62960, 62951};
            a = (char) 49166;
        }

        Parser() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] d(android.content.Context r31, int r32, int r33) {
            /*
                Method dump skipped, instruction units count: 2839
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.EndpointParameters.Parser.d(android.content.Context, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0179  */
        /* JADX WARN: Code duplicated, block: B:36:0x017a  */
        private static void f(int i, int i2, char c2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            o oVar = new o();
            long[] jArr = new long[i2];
            oVar.a = 0;
            while (true) {
                int i4 = oVar.a;
                if (i4 >= i2) {
                    break;
                }
                $10 = ($11 + 119) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
                try {
                    Object[] objArr2 = {Integer.valueOf(b[i + i4])};
                    Object objE = e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) 0;
                        i3 = -171558535;
                        byte b3 = b2;
                        objE = e.a(1217 - Color.green(0), KeyEvent.getDeadChar(0, 0) + 19, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 1794125508, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    } else {
                        i3 = -171558535;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    Object[] objArr3 = {l, Long.valueOf(i4), Long.valueOf(d), Integer.valueOf(c2)};
                    Object objE2 = e.e(1318219869);
                    if (objE2 == null) {
                        int i5 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2098;
                        int fadingEdgeLength = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        char c3 = (char) (60985 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        String str$$c = $$c(b4, b5, b5);
                        Class cls2 = Long.TYPE;
                        objE2 = e.a(i5, fadingEdgeLength, c3, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = e.e(i3);
                    if (objE3 == null) {
                        objE3 = e.a(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2387, 16 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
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
                int i10 = oVar.a;
                if (i10 >= i2) {
                    objArr[0] = new String(cArr);
                    return;
                }
                $10 = ($11 + 35) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = e.e(-171558535);
                if (objE4 == null) {
                    objE4 = e.a(2386 - Color.argb(0, 0, 0, 0), Drawable.resolveOpacity(0, 0) + 17, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        }

        private static void h(String str, byte b2, int i, Object[] objArr) throws Throwable {
            int i2;
            int i3;
            char c2;
            int i4;
            char c3;
            char[] charArray = str != null ? str.toCharArray() : str;
            f fVar = new f();
            char[] cArr = c;
            Class cls = Integer.TYPE;
            int i5 = -725354824;
            int i10 = 2;
            int i11 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i12 = 0;
                while (i12 < length) {
                    int i13 = $11 + 55;
                    $10 = i13 % EndpointParameters.VERSION_SNAPSHOT_FILTER;
                    if (i13 % i10 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                            Object objE = e.e(i5);
                            if (objE == null) {
                                byte b3 = (byte) i11;
                                byte b4 = b3;
                                objE = e.a(2118 - (ViewConfiguration.getTapTimeout() >> 16), View.MeasureSpec.getMode(i11) + 20, (char) (Color.blue(i11) + 15338), 1923600289, false, $$c(b3, b4, (byte) (b4 | 41)), new Class[]{cls});
                            }
                            cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                            i12 %= 0;
                            i5 = i5;
                            i10 = i10;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        int i14 = i5;
                        int i15 = i10;
                        Object[] objArr3 = {Integer.valueOf(cArr[i12])};
                        Object objE2 = e.e(i14);
                        if (objE2 == null) {
                            byte b5 = (byte) i11;
                            byte b10 = b5;
                            objE2 = e.a(KeyEvent.normalizeMetaState(i11) + 2118, ((Process.getThreadPriority(i11) + 20) >> 6) + 20, (char) (15338 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 1923600289, false, $$c(b5, b10, (byte) (b10 | 41)), new Class[]{cls});
                        }
                        cArr2[i12] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i12++;
                        i5 = i14;
                        i10 = i15;
                        i11 = 0;
                    }
                }
                i2 = i5;
                i3 = i10;
                c2 = 6;
                $11 = ($10 + 51) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
                cArr = cArr2;
            } else {
                i2 = -725354824;
                i3 = 2;
                c2 = 6;
            }
            Object[] objArr4 = {Integer.valueOf(a)};
            Object objE3 = e.e(i2);
            char c4 = '0';
            if (objE3 == null) {
                byte b11 = (byte) 0;
                byte b12 = b11;
                objE3 = e.a(2117 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 15338), 1923600289, false, $$c(b11, b12, (byte) (b12 | 41)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i4 = i - 1;
                cArr3[i4] = (char) (charArray[i4] - b2);
                $10 = ($11 + 87) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
            } else {
                i4 = i;
            }
            char c5 = 1;
            if (i4 > 1) {
                $10 = ($11 + 25) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
                fVar.a = 0;
                while (true) {
                    int i16 = fVar.a;
                    if (i16 >= i4) {
                        break;
                    }
                    char c10 = charArray[i16];
                    fVar.c = c10;
                    char c11 = charArray[i16 + 1];
                    fVar.d = c11;
                    if (c10 == c11) {
                        cArr3[i16] = (char) (c10 - b2);
                        cArr3[i16 + 1] = (char) (c11 - b2);
                        c3 = c5;
                    } else {
                        Object[] objArr5 = new Object[13];
                        objArr5[12] = fVar;
                        objArr5[11] = Integer.valueOf(cCharValue);
                        objArr5[10] = fVar;
                        objArr5[9] = fVar;
                        objArr5[8] = Integer.valueOf(cCharValue);
                        objArr5[7] = fVar;
                        objArr5[c2] = fVar;
                        objArr5[5] = Integer.valueOf(cCharValue);
                        objArr5[4] = fVar;
                        objArr5[3] = fVar;
                        objArr5[i3] = Integer.valueOf(cCharValue);
                        objArr5[c5] = fVar;
                        c3 = c5;
                        objArr5[0] = fVar;
                        Object objE4 = e.e(1841057700);
                        if (objE4 == null) {
                            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 2386;
                            int i17 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 16;
                            char cLastIndexOf = (char) (4678 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c4, 0));
                            Class cls2 = Integer.TYPE;
                            objE4 = e.a(absoluteGravity, i17, cLastIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i18 = fVar.j;
                        if (iIntValue == i18) {
                            $10 = ($11 + 47) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
                            Object[] objArr6 = new Object[11];
                            objArr6[10] = fVar;
                            objArr6[9] = Integer.valueOf(cCharValue);
                            objArr6[8] = fVar;
                            objArr6[7] = Integer.valueOf(cCharValue);
                            objArr6[c2] = Integer.valueOf(cCharValue);
                            objArr6[5] = fVar;
                            objArr6[4] = fVar;
                            objArr6[3] = Integer.valueOf(cCharValue);
                            objArr6[i3] = Integer.valueOf(cCharValue);
                            objArr6[c3] = fVar;
                            objArr6[0] = fVar;
                            Object objE5 = e.e(484423241);
                            if (objE5 == null) {
                                int i19 = 1200 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1));
                                int size = 18 - View.MeasureSpec.getSize(0);
                                char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                                byte b13 = (byte) 0;
                                String str$$c = $$c(b13, b13, $$a[0]);
                                Class cls3 = Integer.TYPE;
                                objE5 = e.a(i19, size, windowTouchSlop, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                            int i20 = (fVar.e * cCharValue) + fVar.j;
                            int i21 = fVar.a;
                            cArr3[i21] = cArr[iIntValue2];
                            cArr3[i21 + 1] = cArr[i20];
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
                                cArr3[i27] = cArr[(i22 * cCharValue) + i24];
                                cArr3[i27 + 1] = cArr[i26];
                                $10 = ($11 + 1) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
                            } else {
                                int i28 = (i22 * cCharValue) + i18;
                                int i29 = (i23 * cCharValue) + fVar.h;
                                int i30 = fVar.a;
                                cArr3[i30] = cArr[i28];
                                cArr3[i30 + 1] = cArr[i29];
                            }
                        }
                    }
                    fVar.a += 2;
                    c5 = c3;
                    c4 = '0';
                }
            }
            for (int i31 = 0; i31 < i; i31++) {
                cArr3[i31] = (char) (cArr3[i31] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{42, 76, SeosApduFactory.INS_SELECT_ADF, -56};
            $$b = 122;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = g + 73;
            e = i % EndpointParameters.VERSION_SNAPSHOT_FILTER;
            if (i % 2 == 0) {
                return seosTag.equals(EndpointParameters.ENDPOINT_PARAM_TAG);
            }
            boolean zEquals = seosTag.equals(EndpointParameters.ENDPOINT_PARAM_TAG);
            int i2 = 78 / 0;
            return zEquals;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            e = (g + 55) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
            EndpointParameters endpointParameters = parse(seosTag, seosTag2, bArr);
            int i = g + 103;
            e = i % EndpointParameters.VERSION_SNAPSHOT_FILTER;
            if (i % 2 == 0) {
                return endpointParameters;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public EndpointParameters parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            EndpointParameters endpointParameters = new EndpointParameters(bArr);
            e = (g + 55) % EndpointParameters.VERSION_SNAPSHOT_FILTER;
            return endpointParameters;
        }
    }

    EndpointParameters(byte[] bArr) throws Throwable {
        super(ENDPOINT_PARAM_TAG, bArr);
        InputStream inputStream = null;
        try {
            try {
                try {
                    InputStream aSN1InputStream = new ASN1InputStream(bArr);
                    try {
                        this.snmpEngineId = aSN1InputStream.readObject().getOctets();
                        this.snmpUserName = aSN1InputStream.readObject().getOctets();
                        this.snmpUserStatus = aSN1InputStream.readObject().getOctets()[0] == -127;
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(aSN1InputStream.readObject().getOctets());
                        this.toolsAppletVersion = extractVersionInfo(nextDebugDataPart(byteArrayInputStream, 2));
                        this.fileSystemAppletVersion = extractVersionInfo(nextDebugDataPart(byteArrayInputStream, 2));
                        this.seosAppletVersion = extractVersionInfo(nextDebugDataPart(byteArrayInputStream, 2));
                        byte[] bArrNextDebugDataPart = nextDebugDataPart(byteArrayInputStream, 2);
                        StringBuilder sb = new StringBuilder();
                        sb.append((int) bArrNextDebugDataPart[0]);
                        sb.append(".");
                        sb.append((int) bArrNextDebugDataPart[1]);
                        this.javaCardVersion = sb.toString();
                        this.optionFlags = Integer.toBinaryString(toInt(nextDebugDataPart(byteArrayInputStream, 4)));
                        this.allocatedFileSystemSize = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        this.currentTopOfFileSystem = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        this.snmpBufferSize = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        this.remainingEpromSize = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        this.remainingTransientObjectSpace = Integer.valueOf(toInt(nextDebugDataPart(byteArrayInputStream, 2)));
                        aSN1InputStream.close();
                    } catch (InsufficientDataException unused) {
                        inputStream = aSN1InputStream;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (IOException e) {
                        e = e;
                        StringBuilder sb2 = new StringBuilder("Failed to read endpoint parameters from stream, data: ");
                        sb2.append(HexUtils.toHex(bArr));
                        throw new SeosException(sb2.toString(), e);
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = aSN1InputStream;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (InsufficientDataException unused3) {
            } catch (IOException e2) {
                e = e2;
            }
        } catch (IOException unused4) {
        }
    }

    private String extractVersionInfo(byte[] bArr) {
        byte b = bArr[0];
        int i = b >>> 4;
        int i2 = b & 15;
        byte b2 = bArr[1];
        int i3 = b2 & 127;
        boolean z = (b2 & 128) != 0;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(".");
        sb.append(i2);
        sb.append(".");
        sb.append(i3);
        sb.append(z ? "-SNAPSHOT" : ResidentOffersDataFactory.EMPTY_STRING);
        return sb.toString();
    }

    private byte[] nextDebugDataPart(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        if (inputStream.read(bArr) >= i) {
            return bArr;
        }
        throw new InsufficientDataException();
    }

    static int toInt(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 4 - bArr.length, bArr.length);
        return ByteBuffer.wrap(bArr2).getInt();
    }

    public final Integer allocatedFileSystemSize() {
        return this.allocatedFileSystemSize;
    }

    public final Integer currentTopOfFileSystem() {
        return this.currentTopOfFileSystem;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final String fileSystemAppletVersion() {
        return this.fileSystemAppletVersion;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public final String javaCardVersion() {
        return this.javaCardVersion;
    }

    public final String optionFlags() {
        return this.optionFlags;
    }

    public final Integer remainingEpromSize() {
        return this.remainingEpromSize;
    }

    public final Integer remainingTransientObjectSpace() {
        return this.remainingTransientObjectSpace;
    }

    public final String seosAppletVersion() {
        return this.seosAppletVersion;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    public final Integer snmpBufferSize() {
        return this.snmpBufferSize;
    }

    public final byte[] snmpEngineId() {
        return ArrayUtils.copy(this.snmpEngineId);
    }

    public final boolean snmpUserActive() {
        return this.snmpUserStatus;
    }

    public final byte[] snmpUserName() {
        return ArrayUtils.copy(this.snmpUserName);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public final String toolsAppletVersion() {
        return this.toolsAppletVersion;
    }
}
