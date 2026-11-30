package com.assaabloy.mobilekeys.api.internal.r;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysProgressCallback;
import com.assaabloy.mobilekeys.api.ProgressEvent;
import com.assaabloy.mobilekeys.api.ProgressType;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public abstract class d implements com.assaabloy.mobilekeys.api.internal.d.b {
    private static final byte[] $$h = null;
    private static final int $$i = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static long e;
    private final com.assaabloy.mobilekeys.api.internal.f.c b;
    private final MobileKeysCallback d;

    static class b {
        final String a;
        final String c;
        final String d;

        b(String str, String str2, String str3) {
            this.a = str3;
            this.c = str;
            this.d = str2;
        }
    }

    static class e extends Exception {
        final InternalErrorCode a;

        e(String str) {
            super(str);
            this.a = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$j(int r5, short r6, short r7) {
        /*
            int r5 = r5 + 107
            int r6 = r6 * 2
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.r.d.$$h
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L17
            r3 = r6
            r5 = r7
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L25:
            r3 = r1[r7]
        L27:
            int r7 = r7 + 1
            int r3 = -r3
            int r5 = r5 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.d.$$j(int, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        c = 1;
        e = 6914588520678361669L;
    }

    d(com.assaabloy.mobilekeys.api.internal.f.c cVar, MobileKeysCallback mobileKeysCallback) {
        this.b = cVar;
        this.d = mobileKeysCallback;
    }

    static void init$0() {
        $$h = new byte[]{89, -82, -32, -71};
        $$i = 49;
    }

    private static void m(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 51) % 128;
            charArray = str.toCharArray();
            $11 = ($10 + 37) % 128;
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(e ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i2 = qVar.b;
            if (i2 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 83) % 128;
            int i3 = i2 - 4;
            qVar.e = i3;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int iBlue = 1982 - Color.blue(0);
                    int iResolveOpacity = 19 - Drawable.resolveOpacity(0, 0);
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b2 = (byte) ($$i & 7);
                    byte b3 = (byte) (b2 - 1);
                    String str$$j = $$j(b2, b3, b3);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, iResolveOpacity, cLastIndexOf, 1999382606, false, str$$j, new Class[]{cls, cls, cls});
                }
                cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2079, 20 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 56878), 1600006126, false, $$j(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 101) % 128;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    protected abstract b b(String str) throws e;

    protected abstract void b();

    protected abstract void c();

    final void c(ProgressType progressType) {
        int i = c + 67;
        a = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        MobileKeysCallback mobileKeysCallback = this.d;
        if (mobileKeysCallback instanceof MobileKeysProgressCallback) {
            ((MobileKeysProgressCallback) mobileKeysCallback).handleMobileKeysTransactionProgress(new ProgressEvent(progressType));
        }
        c = (a + 23) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.b
    public final com.assaabloy.mobilekeys.api.internal.d.e d() throws Throwable {
        try {
            com.assaabloy.mobilekeys.api.internal.f.a aVarD = d(this.b);
            while (true) {
                int i = aVarD.b;
                if (i != 200 && i != 201 && i != 202 && i != 204) {
                    break;
                }
                int i2 = a + 89;
                c = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                String str = aVarD.a;
                if (str == null || str.isEmpty()) {
                    break;
                }
                a = (c + 45) % 128;
                b bVarB = b(aVarD.a);
                aVarD = this.b.e(bVarB.d, bVarB.c, com.assaabloy.mobilekeys.api.internal.f.c.e.c, bVarB.a);
            }
            b();
            int i3 = aVarD.b;
            if (i3 != 200 && i3 != 201) {
                int i4 = a + 103;
                c = i4 % 128;
                if (i4 % 2 != 0 ? i3 != 202 : i3 != 18139) {
                    if (i3 != 204) {
                        MobileKeysCallback mobileKeysCallback = this.d;
                        InternalErrorCode internalErrorCodeFromStatusCode = InternalErrorCode.fromStatusCode(aVarD.b);
                        StringBuilder sb = new StringBuilder();
                        Object[] objArr = new Object[1];
                        m("섦셴\ueb6c얳絖⺝⁓箫ꋆʽ㡻\ue5f0뒐侇\uf37eꍔ\uf1fb둺깟ṗ⫯\uf142椯픨柝㹚⏎逄ꀣ笵麗伻\udd11ꀚ姺\u0a60", ViewConfiguration.getFadingEdgeLength() >> 16, objArr);
                        sb.append(((String) objArr[0]).intern());
                        sb.append(aVarD.b);
                        Object[] objArr2 = new Object[1];
                        m("陭陁⨆Ҝ묷쉾\ue621ⳡ丿쏝﹇उ", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr2);
                        sb.append(((String) objArr2[0]).intern());
                        sb.append(aVarD.a);
                        return new com.assaabloy.mobilekeys.api.internal.d.o(mobileKeysCallback, new ApiException(internalErrorCodeFromStatusCode, sb.toString(), InternalErrorCode.toAdditionalErrorCode(InternalErrorCode.fromStatusCode(aVarD.b), MobileKeysApiAdditionalErrorCode.REQUEST_FAILURE.additionalErrorMessage)));
                    }
                }
            }
            c();
            return new com.assaabloy.mobilekeys.api.internal.d.o(this.d);
        } catch (com.assaabloy.mobilekeys.api.internal.f.f e2) {
            return new com.assaabloy.mobilekeys.api.internal.d.o(this.d, new ApiException(InternalErrorCode.SERVER_COMMUNICATION_FAILED, e2, (MobileKeysApiAdditionalErrorCode) null));
        } catch (e e3) {
            return new com.assaabloy.mobilekeys.api.internal.d.o(this.d, new ApiException(e3.a, e3, (MobileKeysApiAdditionalErrorCode) null));
        }
    }

    protected abstract com.assaabloy.mobilekeys.api.internal.f.a d(com.assaabloy.mobilekeys.api.internal.f.c cVar) throws com.assaabloy.mobilekeys.api.internal.f.f;
}
