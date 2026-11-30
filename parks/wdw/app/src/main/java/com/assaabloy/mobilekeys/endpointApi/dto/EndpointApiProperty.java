package com.assaabloy.mobilekeys.endpointApi.dto;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Method;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ACCESS_TOKEN' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes13.dex */
public final class EndpointApiProperty {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ EndpointApiProperty[] $VALUES;
    public static final EndpointApiProperty ACCESS_TOKEN;
    public static final EndpointApiProperty APPLICATION_ID;
    public static final EndpointApiProperty APPLICATION_VERSION;
    public static final EndpointApiProperty APP_ID_FOR_NOTIFICATION;
    public static final EndpointApiProperty BLE_CAPABILITY;
    public static final EndpointApiProperty DEVICE_MANUFACTURER;
    public static final EndpointApiProperty DEVICE_MODEL;
    public static final EndpointApiProperty ENC_ALG;
    public static final EndpointApiProperty ENDPOINT_ID;
    public static final EndpointApiProperty FILE_SYSTEM_SIZE;
    public static final EndpointApiProperty FILE_SYSTEM_VERSION;
    public static final EndpointApiProperty HASH_ALG;
    public static final EndpointApiProperty HCE_CAPABILITY;
    public static final EndpointApiProperty LAST_SYNC_TIMESTAMP;
    public static final EndpointApiProperty MOBILE_SDK_VERSION;
    public static final EndpointApiProperty MSISDN;
    public static final EndpointApiProperty NFC_CAPABILITY;
    public static final EndpointApiProperty OPEN_MOBILE_API;
    public static final EndpointApiProperty OS_VERSION;
    public static final EndpointApiProperty PUBLIC_KEY;
    public static final EndpointApiProperty PUSH_ID;
    public static final EndpointApiProperty PUSH_PROVIDER;
    public static final EndpointApiProperty ROOT_DETECTED;
    public static final EndpointApiProperty SECURE_ELEMENT_CPLC;
    public static final EndpointApiProperty SECURE_ELEMENT_ISSUER_ID;
    public static final EndpointApiProperty SECURE_ELEMENT_TYPE;
    public static final EndpointApiProperty SEOS_VERSION;
    public static final EndpointApiProperty SERVER_API_VERSION;
    public static final EndpointApiProperty SIM_OPERATOR;
    public static final EndpointApiProperty SNMP_BUFFER_SIZE;
    public static final EndpointApiProperty SNMP_ENGINE_ID;
    public static final EndpointApiProperty SNMP_USERNAME;
    public static final EndpointApiProperty SSD_DIVERSIFICATION_DATA;
    public static final EndpointApiProperty TOOLS_VERSION;
    private static int a;
    private static long b;
    private static int c;
    private static int d;
    private static char[] e;
    private static int i;
    private String value;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, int r8) {
        /*
            int r8 = r8 + 110
            int r6 = r6 + 4
            int r7 = r7 * 2
            int r0 = 1 - r7
            byte[] r1 = com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L16
            r8 = r6
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r6 = r6 + 1
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L2d:
            int r6 = -r6
            int r6 = r6 + r1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty.$$c(short, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        i = 1;
        d = 0;
        c = 1;
        e();
        EndpointApiProperty endpointApiProperty = new EndpointApiProperty("PUBLIC_KEY", 0, "publicKey");
        PUBLIC_KEY = endpointApiProperty;
        EndpointApiProperty endpointApiProperty2 = new EndpointApiProperty("PUSH_ID", 1, "pushId");
        PUSH_ID = endpointApiProperty2;
        EndpointApiProperty endpointApiProperty3 = new EndpointApiProperty("APPLICATION_VERSION", 2, "applicationVersion");
        APPLICATION_VERSION = endpointApiProperty3;
        EndpointApiProperty endpointApiProperty4 = new EndpointApiProperty("SEOS_VERSION", 3, "seosVersion");
        SEOS_VERSION = endpointApiProperty4;
        EndpointApiProperty endpointApiProperty5 = new EndpointApiProperty("FILE_SYSTEM_VERSION", 4, "fileSystemVersion");
        FILE_SYSTEM_VERSION = endpointApiProperty5;
        EndpointApiProperty endpointApiProperty6 = new EndpointApiProperty("TOOLS_VERSION", 5, "toolsVersion");
        TOOLS_VERSION = endpointApiProperty6;
        EndpointApiProperty endpointApiProperty7 = new EndpointApiProperty("PUSH_PROVIDER", 6, "pushProvider");
        PUSH_PROVIDER = endpointApiProperty7;
        EndpointApiProperty endpointApiProperty8 = new EndpointApiProperty("OS_VERSION", 7, "osVersion");
        OS_VERSION = endpointApiProperty8;
        EndpointApiProperty endpointApiProperty9 = new EndpointApiProperty("MSISDN", 8, "msisdn");
        MSISDN = endpointApiProperty9;
        EndpointApiProperty endpointApiProperty10 = new EndpointApiProperty("HASH_ALG", 9, "hashAlgorithm");
        HASH_ALG = endpointApiProperty10;
        EndpointApiProperty endpointApiProperty11 = new EndpointApiProperty("ENC_ALG", 10, "encryptionAlgorithm");
        ENC_ALG = endpointApiProperty11;
        EndpointApiProperty endpointApiProperty12 = new EndpointApiProperty("SNMP_BUFFER_SIZE", 11, "snmpBufferSize");
        SNMP_BUFFER_SIZE = endpointApiProperty12;
        EndpointApiProperty endpointApiProperty13 = new EndpointApiProperty("FILE_SYSTEM_SIZE", 12, "fileSystemSize");
        FILE_SYSTEM_SIZE = endpointApiProperty13;
        EndpointApiProperty endpointApiProperty14 = new EndpointApiProperty("SECURE_ELEMENT_TYPE", 13, "secureElementType");
        SECURE_ELEMENT_TYPE = endpointApiProperty14;
        EndpointApiProperty endpointApiProperty15 = new EndpointApiProperty("SNMP_USERNAME", 14, "snmpUsername");
        SNMP_USERNAME = endpointApiProperty15;
        EndpointApiProperty endpointApiProperty16 = new EndpointApiProperty("SNMP_ENGINE_ID", 15, "snmpEngineId");
        SNMP_ENGINE_ID = endpointApiProperty16;
        EndpointApiProperty endpointApiProperty17 = new EndpointApiProperty("SSD_DIVERSIFICATION_DATA", 16, "ssdDiversificationData");
        SSD_DIVERSIFICATION_DATA = endpointApiProperty17;
        EndpointApiProperty endpointApiProperty18 = new EndpointApiProperty("SECURE_ELEMENT_ISSUER_ID", 17, "secureElementIssuerId");
        SECURE_ELEMENT_ISSUER_ID = endpointApiProperty18;
        EndpointApiProperty endpointApiProperty19 = new EndpointApiProperty("SECURE_ELEMENT_CPLC", 18, "secureElementCplc");
        SECURE_ELEMENT_CPLC = endpointApiProperty19;
        EndpointApiProperty endpointApiProperty20 = new EndpointApiProperty("APPLICATION_ID", 19, "applicationId");
        APPLICATION_ID = endpointApiProperty20;
        EndpointApiProperty endpointApiProperty21 = new EndpointApiProperty("BLE_CAPABILITY", 20, "bleCapability");
        BLE_CAPABILITY = endpointApiProperty21;
        EndpointApiProperty endpointApiProperty22 = new EndpointApiProperty("HCE_CAPABILITY", 21, "hceCapability");
        HCE_CAPABILITY = endpointApiProperty22;
        EndpointApiProperty endpointApiProperty23 = new EndpointApiProperty("NFC_CAPABILITY", 22, "nfcCapability");
        NFC_CAPABILITY = endpointApiProperty23;
        EndpointApiProperty endpointApiProperty24 = new EndpointApiProperty("OPEN_MOBILE_API", 23, "openMobileApi");
        OPEN_MOBILE_API = endpointApiProperty24;
        EndpointApiProperty endpointApiProperty25 = new EndpointApiProperty("DEVICE_MANUFACTURER", 24, "deviceManufacturer");
        DEVICE_MANUFACTURER = endpointApiProperty25;
        EndpointApiProperty endpointApiProperty26 = new EndpointApiProperty("DEVICE_MODEL", 25, "deviceModel");
        DEVICE_MODEL = endpointApiProperty26;
        EndpointApiProperty endpointApiProperty27 = new EndpointApiProperty("SIM_OPERATOR", 26, "simOperator");
        SIM_OPERATOR = endpointApiProperty27;
        EndpointApiProperty endpointApiProperty28 = new EndpointApiProperty("ROOT_DETECTED", 27, "rootDetected");
        ROOT_DETECTED = endpointApiProperty28;
        EndpointApiProperty endpointApiProperty29 = new EndpointApiProperty("MOBILE_SDK_VERSION", 28, "mobileSdkVersion");
        MOBILE_SDK_VERSION = endpointApiProperty29;
        EndpointApiProperty endpointApiProperty30 = new EndpointApiProperty("LAST_SYNC_TIMESTAMP", 29, "lastSyncTimestamp");
        LAST_SYNC_TIMESTAMP = endpointApiProperty30;
        Object[] objArr = new Object[1];
        f(((Process.getThreadPriority(0) + 20) >> 6) + 12, (char) (24965 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), ImageFormat.getBitsPerPixel(0) + 1, objArr);
        EndpointApiProperty endpointApiProperty31 = new EndpointApiProperty(((String) objArr[0]).intern(), 30, "accessToken");
        ACCESS_TOKEN = endpointApiProperty31;
        EndpointApiProperty endpointApiProperty32 = new EndpointApiProperty("SERVER_API_VERSION", 31, "serverApiVersion");
        SERVER_API_VERSION = endpointApiProperty32;
        Object[] objArr2 = new Object[1];
        f((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 10, (char) Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getEdgeSlop() >> 16) + 12, objArr2);
        EndpointApiProperty endpointApiProperty33 = new EndpointApiProperty("ENDPOINT_ID", 32, ((String) objArr2[0]).intern());
        ENDPOINT_ID = endpointApiProperty33;
        EndpointApiProperty endpointApiProperty34 = new EndpointApiProperty("APP_ID_FOR_NOTIFICATION", 33, "appIdForNotification");
        APP_ID_FOR_NOTIFICATION = endpointApiProperty34;
        $VALUES = new EndpointApiProperty[]{endpointApiProperty, endpointApiProperty2, endpointApiProperty3, endpointApiProperty4, endpointApiProperty5, endpointApiProperty6, endpointApiProperty7, endpointApiProperty8, endpointApiProperty9, endpointApiProperty10, endpointApiProperty11, endpointApiProperty12, endpointApiProperty13, endpointApiProperty14, endpointApiProperty15, endpointApiProperty16, endpointApiProperty17, endpointApiProperty18, endpointApiProperty19, endpointApiProperty20, endpointApiProperty21, endpointApiProperty22, endpointApiProperty23, endpointApiProperty24, endpointApiProperty25, endpointApiProperty26, endpointApiProperty27, endpointApiProperty28, endpointApiProperty29, endpointApiProperty30, endpointApiProperty31, endpointApiProperty32, endpointApiProperty33, endpointApiProperty34};
        i = (a + 59) % 128;
    }

    private EndpointApiProperty(String str, int i2, String str2) {
        super(str, i2);
        this.value = str2;
    }

    static void e() {
        e = new char[]{38151, 17518, 14291, 57666, 53433, 33282, 32155, 11519, 7761, 51662, 47917, 27281, 62630, 9670, 22129, 33010, 45312, 58301, 7215, 19802, 32722, 43108};
        b = -7373453403634457176L;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0276  */
    /* JADX WARN: Code duplicated, block: B:54:0x0277  */
    private static void f(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        $10 = ($11 + 75) % 128;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i2) {
                break;
            }
            int i5 = $11 + 67;
            $10 = i5 % 128;
            int i10 = i5 % 2;
            Class cls = Integer.TYPE;
            if (i10 != 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(e[i3 >>> i4])};
                    Object objE = e.e(-862709795);
                    if (objE == null) {
                        byte b2 = (byte) (-1);
                        byte b3 = (byte) (b2 + 1);
                        objE = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1217, (Process.myPid() >> 22) + 19, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), 1794125508, false, $$c(b2, b3, b3), new Class[]{cls});
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    Object[] objArr3 = {l, Long.valueOf(i4), Long.valueOf(b), Integer.valueOf(c2)};
                    Object objE2 = e.e(1318219869);
                    if (objE2 == null) {
                        int iArgb = 2099 - Color.argb(0, 0, 0, 0);
                        int iBlue = Color.blue(0) + 19;
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 60987);
                        byte b4 = (byte) (-1);
                        byte b5 = (byte) (b4 + 1);
                        String str$$c = $$c(b4, b5, (byte) (b5 + 1));
                        Class cls2 = Long.TYPE;
                        objE2 = e.a(iArgb, iBlue, cIndexOf, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = e.a(2386 - View.getDefaultSize(0, 0), 16 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (4679 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr5 = {Integer.valueOf(e[i3 + i4])};
                Object objE4 = e.e(-862709795);
                if (objE4 == null) {
                    byte b10 = (byte) (-1);
                    byte b11 = (byte) (b10 + 1);
                    objE4 = e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1217, 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), 1794125508, false, $$c(b10, b11, b11), new Class[]{cls});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i4), Long.valueOf(b), Integer.valueOf(c2)};
                Object objE5 = e.e(1318219869);
                if (objE5 == null) {
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 2099;
                    int i11 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 20;
                    char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 60987);
                    byte b12 = (byte) (-1);
                    byte b13 = (byte) (b12 + 1);
                    String str$$c2 = $$c(b12, b13, (byte) (b13 + 1));
                    Class cls3 = Long.TYPE;
                    objE5 = e.a(iNormalizeMetaState, i11, cIndexOf2, -386512572, false, str$$c2, new Class[]{cls3, cls3, cls3, cls});
                }
                jArr[i4] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = e.e(-171558535);
                if (objE6 == null) {
                    objE6 = e.a(ExpandableListView.getPackedPositionGroup(r15) + 2386, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 18, (char) ((Process.myTid() >> 22) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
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
            int i12 = oVar.a;
            if (i12 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i12] = (char) jArr[i12];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = e.e(-171558535);
            if (objE7 == null) {
                objE7 = e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 2386, 17 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (View.MeasureSpec.getMode(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    public static EndpointApiProperty fromValue(String str) throws CloneNotSupportedException {
        EndpointApiProperty[] endpointApiPropertyArrValues = values();
        d = (c + 23) % 128;
        for (EndpointApiProperty endpointApiProperty : endpointApiPropertyArrValues) {
            if (endpointApiProperty.value().equalsIgnoreCase(str)) {
                int i2 = d + 81;
                c = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 24 / 0;
                }
                return endpointApiProperty;
            }
        }
        throw new EnumConstantNotPresentException(EndpointApiProperty.class, str);
    }

    static void init$0() {
        $$a = new byte[]{24, -42, 58, -116};
        $$b = 104;
    }

    public static EndpointApiProperty valueOf(String str) {
        int i2 = c + 95;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            Enum.valueOf(EndpointApiProperty.class, str);
            throw null;
        }
        EndpointApiProperty endpointApiProperty = (EndpointApiProperty) Enum.valueOf(EndpointApiProperty.class, str);
        c = (d + 51) % 128;
        return endpointApiProperty;
    }

    public static EndpointApiProperty[] values() throws CloneNotSupportedException {
        int i2 = d + 91;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            return (EndpointApiProperty[]) $VALUES.clone();
        }
        $VALUES.clone();
        throw null;
    }

    public final String value() {
        int i2 = (d + 99) % 128;
        c = i2;
        String str = this.value;
        d = (i2 + 123) % 128;
        return str;
    }
}
