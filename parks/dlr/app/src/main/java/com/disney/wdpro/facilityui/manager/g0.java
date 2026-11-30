package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/g0;", "Lcom/disney/wdpro/facilityui/manager/m;", "Lcom/disney/wdpro/facilityui/manager/i;", "facetCategoryConfig", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "Lro/w;", "overridingFacilityTypes", "<init>", "(Lcom/disney/wdpro/facilityui/manager/i;Ljava/util/Map;)V", "Lcom/disney/wdpro/facility/model/Facility;", "", "b", "(Lcom/disney/wdpro/facility/model/Facility;)Z", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "type", "a", "(Lcom/disney/wdpro/facility/model/Facility;Lro/w;)Lro/w;", "Lcom/disney/wdpro/facilityui/manager/i;", "Ljava/util/Map;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g0 implements m {

    @NotNull
    private final i facetCategoryConfig;

    @NotNull
    private final Map<Facility.FacilityDataType, ro.w> overridingFacilityTypes;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Facility.FacilityDataType.values().length];
            try {
                iArr[Facility.FacilityDataType.DINING_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Facility.FacilityDataType.DINING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g0(@NotNull i iVar, @NotNull Map<Facility.FacilityDataType, ? extends ro.w> map) {
        Intrinsics.checkNotNullParameter(iVar, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(map, "overridingFacilityTypes");
        this.facetCategoryConfig = iVar;
        this.overridingFacilityTypes = map;
    }

    private final boolean b(Facility facility) {
        return !FacilityFacet.filterById(facility.getFacets(), this.facetCategoryConfig.j(ro.j.a.MOBILE_ORDER)).isEmpty();
    }

    @Override // com.disney.wdpro.facilityui.manager.m
    @NotNull
    public ro.w a(@NotNull Facility facility, @NotNull ro.w type) {
        ro.w wVar;
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        Intrinsics.checkNotNullParameter(type, "type");
        Facility.FacilityDataType type2 = facility.getType();
        int i = type2 == null ? -1 : a.$EnumSwitchMapping$0[type2.ordinal()];
        return ((i == 1 || i == 2) && b(facility) && (wVar = this.overridingFacilityTypes.get(facility.getType())) != null) ? wVar : type;
    }
}
