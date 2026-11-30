package mp;

import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kp.AnalyticsProduct;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0004\u001d\u001f !B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lmp/w;", "Ljp/a;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;Lcom/disney/wdpro/analytics/k;)V", "Ljava/util/HashMap;", StringUtils.EMPTY, "Lkotlin/collections/HashMap;", "e", "()Ljava/util/HashMap;", "Lmp/w$c;", "params", StringUtils.EMPTY, "h", "(Lmp/w$c;)V", "f", "()V", "Lmp/w$b;", "g", "(Lmp/w$b;)V", "Lmp/w$d;", "j", "(Lmp/w$d;)V", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "b", "d", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b analyticsUtils;

    @NotNull
    private final String tag;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lmp/w$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Upcoming", "Past", "Cancelled", "Refunded", "Inactive", "Expired", "Other", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        Upcoming,
        Past,
        Cancelled,
        Refunded,
        Inactive,
        Expired,
        Other;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: mp.w$b, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lmp/w$b;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", "confirmationNumber", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackPrepareMyOrderActionParams {
        public static final int $stable = 8;

        @NotNull
        private final String confirmationNumber;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public TrackPrepareMyOrderActionParams(@NotNull String str, @NotNull String str2, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(str2, "confirmationNumber");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.confirmationNumber = str2;
            this.products = list;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        public final List<AnalyticsProduct> b() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackPrepareMyOrderActionParams)) {
                return false;
            }
            TrackPrepareMyOrderActionParams trackPrepareMyOrderActionParams = (TrackPrepareMyOrderActionParams) other;
            return Intrinsics.areEqual(this.restaurant, trackPrepareMyOrderActionParams.restaurant) && Intrinsics.areEqual(this.confirmationNumber, trackPrepareMyOrderActionParams.confirmationNumber) && Intrinsics.areEqual(this.products, trackPrepareMyOrderActionParams.products);
        }

        public int hashCode() {
            return (((this.restaurant.hashCode() * 31) + this.confirmationNumber.hashCode()) * 31) + this.products.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackPrepareMyOrderActionParams(restaurant=" + this.restaurant + ", confirmationNumber=" + this.confirmationNumber + ", products=" + this.products + ")";
        }
    }

    /* JADX INFO: renamed from: mp.w$c, reason: from toString */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lmp/w$c;", StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, "restaurants", StringUtils.EMPTY, "numberOfOrders", "numberOfActiveOrders", "<init>", "(Ljava/util/List;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "I", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackStateParams {
        public static final int $stable = 8;
        private final int numberOfActiveOrders;
        private final int numberOfOrders;

        @NotNull
        private final List<String> restaurants;

        public TrackStateParams(@NotNull List<String> list, int i, int i2) {
            Intrinsics.checkNotNullParameter(list, "restaurants");
            this.restaurants = list;
            this.numberOfOrders = i;
            this.numberOfActiveOrders = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getNumberOfActiveOrders() {
            return this.numberOfActiveOrders;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getNumberOfOrders() {
            return this.numberOfOrders;
        }

        @NotNull
        public final List<String> c() {
            return this.restaurants;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackStateParams)) {
                return false;
            }
            TrackStateParams trackStateParams = (TrackStateParams) other;
            return Intrinsics.areEqual(this.restaurants, trackStateParams.restaurants) && this.numberOfOrders == trackStateParams.numberOfOrders && this.numberOfActiveOrders == trackStateParams.numberOfActiveOrders;
        }

        public int hashCode() {
            return (((this.restaurants.hashCode() * 31) + Integer.hashCode(this.numberOfOrders)) * 31) + Integer.hashCode(this.numberOfActiveOrders);
        }

        @NotNull
        public String toString() {
            return "TrackStateParams(restaurants=" + this.restaurants + ", numberOfOrders=" + this.numberOfOrders + ", numberOfActiveOrders=" + this.numberOfActiveOrders + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Upcoming.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Past.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.Refunded.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.Inactive.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a.Expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[a.Other.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public w(@NotNull com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, @NotNull com.disney.wdpro.analytics.k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(bVar, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsUtils = bVar;
        String simpleName = Reflection.getOrCreateKotlinClass(w.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    private final HashMap<String, String> e() {
        return MapsKt.hashMapOf(new Pair[]{new Pair("link.category", "OPPMyOrders")});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(w wVar, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return wVar.analyticsUtils.s(str);
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void f() {
        b("OrderFood", e());
    }

    public final void g(@NotNull TrackPrepareMyOrderActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.analyticsUtils, params.b(), null, 2, null);
        HashMap<String, String> mapE = e();
        mapE.put("confirmation", params.getConfirmationNumber());
        mapE.put("page.detailname", params.getRestaurant());
        mapE.put("&&products", strC);
        b("PrepareMyOrder", this.analyticsUtils.t(mapE, SetsKt.setOf("&&products")));
    }

    public final void h(@NotNull TrackStateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strJoinToString$default = CollectionsKt.joinToString$default(params.c(), ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: mp.v
            public final Object invoke(Object obj) {
                return w.i(this.a, (String) obj);
            }
        }, 30, (Object) null);
        HashMap<String, String> map = new HashMap<>();
        map.put("orders.active", String.valueOf(params.getNumberOfActiveOrders()));
        map.put("orders.locations", strJoinToString$default);
        map.put("orders.total", String.valueOf(params.getNumberOfOrders()));
        c("tools/mobileorder/orders/list", this.analyticsUtils.t(map, SetsKt.setOf("orders.locations")));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j(@NotNull TrackViewOrderActionParams params) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        switch (e.$EnumSwitchMapping$0[params.getOrderStatus().ordinal()]) {
            case 1:
                str = "OrderTileUpcoming";
                break;
            case 2:
                str = "OrderTilePast";
                break;
            case 3:
                str = "OrderTileCancelled";
                break;
            case 4:
                str = "OrderTileRefunded";
                break;
            case 5:
                str = "OrderTileInactive";
                break;
            case 6:
                str = "OrderTileExpired";
                break;
            case 7:
                String otherOrderStatus = params.getOtherOrderStatus();
                if (otherOrderStatus == null) {
                    otherOrderStatus = "Unknown";
                }
                str = "OrderTile" + otherOrderStatus;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        b(this.analyticsUtils.r(str), e());
    }

    /* JADX INFO: renamed from: mp.w$d, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lmp/w$d;", StringUtils.EMPTY, "Lmp/w$a;", "orderStatus", StringUtils.EMPTY, "otherOrderStatus", "<init>", "(Lmp/w$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lmp/w$a;", "a", "()Lmp/w$a;", "Ljava/lang/String;", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackViewOrderActionParams {
        public static final int $stable = 0;

        @NotNull
        private final a orderStatus;

        @Nullable
        private final String otherOrderStatus;

        public TrackViewOrderActionParams(@NotNull a aVar, @Nullable String str) {
            Intrinsics.checkNotNullParameter(aVar, "orderStatus");
            this.orderStatus = aVar;
            this.otherOrderStatus = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getOrderStatus() {
            return this.orderStatus;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOtherOrderStatus() {
            return this.otherOrderStatus;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackViewOrderActionParams)) {
                return false;
            }
            TrackViewOrderActionParams trackViewOrderActionParams = (TrackViewOrderActionParams) other;
            return this.orderStatus == trackViewOrderActionParams.orderStatus && Intrinsics.areEqual(this.otherOrderStatus, trackViewOrderActionParams.otherOrderStatus);
        }

        public int hashCode() {
            int iHashCode = this.orderStatus.hashCode() * 31;
            String str = this.otherOrderStatus;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "TrackViewOrderActionParams(orderStatus=" + this.orderStatus + ", otherOrderStatus=" + this.otherOrderStatus + ")";
        }

        public /* synthetic */ TrackViewOrderActionParams(a aVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar, (i & 2) != 0 ? null : str);
        }
    }
}
