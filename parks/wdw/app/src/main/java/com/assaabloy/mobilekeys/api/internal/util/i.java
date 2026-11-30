package com.assaabloy.mobilekeys.api.internal.util;

import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.BleSessionReport;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerAction;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.ble.b.u;
import com.assaabloy.mobilekeys.api.internal.statistics.ae;
import com.assaabloy.mobilekeys.api.internal.statistics.ag;
import com.assaabloy.mobilekeys.api.internal.statistics.ah;
import com.assaabloy.mobilekeys.api.internal.statistics.z;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class i {
    private static long d;

    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.statistics.h a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.b.a e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final a a;
        public static final a b;
        public static final a c;
        public static final a d;
        public static final a e;
        private static final /* synthetic */ a[] f;
        private static int g;
        public static final a h;
        public static final a i;
        private static long j;
        private static int k;
        private static int m;
        private static int n;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, byte r7, byte r8) {
            /*
                int r8 = r8 + 107
                int r7 = r7 * 4
                int r7 = 1 - r7
                int r6 = r6 * 3
                int r6 = 4 - r6
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.util.i.a.$$a
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r4 = r8
                r3 = r2
                r8 = r6
                goto L28
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L23:
                r4 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r5
            L28:
                int r6 = r6 + r4
                int r8 = r8 + 1
                r5 = r8
                r8 = r6
                r6 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.util.i.a.$$c(byte, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            m = 0;
            n = 1;
            g = 0;
            k = 1;
            c();
            Object[] objArr = new Object[1];
            l("ꁨ\ue574\uf04dꀫࡃ⫳\udef9ᛟᗍ䙯惉", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr);
            a = new a(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            l("V▓\ud967\u0005좮υហ\udf9e뗿蚈䧲ꆉ毒糢龄\uebf5↹⫝▲㗄힏", 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr2);
            e = new a(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            l("▄\ufb0f渻◗ᘢ뒉틢\u1ad9逧堅ﺢ擓丁ꉨ⣟⺾ѻ\uf444鋮\uf083\uf252㾾\udc08蕴", View.resolveSizeAndState(0, 0, 0), objArr3);
            d = new a(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            l("ꘊଢ\ue9d1Ꙏ\ue61b㍵訍䈤Ꮅ\ua82e祓㰭춄剉꼧癉蟸", View.combineMeasuredStates(0, 0), objArr4);
            b = new a(((String) objArr4[0]).intern(), 3);
            Object[] objArr5 = new Object[1];
            l("\uf610峒瑹\uf654뇣껚\ufddc㗷䎿ￄ\ue4e7䯺鶓־㊌ƛ", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr5);
            c = new a(((String) objArr5[0]).intern(), 4);
            Object[] objArr6 = new Object[1];
            l("ᘫ귙㣕ᙿ䃨\ue268脱䤜ꎄ໔ꡑ", (-1) - ExpandableListView.getPackedPositionChild(0L), objArr6);
            h = new a(((String) objArr6[0]).intern(), 5);
            Object[] objArr7 = new Object[1];
            l("ﾾ骜ꦹ￫瞪猂䚠躆䨑㦓㤧", (-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr7);
            i = new a(((String) objArr7[0]).intern(), 6);
            f = b();
            int i2 = m + 65;
            n = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }

        private a(String str, int i2) {
            super(str, i2);
        }

        private static final /* synthetic */ a[] b() {
            int i2 = (k + 123) % 128;
            g = i2;
            a[] aVarArr = {a, e, d, b, c, h, i};
            int i3 = i2 + 33;
            k = i3 % 128;
            if (i3 % 2 != 0) {
                return aVarArr;
            }
            throw null;
        }

        static void c() {
            j = -7209448677173442169L;
        }

        static void init$0() {
            $$a = new byte[]{73, -52, -54, SeosApduFactory.INS_SELECT_ADF};
            $$b = 170;
        }

        private static void l(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                charArray = str.toCharArray();
                $10 = ($11 + 23) % 128;
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(j ^ (-8505602535158831873L), charArray, i2);
            qVar.b = 4;
            while (true) {
                int i3 = qVar.b;
                if (i3 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                $10 = ($11 + 57) % 128;
                int i4 = i3 - 4;
                qVar.e = i4;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(j)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int i5 = 1983 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int mode = View.MeasureSpec.getMode(0) + 19;
                        char c2 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i5, mode, c2, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2078 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 20 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (56878 - KeyEvent.getDeadChar(0, 0)), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
        }

        public static a valueOf(String str) {
            int i2 = k + 97;
            g = i2 % 128;
            if (i2 % 2 != 0) {
                Enum.valueOf(a.class, str);
                throw null;
            }
            a aVar = (a) Enum.valueOf(a.class, str);
            k = (g + 31) % 128;
            return aVar;
        }

        public static a[] values() {
            g = (k + 47) % 128;
            a[] aVarArr = (a[]) f.clone();
            g = (k + 109) % 128;
            return aVarArr;
        }
    }

    public static final class d {
        private d() {
        }

        public static long a(@NotNull Collection<Long> collection, long j) {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(collection, ResidentOffersDataFactory.EMPTY_STRING);
            if (collection.size() < 2) {
                return 0L;
            }
            Iterator<T> it = collection.iterator();
            if (it.hasNext()) {
                ArrayList arrayList = new ArrayList();
                Object next = it.next();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    arrayList.add(Long.valueOf(Math.abs(((Number) next).longValue() - ((Number) next2).longValue())));
                    next = next2;
                }
                listEmptyList = arrayList;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            Iterator it2 = listEmptyList.iterator();
            double dPow = 0.0d;
            while (it2.hasNext()) {
                dPow += Math.pow(((Number) it2.next()).longValue() - j, 2.0d);
            }
            return (long) Math.sqrt(dPow / ((double) listEmptyList.size()));
        }

        @NotNull
        public static Pair<Long, Long> b(@NotNull Collection<Long> collection) {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(collection, ResidentOffersDataFactory.EMPTY_STRING);
            if (collection.size() < 2) {
                return new Pair<>(0L, 0L);
            }
            Iterator<T> it = collection.iterator();
            if (it.hasNext()) {
                ArrayList arrayList = new ArrayList();
                Object next = it.next();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    arrayList.add(Long.valueOf(Math.abs(((Number) next).longValue() - ((Number) next2).longValue())));
                    next = next2;
                }
                listEmptyList = arrayList;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            return new Pair<>(Long.valueOf((long) CollectionsKt.averageOfLong(list)), CollectionsKt.maxOrThrow(list));
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    public /* synthetic */ class e {
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[SessionState.values().length];
            try {
                iArr[SessionState.CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SessionState.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SessionState.DISCOVERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SessionState.SUBSCRIBING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SessionState.RECEIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SessionState.TRANSMIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SessionState.DISCONNECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SessionState.TIMEOUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr;
            int[] iArr2 = new int[BleSessionReport.TIMEOUT_TYPE.values().length];
            try {
                iArr2[BleSessionReport.TIMEOUT_TYPE.READER_APDU.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[BleSessionReport.TIMEOUT_TYPE.READER_FRAGMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[BleSessionReport.TIMEOUT_TYPE.READER_BLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            c = iArr2;
        }
    }

    static {
        new d((byte) 0);
    }

    public i(@NotNull com.assaabloy.mobilekeys.api.internal.statistics.h hVar, @NotNull com.assaabloy.mobilekeys.api.internal.b.a aVar) {
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = hVar;
        this.e = aVar;
    }

    private static ag.d d(BleSessionReport.TIMEOUT_TYPE timeout_type) {
        int i = e.c[timeout_type.ordinal()];
        if (i == 1) {
            return ag.d.h;
        }
        if (i != 2) {
            return i != 3 ? ag.d.b : ag.d.a;
        }
        return ag.d.g;
    }

    public final void e() {
        this.a.d(z.b.b);
        this.a.d(z.b.c);
        this.a.d(z.b.w);
    }

    public final void e(@NotNull BleSessionReport bleSessionReport, long j) {
        Intrinsics.checkNotNullParameter(bleSessionReport, ResidentOffersDataFactory.EMPTY_STRING);
        OpeningTriggerAction openingRequest = bleSessionReport.getOpeningRequest();
        Reader erVar = openingRequest.reader();
        a aVarE = e(bleSessionReport.getDisconnectState());
        long seconds = TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - j);
        Intrinsics.checkNotNullExpressionValue(erVar, ResidentOffersDataFactory.EMPTY_STRING);
        OpeningStatus openingStatus = bleSessionReport.getOpeningStatus();
        Intrinsics.checkNotNullExpressionValue(openingStatus, ResidentOffersDataFactory.EMPTY_STRING);
        OpeningType openingType = openingRequest.openingType();
        Intrinsics.checkNotNullExpressionValue(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        e(erVar, openingStatus, bleSessionReport, openingType, aVarE, seconds);
    }

    private static a e(SessionState sessionState) {
        switch (sessionState == null ? -1 : e.b[sessionState.ordinal()]) {
            case 1:
                return a.a;
            case 2:
            case 3:
                return a.e;
            case 4:
                return a.d;
            case 5:
            case 6:
                return a.b;
            case 7:
                return a.c;
            case 8:
                return a.h;
            default:
                return a.i;
        }
    }

    private final void e(Reader reader, OpeningStatus openingStatus, BleSessionReport bleSessionReport, OpeningType openingType, a aVar, long j) throws CloneNotSupportedException {
        ag.d dVarValueOf;
        Collection<Long> collectionScanHistory = reader.scanHistory();
        Intrinsics.checkNotNullExpressionValue(collectionScanHistory, ResidentOffersDataFactory.EMPTY_STRING);
        Pair<Long, Long> pairB = d.b(collectionScanHistory);
        long jLongValue = ((Number) pairB.component1()).longValue();
        long jLongValue2 = ((Number) pairB.component2()).longValue();
        Collection<Long> collectionScanHistory2 = reader.scanHistory();
        Intrinsics.checkNotNullExpressionValue(collectionScanHistory2, ResidentOffersDataFactory.EMPTY_STRING);
        long jA = d.a(collectionScanHistory2, jLongValue);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime - d;
        long j3 = (j2 > 20000 || j2 < 0) ? 0L : j2;
        String hex = HexUtils.toHex(reader.getOptionalScanResponseData());
        if (openingStatus == OpeningStatus.SUCCESS) {
            d = jElapsedRealtime;
            com.assaabloy.mobilekeys.api.internal.statistics.h hVar = this.a;
            ae aeVarA = ae.a(openingType);
            Intrinsics.checkNotNullExpressionValue(aeVarA, ResidentOffersDataFactory.EMPTY_STRING);
            int iRssi = reader.rssi();
            String report = bleSessionReport != null ? bleSessionReport.getReport() : null;
            String str = report == null ? ResidentOffersDataFactory.EMPTY_STRING : report;
            Intrinsics.checkNotNullExpressionValue(hex, ResidentOffersDataFactory.EMPTY_STRING);
            hVar.c(new ah(aeVarA, iRssi, j, str, jLongValue, jA, jLongValue2, hex));
            return;
        }
        if (bleSessionReport != null) {
            if (bleSessionReport.getReaderTimeoutType() != BleSessionReport.TIMEOUT_TYPE.NONE) {
                com.assaabloy.mobilekeys.api.internal.statistics.h hVar2 = this.a;
                ae aeVarA2 = ae.a(openingType);
                Intrinsics.checkNotNullExpressionValue(aeVarA2, ResidentOffersDataFactory.EMPTY_STRING);
                int iRssi2 = reader.rssi();
                BleSessionReport.TIMEOUT_TYPE readerTimeoutType = bleSessionReport.getReaderTimeoutType();
                Intrinsics.checkNotNullExpressionValue(readerTimeoutType, ResidentOffersDataFactory.EMPTY_STRING);
                ag.d dVarD = d(readerTimeoutType);
                String report2 = bleSessionReport.getReport();
                Intrinsics.checkNotNullExpressionValue(report2, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullExpressionValue(hex, ResidentOffersDataFactory.EMPTY_STRING);
                hVar2.c(new ag(aeVarA2, iRssi2, dVarD, aVar, j, report2, jLongValue, jA, jLongValue2, j3, hex, this.e.t()));
                return;
            }
            u readerDisconnectCode = bleSessionReport.getReaderDisconnectCode();
            byte b = readerDisconnectCode != null ? readerDisconnectCode.a : (byte) -1;
            if (b != 4 && b != 6 && b != 5) {
                dVarValueOf = ag.d.valueOf(openingStatus.name());
            } else if (b == 4) {
                dVarValueOf = ag.d.d;
            } else if (b == 6) {
                dVarValueOf = ag.d.c;
            } else if (b == 5) {
                dVarValueOf = ag.d.e;
            } else {
                dVarValueOf = ag.d.b;
            }
            ag.d dVar = dVarValueOf;
            com.assaabloy.mobilekeys.api.internal.statistics.h hVar3 = this.a;
            ae aeVarA3 = ae.a(openingType);
            Intrinsics.checkNotNullExpressionValue(aeVarA3, ResidentOffersDataFactory.EMPTY_STRING);
            int iRssi3 = reader.rssi();
            String report3 = bleSessionReport.getReport();
            Intrinsics.checkNotNullExpressionValue(report3, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullExpressionValue(hex, ResidentOffersDataFactory.EMPTY_STRING);
            hVar3.c(new ag(aeVarA3, iRssi3, dVar, aVar, j, report3, jLongValue, jA, jLongValue2, j3, hex, this.e.t()));
            return;
        }
        com.assaabloy.mobilekeys.api.internal.statistics.h hVar4 = this.a;
        ae aeVarA4 = ae.a(openingType);
        Intrinsics.checkNotNullExpressionValue(aeVarA4, ResidentOffersDataFactory.EMPTY_STRING);
        int iRssi4 = reader.rssi();
        ag.d dVarValueOf2 = ag.d.valueOf(openingStatus.name());
        Intrinsics.checkNotNullExpressionValue(hex, ResidentOffersDataFactory.EMPTY_STRING);
        hVar4.c(new ag(aeVarA4, iRssi4, dVarValueOf2, aVar, j, ResidentOffersDataFactory.EMPTY_STRING, jLongValue, jA, jLongValue2, j3, hex, this.e.t()));
    }
}
