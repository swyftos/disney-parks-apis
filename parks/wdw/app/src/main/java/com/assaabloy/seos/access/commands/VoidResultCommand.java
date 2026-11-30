package com.assaabloy.seos.access.commands;

import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public abstract class VoidResultCommand implements Command<Void> {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final byte[] $$h = null;
    private static final int $$i = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char b;
    private static char c;
    private static char d;
    private static char e;
    private static int g;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$j(byte r6, short r7, int r8) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 114
            int r8 = r8 * 4
            int r8 = r8 + 4
            byte[] r0 = com.assaabloy.seos.access.commands.VoidResultCommand.$$h
            int r6 = r6 * 4
            int r6 = 1 - r6
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r6
            r7 = r8
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r8]
        L27:
            int r3 = -r3
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.VoidResultCommand.$$j(byte, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        g = 1;
        c = (char) 25616;
        b = (char) 19014;
        d = (char) 12203;
        e = (char) 19750;
    }

    VoidResultCommand() {
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 2259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.VoidResultCommand.b(int, int):java.lang.Object[]");
    }

    static void init$0() {
        $$d = new byte[]{85, -66, 11, 93};
        $$e = 97;
    }

    static void init$1() {
        $$h = new byte[]{107, 8, -89, -111};
        $$i = 110;
    }

    private static void l(String str, int i, Object[] objArr) throws Throwable {
        int i2 = $10 + 77;
        $11 = i2 % 128;
        int i3 = 2;
        if (i2 % 2 == 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        k kVar = new k();
        char[] cArr = new char[charArray.length];
        kVar.c = 0;
        char[] cArr2 = new char[2];
        while (true) {
            int i4 = kVar.c;
            if (i4 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i);
                return;
            }
            cArr2[0] = charArray[i4];
            char c2 = 1;
            cArr2[1] = charArray[i4 + 1];
            int i5 = 58224;
            int i10 = 0;
            while (i10 < 16) {
                $10 = ($11 + 89) % 128;
                char c3 = cArr2[c2];
                char c4 = cArr2[0];
                char c5 = c2;
                int i11 = i3;
                int i12 = (c4 + i5) ^ ((c4 << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(e);
                    objArr2[i11] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[0] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objE = e.a(2000 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 36922), -1173732311, false, $$j(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c5] = cCharValue;
                    char c10 = cArr2[0];
                    int i14 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                    int i15 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(b);
                    objArr3[i11] = Integer.valueOf(i15);
                    objArr3[c5] = Integer.valueOf(i14);
                    objArr3[0] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = e.a(2001 - View.MeasureSpec.getSize(0), ((Process.getThreadPriority(0) + 20) >> 6) + 19, (char) (36969 - AndroidCharacter.getMirror('0')), -1173732311, false, $$j(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i10++;
                    c2 = c5;
                    i3 = i11;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i16 = i3;
            char c11 = c2;
            int i17 = kVar.c;
            cArr[i17] = cArr2[0];
            cArr[i17 + 1] = cArr2[c11];
            i3 = i16;
            Object[] objArr4 = new Object[i3];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 873, 17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 52120), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.commands.VoidResultCommand.$$d
            int r7 = r7 * 2
            int r1 = 1 - r7
            int r8 = r8 * 2
            int r8 = r8 + 99
            int r6 = r6 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L17
            r8 = r6
            r3 = r7
            r4 = r2
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            int r6 = r6 + 1
            r3 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2e:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.VoidResultCommand.m(byte, short, byte, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* bridge */ /* synthetic */ Void parseResponse(byte[] bArr) {
        g = (a + 27) % 128;
        Void response = parseResponse(bArr);
        g = (a + 111) % 128;
        return response;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        a = (g + 75) % 128;
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.assaabloy.seos.access.commands.Command
    public Void parseResponse(byte[] bArr) {
        int i = a + 7;
        g = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }
}
