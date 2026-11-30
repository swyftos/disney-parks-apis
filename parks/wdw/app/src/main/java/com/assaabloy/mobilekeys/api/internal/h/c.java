package com.assaabloy.mobilekeys.api.internal.h;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.nfc.cardemulation.HostApduService;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.preference.Preference;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.hce.HceConnectionEvent;
import com.assaabloy.mobilekeys.api.hce.NfcParameters;
import com.assaabloy.mobilekeys.api.internal.g;
import com.assaabloy.mobilekeys.api.internal.i;
import com.assaabloy.mobilekeys.api.internal.j;
import com.assaabloy.mobilekeys.api.internal.m;
import com.assaabloy.mobilekeys.api.internal.q;
import com.assaabloy.mobilekeys.api.internal.s;
import com.assaabloy.mobilekeys.api.internal.statistics.ae;
import com.assaabloy.mobilekeys.api.internal.statistics.ah;
import com.assaabloy.mobilekeys.api.internal.statistics.h;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class c extends HostApduService implements s {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 0;

    @NotNull
    public static final C0099c Companion;
    private static final long NFC_TRANSACTION_INTERVAL = 750;
    private static char[] a;
    private static char b;
    private static int c;
    private static int d;
    private static int e;
    private static int j;
    private static int numberOfNfcTransactionsOccurred;

    @NotNull
    private static final Lazy<Handler> unlockTransactionTimeoutHandler$delegate;

    @NotNull
    private final Log4KeysLogger logger;
    private int reason = -1;
    private m session;

    @NotNull
    private final Handler timeoutHandler;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.internal.h.c$c, reason: collision with other inner class name */
    public static final class C0099c {
        private C0099c() {
        }

        public static final /* synthetic */ Handler e() {
            return (Handler) c.access$getUnlockTransactionTimeoutHandler$delegate$cp().getValue();
        }

        public /* synthetic */ C0099c(byte b) {
            this();
        }
    }

    static final class d extends Lambda implements Function0<Handler> {
        public static final d e = new d();

        d() {
            super(0);
        }

        public final /* synthetic */ Object invoke() {
            return new Handler();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, short r6, int r7) {
        /*
            int r7 = r7 * 3
            int r0 = r7 + 1
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r5 = 70 - r5
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.h.c.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r5
            r5 = r7
            r3 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L23:
            int r3 = r3 + 1
            r4 = r1[r6]
        L27:
            int r5 = r5 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.h.c.$$c(int, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        j = 1;
        c = 0;
        d = 1;
        b();
        Companion = new C0099c((byte) 0);
        unlockTransactionTimeoutHandler$delegate = LazyKt.lazy(d.e);
        e = (j + 113) % 128;
    }

    public c() throws Throwable {
        try {
            Object[] objArr = {c.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.logger = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 705, 42 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((Process.myTid() >> 22) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.timeoutHandler = new Handler();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static final /* synthetic */ Lazy access$getUnlockTransactionTimeoutHandler$delegate$cp() {
        int i = d;
        Lazy<Handler> lazy = unlockTransactionTimeoutHandler$delegate;
        int i2 = i + 25;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return lazy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeSession() {
        d = (c + 85) % 128;
        if (getConnectionSupervisor().b(this, getTransactionBackOff())) {
            m mVar = null;
            this.timeoutHandler.removeCallbacksAndMessages(null);
            m mVar2 = this.session;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                d = (c + 31) % 128;
            } else {
                mVar = mVar2;
            }
            mVar.close();
            if (numberOfNfcTransactionsOccurred == getNumberOfNfcTransactionsNeeded()) {
                numberOfNfcTransactionsOccurred = 0;
            } else {
                C0099c.e().postDelayed(new Runnable() { // from class: com.assaabloy.mobilekeys.api.internal.h.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.unlockTransactionTimeout();
                    }
                }, NFC_TRANSACTION_INTERVAL);
            }
        }
    }

    private static void f(byte b2, int i, String str, Object[] objArr) throws Throwable {
        int i2;
        int length;
        char[] cArr;
        char[] charArray = str != null ? str.toCharArray() : str;
        f fVar = new f();
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        int i3 = -725354824;
        int i4 = 11;
        char c2 = 2;
        int i5 = 0;
        if (cArr2 != null) {
            int i10 = $11 + 11;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                length = cArr2.length;
                cArr = new char[length];
            } else {
                length = cArr2.length;
                cArr = new char[length];
            }
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.normalizeMetaState(0) + 2118, Color.green(0) + 20, (char) (15338 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), 1923600289, false, $$c(b3, b4, b4), new Class[]{cls});
                    }
                    cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    i3 = i3;
                    c2 = c2;
                    i4 = i4;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        }
        int i12 = i3;
        int i13 = i4;
        char c3 = c2;
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
        char c4 = '\b';
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getWindowTouchSlop() >> 8) + 20, (char) (ImageFormat.getBitsPerPixel(0) + 15339), 1923600289, false, $$c(b5, b10, b10), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i];
        if (i % 2 != 0) {
            int i14 = $11;
            $10 = (i14 + 51) % 128;
            i2 = i - 1;
            cArr3[i2] = (char) (charArray[i2] - b2);
            $10 = (i14 + 33) % 128;
        } else {
            i2 = i;
        }
        int i15 = 1;
        if (i2 > 1) {
            int i16 = $10 + 65;
            $11 = i16 % 128;
            if (i16 % 2 == 0) {
                fVar.a = 1;
            } else {
                fVar.a = 0;
            }
            while (true) {
                int i17 = fVar.a;
                if (i17 >= i2) {
                    break;
                }
                char c5 = charArray[i17];
                fVar.c = c5;
                char c10 = charArray[i17 + 1];
                fVar.d = c10;
                if (c5 == c10) {
                    cArr3[i17] = (char) (c5 - b2);
                    cArr3[i17 + 1] = (char) (c10 - b2);
                    $11 = ($10 + 71) % 128;
                    i15 = i15;
                    c4 = c4;
                    i5 = i5;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[i13] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[c4] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[c3] = Integer.valueOf(cCharValue);
                    objArr4[i15] = fVar;
                    objArr4[i5] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int deadChar = 2386 - KeyEvent.getDeadChar(i5, i5);
                        int iRgb = Color.rgb(i5, i5, i5) + 16777233;
                        char c11 = (char) (4679 - (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, iRgb, c11, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i18 = fVar.j;
                    if (iIntValue == i18) {
                        Object[] objArr5 = new Object[i13];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[c4] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c3] = Integer.valueOf(cCharValue);
                        objArr5[i15] = fVar;
                        objArr5[i5] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1199;
                            int scrollDefaultDelay = 18 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            char offsetBefore = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i5);
                            byte b11 = (byte) i15;
                            byte b12 = (byte) (b11 - 1);
                            String str$$c = $$c(b11, b12, b12);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, scrollDefaultDelay, offsetBefore, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i19 = (fVar.e * cCharValue) + fVar.j;
                        int i20 = fVar.a;
                        cArr3[i20] = cArr2[iIntValue2];
                        cArr3[i20 + 1] = cArr2[i19];
                    } else {
                        i15 = i15;
                        i5 = i5;
                        int i21 = fVar.b;
                        int i22 = fVar.e;
                        if (i21 == i22) {
                            $10 = ($11 + 61) % 128;
                            int i23 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i23;
                            int i24 = ((i18 + cCharValue) - 1) % cCharValue;
                            fVar.j = i24;
                            int i25 = (i21 * cCharValue) + i23;
                            int i26 = fVar.a;
                            cArr3[i26] = cArr2[i25];
                            cArr3[i26 + 1] = cArr2[(i22 * cCharValue) + i24];
                        } else {
                            int i27 = (i22 * cCharValue) + fVar.h;
                            int i28 = fVar.a;
                            cArr3[i28] = cArr2[(i21 * cCharValue) + i18];
                            cArr3[i28 + 1] = cArr2[i27];
                        }
                    }
                }
                fVar.a += 2;
                c4 = c4;
                i15 = i15;
                i5 = i5;
                i13 = 11;
            }
        }
        int i29 = i5;
        int i30 = i29;
        while (i30 < i) {
            int i31 = $10 + 19;
            $11 = i31 % 128;
            if (i31 % 2 == 0) {
                cArr3[i30] = (char) (cArr3[i30] ^ 24572);
                i30 += 79;
            } else {
                cArr3[i30] = (char) (cArr3[i30] ^ 13722);
                i30++;
            }
        }
        objArr[i29] = new String(cArr3);
    }

    private final boolean getAttemptNfc() {
        c = (d + 57) % 128;
        boolean zAttemptNfc = getNfcParameters().attemptNfcPredicate().attemptNfc();
        d = (c + 57) % 128;
        return zAttemptNfc;
    }

    private final boolean getAttemptNfcWithScreenOff() {
        d = (c + 55) % 128;
        boolean zAttemptNfcWithScreenOff = getNfcParameters().attemptNfcWithScreenOff();
        int i = c + 79;
        d = i % 128;
        if (i % 2 != 0) {
            return zAttemptNfcWithScreenOff;
        }
        throw null;
    }

    private final i getConnectionSupervisor() throws Throwable {
        int i = d + 101;
        c = i % 128;
        int i2 = i % 2;
        MobileKeys mobileKeys = getMobileKeys();
        Intrinsics.checkNotNull(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            if (i2 == 0) {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(13798580);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(45 - (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 44, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), -1497975379, false, "b", new Class[0]);
                }
                return (i) ((Method) objE).invoke(mobileKeys, null);
            }
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(13798580);
            if (objE2 == null) {
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(45 - (ViewConfiguration.getScrollBarSize() >> 8), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 44, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), -1497975379, false, "b", new Class[0]);
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private final com.assaabloy.mobilekeys.api.internal.util.i getEventReporter() {
        MobileKeys mobileKeys = getMobileKeys();
        Intrinsics.checkNotNull(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        h hVarC = ((j) mobileKeys).c();
        Intrinsics.checkNotNullExpressionValue(hVarC, ResidentOffersDataFactory.EMPTY_STRING);
        MobileKeys mobileKeys2 = getMobileKeys();
        Intrinsics.checkNotNull(mobileKeys2, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.util.i iVar = new com.assaabloy.mobilekeys.api.internal.util.i(hVarC, ((g) mobileKeys2).e());
        d = (c + 35) % 128;
        return iVar;
    }

    private final int getNumberOfNfcTransactionsNeeded() {
        d = (c + 57) % 128;
        int iNumberOfNfcTransactionsNeeded = getNfcParameters().numberOfNfcTransactionsNeeded();
        int i = c + 45;
        d = i % 128;
        if (i % 2 != 0) {
            return iNumberOfNfcTransactionsNeeded;
        }
        throw null;
    }

    private final long getTimeout() {
        int iIntValue;
        int i = d + 43;
        c = i % 128;
        int i2 = i % 2;
        NfcParameters nfcParameters = getNfcParameters();
        if (i2 != 0) {
            nfcParameters.timeout();
            throw null;
        }
        Integer numValueOf = Integer.valueOf(nfcParameters.timeout());
        if (numValueOf.intValue() > 0) {
            c = (d + 113) % 128;
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i3 = c + 97;
            d = i3 % 128;
            if (i3 % 2 == 0) {
                numValueOf.intValue();
                throw null;
            }
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = Preference.DEFAULT_ORDER;
        }
        return iIntValue;
    }

    private final long getTransactionBackOff() {
        int i = c + 3;
        d = i % 128;
        if (i % 2 == 0) {
            getNumberOfNfcTransactionsNeeded();
            throw null;
        }
        if (numberOfNfcTransactionsOccurred >= getNumberOfNfcTransactionsNeeded()) {
            return getTransactionBackOffConfigured();
        }
        int i2 = d + 45;
        c = i2 % 128;
        if (i2 % 2 == 0) {
            return 0L;
        }
        throw null;
    }

    private final long getTransactionBackOffConfigured() {
        int i = d + 95;
        c = i % 128;
        int i2 = i % 2;
        NfcParameters nfcParameters = getNfcParameters();
        if (i2 == 0) {
            return nfcParameters.transactionBackOff();
        }
        nfcParameters.transactionBackOff();
        throw null;
    }

    private final boolean hasKeys() {
        boolean z = false;
        try {
            if (getMobileKeys().getEndpointInfo().isPersonalized()) {
                List<MobileKey> listListMobileKeys = getMobileKeys().listMobileKeys();
                Intrinsics.checkNotNullExpressionValue(listListMobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
                if (!listListMobileKeys.isEmpty()) {
                    int i = (d + 21) % 128;
                    c = i;
                    d = (i + 21) % 128;
                    z = true;
                }
            }
            c = (d + 95) % 128;
        } catch (Exception unused) {
        }
        return z;
    }

    static void init$0() {
        $$a = new byte[]{70, -21, -62, -77};
        $$b = 106;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unlockTransactionTimeout() {
        getEventReporter().a.c(new ah(ae.a, 0, 0L, ResidentOffersDataFactory.EMPTY_STRING, 0L, 0L, 0L, ResidentOffersDataFactory.EMPTY_STRING));
        getEventBroadcaster().d(b.a(this.reason));
        numberOfNfcTransactionsOccurred = 0;
        if (getTransactionBackOffConfigured() > NFC_TRANSACTION_INTERVAL) {
            int i = c + 119;
            d = i % 128;
            if (i % 2 == 0) {
                getConnectionSupervisor().c(this);
                throw null;
            }
            if (getConnectionSupervisor().c(this)) {
                d = (c + 117) % 128;
                getConnectionSupervisor().b(this, getTransactionBackOffConfigured() - NFC_TRANSACTION_INTERVAL);
            }
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        d = (c + 65) % 128;
        super.attachBaseContext(context);
        d = (c + 125) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    @NotNull
    public com.assaabloy.mobilekeys.api.internal.a.e getEventBroadcaster() {
        int i = d + 103;
        c = i % 128;
        int i2 = i % 2;
        com.assaabloy.mobilekeys.api.internal.a.e eVarE = com.assaabloy.mobilekeys.api.internal.a.e.e(this);
        Intrinsics.checkNotNullExpressionValue(eVarE, ResidentOffersDataFactory.EMPTY_STRING);
        if (i2 == 0) {
            return eVarE;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    @NotNull
    public Log4KeysLogger getLogger() {
        int i = d + 21;
        c = i % 128;
        if (i % 2 == 0) {
            return this.logger;
        }
        throw null;
    }

    @NotNull
    protected MobileKeys getMobileKeys() {
        int i = c + 59;
        d = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(MobileKeysApi.getInstance().getMobileKeys(), ResidentOffersDataFactory.EMPTY_STRING);
            throw null;
        }
        MobileKeys mobileKeys = MobileKeysApi.getInstance().getMobileKeys();
        Intrinsics.checkNotNullExpressionValue(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        return mobileKeys;
    }

    @NotNull
    protected NfcParameters getNfcParameters() {
        c = (d + 99) % 128;
        NfcParameters nfcParameters = MobileKeysApi.getInstance().getReaderConnectionController().getNfcParameters();
        Intrinsics.checkNotNullExpressionValue(nfcParameters, ResidentOffersDataFactory.EMPTY_STRING);
        int i = c + 9;
        d = i % 128;
        if (i % 2 != 0) {
            return nfcParameters;
        }
        throw null;
    }

    @NotNull
    public String identifier() throws Throwable {
        Object obj;
        int i = d + 63;
        c = i % 128;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            f((byte) ('2' >>> AndroidCharacter.getMirror('p')), 5 / (ViewConfiguration.getWindowTouchSlop() - 4), "\u0001\u0003㘢", objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            f((byte) ('s' - AndroidCharacter.getMirror('0')), (ViewConfiguration.getWindowTouchSlop() >> 8) + 3, "\u0001\u0003㘢", objArr2);
            obj = objArr2[0];
        }
        return ((String) obj).intern();
    }

    @Override // android.app.Service
    public void onCreate() {
        int i = c + 111;
        d = i % 128;
        int i2 = i % 2;
        super.onCreate();
        if (i2 == 0) {
            throw null;
        }
        int i3 = d + 87;
        c = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.nfc.cardemulation.HostApduService
    public void onDeactivated(int i) {
        int i2 = d + 77;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            this.reason = i;
            closeSession();
            throw null;
        }
        this.reason = i;
        closeSession();
        int i3 = c + 107;
        d = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    @Nullable
    public Object onSessionClosedEvent() {
        int i = c + 49;
        d = i % 128;
        if (i % 2 == 0) {
            int i2 = 75 / 0;
            if (numberOfNfcTransactionsOccurred != getNumberOfNfcTransactionsNeeded()) {
                return null;
            }
        } else if (numberOfNfcTransactionsOccurred != getNumberOfNfcTransactionsNeeded()) {
            return null;
        }
        HceConnectionEvent hceConnectionEventA = b.a(this.reason);
        d = (c + 13) % 128;
        return hceConnectionEventA;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    @Nullable
    public Object onSessionInfoEvent(@NotNull StatusWord statusWord) {
        int i = c + 19;
        d = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(statusWord, ResidentOffersDataFactory.EMPTY_STRING);
            ReaderConnectionInfoType readerConnectionInfoTypeFromStatusWord = ReaderConnectionInfoType.fromStatusWord(statusWord);
            Intrinsics.checkNotNullExpressionValue(readerConnectionInfoTypeFromStatusWord, ResidentOffersDataFactory.EMPTY_STRING);
            return b.b(readerConnectionInfoTypeFromStatusWord);
        }
        Intrinsics.checkNotNullParameter(statusWord, ResidentOffersDataFactory.EMPTY_STRING);
        ReaderConnectionInfoType readerConnectionInfoTypeFromStatusWord2 = ReaderConnectionInfoType.fromStatusWord(statusWord);
        Intrinsics.checkNotNullExpressionValue(readerConnectionInfoTypeFromStatusWord2, ResidentOffersDataFactory.EMPTY_STRING);
        b.b(readerConnectionInfoTypeFromStatusWord2);
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    @Nullable
    public Object onSessionOpenedEvent() {
        int i = c;
        d = (i + 49) % 128;
        if (numberOfNfcTransactionsOccurred != 1) {
            return null;
        }
        int i2 = i + 23;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            return b.d();
        }
        b.d();
        throw null;
    }

    @Override // android.nfc.cardemulation.HostApduService
    @Nullable
    public byte[] processCommandApdu(@NotNull byte[] bArr, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        m mVar = null;
        if (!shouldAttemptNfc()) {
            int i = c + 83;
            d = i % 128;
            if (i % 2 != 0) {
                return null;
            }
            throw null;
        }
        if (!getConnectionSupervisor().b(this)) {
            int i2 = d + 121;
            c = i2 % 128;
            if (i2 % 2 != 0) {
                getConnectionSupervisor().c(this);
                throw null;
            }
            if (!getConnectionSupervisor().c(this)) {
                byte[] bytes = StatusWord.FILE_NOT_FOUND.toBytes();
                int i3 = d + 105;
                c = i3 % 128;
                if (i3 % 2 == 0) {
                    return bytes;
                }
                throw null;
            }
            numberOfNfcTransactionsOccurred++;
            C0099c.e().removeCallbacksAndMessages(null);
            this.session = runSeos();
        }
        this.timeoutHandler.removeCallbacksAndMessages(null);
        m mVar2 = this.session;
        if (mVar2 == null) {
            int i4 = c + 3;
            d = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                int i5 = 53 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            }
        } else {
            mVar = mVar2;
        }
        byte[] bArrProcess = mVar.process(bArr);
        this.timeoutHandler.postDelayed(new Runnable() { // from class: com.assaabloy.mobilekeys.api.internal.h.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.closeSession();
            }
        }, getTimeout());
        return bArrProcess;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    public void reportOnClosed(@NotNull com.assaabloy.mobilekeys.api.internal.util.i iVar) {
        int i = c + 21;
        d = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(iVar, ResidentOffersDataFactory.EMPTY_STRING);
            getNumberOfNfcTransactionsNeeded();
            throw null;
        }
        Intrinsics.checkNotNullParameter(iVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (numberOfNfcTransactionsOccurred == getNumberOfNfcTransactionsNeeded()) {
            iVar.a.c(new ah(ae.a, 0, 0L, ResidentOffersDataFactory.EMPTY_STRING, 0L, 0L, 0L, ResidentOffersDataFactory.EMPTY_STRING));
        }
        int i2 = c + 99;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @NotNull
    protected m runSeos() {
        d = (c + 39) % 128;
        m mVarC = q.c(getMobileKeys(), this, com.assaabloy.mobilekeys.api.internal.b.b);
        int i = c + 37;
        d = i % 128;
        if (i % 2 != 0) {
            return mVarC;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (getAttemptNfcWithScreenOff() != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean shouldAttemptNfc() {
        /*
            r3 = this;
            boolean r0 = r3.hasKeys()
            r1 = 0
            if (r0 == 0) goto L41
            boolean r0 = r3.getAttemptNfc()
            if (r0 == 0) goto L41
            int r0 = com.assaabloy.mobilekeys.api.internal.h.c.c
            int r0 = r0 + 41
            int r2 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.h.c.d = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L27
            android.content.Context r0 = r3.getApplicationContext()
            boolean r0 = com.assaabloy.mobilekeys.common.c.e.g.b(r0)
            r2 = 73
            int r2 = r2 / r1
            if (r0 != 0) goto L37
            goto L31
        L27:
            android.content.Context r0 = r3.getApplicationContext()
            boolean r0 = com.assaabloy.mobilekeys.common.c.e.g.b(r0)
            if (r0 != 0) goto L37
        L31:
            boolean r3 = r3.getAttemptNfcWithScreenOff()
            if (r3 == 0) goto L41
        L37:
            int r3 = com.assaabloy.mobilekeys.api.internal.h.c.d
            int r3 = r3 + 7
            int r3 = r3 % 128
            com.assaabloy.mobilekeys.api.internal.h.c.c = r3
            r3 = 1
            return r3
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.h.c.shouldAttemptNfc():boolean");
    }

    static void b() {
        a = new char[]{49160, 62928, 62934, 62939};
        b = (char) 49163;
    }
}
