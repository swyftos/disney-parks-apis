package hl;

import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJe\u0010\u000e\u001aP\u0012L\u0012J\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012(\u0012&\u0012\u0004\u0012\u00020\u0007\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u00060\u00060\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\f0\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0083\u0001\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00132,\b\u0002\u0010\u0015\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u00130\u00130\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0087\u0001\u0010\u001a\u001a\u00020\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00132*\u0010\u0015\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u00130\u00130\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00060\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b \u0010\u000fR\u0017\u0010!\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\"R\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Lhl/d;", ResidentOffersDataFactory.EMPTY_STRING, "Lhl/c;", "productsConfiguration", "<init>", "(Lhl/c;)V", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "d", "()Ljava/util/Map;", "rawProducts", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/Triple;", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Ljava/lang/String;)Ljava/util/List;", "mapBeingSearched", "placeholder", "finalValue", ResidentOffersDataFactory.EMPTY_STRING, "eVarMap", "eventMap", "e", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "key", "value", "g", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Ljava/lang/Object;", "eventName", "b", "(Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "h", "masterKey", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "productsSeparator", "dataSeparator", "Lhl/b;", "eVarAndEventMapsConfiguration", "Lhl/b;", "template", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Companion", "a", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@Instrumented
@SourceDebugExtension({"SMAP\nProductsCustomFormattingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductsCustomFormattingUtil.kt\ncom/disney/wdpro/analytics/products/ProductsCustomFormattingUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,288:1\n1#2:289\n1869#3:290\n1878#3,3:291\n1870#3:294\n1563#3:295\n1634#3,2:296\n1869#3,2:298\n1869#3,2:300\n1636#3:302\n1252#3,4:305\n1878#3,3:309\n1761#3,3:312\n1252#3,4:317\n463#4:303\n413#4:304\n478#4:315\n424#4:316\n*S KotlinDebug\n*F\n+ 1 ProductsCustomFormattingUtil.kt\ncom/disney/wdpro/analytics/products/ProductsCustomFormattingUtil\n*L\n72#1:290\n75#1:291,3\n72#1:294\n115#1:295\n115#1:296,2\n125#1:298,2\n135#1:300,2\n115#1:302\n176#1:305,4\n211#1:309,3\n218#1:312,3\n220#1:317,4\n176#1:303\n176#1:304\n220#1:315\n220#1:316\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ProductsConfiguration defaultConfig = new ProductsConfiguration(new TemplateCustomConfiguration("productListItems", ",", ";", CollectionsKt.listOf(new DynamicDataConfiguration[]{new DynamicDataConfiguration(5, "key-value", "|", "=", null, null, null, 112, null), new DynamicDataConfiguration(4, "event", "|", "=", "value", "100", "event$0to$1")})), "{\"productCategories\":[{\"categoryID\":\"$0\"}],\"SKU\":\"$1\",\"name\":\"\",\"priceTotal\":$3,\"quantity\":$2,\"currencyCode\":\"USD\",\"_experience\":{\"analytics\":{$4\"customDimensions\":{\"eVars\":$5}}}}");

    @NotNull
    private final String dataSeparator;

    @NotNull
    private final EVarAndEventMapsConfiguration eVarAndEventMapsConfiguration;

    @NotNull
    private final Gson gson;

    @NotNull
    private final String masterKey;

    @NotNull
    private final String productsSeparator;

    @NotNull
    private final String template;

    /* JADX INFO: renamed from: hl.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lhl/d$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lhl/c;", "defaultConfig", "Lhl/c;", "a", "()Lhl/c;", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ProductsConfiguration a() {
            return d.defaultConfig;
        }

        private Companion() {
        }
    }

    public d(@NotNull ProductsConfiguration productsConfiguration) {
        String str;
        String str2;
        EVarAndEventMapsConfiguration eVarAndEventMapsConfiguration;
        Intrinsics.checkNotNullParameter(productsConfiguration, "productsConfiguration");
        Gson gsonCreate = new GsonBuilder().setLenient().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        this.gson = gsonCreate;
        String masterKey = productsConfiguration.getTemplateCustomConfiguration().getMasterKey();
        masterKey = masterKey.length() <= 0 ? null : masterKey;
        this.masterKey = masterKey == null ? "productList" : masterKey;
        this.productsSeparator = productsConfiguration.getTemplateCustomConfiguration().getProductsSeparator();
        this.dataSeparator = productsConfiguration.getTemplateCustomConfiguration().getDataSeparator();
        this.template = productsConfiguration.getTemplate();
        if (productsConfiguration.getTemplateCustomConfiguration().b().isEmpty()) {
            eVarAndEventMapsConfiguration = new EVarAndEventMapsConfiguration(0, null, null, null, 0, null, null, null, null, null, null, 2047, null);
        } else {
            int position = productsConfiguration.getTemplateCustomConfiguration().b().get(0).getPosition();
            String type = productsConfiguration.getTemplateCustomConfiguration().b().get(0).getType();
            String dataSeparator = productsConfiguration.getTemplateCustomConfiguration().b().get(0).getDataSeparator();
            String keyValueSeparator = productsConfiguration.getTemplateCustomConfiguration().b().get(0).getKeyValueSeparator();
            int position2 = productsConfiguration.getTemplateCustomConfiguration().b().get(1).getPosition();
            String type2 = productsConfiguration.getTemplateCustomConfiguration().b().get(1).getType();
            String dataSeparator2 = productsConfiguration.getTemplateCustomConfiguration().b().get(1).getDataSeparator();
            String keyValueSeparator2 = productsConfiguration.getTemplateCustomConfiguration().b().get(1).getKeyValueSeparator();
            String valueKey = productsConfiguration.getTemplateCustomConfiguration().b().get(1).getValueKey();
            valueKey = valueKey == null ? "null" : valueKey;
            String eventGroupingRange = productsConfiguration.getTemplateCustomConfiguration().b().get(1).getEventGroupingRange();
            eventGroupingRange = eventGroupingRange == null ? "null" : eventGroupingRange;
            String eventGroupingName = productsConfiguration.getTemplateCustomConfiguration().b().get(1).getEventGroupingName();
            if (eventGroupingName == null) {
                String str3 = eventGroupingRange;
                str2 = "null";
                str = str3;
            } else {
                str = eventGroupingRange;
                str2 = eventGroupingName;
            }
            eVarAndEventMapsConfiguration = new EVarAndEventMapsConfiguration(position, type, dataSeparator, keyValueSeparator, position2, type2, dataSeparator2, keyValueSeparator2, valueKey, str, str2);
        }
        this.eVarAndEventMapsConfiguration = eVarAndEventMapsConfiguration;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private final String b(String eventName) {
        int iIntValue;
        String str;
        try {
            int i = Integer.parseInt(StringsKt.replace$default(eventName, "event", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null));
            int i2 = i / 100;
            int i3 = i ^ 100;
            Integer numValueOf = Integer.valueOf((i3 >= 0 || i2 * 100 == i) ? i2 : i2 - 1);
            if (i % 100 == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                if (i3 < 0 && i2 * 100 != i) {
                    i2--;
                }
                iIntValue = i2 - 1;
            }
            if (iIntValue == 0) {
                str = "1";
            } else {
                str = iIntValue + "01";
            }
            return StringsKt.replace$default(StringsKt.replace$default(this.eVarAndEventMapsConfiguration.getEventGroupingName(), "$0", str, false, 4, (Object) null), "$1", (iIntValue + 1) + "00", false, 4, (Object) null);
        } catch (NumberFormatException unused) {
            return eventName;
        }
    }

    private final Map<String, Object> d() {
        if (this.template.length() == 0) {
            return new LinkedHashMap();
        }
        Gson gson = this.gson;
        String str = this.template;
        Object objFromJson = gson == null ? gson.fromJson(str, Map.class) : GsonInstrumentation.fromJson(gson, str, Map.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        return TypeIntrinsics.asMutableMap(objFromJson);
    }

    private final Map<String, Object> e(Map<String, Object> mapBeingSearched, String placeholder, String finalValue, Map<String, String> eVarMap, Map<String, ? extends Map<String, ? extends Map<String, ? extends Number>>> eventMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapBeingSearched.size()));
        Iterator<T> it = mapBeingSearched.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), g(mapBeingSearched, (String) entry.getKey(), entry.getValue(), placeholder, finalValue, eVarMap, eventMap));
        }
        return TypeIntrinsics.asMutableMap(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Map f(d dVar, Map map, String str, String str2, Map map2, Map map3, int i, Object obj) {
        if ((i & 8) != 0) {
            map2 = MapsKt.emptyMap();
        }
        Map map4 = map2;
        if ((i & 16) != 0) {
            map3 = MapsKt.emptyMap();
        }
        return dVar.e(map, str, str2, map4, map3);
    }

    private final Object g(Map<String, Object> mapBeingSearched, String key, Object value, String placeholder, String finalValue, Map<String, String> eVarMap, Map<String, ? extends Map<String, ? extends Map<String, ? extends Number>>> eventMap) {
        String str = key;
        String str2 = placeholder;
        if (value instanceof Number) {
            return value;
        }
        if (value instanceof String) {
            if (Intrinsics.areEqual(value, "$" + str2) && !eVarMap.isEmpty()) {
                return eVarMap;
            }
            if (Intrinsics.areEqual(value, "$" + str2)) {
                return finalValue;
            }
            if (!Intrinsics.areEqual(str, "quantity") && !Intrinsics.areEqual(str, "priceTotal")) {
                return value;
            }
            String str3 = (String) value;
            if (StringsKt.toDoubleOrNull(str3) == null) {
                return value;
            }
            Integer intOrNull = StringsKt.toIntOrNull(str3);
            return intOrNull != null ? intOrNull : Double.valueOf(Double.parseDouble(str3));
        }
        if (value instanceof List) {
            List mutableList = CollectionsKt.toMutableList((Collection) value);
            int i = 0;
            for (Object obj : (Iterable) value) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                mutableList.set(i, g(mapBeingSearched, str, obj, str2, finalValue, eVarMap, eventMap));
                str = key;
                str2 = placeholder;
                i = i2;
            }
            return mutableList;
        }
        if (!(value instanceof Map)) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        Map map = (Map) value;
        Set setKeySet = map.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            for (Object obj2 : setKeySet) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                if (StringsKt.startsWith$default((String) obj2, "$" + this.eVarAndEventMapsConfiguration.getEventPosition(), false, 2, (Object) null)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                    for (Map.Entry entry : map.entrySet()) {
                        Object key2 = entry.getKey();
                        Intrinsics.checkNotNull(key2, "null cannot be cast to non-null type kotlin.String");
                        linkedHashMap.put(StringsKt.replace$default(StringsKt.replace$default((String) key2, "$" + this.eVarAndEventMapsConfiguration.getEventPosition(), ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null), "\"", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null), entry.getValue());
                    }
                    return e(MapsKt.toMutableMap(MapsKt.plus(eventMap, TypeIntrinsics.asMutableMap(linkedHashMap))), placeholder, finalValue, eVarMap, eventMap);
                }
            }
        }
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        return e(TypeIntrinsics.asMutableMap(value), placeholder, finalValue, eVarMap, eventMap);
    }

    private final List<Triple<List<String>, Map<String, Map<String, Map<String, Number>>>, Map<String, String>>> i(String rawProducts) {
        if (this.productsSeparator.length() == 0) {
            return new ArrayList();
        }
        List listSplit$default = StringsKt.split$default(rawProducts, new String[]{this.productsSeparator}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            List mutableList = CollectionsKt.toMutableList(StringsKt.split$default((String) it.next(), new String[]{this.dataSeparator}, false, 0, 6, (Object) null));
            if (((CharSequence) mutableList.get(3)).length() == 0) {
                mutableList.set(3, "0.00");
            }
            if (mutableList.size() <= this.eVarAndEventMapsConfiguration.getEVarPosition()) {
                return new ArrayList();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = StringsKt.split$default((CharSequence) mutableList.remove(this.eVarAndEventMapsConfiguration.getEVarPosition()), new String[]{this.eVarAndEventMapsConfiguration.getEVarDataSeparator()}, false, 0, 6, (Object) null).iterator();
            while (it2.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((String) it2.next(), new String[]{this.eVarAndEventMapsConfiguration.getEVarKeyValueSeparator()}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() >= 2) {
                    linkedHashMap.put(listSplit$default2.get(0), listSplit$default2.get(1));
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it3 = StringsKt.split$default((CharSequence) mutableList.remove(this.eVarAndEventMapsConfiguration.getEventPosition()), new String[]{this.eVarAndEventMapsConfiguration.getEventDataSeparator()}, false, 0, 6, (Object) null).iterator();
            while (it3.hasNext()) {
                List listSplit$default3 = StringsKt.split$default((String) it3.next(), new String[]{this.eVarAndEventMapsConfiguration.getEventKeyValueSeparator()}, false, 0, 6, (Object) null);
                if (((CharSequence) listSplit$default3.get(0)).length() != 0) {
                    String str = (String) listSplit$default3.get(0);
                    Object intOrNull = StringsKt.toIntOrNull((String) listSplit$default3.get(1));
                    if (intOrNull == null) {
                        intOrNull = Double.valueOf(Double.parseDouble((String) listSplit$default3.get(1)));
                    }
                    String strB = b(str);
                    Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("value", intOrNull)});
                    if (linkedHashMap2.containsKey(strB)) {
                        Map map = (Map) linkedHashMap2.get(strB);
                        if (map != null) {
                            map.put(str, mapMutableMapOf);
                        }
                    } else {
                        linkedHashMap2.put(strB, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(str, mapMutableMapOf)}));
                    }
                }
            }
            arrayList.add(new Triple(mutableList, linkedHashMap2, linkedHashMap));
        }
        return CollectionsKt.toMutableList(arrayList);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMasterKey() {
        return this.masterKey;
    }

    @NotNull
    public final List<Map<String, Object>> h(@Nullable String rawProducts) {
        if (rawProducts == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Map<String, Object> mapD = d();
        List<Triple<List<String>, Map<String, Map<String, Map<String, Number>>>, Map<String, String>>> listI = i(rawProducts);
        if (listI.isEmpty()) {
            return CollectionsKt.listOf(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("errorMessage", "Unable to format products"), TuplesKt.to(f.KEY_PRODUCTS, rawProducts)}));
        }
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            Map<String, Object> mutableMap = MapsKt.toMutableMap(mapD);
            int i = 0;
            Map<String, Object> mapE = mutableMap;
            for (Object obj : (Iterable) triple.getFirst()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                d dVar = this;
                mapE = dVar.e(mapE, String.valueOf(i), (String) obj, MapsKt.emptyMap(), (Map) triple.getSecond());
                i = i2;
            }
            d dVar2 = this;
            arrayList.add(MapsKt.toMutableMap(f(dVar2, mapE, String.valueOf(dVar2.eVarAndEventMapsConfiguration.getEVarPosition()), ResidentOffersDataFactory.EMPTY_STRING, (Map) triple.getThird(), null, 16, null)));
            this = dVar2;
        }
        return arrayList;
    }
}
