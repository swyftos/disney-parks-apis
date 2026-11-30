package com.disney.commerce.hkdlcommercelib.models.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.PoiInformationEntity;
import com.disney.commerce.hkdlcommercelib.domain.ShowInformationSummaryEntity;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.hkdlcore.data.model.OnePlatformImportantDetail;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.utilities.DateTimeUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityParkLocationDisplay;
import com.disney.wdpro.facility.model.Schedule;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\b\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0016\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003\u001a\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003*\b\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003\u001a\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002\u001a\n\u0010\u000f\u001a\u00020\u0010*\u00020\u0011\u001a\n\u0010\u0012\u001a\u00020\u0010*\u00020\u0011\u001a.\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0001¨\u0006\u0018"}, d2 = {"mapToPoiInformationEntityList", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationEntity;", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "context", "Landroid/content/Context;", "toPoiInformationEntity", "mapToShowInformationSummaryEntityList", "Lcom/disney/commerce/hkdlcommercelib/domain/ShowInformationSummaryEntity;", "toShowInformationSummaryEntity", "getPoiInfoFromResponse", "poiInfo", "Lcom/disney/commerce/hkdlcommercelib/models/responses/POIInfo;", "isTimeBoundDPA", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductDetail;", "isDPAShowAndContainsTimeslot", "convertToSectionItem", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSectionItem;", "importantDetailsKey", "importantDetails", "Lcom/disney/hkdlcore/data/model/OnePlatformImportantDetail;", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHKDLProductCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLProductCatalog.kt\ncom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalogKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,500:1\n1491#2:501\n1516#2,3:502\n1519#2,3:512\n1252#2,4:524\n1252#2,2:530\n774#2:532\n865#2,2:533\n1056#2:535\n1617#2,9:536\n1869#2:545\n1870#2:547\n1626#2:548\n1255#2:549\n774#2:550\n865#2,2:551\n1056#2:553\n1617#2,9:554\n1869#2:563\n1870#2:565\n1626#2:566\n382#3,7:505\n536#3:515\n521#3,6:516\n478#3:522\n424#3:523\n463#3:528\n413#3:529\n1#4:546\n1#4:564\n*S KotlinDebug\n*F\n+ 1 HKDLProductCatalog.kt\ncom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalogKt\n*L\n336#1:501\n336#1:502,3\n336#1:512,3\n338#1:524,4\n340#1:530,2\n342#1:532\n342#1:533,2\n343#1:535\n344#1:536,9\n344#1:545\n344#1:547\n344#1:548\n340#1:549\n388#1:550\n388#1:551,2\n389#1:553\n390#1:554,9\n390#1:563\n390#1:565\n390#1:566\n336#1:505,7\n337#1:515\n337#1:516,6\n338#1:522\n338#1:523\n340#1:528\n340#1:529\n344#1:546\n390#1:564\n*E\n"})
public final class HKDLProductCatalogKt {
    public static final DPADetailSectionItem convertToSectionItem(String str, Context context, Map<String, OnePlatformImportantDetail> map) {
        OnePlatformImportantDetail onePlatformImportantDetail;
        Intrinsics.checkNotNullParameter(str, "importantDetailsKey");
        Intrinsics.checkNotNullParameter(context, "context");
        if (map == null || !map.containsKey(str) || (onePlatformImportantDetail = map.get(str)) == null) {
            return null;
        }
        if (StringsKt.isBlank(onePlatformImportantDetail.getTitleKey()) && StringsKt.isBlank(onePlatformImportantDetail.getDescriptionKey())) {
            return null;
        }
        boolean zIsBlank = StringsKt.isBlank(onePlatformImportantDetail.getTitleKey());
        String strLocalize = C4Constants.LogDomain.DEFAULT;
        String strLocalize2 = !zIsBlank ? ViewKt.localize(context, onePlatformImportantDetail.getTitleKey()) : C4Constants.LogDomain.DEFAULT;
        if (!StringsKt.isBlank(onePlatformImportantDetail.getDescriptionKey())) {
            strLocalize = ViewKt.localize(context, onePlatformImportantDetail.getDescriptionKey());
        }
        return new DPADetailSectionItem.NormalText(strLocalize2, strLocalize);
    }

    private static final POIInfo getPoiInfoFromResponse(com.disney.commerce.hkdlcommercelib.models.responses.POIInfo pOIInfo) {
        return new POIInfo(pOIInfo.getName(), pOIInfo.getPoiCode(), pOIInfo.getFacilityId(), pOIInfo.getType(), pOIInfo.getTimeslot(), pOIInfo.getDisplayOrder(), pOIInfo.getHasSelectableTimeslot());
    }

    public static final boolean isDPAShowAndContainsTimeslot(ProductDetail productDetail) {
        Intrinsics.checkNotNullParameter(productDetail, "<this>");
        return productDetail.getIsTimeslotDPA() != null && productDetail.getIsShowDPA() != null && productDetail.getIsTimeslotDPA().booleanValue() && productDetail.getIsShowDPA().booleanValue();
    }

    public static final boolean isTimeBoundDPA(ProductDetail productDetail) {
        Intrinsics.checkNotNullParameter(productDetail, "<this>");
        return (productDetail.getIsTimeslotDPA() == null || productDetail.getIsShowDPA() == null || !productDetail.getIsTimeslotDPA().booleanValue() || productDetail.getIsShowDPA().booleanValue()) ? false : true;
    }

