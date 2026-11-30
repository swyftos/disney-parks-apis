package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.n2;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0014\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J-\u0010\u0015\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facilityui/business/i0;", "Lcom/disney/wdpro/facilityui/business/x;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/l;)V", "Lro/x;", "finderItem", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facets", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimes", "Lcom/disney/wdpro/facilityui/event/g;", "schedules", "", "e", "(Lro/x;Ljava/util/List;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)Ljava/lang/CharSequence;", "f", "c", "(Lro/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)Ljava/lang/CharSequence;", "", "d", "(Lro/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)Z", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/l;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i0 implements x {

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    public i0(@NotNull Context context, @NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.context = context;
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence c(@Nullable ro.x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        return e(finderItem, null, waitTimes, schedules);
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(@NotNull ro.x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (waitTimes == null) {
            return false;
        }
        WaitTimeInfo waitTimeInfoH = waitTimes.h(finderItem.getId());
        Boolean boolValueOf = waitTimeInfoH != null ? Boolean.valueOf(waitTimeInfoH.isReservationOnly()) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence e(@Nullable ro.x finderItem, @Nullable List<FacilityFacet> facets, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        String string = this.context.getResources().getString(n2.cb_common_reservation_only);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequenceB = com.disney.wdpro.facilityui.adapters.d.b(lVar.c(string), androidx.core.content.a.getColor(this.context, f2.text_orange));
        Intrinsics.checkNotNullExpressionValue(charSequenceB, "colorStringWith(...)");
        return charSequenceB;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence f(@Nullable ro.x finderItem, @Nullable List<FacilityFacet> facets, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        return e(finderItem, facets, waitTimes, schedules);
    }
}
