package com.assaabloy.mobilekeys.api.internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class InternalErrorCode {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ InternalErrorCode[] $VALUES;
    public static final InternalErrorCode API_KEY_SESSION_ACTIVE;
    public static final InternalErrorCode API_SESSION_CLOSED;
    public static final InternalErrorCode DATA_STORAGE_DECRYPTION_FAILED;
    public static final InternalErrorCode DATA_STORAGE_ENCRYPTION_FAILED;
    public static final InternalErrorCode DEVICE_API_INCOMPATIBLE;
    public static final InternalErrorCode DEVICE_NOT_ELIGIBLE;
    public static final InternalErrorCode DEVICE_SETUP_FAILED;
    public static final InternalErrorCode DEVICE_SETUP_FAILED_RETRY;
    public static final InternalErrorCode ENDPOINT_ERROR;
    public static final InternalErrorCode ENDPOINT_NOT_SETUP;
    public static final InternalErrorCode ENDPOINT_PERMISSION_DENIED;
    public static final InternalErrorCode INTERNAL_ERROR;
    public static final InternalErrorCode INVALID_APPLICATION;
    public static final InternalErrorCode REGION_MISMATCHED;
    public static final InternalErrorCode SDK_BUSY;
    public static final InternalErrorCode SECURE_ELEMENT_ERROR;
    public static final InternalErrorCode SECURE_ELEMENT_NOT_PRESENT;
    public static final InternalErrorCode SECURE_ELEMENT_NOT_SELECTED;
    public static final InternalErrorCode SERVER_COMMUNICATION_FAILED;
    public static final InternalErrorCode UNKNOWN_ERROR;
    public static final InternalErrorCode UNKNOWN_INVITATION_CODE;
    private static int[] a;
    private static int b;
    private static int c;
    private static int d;
    private static char[] e;
    private static int i;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.InternalErrorCode$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[InternalErrorCode.values().length];
            c = iArr;
            try {
                iArr[InternalErrorCode.UNKNOWN_INVITATION_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[InternalErrorCode.DEVICE_SETUP_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[InternalErrorCode.INVALID_APPLICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[InternalErrorCode.ENDPOINT_NOT_SETUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[InternalErrorCode.SERVER_COMMUNICATION_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[InternalErrorCode.DEVICE_SETUP_FAILED_RETRY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[InternalErrorCode.SDK_BUSY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[InternalErrorCode.DEVICE_API_INCOMPATIBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                c[InternalErrorCode.DEVICE_NOT_ELIGIBLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                c[InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                c[InternalErrorCode.REGION_MISMATCHED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                c[InternalErrorCode.SECURE_ELEMENT_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                c[InternalErrorCode.SECURE_ELEMENT_NOT_SELECTED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                c[InternalErrorCode.SECURE_ELEMENT_NOT_PRESENT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                c[InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                c[InternalErrorCode.ENDPOINT_ERROR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                c[InternalErrorCode.ENDPOINT_PERMISSION_DENIED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                c[InternalErrorCode.API_SESSION_CLOSED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                c[InternalErrorCode.API_KEY_SESSION_ACTIVE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                c[InternalErrorCode.INTERNAL_ERROR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                c[InternalErrorCode.UNKNOWN_ERROR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r7, int r8, byte r9) {
        /*
            int r7 = r7 + 66
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r9 = r9 * 2
            int r9 = r9 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.InternalErrorCode.$$a
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r7 = r8
            r3 = r9
            r5 = r2
            goto L28
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r8]
            r6 = r8
            r8 = r7
            r7 = r6
        L28:
            int r3 = -r3
            int r8 = r8 + r3
            int r7 = r7 + 1
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.InternalErrorCode.$$c(short, int, byte):java.lang.String");
    }

    private static /* synthetic */ InternalErrorCode[] $values() {
        int i2 = (c + 101) % 128;
        d = i2;
        InternalErrorCode[] internalErrorCodeArr = {SECURE_ELEMENT_ERROR, SECURE_ELEMENT_NOT_SELECTED, SECURE_ELEMENT_NOT_PRESENT, DATA_STORAGE_DECRYPTION_FAILED, DATA_STORAGE_ENCRYPTION_FAILED, ENDPOINT_ERROR, ENDPOINT_NOT_SETUP, ENDPOINT_PERMISSION_DENIED, SERVER_COMMUNICATION_FAILED, SDK_BUSY, API_SESSION_CLOSED, API_KEY_SESSION_ACTIVE, DEVICE_NOT_ELIGIBLE, DEVICE_API_INCOMPATIBLE, DEVICE_SETUP_FAILED_RETRY, DEVICE_SETUP_FAILED, UNKNOWN_INVITATION_CODE, REGION_MISMATCHED, INVALID_APPLICATION, INTERNAL_ERROR, UNKNOWN_ERROR};
        c = (i2 + 57) % 128;
        return internalErrorCodeArr;
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = 0;
        i = 1;
        d = 0;
        c = 1;
        a();
        Object[] objArr = new Object[1];
        f(new int[]{1690391235, -322317298, -108150833, 909370120, 78884198, 769972989, 401432443, 1494514734, 1671982783, 1518655252}, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 21, objArr);
        SECURE_ELEMENT_ERROR = new InternalErrorCode(((String) objArr[0]).intern(), 0);
        Object[] objArr2 = new Object[1];
        f(new int[]{1690391235, -322317298, -108150833, 909370120, 78884198, 769972989, 1267328777, 772289179, -411867359, 673802315, -2110137987, -1111667886, 1285431994, 1603870774}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 27, objArr2);
        SECURE_ELEMENT_NOT_SELECTED = new InternalErrorCode(((String) objArr2[0]).intern(), 1);
        Object[] objArr3 = new Object[1];
        g(false, "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000", new int[]{0, 26, 0, 0}, objArr3);
        SECURE_ELEMENT_NOT_PRESENT = new InternalErrorCode(((String) objArr3[0]).intern(), 2);
        Object[] objArr4 = new Object[1];
        g(false, "\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001", new int[]{26, 30, 0, 0}, objArr4);
        DATA_STORAGE_DECRYPTION_FAILED = new InternalErrorCode(((String) objArr4[0]).intern(), 3);
        Object[] objArr5 = new Object[1];
        f(new int[]{-673871815, -1749140856, 376528023, -1520177473, -1469381877, 231379732, -1105776963, 542198050, 1943527231, 766699942, 1177248286, 1518897093, 1013433896, 1239884972, 1046976390, 236736693}, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 30, objArr5);
        DATA_STORAGE_ENCRYPTION_FAILED = new InternalErrorCode(((String) objArr5[0]).intern(), 4);
        Object[] objArr6 = new Object[1];
        g(false, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001", new int[]{56, 14, 0, 7}, objArr6);
        ENDPOINT_ERROR = new InternalErrorCode(((String) objArr6[0]).intern(), 5);
        Object[] objArr7 = new Object[1];
        f(new int[]{-1327662394, -62375124, -2072836318, 720427720, -559758055, 1505583579, 1857351814, 2019064071, 1430526619, 1048193208}, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19, objArr7);
        ENDPOINT_NOT_SETUP = new InternalErrorCode(((String) objArr7[0]).intern(), 6);
        Object[] objArr8 = new Object[1];
        f(new int[]{-1327662394, -62375124, -2072836318, 720427720, -1064174657, 604800644, -655455052, 380932898, 1177248286, 1518897093, 1250968776, -589027184, 1046976390, 236736693}, 26 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr8);
        ENDPOINT_PERMISSION_DENIED = new InternalErrorCode(((String) objArr8[0]).intern(), 7);
        Object[] objArr9 = new Object[1];
        g(false, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001", new int[]{70, 27, 147, 0}, objArr9);
        SERVER_COMMUNICATION_FAILED = new InternalErrorCode(((String) objArr9[0]).intern(), 8);
        Object[] objArr10 = new Object[1];
        f(new int[]{-1196803051, 22178864, -1343146150, -45474103}, (KeyEvent.getMaxKeyCode() >> 16) + 8, objArr10);
        SDK_BUSY = new InternalErrorCode(((String) objArr10[0]).intern(), 9);
        Object[] objArr11 = new Object[1];
        f(new int[]{-466240891, -1159667818, 1960105704, 373048903, 1177248286, 1518897093, -79109614, -1143724810, 1046976390, 236736693}, 18 - View.MeasureSpec.getMode(0), objArr11);
        API_SESSION_CLOSED = new InternalErrorCode(((String) objArr11[0]).intern(), 10);
        Object[] objArr12 = new Object[1];
        f(new int[]{-466240891, -1159667818, -830994607, 1702593590, 1960105704, 373048903, 1177248286, 1518897093, -346444786, 802715380, 1773157470, -315284646}, KeyEvent.normalizeMetaState(0) + 22, objArr12);
        API_KEY_SESSION_ACTIVE = new InternalErrorCode(((String) objArr12[0]).intern(), 11);
        Object[] objArr13 = new Object[1];
        g(true, null, new int[]{97, 19, 153, 14}, objArr13);
        DEVICE_NOT_ELIGIBLE = new InternalErrorCode(((String) objArr13[0]).intern(), 12);
        Object[] objArr14 = new Object[1];
        g(false, "\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{116, 23, 79, 0}, objArr14);
        DEVICE_API_INCOMPATIBLE = new InternalErrorCode(((String) objArr14[0]).intern(), 13);
        Object[] objArr15 = new Object[1];
        f(new int[]{1388168869, 1511710889, 932495870, -1666319984, -419035287, -1579746961, -309794504, -2071012740, -2043600309, 1755720135, -51867066, -399577602, -1112288339, -201218337}, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 25, objArr15);
        DEVICE_SETUP_FAILED_RETRY = new InternalErrorCode(((String) objArr15[0]).intern(), 14);
        Object[] objArr16 = new Object[1];
        g(true, null, new int[]{139, 19, 190, 4}, objArr16);
        DEVICE_SETUP_FAILED = new InternalErrorCode(((String) objArr16[0]).intern(), 15);
        Object[] objArr17 = new Object[1];
        g(true, "\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001", new int[]{158, 23, 174, 6}, objArr17);
        UNKNOWN_INVITATION_CODE = new InternalErrorCode(((String) objArr17[0]).intern(), 16);
        Object[] objArr18 = new Object[1];
        g(false, "\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001", new int[]{181, 17, 0, 3}, objArr18);
        REGION_MISMATCHED = new InternalErrorCode(((String) objArr18[0]).intern(), 17);
        Object[] objArr19 = new Object[1];
        f(new int[]{-1339299914, 704977865, 1170645037, -1130230891, 479833571, 191659952, 1338526840, 1351454964, 27096648, -1057795569}, 19 - ExpandableListView.getPackedPositionType(0L), objArr19);
        INVALID_APPLICATION = new InternalErrorCode(((String) objArr19[0]).intern(), 18);
        Object[] objArr20 = new Object[1];
        f(new int[]{-735807034, 103808680, 1333890720, 2057090102, -869877415, 287772615, -403518193, 1416019004}, 13 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr20);
        INTERNAL_ERROR = new InternalErrorCode(((String) objArr20[0]).intern(), 19);
        Object[] objArr21 = new Object[1];
        f(new int[]{-1530125078, -15557539, 1137716924, -613833326, 1486469786, -898610051, -1360538618, -659522851}, View.resolveSize(0, 0) + 13, objArr21);
        UNKNOWN_ERROR = new InternalErrorCode(((String) objArr21[0]).intern(), 20);
        $VALUES = $values();
        b = (i + 73) % 128;
    }

    private InternalErrorCode(String str, int i2) {
        super(str, i2);
    }

    static void a() {
        a = new int[]{1771215478, -1855774312, -417575967, -944008882, 1032875014, 749992999, 727882924, -1334411978, -1674386817, -1348181287, -1447740324, 913400237, 1156224651, 1636835413, 1596848933, 843423540, -1455183717, 1688602044};
        e = new char[]{31705, 31676, 31668, 31676, 31651, 31675, 31650, 31650, 31672, 31672, 31673, 31673, 31673, 31649, 31657, 31654, 31678, 31649, 31657, 31655, 31649, 31675, 31676, 31676, 31673, 31649, 31698, 31666, 31674, 31674, 31648, 31657, 31651, 31649, 31648, 31673, 31668, 31670, 31650, 31649, 31668, 31668, 31674, 31653, 31652, 31650, 31678, 31676, 31678, 31654, 31650, 31667, 31669, 31674, 31672, 31668, 31706, 31657, 31650, 31675, 31650, 31648, 31648, 31675, 31673, 31673, 31674, 31679, 31676, 31675, 31619, 31535, 31534, 31511, 31504, 31534, 31515, 31508, 31532, 31505, 31504, 31508, 31508, 31534, 31529, 31525, 31533, 31505, 31535, 31505, 31513, 31509, 31526, 31528, 31533, 31531, 31527, 31506, 31509, 31534, 31496, 31517, 31512, 31511, 31496, 31534, 31532, 31506, 31519, 31534, 31533, 31534, 31509, 31531, 31506, 31504, 31673, 31587, 31596, 31598, 31589, 31587, 31569, 31599, 31591, 31595, 31571, 31571, 31594, 31591, 31592, 31597, 31597, 31591, 31593, 31597, 31588, 31590, 31591, 31479, 31460, 31475, 31474, 31474, 31475, 31482, 31479, 31503, 31476, 31469, 31486, 31459, 31458, 31475, 31457, 31469, 31475, 31473, 31602, 31473, 31500, 31498, 31498, 31503, 31499, 31490, 31495, 31495, 31503, 31476, 31500, 31498, 31500, 31496, 31496, 31500, 31501, 31472, 31497, 31474, 31476, 31700, 31670, 31668, 31675, 31675, 31670, 31672, 31676, 31678, 31654, 31654, 31675, 31678, 31648, 31671, 31674, 31675};
    }

    private static void f(int[] iArr, int i2, Object[] objArr) throws Throwable {
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = a;
        Class cls = Integer.TYPE;
        int i4 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                    Object objE = e.e(451735595);
                    if (objE == null) {
                        int i10 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2216;
                        int i11 = (ExpandableListView.getPackedPositionForChild(i4, i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i4, i4) == 0L ? 0 : -1)) + 21;
                        char defaultSize = (char) View.getDefaultSize(i4, i4);
                        byte b2 = (byte) ($$b & 10);
                        byte b3 = (byte) (b2 - 2);
                        objE = e.a(i10, i11, defaultSize, -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                    }
                    iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i5++;
                    i3 = i3;
                    i4 = 0;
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
        int i12 = i3;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = a;
        if (iArr5 != null) {
            $11 = ($10 + 113) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                int i14 = $10 + 23;
                $11 = i14 % 128;
                if (i14 % 2 == 0) {
                    Object[] objArr3 = {Integer.valueOf(iArr5[i13])};
                    Object objE2 = e.e(451735595);
                    if (objE2 == null) {
                        int i15 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2216;
                        int offsetBefore = 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                        byte b4 = (byte) ($$b & 10);
                        byte b5 = (byte) (b4 - 2);
                        objE2 = e.a(i15, offsetBefore, bitsPerPixel, -1131886286, false, $$c(b4, b5, b5), new Class[]{cls});
                    }
                    iArr6[i13] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i13 %= 0;
                } else {
                    cArr = cArr;
                    iArr5 = iArr5;
                    Object[] objArr4 = {Integer.valueOf(iArr5[i13])};
                    Object objE3 = e.e(451735595);
                    if (objE3 == null) {
                        int iIndexOf = 2217 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int iRgb = Color.rgb(0, 0, 0) + 16777236;
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        byte b10 = (byte) ($$b & 10);
                        byte b11 = (byte) (b10 - 2);
                        objE3 = e.a(iIndexOf, iRgb, cIndexOf, -1131886286, false, $$c(b10, b11, b11), new Class[]{cls});
                    }
                    iArr6[i13] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    i13++;
                }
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
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i17 = iArr[i16];
            char c3 = (char) (i17 >> 16);
            cArr3[c2] = c3;
            char c4 = (char) i17;
            cArr3[1] = c4;
            char c5 = (char) (iArr[i16 + 1] >> 16);
            cArr3[i12] = c5;
            char c10 = (char) iArr[i16 + 1];
            cArr3[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            com.e.b.n.a(iArr4);
            for (int i18 = 0; i18 < 16; i18++) {
                $10 = ($11 + 43) % 128;
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = com.e.b.n.d(i19);
                Object[] objArr5 = new Object[4];
                objArr5[3] = nVar;
                objArr5[i12] = nVar;
                objArr5[1] = Integer.valueOf(iD);
                objArr5[0] = nVar;
                Object objE4 = e.e(92779548);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    objE4 = e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1199, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18, (char) Gravity.getAbsoluteGravity(0, 0), -1545368315, false, $$c(b12, b13, b13), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
            }
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            int i22 = i20 ^ iArr4[16];
            nVar.b = i22;
            int i23 = i21 ^ iArr4[17];
            nVar.e = i23;
            cArr3[0] = (char) (i23 >>> 16);
            cArr3[1] = (char) i23;
            cArr3[i12] = (char) (i22 >>> 16);
            cArr3[3] = (char) i22;
            com.e.b.n.a(iArr4);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr3[0];
            cArr2[(i24 * 2) + 1] = cArr3[1];
            cArr2[(i24 * 2) + 2] = cArr3[i12];
            cArr2[(i24 * 2) + 3] = cArr3[3];
            int i25 = i12;
            Object[] objArr6 = new Object[i25];
            objArr6[1] = nVar;
            objArr6[0] = nVar;
            Object objE5 = e.e(1813404730);
            if (objE5 == null) {
                int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1199;
                int iResolveSizeAndState = 18 - View.resolveSizeAndState(0, 0, 0);
                char c11 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                byte b14 = (byte) ($$b & 1);
                byte b15 = (byte) (b14 - 1);
                objE5 = e.a(scrollBarFadeDuration, iResolveSizeAndState, c11, -898472669, false, $$c(b14, b15, b15), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
            i12 = i25;
            c2 = 0;
        }
    }

    public static InternalErrorCode fromStatusCode(int i2) {
        int i3 = c + 49;
        d = i3 % 128;
        if (i3 % 2 == 0) {
            return fromStatusCode(i2, INTERNAL_ERROR);
        }
        fromStatusCode(i2, INTERNAL_ERROR);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r2 == com.assaabloy.seos.access.apdu.StatusWord.COMMAND_NOT_ALLOWED) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.assaabloy.mobilekeys.api.internal.InternalErrorCode fromStatusWord(com.assaabloy.seos.access.apdu.StatusWord r2) {
        /*
            int r0 = com.assaabloy.mobilekeys.api.internal.InternalErrorCode.c
            int r0 = r0 + 11
            int r0 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.InternalErrorCode.d = r0
            if (r2 == 0) goto L2a
            com.assaabloy.seos.access.apdu.StatusWord r0 = com.assaabloy.seos.access.apdu.StatusWord.SECURITY_STATUS_NOT_SATISFIED
            if (r2 == r0) goto L27
            com.assaabloy.seos.access.apdu.StatusWord r0 = com.assaabloy.seos.access.apdu.StatusWord.CONDITIONS_NOT_SATISFIED
            if (r2 == r0) goto L27
            int r0 = com.assaabloy.mobilekeys.api.internal.InternalErrorCode.d
            int r0 = r0 + 75
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.InternalErrorCode.c = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L23
            com.assaabloy.seos.access.apdu.StatusWord r0 = com.assaabloy.seos.access.apdu.StatusWord.COMMAND_NOT_ALLOWED
            if (r2 != r0) goto L2a
            goto L27
        L23:
            com.assaabloy.seos.access.apdu.StatusWord r2 = com.assaabloy.seos.access.apdu.StatusWord.NO_ERROR
            r2 = 0
            throw r2
        L27:
            com.assaabloy.mobilekeys.api.internal.InternalErrorCode r2 = com.assaabloy.mobilekeys.api.internal.InternalErrorCode.ENDPOINT_PERMISSION_DENIED
            return r2
        L2a:
            com.assaabloy.mobilekeys.api.internal.InternalErrorCode r2 = com.assaabloy.mobilekeys.api.internal.InternalErrorCode.SECURE_ELEMENT_ERROR
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.InternalErrorCode.fromStatusWord(com.assaabloy.seos.access.apdu.StatusWord):com.assaabloy.mobilekeys.api.internal.InternalErrorCode");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d8 A[PHI: r11
  0x00d8: PHI (r11v1 char) = (r11v0 char), (r11v13 char) binds: [B:34:0x00d6, B:31:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4 A[Catch: all -> 0x01d0, TryCatch #0 {all -> 0x01d0, blocks: (B:14:0x0044, B:16:0x0057, B:18:0x008b, B:42:0x0132, B:44:0x014c, B:45:0x0177, B:48:0x018b, B:50:0x019d, B:51:0x01c6, B:36:0x00dc, B:38:0x00f4, B:39:0x011f), top: B:75:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x012f  */
    /* JADX WARN: Code duplicated, block: B:44:0x014c A[Catch: all -> 0x01d0, TryCatch #0 {all -> 0x01d0, blocks: (B:14:0x0044, B:16:0x0057, B:18:0x008b, B:42:0x0132, B:44:0x014c, B:45:0x0177, B:48:0x018b, B:50:0x019d, B:51:0x01c6, B:36:0x00dc, B:38:0x00f4, B:39:0x011f), top: B:75:0x0044 }] */
    private static void g(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j;
        int i2;
        char c2;
        Object objE;
        Object objE2;
        int length;
        char[] cArr;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = 2;
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr2 = e;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int i13 = $10 + 89;
            j = 0;
            int i14 = i13 % 128;
            $11 = i14;
            if (i13 % 2 == 0) {
                length = cArr2.length;
                cArr = new char[length];
            } else {
                length = cArr2.length;
                cArr = new char[length];
            }
            $10 = (i14 + 81) % 128;
            int i15 = 0;
            while (i15 < length) {
                try {
                    int i16 = i10;
                    Object[] objArr2 = {Integer.valueOf(cArr2[i15])};
                    Object objE3 = e.e(150973853);
                    if (objE3 == null) {
                        byte b2 = (byte) i3;
                        objE3 = e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1933, (ViewConfiguration.getWindowTouchSlop() >> 8) + 20, (char) KeyEvent.getDeadChar(i3, i3), -1365535612, false, $$c((byte) 54, b2, b2), new Class[]{cls});
                    }
                    cArr[i15] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i15++;
                    i10 = i16;
                    bArr = bArr;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        } else {
            j = 0;
        }
        byte[] bArr2 = bArr;
        int i17 = i10;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr2, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c3 = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i5) {
                    break;
                }
                int i19 = $10 + 79;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    c2 = 1;
                    if (bArr2[i18] == 1) {
                        char c4 = cArr3[i18];
                        Object[] objArr3 = new Object[i17];
                        objArr3[c2] = Integer.valueOf(c3);
                        objArr3[0] = Integer.valueOf(c4);
                        objE = e.e(-755456832);
                        if (objE == null) {
                            byte b3 = (byte) 0;
                            objE = e.a(1659 - View.MeasureSpec.getMode(0), KeyEvent.getDeadChar(0, 0) + 19, (char) Color.red(0), 1956421081, false, $$c((byte) 52, b3, b3), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i18]), Integer.valueOf(c3)};
                        objE2 = e.e(511204739);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            objE2 = e.a(1621 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), -1206098790, false, $$c((byte) 51, b4, b4), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE2).invoke(null, objArr4)).charValue();
                    }
                } else {
                    c2 = 1;
                    if (bArr2[i18] == 1) {
                        char c5 = cArr3[i18];
                        Object[] objArr5 = new Object[i17];
                        objArr5[c2] = Integer.valueOf(c3);
                        objArr5[0] = Integer.valueOf(c5);
                        objE = e.e(-755456832);
                        if (objE == null) {
                            byte b5 = (byte) 0;
                            objE = e.a(1659 - View.MeasureSpec.getMode(0), KeyEvent.getDeadChar(0, 0) + 19, (char) Color.red(0), 1956421081, false, $$c((byte) 52, b5, b5), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE).invoke(null, objArr5)).charValue();
                    } else {
                        Object[] objArr6 = {Integer.valueOf(cArr3[i18]), Integer.valueOf(c3)};
                        objE2 = e.e(511204739);
                        if (objE2 == null) {
                            byte b10 = (byte) 0;
                            objE2 = e.a(1621 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), -1206098790, false, $$c((byte) 51, b10, b10), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE2).invoke(null, objArr6)).charValue();
                    }
                }
                c3 = cArr4[sVar.e];
                Object[] objArr7 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    objE4 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 421, 55 - View.resolveSizeAndState(0, 0, 0), (char) ((SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)) - 1), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr7);
                i17 = 2;
            }
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i20 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr3, i20, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i20);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i21 = sVar.e;
                if (i21 >= i5) {
                    break;
                }
                cArr6[i21] = cArr3[(i5 - i21) - 1];
                sVar.e = i21 + 1;
            }
            $10 = ($11 + 43) % 128;
            cArr3 = cArr6;
        }
        if (i11 > 0) {
            sVar.e = 0;
            while (true) {
                int i22 = sVar.e;
                if (i22 >= i5) {
                    break;
                }
                cArr3[i22] = (char) (cArr3[i22] - iArr[2]);
                sVar.e = i22 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{107, 8, -89, -111};
        $$b = 23;
    }

    public static MobileKeysApiAdditionalErrorCode toAdditionalErrorCode(InternalErrorCode internalErrorCode, String str) {
        if (internalErrorCode == null) {
            int i2 = c + 33;
            d = i2 % 128;
            if (i2 % 2 == 0) {
                return null;
            }
            throw null;
        }
        int i3 = AnonymousClass3.c[internalErrorCode.ordinal()];
        if (i3 == 12) {
            MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode = MobileKeysApiAdditionalErrorCode.INVALID_COMMAND_RESULT;
            if (!str.equals(mobileKeysApiAdditionalErrorCode.additionalErrorMessage)) {
                return null;
            }
            c = (d + 59) % 128;
            return mobileKeysApiAdditionalErrorCode;
        }
        if (i3 == 20) {
            MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode2 = MobileKeysApiAdditionalErrorCode.INVALID_ENDPOINT_INFO;
            if (str.equals(mobileKeysApiAdditionalErrorCode2.additionalErrorMessage)) {
                d = (c + 99) % 128;
                return mobileKeysApiAdditionalErrorCode2;
            }
            MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode3 = MobileKeysApiAdditionalErrorCode.REQUEST_FAILURE;
            if (str.equals(mobileKeysApiAdditionalErrorCode3.additionalErrorMessage)) {
                return mobileKeysApiAdditionalErrorCode3;
            }
        }
        return null;
    }

    public static MobileKeysApiErrorCode toSdkErrorCode(InternalErrorCode internalErrorCode) {
        int i2 = c;
        d = (i2 + 39) % 128;
        if (internalErrorCode == null) {
            int i3 = i2 + 33;
            d = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 31 / 0;
            }
            return null;
        }
        MobileKeysApiErrorCode mobileKeysApiErrorCode = MobileKeysApiErrorCode.INTERNAL_ERROR;
        switch (AnonymousClass3.c[internalErrorCode.ordinal()]) {
            case 1:
                return MobileKeysApiErrorCode.INVALID_INVITATION_CODE;
            case 2:
            case 3:
                MobileKeysApiErrorCode mobileKeysApiErrorCode2 = MobileKeysApiErrorCode.DEVICE_SETUP_FAILED;
                c = (d + 85) % 128;
                return mobileKeysApiErrorCode2;
            case 4:
                return MobileKeysApiErrorCode.ENDPOINT_NOT_SETUP;
            case 5:
            case 6:
                return MobileKeysApiErrorCode.SERVER_UNREACHABLE;
            case 7:
                return MobileKeysApiErrorCode.SDK_BUSY;
            case 8:
                return MobileKeysApiErrorCode.SDK_INCOMPATIBLE;
            case 9:
                return MobileKeysApiErrorCode.DEVICE_NOT_ELIGIBLE;
            case 10:
                return MobileKeysApiErrorCode.VAULT_CORRUPT;
            case 11:
                return MobileKeysApiErrorCode.REGION_MISMATCHED;
            default:
                return mobileKeysApiErrorCode;
        }
    }

    public static InternalErrorCode valueOf(String str) {
        int i2 = c + 65;
        d = i2 % 128;
        int i3 = i2 % 2;
        InternalErrorCode internalErrorCode = (InternalErrorCode) Enum.valueOf(InternalErrorCode.class, str);
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        d = (c + 1) % 128;
        return internalErrorCode;
    }

    public static InternalErrorCode[] values() {
        d = (c + 15) % 128;
        InternalErrorCode[] internalErrorCodeArr = (InternalErrorCode[]) $VALUES.clone();
        c = (d + 41) % 128;
        return internalErrorCodeArr;
    }

    public static InternalErrorCode fromStatusCode(int i2, InternalErrorCode internalErrorCode) {
        int i3 = (d + 123) % 128;
        c = i3;
        if (i2 != 410) {
            return internalErrorCode;
        }
        d = (i3 + 109) % 128;
        return DEVICE_API_INCOMPATIBLE;
    }
}
