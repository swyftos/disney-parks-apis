package com.assaabloy.mobilekeys.api.ble.b.a.d.c;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    public static final c a;
    public static final c b;
    public static final c d;
    public static final c e;
    private static int f;
    private static int g;
    private static final /* synthetic */ c[] h;
    private static char i;
    private static long j;
    private static int k;
    private static int n;
    private static int o;
    public final String c;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, short r8) {
        /*
            int r8 = r8 + 112
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.c.$$a
            int r6 = r6 * 2
            int r1 = r6 + 1
            int r7 = r7 * 4
            int r7 = 3 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r7
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.c.c.$$c(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        n = 0;
        o = 1;
        g = 0;
        k = 1;
        b();
        Object[] objArr = new Object[1];
        l(ViewConfiguration.getMaximumDrawingCacheSize() >> 24, "\u0000\u0000\u0000\u0000", "谷㡧ҕ\uda8b", (char) (30902 - Gravity.getAbsoluteGravity(0, 0)), "륭㈰뚵쥸", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        l(View.getDefaultSize(0, 0), "\u0000\u0000\u0000\u0000", "谷㡧ҕ\uda8b", (char) (30902 - (ViewConfiguration.getPressedStateDuration() >> 16)), "륭㈰뚵쥸", objArr2);
        a = new c(strIntern, 0, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        l(ViewConfiguration.getTapTimeout() >> 16, "\u0000\u0000\u0000\u0000", "夡᳐ᨍ햁\uf4e6ꩀꑛ⯩", (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), "\ue480陉镔䢀", objArr3);
        String strIntern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        l(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u0000\u0000\u0000\u0000", "쯗瀊ᕰ䂍\uaad5몾㤸ᰛ", (char) (ViewConfiguration.getJumpTapTimeout() >> 16), "핁월㊰풶", objArr4);
        e = new c(strIntern2, 1, ((String) objArr4[0]).intern());
        Object[] objArr5 = new Object[1];
        l(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1, "\u0000\u0000\u0000\u0000", "᧹끃榟鮳ཊ꼏崏㙾ﱞ˙", (char) (ViewConfiguration.getPressedStateDuration() >> 16), "ꊌ訩\ue5ce\udf58", objArr5);
        String strIntern3 = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        l('0' - AndroidCharacter.getMirror('0'), "\u0000\u0000\u0000\u0000", "﵍\ue7e1䡉ᴌ䵃ɳ\uec09낞\u0fe6ʨ", (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), "媸豟\ud8d3⣹", objArr6);
        d = new c(strIntern3, 2, ((String) objArr6[0]).intern());
        Object[] objArr7 = new Object[1];
        l(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) - 443905077, "\u0000\u0000\u0000\u0000", "\uf050鄅ا皵펹仆幸ᴞ贇㟢芙\ue215빩", (char) (45688 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), "쮚誋知욲", objArr7);
        String strIntern4 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        l((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1570365952, "\u0000\u0000\u0000\u0000", "ᴜဥ改\uf2f3納\ue2a4Ê骐ᆟ踉ꥈᱸ홤", (char) (22472 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), "ī駢졝덗", objArr8);
        b = new c(strIntern4, 3, ((String) objArr8[0]).intern());
        h = e();
        o = (n + 57) % 128;
    }

    private c(String str, int i2, String str2) {
        super(str, i2);
        this.c = str2;
    }

    static void b() {
        j = -5063132714524906105L;
        f = 739601799;
        i = (char) 58867;
    }

    private static /* synthetic */ c[] e() {
        int i2 = (k + 57) % 128;
        g = i2;
        c[] cVarArr = {a, e, d, b};
        k = (i2 + 41) % 128;
        return cVarArr;
    }

    static void init$0() {
        $$a = new byte[]{99, 85, 114, 58};
        $$b = 35;
    }

    private static void l(int i2, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        $11 = ($10 + 33) % 128;
        char[] charArray = str3 != null ? str3.toCharArray() : str3;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = charArray.length;
        char[] cArr = new char[length];
        int length2 = charArray3.length;
        char[] cArr2 = new char[length2];
        int i3 = 0;
        System.arraycopy(charArray, 0, cArr, 0, length);
        System.arraycopy(charArray3, 0, cArr2, 0, length2);
        cArr[0] = (char) (cArr[0] ^ c);
        int i4 = 2;
        cArr2[2] = (char) (cArr2[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr3 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $11 = ($10 + 89) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 841, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 15, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i3;
                    byte b3 = b2;
                    objE2 = e.a(1199 - (ViewConfiguration.getPressedStateDuration() >> 16), 18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i3), 1884845281, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i5 = cArr[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr2[iIntValue]);
                objArr4[1] = Integer.valueOf(i5);
                objArr4[i3] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 2138;
                    int i10 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 19;
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(i3, i3);
                    byte b4 = (byte) i3;
                    byte b5 = b4;
                    objE3 = e.a(tapTimeout, i10, absoluteGravity, -668933860, false, $$c(b4, b5, b5), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr[iIntValue2] * 32718;
                int i12 = i4;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(cArr2[iIntValue]);
                objArr5[i3] = Integer.valueOf(i11);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) i3;
                    byte b11 = b10;
                    objE4 = e.a((Process.myTid() >> 22) + 2040, 21 - (AudioTrack.getMaxVolume() > 0 ? 1 : (AudioTrack.getMaxVolume() == 0 ? 0 : -1)), (char) ('0' - AndroidCharacter.getMirror('0')), 1325999519, false, $$c(b10, b11, (byte) (b11 | 9)), new Class[]{cls, cls});
                }
                cArr2[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c2 = hVar.e;
                cArr[iIntValue2] = c2;
                int i13 = hVar.d;
                cArr3[i13] = (char) (((((long) (c2 ^ charArray2[i13])) ^ (j ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) f) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) i) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                i4 = i12;
                i3 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr3);
    }

    public static c valueOf(String str) {
        int i2 = g + 55;
        k = i2 % 128;
        int i3 = i2 % 2;
        c cVar = (c) Enum.valueOf(c.class, str);
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        int i5 = k + 79;
        g = i5 % 128;
        if (i5 % 2 == 0) {
            return cVar;
        }
        throw null;
    }

    public static c[] values() {
        k = (g + 81) % 128;
        c[] cVarArr = (c[]) h.clone();
        int i2 = k + 39;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return cVarArr;
        }
        throw null;
    }
}
