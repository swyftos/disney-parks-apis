package com.disney.wdpro.facilityui.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b,\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, d2 = {"Lcom/disney/wdpro/facilityui/util/c;", "", "", "actionId", "formattedIdentifier", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getActionId", "()Ljava/lang/String;", "getFormattedIdentifier", "Companion", "a", "FIND_ON_MAP", "ORDER_FOOD", "FASTPASS", "VIEW_MENU", "VIEW_PHOTOS", "CALL_TO_BOOK", "BOOK_RESERVATION", "RESERVE_DINING", "WALKUP", "NEXT_BUS", "MEMORY_MAKER", "PLAY_APP", "VIEW_HUB", "AR_CAMERA", "BUY_TICKETS", "ADD_TO_MY_PLANS", "LINK_YOUR_PHOTOS", "EXTENDED_HOURS", "APP_MONETIZATION", "GET_DIRECTIONS", "SHOP_DISNEY", "FASTPASS_PLUS", "CAR_LOCATOR", "FIND_A_TABLE", "BUY_MERCHANDISE_ONLINE", "STAND_BY_PASS", "BUY_DISNEY_PREMIER", "QUEUE_STATUS", "BUY_DISNEY_PREMIER_PACKAGE", "VIRTUAL_QUEUE", "EXPEDITED_ACCESS", "JOIN_WALKUP", "EXPEDITED_ACCESS_PLUS", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCTAIdentifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CTAIdentifier.kt\ncom/disney/wdpro/facilityui/util/CTAIdentifier\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,98:1\n9098#2,2:99\n9359#2,4:101\n11705#2:105\n12052#2,3:106\n*S KotlinDebug\n*F\n+ 1 CTAIdentifier.kt\ncom/disney/wdpro/facilityui/util/CTAIdentifier\n*L\n55#1:99,2\n55#1:101,4\n63#1:105\n63#1:106,3\n*E\n"})
public enum c {
    FIND_ON_MAP("findonmap", "find-on-map"),
    ORDER_FOOD("orderfood", "order-food"),
    FASTPASS("fastpass", "fastpass"),
    VIEW_MENU("viewmenu", "view-menu"),
    VIEW_PHOTOS("viewphotos", "view-photos"),
    CALL_TO_BOOK("calltobook", "call-to-book"),
    BOOK_RESERVATION("bookreservation", "book-reservation"),
    RESERVE_DINING("reservedining", "reserve-dining"),
    WALKUP("walkup", "walkup"),
    NEXT_BUS("nextbus", "next-bus"),
    MEMORY_MAKER("memorymaker", "memory-maker"),
    PLAY_APP("playapp", "play-app"),
    VIEW_HUB("viewhub", "view-hub"),
    AR_CAMERA("arcamera", "ar-camera"),
    BUY_TICKETS("buytickets", "buy-tickets"),
    ADD_TO_MY_PLANS("addtomyplans", "add-to-my-plans"),
    LINK_YOUR_PHOTOS("linkyourphotos", "link-your-photos"),
    EXTENDED_HOURS("extendedhours", "extended-hours"),
    APP_MONETIZATION("appmonetization", "app-monetization"),
    GET_DIRECTIONS("getdirections", "get-directions"),
    SHOP_DISNEY("shopdisney", "shop-disney"),
    FASTPASS_PLUS("fastpassplus", "fastpass-plus"),
    CAR_LOCATOR("carlocator", "car-locator"),
    FIND_A_TABLE("findatable", "find-a-table"),
    BUY_MERCHANDISE_ONLINE("buymerchandiseonline", "buy-merchandise-online"),
    STAND_BY_PASS("standbypass", "stand-by-pass"),
    BUY_DISNEY_PREMIER("buydisneypremier", "buy-disney-premier"),
    QUEUE_STATUS("queuestatus", "queue-status"),
    BUY_DISNEY_PREMIER_PACKAGE("buydisneypremierpackage", "buy-disney-premier-package"),
    VIRTUAL_QUEUE("virtualqueue", "virtual-queue"),
    EXPEDITED_ACCESS("expeditedaccess", "expedited-access"),
    JOIN_WALKUP("joinwalkup", "walkup"),
    EXPEDITED_ACCESS_PLUS("expeditedaccessplus", "expedited-access");


    @NotNull
    public static final String ALL_CTAS = "all-ctas";

    @NotNull
    private final String actionId;

