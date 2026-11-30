package qs;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ=\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lqs/t;", "Lqs/c;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/commons/x;", "time", "Lqs/o;", "diningFacetStrategy", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lqs/o;)V", "Lau/x;", "finderItem", "", "f", "(Lau/x;)Ljava/lang/CharSequence;", "g", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facets", "Lws/i;", "waitTimes", "Lws/g;", "schedules", "b", "(Lau/x;Ljava/util/List;Lws/i;Lws/g;)Ljava/lang/CharSequence;", "Lqs/o;", "", "prefixEntertainmentListStatus", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class t extends c {

    @JvmField
    protected final o diningFacetStrategy;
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
    public t(Context context, com.disney.wdpro.commons.x xVar, o oVar) {
        super(context, xVar);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(oVar, "diningFacetStrategy");
        this.diningFacetStrategy = oVar;
        this.prefixEntertainmentListStatus = bp.m.a(context.getString(n2.fastpass_availability_entertainment_prefix));
    }

    @Override // qs.x
    public CharSequence b(au.x finderItem, List<FacilityFacet> facets, ws.i waitTimes, ws.g schedules) {
        Facility.FacilityDataType type = finderItem != null ? finderItem.getType() : null;
        return (type == null ? -1 : a.$EnumSwitchMapping$0[type.ordinal()]) == 1 ? this.prefixEntertainmentListStatus : "";
    }

    @Override // qs.x
    public CharSequence f(au.x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (finderItem.getType() != Facility.FacilityDataType.DINING && finderItem.getType() != Facility.FacilityDataType.DINING_EVENT) {
            return "";
        }
        CharSequence charSequenceC = this.diningFacetStrategy.c(finderItem);
        Intrinsics.checkNotNull(charSequenceC);
        return charSequenceC;
    }

    @Override // qs.x
    public CharSequence g(au.x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (finderItem.getType() != Facility.FacilityDataType.DINING && finderItem.getType() != Facility.FacilityDataType.DINING_EVENT) {
            return "";
        }
        CharSequence charSequenceD = this.diningFacetStrategy.d(finderItem);
        Intrinsics.checkNotNull(charSequenceD);
        return charSequenceD;
    }
}
