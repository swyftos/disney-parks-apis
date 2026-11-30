package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.Facility;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/h;", "Lcom/disney/wdpro/facilityui/manager/m;", "", "facilityTypeOverridingResolvers", "<init>", "(Ljava/util/List;)V", "Lcom/disney/wdpro/facility/model/Facility;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "Lro/w;", "type", "a", "(Lcom/disney/wdpro/facility/model/Facility;Lro/w;)Lro/w;", "Ljava/util/List;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityTypeOverridingResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityTypeOverridingResolver.kt\ncom/disney/wdpro/facilityui/manager/CompositeFacilityTypeOverridingResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1915#2,2:92\n*S KotlinDebug\n*F\n+ 1 FacilityTypeOverridingResolver.kt\ncom/disney/wdpro/facilityui/manager/CompositeFacilityTypeOverridingResolver\n*L\n31#1:92,2\n*E\n"})
public final class h implements m {

    @NotNull
    private final List<m> facilityTypeOverridingResolvers;

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull List<? extends m> list) {
        Intrinsics.checkNotNullParameter(list, "facilityTypeOverridingResolvers");
        this.facilityTypeOverridingResolvers = list;
    }

    @Override // com.disney.wdpro.facilityui.manager.m
    @NotNull
    public ro.w a(@NotNull Facility facility, @NotNull ro.w type) {
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<T> it = this.facilityTypeOverridingResolvers.iterator();
        while (it.hasNext()) {
            type = ((m) it.next()).a(facility, type);
        }
        return type;
    }
}
