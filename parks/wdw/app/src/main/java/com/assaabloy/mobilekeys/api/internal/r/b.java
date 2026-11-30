package com.assaabloy.mobilekeys.api.internal.r;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static char[] c;
    private static int d;
    private static int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, short r7, byte r8) {
        /*
            int r7 = r7 + 117
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.b.$$a
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r6 = r6 * 2
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L17
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r8 = -r8
            int r7 = r7 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.b.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        a = 1;
        b = 0;
        d = 1;
        a();
        a = (e + 109) % 128;
    }

    public static Map<EndpointApiProperty, String> a(EndpointInfo endpointInfo, com.assaabloy.mobilekeys.api.internal.b.a aVar, ApiConfiguration apiConfiguration, ApplicationProperty[] applicationPropertyArr) throws Throwable {
        TreeMap treeMap = new TreeMap();
        b(apiConfiguration, treeMap);
        a(applicationPropertyArr, treeMap);
        a(aVar, treeMap);
        c(endpointInfo, treeMap);
        d(treeMap);
        int i = b + 1;
        d = i % 128;
        if (i % 2 != 0) {
            return treeMap;
        }
        throw null;
    }

    public static Map<EndpointApiProperty, String> b(c cVar, ApplicationProperty... applicationPropertyArr) throws Throwable {
        int i = d + 105;
        b = i % 128;
        if (i % 2 == 0) {
            return a(cVar.d, cVar.b, cVar.e, applicationPropertyArr);
        }
        a(cVar.d, cVar.b, cVar.e, applicationPropertyArr);
        throw null;
    }

    private static void c(EndpointInfo endpointInfo, Map<EndpointApiProperty, String> map) throws Throwable {
        if (endpointInfo != null) {
            b = (d + 51) % 128;
            map.put(EndpointApiProperty.HASH_ALG, String.valueOf((int) endpointInfo.getHashAlgorithm().algorithmId()));
            map.put(EndpointApiProperty.ENC_ALG, String.valueOf((int) endpointInfo.getEncryptionAlgorithm().algorithmId()));
            map.put(EndpointApiProperty.FILE_SYSTEM_SIZE, endpointInfo.getAllocatedFileSystemSize());
            map.put(EndpointApiProperty.SEOS_VERSION, endpointInfo.getEndpointAppVersion());
            map.put(EndpointApiProperty.TOOLS_VERSION, endpointInfo.getToolsVersion());
            map.put(EndpointApiProperty.FILE_SYSTEM_VERSION, endpointInfo.getFileSystemVersion());
            if (!endpointInfo.isPersonalized()) {
                map.put(EndpointApiProperty.SNMP_USERNAME, endpointInfo.getUsername());
                d = (b + 73) % 128;
            }
            if (endpointInfo.getSeosId() != null) {
                int i = d + 107;
                b = i % 128;
                if (i % 2 != 0) {
                    String seosId = endpointInfo.getSeosId();
                    Object[] objArr = new Object[1];
                    f(false, "\u0001", new int[]{19, 1, 75, 0}, objArr);
                    if (seosId.equals(((String) objArr[0]).intern())) {
                        return;
                    }
                } else {
                    String seosId2 = endpointInfo.getSeosId();
                    Object[] objArr2 = new Object[1];
                    f(true, "\u0001", new int[]{19, 1, 75, 0}, objArr2);
                    if (seosId2.equals(((String) objArr2[0]).intern())) {
                        return;
                    }
                }
                map.put(EndpointApiProperty.ENDPOINT_ID, endpointInfo.getSeosId());
                b = (d + 75) % 128;
            }
        }
    }

    private static void d(Map<EndpointApiProperty, String> map) throws Throwable {
        b = (d + 7) % 128;
        EndpointApiProperty endpointApiProperty = EndpointApiProperty.SECURE_ELEMENT_TYPE;
        Object[] objArr = new Object[1];
        f(true, null, new int[]{0, 8, 31, 4}, objArr);
        map.put(endpointApiProperty, ((String) objArr[0]).intern());
        map.put(EndpointApiProperty.SSD_DIVERSIFICATION_DATA, null);
        EndpointApiProperty endpointApiProperty2 = EndpointApiProperty.SECURE_ELEMENT_ISSUER_ID;
        Object[] objArr2 = new Object[1];
        f(false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001", new int[]{8, 11, 160, 0}, objArr2);
        map.put(endpointApiProperty2, ((String) objArr2[0]).intern());
        d = (b + 79) % 128;
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            int i2 = $10 + 27;
            $11 = i2 % 128;
            if (i2 % 2 == 0) {
                str2.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = c;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        int i13 = i3;
                        byte b2 = (byte) i13;
                        byte b3 = (byte) (b2 + 3);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1934, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(i13) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i13) == 0.0d ? 0 : -1)), -1365535612, false, $$c(b2, b3, (byte) (b3 - 3)), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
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
            cArr = cArr2;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i14 = sVar.e;
                if (i14 >= i5) {
                    break;
                }
                $10 = ($11 + 69) % 128;
                if (bArr2[i14] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 1659, 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1), 1956421081, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1621, 18 - (Process.myTid() >> 22), (char) (KeyEvent.getMaxKeyCode() >> 16), -1206098790, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                    }
                    cArr4[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(422 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 55 - ((Process.getThreadPriority(0) + 20) >> 6), (char) Drawable.resolveOpacity(0, 0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            $10 = ($11 + 79) % 128;
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            $10 = ($11 + 25) % 128;
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i15 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i15, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i15);
        } else {
            i = 0;
        }
        if (z) {
            $10 = ($11 + 1) % 128;
            char[] cArr6 = new char[i5];
            sVar.e = i;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                cArr6[i16] = cArr3[(i5 - i16) - 1];
                sVar.e = i16 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i5) {
                    break;
                }
                cArr3[i17] = (char) (cArr3[i17] - iArr[2]);
                sVar.e = i17 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{32, 60, 4, SeosApduFactory.INS_FS_OPS};
        $$b = 186;
    }

    private static void a(ApplicationProperty[] applicationPropertyArr, Map<EndpointApiProperty, String> map) {
        b = (d + 97) % 128;
        if (applicationPropertyArr != null) {
            int length = applicationPropertyArr.length;
            for (int i = 0; i < length; i++) {
                int i2 = b + 35;
                d = i2 % 128;
                if (i2 % 2 != 0) {
                    ApplicationProperty applicationProperty = applicationPropertyArr[i];
                    if (applicationProperty.key() == ApplicationProperty.Key.PUSH_ID) {
                        map.put(EndpointApiProperty.PUSH_ID, applicationProperty.value());
                    }
                } else {
                    applicationPropertyArr[i].key();
                    ApplicationProperty.Key key = ApplicationProperty.Key.PUSH_ID;
                    throw null;
                }
            }
        }
        b = (d + 91) % 128;
    }

    private static void b(ApiConfiguration apiConfiguration, Map<EndpointApiProperty, String> map) {
        int i = d + 15;
        b = i % 128;
        if (i % 2 == 0) {
            map.put(EndpointApiProperty.APPLICATION_VERSION, apiConfiguration.applicationDescription());
            map.put(EndpointApiProperty.APPLICATION_ID, apiConfiguration.applicationId());
            map.put(EndpointApiProperty.APP_ID_FOR_NOTIFICATION, apiConfiguration.appIdForNotification());
            int i2 = d + 23;
            b = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        map.put(EndpointApiProperty.APPLICATION_VERSION, apiConfiguration.applicationDescription());
        map.put(EndpointApiProperty.APPLICATION_ID, apiConfiguration.applicationId());
        map.put(EndpointApiProperty.APP_ID_FOR_NOTIFICATION, apiConfiguration.appIdForNotification());
        throw null;
    }

    private static void a(com.assaabloy.mobilekeys.api.internal.b.a aVar, Map<EndpointApiProperty, String> map) {
        int i = b;
        int i2 = i + 121;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (aVar != null) {
            d = (i + 125) % 128;
            map.put(EndpointApiProperty.OS_VERSION, aVar.e());
            map.put(EndpointApiProperty.PUSH_PROVIDER, aVar.n());
            map.put(EndpointApiProperty.BLE_CAPABILITY, Boolean.toString(aVar.d()));
            map.put(EndpointApiProperty.HCE_CAPABILITY, Boolean.toString(aVar.c()));
            map.put(EndpointApiProperty.NFC_CAPABILITY, Boolean.toString(false));
            map.put(EndpointApiProperty.OPEN_MOBILE_API, aVar.a());
            map.put(EndpointApiProperty.DEVICE_MANUFACTURER, aVar.f());
            map.put(EndpointApiProperty.DEVICE_MODEL, aVar.h());
            map.put(EndpointApiProperty.SIM_OPERATOR, aVar.g());
            map.put(EndpointApiProperty.ROOT_DETECTED, Boolean.toString(aVar.k()));
            map.put(EndpointApiProperty.MOBILE_SDK_VERSION, aVar.b());
            map.put(EndpointApiProperty.ACCESS_TOKEN, aVar.r());
        }
    }

    static void a() {
        c = new char[]{31643, 31620, 31644, 31636, 31635, 31636, 31619, 31632, 31625, 31489, 31514, 31517, 31497, 31497, 31516, 31514, 31489, 31497, 31512, 31693};
    }
}
