package com.assaabloy.mobilekeys.api.ble.b.c.d.a;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.common.tools.ArrayUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger b;
    private static long c;
    private static UUID d;
    private static com.assaabloy.mobilekeys.api.ble.b.a.d.a.e e;
    private static int f;
    private static int g;
    private static int h;
    private static char i;
    private static int j;
    private static int o;
    private final SparseArray<com.assaabloy.mobilekeys.api.ble.b.a.d.a.e> a;

    private static String $$c(int i2, int i3, int i4) {
        int i5 = i2 * 4;
        int i10 = 121 - i3;
        int i11 = 4 - (i4 * 3);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[1 - i5];
        int i12 = 0 - i5;
        int i13 = -1;
        if (bArr == null) {
            i11++;
            i10 += -i11;
        }
        while (true) {
            i13++;
            bArr2[i13] = (byte) i10;
            if (i13 == i12) {
                return new String(bArr2, 0);
            }
            byte b2 = bArr[i11];
            i11++;
            i10 += -b2;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        o = 1;
        g = 0;
        h = 1;
        b();
        Object[] objArr = new Object[1];
        k(ViewConfiguration.getKeyRepeatDelay() >> 16, "\uf28a魅躤\uf6c9", "ꨊꃏ右ю媙軾ᑝ뽎\u0602\udcc0䧨埇嬾㈋哀普\ue3f9퇀殱\uf46c貴鰞㷬ῂ\uecfc䗲⊽羐\uf7dbꜦ\ufde9閫쯭\ue95a츓Ϩ", (char) Color.alpha(0), "ﯩ伯ᏸ䎬", objArr);
        d = UUID.fromString(((String) objArr[0]).intern());
        Intrinsics.checkNotNullParameter(d.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr2 = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getLongPressTimeout() >> 16), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 43, (char) (Color.argb(0, 0, 0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            b = (Log4KeysLogger) ((Method) objE).invoke(null, objArr2);
            e = new com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.C0089e().b(com.assaabloy.mobilekeys.api.ble.b.a.d.a.c.f).a();
            j = (o + 71) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public d(SparseArray<byte[]> sparseArray) throws Throwable {
        SparseArray<com.assaabloy.mobilekeys.api.ble.b.a.d.a.e> sparseArray2 = new SparseArray<>();
        this.a = sparseArray2;
        sparseArray2.append(302, e);
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(sparseArray.valueAt(i2));
            this.a.append(iKeyAt, com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.b(byteBufferWrap, Short.valueOf(Short.reverseBytes(byteBufferWrap.getShort())), e));
        }
    }

    private static UUID a(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        UUID uuid = new UUID(byteBufferOrder.getLong(), byteBufferOrder.getLong());
        h = (g + 69) % 128;
        return uuid;
    }

    private com.assaabloy.mobilekeys.api.ble.b.a.d.a.e b(byte[] bArr) throws Throwable {
        g = (h + 53) % 128;
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            short sReverseBytes = Short.reverseBytes(byteBufferWrap.getShort());
            com.assaabloy.mobilekeys.api.ble.b.a.d.a.e eVarB = com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.b(byteBufferWrap, Short.valueOf(sReverseBytes), this.a.get(sReverseBytes, e));
            int i2 = g + 55;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 38 / 0;
            }
            return eVarB;
        } catch (RuntimeException unused) {
            return e;
        }
    }

    private static String e(byte[] bArr) {
        String str = new String(bArr);
        int i2 = g + 13;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{118, SeosApduFactory.INS_CORE_ADMINISTRATION, -46, -115};
        $$b = 251;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    private static void k(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        Object charArray;
        char[] charArray2;
        int i3 = $10 + 81;
        $11 = i3 % 128;
        char c3 = 2;
        int i4 = 0;
        if (i3 % 2 == 0) {
            int i5 = 4 / 0;
            if (str3 != null) {
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
        } else if (str3 != null) {
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = (char[]) charArray;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            $10 = ($11 + 25) % 128;
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i2));
        int length3 = charArray3.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - View.resolveSizeAndState(i4, i4, i4), 16 - (TypedValue.complexToFloat(i4) > 0.0f ? 1 : (TypedValue.complexToFloat(i4) == 0.0f ? 0 : -1)), (char) (View.resolveSize(i4, i4) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1198 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i4, i4), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), 1884845281, false, $$c(b2, (byte) (b2 | 8), b2), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i10 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[c3] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i4] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b3 = (byte) i4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - View.MeasureSpec.getMode(i4), 20 - View.combineMeasuredStates(i4, i4), (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), -668933860, false, $$c(b3, (byte) (b3 | 9), b3), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr3[iIntValue2] * 32718;
                Object[] objArr5 = new Object[2];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[i4] = Integer.valueOf(i11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int tapTimeout = 2040 - (ViewConfiguration.getTapTimeout() >> 16);
                    int i12 = 20 - (ExpandableListView.getPackedPositionForGroup(i4) > r13 ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == r13 ? 0 : -1));
                    int i13 = i4;
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(i13, i13);
                    byte b4 = (byte) i13;
                    byte b5 = b4;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, i12, absoluteGravity, 1325999519, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i14 = hVar.d;
                cArr5[i14] = (char) (((((long) (c4 ^ charArray3[i14])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) f) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) i) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                c3 = 2;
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

    public final e d(byte[] bArr) {
        Integer numValueOf;
        c cVar;
        UUID uuidA = d;
        com.assaabloy.mobilekeys.api.ble.b.a.d.a.e eVarB = e;
        String strE = ResidentOffersDataFactory.EMPTY_STRING;
        Integer num = null;
        try {
            a aVar = new a(bArr);
            numValueOf = null;
            while (true) {
                try {
                    int i2 = aVar.read();
                    if (i2 <= 0) {
                        cVar = null;
                    } else {
                        int i3 = aVar.read();
                        int i4 = i2 - 1;
                        byte[] bArr2 = new byte[i4];
                        if (aVar.read(bArr2, 0, i4) < i4) {
                            h = (g + 109) % 128;
                            cVar = null;
                        } else {
                            cVar = new c((byte) i3, bArr2);
                        }
                    }
                    if (cVar != null) {
                        byte b2 = cVar.e;
                        if (b2 != -1) {
                            switch (b2) {
                                case 7:
                                    if (ArrayUtils.copy(cVar.b).length != 16) {
                                        g = (h + 85) % 128;
                                    } else {
                                        int i5 = h + 71;
                                        g = i5 % 128;
                                        if (i5 % 2 != 0) {
                                            a(ArrayUtils.copy(cVar.b));
                                            throw null;
                                        }
                                        uuidA = a(ArrayUtils.copy(cVar.b));
                                    }
                                    break;
                                case 8:
                                case 9:
                                    strE = e(ArrayUtils.copy(cVar.b));
                                    break;
                                case 10:
                                    numValueOf = Integer.valueOf(ArrayUtils.copy(cVar.b)[0]);
                                    g = (h + 85) % 128;
                                    break;
                                default:
                                    g = (h + 85) % 128;
                                    break;
                            }
                        } else {
                            eVarB = b(ArrayUtils.copy(cVar.b));
                        }
                    }
                } catch (Exception unused) {
                    num = numValueOf;
                    Log4KeysLogger log4KeysLogger = b;
                    Object[] objArr = new Object[1];
                    k(KeyEvent.getDeadChar(0, 0) - 1392301376, "\uf28a魅躤\uf6c9", "瘌⤱杸꒼牬♞䧠ν\uf80eﮟ녶㏥쉊ܪ䋒䗩ꔎ皏秞⯌끛뙍㝋ဝ兒ᯅ뇥쭦꿸ꧩꝌ홖׆楎怖ⷮ蔍", (char) ((-16777216) - Color.rgb(0, 0, 0)), "쁪̪ڭ\uf151", objArr);
                    log4KeysLogger.warn(((String) objArr[0]).intern());
                    numValueOf = num;
                }
            }
        } catch (Exception unused2) {
        }
        return new e(uuidA, eVarB, strE, numValueOf);
    }

    static void b() {
        c = 5725672973261643533L;
        f = 739601799;
        i = (char) 28039;
    }
}
