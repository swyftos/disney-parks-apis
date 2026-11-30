package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.content.Context;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.detail.models.MAAccessibilityInfoUIModel;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ)\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u0014\u0010\u0013J)\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u0015\u0010\u0013J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u00192\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MAFacilityFacetInfoProvider;", "", "Lcom/disney/wdpro/facilityui/manager/i;", "facilityCategoryConfig", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "parkDestinationHandler", "<init>", "(Lcom/disney/wdpro/facilityui/manager/i;Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;)V", "", "getAgesFacetId", "()Ljava/lang/String;", "getHealthConcernsFacetId", "", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facetsMap", "getHeightInfo", "(Ljava/util/Map;)Ljava/lang/String;", "getThrillInfo", "getAgeInfo", "Lcom/disney/wdpro/ma/detail/ui/detail/models/MAAccessibilityInfoUIModel;", "getAccessibilityInfo", "(Ljava/util/Map;)Ljava/util/List;", "", "hasHealthConcerns", "(Ljava/util/Map;)Z", "Lcom/disney/wdpro/facilityui/manager/i;", "Landroid/content/Context;", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAFacilityFacets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAFacilityFacets.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/MAFacilityFacetInfoProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n296#2,2:102\n1696#2,8:110\n1642#2,10:119\n1915#2:129\n1916#2:131\n1652#2:132\n1807#2,3:133\n78#3:104\n99#3,5:105\n1#4:118\n1#4:130\n*S KotlinDebug\n*F\n+ 1 MAFacilityFacets.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/MAFacilityFacetInfoProvider\n*L\n52#1:102,2\n62#1:110,8\n64#1:119,10\n64#1:129\n64#1:131\n64#1:132\n78#1:133,3\n61#1:104\n61#1:105,5\n64#1:130\n*E\n"})
public final class MAFacilityFacetInfoProvider {

    @NotNull
    public static final String ANY_HEIGHT = "Any Height";

    @NotNull
    private static final String DLR_ALL_AGES_FACET_ID = "17436911";

    @NotNull
    private static final String DLR_HEALTH_CONCERNS_URL_FACET_ID = "17436889";

    @NotNull
    private static final String WDW_ALL_AGES_FACET_ID = "16669938";

    @NotNull
    private static final String WDW_HEALTH_CONCERNS_URL_FACET_ID = "16669944";

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.i facilityCategoryConfig;

    @NotNull
    private final ParkDestinationSpecificHandler parkDestinationHandler;

