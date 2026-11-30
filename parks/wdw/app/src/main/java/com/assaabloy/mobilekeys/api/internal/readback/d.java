package com.assaabloy.mobilekeys.api.internal.readback;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.util.SeosConstants;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long c;
    private static char f;
    private static int h;
    private static int i;
    private static int j;
    private final com.assaabloy.mobilekeys.api.internal.l.e.a a;
    private com.assaabloy.mobilekeys.api.internal.f.c b = new com.assaabloy.mobilekeys.api.internal.f.e();
    private final String d;
    private final String e;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, byte r7, byte r8) {
        /*
            int r7 = r7 * 2
            int r0 = 1 - r7
            int r6 = 121 - r6
            int r8 = r8 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.readback.d.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2c
        L15:
            r3 = r2
        L16:
            int r8 = r8 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r6 = r6 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.readback.d.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        i = 1;
        c = 4105578593571052299L;
        j = 739601799;
        f = (char) 28039;
    }

    public d(com.assaabloy.mobilekeys.api.internal.l.e.a aVar, String str, String str2) {
        this.a = aVar;
        this.d = str;
        this.e = str2;
    }

    private static List<String> b(ReaderSession readerSession, List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        i = (h + 93) % 128;
        while (it.hasNext()) {
            ApduResult apduResultProcess = readerSession.process(ApduCommand.parseHexString(it.next()));
            arrayList.add(apduResultProcess.toHexString());
            while (apduResultProcess.isMoreDataStatus()) {
                i = (h + 37) % 128;
                apduResultProcess = readerSession.process(SeosApduFactory.getResponseCommand(apduResultProcess.status()));
                arrayList.add(apduResultProcess.toHexString());
                i = (h + 19) % 128;
            }
            if (!apduResultProcess.isValidStatus()) {
                break;
            }
        }
        return arrayList;
    }

    private static void g(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = ($10 + 53) % 128;
        $11 = i3;
        if (str3 != null) {
            $10 = (i3 + 17) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i4 = 0;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        char c3 = 2;
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        $10 = ($11 + 15) % 128;
        while (hVar.d < length3) {
            $11 = ($10 + 117) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - (ViewConfiguration.getPressedStateDuration() >> 16), 17 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4, i4) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i4) + 1200;
                    int iRed = Color.red(i4) + 18;
                    char cMyTid = (char) (Process.myTid() >> 22);
                    byte b = (byte) ($$b & 28);
                    byte b2 = $$a[1];
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iRed, cMyTid, 1884845281, false, $$c(b, (byte) (b2 - 1), (byte) (-b2)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i5 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[c3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i5);
                objArr4[i4] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int iAlpha = 2138 - Color.alpha(i4);
                    int i10 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 20;
                    char mode = (char) View.MeasureSpec.getMode(i4);
                    byte b3 = $$a[1];
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, i10, mode, -668933860, false, $$c((byte) 9, (byte) (b3 - 1), (byte) (-b3)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr2[iIntValue2] * 32718;
                Object[] objArr5 = new Object[2];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[i4] = Integer.valueOf(i11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int keyRepeatTimeout = 2040 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int i12 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 19;
                    char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    byte b4 = $$a[1];
                    byte b5 = (byte) (b4 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, i12, doubleTapTimeout, 1325999519, false, $$c(b5, b5, (byte) (-b4)), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i13 = hVar.d;
                cArr4[i13] = (char) (((((long) (c4 ^ charArray2[i13])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) j) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) f) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                i4 = i4;
                c3 = 2;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[i4] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{2, 1, -97, -52};
        $$b = 42;
    }

    public final void a(String str) throws Throwable {
        ReaderSession readerSessionA;
        ReaderSession readerSession = null;
        try {
            com.assaabloy.mobilekeys.api.internal.f.a aVarE = this.b.e(str, GsonInstrumentation.toJson(new Gson(), new Open(this.d, this.e)), com.assaabloy.mobilekeys.api.internal.f.c.e.d, null);
            int i2 = aVarE.b;
            if (i2 != 200 && i2 != 201 && i2 != 202 && i2 != 204) {
                StringBuilder sb = new StringBuilder();
                Object[] objArr = new Object[1];
                g(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), "皌꽕퉥腅", "ꇷ\uf699敢鈠弥\uec0b迈\uf72e贪ṃ쐉㰛畱闬侰波쥜鮲ቑﾤ", (char) (Process.myTid() >> 22), "띿̈\uecc3Ⲭ", objArr);
                sb.append(((String) objArr[0]).intern());
                sb.append(aVarE.b);
                throw new a(sb.toString());
            }
            Apdus apdus = (Apdus) GsonInstrumentation.fromJson(new Gson(), aVarE.a, Apdus.class);
            if (apdus.getReadbackApdus().isEmpty()) {
                readerSessionA = null;
            } else {
                readerSessionA = this.a.a(SeosConstants.getSeosAppletAid(), false);
                while (!apdus.getReadbackApdus().isEmpty()) {
                    try {
                        com.assaabloy.mobilekeys.api.internal.f.a aVarE2 = this.b.e(str, GsonInstrumentation.toJson(new Gson(), new Apdus(apdus.getSessionId(), b(readerSessionA, apdus.getReadbackApdus()))), com.assaabloy.mobilekeys.api.internal.f.c.e.c, null);
                        int i3 = aVarE2.b;
                        if (i3 != 200) {
                            int i4 = (h + 51) % 128;
                            i = i4;
                            if (i3 != 201) {
                                h = (i4 + 41) % 128;
                                if (i3 != 202 && i3 != 204) {
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr2 = new Object[1];
                                    g(ViewConfiguration.getKeyRepeatDelay() >> 16, "皌꽕퉥腅", "ꇷ\uf699敢鈠弥\uec0b迈\uf72e贪ṃ쐉㰛畱闬侰波쥜鮲ቑﾤ", (char) View.getDefaultSize(0, 0), "띿̈\uecc3Ⲭ", objArr2);
                                    sb2.append(((String) objArr2[0]).intern());
                                    sb2.append(aVarE2.b);
                                    throw new a(sb2.toString());
                                }
                            } else {
                                continue;
                            }
                        }
                        apdus = (Apdus) GsonInstrumentation.fromJson(new Gson(), aVarE2.a, Apdus.class);
                    } catch (Throwable th2) {
                        th = th2;
                        readerSession = readerSessionA;
                        if (readerSession != null) {
                            readerSession.close();
                        }
                        throw th;
                    }
                }
            }
            if (readerSessionA != null) {
                h = (i + 75) % 128;
                readerSessionA.close();
            } else {
                int i5 = h + 23;
                i = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
