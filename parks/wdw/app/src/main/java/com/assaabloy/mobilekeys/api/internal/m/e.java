package com.assaabloy.mobilekeys.api.internal.m;

import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementException;
import com.assaabloy.seos.access.Select;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.SessionException;
import com.assaabloy.seos.access.SessionParameters;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.DisabledPrivacyKeyset;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.Commands;
import com.assaabloy.seos.access.commands.SeosObjects;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.OtpCounter;
import com.assaabloy.seos.access.domain.OtpValue;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.s;
import java.lang.reflect.Method;
import kotlin.Unit;

/* JADX INFO: loaded from: classes13.dex */
public class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char[] b;
    private static char e;
    private static char f;
    private static int g;
    private static char h;
    private static int i;
    private final MobileKey c;
    private final com.assaabloy.mobilekeys.api.internal.l.e.a d;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, short r6, int r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.m.e.$$a
            int r6 = r6 + 4
            int r5 = 120 - r5
            int r7 = r7 * 2
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L15
            r5 = r6
            r3 = r7
            r4 = r2
            goto L2a
        L15:
            r3 = r6
            r6 = r5
            r5 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r5 = r5 + 1
            int r4 = r3 + 1
            if (r3 != r7) goto L28
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L28:
            r3 = r0[r5]
        L2a:
            int r6 = r6 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.m.e.$$c(int, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        g = 1;
        b = new char[]{31656, 31555, 31554, 31592, 31579, 31549, 31559, 31657, 31534, 31473, 31498, 31527, 31531, 31474, 31500, 31525, 31546, 31508, 31507, 31545, 31525, 31500, 31501, 31472, 31500, 31499, 31501, 31499, 31499, 31496, 31525, 31531, 31474, 31500, 31525, 31524, 31494, 31497, 31501, 31499, 31494, 31524, 31529, 31472, 31502, 31472, 31477, 31472, 31501, 31473, 31501, 31516, 31687, 31646, 31657, 31688, 31649, 31617, 31641, 31644, 31617, 31646, 31641, 31672, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31642, 31622, 31646, 31644, 31689, 31643, 31638, 31636, 31639, 31639, 31655, 31657, 31638, 31636, 31638, 31639, 31634, 31656, 31634, 31644, 31638, 31682, 31644, 31619, 31646, 31640, 31642, 31639, 31642, 31620, 31619, 31689, 31619, 31649, 31688, 31652, 31643, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644, 31653, 31651, 31634, 31643, 31617, 31616, 31621, 31617, 31637, 31643, 31643, 31671, 31648, 31644, 31636, 31644, 31619, 31645, 31646, 31622, 31651, 31672, 31636, 31689, 31619, 31642, 31639, 31640, 31636, 31638, 31638, 31644, 31662, 31659, 31683, 31638, 31641, 31641, 31643, 31641, 31642, 31644, 31652, 31652, 31643, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644, 31685, 31637, 31643, 31643, 31671, 31648, 31644, 31636, 31644, 31619, 31645, 31646, 31622, 31651, 31672, 31636, 31643, 31619, 31649, 31667, 31670, 31682, 31684, 31694, 31652, 31643, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644};
        a = (char) 31975;
        e = (char) 20379;
        h = (char) 60109;
        f = (char) 3530;
    }

    public e(com.assaabloy.mobilekeys.api.internal.l.e.a aVar, MobileKey mobileKey) {
        this.d = aVar;
        this.c = mobileKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 1135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.m.e.e(android.content.Context, int, int):java.lang.Object[]");
    }

    static void init$0() {
        $$a = new byte[]{94, 48, -70, SeosApduFactory.INS_SELECT_ADF};
        $$b = 102;
    }

    private static void j(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i2;
        String str2 = str;
        $10 = ($11 + 7) % 128;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = b;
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
                        byte b2 = (byte) i3;
                        byte b3 = (byte) (b2 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(i3) + 1935, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), -1365535612, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    $10 = ($11 + 61) % 128;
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
            char c = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i5) {
                    break;
                }
                $10 = ($11 + 27) % 128;
                if (bArr2[i13] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        int i14 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1658;
                        int i15 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18;
                        char c2 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1);
                        byte b4 = (byte) ($$b & 11);
                        byte b5 = (byte) (b4 - 3);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i14, i15, c2, 1956421081, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 3;
                        byte b11 = (byte) (b10 - 4);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1621, 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) Drawable.resolveOpacity(0, 0), -1206098790, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 420, 55 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i16 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i16, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i16);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            while (true) {
                sVar.e = i2;
                int i17 = sVar.e;
                if (i17 >= i5) {
                    break;
                }
                cArr6[i17] = cArr3[(i5 - i17) - 1];
                i2 = i17 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            $11 = ($10 + 13) % 128;
            sVar.e = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i5) {
                    break;
                }
                cArr3[i18] = (char) (cArr3[i18] - iArr[2]);
                sVar.e = i18 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        $10 = ($11 + 15) % 128;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 67) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i4 = 0;
        kVar.c = 0;
        int i5 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = kVar.c;
            if (i10 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i11 = $11 + 105;
            $10 = i11 % 128;
            int i12 = 58224;
            char c = 1;
            if (i11 % i5 != 0) {
                cArr3[i4] = cArr[i10];
                cArr3[1] = cArr[i10];
                i3 = 1;
            } else {
                cArr3[i4] = cArr[i10];
                cArr3[1] = cArr[i10 + 1];
                i3 = i4;
            }
            while (i3 < 16) {
                char c2 = cArr3[c];
                char c3 = cArr3[i4];
                char c4 = c;
                int i13 = (c3 + i12) ^ ((c3 << 4) + ((char) (((long) h) ^ (-6802317001536085062L))));
                int i14 = c3 >>> 5;
                int i15 = i4;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(f);
                    objArr2[i5] = Integer.valueOf(i14);
                    objArr2[c4] = Integer.valueOf(i13);
                    objArr2[i15] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) (-1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (ViewConfiguration.getWindowTouchSlop() >> 8), 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 36921), -1173732311, false, $$c((byte) ($$b & 31), b2, (byte) (b2 + 1)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c4] = cCharValue;
                    char c5 = cArr3[i15];
                    int i16 = (cCharValue + i12) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                    int i17 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e);
                    objArr3[i5] = Integer.valueOf(i17);
                    objArr3[c4] = Integer.valueOf(i16);
                    objArr3[i15] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        byte b3 = (byte) (-1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(i15) + 2002, 19 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 36921), -1173732311, false, $$c((byte) ($$b & 31), b3, (byte) (b3 + 1)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i12 -= 40503;
                    i3++;
                    c = c4;
                    i4 = i15;
                    i5 = i5;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i4;
            int i19 = i5;
            char c10 = c;
            int i20 = kVar.c;
            cArr2[i20] = cArr3[i18];
            cArr2[i20 + 1] = cArr3[c10];
            Object[] objArr4 = new Object[i19];
            objArr4[c10] = kVar;
            objArr4[i18] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i18, i18) + 873, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 15, (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i18) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i5 = i19;
            i4 = 0;
        }
    }

    public final String b() throws SessionException {
        Session session = null;
        try {
            Session sessionB = this.d.b(new SessionParameters.Builder().setSelection(Select.extendedSelectAdf(this.c.getIdentifier().oid(), new Oid[0])).setPrivacyKeyset(new DisabledPrivacyKeyset(KeyNumber.KEY_0)).build());
            CommandResult commandResultExecute = sessionB.execute(Commands.getSeosObject(SeosObjects.OTP_VALUE));
            Object[] objArr = new Object[1];
            j(true, "\u0001\u0000\u0001\u0001\u0000\u0001\u0000", new int[]{0, 7, 97, 0}, objArr);
            com.assaabloy.mobilekeys.api.internal.util.d.e(commandResultExecute, ((String) objArr[0]).intern());
            if (commandResultExecute.hasResponseData()) {
                String str = ((OtpValue) commandResultExecute.responseData()).formatted();
                g = (i + 99) % 128;
                sessionB.close();
                Unit unit = Unit.INSTANCE;
                return str;
            }
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            j(true, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001", new int[]{7, 45, 146, 0}, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(this.c);
            throw new SecureElementException(sb.toString(), MobileKeysApiAdditionalErrorCode.PERMISSION_DENIED_FOR_GENERATING_OTP);
        } catch (Throwable th2) {
            if (0 == 0) {
                g = (i + 123) % 128;
            } else {
                session.close();
                Unit unit2 = Unit.INSTANCE;
            }
            throw th2;
        }
    }

    public final long d() throws Throwable {
        Session session = null;
        try {
            Session sessionB = this.d.b(new SessionParameters.Builder().setSelection(Select.extendedSelectAdf(this.c.getIdentifier().oid(), new Oid[0])).setPrivacyKeyset(new DisabledPrivacyKeyset(KeyNumber.KEY_0)).build());
            try {
                CommandResult commandResultExecute = sessionB.execute(Commands.getSeosObject(SeosObjects.OTP_COUNTER_VALUE));
                Object[] objArr = new Object[1];
                j(true, "\u0001\u0000\u0001\u0001\u0000\u0001\u0000", new int[]{0, 7, 97, 0}, objArr);
                com.assaabloy.mobilekeys.api.internal.util.d.e(commandResultExecute, ((String) objArr[0]).intern());
                if (!commandResultExecute.hasResponseData()) {
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr2 = new Object[1];
                    j(true, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001", new int[]{7, 45, 146, 0}, objArr2);
                    sb.append(((String) objArr2[0]).intern());
                    sb.append(this.c);
                    throw new SecureElementException(sb.toString(), MobileKeysApiAdditionalErrorCode.PERMISSION_DENIED_FOR_GENERATING_OTP);
                }
                long jCounter = ((OtpCounter) commandResultExecute.responseData()).counter();
                int i2 = i + 43;
                g = i2 % 128;
                if (i2 % 2 == 0) {
                    sessionB.close();
                    Unit unit = Unit.INSTANCE;
                    throw null;
                }
                sessionB.close();
                Unit unit2 = Unit.INSTANCE;
                i = (g + 27) % 128;
                return jCounter;
            } catch (Throwable th2) {
                th = th2;
                session = sessionB;
                if (session != null) {
                    session.close();
                    Unit unit3 = Unit.INSTANCE;
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
