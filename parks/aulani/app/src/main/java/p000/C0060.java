package p000;

import com.assaabloy.mobilekeys.api.ble.BleSessionReport;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerAction;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mozilla.javascript.tools.debugger.Dim;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήήήής, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0060 {

    /* JADX INFO: renamed from: ч04470447ч0447чч, reason: contains not printable characters */
    private static final long f360044704470447 = 20000;

    /* JADX INFO: renamed from: ч0447ч04470447чч, reason: contains not printable characters */
    public static final C0061 f361044704470447 = new C0061(null);

    /* JADX INFO: renamed from: ччч04470447чч, reason: contains not printable characters */
    private static long f36204470447;

    /* JADX INFO: renamed from: чч044704470447чч, reason: contains not printable characters */
    private final InterfaceC0305 f363044704470447;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήήήής$ήήςήήής, reason: contains not printable characters */
    public static final class C0061 {
        private C0061() {
        }

        public /* synthetic */ C0061(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: Ъ042AЪЪЪЪ042A, reason: contains not printable characters */
        public final Pair<Long, Long> m552042A042A(Collection<Long> collection) {
            List listEmptyList;
            Intrinsics.checkParameterIsNotNull(collection, C0441.m1559040F040F040F("\u001ee@(u>", (char) (C0420.m1522046D046D() ^ 831682855), (char) (C0420.m1522046D046D() ^ 831682821)));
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
            Long lValueOf = Long.valueOf((long) CollectionsKt.averageOfLong(listEmptyList));
            Comparable comparableMax = CollectionsKt.max(listEmptyList);
            if (comparableMax == null) {
                Intrinsics.throwNpe();
            }
            return new Pair<>(lValueOf, comparableMax);
        }

        /* JADX INFO: renamed from: ЪЪ042AЪЪЪ042A, reason: contains not printable characters */
        public final long m553042A042A(Collection<Long> collection, long j) {
            List listEmptyList;
            Intrinsics.checkParameterIsNotNull(collection, C0441.m1557040F040F040F040F("U?IQ@M", (char) (C0418.m1516046D046D046D() ^ 1672317643), (char) (C0419.m1520046D046D046D() ^ 402053627), (char) (C0419.m1520046D046D046D() ^ 402053593)));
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
                dPow += Math.pow(((Number) it2.next()).longValue() - j, 2);
            }
            return (long) Math.sqrt(dPow / ((double) listEmptyList.size()));
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήήήής$ήςήήήής, reason: contains not printable characters */
    public enum EnumC0062 {
        f3640447044704470447,
        f3710447,
        f36704470447,
        f36904470447,
        f365044704470447,
        f37004470447,
        f366044704470447
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήήήής$ήςςήήής, reason: contains not printable characters */
    public final /* synthetic */ class C0063 {

        /* JADX INFO: renamed from: ч044704470447ч0447ч, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3720447044704470447;

        /* JADX INFO: renamed from: чччч04470447ч, reason: contains not printable characters */
        public static final /* synthetic */ int[] f37304470447;

        static {
            int[] iArr = new int[SessionState.values().length];
            f3720447044704470447 = iArr;
            iArr[SessionState.CONNECTING.ordinal()] = 1;
            iArr[SessionState.CONNECTED.ordinal()] = 2;
            iArr[SessionState.DISCOVERED.ordinal()] = 3;
            iArr[SessionState.SUBSCRIBING.ordinal()] = 4;
            iArr[SessionState.RECEIVE.ordinal()] = 5;
            iArr[SessionState.TRANSMIT.ordinal()] = 6;
            iArr[SessionState.DISCONNECTED.ordinal()] = 7;
            iArr[SessionState.TIMEOUT.ordinal()] = 8;
            int[] iArr2 = new int[BleSessionReport.TIMEOUT_TYPE.values().length];
            f37304470447 = iArr2;
            iArr2[BleSessionReport.TIMEOUT_TYPE.READER_APDU.ordinal()] = 1;
            iArr2[BleSessionReport.TIMEOUT_TYPE.READER_FRAGMENT.ordinal()] = 2;
            iArr2[BleSessionReport.TIMEOUT_TYPE.READER_BLE.ordinal()] = 3;
        }
    }

    public C0060(InterfaceC0305 interfaceC0305) {
        Intrinsics.checkParameterIsNotNull(interfaceC0305, C0441.m1559040F040F040F("5G7AH\"7E9@?M", (char) (C0418.m1516046D046D046D() ^ 1672317690), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        this.f363044704470447 = interfaceC0305;
    }

    /* JADX INFO: renamed from: Ъ042A042A042AЪЪ042A, reason: contains not printable characters */
    private final void m542042A042A042A042A(EnumC0302 enumC0302) {
        this.f363044704470447.mo1160047104710471(new C0316(enumC0302, 0, 0L, "", 0L, 0L, 0L, ""));
    }

    /* JADX INFO: renamed from: Ъ042A042AЪ042AЪ042A, reason: contains not printable characters */
    private final C0266.EnumC0267 m543042A042A042A042A(BleSessionReport.TIMEOUT_TYPE timeout_type) {
        int i = C0063.f37304470447[timeout_type.ordinal()];
        if (i == 1) {
            return C0266.EnumC0267.f890042F042F042F;
        }
        if (i != 2) {
            return i != 3 ? C0266.EnumC0267.f895042F042F042F : C0266.EnumC0267.f898042F042F;
        }
        return C0266.EnumC0267.f894042F042F042F;
    }

    /* JADX INFO: renamed from: Ъ042AЪЪ042AЪ042A, reason: contains not printable characters */
    private final EnumC0062 m544042A042A042A(SessionState sessionState) {
        if (sessionState != null) {
            switch (C0063.f3720447044704470447[sessionState.ordinal()]) {
                case 1:
                    return EnumC0062.f3640447044704470447;
                case 2:
                case 3:
                    return EnumC0062.f3710447;
                case Dim.BREAK /* 4 */:
                    return EnumC0062.f36704470447;
                case Dim.EXIT /* 5 */:
                case 6:
                    return EnumC0062.f36904470447;
                case 7:
                    return EnumC0062.f365044704470447;
                case 8:
                    return EnumC0062.f37004470447;
            }
        }
        return EnumC0062.f366044704470447;
    }

    /* JADX INFO: renamed from: ЪЪ042AЪ042AЪ042A, reason: contains not printable characters */
    private final C0266.EnumC0267 m545042A042A042A(byte b) {
        if (b == 4) {
            return C0266.EnumC0267.f887042F042F042F042F;
        }
        if (b != 5) {
            return b != 6 ? C0266.EnumC0267.f895042F042F042F : C0266.EnumC0267.f891042F042F042F042F;
        }
        return C0266.EnumC0267.f883042F042F042F042F042F;
    }

    /* JADX INFO: renamed from: ЪЪЪ042A042AЪ042A, reason: contains not printable characters */
    private final C0266.EnumC0267 m546042A042A042A(OpeningStatus openingStatus) {
        return C0266.EnumC0267.m1150045504550455(openingStatus.name());
    }

    /* JADX INFO: renamed from: ЪЪЪ042AЪЪ042A, reason: contains not printable characters */
    private final void m547042A042A(Reader reader, OpeningStatus openingStatus, BleSessionReport bleSessionReport, OpeningType openingType, EnumC0062 enumC0062, long j) throws Throwable {
        String report;
        C0061 c0061 = f361044704470447;
        Collection<Long> collectionScanHistory = reader.scanHistory();
        Intrinsics.checkExpressionValueIsNotNull(collectionScanHistory, C0441.m1557040F040F040F040F("C\u0017rV7%@f6\u0015\u0002<=(\td'\u000f\u001d~", (char) (C0418.m1516046D046D046D() ^ 1672317467), (char) (C0419.m1520046D046D046D() ^ 402053562), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        Pair<Long, Long> pairM552042A042A = c0061.m552042A042A(collectionScanHistory);
        long jLongValue = ((Number) pairM552042A042A.component1()).longValue();
        long jLongValue2 = ((Number) pairM552042A042A.component2()).longValue();
        Collection<Long> collectionScanHistory2 = reader.scanHistory();
        Intrinsics.checkExpressionValueIsNotNull(collectionScanHistory2, C0441.m1557040F040F040F040F("\u0007xsuu\u0002<\u0001olxQqzztv|**", (char) (C0420.m1522046D046D() ^ 831682962), (char) (C0419.m1520046D046D046D() ^ 402053628), (char) (C0420.m1522046D046D() ^ 831682817)));
        long jM553042A042A = c0061.m553042A042A(collectionScanHistory2, jLongValue);
        try {
            long jLongValue3 = ((Long) Class.forName(C0441.m1557040F040F040F040F("b*^'b\u0017PTT\u0013\fkP\u0005Do6F.k\u001e`", (char) (C0419.m1520046D046D046D() ^ 402053594), (char) (C0420.m1522046D046D() ^ 831683003), (char) (C0418.m1516046D046D046D() ^ 1672317491))).getMethod(C0441.m1559040F040F040F("?G=MQDD3GDPYOTM", (char) (C0418.m1516046D046D046D() ^ 1672317549), (char) (C0419.m1520046D046D046D() ^ 402053593)), new Class[0]).invoke(null, new Object[0])).longValue();
            long j2 = jLongValue3 - f36204470447;
            long j3 = (j2 > f360044704470447 || j2 < 0) ? 0L : j2;
            String hex = HexUtils.toHex(reader.getOptionalScanResponseData());
            if (openingStatus == OpeningStatus.SUCCESS) {
                f36204470447 = jLongValue3;
                InterfaceC0305 interfaceC0305 = this.f363044704470447;
                EnumC0302 enumC0302M119904550455045504550455 = EnumC0302.m119904550455045504550455(openingType);
                Intrinsics.checkExpressionValueIsNotNull(enumC0302M119904550455045504550455, C0441.m1557040F040F040F040F("\u000b%$(\u001d&\u00013#-4\u0015;3)r,976\u0019;1;7=7%KC9|EG=GCIC1WOE\n", (char) (C0421.m1523046D046D046D046D() ^ (-2116079780)), (char) (C0419.m1520046D046D046D() ^ 402053600), (char) ((-2116079835) ^ C0421.m1523046D046D046D046D())));
                int iRssi = reader.rssi();
                if (bleSessionReport == null || (report = bleSessionReport.getReport()) == null) {
                    report = "";
                }
                Intrinsics.checkExpressionValueIsNotNull(hex, C0441.m1559040F040F040F("o\u0014\u0002l\u0016M;!Twz\u000f\u001a9Xk", (char) (C0420.m1522046D046D() ^ 831682939), (char) (C0420.m1522046D046D() ^ 831682821)));
                interfaceC0305.mo1160047104710471(new C0316(enumC0302M119904550455045504550455, iRssi, j, report, jLongValue, jM553042A042A, jLongValue2, hex));
                return;
            }
            if (bleSessionReport == null) {
                InterfaceC0305 interfaceC0306 = this.f363044704470447;
                EnumC0302 enumC0302M119904550455045504550456 = EnumC0302.m119904550455045504550455(openingType);
                Intrinsics.checkExpressionValueIsNotNull(enumC0302M119904550455045504550456, C0441.m1559040F040F040F("0HEG:A\u001aJ8@E$H>2y1<85\u00166*2,0(\u00148.\"c**\u001e& $\u001c\b,\"\u0016X", (char) (C0418.m1516046D046D046D() ^ 1672317542), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
                int iRssi2 = reader.rssi();
                C0266.EnumC0267 enumC0267M546042A042A042A = m546042A042A042A(openingStatus);
                Intrinsics.checkExpressionValueIsNotNull(hex, C0441.m1559040F040F040F("^MJV9KXTRPTE#?Q=", (char) (C0419.m1520046D046D046D() ^ 402053469), (char) (C0420.m1522046D046D() ^ 831682820)));
                interfaceC0306.mo1160047104710471(new C0266(enumC0302M119904550455045504550456, iRssi2, enumC0267M546042A042A042A, enumC0062, j, "", jLongValue, jM553042A042A, jLongValue2, j3, hex));
                return;
            }
            if (bleSessionReport.getReaderTimeoutType() != BleSessionReport.TIMEOUT_TYPE.NONE) {
                InterfaceC0305 interfaceC0307 = this.f363044704470447;
                EnumC0302 enumC0302M119904550455045504550457 = EnumC0302.m119904550455045504550455(openingType);
                Intrinsics.checkExpressionValueIsNotNull(enumC0302M119904550455045504550457, C0441.m1559040F040F040F("\n$#'\u001c%\u007f2\",3\u0014:2(q+865\u0018:0:6<6$JB8{DF<FBHB0VND\t", (char) (C0421.m1523046D046D046D046D() ^ (-2116079722)), (char) (C0419.m1520046D046D046D() ^ 402053593)));
                int iRssi3 = reader.rssi();
                BleSessionReport.TIMEOUT_TYPE readerTimeoutType = bleSessionReport.getReaderTimeoutType();
                Intrinsics.checkExpressionValueIsNotNull(readerTimeoutType, C0441.m1557040F040F040F040F("+4,\u0019*76+0.\u0011#-+-.f*\u001c\u0017\u0019\u0019%\u0006\u001a\u001d\u0014\u001d\" ~#\u0019\r", (char) (C0420.m1522046D046D() ^ 831682969), (char) (C0420.m1522046D046D() ^ 831682972), (char) (C0420.m1522046D046D() ^ 831682818)));
                C0266.EnumC0267 enumC0267M543042A042A042A042A = m543042A042A042A042A(readerTimeoutType);
                String report2 = bleSessionReport.getReport();
                Intrinsics.checkExpressionValueIsNotNull(report2, C0441.m1557040F040F040F040F("\u001e'\u001f\f\u001d*)\u001e#!\u0004\u0016 \u001e !Y\u001d\u000f\u0019\u0017\u0019\u001a", (char) (C0418.m1516046D046D046D() ^ 1672317487), (char) (C0420.m1522046D046D() ^ 831682902), (char) (402053594 ^ C0419.m1520046D046D046D())));
                Intrinsics.checkExpressionValueIsNotNull(hex, C0441.m1559040F040F040F("U\u0013`S9\"\n`'GPZ\u0005*/7", (char) (C0421.m1523046D046D046D046D() ^ (-2116079701)), (char) (C0420.m1522046D046D() ^ 831682824)));
                interfaceC0307.mo1160047104710471(new C0266(enumC0302M119904550455045504550457, iRssi3, enumC0267M543042A042A042A042A, enumC0062, j, report2, jLongValue, jM553042A042A, jLongValue2, j3, hex));
                return;
            }
            C0345 readerDisconnectCode = bleSessionReport.getReaderDisconnectCode();
            byte bM1297045B045B = readerDisconnectCode != null ? readerDisconnectCode.m1297045B045B() : (byte) -1;
            C0266.EnumC0267 enumC0267M545042A042A042A = (bM1297045B045B == 4 || bM1297045B045B == 5 || bM1297045B045B == 6) ? m545042A042A042A(bM1297045B045B) : m546042A042A042A(openingStatus);
            InterfaceC0305 interfaceC0308 = this.f363044704470447;
            EnumC0302 enumC0302M119904550455045504550458 = EnumC0302.m119904550455045504550455(openingType);
            Intrinsics.checkExpressionValueIsNotNull(enumC0302M119904550455045504550458, C0441.m1559040F040F040F("\u0004\u001e\u001d!\u0016\u001fy,\u001c&-\u000e4,\"k%20/\u00124*4060\u001eD<2u>@6@<B<*PH>\u0003", (char) (C0421.m1523046D046D046D046D() ^ (-2116079822)), (char) (C0419.m1520046D046D046D() ^ 402053597)));
            int iRssi4 = reader.rssi();
            String report3 = bleSessionReport.getReport();
            Intrinsics.checkExpressionValueIsNotNull(report3, C0441.m1559040F040F040F("bkcPanmbgeHZdbde\u001eaS][]^", (char) (C0420.m1522046D046D() ^ 831683070), (char) (C0419.m1520046D046D046D() ^ 402053599)));
            Intrinsics.checkExpressionValueIsNotNull(hex, C0441.m1559040F040F040F("\u007fno{Zl}ysqyjD`vb", (char) (C0419.m1520046D046D046D() ^ 402053417), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
            interfaceC0308.mo1160047104710471(new C0266(enumC0302M119904550455045504550458, iRssi4, enumC0267M545042A042A042A, enumC0062, j, report3, jLongValue, jM553042A042A, jLongValue2, j3, hex));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: Ъ042A042AЪЪЪ042A, reason: contains not printable characters */
    public final void m548042A042A042A(BleSessionReport bleSessionReport, long j) {
        Intrinsics.checkParameterIsNotNull(bleSessionReport, C0441.m1557040F040F040F040F("h[jkbiiNbnnru", (char) (C0421.m1523046D046D046D046D() ^ (-2116079731)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079855)), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        OpeningTriggerAction openingRequest = bleSessionReport.getOpeningRequest();
        Reader erVar = openingRequest.reader();
        EnumC0062 enumC0062M544042A042A042A = m544042A042A042A(bleSessionReport.getDisconnectState());
        try {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(((Long) Class.forName(C0441.m1557040F040F040F040F("|\t}\u000b\u0007\u007fyB\u0003\u0006?c\t\u0002\u0002qxMuwjq", (char) (C0420.m1522046D046D() ^ 831682830), (char) ((-2116079731) ^ C0421.m1523046D046D046D046D()), (char) (C0419.m1520046D046D046D() ^ 402053594))).getMethod(C0441.m1559040F040F040F("\u001a\"\u0018(,\u001f\u001f\u000e\"\u001f+4*/(", (char) (C0418.m1516046D046D046D() ^ 1672317575), (char) (C0418.m1516046D046D046D() ^ 1672317494)), new Class[0]).invoke(null, new Object[0])).longValue() - j);
            Intrinsics.checkExpressionValueIsNotNull(erVar, C0441.m1559040F040F040F("\u007fsptv\u0005", (char) (C0421.m1523046D046D046D046D() ^ (-2116079619)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
            OpeningStatus openingStatus = bleSessionReport.getOpeningStatus();
            Intrinsics.checkExpressionValueIsNotNull(openingStatus, C0441.m1559040F040F040F("obqrippUiuuy|7y{q{w}wd\u0007t\t\u000b\n", (char) (C0420.m1522046D046D() ^ 831682984), (char) (C0419.m1520046D046D046D() ^ 402053586)));
            OpeningType openingType = openingRequest.openingType();
            Intrinsics.checkExpressionValueIsNotNull(openingType, C0441.m1557040F040F040F040F("\u0003\u0003v~x|t^p{~mzz3ssgoimeQuk_!!", (char) (C0419.m1520046D046D046D() ^ 402053534), (char) (C0421.m1523046D046D046D046D() ^ (-2116079741)), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
            m547042A042A(erVar, openingStatus, bleSessionReport, openingType, enumC0062M544042A042A042A, seconds);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: Ъ042AЪ042AЪЪ042A, reason: contains not printable characters */
    public final void m549042A042A042A() {
        m542042A042A042A042A(EnumC0302.f960042F042F042F);
    }

    /* JADX INFO: renamed from: ЪЪ042A042AЪЪ042A, reason: contains not printable characters */
    public final void m550042A042A042A() {
        m542042A042A042A042A(EnumC0302.f956042F042F042F042F);
    }

    /* JADX INFO: renamed from: ЪЪЪЪ042AЪ042A, reason: contains not printable characters */
    public final void m551042A042A() {
        this.f363044704470447.mo116204710471(InterfaceC0309.EnumC0310.f99304690469);
        this.f363044704470447.mo116204710471(InterfaceC0309.EnumC0310.f981046904690469);
    }
}