    public static final Map<String, List<PoiInformationEntity>> mapToPoiInformationEntityList(List<POIInfo> list, Context context) {
        String lowerCase;
        String strName;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            POIType type = ((POIInfo) obj).getType();
            Object arrayList = linkedHashMap.get(type);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getKey() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key = entry2.getKey();
            Intrinsics.checkNotNull(key);
            String lowerCase2 = ((POIType) key).name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            linkedHashMap3.put(lowerCase2, entry2.getValue());
        }
        SortedMap sortedMap = MapsKt.toSortedMap(linkedHashMap3, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalogKt$mapToPoiInformationEntityList$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((String) t, (String) t2);
            }
        });
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(sortedMap.size()));
        for (Map.Entry entry3 : sortedMap.entrySet()) {
            Object key2 = entry3.getKey();
            String str = (String) entry3.getKey();
            List list2 = (List) entry3.getValue();
            Intrinsics.checkNotNull(list2);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                POIType type2 = ((POIInfo) obj2).getType();
                if (type2 == null || (strName = type2.name()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = strName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                if (Intrinsics.areEqual(lowerCase, str)) {
                    arrayList2.add(obj2);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalogKt$mapToPoiInformationEntityList$lambda$4$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((POIInfo) t).getDisplayOrder(), ((POIInfo) t2).getDisplayOrder());
                }
            });
            ArrayList arrayList3 = new ArrayList();
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                PoiInformationEntity poiInformationEntity = toPoiInformationEntity((POIInfo) it.next(), context);
                if (poiInformationEntity != null) {
                    arrayList3.add(poiInformationEntity);
                }
            }
            linkedHashMap4.put(key2, arrayList3);
        }
        return linkedHashMap4;
    }

    public static final List<ShowInformationSummaryEntity> mapToShowInformationSummaryEntityList(List<POIInfo> list, Context context) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((POIInfo) obj).getType() == POIType.SHOW) {
                arrayList.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalogKt$mapToShowInformationSummaryEntityList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((POIInfo) t).getDisplayOrder(), ((POIInfo) t2).getDisplayOrder());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            ShowInformationSummaryEntity showInformationSummaryEntity = toShowInformationSummaryEntity((POIInfo) it.next(), context);
            if (showInformationSummaryEntity != null) {
                arrayList2.add(showInformationSummaryEntity);
            }
        }
        return arrayList2;
    }

    @SuppressLint({"VisibleForTests"})
    private static final PoiInformationEntity toPoiInformationEntity(POIInfo pOIInfo, Context context) {
        POIType type;
        String strName;
        String detailImageUrl;
        FacilityParkLocationDisplay locations;
        String detailsFromList;
        String name;
        String duration;
        Facility facilityFacilityInfo = pOIInfo.facilityInfo(context);
        String str = null;
        if (facilityFacilityInfo != null && (type = pOIInfo.getType()) != null && (strName = type.name()) != null) {
            String lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || (detailImageUrl = facilityFacilityInfo.getDetailImageUrl()) == null || (locations = facilityFacilityInfo.getLocations()) == null || (detailsFromList = locations.getDetailsFromList()) == null || (name = facilityFacilityInfo.getName()) == null) {
                return null;
            }
            if (pOIInfo.getType() == POIType.SHOW && (duration = facilityFacilityInfo.getDuration()) != null) {
                str = CoreXKt.readableDuration(duration);
            }
            return new PoiInformationEntity(pOIInfo.getPoiCode(), lowerCase, detailImageUrl, detailsFromList, name, str);
        }
        return null;
    }

    @SuppressLint({"VisibleForTests"})
    private static final ShowInformationSummaryEntity toShowInformationSummaryEntity(POIInfo pOIInfo, Context context) {
        Facility facilityFacilityInfo;
        FacilityParkLocationDisplay locations;
        String detailsFromList;
        String name;
        String duration;
        String str;
        if (pOIInfo.getType() != POIType.SHOW || (facilityFacilityInfo = pOIInfo.facilityInfo(context)) == null) {
            return null;
        }
        List<Schedule> listFacilitySchedules = pOIInfo.facilitySchedules(context);
        String detailImageUrl = facilityFacilityInfo.getDetailImageUrl();
        if (detailImageUrl == null || (locations = facilityFacilityInfo.getLocations()) == null || (detailsFromList = locations.getDetailsFromList()) == null || (name = facilityFacilityInfo.getName()) == null || (duration = facilityFacilityInfo.getDuration()) == null || (str = CoreXKt.readableDuration(duration)) == null) {
            return null;
        }
        return new ShowInformationSummaryEntity(pOIInfo.getPoiCode(), detailImageUrl, name, detailsFromList, str, CollectionsKt.joinToString$default(listFacilitySchedules, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.e
            public final Object invoke(Object obj) {
                return HKDLProductCatalogKt.toShowInformationSummaryEntity$lambda$0((Schedule) obj);
            }
        }, 30, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toShowInformationSummaryEntity$lambda$0(Schedule schedule) {
        Intrinsics.checkNotNullParameter(schedule, "it");
        DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
        Date date = schedule.getDate();
        Intrinsics.checkNotNullExpressionValue(date, "getDate(...)");
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
        return DateTimeUtils.formatTime$default(dateTimeUtils, date, null, null, locale, 6, null);
    }
}
