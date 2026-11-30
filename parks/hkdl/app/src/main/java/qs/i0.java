package qs;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.f2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0014\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J-\u0010\u0015\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001c"}, d2 = {"Lqs/i0;", "Lqs/x;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lbp/l;", "glueTextUtil", "<init>", "(Landroid/content/Context;Lbp/l;)V", "Lau/x;", "finderItem", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facets", "Lws/i;", "waitTimes", "Lws/g;", "schedules", "", "b", "(Lau/x;Ljava/util/List;Lws/i;Lws/g;)Ljava/lang/CharSequence;", "d", "c", "(Lau/x;Lws/i;Lws/g;)Ljava/lang/CharSequence;", "", "e", "(Lau/x;Lws/i;Lws/g;)Z", "Landroid/content/Context;", "Lbp/l;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i0 implements x {
    private final Context context;
    private final bp.l glueTextUtil;

    @Inject
    public i0(Context context, bp.l lVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.context = context;
        this.glueTextUtil = lVar;
    }

    @Override // qs.x
    public CharSequence b(au.x finderItem, List<FacilityFacet> facets, ws.i waitTimes, ws.g schedules) {
        bp.l lVar = this.glueTextUtil;
        String string = this.context.getResources().getString(n2.cb_common_reservation_only);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequenceB = ns.d.b(lVar.c(string), androidx.core.content.a.getColor(this.context, f2.text_orange));
        Intrinsics.checkNotNullExpressionValue(charSequenceB, "colorStringWith(...)");
        return charSequenceB;
    }

    @Override // qs.x
    public CharSequence c(au.x finderItem, ws.i waitTimes, ws.g schedules) {
        return b(finderItem, null, waitTimes, schedules);
    }

    @Override // qs.x
    public CharSequence d(au.x finderItem, List<FacilityFacet> facets, ws.i waitTimes, ws.g schedules) {
        return b(finderItem, facets, waitTimes, schedules);
    }

    @Override // qs.x
    public boolean e(au.x finderItem, ws.i waitTimes, ws.g schedules) {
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
}
