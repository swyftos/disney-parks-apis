package iu;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b%\u0010&R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'¨\u0006("}, d2 = {"Liu/f2;", "Liu/g1;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/squareup/otto/StickyEventBus;", "bus", "Lqt/m;", "facilityManager", "", "Lau/a0;", "properties", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "", "waitTimesSortOrderRegex", "Lqm/j;", "analyticsHelper", "Lwt/m;", "travelTimeProvider", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lqt/m;Ljava/util/List;Lcom/disney/wdpro/facilityui/fragments/y0;Ljava/lang/String;Lqm/j;Lwt/m;Lcom/disney/wdpro/commons/monitor/v;)V", "", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categories", "", "v1", "(Ljava/util/List;)V", "Liu/g1$b;", "R0", "()Liu/g1$b;", "", "K0", "()Z", "Lws/g;", "event", "onSchedulesUpdate", "(Lws/g;)V", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapPeekViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPeekViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/MapPeekViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class f2 extends g1 {
    private final String waitTimesSortOrderRegex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public f2(Context context, StickyEventBus stickyEventBus, qt.m mVar, List<au.a0> list, com.disney.wdpro.facilityui.fragments.y0 y0Var, @Named("WaitTimesSortingRegex") String str, qm.j jVar, wt.m mVar2, com.disney.wdpro.commons.monitor.v vVar) {
        super(context, stickyEventBus, mVar, list, y0Var, str, jVar, mVar2, vVar);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(mVar, "facilityManager");
        Intrinsics.checkNotNullParameter(list, "properties");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(str, "waitTimesSortOrderRegex");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mVar2, "travelTimeProvider");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        this.waitTimesSortOrderRegex = str;
    }

    @Override // iu.g1
    public boolean K0() {
        return false;
    }

    @Override // iu.g1
    public g1.b R0() {
        return null;
    }

    @Override // iu.g1
    @Subscribe
    public void onSchedulesUpdate(ws.g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onSchedulesUpdate(event);
    }

    @Override // iu.g1
    public void v1(List<? extends CategoryListItem> categories) {
        Object next;
        Intrinsics.checkNotNullParameter(categories, "categories");
        if (categories.isEmpty()) {
            return;
        }
        Iterator<T> it = categories.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((CategoryListItem) next).isDefaultDashboardCategory());
        CategoryListItem categoryListItem = (CategoryListItem) next;
        if (categoryListItem == null) {
            categoryListItem = categories.get(0);
        }
        t1(categoryListItem, false);
    }
}
