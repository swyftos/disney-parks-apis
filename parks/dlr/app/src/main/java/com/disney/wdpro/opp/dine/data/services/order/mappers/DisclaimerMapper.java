package com.disney.wdpro.opp.dine.data.services.order.mappers;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppUserAttributes;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TypeDisclaimer;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.venuenext.vnfmdata.data.ItemCategoriesMapper;
import com.venuenext.vnfmdata.data.ProductCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a6\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001c\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0011"}, d2 = {"getMenuDisclaimers", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppDisclaimer;", "categories", "Lcom/venuenext/vnfmdata/data/ProductCategory;", "gson", "Lcom/google/gson/Gson;", "filterProductDisclaimers", "productCategories", "Lcom/venuenext/vnfmdata/data/ItemCategoriesMapper$List;", "majorCategoriesMap", "", "", "buildUserAttributesFromJsonObject", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppUserAttributes;", "userAttributes", "Lorg/json/JSONObject;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "DisclaimerMapper")
@Instrumented
@SourceDebugExtension({"SMAP\nVnDisclaimerMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VnDisclaimerMapper.kt\ncom/disney/wdpro/opp/dine/data/services/order/mappers/DisclaimerMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n774#2:93\n865#2,2:94\n1617#2,9:96\n1869#2:105\n774#2:106\n865#2,2:107\n1870#2:110\n1626#2:111\n1#3:109\n1#3:112\n*S KotlinDebug\n*F\n+ 1 VnDisclaimerMapper.kt\ncom/disney/wdpro/opp/dine/data/services/order/mappers/DisclaimerMapper\n*L\n32#1:93\n32#1:94,2\n33#1:96,9\n33#1:105\n37#1:106\n37#1:107,2\n33#1:110\n33#1:111\n33#1:109\n*E\n"})
public final class DisclaimerMapper {
    private static final OppUserAttributes buildUserAttributesFromJsonObject(JSONObject jSONObject, Gson gson) throws JsonSyntaxException {
        if (jSONObject == null) {
            return null;
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        return (OppUserAttributes) (gson == null ? gson.fromJson(string, OppUserAttributes.class) : GsonInstrumentation.fromJson(gson, string, OppUserAttributes.class));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonSyntaxException */
    @NotNull
    public static final List<OppDisclaimer> filterProductDisclaimers(@NotNull ItemCategoriesMapper.List list, @Nullable Map<String, ? extends ProductCategory> map, @NotNull Gson gson) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(list, "productCategories");
        Intrinsics.checkNotNullParameter(gson, "gson");
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty() && map != null && !map.isEmpty()) {
            Iterator it = list.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ProductCategory productCategory = map.get(((ItemCategoriesMapper) it.next()).getCategoryUuid());
                if (productCategory != null) {
                    try {
                        OppUserAttributes oppUserAttributesBuildUserAttributesFromJsonObject = buildUserAttributesFromJsonObject(productCategory.getUserAttributes(), gson);
                        if ((oppUserAttributesBuildUserAttributesFromJsonObject != null ? oppUserAttributesBuildUserAttributesFromJsonObject.getDisclaimers() : null) != null) {
                            arrayList.addAll(oppUserAttributesBuildUserAttributesFromJsonObject.getDisclaimers());
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonSyntaxException */
    @NotNull
    public static final List<OppDisclaimer> getMenuDisclaimers(@NotNull List<? extends ProductCategory> list, @NotNull Gson gson) throws JsonSyntaxException {
        Boolean boolValueOf;
        List<OppDisclaimer> disclaimers;
        Intrinsics.checkNotNullParameter(list, "categories");
        Intrinsics.checkNotNullParameter(gson, "gson");
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((ProductCategory) obj).isMajor()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            try {
                OppUserAttributes oppUserAttributesBuildUserAttributesFromJsonObject = buildUserAttributesFromJsonObject(((ProductCategory) it.next()).getUserAttributes(), gson);
                if (oppUserAttributesBuildUserAttributesFromJsonObject == null || (disclaimers = oppUserAttributesBuildUserAttributesFromJsonObject.getDisclaimers()) == null) {
                    boolValueOf = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : disclaimers) {
                        if (((OppDisclaimer) obj2).getType() == TypeDisclaimer.DISCLAIMER) {
                            arrayList4.add(obj2);
                        }
                    }
                    boolValueOf = Boolean.valueOf(arrayList.addAll(arrayList4));
                }
                if (boolValueOf != null) {
                    arrayList3.add(boolValueOf);
                }
            } catch (Exception unused) {
                return CollectionsKt.emptyList();
            }
        }
        return arrayList;
    }
}
