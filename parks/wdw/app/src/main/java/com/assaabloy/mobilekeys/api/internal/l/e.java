package com.assaabloy.mobilekeys.api.internal.l;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    public final List<ApduResult> a;
    private final StatusWord b;
    private final EnumC0100e c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.l.e$e, reason: collision with other inner class name */
    public static final class EnumC0100e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static EnumC0100e b;
        private static final /* synthetic */ EnumC0100e[] c;
        private static EnumC0100e d;
        private static int e;
        private static int f;
        private static int g;
        private static int h;
        private static int i;
        private static char j;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, int r8) {
            /*
                int r7 = r7 * 2
                int r7 = 1 - r7
                int r6 = r6 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.e.EnumC0100e.$$a
                int r8 = 121 - r8
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L12
                r3 = r7
                r4 = r2
                goto L24
            L12:
                r3 = r2
            L13:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                int r6 = r6 + 1
                if (r4 != r7) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r3 = r0[r6]
            L24:
                int r3 = -r3
                int r8 = r8 + r3
                r3 = r4
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.EnumC0100e.$$c(short, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            f = 0;
            h = 1;
            i = 0;
            g = 1;
            e();
            Object[] objArr = new Object[1];
            k(Color.red(0), "Ӏ˽婆䢬", "뼻倬㩞ዲ劳녢凊\uf36a婭\u2e7a\ued64嚃꿾瀷㶡䫻Ὴ䂝ࡀ힘", (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), "牥뽘槧꣥", objArr);
            d = new EnumC0100e(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            k((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), "Ӏ˽婆䢬", "黈票\u0a5f\ud8c9ꏝ\ueb18≢꽉鷞칽䕁\ueaae錈钃퍜퓯", (char) (11776 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\udb0d揳ﾚꌭ", objArr2);
            b = new EnumC0100e(((String) objArr2[0]).intern(), 1);
            c = a();
            h = (f + 7) % 128;
        }

        private EnumC0100e(String str, int i2) {
            super(str, i2);
        }

        private static /* synthetic */ EnumC0100e[] a() {
            int i2 = i + 59;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                return new EnumC0100e[]{d, b};
            }
            EnumC0100e[] enumC0100eArr = new EnumC0100e[3];
            enumC0100eArr[0] = d;
            enumC0100eArr[0] = b;
            return enumC0100eArr;
        }

        static void e() {
            a = -1076226337239701177L;
            e = 739601799;
            j = (char) 28039;
        }

        static void init$0() {
            $$a = new byte[]{29, -127, -46, 6};
            $$b = 37;
        }

        private static void k(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
            char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
            if (str != null) {
                $11 = ($10 + 125) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            h hVar = new h();
            int length = charArray2.length;
            char[] cArr2 = new char[length];
            int length2 = cArr.length;
            char[] cArr3 = new char[length2];
            int i3 = 0;
            System.arraycopy(charArray2, 0, cArr2, 0, length);
            System.arraycopy(cArr, 0, cArr3, 0, length2);
            cArr2[0] = (char) (cArr2[0] ^ c2);
            int i4 = 2;
            cArr3[2] = (char) (cArr3[2] + ((char) i2));
            int length3 = charArray3.length;
            char[] cArr4 = new char[length3];
            hVar.d = 0;
            char c3 = 1;
            $10 = ($11 + 1) % 128;
            while (hVar.d < length3) {
                $11 = ($10 + 91) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 839, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i3) + 17, (char) (59308 - (KeyEvent.getMaxKeyCode() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    char c4 = c3;
                    if (objE2 == null) {
                        byte b2 = (byte) (-1);
                        byte b3 = (byte) (b2 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((Process.getThreadPriority(i3) + 20) >> 6), 1884845281, false, $$c(b2, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i5 = cArr2[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i4] = Integer.valueOf(cArr3[iIntValue]);
                    objArr4[c4] = Integer.valueOf(i5);
                    objArr4[i3] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        int i10 = i3;
                        byte b4 = (byte) (-1);
                        byte b5 = (byte) (b4 + 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(i10, i10, i10) + 2138, AndroidCharacter.getMirror('0') - 28, (char) (Process.myTid() >> 22), -668933860, false, $$c(b4, b5, (byte) (b5 | 9)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i11 = cArr2[iIntValue2] * 32718;
                    int i12 = i4;
                    Object[] objArr5 = new Object[i12];
                    objArr5[c4] = Integer.valueOf(cArr3[iIntValue]);
                    objArr5[0] = Integer.valueOf(i11);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b10 = (byte) (-1);
                        byte b11 = (byte) (b10 + 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 2040, 20 - Color.alpha(0), (char) (Color.rgb(0, 0, 0) + 16777216), 1325999519, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                    }
                    cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c5 = hVar.e;
                    cArr2[iIntValue2] = c5;
                    int i13 = hVar.d;
                    cArr4[i13] = (char) (((((long) (c5 ^ charArray3[i13])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) j) ^ (-5063132714524906105L)))));
                    hVar.d = i13 + 1;
                    c3 = c4;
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
            objArr[0] = new String(cArr4);
        }

        public static EnumC0100e valueOf(String str) {
            g = (i + 29) % 128;
            EnumC0100e enumC0100e = (EnumC0100e) Enum.valueOf(EnumC0100e.class, str);
            i = (g + 13) % 128;
            return enumC0100e;
        }

        public static EnumC0100e[] values() {
            i = (g + 83) % 128;
            EnumC0100e[] enumC0100eArr = (EnumC0100e[]) c.clone();
            int i2 = g + 3;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 33 / 0;
            }
            return enumC0100eArr;
        }
    }

    public e(List<ApduResult> list) {
        this(list, (byte) 0);
    }

    private e(List<ApduResult> list, byte b) {
        this.a = list;
        this.b = null;
        this.c = null;
    }
}
