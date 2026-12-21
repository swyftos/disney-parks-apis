package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.collect.Sets;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AffiliationSummaryCompactResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J*\u0010\u000b\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010H\u0002¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/service/model/AffiliationSummaryCompactResponseDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/service/model/AffiliationSummaryCompactResponse;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "deserializeAffiliationsSubTypes", "", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "Ljava/util/HashSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", "Lkotlin/collections/HashSet;", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAffiliationSummaryCompactResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AffiliationSummaryCompactResponse.kt\ncom/disney/wdpro/service/model/AffiliationSummaryCompactResponseDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1855#2,2:71\n1855#2,2:73\n1549#2:75\n1620#2,3:76\n*S KotlinDebug\n*F\n+ 1 AffiliationSummaryCompactResponse.kt\ncom/disney/wdpro/service/model/AffiliationSummaryCompactResponseDeserializer\n*L\n38#1:71,2\n42#1:73,2\n58#1:75\n58#1:76,3\n*E\n"})
public final class AffiliationSummaryCompactResponseDeserializer implements JsonDeserializer<AffiliationSummaryCompactResponse> {
    public static final String AFFILIATION_TYPE_COMPACT_FIELD = "affiliationTypeCompact";
    public static final String COMPACT_AFFILIATIONS_SUBTYPES_FIELD = "compactAffiliationsSubtypes";
    public static final String SUBTYPES_FIELD = "subtypes";
    public static final String TYPE_FIELD = "type";

    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public AffiliationSummaryCompactResponse m1163deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        JsonObject asJsonObject;
        HashSet hashSetNewHashSet = Sets.newHashSet();
        HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> hashSetNewHashSet2 = Sets.newHashSet();
        if (json != null && (asJsonObject = json.getAsJsonObject()) != null) {
            JsonArray asJsonArray = asJsonObject.getAsJsonArray(AFFILIATION_TYPE_COMPACT_FIELD);
            if (asJsonArray != null) {
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(AFFILIATION_TYPE_COMPACT_FIELD)");
                Iterator it = asJsonArray.iterator();
                while (it.hasNext()) {
                    hashSetNewHashSet.add(Affiliations.Affiliation.AffiliationType.INSTANCE.enumValue(((JsonElement) it.next()).getAsString()));
                }
            }
            JsonArray<JsonElement> asJsonArray2 = asJsonObject.getAsJsonArray(COMPACT_AFFILIATIONS_SUBTYPES_FIELD);
            if (asJsonArray2 != null) {
                Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(COMPACT_A…ILIATIONS_SUBTYPES_FIELD)");
                for (JsonElement jsonElement : asJsonArray2) {
                    Intrinsics.checkNotNullExpressionValue(hashSetNewHashSet2, COMPACT_AFFILIATIONS_SUBTYPES_FIELD);
                    deserializeAffiliationsSubTypes(jsonElement, hashSetNewHashSet2);
                }
            }
        }
        return new AffiliationSummaryCompactResponse(hashSetNewHashSet, hashSetNewHashSet2);
    }

    private final void deserializeAffiliationsSubTypes(JsonElement json, HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes) {
        JsonObject asJsonObject;
        if (json == null || (asJsonObject = json.getAsJsonObject()) == null) {
            return;
        }
        Affiliations.Affiliation.AffiliationWithSubtypes affiliationWithSubtypes = new Affiliations.Affiliation.AffiliationWithSubtypes();
        affiliationWithSubtypes.setType(Affiliations.Affiliation.AffiliationType.INSTANCE.enumValue(asJsonObject.get("type").getAsString()));
        JsonArray asJsonArray = asJsonObject.getAsJsonArray(SUBTYPES_FIELD);
        Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(SUBTYPES_FIELD)");
        List listFilterNotNull = CollectionsKt.filterNotNull(asJsonArray);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(Affiliations.Affiliation.AffiliationSubtype.INSTANCE.enumValue(((JsonElement) it.next()).getAsString()));
        }
        affiliationWithSubtypes.setSubtypes(CollectionsKt.toMutableList(arrayList));
        compactAffiliationsSubtypes.add(affiliationWithSubtypes);
    }
}
