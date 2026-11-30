package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.n2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ=\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facilityui/business/t;", "Lcom/disney/wdpro/facilityui/business/c;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/facilityui/business/o;", "diningFacetStrategy", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/facilityui/business/o;)V", "Lro/x;", "finderItem", "", "a", "(Lro/x;)Ljava/lang/CharSequence;", "g", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facets", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimes", "Lcom/disney/wdpro/facilityui/event/g;", "schedules", "e", "(Lro/x;Ljava/util/List;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)Ljava/lang/CharSequence;", "Lcom/disney/wdpro/facilityui/business/o;", "", "prefixEntertainmentListStatus", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class t extends c {

    @JvmField
    @NotNull
    protected final o diningFacetStrategy;

    @NotNull
    private final String prefixEntertainmentListStatus;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Facility.FacilityDataType.values().length];
            try {
                iArr[Facility.FacilityDataType.ENTERTAINMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(@NotNull Context context, @NotNull com.disney.wdpro.commons.x xVar, @NotNull o oVar) {
        super(context, xVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(oVar, "diningFacetStrategy");
        this.diningFacetStrategy = oVar;
        this.prefixEntertainmentListStatus = com.disney.wdpro.commons.utils.m.a(context.getString(n2.fastpass_availability_entertainment_prefix));
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence a(@NotNull ro.x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (finderItem.getType() != Facility.FacilityDataType.DINING && finderItem.getType() != Facility.FacilityDataType.DINING_EVENT) {
            return "";
        }
        CharSequence charSequenceC = this.diningFacetStrategy.c(finderItem);
        Intrinsics.checkNotNull(charSequenceC);
        return charSequenceC;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence e(@Nullable ro.x finderItem, @Nullable List<FacilityFacet> facets, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        Facility.FacilityDataType type = finderItem != null ? finderItem.getType() : null;
        return (type == null ? -1 : a.$EnumSwitchMapping$0[type.ordinal()]) == 1 ? this.prefixEntertainmentListStatus : "";
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence g(@NotNull ro.x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (finderItem.getType() != Facility.FacilityDataType.DINING && finderItem.getType() != Facility.FacilityDataType.DINING_EVENT) {
            return "";
        }
        CharSequence charSequenceD = this.diningFacetStrategy.d(finderItem);
        Intrinsics.checkNotNull(charSequenceD);
        return charSequenceD;
    }
}
