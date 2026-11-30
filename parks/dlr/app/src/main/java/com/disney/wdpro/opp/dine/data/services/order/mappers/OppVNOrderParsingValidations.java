package com.disney.wdpro.opp.dine.data.services.order.mappers;

import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\u001a\u0010\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u00020\u0006\u001a\u0010\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u00020\u0006\u001a\f\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0006\u001a\f\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u0006\u001a4\u0010\n\u001a$\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000b*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u001a\u000e\u0010\r\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"COMMA_SEPARATOR", "", "MANDATORY_DATA_LABEL", "OPTIONAL_DATA_LABEL", "getMissingMandatoryData", "", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getMissingOptionalData", "getMissingMandatoryDataError", "getMissingOptionalDataError", "processOppOrderListForMissingFields", "Lkotlin/Pair;", "", "hasOppOrderMissingFields", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "OppVNOrderParsingValidations")
@SourceDebugExtension({"SMAP\nOppVNOrderParsingValidations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OppVNOrderParsingValidations.kt\ncom/disney/wdpro/opp/dine/data/services/order/mappers/OppVNOrderParsingValidations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n3301#2,10:103\n*S KotlinDebug\n*F\n+ 1 OppVNOrderParsingValidations.kt\ncom/disney/wdpro/opp/dine/data/services/order/mappers/OppVNOrderParsingValidations\n*L\n82#1:103,10\n*E\n"})
public final class OppVNOrderParsingValidations {

    @NotNull
    private static final String COMMA_SEPARATOR = ", ";

    @NotNull
    private static final String MANDATORY_DATA_LABEL = "- Mandatory: ";

    @NotNull
    private static final String OPTIONAL_DATA_LABEL = "- Optional: ";

    @NotNull
    public static final List<String> getMissingMandatoryData(@NotNull OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "<this>");
        ArrayList arrayList = new ArrayList();
        if (oppOrder.getId() == null) {
            arrayList.add("orderUuid");
        }
        if (oppOrder.getDateCreated() == null) {
            arrayList.add("dateCreated");
        }
        if (oppOrder.getOrderVisibleUntil() == null) {
            arrayList.add("orderVisibleUntil");
        }
        if (oppOrder.getMenuStartTime() == null) {
            arrayList.add("menuStartTime");
        }
        if (oppOrder.getMenuEndTime() == null) {
            arrayList.add("menuEndTime");
        }
        if (oppOrder.getSubmissionResult() != null && oppOrder.getSubmissionResult().getOrderNumber() != null) {
            return arrayList;
        }
        arrayList.add("orderNumber");
        return arrayList;
    }

    @Nullable
    public static final String getMissingMandatoryDataError(@NotNull OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "<this>");
        List<String> missingMandatoryData = getMissingMandatoryData(oppOrder);
        if (missingMandatoryData.isEmpty()) {
            return null;
        }
        return MANDATORY_DATA_LABEL + CollectionsKt.joinToString$default(missingMandatoryData, COMMA_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public static final List<String> getMissingOptionalData(@NotNull OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "<this>");
        ArrayList arrayList = new ArrayList();
        String standName = oppOrder.getStandName();
        if (standName == null || standName.length() == 0) {
            arrayList.add("standName");
        }
        String standAncestorLocationParkResort = oppOrder.getStandAncestorLocationParkResort();
        if (standAncestorLocationParkResort == null || standAncestorLocationParkResort.length() == 0) {
            arrayList.add("standAncestorLocationParkResort");
        }
        String standAncestorLocationLandArea = oppOrder.getStandAncestorLocationLandArea();
        if (standAncestorLocationLandArea != null && standAncestorLocationLandArea.length() != 0) {
            return arrayList;
        }
        arrayList.add("standAncestorLocationLandArea");
        return arrayList;
    }

    @Nullable
    public static final String getMissingOptionalDataError(@NotNull OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "<this>");
        List<String> missingOptionalData = getMissingOptionalData(oppOrder);
        if (missingOptionalData.isEmpty()) {
            return null;
        }
        return OPTIONAL_DATA_LABEL + CollectionsKt.joinToString$default(missingOptionalData, COMMA_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @Nullable
    public static final String hasOppOrderMissingFields(@Nullable OppOrder oppOrder) {
        if (oppOrder != null) {
            return getMissingMandatoryDataError(oppOrder);
        }
        return null;
    }

    @NotNull
    public static final Pair<Map<String, String>, List<OppOrder>> processOppOrderListForMissingFields(@Nullable List<OppOrder> list) {
        Pair pair;
        HashMap map = new HashMap();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                OppOrder oppOrder = (OppOrder) obj;
                String missingMandatoryDataError = getMissingMandatoryDataError(oppOrder);
                List listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{missingMandatoryDataError, getMissingOptionalDataError(oppOrder)});
                if (!listListOfNotNull.isEmpty()) {
                    map.put(oppOrder.getId(), CollectionsKt.joinToString$default(listListOfNotNull, COMMA_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                }
                if (missingMandatoryDataError != null) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            pair = new Pair(arrayList, arrayList2);
        } else {
            pair = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        return new Pair<>(map, (List) pair.component2());
    }
}
