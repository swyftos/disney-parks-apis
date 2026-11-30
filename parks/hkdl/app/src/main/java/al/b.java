package al;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.model.AnalyticsKeys;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlfulfillment.data.model.ItemDetail;
import com.disney.hkdlfulfillment.data.model.POIInfo;
import com.disney.hkdlfulfillment.domain.entity.HKDLProductCatalog;
import com.disney.hkdlfulfillment.domain.entity.Item;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00072\u00020\u0001:\b\f\r\u000e\u000f\u0010\u0007\t\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\u0082\u0001\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lal/b;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "value", "<init>", "(Ljava/lang/String;)V", C4Constants.LogDomain.DEFAULT, "b", "(Ljava/util/List;)Ljava/util/List;", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "d", "g", "e", "h", "c", "Lal/b$a;", "Lal/b$c;", "Lal/b$d;", "Lal/b$e;", "Lal/b$f;", "Lal/b$g;", "Lal/b$h;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lal/b$a;", "Lal/b;", "<init>", "()V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends b {
        public static final a c = new a();

        private a() {
            super("cart.value", null);
        }
    }

    /* JADX INFO: renamed from: al.b$b, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lal/b$b;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "listingItemConfig", "Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;", "productCatalog", C4Constants.LogDomain.DEFAULT, "b", "(Lcom/disney/hkdlcore/data/model/OnePlatformListing;Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;)Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(OnePlatformListing listingItemConfig, HKDLProductCatalog productCatalog) {
            POIInfo pOIInfo;
            Item item;
            ItemDetail itemDetail;
            String str = null;
            String storeCode = listingItemConfig != null ? listingItemConfig.getStoreCode() : null;
            List<Item> listA = productCatalog != null ? productCatalog.a() : null;
            List<POIInfo> listA2 = (listA == null || (item = (Item) CollectionsKt.firstOrNull(listA)) == null || (itemDetail = item.getItemDetail()) == null) ? null : itemDetail.a();
            if (listA2 != null && (pOIInfo = (POIInfo) CollectionsKt.firstOrNull(listA2)) != null) {
                str = pOIInfo.getCom.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE java.lang.String();
            }
            if (storeCode == null || StringsKt.isBlank(storeCode)) {
                return ((listA == null || listA.size() != 1 || listA2 == null || listA2.size() != 1 || str == null) && str == null) ? "0" : str;
            }
            return storeCode;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\u0004\u0018\u00010\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lal/b$c;", "Lal/b;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, "discountCodeAndAmountPairList", "d", "(Ljava/util/List;)Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class c extends b {
        public static final c c = new c();

        private c() {
            super("discount.code", null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence e(Pair pair) {
            Intrinsics.checkNotNullParameter(pair, "<destruct>");
            return ((String) pair.component1()) + ":" + ((String) pair.component2());
        }

        public final String d(List<Pair<String, String>> discountCodeAndAmountPairList) {
            if (discountCodeAndAmountPairList == null) {
                return null;
            }
            return CollectionsKt.joinToString$default(discountCodeAndAmountPairList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: al.c
                public final Object invoke(Object obj) {
                    return b.c.e((Pair) obj);
                }
            }, 31, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lal/b$d;", "Lal/b;", "<init>", "()V", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "listingItemConfig", "Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;", "productCatalog", C4Constants.LogDomain.DEFAULT, "c", "(Lcom/disney/hkdlcore/data/model/OnePlatformListing;Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;)Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class d extends b {
        public static final d c = new d();

        private d() {
            super("location", null);
        }

        public final String c(OnePlatformListing listingItemConfig, HKDLProductCatalog productCatalog) {
            return b.INSTANCE.b(listingItemConfig, productCatalog);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lal/b$e;", "Lal/b;", "<init>", "()V", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "listingItemConfig", "Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;", "productCatalog", C4Constants.LogDomain.DEFAULT, "c", "(Lcom/disney/hkdlcore/data/model/OnePlatformListing;Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;)Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class e extends b {
        public static final e c = new e();

        private e() {
            super("onesourceid", null);
        }

        public final String c(OnePlatformListing listingItemConfig, HKDLProductCatalog productCatalog) {
            return b.INSTANCE.b(listingItemConfig, productCatalog);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lal/b$f;", "Lal/b;", "<init>", "()V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class f extends b {
        public static final f c = new f();

        private f() {
            super("page.detailname", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lal/b$g;", "Lal/b;", "<init>", "()V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class g extends b {
        public static final g c = new g();

        private g() {
            super("park", null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u007f\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lal/b$h;", "Lal/b;", "<init>", "()V", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "listingItemConfig", C4Constants.LogDomain.DEFAULT, "productCode", "unitsGetting", "eVar15", "eVar17", "eVar20", "totalPrice", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", "discountDisplayList", "eVar67", "c", "(Lcom/disney/hkdlcore/data/model/OnePlatformListing;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nAnalyticsKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsKey.kt\ncom/disney/hkdlfulfillment/analytices/AnalyticsKey$ProductsString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
    public static final class h extends b {
        public static final h c = new h();

        private h() {
            super("&&products", null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String d(h hVar, OnePlatformListing onePlatformListing, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, int i, Object obj) {
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                str5 = "new";
            }
            if ((i & 128) != 0) {
                list = null;
            }
            if ((i & 256) != 0) {
                str7 = "Regular";
            }
            return hVar.c(onePlatformListing, str, str2, str3, str4, str5, str6, list, str7);
        }

        public final String c(OnePlatformListing listingItemConfig, String productCode, String unitsGetting, String eVar15, String eVar17, String eVar20, String totalPrice, List<Pair<String, String>> discountDisplayList, String eVar67) {
            String storeType;
            AnalyticsKeys analyticsKeys;
            AnalyticsKeys analyticsKeys2;
            Intrinsics.checkNotNullParameter(eVar20, "eVar20");
            Intrinsics.checkNotNullParameter(eVar67, "eVar67");
            if (listingItemConfig == null || (analyticsKeys2 = listingItemConfig.getAnalyticsKeys()) == null || (storeType = analyticsKeys2.getStoreType()) == null) {
                storeType = C4Constants.LogDomain.DEFAULT;
            }
            List<Pair<String, String>> list = discountDisplayList;
            return CollectionsKt.joinToString$default(b(CollectionsKt.listOfNotNull(new String[]{"&&products = ", ((listingItemConfig == null || (analyticsKeys = listingItemConfig.getAnalyticsKeys()) == null) ? null : analyticsKeys.getStoreType()) != null ? storeType + ";" : null, m.b(productCode) ? productCode + ";" : null, m.b(unitsGetting) ? unitsGetting + ";" : null, m.b(totalPrice) ? totalPrice + ";" : null, m.b(eVar15) ? "eVar15=" + eVar15 + "|" : null, m.b(eVar17) ? "eVar17=" + eVar17 + "|" : null, m.b(eVar20) ? "eVar20=" + eVar20 + "|" : null, !(list == null || list.isEmpty()) ? "eVar21=" + c.c.d(discountDisplayList) + "|" : null, m.b(eVar67) ? "eVar67=" + eVar67 + "|" : null})), C4Constants.LogDomain.DEFAULT, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
    }

    public /* synthetic */ b(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final List<String> b(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return list;
        }
        List<String> mutableList = CollectionsKt.toMutableList(list);
        int lastIndex = CollectionsKt.getLastIndex(mutableList);
        String str = mutableList.get(lastIndex);
        if (StringsKt.endsWith$default(str, "|", false, 2, (Object) null)) {
            mutableList.set(lastIndex, StringsKt.removeSuffix(str, "|"));
        }
        return mutableList;
    }

    private b(String str) {
        this.value = str;
    }
}
