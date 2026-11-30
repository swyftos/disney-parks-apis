package com.disney.wdpro.ma.orion.cms.dynamicdata.select_time;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.SelectTime;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "assetTypeMapper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime$IneligibleReason;", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime$OrionIneligibleReason;", "mapToOrionIneligibleReasons", "(Ljava/util/Map;)Ljava/util/Map;", "input", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectTimeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectTimeMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n463#2:76\n413#2:77\n1252#3,4:78\n*S KotlinDebug\n*F\n+ 1 OrionSelectTimeMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeMapper\n*L\n69#1:76\n69#1:77\n69#1:78,4\n*E\n"})
public final class OrionSelectTimeMapper implements ModelMapper<SelectTime, OrionSelectTime> {

    @NotNull
    private final ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> assetTypeMapper;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionSelectTimeMapper(@NotNull o oVar, @NotNull ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "assetTypeMapper");
        this.crashHelper = oVar;
        this.assetTypeMapper = modelMapper;
    }

    private final Map<String, OrionSelectTime.OrionIneligibleReason> mapToOrionIneligibleReasons(Map<String, SelectTime.IneligibleReason> ineligibleReasons) {
        if (ineligibleReasons == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(ineligibleReasons.size()));
        Iterator<T> it = ineligibleReasons.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new OrionSelectTime.OrionIneligibleReason(((SelectTime.IneligibleReason) entry.getValue()).getDescription(), ((SelectTime.IneligibleReason) entry.getValue()).getDescriptionAccessibility()));
        }
        return linkedHashMap;
    }

    @NotNull
    public OrionSelectTime map(@NotNull SelectTime input) {
        Intrinsics.checkNotNullParameter(input, "input");
        OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) this.assetTypeMapper.map(new OrionCmsTextWithIcon("information", input.getTimeOptionsLimitedMessage(), input.getTimeOptionsLimitedAccessibility()));
        if (orionTextWithIcon == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon2 = orionTextWithIcon;
        OrionTextWithIcon orionTextWithIcon3 = (OrionTextWithIcon) this.assetTypeMapper.map(new OrionCmsTextWithIcon("purpleWarning", input.getResortGuestOnlyMessage(), input.getResortGuestOnlyMessageAccessibility()));
        if (orionTextWithIcon3 == null) {
            orionTextWithIcon3 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon4 = orionTextWithIcon3;
        OrionTextWithIcon orionTextWithIcon5 = (OrionTextWithIcon) this.assetTypeMapper.map(new OrionCmsTextWithIcon("information", input.getIneligibleGuestDescription(), input.getIneligibleGuestDescriptionAccessibility()));
        if (orionTextWithIcon5 == null) {
            orionTextWithIcon5 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon6 = orionTextWithIcon5;
        OrionTextWithIcon orionTextWithIcon7 = (OrionTextWithIcon) this.assetTypeMapper.map(new OrionCmsTextWithIcon("warning", input.getExperienceSoldOut(), input.getExperienceSoldOutAccessibility()));
        if (orionTextWithIcon7 == null) {
            orionTextWithIcon7 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon8 = orionTextWithIcon7;
        String pageTitle = input.getPageTitle();
        if (pageTitle == null) {
            pageTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "pageTitle");
        }
        String str = pageTitle;
        String searchByHourTitle = input.getSearchByHourTitle();
        if (searchByHourTitle == null) {
            searchByHourTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "searchByHourTitle");
        }
        String str2 = searchByHourTitle;
        String reserveATimeTitle = input.getReserveATimeTitle();
        if (reserveATimeTitle == null) {
            reserveATimeTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "reserveATimeTitle");
        }
        String str3 = reserveATimeTitle;
        Map<String, OrionSelectTime.OrionIneligibleReason> mapMapToOrionIneligibleReasons = mapToOrionIneligibleReasons(input.getIneligibleReasons());
        String ineligibleGuestSectionTitle = input.getIneligibleGuestSectionTitle();
        if (ineligibleGuestSectionTitle == null) {
            ineligibleGuestSectionTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ineligibleGuestSectionTitle");
        }
        return new OrionSelectTime(str, str2, str3, orionTextWithIcon2, orionTextWithIcon4, mapMapToOrionIneligibleReasons, ineligibleGuestSectionTitle, orionTextWithIcon6, orionTextWithIcon8, TextWithAccessibility.Companion.toAccessibilityText(input.getContinueCTA(), input.getContinueCTAAccessibility()));
    }
}
