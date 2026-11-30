package mp;

import com.disney.wdpro.friendsservices.utils.Constants;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kp.AnalyticsProduct;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0007\u0010\u0013)+\u000b\u001c,B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u000e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0012¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020#¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u001a\u0010'\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lmp/n;", "Ljp/a;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;Lcom/disney/wdpro/analytics/k;)V", "Ljava/util/HashMap;", StringUtils.EMPTY, "Lkotlin/collections/HashMap;", "e", "()Ljava/util/HashMap;", "Lmp/n$b;", "params", StringUtils.EMPTY, "g", "(Lmp/n$b;)V", "Lmp/n$e;", "d", "(Lmp/n$e;)Ljava/util/HashMap;", "Lmp/n$g;", "k", "(Lmp/n$g;)V", "Lmp/n$d;", "l", "(Lmp/n$d;)V", "Lmp/n$a;", "f", "(Lmp/n$a;)V", "Lmp/n$c;", "h", "(Lmp/n$c;)V", "i", "(Lmp/n$e;)V", "Lmp/n$f;", "j", "(Lmp/n$f;)V", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b analyticsUtils;

    @NotNull
    private final String tag;

    /* JADX INFO: renamed from: mp.n$a, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u000eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lmp/n$a;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", "oneSourceId", "category", "subCategory", "food", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "c", "a", "f", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackAddAllergyItemActionParams {
        public static final int $stable = 8;

        @NotNull
        private final String category;

        @NotNull
        private final String food;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        @NotNull
        private final String subCategory;

        public TrackAddAllergyItemActionParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(str3, "category");
            Intrinsics.checkNotNullParameter(str4, "subCategory");
            Intrinsics.checkNotNullParameter(str5, "food");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.oneSourceId = str2;
            this.category = str3;
            this.subCategory = str4;
            this.food = str5;
            this.products = list;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFood() {
            return this.food;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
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
            if (!(other instanceof TrackAddAllergyItemActionParams)) {
                return false;
            }
            TrackAddAllergyItemActionParams trackAddAllergyItemActionParams = (TrackAddAllergyItemActionParams) other;
            return Intrinsics.areEqual(this.restaurant, trackAddAllergyItemActionParams.restaurant) && Intrinsics.areEqual(this.oneSourceId, trackAddAllergyItemActionParams.oneSourceId) && Intrinsics.areEqual(this.category, trackAddAllergyItemActionParams.category) && Intrinsics.areEqual(this.subCategory, trackAddAllergyItemActionParams.subCategory) && Intrinsics.areEqual(this.food, trackAddAllergyItemActionParams.food) && Intrinsics.areEqual(this.products, trackAddAllergyItemActionParams.products);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSubCategory() {
            return this.subCategory;
        }

        public int hashCode() {
            return (((((((((this.restaurant.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + this.category.hashCode()) * 31) + this.subCategory.hashCode()) * 31) + this.food.hashCode()) * 31) + this.products.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackAddAllergyItemActionParams(restaurant=" + this.restaurant + ", oneSourceId=" + this.oneSourceId + ", category=" + this.category + ", subCategory=" + this.subCategory + ", food=" + this.food + ", products=" + this.products + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lmp/n$b;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", "oneSourceId", "category", "subCategory", "food", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", "a", "f", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class b {

        @Nullable
        private final String category;

        @NotNull
        private final String food;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        @Nullable
        private final String subCategory;

        public b(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(str5, "food");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.oneSourceId = str2;
            this.category = str3;
            this.subCategory = str4;
            this.food = str5;
            this.products = list;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFood() {
            return this.food;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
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

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSubCategory() {
            return this.subCategory;
        }
    }

    /* JADX INFO: renamed from: mp.n$c, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\n\u0010\u001d¨\u0006\u001e"}, d2 = {"Lmp/n$c;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", "oneSourceId", "food", StringUtils.EMPTY, "Lkp/d;", "products", StringUtils.EMPTY, "isCartUpsell", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "Z", "()Z", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackAddRegularItemActionParams {
        public static final int $stable = 8;

        @NotNull
        private final String food;
        private final boolean isCartUpsell;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public TrackAddRegularItemActionParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<AnalyticsProduct> list, boolean z) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(str3, "food");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.oneSourceId = str2;
            this.food = str3;
            this.products = list;
            this.isCartUpsell = z;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFood() {
            return this.food;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        public final List<AnalyticsProduct> c() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackAddRegularItemActionParams)) {
                return false;
            }
            TrackAddRegularItemActionParams trackAddRegularItemActionParams = (TrackAddRegularItemActionParams) other;
            return Intrinsics.areEqual(this.restaurant, trackAddRegularItemActionParams.restaurant) && Intrinsics.areEqual(this.oneSourceId, trackAddRegularItemActionParams.oneSourceId) && Intrinsics.areEqual(this.food, trackAddRegularItemActionParams.food) && Intrinsics.areEqual(this.products, trackAddRegularItemActionParams.products) && this.isCartUpsell == trackAddRegularItemActionParams.isCartUpsell;
        }

        public int hashCode() {
            return (((((((this.restaurant.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + this.food.hashCode()) * 31) + this.products.hashCode()) * 31) + Boolean.hashCode(this.isCartUpsell);
        }

        @NotNull
        public String toString() {
            return "TrackAddRegularItemActionParams(restaurant=" + this.restaurant + ", oneSourceId=" + this.oneSourceId + ", food=" + this.food + ", products=" + this.products + ", isCartUpsell=" + this.isCartUpsell + ")";
        }
    }

    /* JADX INFO: renamed from: mp.n$d, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b \u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b$\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b%\u0010\u0011¨\u0006&"}, d2 = {"Lmp/n$d;", StringUtils.EMPTY, StringUtils.EMPTY, "park", "location", "restaurant", "oneSourceId", "category", "subcategory", "mealPeriod", "Lin0/g;", "startTime", "alertMessage", "alertTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin0/g;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "d", "h", "f", "c", "j", "e", "Lin0/g;", "i", "()Lin0/g;", "a", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackAllergyItemStateParams {
        public static final int $stable = 8;

        @Nullable
        private final String alertMessage;

        @Nullable
        private final String alertTitle;

        @NotNull
        private final String category;

        @NotNull
        private final String location;

        @NotNull
        private final String mealPeriod;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String park;

        @NotNull
        private final String restaurant;

        @NotNull
        private final in0.g startTime;

        @NotNull
        private final String subcategory;

        public TrackAllergyItemStateParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull in0.g gVar, @Nullable String str8, @Nullable String str9) {
            Intrinsics.checkNotNullParameter(str, "park");
            Intrinsics.checkNotNullParameter(str2, "location");
            Intrinsics.checkNotNullParameter(str3, "restaurant");
            Intrinsics.checkNotNullParameter(str4, "oneSourceId");
            Intrinsics.checkNotNullParameter(str5, "category");
            Intrinsics.checkNotNullParameter(str6, "subcategory");
            Intrinsics.checkNotNullParameter(str7, "mealPeriod");
            Intrinsics.checkNotNullParameter(gVar, "startTime");
            this.park = str;
            this.location = str2;
            this.restaurant = str3;
            this.oneSourceId = str4;
            this.category = str5;
            this.subcategory = str6;
            this.mealPeriod = str7;
            this.startTime = gVar;
            this.alertMessage = str8;
            this.alertTitle = str9;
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

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getMealPeriod() {
            return this.mealPeriod;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackAllergyItemStateParams)) {
                return false;
            }
            TrackAllergyItemStateParams trackAllergyItemStateParams = (TrackAllergyItemStateParams) other;
            return Intrinsics.areEqual(this.park, trackAllergyItemStateParams.park) && Intrinsics.areEqual(this.location, trackAllergyItemStateParams.location) && Intrinsics.areEqual(this.restaurant, trackAllergyItemStateParams.restaurant) && Intrinsics.areEqual(this.oneSourceId, trackAllergyItemStateParams.oneSourceId) && Intrinsics.areEqual(this.category, trackAllergyItemStateParams.category) && Intrinsics.areEqual(this.subcategory, trackAllergyItemStateParams.subcategory) && Intrinsics.areEqual(this.mealPeriod, trackAllergyItemStateParams.mealPeriod) && Intrinsics.areEqual(this.startTime, trackAllergyItemStateParams.startTime) && Intrinsics.areEqual(this.alertMessage, trackAllergyItemStateParams.alertMessage) && Intrinsics.areEqual(this.alertTitle, trackAllergyItemStateParams.alertTitle);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getPark() {
            return this.park;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.park.hashCode() * 31) + this.location.hashCode()) * 31) + this.restaurant.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.category.hashCode()) * 31) + this.subcategory.hashCode()) * 31) + this.mealPeriod.hashCode()) * 31) + this.startTime.hashCode()) * 31;
            String str = this.alertMessage;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.alertTitle;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final in0.g getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getSubcategory() {
            return this.subcategory;
        }

        @NotNull
        public String toString() {
            return "TrackAllergyItemStateParams(park=" + this.park + ", location=" + this.location + ", restaurant=" + this.restaurant + ", oneSourceId=" + this.oneSourceId + ", category=" + this.category + ", subcategory=" + this.subcategory + ", mealPeriod=" + this.mealPeriod + ", startTime=" + this.startTime + ", alertMessage=" + this.alertMessage + ", alertTitle=" + this.alertTitle + ")";
        }
    }

    /* JADX INFO: renamed from: mp.n$e, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lmp/n$e;", StringUtils.EMPTY, StringUtils.EMPTY, "oneSourceId", "pageDetailName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackBackActionParams {
        public static final int $stable = 0;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        public TrackBackActionParams(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "oneSourceId");
            Intrinsics.checkNotNullParameter(str2, "pageDetailName");
            this.oneSourceId = str;
            this.pageDetailName = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackBackActionParams)) {
                return false;
            }
            TrackBackActionParams trackBackActionParams = (TrackBackActionParams) other;
            return Intrinsics.areEqual(this.oneSourceId, trackBackActionParams.oneSourceId) && Intrinsics.areEqual(this.pageDetailName, trackBackActionParams.pageDetailName);
        }

        public int hashCode() {
            return (this.oneSourceId.hashCode() * 31) + this.pageDetailName.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackBackActionParams(oneSourceId=" + this.oneSourceId + ", pageDetailName=" + this.pageDetailName + ")";
        }
    }

    /* JADX INFO: renamed from: mp.n$f, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lmp/n$f;", StringUtils.EMPTY, "Lkp/d;", "product", "<init>", "(Lkp/d;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lkp/d;", "a", "()Lkp/d;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackLearnMoreActionParams {
        public static final int $stable = 8;

        @NotNull
        private final AnalyticsProduct product;

        public TrackLearnMoreActionParams(@NotNull AnalyticsProduct analyticsProduct) {
            Intrinsics.checkNotNullParameter(analyticsProduct, "product");
            this.product = analyticsProduct;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AnalyticsProduct getProduct() {
            return this.product;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackLearnMoreActionParams) && Intrinsics.areEqual(this.product, ((TrackLearnMoreActionParams) other).product);
        }

        public int hashCode() {
            return this.product.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackLearnMoreActionParams(product=" + this.product + ")";
        }
    }

    /* JADX INFO: renamed from: mp.n$g, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001e\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Lmp/n$g;", StringUtils.EMPTY, StringUtils.EMPTY, "oneSourceId", "food", "Lkp/d;", "product", StringUtils.EMPTY, "hasUpsell", "alertTitle", "alertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkp/d;ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "c", "Lkp/d;", "f", "()Lkp/d;", "Z", "d", "()Z", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackStateParams {
        public static final int $stable = 8;

        @Nullable
        private final String alertMessage;

        @Nullable
        private final String alertTitle;

        @NotNull
        private final String food;
        private final boolean hasUpsell;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final AnalyticsProduct product;

        public TrackStateParams(@NotNull String str, @NotNull String str2, @NotNull AnalyticsProduct analyticsProduct, boolean z, @Nullable String str3, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(str, "oneSourceId");
            Intrinsics.checkNotNullParameter(str2, "food");
            Intrinsics.checkNotNullParameter(analyticsProduct, "product");
            this.oneSourceId = str;
            this.food = str2;
            this.product = analyticsProduct;
            this.hasUpsell = z;
            this.alertTitle = str3;
            this.alertMessage = str4;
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

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getFood() {
            return this.food;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getHasUpsell() {
            return this.hasUpsell;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackStateParams)) {
                return false;
            }
            TrackStateParams trackStateParams = (TrackStateParams) other;
            return Intrinsics.areEqual(this.oneSourceId, trackStateParams.oneSourceId) && Intrinsics.areEqual(this.food, trackStateParams.food) && Intrinsics.areEqual(this.product, trackStateParams.product) && this.hasUpsell == trackStateParams.hasUpsell && Intrinsics.areEqual(this.alertTitle, trackStateParams.alertTitle) && Intrinsics.areEqual(this.alertMessage, trackStateParams.alertMessage);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final AnalyticsProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            int iHashCode = ((((((this.oneSourceId.hashCode() * 31) + this.food.hashCode()) * 31) + this.product.hashCode()) * 31) + Boolean.hashCode(this.hasUpsell)) * 31;
            String str = this.alertTitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.alertMessage;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TrackStateParams(oneSourceId=" + this.oneSourceId + ", food=" + this.food + ", product=" + this.product + ", hasUpsell=" + this.hasUpsell + ", alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public n(@NotNull com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, @NotNull com.disney.wdpro.analytics.k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(bVar, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsUtils = bVar;
        String simpleName = Reflection.getOrCreateKotlinClass(n.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    private final HashMap<String, String> d(TrackBackActionParams params) {
        return MapsKt.hashMapOf(new Pair[]{new Pair("link.category", "OPPDetail"), new Pair("onesourceid", params.getOneSourceId()), new Pair("page.detailname", params.getPageDetailName())});
    }

    private final HashMap<String, String> e() {
        return MapsKt.hashMapOf(new Pair[]{new Pair("link.category", "OPPDetail")});
    }

    private final void g(b params) {
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.analyticsUtils, params.d(), null, 2, null);
        HashMap<String, String> mapE = e();
        mapE.put("cartadd", "1");
        mapE.put("fooditem", params.getFood());
        mapE.put("onesourceid", params.getOneSourceId());
        mapE.put("page.detailname", params.getRestaurant());
        mapE.put("&&products", strC);
        String category = params.getCategory();
        if (category != null) {
            mapE.put("food.category", category);
        }
        String subCategory = params.getSubCategory();
        if (subCategory != null) {
            mapE.put("subcategory.type", subCategory);
        }
        b("AddItem", this.analyticsUtils.t(mapE, SetsKt.setOf("&&products")));
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void f(@NotNull TrackAddAllergyItemActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        g(new b(params.getRestaurant(), params.getOneSourceId(), params.getCategory(), params.getSubCategory(), params.getFood(), params.d()));
    }

    public final void h(@NotNull TrackAddRegularItemActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        g(new b(params.getRestaurant(), params.getOneSourceId(), null, null, params.getFood(), params.c()));
    }

    public final void i(@NotNull TrackBackActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        b("Back", d(new TrackBackActionParams(params.getOneSourceId(), params.getPageDetailName())));
    }

    public final void j(@NotNull TrackLearnMoreActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.analyticsUtils, CollectionsKt.listOf(params.getProduct()), null, 2, null);
        HashMap<String, String> mapE = e();
        mapE.put("&&products", strC);
        b("LearnMore", this.analyticsUtils.t(mapE, SetsKt.setOf("&&products")));
    }

    public final void k(@NotNull TrackStateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.analyticsUtils, CollectionsKt.listOf(params.getProduct()), null, 2, null);
        HashMap<String, String> map = new HashMap<>();
        map.put("fooditem", params.getFood());
        map.put("onesourceid", params.getOneSourceId());
        map.put("&&products", strC);
        map.put("upsell.view", params.getHasUpsell() ? "1" : Constants.START_ITEM_VALUE);
        String alertTitle = params.getAlertTitle();
        if (alertTitle != null) {
            map.put("alert.title", alertTitle);
        }
        String alertMessage = params.getAlertMessage();
        if (alertMessage != null) {
            map.put("alert.message", alertMessage);
        }
        c("tools/mobileorder/menu/itemdetail", this.analyticsUtils.t(map, SetsKt.setOf(new String[]{"&&products", "alert.title", "alert.message"})));
    }

    public final void l(@NotNull TrackAllergyItemStateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strE = this.analyticsUtils.e(params.getStartTime());
        String strF = this.analyticsUtils.f(params.getStartTime());
        HashMap<String, String> map = new HashMap<>();
        map.put("booking.time", strE);
        map.put("booking.window", strF);
        map.put("food.category", params.getCategory());
        map.put("location", params.getLocation());
        map.put("mealperiod", params.getMealPeriod());
        map.put("onesourceid", params.getOneSourceId());
        map.put("page.detailname", params.getRestaurant());
        map.put("park", params.getPark());
        map.put("subcategory.type", params.getSubcategory());
        String alertTitle = params.getAlertTitle();
        if (alertTitle != null) {
            map.put("alert.title", alertTitle);
        }
        String alertMessage = params.getAlertMessage();
        if (alertMessage != null) {
            map.put("alert.message", alertMessage);
        }
        c("tools/mobileorder/itemdetail/allergy", this.analyticsUtils.t(map, SetsKt.setOf("booking.time")));
    }
}