    @NotNull
    private final String formattedIdentifier;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<Map<String, c>> map$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.util.a
        public final Object invoke() {
            return c.map_delegate$lambda$0();
        }
    });

    @NotNull
    private static final Lazy<Set<String>> allFormattedIdentifiers$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.util.b
        public final Object invoke() {
            return c.allFormattedIdentifiers_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.util.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R'\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R'\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facilityui/util/c$a;", "", "<init>", "()V", "", "actionId", "Lcom/disney/wdpro/facilityui/util/c;", "c", "(Ljava/lang/String;)Lcom/disney/wdpro/facilityui/util/c;", "id", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "allCtas", "", "f", "(Ljava/util/Set;)Z", "", "hideCtasDeeplinkList", "a", "(Ljava/util/List;)Ljava/util/Set;", "", "map$delegate", "Lkotlin/Lazy;", "e", "()Ljava/util/Map;", "map", "allFormattedIdentifiers$delegate", "d", "()Ljava/util/Set;", "getAllFormattedIdentifiers$annotations", "allFormattedIdentifiers", "ALL_CTAS", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCTAIdentifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CTAIdentifier.kt\ncom/disney/wdpro/facilityui/util/CTAIdentifier$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,98:1\n14060#2,2:99\n*S KotlinDebug\n*F\n+ 1 CTAIdentifier.kt\ncom/disney/wdpro/facilityui/util/CTAIdentifier$Companion\n*L\n84#1:99,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map<String, c> e() {
            return (Map) c.map$delegate.getValue();
        }

        @JvmStatic
        @NotNull
        public final Set<String> a(@Nullable List<String> hideCtasDeeplinkList) {
            Set set;
            if (hideCtasDeeplinkList == null || (set = CollectionsKt.toSet(hideCtasDeeplinkList)) == null) {
                return SetsKt.emptySet();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (c cVar : c.values()) {
                if (set.contains(cVar.getFormattedIdentifier())) {
                    linkedHashSet.add(cVar.getFormattedIdentifier());
                    linkedHashSet.add(cVar.getActionId());
                }
            }
            if (set.contains(c.ALL_CTAS)) {
                linkedHashSet.add(c.ALL_CTAS);
            }
            return linkedHashSet;
        }

        @JvmStatic
        @NotNull
        public final String b(@NotNull String id) {
            String formattedIdentifier;
            Intrinsics.checkNotNullParameter(id, "id");
            Map<String, c> mapE = e();
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String lowerCase = id.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            c cVar = mapE.get(lowerCase);
            return (cVar == null || (formattedIdentifier = cVar.getFormattedIdentifier()) == null) ? id : formattedIdentifier;
        }

        @JvmStatic
        @Nullable
        public final c c(@NotNull String actionId) {
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Map<String, c> mapE = e();
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String lowerCase = actionId.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return mapE.get(lowerCase);
        }

        @NotNull
        public final Set<String> d() {
            return (Set) c.allFormattedIdentifiers$delegate.getValue();
        }

        @JvmStatic
        public final boolean f(@NotNull Set<String> allCtas) {
            Intrinsics.checkNotNullParameter(allCtas, "allCtas");
            return allCtas.contains(c.ALL_CTAS);
        }

        private Companion() {
        }
    }

    c(String str, String str2) {
        this.actionId = str;
        this.formattedIdentifier = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set allFormattedIdentifiers_delegate$lambda$0() {
        c[] cVarArrValues = values();
        ArrayList arrayList = new ArrayList(cVarArrValues.length);
        for (c cVar : cVarArrValues) {
            arrayList.add(cVar.formattedIdentifier);
        }
        return CollectionsKt.toSet(arrayList);
    }

    @JvmStatic
    @NotNull
    public static final Set<String> formatCTAsIdentifier(@Nullable List<String> list) {
        return INSTANCE.a(list);
    }

    @JvmStatic
    @NotNull
    public static final String formatIdentifier(@NotNull String str) {
        return INSTANCE.b(str);
    }

    @JvmStatic
    @Nullable
    public static final c fromActionId(@NotNull String str) {
        return INSTANCE.c(str);
    }

    @NotNull
    public static final Set<String> getAllFormattedIdentifiers() {
        return INSTANCE.d();
    }

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map map_delegate$lambda$0() {
        c[] cVarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(cVarArrValues.length), 16));
        for (c cVar : cVarArrValues) {
            linkedHashMap.put(cVar.actionId, cVar);
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final boolean shouldHideAllCTAs(@NotNull Set<String> set) {
        return INSTANCE.f(set);
    }

    @NotNull
    public final String getActionId() {
        return this.actionId;
    }

    @NotNull
    public final String getFormattedIdentifier() {
        return this.formattedIdentifier;
    }
}
