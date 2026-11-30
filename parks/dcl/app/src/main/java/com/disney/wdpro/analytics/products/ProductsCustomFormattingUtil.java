package com.disney.wdpro.analytics.products;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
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
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProductsCustomFormattingUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0013H\u0002J|\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00192,\b\u0002\u0010\u001a\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u00190\u00190\u0019H\u0002J\u0080\u0001\u0010\u001c\u001a\u00020\u00012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00192*\u0010\u001a\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u00190\u00190\u0019H\u0002J\"\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00130 2\b\u0010!\u001a\u0004\u0018\u00010\u0006J^\u0010\"\u001aP\u0012L\u0012J\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060#\u0012(\u0012&\u0012\u0004\u0012\u00020\u0006\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u00130\u00130\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00130$0#2\u0006\u0010!\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/analytics/products/ProductsCustomFormattingUtil;", "", "productsConfiguration", "Lcom/disney/wdpro/analytics/products/ProductsConfiguration;", "(Lcom/disney/wdpro/analytics/products/ProductsConfiguration;)V", "dataSeparator", "", "eVarAndEventMapsConfiguration", "Lcom/disney/wdpro/analytics/products/EVarAndEventMapsConfiguration;", "gson", "Lcom/google/gson/Gson;", "masterKey", "getMasterKey", "()Ljava/lang/String;", "productsSeparator", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "calculateEventNameRangeAsString", "eventName", "getTemplateMap", "", "mapSearchAndReplace", "mapBeingSearched", "placeholder", "finalValue", "eVarMap", "", "eventMap", "", "mapSearchAndReplaceSubProcessor", "key", "value", "parseProducts", "", "rawProducts", "rawProductsToProductListInfo", "", "Lkotlin/Triple;", "Companion", "analytics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Singleton
@Instrumented
@SourceDebugExtension({"SMAP\nProductsCustomFormattingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductsCustomFormattingUtil.kt\ncom/disney/wdpro/analytics/products/ProductsCustomFormattingUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,288:1\n1#2:289\n1855#3:290\n1864#3,3:291\n1856#3:294\n1549#3:295\n1620#3,2:296\n1855#3,2:298\n1855#3,2:300\n1622#3:302\n1238#3,4:305\n1864#3,3:309\n1747#3,3:312\n1238#3,4:317\n442#4:303\n392#4:304\n457#4:315\n403#4:316\n*S KotlinDebug\n*F\n+ 1 ProductsCustomFormattingUtil.kt\ncom/disney/wdpro/analytics/products/ProductsCustomFormattingUtil\n*L\n72#1:290\n75#1:291,3\n72#1:294\n115#1:295\n115#1:296,2\n125#1:298,2\n135#1:300,2\n115#1:302\n176#1:305,4\n211#1:309,3\n218#1:312,3\n220#1:317,4\n176#1:303\n176#1:304\n220#1:315\n220#1:316\n*E\n"})
public final class ProductsCustomFormattingUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ProductsConfiguration defaultConfig = new ProductsConfiguration(new TemplateCustomConfiguration("productListItems", AnalyticsConstants.ANALYTICS_DELIMITER, Constants.SEMICOLON, CollectionsKt.listOf((Object[]) new DynamicDataConfiguration[]{new DynamicDataConfiguration(5, "key-value", ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR, "=", null, null, null, 112, null), new DynamicDataConfiguration(4, "event", ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR, "=", "value", "100", "event$0to$1")})), "{\"productCategories\":[{\"categoryID\":\"$0\"}],\"SKU\":\"$1\",\"name\":\"\",\"priceTotal\":$3,\"quantity\":$2,\"currencyCode\":\"USD\",\"_experience\":{\"analytics\":{$4\"customDimensions\":{\"eVars\":$5}}}}");
    private final String dataSeparator;
    private final EVarAndEventMapsConfiguration eVarAndEventMapsConfiguration;
    private final Gson gson;
    private final String masterKey;
    private final String productsSeparator;
    private final String template;

    public ProductsCustomFormattingUtil(ProductsConfiguration productsConfiguration) {
        String str;
        String str2;
        EVarAndEventMapsConfiguration eVarAndEventMapsConfiguration;
        Intrinsics.checkNotNullParameter(productsConfiguration, "productsConfiguration");
        Gson gsonCreate = new GsonBuilder().setLenient().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "GsonBuilder().setLenient().create()");
        this.gson = gsonCreate;
        String masterKey = productsConfiguration.getTemplateCustomConfiguration().getMasterKey();
        masterKey = masterKey.length() <= 0 ? null : masterKey;
        this.masterKey = masterKey == null ? "productList" : masterKey;
        this.productsSeparator = productsConfiguration.getTemplateCustomConfiguration().getProductsSeparator();
        this.dataSeparator = productsConfiguration.getTemplateCustomConfiguration().getDataSeparator();
        this.template = productsConfiguration.getTemplate();
        if (productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().isEmpty()) {
            eVarAndEventMapsConfiguration = new EVarAndEventMapsConfiguration(0, null, null, null, 0, null, null, null, null, null, null, 2047, null);
        } else {
            int position = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(0).getPosition();
            String type = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(0).getType();
            String dataSeparator = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(0).getDataSeparator();
            String keyValueSeparator = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(0).getKeyValueSeparator();
            int position2 = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(1).getPosition();
            String type2 = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(1).getType();
            String dataSeparator2 = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(1).getDataSeparator();
            String keyValueSeparator2 = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(1).getKeyValueSeparator();
            String valueKey = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(1).getValueKey();
            valueKey = valueKey == null ? "null" : valueKey;
            String eventGroupingRange = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(1).getEventGroupingRange();
            eventGroupingRange = eventGroupingRange == null ? "null" : eventGroupingRange;
            String eventGroupingName = productsConfiguration.getTemplateCustomConfiguration().getDynamicDataConfiguration().get(1).getEventGroupingName();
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

    public final String getMasterKey() {
        return this.masterKey;
    }

    public final List<Map<String, Object>> parseProducts(String rawProducts) {
        if (rawProducts == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Map<String, Object> templateMap = getTemplateMap();
        List<Triple<List<String>, Map<String, Map<String, Map<String, Number>>>, Map<String, String>>> listRawProductsToProductListInfo = rawProductsToProductListInfo(rawProducts);
        if (listRawProductsToProductListInfo.isEmpty()) {
            return CollectionsKt.listOf(MapsKt.mutableMapOf(TuplesKt.to("errorMessage", "Unable to format products"), TuplesKt.to(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PRODUCTS, rawProducts)));
        }
        Iterator<T> it = listRawProductsToProductListInfo.iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            Map<String, Object> mutableMap = MapsKt.toMutableMap(templateMap);
            int i = 0;
            Map<String, Object> mapMapSearchAndReplace = mutableMap;
            for (Object obj : (Iterable) triple.getFirst()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ProductsCustomFormattingUtil productsCustomFormattingUtil = this;
                mapMapSearchAndReplace = productsCustomFormattingUtil.mapSearchAndReplace(mapMapSearchAndReplace, String.valueOf(i), (String) obj, MapsKt.emptyMap(), (Map) triple.getSecond());
                i = i2;
            }
            ProductsCustomFormattingUtil productsCustomFormattingUtil2 = this;
            arrayList.add(MapsKt.toMutableMap(mapSearchAndReplace$default(productsCustomFormattingUtil2, mapMapSearchAndReplace, String.valueOf(productsCustomFormattingUtil2.eVarAndEventMapsConfiguration.getEVarPosition()), "", (Map) triple.getThird(), null, 16, null)));
            this = productsCustomFormattingUtil2;
        }
        return arrayList;
    }

    private final Map<String, Object> getTemplateMap() {
        if (this.template.length() == 0) {
            return new LinkedHashMap();
        }
        Gson gson = this.gson;
        String str = this.template;
        Object objFromJson = gson == null ? gson.fromJson(str, Map.class) : GsonInstrumentation.fromJson(gson, str, Map.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        return TypeIntrinsics.asMutableMap(objFromJson);
    }

    private final List<Triple<List<String>, Map<String, Map<String, Map<String, Number>>>, Map<String, String>>> rawProductsToProductListInfo(String rawProducts) {
        if (this.productsSeparator.length() == 0) {
            return new ArrayList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) rawProducts, new String[]{this.productsSeparator}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            List mutableList = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) it.next(), new String[]{this.dataSeparator}, false, 0, 6, (Object) null));
            if (((CharSequence) mutableList.get(3)).length() == 0) {
                mutableList.set(3, "0.00");
            }
            if (mutableList.size() <= this.eVarAndEventMapsConfiguration.getEVarPosition()) {
                return new ArrayList();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = StringsKt.split$default((CharSequence) mutableList.remove(this.eVarAndEventMapsConfiguration.getEVarPosition()), new String[]{this.eVarAndEventMapsConfiguration.getEVarDataSeparator()}, false, 0, 6, (Object) null).iterator();
            while (it2.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) it2.next(), new String[]{this.eVarAndEventMapsConfiguration.getEVarKeyValueSeparator()}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() >= 2) {
                    linkedHashMap.put(listSplit$default2.get(0), listSplit$default2.get(1));
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it3 = StringsKt.split$default((CharSequence) mutableList.remove(this.eVarAndEventMapsConfiguration.getEventPosition()), new String[]{this.eVarAndEventMapsConfiguration.getEventDataSeparator()}, false, 0, 6, (Object) null).iterator();
            while (it3.hasNext()) {
                List listSplit$default3 = StringsKt.split$default((CharSequence) it3.next(), new String[]{this.eVarAndEventMapsConfiguration.getEventKeyValueSeparator()}, false, 0, 6, (Object) null);
                if (((CharSequence) listSplit$default3.get(0)).length() != 0) {
                    String str = (String) listSplit$default3.get(0);
                    Object intOrNull = StringsKt.toIntOrNull((String) listSplit$default3.get(1));
                    if (intOrNull == null) {
                        intOrNull = Double.valueOf(Double.parseDouble((String) listSplit$default3.get(1)));
                    }
                    String strCalculateEventNameRangeAsString = calculateEventNameRangeAsString(str);
                    Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("value", intOrNull));
                    if (linkedHashMap2.containsKey(strCalculateEventNameRangeAsString)) {
                        Map map = (Map) linkedHashMap2.get(strCalculateEventNameRangeAsString);
                        if (map != null) {
                            map.put(str, mapMutableMapOf);
                        }
                    } else {
                        linkedHashMap2.put(strCalculateEventNameRangeAsString, MapsKt.mutableMapOf(TuplesKt.to(str, mapMutableMapOf)));
                    }
                }
            }
            arrayList.add(new Triple(mutableList, linkedHashMap2, linkedHashMap));
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Map mapSearchAndReplace$default(ProductsCustomFormattingUtil productsCustomFormattingUtil, Map map, String str, String str2, Map map2, Map map3, int i, Object obj) {
        if ((i & 8) != 0) {
            map2 = MapsKt.emptyMap();
        }
        Map map4 = map2;
        if ((i & 16) != 0) {
            map3 = MapsKt.emptyMap();
        }
        return productsCustomFormattingUtil.mapSearchAndReplace(map, str, str2, map4, map3);
    }

    private final Object mapSearchAndReplaceSubProcessor(Map<String, Object> mapBeingSearched, String key, Object value, String placeholder, String finalValue, Map<String, String> eVarMap, Map<String, ? extends Map<String, ? extends Map<String, ? extends Number>>> eventMap) {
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
                mutableList.set(i, mapSearchAndReplaceSubProcessor(mapBeingSearched, str, obj, str2, finalValue, eVarMap, eventMap));
                str = key;
                str2 = placeholder;
                i = i2;
            }
            return mutableList;
        }
        if (value instanceof Map) {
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
                            linkedHashMap.put(StringsKt.replace$default(StringsKt.replace$default((String) key2, "$" + this.eVarAndEventMapsConfiguration.getEventPosition(), "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), entry.getValue());
                        }
                        return mapSearchAndReplace(MapsKt.toMutableMap(MapsKt.plus(eventMap, TypeIntrinsics.asMutableMap(linkedHashMap))), placeholder, finalValue, eVarMap, eventMap);
                    }
                }
            }
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            return mapSearchAndReplace(TypeIntrinsics.asMutableMap(value), placeholder, finalValue, eVarMap, eventMap);
        }
        return "";
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private final String calculateEventNameRangeAsString(String eventName) {
        int iIntValue;
        String str;
        try {
            int i = Integer.parseInt(StringsKt.replace$default(eventName, "event", "", false, 4, (Object) null));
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

    /* JADX INFO: compiled from: ProductsCustomFormattingUtil.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/analytics/products/ProductsCustomFormattingUtil$Companion;", "", "()V", "defaultConfig", "Lcom/disney/wdpro/analytics/products/ProductsConfiguration;", "getDefaultConfig", "()Lcom/disney/wdpro/analytics/products/ProductsConfiguration;", "analytics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductsConfiguration getDefaultConfig() {
            return ProductsCustomFormattingUtil.defaultConfig;
        }
    }

    private final Map<String, Object> mapSearchAndReplace(Map<String, Object> mapBeingSearched, String placeholder, String finalValue, Map<String, String> eVarMap, Map<String, ? extends Map<String, ? extends Map<String, ? extends Number>>> eventMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapBeingSearched.size()));
        Iterator<T> it = mapBeingSearched.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), mapSearchAndReplaceSubProcessor(mapBeingSearched, (String) entry.getKey(), entry.getValue(), placeholder, finalValue, eVarMap, eventMap));
        }
        return TypeIntrinsics.asMutableMap(linkedHashMap);
    }
}
