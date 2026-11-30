package com.disney.wdpro.ma.das.cms.dynamicdata.common.content;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.domain.common.DasGuestQualifierContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tH\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonCmsToScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent;", "<init>", "()V", "map", "input", "toDasAdmissionTypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent$DasAdmissionType;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent$AdmissionType;", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCommonCmsToScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCommonCmsToScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonCmsToScreenContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,29:1\n463#2:30\n413#2:31\n1252#3,4:32\n*S KotlinDebug\n*F\n+ 1 DasCommonCmsToScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonCmsToScreenContentMapper\n*L\n23#1:30\n23#1:31\n23#1:32,4\n*E\n"})
public final class DasCommonCmsToScreenContentMapper implements ModelMapper<CommonContent, DasCommonScreenContent> {

    @NotNull
    private static final String ID_ENDING_DEFAULT = "ID Ending in";

    @Inject
    public DasCommonCmsToScreenContentMapper() {
    }

    private final Map<String, DasCommonScreenContent.DasAdmissionType> toDasAdmissionTypes(Map<String, CommonContent.AdmissionType> map) {
        if (map == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String assetId = ((CommonContent.AdmissionType) entry.getValue()).getAssetId();
            String str = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            if (assetId == null) {
                assetId = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
            String message = ((CommonContent.AdmissionType) entry.getValue()).getMessage();
            if (message != null) {
                str = message;
            }
            linkedHashMap.put(key, new DasCommonScreenContent.DasAdmissionType(assetId, str));
        }
        return linkedHashMap;
    }

    @NotNull
    public DasCommonScreenContent map(@NotNull CommonContent input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String requiredGuestTitle = input.getRequiredGuestTitle();
        if (requiredGuestTitle == null) {
            requiredGuestTitle = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        String currentUserSuffix = input.getCurrentUserSuffix();
        if (currentUserSuffix == null) {
            currentUserSuffix = DasGuestQualifierContent.DEFAULT_LOGGED_IN_USER_QUALIFIER;
        }
        Map<String, DasCommonScreenContent.DasAdmissionType> dasAdmissionTypes = toDasAdmissionTypes(input.getDlrAdmissionTypes());
        String norgiExpandedAccessibility = input.getNorgiExpandedAccessibility();
        String str = norgiExpandedAccessibility == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : norgiExpandedAccessibility;
        String norgiCollapsedAccessibility = input.getNorgiCollapsedAccessibility();
        String str2 = norgiCollapsedAccessibility == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : norgiCollapsedAccessibility;
        String idEnding = input.getIdEnding();
        if (idEnding == null) {
            idEnding = ID_ENDING_DEFAULT;
        }
        return new DasCommonScreenContent(requiredGuestTitle, currentUserSuffix, dasAdmissionTypes, str, str2, idEnding);
    }
}
