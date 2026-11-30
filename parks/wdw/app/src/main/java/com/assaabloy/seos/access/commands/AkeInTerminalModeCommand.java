package com.assaabloy.seos.access.commands;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.Session;
import com.assaabloy.seos.access.TerminalAkeParameters;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class AkeInTerminalModeCommand implements Command<Session> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long b;
    private static char c;
    private static int d;
    private static int e;
    private final TerminalAkeParameters parameters;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r5, short r6, int r7) {
        /*
            int r5 = r5 * 2
            int r0 = r5 + 1
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.seos.access.commands.AkeInTerminalModeCommand.$$c
            int r7 = r7 + 112
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r4 = r5
            r7 = r6
            r3 = r2
            goto L28
        L13:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            int r3 = r3 + 1
            r4 = r1[r7]
        L28:
            int r4 = -r4
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AkeInTerminalModeCommand.$$e(short, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        a = 1;
        b = -6173821179268002524L;
        e = 739601799;
        c = (char) 28039;
    }

    AkeInTerminalModeCommand(TerminalAkeParameters terminalAkeParameters) {
        this.parameters = terminalAkeParameters;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 2352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AkeInTerminalModeCommand.e(android.content.Context, int, int, int):java.lang.Object[]");
    }

    private static void f(String str, char c2, String str2, int i, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        String str4 = ResidentOffersDataFactory.EMPTY_STRING;
        if (str3 != null) {
            charArray = str3.toCharArray();
            $11 = ($10 + 87) % 128;
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray2.length;
        char[] cArr3 = new char[length2];
        int i2 = 0;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray2, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        int i3 = 2;
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $10 = ($11 + 121) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(840 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 16 - View.MeasureSpec.makeMeasureSpec(i2, i2), (char) (59308 - View.MeasureSpec.getSize(i2)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i2;
                    byte b3 = (byte) (b2 - 1);
                    objE2 = e.a(1199 - (ViewConfiguration.getPressedStateDuration() >> 16), TextUtils.getCapsMode(str4, i2, i2) + 18, (char) ((-1) - MotionEvent.axisFromString(str4)), 1884845281, false, $$e(b2, b3, (byte) (-b3)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i4 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i4);
                objArr4[i2] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i2;
                    byte b5 = (byte) (b4 - 1);
                    objE3 = e.a(Color.blue(i2) + 2138, 20 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), -668933860, false, $$e(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i5 = cArr2[iIntValue2] * 32718;
                int i10 = i3;
                Object[] objArr5 = new Object[i10];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[0] = Integer.valueOf(i5);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = (byte) (b10 - 1);
                    objE4 = e.a((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2040, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 19, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 1325999519, false, $$e(b10, b11, (byte) (b11 & 9)), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr2[iIntValue2] = c3;
                int i11 = hVar.d;
                cArr4[i11] = (char) (((((long) (c3 ^ charArray3[i11])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) c) ^ (-5063132714524906105L)))));
                hVar.d = i11 + 1;
                i3 = i10;
                str4 = str4;
                i2 = 0;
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

    private static void g(byte b2, byte b3, byte b4, Object[] objArr) {
        int i = 100 - b2;
        byte[] bArr = $$a;
        int i2 = 4 - (b4 * 4);
        int i3 = b3 * 2;
        byte[] bArr2 = new byte[i3 + 1];
        int i4 = -1;
        if (bArr == null) {
            i = i3 + i2;
            i2++;
            bArr = bArr;
            i4 = -1;
        }
        while (true) {
            int i5 = i4 + 1;
            bArr2[i5] = (byte) i;
            if (i5 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i += bArr[i2];
            i2++;
            bArr = bArr;
            i4 = i5;
        }
    }

    static void init$0() {
        $$a = new byte[]{87, 87, 8, -84};
        $$b = 34;
    }

    static void init$1() {
        $$c = new byte[]{15, 18, 78, -115};
        $$d = 29;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        throw new IllegalStateException("This command is not supposed to be used like a regular command");
    }

    public TerminalAkeParameters getParameters() {
        int i = a;
        int i2 = i + 29;
        d = i2 % 128;
        int i3 = i2 % 2;
        TerminalAkeParameters terminalAkeParameters = this.parameters;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        int i5 = i + 1;
        d = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 71 / 0;
        }
        return terminalAkeParameters;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* synthetic */ Session parseResponse(byte[] bArr) {
        int i = a + 121;
        d = i % 128;
        if (i % 2 == 0) {
            return parseResponse(bArr);
        }
        parseResponse(bArr);
        throw null;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        int i = a + 13;
        d = i % 128;
        return i % 2 != 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.assaabloy.seos.access.commands.Command
    public Session parseResponse(byte[] bArr) {
        throw new IllegalStateException("This command is not supposed to be used like a regular command");
    }
}
