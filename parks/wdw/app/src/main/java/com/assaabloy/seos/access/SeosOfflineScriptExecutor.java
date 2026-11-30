package com.assaabloy.seos.access;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class SeosOfflineScriptExecutor {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static int[] c;
    private static int e;
    private final ScriptExecutorBehavior behavior;
    private final ApduConnection connection;

    public interface ScriptExecutorBehavior {

        public enum ProgressType {
            SKIP,
            CONSUME,
            STOP
        }

        ProgressType receivedResult(ApduCommand apduCommand, ApduResult apduResult, ApduConnection apduConnection, List<ApduResult> list);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r5, int r6, short r7) {
        /*
            int r7 = 68 - r7
            int r5 = r5 * 3
            int r0 = r5 + 1
            byte[] r1 = com.assaabloy.seos.access.SeosOfflineScriptExecutor.$$c
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L20:
            int r3 = r3 + 1
            r4 = r1[r6]
        L24:
            int r4 = -r4
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosOfflineScriptExecutor.$$e(byte, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        b = 0;
        e = 1;
        c = new int[]{-1647166391, 875312661, 1200529632, 337911571, -604538563, -1161716500, -814663772, -209952555, -413821724, -1011908563, -882966165, 339937227, 932007981, 562410728, 1976339729, 1135431296, -315155681, 455289714};
    }

    public SeosOfflineScriptExecutor(ApduConnection apduConnection, ScriptExecutorBehavior scriptExecutorBehavior) {
        this.connection = apduConnection;
        this.behavior = scriptExecutorBehavior;
    }

    private static void a(int[] iArr, int i, Object[] objArr) throws Throwable {
        n nVar = new n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = c;
        Class cls = Integer.TYPE;
        int i3 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            $10 = ($11 + 43) % 128;
            int i4 = 0;
            while (i4 < length) {
                int i5 = $10 + 33;
                $11 = i5 % 128;
                if (i5 % i2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i4])};
                        Object objE = e.e(451735595);
                        if (objE == null) {
                            int modifierMetaStateMask = 2216 - ((byte) KeyEvent.getModifierMetaStateMask());
                            int i10 = (TypedValue.complexToFraction(i3, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i3, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20;
                            char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(i3, i3);
                            byte b2 = (byte) i3;
                            byte b3 = b2;
                            objE = e.a(modifierMetaStateMask, i10, cMakeMeasureSpec, -1131886286, false, $$e(b2, b3, b3), new Class[]{cls});
                        }
                        iArr3[i4] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    i2 = i2;
                    Object[] objArr3 = {Integer.valueOf(iArr2[i4])};
                    Object objE2 = e.e(451735595);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 2217, 19 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) View.combineMeasuredStates(0, 0), -1131886286, false, $$e(b4, b5, b5), new Class[]{cls});
                    }
                    iArr3[i4] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                }
                i4++;
                i2 = i2;
                i3 = 0;
            }
            iArr2 = iArr3;
        }
        int i11 = i2;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = c;
        int i12 = 16;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr4 = {Integer.valueOf(iArr5[i13])};
                Object objE3 = e.e(451735595);
                if (objE3 == null) {
                    int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 2218;
                    int scrollDefaultDelay = 20 - (ViewConfiguration.getScrollDefaultDelay() >> i12);
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> i12);
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE3 = e.a(modifierMetaStateMask2, scrollDefaultDelay, edgeSlop, -1131886286, false, $$e(b10, b11, b11), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                i13++;
                i12 = i12;
                cArr = cArr;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        int i14 = i12;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $10 = ($11 + 49) % 128;
            int i16 = iArr[i15];
            char c2 = (char) (i16 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i16;
            cArr3[1] = c3;
            char c4 = (char) (iArr[i15 + 1] >> 16);
            cArr3[i11] = c4;
            char c5 = (char) iArr[i15 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            n.a(iArr4);
            int i17 = 0;
            while (i17 < i14) {
                int i18 = $11 + 87;
                $10 = i18 % 128;
                if (i18 % 2 != 0) {
                    int i19 = nVar.e ^ iArr4[i17];
                    nVar.e = i19;
                    int iD = n.d(i19);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i11] = nVar;
                    objArr5[1] = Integer.valueOf(iD);
                    objArr5[0] = nVar;
                    Object objE4 = e.e(92779548);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = e.a(1199 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 18 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), -1545368315, false, $$e(b12, b13, (byte) (b13 + 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i17 += 35;
                } else {
                    int i20 = nVar.e ^ iArr4[i17];
                    nVar.e = i20;
                    int iD2 = n.d(i20);
                    Object[] objArr6 = new Object[4];
                    objArr6[3] = nVar;
                    objArr6[i11] = nVar;
                    objArr6[1] = Integer.valueOf(iD2);
                    objArr6[0] = nVar;
                    Object objE5 = e.e(92779548);
                    if (objE5 == null) {
                        byte b14 = (byte) 0;
                        byte b15 = b14;
                        objE5 = e.a(1199 - Gravity.getAbsoluteGravity(0, 0), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 17, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), -1545368315, false, $$e(b14, b15, (byte) (b15 + 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue2;
                    i17++;
                }
                i14 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            i14 = 16;
            int i23 = i21 ^ iArr4[16];
            nVar.b = i23;
            int i24 = iArr4[17] ^ i22;
            nVar.e = i24;
            cArr3[0] = (char) (i24 >>> 16);
            cArr3[1] = (char) i24;
            cArr3[i11] = (char) (i23 >>> 16);
            cArr3[3] = (char) i23;
            n.a(iArr4);
            int i25 = nVar.d;
            cArr2[i25 * 2] = cArr3[0];
            cArr2[(i25 * 2) + 1] = cArr3[1];
            cArr2[(i25 * 2) + 2] = cArr3[i11];
            cArr2[(i25 * 2) + 3] = cArr3[3];
            int i26 = i11;
            Object[] objArr7 = new Object[i26];
            objArr7[1] = nVar;
            objArr7[0] = nVar;
            Object objE6 = e.e(1813404730);
            if (objE6 == null) {
                byte b16 = (byte) 0;
                byte b17 = b16;
                objE6 = e.a(View.resolveSize(0, 0) + 1199, View.getDefaultSize(0, 0) + 18, (char) View.resolveSizeAndState(0, 0, 0), -898472669, false, $$e(b16, b17, (byte) (b17 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE6).invoke(null, objArr7);
            i11 = i26;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static java.lang.Object[] d(android.content.Context r36, int r37, int r38, int r39) {
        /*
            Method dump skipped, instruction units count: 2276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosOfflineScriptExecutor.d(android.content.Context, int, int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(int r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 + 98
            int r6 = r6 * 3
            int r0 = 1 - r6
            int r5 = r5 * 3
            int r5 = r5 + 4
            byte[] r1 = com.assaabloy.seos.access.SeosOfflineScriptExecutor.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L17
            r4 = r5
            r7 = r6
            r3 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L25:
            r4 = r1[r5]
            int r3 = r3 + 1
        L29:
            int r5 = r5 + 1
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SeosOfflineScriptExecutor.f(int, short, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{48, 24, 3, -68};
        $$b = 243;
    }

    static void init$1() {
        $$c = new byte[]{88, 57, -60, -3};
        $$d = 65;
    }

    public List<ApduResult> execute(List<ApduCommand> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (ApduCommand apduCommand : list) {
            e = (b + 105) % 128;
            ApduResult apduResultSend = this.connection.send(apduCommand);
            ScriptExecutorBehavior scriptExecutorBehavior = this.behavior;
            boolean z = true;
            if (scriptExecutorBehavior != null) {
                b = (e + 65) % 128;
                ScriptExecutorBehavior.ProgressType progressTypeReceivedResult = scriptExecutorBehavior.receivedResult(apduCommand, apduResultSend, this.connection, arrayList);
                if (progressTypeReceivedResult == ScriptExecutorBehavior.ProgressType.SKIP) {
                    b = (e + 5) % 128;
                } else {
                    z = false;
                }
                if (progressTypeReceivedResult == ScriptExecutorBehavior.ProgressType.STOP) {
                    break;
                }
            }
            if (z) {
                arrayList.add(apduResultSend);
            }
            while (apduResultSend.isMoreDataStatus()) {
                b = (e + 85) % 128;
                apduResultSend = this.connection.send(SeosApduFactory.getResponseCommand(apduResultSend.status()));
                arrayList.add(apduResultSend);
            }
            b = (e + 93) % 128;
        }
        return arrayList;
    }

    public SeosOfflineScriptExecutor(ApduConnection apduConnection) {
        this(apduConnection, null);
    }
}
