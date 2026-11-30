package mp;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kp.AnalyticsDiscount;
import kp.AnalyticsDiscountSummary;
import kp.AnalyticsPayment;
import kp.AnalyticsProduct;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0005,-.\r*B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020#¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u001a\u0010(\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lmp/f;", "Ljp/a;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Llp/a;", "inventoryCheckAnalytics", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "utils", "<init>", "(Lcom/disney/wdpro/analytics/k;Llp/a;Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;)V", "Ljava/util/HashMap;", StringUtils.EMPTY, "Lkotlin/collections/HashMap;", "e", "()Ljava/util/HashMap;", "Llp/a$b;", "params", StringUtils.EMPTY, "l", "(Llp/a$b;)V", "Lmp/f$c;", "h", "(Lmp/f$c;)V", "Lmp/f$d;", "i", "(Lmp/f$d;)V", "Llp/a$a;", "k", "(Llp/a$a;)V", "Lmp/f$b;", "g", "(Lmp/f$b;)V", "Lmp/f$e;", "m", "(Lmp/f$e;)V", "Lmp/f$a;", "f", "(Lmp/f$a;)V", "Llp/a;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "d", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final lp.a inventoryCheckAnalytics;

    @NotNull
    private final String tag;

    @NotNull
    private final com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b utils;

    /* JADX INFO: renamed from: mp.f$a, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lmp/f$a;", StringUtils.EMPTY, StringUtils.EMPTY, "paymentMethod", StringUtils.EMPTY, "context", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionPaymentUnsuccessfulParams {
        public static final int $stable = 8;

        @NotNull
        private final Map<String, String> context;

        @NotNull
        private final String paymentMethod;

        public TrackActionPaymentUnsuccessfulParams(@NotNull String str, @NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(str, "paymentMethod");
            Intrinsics.checkNotNullParameter(map, "context");
            this.paymentMethod = str;
            this.context = map;
        }

        @NotNull
        public final Map<String, String> a() {
            return this.context;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPaymentMethod() {
            return this.paymentMethod;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionPaymentUnsuccessfulParams)) {
                return false;
            }
            TrackActionPaymentUnsuccessfulParams trackActionPaymentUnsuccessfulParams = (TrackActionPaymentUnsuccessfulParams) other;
            return Intrinsics.areEqual(this.paymentMethod, trackActionPaymentUnsuccessfulParams.paymentMethod) && Intrinsics.areEqual(this.context, trackActionPaymentUnsuccessfulParams.context);
        }

        public int hashCode() {
            return (this.paymentMethod.hashCode() * 31) + this.context.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionPaymentUnsuccessfulParams(paymentMethod=" + this.paymentMethod + ", context=" + this.context + ")";
        }
    }

    /* JADX INFO: renamed from: mp.f$b, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lmp/f$b;", StringUtils.EMPTY, StringUtils.EMPTY, "park", "restaurant", StringUtils.EMPTY, "numberOfItems", StringUtils.EMPTY, "Lkp/d;", "products", "oneSourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "e", "I", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackPurchaseActionParams {
        public static final int $stable = 8;
        private final int numberOfItems;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String park;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public TrackPurchaseActionParams(@NotNull String str, @NotNull String str2, int i, @NotNull List<AnalyticsProduct> list, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "park");
            Intrinsics.checkNotNullParameter(str2, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            Intrinsics.checkNotNullParameter(str3, "oneSourceId");
            this.park = str;
            this.restaurant = str2;
            this.numberOfItems = i;
            this.products = list;
            this.oneSourceId = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getNumberOfItems() {
            return this.numberOfItems;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPark() {
            return this.park;
        }

        @NotNull
        public final List<AnalyticsProduct> d() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackPurchaseActionParams)) {
                return false;
            }
            TrackPurchaseActionParams trackPurchaseActionParams = (TrackPurchaseActionParams) other;
            return Intrinsics.areEqual(this.park, trackPurchaseActionParams.park) && Intrinsics.areEqual(this.restaurant, trackPurchaseActionParams.restaurant) && this.numberOfItems == trackPurchaseActionParams.numberOfItems && Intrinsics.areEqual(this.products, trackPurchaseActionParams.products) && Intrinsics.areEqual(this.oneSourceId, trackPurchaseActionParams.oneSourceId);
        }

        public int hashCode() {
            return (((((((this.park.hashCode() * 31) + this.restaurant.hashCode()) * 31) + Integer.hashCode(this.numberOfItems)) * 31) + this.products.hashCode()) * 31) + this.oneSourceId.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackPurchaseActionParams(park=" + this.park + ", restaurant=" + this.restaurant + ", numberOfItems=" + this.numberOfItems + ", products=" + this.products + ", oneSourceId=" + this.oneSourceId + ")";
        }
    }

    /* JADX INFO: renamed from: mp.f$c, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Lmp/f$c;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", "oneSourceId", StringUtils.EMPTY, "numberOfItems", StringUtils.EMPTY, "Lkp/d;", "products", "alertMessage", "alertTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "d", "I", "c", "Ljava/util/List;", "e", "()Ljava/util/List;", "a", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackStateParams {
        public static final int $stable = 8;

        @Nullable
        private final String alertMessage;

        @Nullable
        private final String alertTitle;
        private final int numberOfItems;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public TrackStateParams(@NotNull String str, @NotNull String str2, int i, @NotNull List<AnalyticsProduct> list, @Nullable String str3, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.oneSourceId = str2;
            this.numberOfItems = i;
            this.products = list;
            this.alertMessage = str3;
            this.alertTitle = str4;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAlertTitle() {
            return this.alertTitle;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getNumberOfItems() {
            return this.numberOfItems;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        public final List<AnalyticsProduct> e() {
            return this.products;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackStateParams)) {
                return false;
            }
            TrackStateParams trackStateParams = (TrackStateParams) other;
            return Intrinsics.areEqual(this.restaurant, trackStateParams.restaurant) && Intrinsics.areEqual(this.oneSourceId, trackStateParams.oneSourceId) && this.numberOfItems == trackStateParams.numberOfItems && Intrinsics.areEqual(this.products, trackStateParams.products) && Intrinsics.areEqual(this.alertMessage, trackStateParams.alertMessage) && Intrinsics.areEqual(this.alertTitle, trackStateParams.alertTitle);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }

        public int hashCode() {
            int iHashCode = ((((((this.restaurant.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + Integer.hashCode(this.numberOfItems)) * 31) + this.products.hashCode()) * 31;
            String str = this.alertMessage;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.alertTitle;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackStateParams(restaurant=" + this.restaurant + ", oneSourceId=" + this.oneSourceId + ", numberOfItems=" + this.numberOfItems + ", products=" + this.products + ", alertMessage=" + this.alertMessage + ", alertTitle=" + this.alertTitle + ")";
        }
    }

    /* JADX INFO: renamed from: mp.f$d, reason: from toString */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b'\u0010&R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b(\u0010&R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b,\u0010\u0015¨\u0006-"}, d2 = {"Lmp/f$d;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", "oneSourceId", "confirmationNumber", "Lin0/g;", "arrivalWindowStartTime", StringUtils.EMPTY, "Lkp/d;", "products", "Lkp/c;", "payments", "Lkp/a;", "discounts", "Lkp/b;", "discountSummary", "affiliations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin0/g;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkp/b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "i", "f", "c", "Lin0/g;", "b", "()Lin0/g;", "Ljava/util/List;", "h", "()Ljava/util/List;", "g", "e", "Lkp/b;", "d", "()Lkp/b;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackSuccessfulOrderStateParams {
        public static final int $stable = 8;

        @NotNull
        private final String affiliations;

        @NotNull
        private final in0.g arrivalWindowStartTime;

        @NotNull
        private final String confirmationNumber;

        @NotNull
        private final AnalyticsDiscountSummary discountSummary;

        @NotNull
        private final List<AnalyticsDiscount> discounts;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final List<AnalyticsPayment> payments;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public TrackSuccessfulOrderStateParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull in0.g gVar, @NotNull List<AnalyticsProduct> list, @NotNull List<AnalyticsPayment> list2, @NotNull List<AnalyticsDiscount> list3, @NotNull AnalyticsDiscountSummary analyticsDiscountSummary, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(str3, "confirmationNumber");
            Intrinsics.checkNotNullParameter(gVar, "arrivalWindowStartTime");
            Intrinsics.checkNotNullParameter(list, "products");
            Intrinsics.checkNotNullParameter(list2, "payments");
            Intrinsics.checkNotNullParameter(list3, "discounts");
            Intrinsics.checkNotNullParameter(analyticsDiscountSummary, "discountSummary");
            Intrinsics.checkNotNullParameter(str4, "affiliations");
            this.restaurant = str;
            this.oneSourceId = str2;
            this.confirmationNumber = str3;
            this.arrivalWindowStartTime = gVar;
            this.products = list;
            this.payments = list2;
            this.discounts = list3;
            this.discountSummary = analyticsDiscountSummary;
            this.affiliations = str4;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAffiliations() {
            return this.affiliations;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final in0.g getArrivalWindowStartTime() {
            return this.arrivalWindowStartTime;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final AnalyticsDiscountSummary getDiscountSummary() {
            return this.discountSummary;
        }

        @NotNull
        public final List<AnalyticsDiscount> e() {
            return this.discounts;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackSuccessfulOrderStateParams)) {
                return false;
            }
            TrackSuccessfulOrderStateParams trackSuccessfulOrderStateParams = (TrackSuccessfulOrderStateParams) other;
            return Intrinsics.areEqual(this.restaurant, trackSuccessfulOrderStateParams.restaurant) && Intrinsics.areEqual(this.oneSourceId, trackSuccessfulOrderStateParams.oneSourceId) && Intrinsics.areEqual(this.confirmationNumber, trackSuccessfulOrderStateParams.confirmationNumber) && Intrinsics.areEqual(this.arrivalWindowStartTime, trackSuccessfulOrderStateParams.arrivalWindowStartTime) && Intrinsics.areEqual(this.products, trackSuccessfulOrderStateParams.products) && Intrinsics.areEqual(this.payments, trackSuccessfulOrderStateParams.payments) && Intrinsics.areEqual(this.discounts, trackSuccessfulOrderStateParams.discounts) && Intrinsics.areEqual(this.discountSummary, trackSuccessfulOrderStateParams.discountSummary) && Intrinsics.areEqual(this.affiliations, trackSuccessfulOrderStateParams.affiliations);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        public final List<AnalyticsPayment> g() {
            return this.payments;
        }

        @NotNull
        public final List<AnalyticsProduct> h() {
            return this.products;
        }

        public int hashCode() {
            return (((((((((((((((this.restaurant.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + this.arrivalWindowStartTime.hashCode()) * 31) + this.products.hashCode()) * 31) + this.payments.hashCode()) * 31) + this.discounts.hashCode()) * 31) + this.discountSummary.hashCode()) * 31) + this.affiliations.hashCode();
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }

        @NotNull
        public String toString() {
            return "TrackSuccessfulOrderStateParams(restaurant=" + this.restaurant + ", oneSourceId=" + this.oneSourceId + ", confirmationNumber=" + this.confirmationNumber + ", arrivalWindowStartTime=" + this.arrivalWindowStartTime + ", products=" + this.products + ", payments=" + this.payments + ", discounts=" + this.discounts + ", discountSummary=" + this.discountSummary + ", affiliations=" + this.affiliations + ")";
        }
    }

    /* JADX INFO: renamed from: mp.f$e, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lmp/f$e;", StringUtils.EMPTY, StringUtils.EMPTY, "promoUuid", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ViewOfferDetailsActionParams {
        public static final int $stable = 0;

        @NotNull
        private final String promoUuid;

        public ViewOfferDetailsActionParams(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "promoUuid");
            this.promoUuid = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPromoUuid() {
            return this.promoUuid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewOfferDetailsActionParams) && Intrinsics.areEqual(this.promoUuid, ((ViewOfferDetailsActionParams) other).promoUuid);
        }

        public int hashCode() {
            return this.promoUuid.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewOfferDetailsActionParams(promoUuid=" + this.promoUuid + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public f(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull lp.a aVar, @NotNull com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar, "inventoryCheckAnalytics");
        Intrinsics.checkNotNullParameter(bVar, "utils");
        this.inventoryCheckAnalytics = aVar;
        this.utils = bVar;
        String simpleName = Reflection.getOrCreateKotlinClass(f.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    private final HashMap<String, String> e() {
        return MapsKt.hashMapOf(new Pair[]{new Pair("link.category", "OPPReview")});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(TrackSuccessfulOrderStateParams trackSuccessfulOrderStateParams, com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        aVar.i(trackSuccessfulOrderStateParams.getConfirmationNumber());
        aVar.j(trackSuccessfulOrderStateParams.getArrivalWindowStartTime());
        aVar.k(trackSuccessfulOrderStateParams.g());
        return Unit.INSTANCE;
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void f(@NotNull TrackActionPaymentUnsuccessfulParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, String> mapE = e();
        mapE.putAll(params.a());
        mapE.put("paymentmethod", params.getPaymentMethod());
        b("PaymentUnsuccessful", mapE);
    }

    public final void g(@NotNull TrackPurchaseActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.d(), null, 2, null);
        HashMap<String, String> mapE = e();
        mapE.put("cartitems", String.valueOf(params.getNumberOfItems()));
        mapE.put("page.detailname", params.getRestaurant());
        mapE.put("park", params.getPark());
        mapE.put("&&products", strC);
        mapE.put("onesourceid", params.getOneSourceId());
        b("Purchase", this.utils.t(mapE, SetsKt.setOf("&&products")));
    }

    public final void h(@NotNull TrackStateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.e(), null, 2, null);
        HashMap<String, String> map = new HashMap<>();
        map.put("cartitems", String.valueOf(params.getNumberOfItems()));
        map.put("onesourceid", params.getOneSourceId());
        map.put("page.detailname", params.getRestaurant());
        map.put("&&products", strC);
        map.put("store", "Dining");
        if (params.getAlertMessage() != null) {
            map.put("alert.message", params.getAlertMessage());
        }
        String alertTitle = params.getAlertTitle();
        if (alertTitle != null) {
            map.put("alert.title", alertTitle);
        }
        c("tools/mobileorder/reviewandpurchase", this.utils.t(map, SetsKt.setOf("&&products")));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i(@NotNull final TrackSuccessfulOrderStateParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        String strB = this.utils.b(params.h(), new Function1() { // from class: mp.e
            public final Object invoke(Object obj) {
                return f.j(params, (com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.a) obj);
            }
        });
        String strE = this.utils.e(params.getArrivalWindowStartTime());
        String strF = this.utils.f(params.getArrivalWindowStartTime());
        String strL = this.utils.l(params.g());
        String strJ = this.utils.j(params.e());
        String strI = this.utils.i(params.getDiscountSummary());
        HashMap<String, String> map = new HashMap<>();
        map.put("m.purchase", "1");
        map.put("m.purchaseid", params.getConfirmationNumber());
        map.put("store", "Dining");
        map.put("&&products", strB);
        map.put("paymentmethod", strL);
        map.put("booking.window", strF);
        map.put("booking.time", strE);
        map.put("discount.code", strJ);
        map.put("s.list3", this.utils.j(params.e()));
        map.put("cart.value", strI);
        map.put("page.detailname", params.getRestaurant());
        map.put("onesourceid", params.getOneSourceId());
        map.put("affiliations", params.getAffiliations());
        c("tools/mobileorder/confirmation", this.utils.t(map, SetsKt.setOf(new String[]{"booking.time", "cart.value", "discount.code", "paymentmethod", "&&products", "s.list3", "affiliations"})));
    }

    public final void k(@NotNull lp.a.TrackUnavailableItemsAction params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.inventoryCheckAnalytics.d(params);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void l(@NotNull lp.a.TrackUnavailableItemsStateParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        this.inventoryCheckAnalytics.e(params);
    }

    public final void m(@NotNull ViewOfferDetailsActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, String> mapE = e();
        mapE.put("discount.code", params.getPromoUuid());
        b("ViewOfferDetails", com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.u(this.utils, mapE, null, 2, null));
    }
}
