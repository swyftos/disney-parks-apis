package com.google.android.gms.tagmanager;

import android.content.Context;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@ShowFirstParty
@VisibleForTesting
public final class zzgk extends zzgh {
    private static final String ID = com.google.android.gms.internal.gtm.zza.UNIVERSAL_ANALYTICS.toString();
    private static final String zzalx = com.google.android.gms.internal.gtm.zzb.ACCOUNT.toString();
    private static final String zzaly = com.google.android.gms.internal.gtm.zzb.ANALYTICS_PASS_THROUGH.toString();
    private static final String zzalz = com.google.android.gms.internal.gtm.zzb.ENABLE_ECOMMERCE.toString();
    private static final String zzama = com.google.android.gms.internal.gtm.zzb.ECOMMERCE_USE_DATA_LAYER.toString();
    private static final String zzamb = com.google.android.gms.internal.gtm.zzb.ECOMMERCE_MACRO_DATA.toString();
    private static final String zzamc = com.google.android.gms.internal.gtm.zzb.ANALYTICS_FIELDS.toString();
    private static final String zzamd = com.google.android.gms.internal.gtm.zzb.TRACK_TRANSACTION.toString();
    private static final String zzame = com.google.android.gms.internal.gtm.zzb.TRANSACTION_DATALAYER_MAP.toString();
    private static final String zzamf = com.google.android.gms.internal.gtm.zzb.TRANSACTION_ITEM_DATALAYER_MAP.toString();
    private static final List<String> zzamg = Arrays.asList(ProductAction.ACTION_DETAIL, ProductAction.ACTION_CHECKOUT, ProductAction.ACTION_CHECKOUT_OPTION, "click", ProductAction.ACTION_ADD, ProductAction.ACTION_REMOVE, ProductAction.ACTION_PURCHASE, ProductAction.ACTION_REFUND);
    private static final Pattern zzamh = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzami = Pattern.compile("metric(\\d+)");
    private static Map<String, String> zzamj;
    private static Map<String, String> zzamk;
    private final DataLayer zzaed;
    private final Set<String> zzaml;
    private final zzgf zzamm;

    public zzgk(Context context, DataLayer dataLayer) {
        this(context, dataLayer, new zzgf(context));
    }

    @VisibleForTesting
    private zzgk(Context context, DataLayer dataLayer, zzgf zzgfVar) {
        super(ID, new String[0]);
        this.zzaed = dataLayer;
        this.zzamm = zzgfVar;
        HashSet hashSet = new HashSet();
        this.zzaml = hashSet;
        hashSet.add("");
        hashSet.add("0");
        hashSet.add("false");
    }