    @Inject
    public MAFacilityFacetInfoProvider(@NotNull com.disney.wdpro.facilityui.manager.i iVar, @NotNull Context context, @NotNull ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        Intrinsics.checkNotNullParameter(iVar, "facilityCategoryConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parkDestinationSpecificHandler, "parkDestinationHandler");
        this.facilityCategoryConfig = iVar;
        this.context = context;
        this.parkDestinationHandler = parkDestinationSpecificHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getAgeInfo$lambda$0$1(FacilityFacet facilityFacet) {
        Intrinsics.checkNotNullParameter(facilityFacet, "it");
        String value = facilityFacet.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    private final String getAgesFacetId() {
        return this.parkDestinationHandler.getIsWdwDestination() ? WDW_ALL_AGES_FACET_ID : DLR_ALL_AGES_FACET_ID;
    }

    private final String getHealthConcernsFacetId() {
        return this.parkDestinationHandler.getIsWdwDestination() ? WDW_HEALTH_CONCERNS_URL_FACET_ID : DLR_HEALTH_CONCERNS_URL_FACET_ID;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getThrillInfo$lambda$0$0(FacilityFacet facilityFacet) {
        Intrinsics.checkNotNullParameter(facilityFacet, "it");
        String value = facilityFacet.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @NotNull
    public final List<MAAccessibilityInfoUIModel> getAccessibilityInfo(@NotNull Map<String, ? extends List<FacilityFacet>> facetsMap) {
        MAAccessibilityInfoUIModel mAAccessibilityInfoUIModel;
        Intrinsics.checkNotNullParameter(facetsMap, "facetsMap");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ? extends List<FacilityFacet>>> it = facetsMap.entrySet().iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, it.next().getValue());
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((FacilityFacet) obj).getFacetId())) {
                arrayList2.add(obj);
            }
        }
        List<ro.a> listC = this.facilityCategoryConfig.c(arrayList2);
        Intrinsics.checkNotNullExpressionValue(listC, "run(...)");
        ArrayList arrayList3 = new ArrayList();
        for (ro.a aVar : listC) {
            if (aVar == null) {
                mAAccessibilityInfoUIModel = null;
            } else {
                MAColorType.MAResourceColor mAResourceColor = new MAColorType.MAResourceColor(R.color.text_dark_blue);
                String string = this.context.getString(aVar.getIconResourceId());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = new MAImageAssetType.MAPeptasiaIcon(string, 24.0f, mAResourceColor);
                String displayString = aVar.getDisplayString();
                Intrinsics.checkNotNullExpressionValue(displayString, "getDisplayString(...)");
                mAAccessibilityInfoUIModel = new MAAccessibilityInfoUIModel(mAPeptasiaIcon, displayString);
            }
            if (mAAccessibilityInfoUIModel != null) {
                arrayList3.add(mAAccessibilityInfoUIModel);
            }
        }
        return arrayList3;
    }

    @Nullable
    public final String getAgeInfo(@NotNull Map<String, ? extends List<FacilityFacet>> facetsMap) {
        String value;
        Intrinsics.checkNotNullParameter(facetsMap, "facetsMap");
        List<FacilityFacet> list = facetsMap.get(MAFacilityFacetType.AGE.getId());
        Object obj = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<FacilityFacet> list2 = list;
        for (Object obj2 : list2) {
            if (Intrinsics.areEqual(((FacilityFacet) obj2).getFacetId(), getAgesFacetId())) {
                obj = obj2;
                break;
            }
        }
        FacilityFacet facilityFacet = (FacilityFacet) obj;
        return (facilityFacet == null || (value = facilityFacet.getValue()) == null) ? CollectionsKt.joinToString$default(list2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.a
            public final Object invoke(Object obj3) {
                return MAFacilityFacetInfoProvider.getAgeInfo$lambda$0$1((FacilityFacet) obj3);
            }
        }, 31, (Object) null) : value;
    }

    @Nullable
    public final String getHeightInfo(@NotNull Map<String, ? extends List<FacilityFacet>> facetsMap) {
        Intrinsics.checkNotNullParameter(facetsMap, "facetsMap");
        List<FacilityFacet> list = facetsMap.get(MAFacilityFacetType.HEIGHT.getId());
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0).getValue();
    }

    @Nullable
    public final String getThrillInfo(@NotNull Map<String, ? extends List<FacilityFacet>> facetsMap) {
        Intrinsics.checkNotNullParameter(facetsMap, "facetsMap");
        List<FacilityFacet> list = facetsMap.get(MAFacilityFacetType.THRILL_FACTOR.getId());
        if (list == null || list.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.b
            public final Object invoke(Object obj) {
                return MAFacilityFacetInfoProvider.getThrillInfo$lambda$0$0((FacilityFacet) obj);
            }
        }, 31, (Object) null);
    }

    public final boolean hasHealthConcerns(@NotNull Map<String, ? extends List<FacilityFacet>> facetsMap) {
        Intrinsics.checkNotNullParameter(facetsMap, "facetsMap");
        List<FacilityFacet> list = facetsMap.get(MAFacilityFacetType.PHYSICAL_CONSIDERATIONS.getId());
        if (list != null) {
            List<FacilityFacet> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((FacilityFacet) it.next()).getFacetId(), getHealthConcernsFacetId())) {
                    return true;
                }
            }
        }
        return false;
    }
}
