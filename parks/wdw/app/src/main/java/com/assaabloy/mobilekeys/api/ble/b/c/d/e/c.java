package com.assaabloy.mobilekeys.api.ble.b.c.d.e;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.ParcelUuid;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.ScanMode;
import com.assaabloy.mobilekeys.api.ble.b.c.d.e;
import com.assaabloy.mobilekeys.api.ble.b.c.d.g;
import com.assaabloy.mobilekeys.api.ble.b.c.d.i;
import com.assaabloy.mobilekeys.api.ble.util.ScanParametersKtKt;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.o;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class c extends e {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;

    @NotNull
    public static final d a;

    @NotNull
    private static final TreeMap<Integer, Integer> f;

    @NotNull
    private static final Comparator<ScanResult> h;

    @NotNull
    private static final Log4KeysLogger i;
    private static char[] k;
    private static int l;
    private static long m;
    private static long n;
    private static char o;
    private static int p;
    private static int r;
    private static int s;
    private static int t;

    @Nullable
    private ScanCallback d;
    private boolean g;
    private int j;

    final class b extends ScanCallback {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char b;
        private static long c;
        private static int e;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, short r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.c.b.$$a
                int r7 = r7 * 4
                int r1 = r7 + 1
                int r6 = r6 + 112
                int r8 = r8 * 3
                int r8 = 3 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L16
                r6 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2c
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                int r8 = r8 + 1
                r3 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r3
                r3 = r5
            L2c:
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.e.c.b.$$c(int, short, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            j = 1;
            c = -8583051403876188612L;
            e = 739601799;
            b = (char) 28039;
        }

        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(ScanResult scanResult, c cVar) throws Throwable {
            j = (a + 11) % 128;
            Intrinsics.checkNotNullParameter(scanResult, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            try {
                BluetoothDevice device = scanResult.getDevice();
                d dVar = c.a;
                int iD = d.d(scanResult.getRssi());
                String address = device.getAddress();
                int rssi = scanResult.getRssi() + iD;
                ScanRecord scanRecord = scanResult.getScanRecord();
                Intrinsics.checkNotNull(scanRecord);
                i iVarE = i.e(address, rssi, scanRecord.getBytes(), scanResult.getTimestampNanos() / 1000000);
                c.a(cVar, iVarE);
                iVarE.c();
                j = (a + 101) % 128;
            } catch (SecurityException e2) {
                Log4KeysLogger log4KeysLoggerY = c.y();
                Object[] objArr = new Object[1];
                f(View.resolveSize(0, 0), "펻㌟쎦ㅞ", "し짬\u1754퐎\uebd4ꉅ\udb04忬\udf5a⊢䰄䔌\uf297䷍鸸㉝椯괜\ue032\udf2c㦪胶湴釱뜜霬๕౨\u1ccb踓낳詜訒縈覩ۍ屩愚\uf568㇁ҟ駩", (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 58772), "鵰\u1ad2錺鏥", objArr);
                log4KeysLoggerY.warn(((String) objArr[0]).intern(), e2.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(ScanResult scanResult, c cVar) throws Throwable {
            j = (a + 97) % 128;
            Intrinsics.checkNotNullParameter(scanResult, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            try {
                String address = scanResult.getDevice().getAddress();
                int rssi = scanResult.getRssi();
                d dVar = c.a;
                int iD = rssi + d.d(scanResult.getRssi());
                ScanRecord scanRecord = scanResult.getScanRecord();
                Intrinsics.checkNotNull(scanRecord);
                i iVarE = i.e(address, iD, scanRecord.getBytes(), scanResult.getTimestampNanos() / 1000000);
                c.a(cVar, iVarE);
                iVarE.c();
                int i = a + 89;
                j = i % 128;
                if (i % 2 == 0) {
                    int i2 = 13 / 0;
                }
            } catch (SecurityException e2) {
                Log4KeysLogger log4KeysLoggerY = c.y();
                Object[] objArr = new Object[1];
                f((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), "펻㌟쎦ㅞ", "し짬\u1754퐎\uebd4ꉅ\udb04忬\udf5a⊢䰄䔌\uf297䷍鸸㉝椯괜\ue032\udf2c㦪胶湴釱뜜霬๕౨\u1ccb踓낳詜訒縈覩ۍ屩愚\uf568㇁ҟ駩", (char) (58819 - AndroidCharacter.getMirror('0')), "鵰\u1ad2錺鏥", objArr);
                log4KeysLoggerY.warn(((String) objArr[0]).intern(), e2.getMessage());
            }
        }

        private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str3 != null) {
                $11 = ($10 + 41) % 128;
                charArray = str3.toCharArray();
                $10 = ($11 + 71) % 128;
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
            int i2 = 0;
            System.arraycopy(cArr, 0, cArr2, 0, length);
            System.arraycopy(charArray3, 0, cArr3, 0, length2);
            cArr2[0] = (char) (cArr2[0] ^ c2);
            int i3 = 2;
            cArr3[2] = (char) (cArr3[2] + ((char) i));
            int length3 = charArray2.length;
            char[] cArr4 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - (TypedValue.complexToFraction(i2, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i2, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 15 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i2, i2) + 59309), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) 1;
                        byte b3 = (byte) (b2 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i2), (char) (ViewConfiguration.getTapTimeout() >> 16), 1884845281, false, $$c(b2, b3, b3), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i4 = cArr2[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                    objArr4[r14] = Integer.valueOf(i4);
                    objArr4[i2] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        int scrollBarFadeDuration = 2138 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 20;
                        char cResolveSize = (char) View.resolveSize(i2, i2);
                        byte b4 = (byte) i2;
                        byte b5 = b4;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, scrollDefaultDelay, cResolveSize, -668933860, false, $$c(b4, b5, b5), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i5 = cArr2[iIntValue2] * 32718;
                    int i10 = i3;
                    Object[] objArr5 = new Object[i10];
                    objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                    objArr5[i2] = Integer.valueOf(i5);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        int i11 = i2;
                        byte b10 = (byte) 0;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(i11, i11) + 2040, (ViewConfiguration.getLongPressTimeout() >> 16) + 20, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 1325999519, false, $$c((byte) 9, b10, b10), new Class[]{cls, cls});
                    }
                    cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr2[iIntValue2] = c3;
                    int i12 = hVar.d;
                    cArr4[i12] = (char) (((((long) (c3 ^ charArray2[i12])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                    hVar.d = i12 + 1;
                    $11 = ($10 + 45) % 128;
                    i3 = i10;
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

        static void init$0() {
            $$a = new byte[]{32, 60, 4, SeosApduFactory.INS_FS_OPS};
            $$b = 164;
        }

        @Override // android.bluetooth.le.ScanCallback
        public final void onBatchScanResults(@NotNull List<ScanResult> list) throws Throwable {
            j = (a + 29) % 128;
            Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
            Log4KeysLogger log4KeysLoggerY = c.y();
            Object[] objArr = new Object[1];
            f(ViewConfiguration.getFadingEdgeLength() >> 16, "펻㌟쎦ㅞ", "⨪硟織謊⭪⎆זּ\uec72曁峙罹쌶⯩炨Ⰻ䐵⨵흃ꍵ\ufa6e㐿朆ⅴ놘箋埯褢뺬䱢髹䤨馅屚迠", (char) View.resolveSize(0, 0), "\u0e6c䟅䳍ᢁ", objArr);
            log4KeysLoggerY.debug(((String) objArr[0]).intern(), Integer.valueOf(list.size()));
            Collections.sort(list, c.x());
            for (final ScanResult scanResult : list) {
                com.assaabloy.mobilekeys.api.internal.e.h hVarC = c.c(c.this);
                final c cVar = c.this;
                hVarC.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.c.d.e.b
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        c.b.e(scanResult, cVar);
                    }
                });
            }
            a = (j + 23) % 128;
        }

        @Override // android.bluetooth.le.ScanCallback
        public final void onScanFailed(int i) throws Throwable {
            j = (a + 55) % 128;
            Log4KeysLogger log4KeysLoggerY = c.y();
            Object[] objArr = new Object[1];
            f((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1359413988, "펻㌟쎦ㅞ", "匰⽢愮䠔彤瞮ృ\uf086툞⹉ⲻ쓽⺋젿텇ퟑ炠틼\uecca랄鮛찤佣痬僷᧿ꅜ⨋၉小䪡㭈Ｔ時ẚ䶍Ӑ뛧ᭋ隘\uef81痻飉\uea47Ⱋ幫絰ﵣ旁欯\ue5c5", (char) (ViewConfiguration.getFadingEdgeLength() >> 16), "\ue4f6܂핑꽾", objArr);
            log4KeysLoggerY.error(((String) objArr[0]).intern(), Integer.valueOf(i));
            c.this.a();
            j = (a + 121) % 128;
        }

        @Override // android.bluetooth.le.ScanCallback
        public final void onScanResult(int i, @NotNull final ScanResult scanResult) {
            a = (j + 39) % 128;
            Intrinsics.checkNotNullParameter(scanResult, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.mobilekeys.api.internal.e.h hVarC = c.c(c.this);
            final c cVar = c.this;
            hVarC.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.c.d.e.d
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    c.b.d(scanResult, cVar);
                }
            });
            int i2 = j + 101;
            a = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.c.d.e.c$c, reason: collision with other inner class name */
    public /* synthetic */ class C0090c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ScanMode.values().length];
            try {
                iArr[ScanMode.OPTIMIZE_PERFORMANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanMode.OPTIMIZE_POWER_CONSUMPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final class d {
        private d() {
        }

        public static int d(int i) {
            Object value = c.u().lowerEntry(Integer.valueOf(i)).getValue();
            Intrinsics.checkNotNullExpressionValue(value, ResidentOffersDataFactory.EMPTY_STRING);
            return ((Number) value).intValue();
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$f(short r6, int r7, byte r8) {
        /*
            int r6 = r6 * 2
            int r0 = 1 - r6
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r8 = 121 - r8
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.c.d.e.c.$$d
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L18
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r7
            goto L2f
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r7 = r7 + 1
            int r4 = r3 + 1
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L28:
            r3 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r1
            r1 = r5
        L2f:
            int r7 = -r7
            int r7 = r7 + r1
            r1 = r8
            r8 = r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.e.c.$$f(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        s = 0;
        p = 1;
        t = 0;
        r = 1;
        A();
        a = new d((byte) 0);
        try {
            Object[] objArr = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 43 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (4770 - View.combineMeasuredStates(0, 0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            i = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            treeMap.put(-43, 10);
            treeMap.put(-46, 9);
            treeMap.put(-49, 8);
            treeMap.put(-52, 7);
            treeMap.put(-55, 6);
            treeMap.put(-58, 5);
            treeMap.put(-61, 4);
            treeMap.put(-64, 3);
            treeMap.put(-67, 2);
            treeMap.put(-70, 1);
            treeMap.put(Integer.MIN_VALUE, 0);
            f = treeMap;
            h = new Comparator() { // from class: com.assaabloy.mobilekeys.api.ble.b.c.d.e.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return c.d((ScanResult) obj, (ScanResult) obj2);
                }
            };
            s = (p + 63) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.internal.e.h hVar, @NotNull g gVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.d dVar) {
        super(context, hVar, gVar, dVar);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(gVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
    }

    static void A() {
        k = new char[]{62631, 38199, 14246, 53350, 29376, 7348, 48434, 24477, 63610, 39646, 9445, 50499, 551, 25502, 49442, 9925, 33893, 59913, 19365, 43389, 3788, 27771, 53771, 13289, 37222, 63187, 21615, 47632, 7076, 31044, 57065, 15509, 41492, 923, 24919, 50910, 9355, 35362, 60336, 18775, 44785, 3229, 29290, 54220, 12654, 38632, 62594, 23088, 48066, 6500, 32519, 56541, 16958, 41938, 359, 26373, 50337, 10811, 62602, 38207, 14235, 53373, 29405, 7329, 48449, 24461, 63599, 39633, 9407, 50462, 26563, 'y', 41685, 19639, 60682, 36845, 10305, 51810, 21676, 62743, 38896, 12352, 53863, 31936, 7452, 49142, 22597, 64041, 33928, 9570, 51162, 24600, 550, 44177, 19822, 61386, 35247, 10807, 46229, 21879, 63373, 37283, 12809, 56540, 32109, 8158, 47546, 23067, 58533, 34127, 10192, 49584, 25108, 3234, 44299, 20283, 59808, 58158, 33427, 8228, 51140, 25968, 2908, 43658, 18469, 61378, 36198, 13107, 53947, 28755, 6096, 46436, 23324, 64229, 39026, 16360, 56723, 17163, 58024, 32844, 10212, 50643, 27454, 2743, 43085, 20450, 60884, 37634, 13021, 53370, 30702, 5550, 47909, 23257, 63610, 40464, 15745, 41782, 17114, 57460, 34310, 9654, 52011, 27343, 62609, 38205, 14228, 53366, 29386, 7350, 48402, 24542, 63602, 39646, 9453, 50456, 26598, 'r', 41694, 19635, 60767, 36776, 10308, 51750, 21685, 62721, 38882, 12378, 53794, 31886, 7450, 49082, 22596, 64047, 33928, 9576, 51075, 24661, 570, 44182, 19818, 38026, 62762, 22426, 45179, 4803, 31912, 56594, 16272, 39027, 64201, 17589, 42326, 2024, 24675, 49860, 11428, 36175, 61433, 18518, 43578, 13478};
        m = 871179199602726232L;
        n = -5063132714524906105L;
        l = 739601799;
        o = (char) 51610;
    }

    private final BluetoothLeScanner C() {
        Object[] objArr = {this};
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (BluetoothLeScanner) b(69289759, (int) Runtime.getRuntime().maxMemory(), objArr, (int) SystemClock.uptimeMillis(), -69289759, elapsedCpuTime, (int) Process.getStartUptimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:54:0x028f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0290  */
    private static void D(int i2, char c, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        char c2;
        int i4;
        int i5;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                break;
            }
            int i11 = $11 + 63;
            $10 = i11 % 128;
            int i12 = i11 % 2;
            Class cls = Integer.TYPE;
            if (i12 != 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(k[i3 + i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        c2 = 1;
                        i4 = 60986;
                        byte b2 = (byte) 0;
                        i5 = 1318219869;
                        byte b3 = b2;
                        c3 = 3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(0) + 1217, 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (Color.rgb(0, 0, 0) + 16777216), 1794125508, false, $$f(b2, b3, (byte) (b3 | 11)), new Class[]{cls});
                    } else {
                        c2 = 1;
                        i4 = 60986;
                        i5 = 1318219869;
                        c3 = 3;
                    }
                    Long l2 = (Long) ((Method) objE).invoke(null, objArr2);
                    l2.longValue();
                    long j = i10;
                    long j2 = m;
                    Object[] objArr3 = new Object[4];
                    objArr3[c3] = Integer.valueOf(c);
                    objArr3[2] = Long.valueOf(j2);
                    objArr3[c2] = Long.valueOf(j);
                    objArr3[0] = l2;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE2 == null) {
                        int iArgb = 2099 - Color.argb(0, 0, 0, 0);
                        int i13 = 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        char fadingEdgeLength = (char) (i4 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        String str$$f = $$f(b4, b5, (byte) (b5 | 10));
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, i13, fadingEdgeLength, -386512572, false, str$$f, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[c2] = oVar;
                    objArr4[0] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(AndroidCharacter.getMirror('0') + 2338, (ViewConfiguration.getEdgeSlop() >> 16) + 17, (char) (4680 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr5 = {Integer.valueOf(k[i3 + i10])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 1217, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 1794125508, false, $$f(b10, b11, (byte) (b11 | 11)), new Class[]{cls});
                }
                Long l3 = (Long) ((Method) objE4).invoke(null, objArr5);
                l3.longValue();
                Object[] objArr6 = {l3, Long.valueOf(i10), Long.valueOf(m), Integer.valueOf(c)};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    int i14 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2099;
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 19;
                    char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 60986);
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    String str$$f2 = $$f(b12, b13, (byte) (b13 | 10));
                    Class cls3 = Long.TYPE;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i14, iNormalizeMetaState, threadPriority, -386512572, false, str$$f2, new Class[]{cls3, cls3, cls3, cls});
                }
                jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 2386, ((byte) KeyEvent.getModifierMetaStateMask()) + 18, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 4680), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        $11 = ($10 + 81) % 128;
        while (true) {
            int i15 = oVar.a;
            if (i15 >= i2) {
                break;
            }
            cArr[i15] = (char) jArr[i15];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2387, 17 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
        String str = new String(cArr);
        int i16 = $11 + 81;
        $10 = i16 % 128;
        if (i16 % 2 != 0) {
            throw null;
        }
        objArr[0] = str;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    private static void E(int i2, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        Object charArray;
        int i3 = $11 + 91;
        $10 = i3 % 128;
        int i4 = 2;
        int i5 = 0;
        if (i3 % 2 != 0) {
            int i10 = 36 / 0;
            if (str3 != null) {
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
        } else if (str3 != null) {
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = (char[]) charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $11 = ($10 + 81) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(839 - (ExpandableListView.getPackedPositionForChild(i5, i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i5, i5) == 0L ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 15, (char) (59308 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i5;
                    byte b3 = b2;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Drawable.resolveOpacity(i5, i5) + 1199, 19 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) KeyEvent.normalizeMetaState(i5), 1884845281, false, $$f(b2, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i11 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i11);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i5;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2139, 20 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), -668933860, false, $$f(b4, b5, (byte) (b5 | 9)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr2[iIntValue2] * 32718;
                int i13 = i4;
                Object[] objArr5 = new Object[i13];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - ExpandableListView.getPackedPositionType(r12), 21 - (ViewConfiguration.getZoomControlsTimeout() > r12 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r12 ? 0 : -1)), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1), 1325999519, false, $$f(b10, b11, b11), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c2 = hVar.e;
                cArr2[iIntValue2] = c2;
                int i14 = hVar.d;
                cArr4[i14] = (char) (((((long) (c2 ^ charArray2[i14])) ^ (n ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) l) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) o) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                i4 = i13;
                i5 = 0;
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

    public static final /* synthetic */ void a(c cVar, i iVar) {
        int i2 = t + 117;
        r = i2 % 128;
        int i3 = i2 % 2;
        cVar.e(iVar);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Object b(int i2, int i3, Object[] objArr, int i4, int i5, int i10, int i11) {
        int i12 = ~((~i10) | i5);
        int i13 = ~((~i5) | i2);
        int i14 = i13 | i12;
        int i15 = i13 | (~((~i2) | i5));
        int i16 = i5 + i2 + i3 + (762724209 * i11) + (1201824936 * i4);
        int i17 = i16 * i16;
        int i18 = ((-126223985) * i5) + 43253760 + (1339426419 * i2) + ((-1465650404) * i12) + (1465650404 * i14) + (1414658446 * i15) + ((-1540882432) * i3) + (1302855680 * i11) + (1514143744 * i4) + (1905524736 * i17);
        int i19 = ((i5 * 162561953) - 555857873) + (i2 * 162559997) + (i12 * 1956) + (i14 * (-1956)) + (i15 * 978) + (i3 * 162560975) + (i11 * 701011807) + (i4 * 237771736) + (i17 * (-223608832));
        int i20 = i18 + (i19 * i19 * 703332352);
        if (i20 == 1) {
            return a(objArr);
        }
        if (i20 == 2) {
            r = (t + 1) % 128;
            return null;
        }
        c cVar = (c) objArr[0];
        t = (r + 33) % 128;
        BluetoothLeScanner bluetoothLeScanner = cVar.m().getBluetoothLeScanner();
        t = (r + 53) % 128;
        return bluetoothLeScanner;
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.internal.e.h c(c cVar) {
        int i2 = (r + 17) % 128;
        t = i2;
        com.assaabloy.mobilekeys.api.internal.e.h hVar = cVar.e;
        int i3 = i2 + 43;
        r = i3 % 128;
        if (i3 % 2 != 0) {
            return hVar;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(ScanResult scanResult, ScanResult scanResult2) {
        t = (r + 113) % 128;
        int rssi = scanResult.getRssi() - scanResult2.getRssi();
        r = (t + 83) % 128;
        return rssi;
    }

    static void init$0() {
        $$d = new byte[]{108, -28, 44, 28};
        $$e = 14;
    }

    public static final /* synthetic */ TreeMap u() {
        int i2 = (t + 37) % 128;
        r = i2;
        TreeMap<Integer, Integer> treeMap = f;
        int i3 = i2 + 19;
        t = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 66 / 0;
        }
        return treeMap;
    }

    public static final /* synthetic */ Comparator x() {
        int i2 = (t + 113) % 128;
        r = i2;
        Comparator<ScanResult> comparator = h;
        t = (i2 + 73) % 128;
        return comparator;
    }

    public static final /* synthetic */ Log4KeysLogger y() {
        int i2 = r;
        int i3 = i2 + 29;
        t = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Log4KeysLogger log4KeysLogger = i;
        int i4 = i2 + 101;
        t = i4 % 128;
        if (i4 % 2 == 0) {
            return log4KeysLogger;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e, com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void f() throws Throwable {
        t = (r + 119) % 128;
        Log4KeysLogger log4KeysLogger = i;
        Object[] objArr = new Object[1];
        D(37 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ViewConfiguration.getLongPressTimeout() >> 16), 164 - (Process.myPid() >> 22), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        this.g = false;
        a();
        t = (r + 7) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e, com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void h() throws Throwable {
        r = (t + 61) % 128;
        Log4KeysLogger log4KeysLogger = i;
        Object[] objArr = new Object[1];
        D(37 - Color.blue(0), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.rgb(0, 0, 0) + 16777380, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        this.g = true;
        a();
        int i2 = r + 99;
        t = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void k() {
        int iMyTid = Process.myTid();
        int priority = Thread.currentThread().getPriority();
        b(-1595015042, priority, new Object[]{this}, Thread.activeCount(), 1595015044, iMyTid, (int) SystemClock.uptimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0095 A[PHI: r2
  0x0095: PHI (r2v11 android.bluetooth.le.BluetoothLeScanner) = (r2v10 android.bluetooth.le.BluetoothLeScanner), (r2v20 android.bluetooth.le.BluetoothLeScanner) binds: [B:10:0x0093, B:7:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e
    public boolean o() throws Throwable {
        BluetoothLeScanner bluetoothLeScanner;
        Log4KeysLogger log4KeysLogger = i;
        Object[] objArr = new Object[1];
        D((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 12, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), Color.alpha(0), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        ScanCallback scanCallback = this.d;
        if (scanCallback != null) {
            int i2 = r + 51;
            t = i2 % 128;
            Unit unit = null;
            if (i2 % 2 != 0) {
                bluetoothLeScanner = (BluetoothLeScanner) b(69289759, (int) Runtime.getRuntime().maxMemory(), new Object[]{this}, (int) SystemClock.uptimeMillis(), -69289759, (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis());
                int i3 = 43 / 0;
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(scanCallback);
                    this.d = null;
                    unit = Unit.INSTANCE;
                    r = (t + 71) % 128;
                }
            } else {
                bluetoothLeScanner = (BluetoothLeScanner) b(69289759, (int) Runtime.getRuntime().maxMemory(), new Object[]{this}, (int) SystemClock.uptimeMillis(), -69289759, (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis());
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(scanCallback);
                    this.d = null;
                    unit = Unit.INSTANCE;
                    r = (t + 71) % 128;
                }
            }
            if (unit == null) {
                Object[] objArr2 = new Object[1];
                D(46 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (63138 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), 12 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr2);
                log4KeysLogger.warn(((String) objArr2[0]).intern());
            }
        }
        return true;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e
    public void p() throws Throwable {
        t = (r + 19) % 128;
        o();
        int i2 = r + 79;
        t = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 30 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e
    public final void q() throws Throwable {
        t = (r + 103) % 128;
        o();
        int i2 = t + 3;
        r = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 48 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e
    public final boolean s() {
        if (!l()) {
            return false;
        }
        t = (r + 91) % 128;
        if (d()) {
            return false;
        }
        r = (t + 107) % 128;
        return true;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.e
    public boolean t() throws Throwable {
        try {
            try {
                int iA = a(this.g);
                if (d()) {
                    int i2 = r + 117;
                    t = i2 % 128;
                    if (i2 % 2 != 0) {
                        throw null;
                    }
                    if (iA == this.j) {
                        Log4KeysLogger log4KeysLogger = i;
                        Object[] objArr = new Object[1];
                        D((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 59, (char) View.MeasureSpec.makeMeasureSpec(0, 0), 58 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr);
                        log4KeysLogger.warn(((String) objArr[0]).intern(), Integer.valueOf(this.j));
                        return false;
                    }
                }
                BluetoothLeScanner bluetoothLeScanner = (BluetoothLeScanner) b(69289759, (int) Runtime.getRuntime().maxMemory(), new Object[]{this}, (int) SystemClock.uptimeMillis(), -69289759, (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis());
                if (bluetoothLeScanner == null) {
                    return false;
                }
                com.assaabloy.mobilekeys.api.ble.b.c.d.d dVar = this.c;
                Intrinsics.checkNotNullExpressionValue(dVar, ResidentOffersDataFactory.EMPTY_STRING);
                List<UUID> allServiceUuids = ScanParametersKtKt.getAllServiceUuids(dVar);
                Map<Integer, UuidPair> mapLockServiceCodeUuids = this.c.lockServiceCodeUuids();
                Log4KeysLogger log4KeysLogger2 = i;
                Object[] objArr2 = new Object[1];
                E(256335651 - Color.red(0), "\u0000\u0000\u0000\u0000", "㜁䫻潁菑뗣\ud96c接ꔿ䞧샓\udbef씸ꊼ\ue132䕢쮮\uf24e\udb0e⛷\uec96뇍쪯苎⫖杬⮾؏级\ude37\udfe4ꛫ踤⽶ᒒꭚ㮥콟\uf2bd吾\uebc2계", (char) (11622 - View.combineMeasuredStates(0, 0)), "⌐䝟昏眭", objArr2);
                log4KeysLogger2.debug(((String) objArr2[0]).intern(), mapLockServiceCodeUuids.keySet(), Integer.valueOf(iA));
                ScanFilter.Builder builderScanFilterBuilder = this.c.scanFilterBuilder();
                if (builderScanFilterBuilder != null) {
                    t = (r + 77) % 128;
                    Object[] objArr3 = new Object[1];
                    D((ViewConfiguration.getTouchSlop() >> 8) + 47, (char) (6072 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), KeyEvent.getDeadChar(0, 0) + 117, objArr3);
                    log4KeysLogger2.warn(((String) objArr3[0]).intern());
                } else {
                    builderScanFilterBuilder = new ScanFilter.Builder();
                }
                List<UUID> list = allServiceUuids;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(builderScanFilterBuilder.setServiceUuid(new ParcelUuid((UUID) it.next())).build());
                }
                List<ScanFilter> list2 = CollectionsKt.toList(arrayList);
                ScanSettings scanSettings = this.c.scanSettings();
                if (scanSettings != null) {
                    Log4KeysLogger log4KeysLogger3 = i;
                    Object[] objArr4 = new Object[1];
                    E((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "棌㥔ΰ䜚匭Ѿ燊깛倈阾綖膄潋ﻵ撯致⧁㺅쾧\udcff㩂\udc14寉믛倗\uf8ff땡搵ࢷຬꓲ봧\uf19bᤛ즗䘗䨾쉫じ肋Ꮺ瑧⣽\ued8e湰耒脧逹뷴襢쮠蜉䔓젋\ue39dپ렕ꎊ䐶ᙛ琌ந땁㬲\uf6c5ッ꣓겡ꩭ鋣댶\uf498僪Ꙩ톯摣\ue443᩷\uf801\uf588、ᬪ⋊\ude78费攩", (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), "欏\ude85벤䡖", objArr4);
                    log4KeysLogger3.warn(((String) objArr4[0]).intern());
                } else {
                    scanSettings = b(iA).build();
                }
                b bVar = new b();
                this.d = bVar;
                bluetoothLeScanner.startScan(list2, scanSettings, bVar);
                this.j = iA;
                return true;
            } catch (SecurityException e) {
                Log4KeysLogger log4KeysLogger4 = i;
                Object[] objArr5 = new Object[1];
                E(1608970138 - View.MeasureSpec.getMode(0), "\u0000\u0000\u0000\u0000", "⎔뽇ᩜᓛᇪ\uda95䂫\ue778椊荄揨ጪ寱癫聴\uddfe\u1bf7Ꞃ욋⏟嵆ᢵ\ue70b寔晒\ud90d俫㆕ᩍ皭\ue6f0襅\u20fd╚㬯", (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), "骩\ue6ef\uf35f蕮", objArr5);
                log4KeysLogger4.warn(((String) objArr5[0]).intern(), e.getMessage());
                return false;
            }
        } catch (Exception e2) {
            Log4KeysLogger log4KeysLogger5 = i;
            Object[] objArr6 = new Object[1];
            E((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1608970137, "\u0000\u0000\u0000\u0000", "⎔뽇ᩜᓛᇪ\uda95䂫\ue778椊荄揨ጪ寱癫聴\uddfe\u1bf7Ꞃ욋⏟嵆ᢵ\ue70b寔晒\ud90d俫㆕ᩍ皭\ue6f0襅\u20fd╚㬯", (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), "骩\ue6ef\uf35f蕮", objArr6);
            log4KeysLogger5.warn(((String) objArr6[0]).intern(), e2.getMessage());
            return false;
        }
    }

    public final boolean v() {
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return ((Boolean) b(124758051, (int) Process.getElapsedCpuTime(), new Object[]{this}, (int) Runtime.getRuntime().maxMemory(), -124758050, iElapsedRealtime, (int) SystemClock.uptimeMillis())).booleanValue();
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        c cVar = (c) objArr[0];
        int i2 = t + 43;
        r = i2 % 128;
        int i3 = i2 % 2;
        boolean z = cVar.g;
        if (i3 != 0) {
            return Boolean.valueOf(z);
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void j() {
        int i2 = t + 111;
        r = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023 A[PHI: r7
  0x0023: PHI (r7v14 com.assaabloy.mobilekeys.api.ble.ScanMode) = (r7v2 com.assaabloy.mobilekeys.api.ble.ScanMode), (r7v18 com.assaabloy.mobilekeys.api.ble.ScanMode) binds: [B:8:0x001f, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    private final int a(boolean z) throws Throwable {
        ScanMode scanMode;
        int i2;
        int i3 = t + 13;
        r = i3 % 128;
        if (i3 % 2 == 0) {
            scanMode = this.c.scanMode();
            int i4 = 84 / 0;
            if (scanMode == null) {
                i2 = -1;
            } else {
                i2 = C0090c.a[scanMode.ordinal()];
            }
        } else {
            scanMode = this.c.scanMode();
            if (scanMode == null) {
                i2 = -1;
            } else {
                i2 = C0090c.a[scanMode.ordinal()];
            }
        }
        if (i2 == 1) {
            r = (t + 41) % 128;
            return 2;
        }
        if (i2 != 2) {
            Object[] objArr = new Object[1];
            D(21 - View.resolveSizeAndState(0, 0, 0), (char) (24605 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 201, objArr);
            throw new UnsupportedOperationException(((String) objArr[0]).intern());
        }
        if (z) {
            return 1;
        }
        int i5 = r + 93;
        t = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 44 / 0;
        }
        return 0;
    }

    @NotNull
    public ScanSettings.Builder b(int i2) {
        ScanSettings.Builder reportDelay = new ScanSettings.Builder().setScanMode(i2).setReportDelay(0L);
        Intrinsics.checkNotNullExpressionValue(reportDelay, ResidentOffersDataFactory.EMPTY_STRING);
        int i3 = r + 117;
        t = i3 % 128;
        if (i3 % 2 == 0) {
            return reportDelay;
        }
        throw null;
    }
}
