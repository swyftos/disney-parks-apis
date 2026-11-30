package com.assaabloy.seos.access;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.commands.CommandResult;
import com.assaabloy.seos.access.commands.SelectionCommands;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class SeosConnection {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char b;
    private static char c;
    private static char d;
    private static char e;
    private static int h;
    private final ApduConnection apduConnection;
    private Session currentSession;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r5, short r6, int r7) {
        /*
            int r5 = r5 * 3
            int r0 = r5 + 1
            int r7 = r7 + 4
            int r6 = r6 * 4
            int r6 = 114 - r6
            byte[] r1 = com.assaabloy.seos.access.SeosConnection.$$c
            byte[] r0 = new byte[r0]
            r2 = -1
            if (r1 != 0) goto L14
            r3 = r5
            r6 = r7
            goto L29
        L14:
            r4 = r7
            r7 = r6
            r6 = r4
        L17:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r0[r2] = r3
            if (r2 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r0, r6)
            return r5
        L25:
            int r6 = r6 + 1
            r3 = r1[r6]
        L29:
            int r7 = r7 + r3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosConnection.$$e(byte, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        h = 1;
        b = (char) 17276;
        e = (char) 29266;
        d = (char) 29574;
        c = (char) 34919;
    }

    public SeosConnection(ApduConnection apduConnection) {
        this.apduConnection = apduConnection;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] c(int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 2145
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosConnection.c(int, int):java.lang.Object[]");
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        k kVar = new k();
        char[] cArr = new char[charArray.length];
        int i2 = 0;
        kVar.c = 0;
        int i3 = 2;
        char[] cArr2 = new char[2];
        while (true) {
            int i4 = kVar.c;
            if (i4 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i);
                return;
            }
            int i5 = $10;
            $11 = (i5 + 31) % 128;
            cArr2[i2] = charArray[i4];
            char c2 = 1;
            cArr2[1] = charArray[i4 + 1];
            $11 = (i5 + 49) % 128;
            int i10 = 58224;
            int i11 = i2;
            while (i11 < 16) {
                $11 = ($10 + 113) % 128;
                char c3 = cArr2[c2];
                char c4 = cArr2[i2];
                char c5 = c2;
                int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                int i14 = i3;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(c);
                    objArr2[i14] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i2] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 2001;
                        int tapTimeout = 19 - (ViewConfiguration.getTapTimeout() >> 16);
                        char cResolveSizeAndState = (char) (36921 - View.resolveSizeAndState(i2, i2, i2));
                        byte b2 = (byte) i2;
                        byte b3 = b2;
                        objE = e.a(iIndexOf, tapTimeout, cResolveSizeAndState, -1173732311, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c5] = cCharValue;
                    char c10 = cArr2[i2];
                    int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e);
                    objArr3[i14] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i2] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int i17 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2000;
                        int modifierMetaStateMask = 18 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int i18 = i2;
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i18) + 36922);
                        byte b4 = (byte) i18;
                        byte b5 = b4;
                        objE2 = e.a(i17, modifierMetaStateMask, cIndexOf, -1173732311, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c2 = c5;
                    i3 = i14;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i19 = i3;
            char c11 = c2;
            int i20 = kVar.c;
            cArr[i20] = cArr2[0];
            cArr[i20 + 1] = cArr2[c11];
            Object[] objArr4 = new Object[i19];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 872, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 16, (char) (52120 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i3 = i19;
            i2 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(int r5, byte r6, byte r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 1
            byte[] r0 = com.assaabloy.seos.access.SeosConnection.$$a
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r7 = r7 * 3
            int r7 = r7 + 99
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            r4 = r0[r6]
        L28:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosConnection.g(int, byte, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{117, -116, -123, 47};
        $$b = 216;
    }

    static void init$1() {
        $$c = new byte[]{127, 82, -5, 64};
        $$d = 223;
    }

    private void verifyCommandResult(CommandResult commandResult, String str) throws SessionException {
        a = (h + 55) % 128;
        if (commandResult.status() != CommandResult.Status.SUCCESS) {
            throw new SessionException(SessionException.Phase.SELECT_SEOS, str);
        }
        h = (a + 35) % 128;
    }

    public void close() {
        h = (a + 85) % 128;
        this.currentSession.close();
        ApduConnection apduConnection = this.apduConnection;
        if (apduConnection instanceof Closeable) {
            int i = h + 47;
            a = i % 128;
            try {
                if (i % 2 == 0) {
                    ((Closeable) apduConnection).close();
                } else {
                    ((Closeable) apduConnection).close();
                    throw null;
                }
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    Session establishCardSession(TerminalAkeParameters terminalAkeParameters) throws SessionException {
        a = (h + 19) % 128;
        Session sessionEstablishSession = establishSession(terminalAkeParameters.getCardSessionParameters(), terminalAkeParameters);
        int i = a + 95;
        h = i % 128;
        if (i % 2 != 0) {
            return sessionEstablishSession;
        }
        throw null;
    }

    public Session establishSession(SessionParameters sessionParameters) throws SessionException {
        a = (h + 125) % 128;
        Session sessionEstablishSession = establishSession(sessionParameters, null);
        int i = h + 31;
        a = i % 128;
        if (i % 2 != 0) {
            int i2 = 24 / 0;
        }
        return sessionEstablishSession;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (r0.execute(com.assaabloy.seos.access.commands.SelectionCommands.selectSeosByAID()).status() == com.assaabloy.seos.access.commands.CommandResult.Status.SUCCESS) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r0.execute(com.assaabloy.seos.access.commands.SelectionCommands.selectSeosByAID()).status() == com.assaabloy.seos.access.commands.CommandResult.Status.SUCCESS) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        throw new com.assaabloy.seos.access.util.SeosException("Could not select Seos");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.assaabloy.seos.access.domain.AlgorithmInfo readAlgorithmInfo() {
        /*
            r4 = this;
            int r0 = com.assaabloy.seos.access.SeosConnection.a
            int r0 = r0 + 123
            int r0 = r0 % 128
            com.assaabloy.seos.access.SeosConnection.h = r0
            com.assaabloy.seos.access.Session r0 = r4.currentSession
            if (r0 == 0) goto L15
            com.assaabloy.seos.access.domain.SelectionResult r4 = r0.selectionResult()
            com.assaabloy.seos.access.domain.AlgorithmInfo r4 = r4.algorithmInfo()
            return r4
        L15:
            com.assaabloy.seos.access.SessionImpl r0 = new com.assaabloy.seos.access.SessionImpl
            com.assaabloy.seos.access.ApduConnection r1 = r4.apduConnection
            r2 = 0
            r0.<init>(r1, r2)
            com.assaabloy.seos.access.ApduConnection r4 = r4.apduConnection
            boolean r4 = r4.requiresSelectAid()
            if (r4 == 0) goto L5c
            int r4 = com.assaabloy.seos.access.SeosConnection.a
            int r4 = r4 + 59
            int r1 = r4 % 128
            com.assaabloy.seos.access.SeosConnection.h = r1
            r1 = 2
            int r4 = r4 % r1
            if (r4 != 0) goto L43
            com.assaabloy.seos.access.commands.Command r4 = com.assaabloy.seos.access.commands.SelectionCommands.selectSeosByAID()
            com.assaabloy.seos.access.commands.CommandResult r4 = r0.execute(r4)
            com.assaabloy.seos.access.commands.CommandResult$Status r4 = r4.status()
            com.assaabloy.seos.access.commands.CommandResult$Status r3 = com.assaabloy.seos.access.commands.CommandResult.Status.SUCCESS
            int r1 = r1 / r2
            if (r4 != r3) goto L54
            goto L5c
        L43:
            com.assaabloy.seos.access.commands.Command r4 = com.assaabloy.seos.access.commands.SelectionCommands.selectSeosByAID()
            com.assaabloy.seos.access.commands.CommandResult r4 = r0.execute(r4)
            com.assaabloy.seos.access.commands.CommandResult$Status r4 = r4.status()
            com.assaabloy.seos.access.commands.CommandResult$Status r1 = com.assaabloy.seos.access.commands.CommandResult.Status.SUCCESS
            if (r4 != r1) goto L54
            goto L5c
        L54:
            com.assaabloy.seos.access.util.SeosException r4 = new com.assaabloy.seos.access.util.SeosException
            java.lang.String r0 = "Could not select Seos"
            r4.<init>(r0)
            throw r4
        L5c:
            com.assaabloy.seos.access.auth.GenesisPrivacyKeyset r4 = new com.assaabloy.seos.access.auth.GenesisPrivacyKeyset
            r4.<init>()
            com.assaabloy.seos.access.commands.Command r4 = com.assaabloy.seos.access.commands.SelectionCommands.selectGdfWithPrivacy(r4)
            com.assaabloy.seos.access.commands.CommandResult r4 = r0.execute(r4)
            com.assaabloy.seos.access.commands.CommandResult$Status r0 = r4.status()
            com.assaabloy.seos.access.commands.CommandResult$Status r1 = com.assaabloy.seos.access.commands.CommandResult.Status.SUCCESS
            if (r0 != r1) goto L82
            boolean r0 = r4.hasResponseData()
            if (r0 == 0) goto L82
            java.lang.Object r4 = r4.responseData()
            com.assaabloy.seos.access.domain.SelectionResult r4 = (com.assaabloy.seos.access.domain.SelectionResult) r4
            com.assaabloy.seos.access.domain.AlgorithmInfo r4 = r4.algorithmInfo()
            return r4
        L82:
            com.assaabloy.seos.access.util.SeosException r4 = new com.assaabloy.seos.access.util.SeosException
            java.lang.String r0 = "Failed to read Seos algorithm info"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosConnection.readAlgorithmInfo():com.assaabloy.seos.access.domain.AlgorithmInfo");
    }

    public Session resumeSession(SelectionResult selectionResult, SessionEstablishmentResult sessionEstablishmentResult, boolean z) throws SessionException {
        int i = h + 25;
        int i2 = i % 128;
        a = i2;
        if (i % 2 != 0) {
            throw null;
        }
        Session session = this.currentSession;
        if (session != null) {
            int i3 = i2 + 97;
            h = i3 % 128;
            if (i3 % 2 == 0) {
                session.isOpen();
                throw null;
            }
            if (session.isOpen()) {
                throw new IllegalStateException("There is already an open session on this ApduConnection");
            }
        }
        SessionImpl sessionImpl = new SessionImpl(this.apduConnection, z);
        if (this.apduConnection.requiresSelectAid()) {
            h = (a + 51) % 128;
            verifyCommandResult(sessionImpl.execute(SelectionCommands.selectSeosByAID()), "Could not select Seos");
            h = (a + 99) % 128;
        }
        sessionImpl.resumeSession(selectionResult, sessionEstablishmentResult, z);
        this.currentSession = sessionImpl;
        return sessionImpl;
    }

    private Session establishSession(SessionParameters sessionParameters, TerminalAkeParameters terminalAkeParameters) throws SessionException {
        Session session = this.currentSession;
        if (session != null && session.isOpen()) {
            throw new IllegalStateException("There is already an open session on this ApduConnection");
        }
        SessionImpl sessionImpl = new SessionImpl(this.apduConnection, sessionParameters.isRequireSecureMessaging() || terminalAkeParameters != null);
        if (this.apduConnection.requiresSelectAid()) {
            verifyCommandResult(sessionImpl.execute(SelectionCommands.selectSeosByAID()), "Could not select Seos");
        }
        sessionImpl.establishSession(sessionParameters, terminalAkeParameters);
        this.currentSession = sessionImpl;
        return sessionImpl;
    }
}
