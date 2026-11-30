package s9;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.util.ProfileUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import i50.GuestName;
import i50.ItineraryItem;
import i50.LinkedGuest;
import i50.m;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import s40.a;
import x40.d;
import x40.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Ly40/i;", "", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y40.i$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010&\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010'\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010$R\u0014\u0010(\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010$¨\u0006)"}, d2 = {"Ly40/i$a;", "", "<init>", "()V", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryEntities", "Lx40/e;", "recommenderThemer", "", "ownerSwid", "Li50/m;", "e", "(Ljava/util/List;Lx40/e;Ljava/lang/String;)Ljava/util/List;", "Li50/p;", "itineraryItem", "Lcom/disney/wdpro/commons/x;", "time", "b", "(Li50/p;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "Ly40/l;", "a", "(Li50/p;)Ly40/l;", VirtualQueueConstants.PARK_ID_PARAM, "Ls40/a;", "facilityManager", "", "d", "(Ljava/lang/String;Ls40/a;Lcom/disney/wdpro/commons/x;)Z", "Ljava/util/Date;", APIConstants.UrlParams.DATE, "Lkotlin/Pair;", "", "c", "(Ls40/a;Ljava/util/Date;Ljava/lang/String;)Lkotlin/Pair;", "OLCI_ELIGIBLE", "Ljava/lang/String;", VirtualQueueConstants.JOIN_DEEPLINK_MULTIPLE, "NOW", "EXPIRED", "RELEASED", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecommenderItineraryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderItineraryUtils.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderItineraryUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1985:1\n774#2:1986\n865#2,2:1987\n1869#2:1989\n1761#2,3:1990\n1563#2:1993\n1634#2,3:1994\n1563#2:1999\n1634#2,3:2000\n1870#2:2005\n3301#2,10:2006\n1869#2,2:2016\n3301#2,10:2018\n1869#2,2:2028\n1374#2:2030\n1460#2,5:2031\n774#2:2036\n865#2,2:2037\n1669#2,8:2039\n1563#2:2047\n1634#2,3:2048\n774#2:2051\n865#2,2:2052\n388#2,7:2054\n388#2,7:2061\n774#2:2068\n865#2,2:2069\n774#2:2071\n865#2,2:2072\n388#2,7:2074\n295#2:2081\n296#2:2084\n1869#2:2085\n1563#2:2086\n1634#2,3:2087\n1870#2:2090\n1869#2:2091\n295#2,2:2092\n1870#2:2095\n295#2,2:2096\n774#2:2098\n865#2,2:2099\n1504#2:2101\n1534#2,3:2102\n1537#2,3:2112\n1252#2,2:2116\n1068#2:2118\n1056#2:2119\n1255#2:2120\n1761#2,3:2121\n1761#2,3:2124\n37#3,2:1997\n37#3,2:2003\n12970#4,2:2082\n1#5:2094\n382#6,7:2105\n413#6:2115\n*S KotlinDebug\n*F\n+ 1 RecommenderItineraryUtils.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderItineraryUtils$Companion\n*L\n120#1:1986\n120#1:1987,2\n121#1:1989\n292#1:1990,3\n335#1:1993\n335#1:1994,3\n393#1:1999\n393#1:2000,3\n121#1:2005\n421#1:2006,10\n427#1:2016,2\n443#1:2018,10\n446#1:2028,2\n478#1:2030\n478#1:2031,5\n479#1:2036\n479#1:2037,2\n480#1:2039,8\n481#1:2047\n481#1:2048,3\n674#1:2051\n674#1:2052,2\n680#1:2054,7\n690#1:2061,7\n695#1:2068\n695#1:2069,2\n713#1:2071\n713#1:2072,2\n719#1:2074,7\n1014#1:2081\n1014#1:2084\n1168#1:2085\n1176#1:2086\n1176#1:2087,3\n1168#1:2090\n1189#1:2091\n1396#1:2092,2\n1189#1:2095\n1875#1:2096,2\n1884#1:2098\n1884#1:2099,2\n1885#1:2101\n1885#1:2102,3\n1885#1:2112,3\n1903#1:2116,2\n1904#1:2118\n1905#1:2119\n1903#1:2120\n1917#1:2121,3\n1926#1:2124,3\n335#1:1997,2\n393#1:2003,2\n1015#1:2082,2\n1885#1:2105,7\n1903#1:2115\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a(ItineraryItem itineraryItem) {
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            if (itineraryItem.getItemType() != ItineraryItem.b.VQ) {
                return null;
            }
            itineraryItem.e();
            itineraryItem.d();
            itineraryItem.e();
            return Intrinsics.areEqual(itineraryItem.getMultipleQueuesUpcoming(), Boolean.TRUE) ? l.UpcomingMultiple : l.OpenMultiple;
        }

        public final String b(ItineraryItem itineraryItem, x time) {
            String str;
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            Intrinsics.checkNotNullParameter(time, "time");
            String str2 = new SimpleDateFormat(ProfileUtils.BIRTH_DATE_FORMAT, Locale.getDefault()).format(time.h().getTime());
            itineraryItem.d();
            itineraryItem.d();
            l lVarA = a(itineraryItem);
            if (lVarA == l.Expired) {
                str = "expired";
            } else {
                str = lVarA == l.Released ? "released" : "now";
            }
            return str2 + Constants.SEMICOLON_STRING + "multiple" + Constants.SEMICOLON_STRING + str;
        }

        public final Pair<Long, Long> c(a facilityManager, Date date, String parkId) {
            Object next;
            Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
            Intrinsics.checkNotNullParameter(date, APIConstants.UrlParams.DATE);
            Intrinsics.checkNotNullParameter(parkId, VirtualQueueConstants.PARK_ID_PARAM);
            Iterator<T> it = facilityManager.a(date).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Schedule schedule = (Schedule) next;
                if (schedule.getType() == Schedule.ScheduleType.OPERATING) {
                    String facilityId = schedule.getFacilityId();
                    Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                    if (StringsKt.contains$default(facilityId, parkId, false, 2, (Object) null)) {
                        break;
                    }
                }
            }
            Schedule schedule2 = (Schedule) next;
            if (schedule2 != null) {
                return new Pair<>(Long.valueOf(schedule2.getStartDate()), Long.valueOf(schedule2.getEndDate()));
            }
            return null;
        }

        public final boolean d(String parkId, a facilityManager, x time) {
            Intrinsics.checkNotNullParameter(parkId, VirtualQueueConstants.PARK_ID_PARAM);
            Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
            Intrinsics.checkNotNullParameter(time, "time");
            Calendar calendarH = time.h();
            calendarH.setTimeZone(time.t());
            Date time2 = calendarH.getTime();
            Intrinsics.checkNotNull(time2);
            Pair<Long, Long> pairC = c(facilityManager, time2, StringsKt.substringBefore$default(parkId, ";entityType=", (String) null, 2, (Object) null));
            Date date = pairC != null ? new Date(((Number) pairC.getFirst()).longValue()) : null;
            if (date != null) {
                return date.after(time2);
            }
            return false;
        }

        public final List<m> e(List<com.disney.wdpro.service.model.itinerary.ItineraryItem> itineraryEntities, e recommenderThemer, String ownerSwid) {
            Intrinsics.checkNotNullParameter(itineraryEntities, "itineraryEntities");
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = itineraryEntities.iterator();
            while (it.hasNext()) {
                List<Guest> guests = ((com.disney.wdpro.service.model.itinerary.ItineraryItem) it.next()).getGuests();
                Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
                CollectionsKt.addAll(arrayList, guests);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                Guest guest = (Guest) obj;
                String xid = guest.getXid();
                if (xid == null) {
                    xid = guest.getSwid();
                }
                if (xid != null) {
                    arrayList2.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList<Guest> arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                Guest guest2 = (Guest) obj2;
                String xid2 = guest2.getXid();
                if (xid2 == null) {
                    xid2 = guest2.getSwid();
                }
                if (hashSet.add(xid2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (Guest guest3 : arrayList3) {
                String xid3 = guest3.getXid();
                if (xid3 == null) {
                    xid3 = guest3.getSwid();
                }
                String str = xid3;
                String firstName = guest3.getFirstName();
                if (firstName == null) {
                    firstName = "";
                }
                String lastName = guest3.getLastName();
                String str2 = lastName != null ? lastName : "";
                String str3 = firstName + " " + str2;
                int age = guest3.getAge();
                if (age == 0) {
                    d dVar = d.BackgroundBackgroundImageUrl;
                    throw null;
                }
                if (1 > age || age >= 18) {
                    d dVar2 = d.BackgroundBackgroundImageUrl;
                    throw null;
                }
                String strValueOf = String.valueOf(guest3.getAge());
                Intrinsics.checkNotNull(str);
                arrayList4.add(new LinkedGuest(str, new GuestName(firstName, str2, str3), null, Boolean.valueOf(Intrinsics.areEqual(guest3.getSwid(), ownerSwid)), false, strValueOf, null, null, null, null, 980, null));
            }
            return CollectionsKt.toMutableList(arrayList4);
        }

        private Companion() {
        }
    }
}