    private static boolean zzc(Map<String, com.google.android.gms.internal.gtm.zzl> map, String str) {
        com.google.android.gms.internal.gtm.zzl zzlVar = map.get(str);
        if (zzlVar == null) {
            return false;
        }
        return zzgj.zzg(zzlVar).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0209 A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0216 A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0225 A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0234 A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0248 A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x025b A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x026f A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x027b A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0060  */
    /* JADX WARN: Code duplicated, block: B:217:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:? A[LOOP:2: B:71:0x0179->B:218:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Code duplicated, block: B:77:0x019b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d6 A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01e7 A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01fa A[Catch: RuntimeException -> 0x01ef, TryCatch #4 {RuntimeException -> 0x01ef, blocks: (B:89:0x01d0, B:91:0x01d6, B:93:0x01e7, B:96:0x01f2, B:98:0x01fa, B:99:0x0201, B:101:0x0209, B:102:0x0210, B:104:0x0216, B:105:0x021d, B:107:0x0225, B:108:0x022c, B:110:0x0234, B:111:0x023f, B:113:0x0248, B:114:0x0253, B:116:0x025b, B:117:0x0266, B:119:0x026f, B:121:0x0280, B:120:0x027b), top: B:205:0x01d0 }] */
    @Override // com.google.android.gms.tagmanager.zzgh
    public final void zzd(Map<String, com.google.android.gms.internal.gtm.zzl> map) throws Throwable {
        Map<String, String> mapZzi;
        Map<String, String> mapZzi2;
        Map map2;
        Map map3;
        List list;
        ProductAction productAction;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Iterator it;
        Tracker trackerZzbm = this.zzamm.zzbm("_GTM_DEFAULT_TRACKER_");
        trackerZzbm.enableAdvertisingIdCollection(zzc(map, "collect_adid"));
        List<Map> list2 = null;
        if (zzc(map, zzalz)) {
            HitBuilders.ScreenViewBuilder screenViewBuilder = new HitBuilders.ScreenViewBuilder();
            Map<String, String> mapZzj = zzj(map.get(zzamc));
            screenViewBuilder.setAll(mapZzj);
            if (zzc(map, zzama)) {
                Object obj10 = this.zzaed.get("ecommerce");
                if (obj10 instanceof Map) {
                    map2 = (Map) obj10;
                } else {
                    map2 = null;
                }
            } else {
                Object objZzh = zzgj.zzh(map.get(zzamb));
                if (objZzh instanceof Map) {
                    map2 = (Map) objZzh;
                } else {
                    map2 = null;
                }
            }
            if (map2 != null) {
                String str = mapZzj.get("&cu");
                if (str == null) {
                    str = (String) map2.get("currencyCode");
                }
                if (str != null) {
                    screenViewBuilder.set("&cu", str);
                }
                Object obj11 = map2.get("impressions");
                if (obj11 instanceof List) {
                    for (Map map4 : (List) obj11) {
                        try {
                            screenViewBuilder.addImpression(zzf(map4), (String) map4.get("list"));
                        } catch (RuntimeException e) {
                            String strValueOf = String.valueOf(e.getMessage());
                            zzdi.zzav(strValueOf.length() != 0 ? "Failed to extract a product from DataLayer. ".concat(strValueOf) : new String("Failed to extract a product from DataLayer. "));
                        }
                    }
                }
                if (map2.containsKey("promoClick")) {
                    list2 = (List) ((Map) map2.get("promoClick")).get("promotions");
                } else if (map2.containsKey("promoView")) {
                    list2 = (List) ((Map) map2.get("promoView")).get("promotions");
                }
                if (list2 != null) {
                    for (Map map5 : list2) {
                        try {
                            Promotion promotion = new Promotion();
                            String str2 = (String) map5.get(AnalyticsConstants.EVENT_ID);
                            if (str2 != null) {
                                promotion.setId(str2);
                            }
                            String str3 = (String) map5.get(AppMeasurementSdk.ConditionalUserProperty.NAME);
                            if (str3 != null) {
                                promotion.setName(str3);
                            }
                            String str4 = (String) map5.get("creative");
                            if (str4 != null) {
                                promotion.setCreative(str4);
                            }
                            String str5 = (String) map5.get("position");
                            if (str5 != null) {
                                promotion.setPosition(str5);
                            }
                            screenViewBuilder.addPromotion(promotion);
                        } catch (RuntimeException e2) {
                            String strValueOf2 = String.valueOf(e2.getMessage());
                            zzdi.zzav(strValueOf2.length() != 0 ? "Failed to extract a promotion from DataLayer. ".concat(strValueOf2) : new String("Failed to extract a promotion from DataLayer. "));
                        }
                    }
                    if (map2.containsKey("promoClick")) {
                        screenViewBuilder.set("&promoa", "click");
                    } else {
                        screenViewBuilder.set("&promoa", "view");
                        for (String str6 : zzamg) {
                            if (map2.containsKey(str6)) {
                                map3 = (Map) map2.get(str6);
                                list = (List) map3.get(OnBoardMetricsAnalyticsConstants.PRODUCTS);
                                if (list != null) {
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        try {
                                            screenViewBuilder.addProduct(zzf((Map) it.next()));
                                        } catch (RuntimeException e3) {
                                            String strValueOf3 = String.valueOf(e3.getMessage());
                                            zzdi.zzav(strValueOf3.length() != 0 ? "Failed to extract a product from DataLayer. ".concat(strValueOf3) : new String("Failed to extract a product from DataLayer. "));
                                        }
                                    }
                                }
                                try {
                                    if (map3.containsKey("actionField")) {
                                        Map map6 = (Map) map3.get("actionField");
                                        productAction = new ProductAction(str6);
                                        obj = map6.get(AnalyticsConstants.EVENT_ID);
                                        if (obj != null) {
                                            productAction.setTransactionId(String.valueOf(obj));
                                        }
                                        obj2 = map6.get("affiliation");
                                        if (obj2 != null) {
                                            productAction.setTransactionAffiliation(String.valueOf(obj2));
                                        }
                                        obj3 = map6.get("coupon");
                                        if (obj3 != null) {
                                            productAction.setTransactionCouponCode(String.valueOf(obj3));
                                        }
                                        obj4 = map6.get("list");
                                        if (obj4 != null) {
                                            productAction.setProductActionList(String.valueOf(obj4));
                                        }
                                        obj5 = map6.get("option");
                                        if (obj5 != null) {
                                            productAction.setCheckoutOptions(String.valueOf(obj5));
                                        }
                                        obj6 = map6.get("revenue");
                                        if (obj6 != null) {
                                            productAction.setTransactionRevenue(zzm(obj6).doubleValue());
                                        }
                                        obj7 = map6.get("tax");
                                        if (obj7 != null) {
                                            productAction.setTransactionTax(zzm(obj7).doubleValue());
                                        }
                                        obj8 = map6.get("shipping");
                                        if (obj8 != null) {
                                            productAction.setTransactionShipping(zzm(obj8).doubleValue());
                                        }
                                        obj9 = map6.get("step");
                                        if (obj9 != null) {
                                            productAction.setCheckoutStep(zzn(obj9).intValue());
                                        }
                                    } else {
                                        productAction = new ProductAction(str6);
                                    }
                                    screenViewBuilder.setProductAction(productAction);
                                    break;
                                } catch (RuntimeException e4) {
                                    String strValueOf4 = String.valueOf(e4.getMessage());
                                    zzdi.zzav(strValueOf4.length() != 0 ? "Failed to extract a product action from DataLayer. ".concat(strValueOf4) : new String("Failed to extract a product action from DataLayer. "));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    while (r14.hasNext()) {
                        if (map2.containsKey(str6)) {
                            map3 = (Map) map2.get(str6);
                            list = (List) map3.get(OnBoardMetricsAnalyticsConstants.PRODUCTS);
                            if (list != null) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    screenViewBuilder.addProduct(zzf((Map) it.next()));
                                }
                            }
                            if (map3.containsKey("actionField")) {
                                Map map7 = (Map) map3.get("actionField");
                                productAction = new ProductAction(str6);
                                obj = map7.get(AnalyticsConstants.EVENT_ID);
                                if (obj != null) {
                                    productAction.setTransactionId(String.valueOf(obj));
                                }
                                obj2 = map7.get("affiliation");
                                if (obj2 != null) {
                                    productAction.setTransactionAffiliation(String.valueOf(obj2));
                                }
                                obj3 = map7.get("coupon");
                                if (obj3 != null) {
                                    productAction.setTransactionCouponCode(String.valueOf(obj3));
                                }
                                obj4 = map7.get("list");
                                if (obj4 != null) {
                                    productAction.setProductActionList(String.valueOf(obj4));
                                }
                                obj5 = map7.get("option");
                                if (obj5 != null) {
                                    productAction.setCheckoutOptions(String.valueOf(obj5));
                                }
                                obj6 = map7.get("revenue");
                                if (obj6 != null) {
                                    productAction.setTransactionRevenue(zzm(obj6).doubleValue());
                                }
                                obj7 = map7.get("tax");
                                if (obj7 != null) {
                                    productAction.setTransactionTax(zzm(obj7).doubleValue());
                                }
                                obj8 = map7.get("shipping");
                                if (obj8 != null) {
                                    productAction.setTransactionShipping(zzm(obj8).doubleValue());
                                }
                                obj9 = map7.get("step");
                                if (obj9 != null) {
                                    productAction.setCheckoutStep(zzn(obj9).intValue());
                                }
                            } else {
                                productAction = new ProductAction(str6);
                            }
                            screenViewBuilder.setProductAction(productAction);
                            break;
                        }
                    }
                }
            }
            trackerZzbm.send(screenViewBuilder.build());
            return;
        }
        if (zzc(map, zzaly)) {
            trackerZzbm.send(zzj(map.get(zzamc)));
            return;
        }
        if (zzc(map, zzamd)) {
            String strZzbr = zzbr("transactionId");
            if (strZzbr == null) {
                zzdi.zzav("Cannot find transactionId in data layer.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            try {
                Map<String, String> mapZzj2 = zzj(map.get(zzamc));
                mapZzj2.put("&t", "transaction");
                com.google.android.gms.internal.gtm.zzl zzlVar = map.get(zzame);
                if (zzlVar != null) {
                    mapZzi = zzi(zzlVar);
                } else {
                    if (zzamj == null) {
                        HashMap map8 = new HashMap();
                        map8.put("transactionId", "&ti");
                        map8.put("transactionAffiliation", "&ta");
                        map8.put("transactionTax", "&tt");
                        map8.put("transactionShipping", "&ts");
                        map8.put("transactionTotal", "&tr");
                        map8.put("transactionCurrency", "&cu");
                        zzamj = map8;
                    }
                    mapZzi = zzamj;
                }
                for (Map.Entry<String, String> entry : mapZzi.entrySet()) {
                    zzd(mapZzj2, entry.getValue(), zzbr(entry.getKey()));
                }
                arrayList.add(mapZzj2);
                Object obj12 = this.zzaed.get("transactionProducts");
                if (obj12 != null) {
                    if (!(obj12 instanceof List)) {
                        throw new IllegalArgumentException("transactionProducts should be of type List.");
                    }
                    Iterator it2 = ((List) obj12).iterator();
                    while (it2.hasNext()) {
                        if (!(it2.next() instanceof Map)) {
                            throw new IllegalArgumentException("Each element of transactionProducts should be of type Map.");
                        }
                    }
                    list2 = (List) obj12;
                }
                if (list2 != null) {
                    for (Map map9 : list2) {
                        if (map9.get(AppMeasurementSdk.ConditionalUserProperty.NAME) == null) {
                            zzdi.zzav("Unable to send transaction item hit due to missing 'name' field.");
                            return;
                        }
                        Map<String, String> mapZzj3 = zzj(map.get(zzamc));
                        mapZzj3.put("&t", "item");
                        mapZzj3.put("&ti", strZzbr);
                        com.google.android.gms.internal.gtm.zzl zzlVar2 = map.get(zzamf);
                        if (zzlVar2 != null) {
                            mapZzi2 = zzi(zzlVar2);
                        } else {
                            if (zzamk == null) {
                                HashMap map10 = new HashMap();
                                map10.put(AppMeasurementSdk.ConditionalUserProperty.NAME, "&in");
                                map10.put("sku", "&ic");
                                map10.put("category", "&iv");
                                map10.put("price", "&ip");
                                map10.put("quantity", "&iq");
                                map10.put("currency", "&cu");
                                zzamk = map10;
                            }
                            mapZzi2 = zzamk;
                        }
                        for (Map.Entry<String, String> entry2 : mapZzi2.entrySet()) {
                            zzd(mapZzj3, entry2.getValue(), (String) map9.get(entry2.getKey()));
                        }
                        arrayList.add(mapZzj3);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj13 = arrayList.get(i);
                    i++;
                    trackerZzbm.send((Map) obj13);
                }
                return;
            } catch (IllegalArgumentException e5) {
                zzdi.zza("Unable to send transaction", e5);
                return;
            }
        }
        zzdi.zzac("Ignoring unknown tag.");
    }

    private final String zzbr(String str) {
        Object obj = this.zzaed.get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private static void zzd(Map<String, String> map, String str, String str2) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    private static Product zzf(Map<String, Object> map) {
        Product product = new Product();
        Object obj = map.get(AnalyticsConstants.EVENT_ID);
        if (obj != null) {
            product.setId(String.valueOf(obj));
        }
        Object obj2 = map.get(AppMeasurementSdk.ConditionalUserProperty.NAME);
        if (obj2 != null) {
            product.setName(String.valueOf(obj2));
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            product.setBrand(String.valueOf(obj3));
        }
        Object obj4 = map.get("category");
        if (obj4 != null) {
            product.setCategory(String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            product.setVariant(String.valueOf(obj5));
        }
        Object obj6 = map.get("coupon");
        if (obj6 != null) {
            product.setCouponCode(String.valueOf(obj6));
        }
        Object obj7 = map.get("position");
        if (obj7 != null) {
            product.setPosition(zzn(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            product.setPrice(zzm(obj8).doubleValue());
        }
        Object obj9 = map.get("quantity");
        if (obj9 != null) {
            product.setQuantity(zzn(obj9).intValue());
        }
        for (String str : map.keySet()) {
            Matcher matcher = zzamh.matcher(str);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str)));
                } catch (NumberFormatException unused) {
                    String strValueOf = String.valueOf(str);
                    zzdi.zzac(strValueOf.length() != 0 ? "illegal number in custom dimension value: ".concat(strValueOf) : new String("illegal number in custom dimension value: "));
                }
            } else {
                Matcher matcher2 = zzami.matcher(str);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zzn(map.get(str)).intValue());
                    } catch (NumberFormatException unused2) {
                        String strValueOf2 = String.valueOf(str);
                        zzdi.zzac(strValueOf2.length() != 0 ? "illegal number in custom metric value: ".concat(strValueOf2) : new String("illegal number in custom metric value: "));
                    }
                }
            }
        }
        return product;
    }

