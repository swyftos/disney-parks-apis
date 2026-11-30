package mp;

import com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.Currency;
import com.disney.wdpro.friendsservices.utils.Constants;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kp.AnalyticsProduct;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\r+.N\u000fF\u001fOL\u0016\"%D:B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020*¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u000200¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u000203¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u000206¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u000209¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020<¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\u0015\u0010D\u001a\u00020\u00132\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0013¢\u0006\u0004\bF\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010IR\u001a\u0010J\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lmp/c;", "Ljp/a;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "utils", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Llp/a;", "inventoryCheckAnalytics", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;Lcom/disney/wdpro/analytics/o;Llp/a;Lcom/disney/wdpro/analytics/k;)V", "Ljava/util/HashMap;", StringUtils.EMPTY, "Lkotlin/collections/HashMap;", "d", "()Ljava/util/HashMap;", "Llp/a$b;", "params", StringUtils.EMPTY, "v", "(Llp/a$b;)V", "l", "()V", "Lmp/c$h;", "o", "(Lmp/c$h;)V", "Lmp/c$g;", "n", "(Lmp/c$g;)V", "Lmp/c$c;", "i", "(Lmp/c$c;)V", "Lmp/c$d;", "j", "(Lmp/c$d;)V", "Lmp/c$e;", "k", "(Lmp/c$e;)V", "Lmp/c$i;", "p", "(Lmp/c$i;)V", "Lmp/c$b;", "h", "(Lmp/c$b;)V", "Lmp/c$a;", "g", "(Lmp/c$a;)V", "Lmp/c$l;", "s", "(Lmp/c$l;)V", "Lmp/c$j;", "q", "(Lmp/c$j;)V", "Lmp/c$k;", "r", "(Lmp/c$k;)V", "Lmp/c$f;", "m", "(Lmp/c$f;)V", "Lmp/c$m;", "t", "(Lmp/c$m;)V", "Llp/a$a;", "u", "(Llp/a$a;)V", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/f;", "action", "f", "(Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/f;)V", "e", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/b;", "Lcom/disney/wdpro/analytics/o;", "Llp/a;", "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends jp.a {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final lp.a inventoryCheckAnalytics;

    @NotNull
    private final String tag;

    @NotNull
    private final com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b utils;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmp/c$a;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/List;", "a", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        public static final int $stable = 8;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public a(@NotNull String str, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.products = list;
        }

        @NotNull
        public final List<AnalyticsProduct> a() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmp/c$b;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/List;", "a", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {
        public static final int $stable = 8;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public b(@NotNull String str, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.products = list;
        }

        @NotNull
        public final List<AnalyticsProduct> a() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }
    }

    /* JADX INFO: renamed from: mp.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lmp/c$c;", StringUtils.EMPTY, "Lkp/d;", "product", "<init>", "(Lkp/d;)V", "Lkp/d;", "a", "()Lkp/d;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0100c {
        public static final int $stable = 8;

        @NotNull
        private final AnalyticsProduct product;

        public C0100c(@NotNull AnalyticsProduct analyticsProduct) {
            Intrinsics.checkNotNullParameter(analyticsProduct, "product");
            this.product = analyticsProduct;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AnalyticsProduct getProduct() {
            return this.product;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lmp/c$d;", StringUtils.EMPTY, "Lkp/d;", "product", "<init>", "(Lkp/d;)V", "Lkp/d;", "a", "()Lkp/d;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d {
        public static final int $stable = 8;

        @NotNull
        private final AnalyticsProduct product;

        public d(@NotNull AnalyticsProduct analyticsProduct) {
            Intrinsics.checkNotNullParameter(analyticsProduct, "product");
            this.product = analyticsProduct;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AnalyticsProduct getProduct() {
            return this.product;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lmp/c$e;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e {
        public static final int $stable = 0;

        @NotNull
        private final String restaurant;

        public e(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            this.restaurant = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lmp/c$f;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", StringUtils.EMPTY, "Lkp/d;", "products", "Lkp/e;", "action", "<init>", "(Ljava/lang/String;Ljava/util/List;Lkp/e;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lkp/e;", "a", "()Lkp/e;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f {
        public static final int $stable = 8;

        @NotNull
        private final kp.e action;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public f(@NotNull String str, @NotNull List<AnalyticsProduct> list, @NotNull kp.e eVar) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            Intrinsics.checkNotNullParameter(eVar, "action");
            this.restaurant = str;
            this.products = list;
            this.action = eVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final kp.e getAction() {
            return this.action;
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
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lmp/c$g;", StringUtils.EMPTY, StringUtils.EMPTY, "Lkp/d;", "products", StringUtils.EMPTY, "oneSourceId", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "cartTotal", StringUtils.EMPTY, "numberOfItems", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;I)V", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "a", "()Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "I", "b", "()I", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g {
        public static final int $stable = 8;

        @NotNull
        private final Currency cartTotal;
        private final int numberOfItems;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final List<AnalyticsProduct> products;

        public g(@NotNull List<AnalyticsProduct> list, @NotNull String str, @NotNull Currency currency, int i) {
            Intrinsics.checkNotNullParameter(list, "products");
            Intrinsics.checkNotNullParameter(str, "oneSourceId");
            Intrinsics.checkNotNullParameter(currency, "cartTotal");
            this.products = list;
            this.oneSourceId = str;
            this.cartTotal = currency;
            this.numberOfItems = i;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Currency getCartTotal() {
            return this.cartTotal;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getNumberOfItems() {
            return this.numberOfItems;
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
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lmp/c$h;", StringUtils.EMPTY, StringUtils.EMPTY, "oneSourceId", StringUtils.EMPTY, "Lkp/d;", "products", StringUtils.EMPTY, "numberOfItems", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "cartTotal", "<init>", "(Ljava/lang/String;Ljava/util/List;ILcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Ljava/util/List;", "d", "()Ljava/util/List;", "I", "b", "()I", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "a", "()Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h {
        public static final int $stable = 8;

        @NotNull
        private final Currency cartTotal;
        private final int numberOfItems;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final List<AnalyticsProduct> products;

        public h(@NotNull String str, @NotNull List<AnalyticsProduct> list, int i, @NotNull Currency currency) {
            Intrinsics.checkNotNullParameter(str, "oneSourceId");
            Intrinsics.checkNotNullParameter(list, "products");
            Intrinsics.checkNotNullParameter(currency, "cartTotal");
            this.oneSourceId = str;
            this.products = list;
            this.numberOfItems = i;
            this.cartTotal = currency;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Currency getCartTotal() {
            return this.cartTotal;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getNumberOfItems() {
            return this.numberOfItems;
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
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lmp/c$i;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", StringUtils.EMPTY, "Lkp/d;", "products", "oneSourceId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Ljava/util/List;", "b", "()Ljava/util/List;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i {
        public static final int $stable = 8;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public i(@NotNull String str, @NotNull List<AnalyticsProduct> list, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            this.restaurant = str;
            this.products = list;
            this.oneSourceId = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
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
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmp/c$j;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/List;", "a", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class j {
        public static final int $stable = 8;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public j(@NotNull String str, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.products = list;
        }

        @NotNull
        public final List<AnalyticsProduct> a() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmp/c$k;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/List;", "a", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class k {
        public static final int $stable = 8;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public k(@NotNull String str, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.products = list;
        }

        @NotNull
        public final List<AnalyticsProduct> a() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmp/c$l;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/List;", "a", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class l {
        public static final int $stable = 8;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public l(@NotNull String str, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.products = list;
        }

        @NotNull
        public final List<AnalyticsProduct> a() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lmp/c$m;", StringUtils.EMPTY, StringUtils.EMPTY, "restaurant", StringUtils.EMPTY, "Lkp/d;", "products", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/List;", "a", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class m {
        public static final int $stable = 8;

        @NotNull
        private final List<AnalyticsProduct> products;

        @NotNull
        private final String restaurant;

        public m(@NotNull String str, @NotNull List<AnalyticsProduct> list) {
            Intrinsics.checkNotNullParameter(str, "restaurant");
            Intrinsics.checkNotNullParameter(list, "products");
            this.restaurant = str;
            this.products = list;
        }

        @NotNull
        public final List<AnalyticsProduct> a() {
            return this.products;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRestaurant() {
            return this.restaurant;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public c(@NotNull com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull lp.a aVar, @NotNull com.disney.wdpro.analytics.k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(bVar, "utils");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar, "inventoryCheckAnalytics");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.utils = bVar;
        this.crashHelper = oVar;
        this.inventoryCheckAnalytics = aVar;
        String simpleName = Reflection.getOrCreateKotlinClass(c.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    private final HashMap<String, String> d() {
        return MapsKt.hashMapOf(new Pair[]{new Pair("link.category", "OPPCart")});
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void e() {
        this.crashHelper.trackTimedActionEnd(com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.f.CTA_RESPONSIVENESS_EVENT_NAME);
    }

    public final void f(@NotNull com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.crashHelper.trackTimedActionStart(com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.f.CTA_RESPONSIVENESS_EVENT_NAME, action.getContextMap());
    }

    public final void g(@NotNull a params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.a(), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("page.detailname", params.getRestaurant());
        mapD.put("&&products", strC);
        b("AddMoreItems", mapD);
    }

    public final void h(@NotNull b params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.a(), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("page.detailname", params.getRestaurant());
        mapD.put("&&products", strC);
        b("CartModify_Confirm", mapD);
    }

    public final void i(@NotNull C0100c params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, CollectionsKt.listOf(params.getProduct()), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("&&products", strC);
        b("CartUpsell", this.utils.t(mapD, SetsKt.setOf(new String[]{"cart.value", "&&products"})));
    }

    public final void j(@NotNull d params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, CollectionsKt.listOf(params.getProduct()), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("&&products", strC);
        b("CartUpsellTap", this.utils.t(mapD, SetsKt.setOf(new String[]{"cart.value", "&&products"})));
    }

    public final void k(@NotNull e params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, String> mapD = d();
        mapD.put("page.detailname", params.getRestaurant());
        b("EditItem", com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.u(this.utils, mapD, null, 2, null));
    }

    public final void l() {
        HashMap map = new HashMap();
        map.put("cartitems", Constants.START_ITEM_VALUE);
        map.put("cartview", "1");
        c("tools/mobileorder/cart/empty", com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.u(this.utils, map, null, 2, null));
    }

    public final void m(@NotNull f params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.b(), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("page.detailname", params.getRestaurant());
        mapD.put("&&products", strC);
        b(params.getAction().getAction(), mapD);
    }

    public final void n(@NotNull g params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strG = this.utils.g(params.getCartTotal(), false);
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.d(), null, 2, null);
        HashMap map = new HashMap();
        map.put("&&products", strC);
        map.put("onesourceid", params.getOneSourceId());
        map.put("cart.value", strG);
        map.put("cartview", "1");
        map.put("cartitems", String.valueOf(params.getNumberOfItems()));
        map.put("store", "Dining");
        c("tools/mobileorder/cart/modify", map);
    }

    public final void o(@NotNull h params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strG = this.utils.g(params.getCartTotal(), false);
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.d(), null, 2, null);
        HashMap<String, String> map = new HashMap<>();
        map.put("cartitems", String.valueOf(params.getNumberOfItems()));
        map.put("cart.value", strG);
        map.put("cartview", "1");
        map.put("onesourceid", params.getOneSourceId());
        map.put("&&products", strC);
        map.put("store", "Dining");
        c("tools/mobileorder/cart", this.utils.t(map, SetsKt.setOf(new String[]{"cart.value", "&&products"})));
    }

    public final void p(@NotNull i params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.b(), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("checkout", "1");
        mapD.put("page.detailname", params.getRestaurant());
        mapD.put("&&products", strC);
        mapD.put("onesourceid", params.getOneSourceId());
        b("ReviewandPurchase", this.utils.t(mapD, SetsKt.setOf("&&products")));
    }

    public final void q(@NotNull j params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.a(), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("page.detailname", params.getRestaurant());
        mapD.put("&&products", strC);
        b("StepCounter_Add", mapD);
    }

    public final void r(@NotNull k params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.a(), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("page.detailname", params.getRestaurant());
        mapD.put("&&products", strC);
        b("StepCounter_Delete", mapD);
    }

    public final void s(@NotNull l params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.a(), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("page.detailname", params.getRestaurant());
        mapD.put("&&products", strC);
        b("StepCounter_Remove", mapD);
    }

    public final void t(@NotNull m params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strC = com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b.c(this.utils, params.a(), null, 2, null);
        HashMap<String, String> mapD = d();
        mapD.put("page.detailname", params.getRestaurant());
        mapD.put("&&products", strC);
        b("Swipe_Remove", mapD);
    }

    public final void u(@NotNull lp.a.TrackUnavailableItemsAction params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.inventoryCheckAnalytics.d(params);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void v(@NotNull lp.a.TrackUnavailableItemsStateParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        this.inventoryCheckAnalytics.e(params);
    }
}
