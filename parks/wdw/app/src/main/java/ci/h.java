package ci;

import ak.ia;
import ak.ua;
import androidx.coroutines.f0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, d2 = {"Lci/h;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "a", "()Ljava/util/Map;", ResidentOffersDataFactory.EMPTY_STRING, "b", "()Ljava/util/Set;", "currency", "c", "(Ljava/lang/String;)I", "Ljava/util/Map;", "currencyMap", "Ljava/util/Set;", "currencySet", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h {

    @NotNull
    public static final h a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Map<String, Integer> currencyMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Set<Integer> currencySet;

    static {
        h hVar = new h();
        a = hVar;
        currencyMap = hVar.a();
        currencySet = hVar.b();
    }

    private h() {
    }

    private final Map<String, Integer> a() {
        HashMap map = new HashMap();
        ia.a(971, map, "AFN", 978, "EUR");
        ia.a(8, map, "ALL", 12, "DZD");
        ia.a(840, map, "USD", 973, "AOA");
        ia.a(951, map, "XCD", 32, "ARS");
        ia.a(51, map, "AMD", 533, "AWG");
        ia.a(36, map, "AUD", 944, "AZN");
        ia.a(44, map, "BSD", 48, "BHD");
        ia.a(50, map, "BDT", 52, "BBD");
        ia.a(933, map, "BYN", 84, "BZD");
        ia.a(952, map, "XOF", 60, "BMD");
        ia.a(356, map, "INR", 64, "BTN");
        ia.a(68, map, "BOB", 984, "BOV");
        ia.a(977, map, "BAM", 72, "BWP");
        ia.a(578, map, "NOK", 986, "BRL");
        ia.a(96, map, "BND", 975, "BGN");
        ia.a(108, map, "BIF", 132, "CVE");
        ia.a(116, map, "KHR", 950, "XAF");
        ia.a(124, map, "CAD", 136, "KYD");
        ia.a(152, map, "CLP", 990, "CLF");
        ia.a(156, map, "CNY", 170, "COP");
        ia.a(970, map, "COU", 174, "KMF");
        ia.a(976, map, "CDF", 554, "NZD");
        ia.a(188, map, "CRC", 191, "HRK");
        ia.a(192, map, "CUP", 931, "CUC");
        ia.a(532, map, "ANG", 203, "CZK");
        ia.a(208, map, "DKK", 262, "DJF");
        ia.a(214, map, "DOP", 818, "EGP");
        ia.a(222, map, "SVC", 232, "ERN");
        ia.a(748, map, "SZL", 230, "ETB");
        ia.a(238, map, "FKP", 242, "FJD");
        ia.a(953, map, "XPF", 270, "GMD");
        ia.a(981, map, "GEL", 936, "GHS");
        ia.a(292, map, "GIP", 320, "GTQ");
        ia.a(826, map, "GBP", 324, "GNF");
        ia.a(328, map, "GYD", 332, "HTG");
        ia.a(340, map, "HNL", 344, "HKD");
        ia.a(348, map, "HUF", 352, "ISK");
        ia.a(360, map, "IDR", 960, "XDR");
        ia.a(364, map, "IRR", 368, "IQD");
        ia.a(376, map, "ILS", 388, "JMD");
        ia.a(392, map, "JPY", 400, "JOD");
        ia.a(398, map, "KZT", 404, "KES");
        ia.a(408, map, "KPW", 410, "KRW");
        ia.a(414, map, "KWD", 417, "KGS");
        ia.a(418, map, "LAK", 422, "LBP");
        ia.a(426, map, "LSL", 710, "ZAR");
        ia.a(430, map, "LRD", 434, "LYD");
        ia.a(756, map, "CHF", 446, "MOP");
        ia.a(807, map, "MKD", 969, "MGA");
        ia.a(454, map, "MWK", 458, "MYR");
        ia.a(462, map, "MVR", 929, "MRU");
        ia.a(480, map, "MUR", 965, "XUA");
        ia.a(484, map, "MXN", 979, "MXV");
        ia.a(498, map, "MDL", 496, "MNT");
        ia.a(504, map, "MAD", 943, "MZN");
        ia.a(104, map, "MMK", 516, "NAD");
        ia.a(524, map, "NPR", 558, "NIO");
        ia.a(566, map, "NGN", 512, "OMR");
        ia.a(586, map, "PKR", 590, "PAB");
        ia.a(598, map, "PGK", 600, "PYG");
        ia.a(604, map, "PEN", 608, "PHP");
        ia.a(985, map, "PLN", 634, "QAR");
        ia.a(946, map, "RON", 643, "RUB");
        ia.a(646, map, "RWF", 654, "SHP");
        ia.a(882, map, "WST", 930, "STN");
        ia.a(682, map, "SAR", 941, "RSD");
        ia.a(690, map, "SCR", 694, "SLL");
        ia.a(925, map, "SLE", 702, "SGD");
        ia.a(994, map, "XSU", 90, "SBD");
        ia.a(706, map, "SOS", 728, "SSP");
        ia.a(144, map, "LKR", 938, "SDG");
        ia.a(968, map, "SRD", 752, "SEK");
        ia.a(947, map, "CHE", 948, "CHW");
        ia.a(760, map, "SYP", 901, "TWD");
        ia.a(972, map, "TJS", 834, "TZS");
        ia.a(764, map, "THB", 776, "TOP");
        ia.a(780, map, "TTD", 788, "TND");
        ia.a(949, map, "TRY", 934, "TMT");
        ia.a(800, map, "UGX", 980, "UAH");
        ia.a(784, map, "AED", 997, "USN");
        ia.a(858, map, "UYU", 940, "UYI");
        ia.a(927, map, "UYW", 860, "UZS");
        ia.a(548, map, "VUV", 928, "VES");
        ia.a(926, map, "VED", 704, "VND");
        ia.a(886, map, "YER", 967, "ZMW");
        ia.a(932, map, "ZWL", 955, "XBA");
        ia.a(956, map, "XBB", 957, "XBC");
        ia.a(958, map, "XBD", 963, "XTS");
        ia.a(f0.MAX_BIND_PARAMETER_CNT, map, "XXX", 959, "XAU");
        ia.a(964, map, "XPD", 962, "XPT");
        map.put("XAG", 961);
        return map;
    }

    private final Set<Integer> b() {
        HashSet hashSet = new HashSet();
        ua.a(971, hashSet, 978, 8, 12);
        ua.a(840, hashSet, 973, 951, 32);
        ua.a(51, hashSet, 533, 36, 944);
        ua.a(44, hashSet, 48, 50, 52);
        ua.a(933, hashSet, 84, 952, 60);
        ua.a(356, hashSet, 64, 68, 984);
        ua.a(977, hashSet, 72, 578, 986);
        ua.a(96, hashSet, 975, 108, 132);
        ua.a(116, hashSet, 950, 124, 136);
        ua.a(152, hashSet, 990, 156, 170);
        ua.a(970, hashSet, 174, 976, 554);
        ua.a(188, hashSet, 191, 192, 931);
        ua.a(532, hashSet, 203, 208, 262);
        ua.a(214, hashSet, 818, 222, 232);
        ua.a(748, hashSet, 230, 238, 242);
        ua.a(953, hashSet, 270, 981, 936);
        ua.a(292, hashSet, 320, 826, 324);
        ua.a(328, hashSet, 332, 340, 344);
        ua.a(348, hashSet, 352, 360, 960);
        ua.a(364, hashSet, 368, 376, 388);
        ua.a(392, hashSet, 400, 398, 404);
        ua.a(408, hashSet, 410, 414, 417);
        ua.a(418, hashSet, 422, 426, 710);
        ua.a(430, hashSet, 434, 756, 446);
        ua.a(807, hashSet, 969, 454, 458);
        ua.a(462, hashSet, 929, 480, 965);
        ua.a(484, hashSet, 979, 498, 496);
        ua.a(504, hashSet, 943, 104, 516);
        ua.a(524, hashSet, 558, 566, 512);
        ua.a(586, hashSet, 590, 598, 600);
        ua.a(604, hashSet, 608, 985, 634);
        ua.a(946, hashSet, 643, 646, 654);
        ua.a(882, hashSet, 930, 682, 941);
        ua.a(690, hashSet, 694, 925, 702);
        ua.a(994, hashSet, 90, 706, 728);
        ua.a(144, hashSet, 938, 968, 752);
        ua.a(947, hashSet, 948, 760, 901);
        ua.a(972, hashSet, 834, 764, 776);
        ua.a(780, hashSet, 788, 949, 934);
        ua.a(800, hashSet, 980, 784, 997);
        ua.a(858, hashSet, 940, 927, 860);
        ua.a(548, hashSet, 928, 926, 704);
        ua.a(886, hashSet, 967, 932, 955);
        ua.a(956, hashSet, 957, 958, 963);
        ua.a(f0.MAX_BIND_PARAMETER_CNT, hashSet, 959, 964, 962);
        hashSet.add(961);
        return hashSet;
    }

    public final int c(@NotNull String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Integer num = currencyMap.get(currency);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
