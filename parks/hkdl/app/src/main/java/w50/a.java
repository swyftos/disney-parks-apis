package w50;

import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import i50.ItineraryItem;
import i50.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lw50/a;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Ly50/b;", "myDayState", "", "K", "(Ly50/b;)V", "", NewRelicUtils.ATTRIBUTE_ITINERARY_ID, "", "notify", "O", "(Ljava/lang/String;Z)V", "oldItineraryItemId", "Li50/p;", "newItineraryItem", "N", "(Ljava/lang/String;Li50/p;)V", "itineraryItemId", "L", "(Ljava/lang/String;)V", "M", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "(Ljava/lang/String;)Li50/p;", "P", "()V", "Li50/l;", "currentItinerary", "Li50/l;", "I", "()Li50/l;", "setCurrentItinerary$recommender_lib_release", "(Li50/l;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1981:1\n1563#2:1982\n1634#2,3:1983\n1869#2,2:1987\n774#2:1989\n865#2,2:1990\n1573#2:1992\n1604#2,4:1993\n774#2:1997\n865#2,2:1998\n1878#2,3:2000\n360#2,7:2003\n388#2,7:2010\n1573#2:2017\n1604#2,4:2018\n1573#2:2022\n1604#2,4:2023\n1869#2,2:2027\n1869#2,2:2029\n1491#2:2031\n1516#2,3:2032\n1519#2,3:2042\n1878#2,3:2046\n774#2:2050\n865#2,2:2051\n1563#2:2053\n1634#2,3:2054\n1563#2:2057\n1634#2,3:2058\n1617#2,9:2061\n1869#2:2070\n1870#2:2072\n1626#2:2073\n1563#2:2074\n1634#2,3:2075\n1563#2:2078\n1634#2,3:2079\n1869#2,2:2082\n1869#2,2:2084\n1869#2,2:2086\n1869#2,2:2088\n774#2:2090\n865#2,2:2091\n1617#2,9:2093\n1869#2:2102\n1870#2:2104\n1626#2:2105\n1617#2,9:2106\n1869#2:2115\n1870#2:2117\n1626#2:2118\n1869#2,2:2119\n774#2:2121\n865#2,2:2122\n295#2,2:2124\n295#2,2:2126\n774#2:2128\n865#2,2:2129\n1878#2,2:2131\n1878#2,3:2133\n1563#2:2136\n1634#2,3:2137\n1880#2:2140\n1878#2,3:2141\n1878#2,3:2144\n1878#2,3:2147\n1878#2,3:2150\n774#2:2153\n865#2,2:2154\n774#2:2156\n865#2,2:2157\n774#2:2159\n865#2,2:2160\n295#2,2:2162\n295#2,2:2164\n1878#2,3:2166\n1869#2,2:2169\n1#3:1986\n1#3:2071\n1#3:2103\n1#3:2116\n382#4,7:2035\n216#5:2045\n217#5:2049\n*S KotlinDebug\n*F\n+ 1 ItineraryAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter\n*L\n379#1:1982\n379#1:1983,3\n491#1:1987,2\n520#1:1989\n520#1:1990,2\n525#1:1992\n525#1:1993,4\n526#1:1997\n526#1:1998,2\n527#1:2000,3\n571#1:2003,7\n584#1:2010,7\n592#1:2017\n592#1:2018,4\n619#1:2022\n619#1:2023,4\n649#1:2027,2\n675#1:2029,2\n734#1:2031\n734#1:2032,3\n734#1:2042,3\n738#1:2046,3\n864#1:2050\n864#1:2051,2\n866#1:2053\n866#1:2054,3\n873#1:2057\n873#1:2058,3\n893#1:2061,9\n893#1:2070\n893#1:2072\n893#1:2073\n903#1:2074\n903#1:2075,3\n904#1:2078\n904#1:2079,3\n938#1:2082,2\n969#1:2084,2\n1176#1:2086,2\n1186#1:2088,2\n1230#1:2090\n1230#1:2091,2\n1233#1:2093,9\n1233#1:2102\n1233#1:2104\n1233#1:2105\n1235#1:2106,9\n1235#1:2115\n1235#1:2117\n1235#1:2118\n1281#1:2119,2\n1328#1:2121\n1328#1:2122,2\n1357#1:2124,2\n1374#1:2126,2\n1385#1:2128\n1385#1:2129,2\n1390#1:2131,2\n1415#1:2133,3\n1470#1:2136\n1470#1:2137,3\n1390#1:2140\n1681#1:2141,3\n1690#1:2144,3\n1701#1:2147,3\n1717#1:2150,3\n1824#1:2153\n1824#1:2154,2\n1845#1:2156\n1845#1:2157,2\n1893#1:2159\n1893#1:2160,2\n1907#1:2162,2\n1911#1:2164,2\n1920#1:2166,3\n1198#1:2169,2\n893#1:2071\n1233#1:2103\n1235#1:2116\n734#1:2035,7\n736#1:2045\n736#1:2049\n*E\n"})
public final class a extends MABaseDiffUtilAdapter {
    public final l I() {
        throw null;
    }

    public final ItineraryItem J(String itineraryId) {
        throw null;
    }

    public final void K(y50.b myDayState) {
        throw null;
    }

    public final void L(String itineraryItemId) {
        throw null;
    }

    public final Object M(String str, Continuation<? super Unit> continuation) {
        throw null;
    }

    public final void N(String oldItineraryItemId, ItineraryItem newItineraryItem) {
        throw null;
    }

    public final void O(String itineraryId, boolean notify) {
        throw null;
    }

    public final void P() {
        throw null;
    }
}
