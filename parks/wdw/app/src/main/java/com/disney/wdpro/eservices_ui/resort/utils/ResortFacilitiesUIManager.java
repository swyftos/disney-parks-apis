package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.event.g;
import com.google.common.collect.o;
import gp.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\r\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager;", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/facilityui/event/g;", "lookupSchedules", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resortFacilityId", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityType", "Lkotlin/Pair;", "", "Lgp/x;", "fetchRelatedFacilities", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GroupedFacetsEvent", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortFacilitiesUIManager {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager$GroupedFacetsEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/google/common/collect/o;", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class GroupedFacetsEvent extends t<o<String, FacilityFacet>> {
    }

    @Nullable
    Object fetchRelatedFacilities(@Nullable String str, @Nullable Facility.FacilityDataType facilityDataType, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Pair<? extends Facility.FacilityDataType, ? extends List<? extends x>>>> continuation);

    @Nullable
    Object lookupSchedules(@NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends g>> continuation);
}
