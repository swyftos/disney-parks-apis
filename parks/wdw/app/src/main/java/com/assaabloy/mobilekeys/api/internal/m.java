package com.assaabloy.mobilekeys.api.internal;

import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.n.d;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class m implements ReaderSession {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] e;
    private static boolean f;
    private static int g;
    private static boolean h;
    private static int i;
    private static int j;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.b a;

    @NotNull
    private final Lazy b;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.util.i c;

    @NotNull
    private final s d;

    static final class b extends Lambda implements Function0<com.assaabloy.mobilekeys.api.internal.n.e> {
        private /* synthetic */ m b;
        private /* synthetic */ MobileKeys e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(MobileKeys mobileKeys, m mVar) {
            super(0);
            this.e = mobileKeys;
            this.b = mVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NotNull
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.assaabloy.mobilekeys.api.internal.n.e invoke() throws Throwable {
            com.assaabloy.mobilekeys.api.internal.n.e eVar = new com.assaabloy.mobilekeys.api.internal.n.e(this.e, m.c(this.b));
            eVar.g();
            return eVar;
        }
    }

    static final class c extends Lambda implements Function1<StatusWord, Unit> {
        c() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(@NotNull StatusWord statusWord) {
            Intrinsics.checkNotNullParameter(statusWord, ResidentOffersDataFactory.EMPTY_STRING);
            Object objOnSessionInfoEvent = m.d(m.this).onSessionInfoEvent(statusWord);
            if (objOnSessionInfoEvent == null) {
                return null;
            }
            m.d(m.this).getEventBroadcaster().d(objOnSessionInfoEvent);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, byte r7, int r8) {
        /*
            int r7 = r7 + 4
            int r8 = r8 * 4
            int r0 = 1 - r8
            int r6 = r6 * 4
            int r6 = 103 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.m.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L18
            r6 = r8
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2e
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r7 = r7 + 1
            int r4 = r3 + 1
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L28:
            r3 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r3
            r3 = r5
        L2e:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.m.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        i = 1;
        e = new char[]{10365, 10312, 10315, 10266, 10334, 10317, 10305, 10308, 10307, 10351, 10333, 10319, 10335, 10310};
        j = 359802938;
        f = true;
        h = true;
    }

    public m(@NotNull MobileKeys mobileKeys, @NotNull s sVar, @NotNull com.assaabloy.mobilekeys.api.internal.b bVar) {
        Intrinsics.checkNotNullParameter(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(sVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = sVar;
        this.a = bVar;
        this.b = LazyKt.lazy(new b(mobileKeys, this));
        com.assaabloy.mobilekeys.api.internal.statistics.h hVarC = ((j) mobileKeys).c();
        Intrinsics.checkNotNullExpressionValue(hVarC, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.util.i iVar = new com.assaabloy.mobilekeys.api.internal.util.i(hVarC, ((g) mobileKeys).e());
        this.c = iVar;
        Object objOnSessionOpenedEvent = sVar.onSessionOpenedEvent();
        if (objOnSessionOpenedEvent != null) {
            iVar.e();
            sVar.getEventBroadcaster().d(objOnSessionOpenedEvent);
        }
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.b c(m mVar) {
        int i2 = (g + 45) % 128;
        i = i2;
        com.assaabloy.mobilekeys.api.internal.b bVar = mVar.a;
        g = (i2 + 81) % 128;
        return bVar;
    }

    public static final /* synthetic */ s d(m mVar) {
        int i2 = (i + 111) % 128;
        g = i2;
        s sVar = mVar.d;
        i = (i2 + 107) % 128;
        return sVar;
    }

    static void init$0() {
        $$a = new byte[]{83, -75, 117, 11};
        $$b = 124;
    }

    private static void k(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] cArr;
        String str3 = str2;
        int i3 = $10;
        int i4 = i3 + 29;
        $11 = i4 % 128;
        int i5 = 2;
        Object bytes = str3;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (str3 != null) {
            int i10 = i3 + 21;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
                str3.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr2 = e;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i11 = 0; i11 < length; i11++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        objE = e.a(281 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 46 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(j)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = (byte) (b2 - 1);
            objE2 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1679, (ViewConfiguration.getWindowTouchSlop() >> 8) + 20, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 8383), 716742762, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (h) {
            int i12 = $10 + 35;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                int length2 = bArr.length;
                iVar.d = length2;
                cArr = new char[length2];
                iVar.a = 1;
            } else {
                int length3 = bArr.length;
                iVar.d = length3;
                cArr = new char[length3];
                iVar.a = 0;
            }
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr);
                    return;
                }
                int i15 = $11 + 83;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    cArr[i13] = (char) (cArr2[bArr[i14 + i13] + i2] / iIntValue);
                    Object[] objArr4 = new Object[i5];
                    objArr4[1] = iVar;
                    objArr4[0] = iVar;
                    Object objE3 = e.e(451187971);
                    if (objE3 == null) {
                        objE3 = e.a(236 - Drawable.resolveOpacity(0, 0), 45 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (41137 - View.MeasureSpec.getSize(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr[i13] = (char) (cArr2[bArr[(i14 - 1) - i13] + i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a(237 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 45 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                i5 = 2;
            }
        } else {
            if (f) {
                int length4 = charArray.length;
                iVar.d = length4;
                char[] cArr4 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i16 = iVar.a;
                    int i17 = iVar.d;
                    if (i16 >= i17) {
                        break;
                    }
                    cArr4[i16] = (char) (cArr2[charArray[(i17 - 1) - i16] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = e.e(451187971);
                    if (objE5 == null) {
                        objE5 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 237, 46 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (41138 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
                String str4 = new String(cArr4);
                int i18 = $11 + 41;
                $10 = i18 % 128;
                if (i18 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int length5 = iArr.length;
            iVar.d = length5;
            char[] cArr5 = new char[length5];
            iVar.a = 0;
            while (true) {
                int i19 = iVar.a;
                int i20 = iVar.d;
                if (i19 >= i20) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i21 = $11 + 75;
                $10 = i21 % 128;
                if (i21 % 2 != 0) {
                    cArr5[i19] = (char) (cArr2[iArr[(i20 >> 1) >>> i19] >> i2] / iIntValue);
                } else {
                    cArr5[i19] = (char) (cArr2[iArr[(i20 - 1) - i19] - i2] - iIntValue);
                }
                iVar.a = i19 + 1;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.session.SessionBase, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        g = (i + 81) % 128;
        Log4KeysLogger logger = this.d.getLogger();
        Object[] objArr = new Object[1];
        k(null, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 126, null, "\u0085\u008b\u008c\u0083\u008e\u008d\u0084\u0088\u0083\u0087\u008c\u008c\u008b\u008c\u0084\u008c\u0083\u008b\u008a", objArr);
        logger.debug(((String) objArr[0]).intern());
        c().close();
        Object objOnSessionClosedEvent = this.d.onSessionClosedEvent();
        if (objOnSessionClosedEvent != null) {
            int i2 = i + 3;
            g = i2 % 128;
            if (i2 % 2 == 0) {
                this.d.reportOnClosed(this.c);
                this.d.getEventBroadcaster().d(objOnSessionClosedEvent);
            } else {
                this.d.reportOnClosed(this.c);
                this.d.getEventBroadcaster().d(objOnSessionClosedEvent);
                throw null;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.session.SessionBase
    public final boolean isSessionOpen() {
        i = (g + 87) % 128;
        boolean zA = c().a();
        i = (g + 57) % 128;
        return zA;
    }

    @Override // com.assaabloy.mobilekeys.api.session.ReaderSession
    @NotNull
    public final byte[] process(@NotNull byte[] bArr) {
        StatusWord statusWord;
        StatusWord statusWord2;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        c cVar = new c();
        try {
            com.assaabloy.mobilekeys.api.internal.n.e.c cVar2 = (com.assaabloy.mobilekeys.api.internal.n.e.c) com.assaabloy.mobilekeys.api.internal.n.e.c(-1805574436, 1805574437, new Random().nextInt(), new Object[]{c(), bArr}, (int) Thread.currentThread().getId(), (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartUptimeMillis());
            StatusWord statusWord3 = cVar2.a;
            if (Intrinsics.areEqual(statusWord3, StatusWord.NO_ERROR)) {
                statusWord3 = null;
            } else {
                int i2 = (i + 33) % 128;
                g = i2;
                int i3 = i2 + 59;
                i = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }
            if (statusWord3 != null) {
            }
            return cVar2.d;
        } catch (Exception e2) {
            d dVar = e2 instanceof d ? (d) e2 : null;
            if (dVar != null) {
                i = (g + 53) % 128;
                statusWord = dVar.a;
            } else {
                statusWord = null;
            }
            if (statusWord == null) {
                statusWord2 = StatusWord.FILE_NOT_FOUND;
                g = (i + 49) % 128;
            } else {
                statusWord2 = statusWord;
            }
            byte[] bytes = statusWord2.toBytes();
            Log4KeysLogger logger = this.d.getLogger();
            Object[] objArr = new Object[1];
            k(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), null, "\u0088\u0083\u0087\u008c\u008c\u008b\u008c\u0084\u008c\u0083\u008b\u008a\u0084\u0089\u0088\u0087\u0082\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081", objArr);
            logger.error(((String) objArr[0]).intern(), (Throwable) e2);
            if (statusWord == null) {
                statusWord = StatusWord.UNKNOWN;
            }
            Intrinsics.checkNotNullExpressionValue(statusWord, ResidentOffersDataFactory.EMPTY_STRING);
            cVar.invoke(statusWord);
            Intrinsics.checkNotNullExpressionValue(bytes, ResidentOffersDataFactory.EMPTY_STRING);
            return bytes;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.session.ReaderSession
    public final void setCommunicationChannel(@Nullable ue.a aVar) {
        int i2 = i + 87;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 97 / 0;
            if (aVar == null) {
                return;
            }
        } else if (aVar == null) {
            return;
        }
        c().d(aVar);
        int i4 = g + 3;
        i = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    private final com.assaabloy.mobilekeys.api.internal.n.e c() {
        int i2 = i + 59;
        g = i2 % 128;
        int i3 = i2 % 2;
        com.assaabloy.mobilekeys.api.internal.n.e eVar = (com.assaabloy.mobilekeys.api.internal.n.e) this.b.getValue();
        if (i3 != 0) {
            throw null;
        }
        i = (g + 125) % 128;
        return eVar;
    }

    @Override // com.assaabloy.mobilekeys.api.session.ReaderSession
    @NotNull
    public final ApduResult process(@NotNull ApduCommand apduCommand) {
        Intrinsics.checkNotNullParameter(apduCommand, ResidentOffersDataFactory.EMPTY_STRING);
        byte[] bytes = apduCommand.toBytes();
        Intrinsics.checkNotNullExpressionValue(bytes, ResidentOffersDataFactory.EMPTY_STRING);
        ApduResult apduResult = new ApduResult(process(bytes));
        i = (g + 55) % 128;
        return apduResult;
    }
}
