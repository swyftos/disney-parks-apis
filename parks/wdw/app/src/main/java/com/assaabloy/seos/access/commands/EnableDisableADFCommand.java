package com.assaabloy.seos.access.commands;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class EnableDisableADFCommand extends VoidResultCommand {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static long d;
    private static int e;
    private boolean enable;
    private Oid oid;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(int r7, byte r8, short r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.commands.EnableDisableADFCommand.$$c
            int r9 = r9 * 4
            int r9 = 3 - r9
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r7 = 108 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2f
        L15:
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r2
        L19:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r8) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L28:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2f:
            int r7 = r7 + r0
            r0 = r9
            r9 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.EnableDisableADFCommand.$$g(int, byte, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        c = 1;
        d = 2553624242154325528L;
    }

    EnableDisableADFCommand(Oid oid, boolean z) {
        this.oid = oid;
        this.enable = z;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r29, int r30, int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 2032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.EnableDisableADFCommand.e(android.content.Context, int, int, int):java.lang.Object[]");
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        q qVar = new q();
        char[] cArrA = q.a(d ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i2 = qVar.b;
            if (i2 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 107) % 128;
            int i3 = i2 - 4;
            qVar.e = i3;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(d)};
                Object objE = e.e(-783806121);
                if (objE == null) {
                    int iCombineMeasuredStates = 1982 - View.combineMeasuredStates(0, 0);
                    int defaultSize = 19 - View.getDefaultSize(0, 0);
                    char c2 = (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1);
                    byte b = (byte) ($$c[0] - 1);
                    byte b2 = b;
                    String str$$g = $$g(b, b2, b2);
                    Class cls = Long.TYPE;
                    objE = e.a(iCombineMeasuredStates, defaultSize, c2, 1999382606, false, str$$g, new Class[]{cls, cls, cls});
                }
                cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = e.e(-113631497);
                if (objE2 == null) {
                    int capsMode = 2079 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    int packedPositionGroup = 20 - ExpandableListView.getPackedPositionGroup(r8);
                    char c3 = (char) (56879 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)));
                    byte b3 = $$c[0];
                    byte b4 = (byte) (b3 - 1);
                    objE2 = e.a(capsMode, packedPositionGroup, c3, 1600006126, false, $$g(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 115) % 128;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void h(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 4
            int r0 = r8 + 1
            byte[] r1 = com.assaabloy.seos.access.commands.EnableDisableADFCommand.$$a
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r6 = 100 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L23:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r7
            int r7 = r1 + 1
            r1 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.EnableDisableADFCommand.h(short, int, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{82, 53, 19, 66};
        $$b = 213;
    }

    static void init$1() {
        $$c = new byte[]{1, 35, 42, 11};
        $$f = 138;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand apduCommandDeactivateAdfCommand;
        int i;
        c = (e + 69) % 128;
        if (this.enable) {
            apduCommandDeactivateAdfCommand = SeosApduFactory.activateAdfCommand(this.oid.seosData(), this.oid.relative());
            i = c + 69;
        } else {
            apduCommandDeactivateAdfCommand = SeosApduFactory.deactivateAdfCommand(this.oid.seosData(), this.oid.relative());
            i = c + 81;
        }
        e = i % 128;
        return apduCommandDeactivateAdfCommand;
    }

    Oid oid() {
        int i = e + 105;
        c = i % 128;
        int i2 = i % 2;
        Oid oid = this.oid;
        if (i2 == 0) {
            int i3 = 27 / 0;
        }
        return oid;
    }

    @Override // com.assaabloy.seos.access.commands.VoidResultCommand, com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        int i = c + 115;
        e = i % 128;
        if (i % 2 == 0) {
            return false;
        }
        throw null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Enable Disable ADF by OID {oid=");
        sb.append(this.oid);
        sb.append(", enable=");
        sb.append(this.enable);
        sb.append('}');
        String string = sb.toString();
        c = (e + 83) % 128;
        return string;
    }
}