    private static Map<String, String> zzi(com.google.android.gms.internal.gtm.zzl zzlVar) {
        Object objZzh = zzgj.zzh(zzlVar);
        if (!(objZzh instanceof Map)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) objZzh).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private final Map<String, String> zzj(com.google.android.gms.internal.gtm.zzl zzlVar) {
        if (zzlVar == null) {
            return new HashMap();
        }
        Map<String, String> mapZzi = zzi(zzlVar);
        if (mapZzi == null) {
            return new HashMap();
        }
        String str = mapZzi.get("&aip");
        if (str != null && this.zzaml.contains(str.toLowerCase())) {
            mapZzi.remove("&aip");
        }
        return mapZzi;
    }

    private static Double zzm(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf) : new String("Cannot convert the object to Double: "));
            }
        }
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf2) : new String("Cannot convert the object to Double: "));
    }

    private static Integer zzn(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf) : new String("Cannot convert the object to Integer: "));
            }
        }
        if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf2) : new String("Cannot convert the object to Integer: "));
    }

    @Override // com.google.android.gms.tagmanager.zzgh, com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.gtm.zzl zzb(Map map) {
        return super.zzb(map);
    }

    @Override // com.google.android.gms.tagmanager.zzgh, com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ boolean zzgw() {
        return super.zzgw();
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ Set zzig() {
        return super.zzig();
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ String zzif() {
        return super.zzif();
    }
}
