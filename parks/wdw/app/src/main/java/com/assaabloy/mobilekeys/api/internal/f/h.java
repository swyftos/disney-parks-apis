package com.assaabloy.mobilekeys.api.internal.f;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class h extends e {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static long d;

    @NotNull
    private final Log4KeysLogger e;

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$f(byte r7, short r8, short r9) {
        /*
            int r7 = r7 * 57
            int r7 = 122 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.f.h.$$d
            int r8 = r8 + 4
            int r9 = r9 * 2
            int r9 = 1 - r9
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L16
            r7 = r9
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2c
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            int r8 = r8 + 1
            r3 = r0[r8]
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r6
        L2c:
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.f.h.$$f(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        a = 1;
        e();
        ViewConfiguration.getJumpTapTimeout();
        TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
        new c((byte) 0);
        a = (c + 39) % 128;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Environment environment) throws Throwable {
        super(CollectionsKt.listOf(environment), 0, 0, 0, 30);
        Intrinsics.checkNotNullParameter(environment, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {h.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            Log4KeysLogger log4KeysLogger = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(752 - AndroidCharacter.getMirror('0'), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 43, (char) (View.MeasureSpec.getSize(0) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.e = log4KeysLogger;
            Object[] objArr2 = new Object[1];
            n("ཌྷᄁ㎮呤盂靑매\udb96ﰌỶ㼺䇑房蓽ꚜ윔\ue9bbਞ⳼䵆濋燒鈦뒵픛\uf7c7\u187f㨘峏紪龰ꁒ슃\ue365Ԝ➝䡷檹譐궸칪퀅\uf2c1ጘ㗬噧碵饥묝\udda8︠Æⅈ䏼斐蘍ꢵ줲", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 7789, objArr2);
            log4KeysLogger.debug(((String) objArr2[0]).intern(), environment.displayName(), environment.url(), environment.publicKey());
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void e() {
        d = 8119712409049725142L;
    }

    static void init$0() {
        $$d = new byte[]{22, 69, 123, -67};
        $$e = 145;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0157  */
    /* JADX WARN: Code duplicated, block: B:39:0x0158  */
    private static void n(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i2;
        if (str != null) {
            int i3 = $10 + 29;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        int i4 = 0;
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= cArr.length) {
                break;
            }
            $10 = ($11 + 9) % 128;
            char c2 = cArr[i5];
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = jVar;
                objArr2[1] = jVar;
                objArr2[i4] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    i2 = -1500649909;
                    byte b = (byte) i4;
                    byte b2 = (byte) (b - 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i4, i4), KeyEvent.getDeadChar(i4, i4) + 19, (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 699471353, false, $$f(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i5] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (d ^ (-7096014240360990763L));
                Object[] objArr3 = new Object[2];
                objArr3[1] = jVar;
                objArr3[i4] = jVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 976;
                    int i10 = i4;
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10) + 20;
                    char c3 = (char) (8785 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                    byte b3 = (byte) ($$e & 7);
                    byte b4 = (byte) (-b3);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, iIndexOf, c3, 15327058, false, $$f(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i4 = 0;
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i11 = jVar.d;
            if (i11 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            cArr2[i11] = (char) jArr[i11];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                int maxKeyCode2 = 976 - (KeyEvent.getMaxKeyCode() >> 16);
                int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 19;
                char c4 = (char) (8784 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                byte b5 = (byte) ($$e & 7);
                byte b10 = (byte) (-b5);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode2, iResolveOpacity, c4, 15327058, false, $$f(b5, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    public h() throws Throwable {
        super(com.assaabloy.mobilekeys.api.internal.r.a.c, 0, 0, 0, 30);
        try {
            Object[] objArr = {h.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.e = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 41 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (4770 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public h(byte b) throws Throwable {
        super(com.assaabloy.mobilekeys.api.internal.r.a.c, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
        try {
            Object[] objArr = {h.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.e = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 704, Drawable.resolveOpacity(0, 0) + 42, (char) ((Process.myPid() >> 22) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }
}
