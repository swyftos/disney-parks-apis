package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import com.coroutines.MMEConstants;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b%\u0010&R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/f2;", "Lcom/disney/wdpro/facilityui/viewmodels/g1;", "Landroid/content/Context;", "context", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityManager", "", "Lgp/b0;", "properties", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "", "waitTimesSortOrderRegex", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/facilityui/maps/provider/m;", "travelTimeProvider", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facilityui/manager/p;Ljava/util/List;Lcom/disney/wdpro/facilityui/fragments/y0;Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/facilityui/maps/provider/m;Lcom/disney/wdpro/commons/monitor/v;)V", "", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categories", "", "k1", "(Ljava/util/List;)V", "Lcom/disney/wdpro/facilityui/viewmodels/g1$b;", "E0", "()Lcom/disney/wdpro/facilityui/viewmodels/g1$b;", "", "y0", "()Z", "Lcom/disney/wdpro/facilityui/event/g;", MMEConstants.CUSTOM_INFO_LOG, "a1", "(Lcom/disney/wdpro/facilityui/event/g;)V", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapPeekViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPeekViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/MapPeekViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class f2 extends g1 {

    @NotNull
    private final String waitTimesSortOrderRegex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public f2(@NotNull Context context, @NotNull StickyEventBus stickyEventBus, @NotNull com.disney.wdpro.facilityui.manager.p pVar, @NotNull List<gp.b0> list, @NotNull com.disney.wdpro.facilityui.fragments.y0 y0Var, @Named("WaitTimesSortingRegex") @NotNull String str, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.facilityui.maps.provider.m mVar, @NotNull com.disney.wdpro.commons.monitor.v vVar) {
        super(context, stickyEventBus, pVar, list, y0Var, str, kVar, mVar, vVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(pVar, "facilityManager");
        Intrinsics.checkNotNullParameter(list, "properties");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(str, "waitTimesSortOrderRegex");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mVar, "travelTimeProvider");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        this.waitTimesSortOrderRegex = str;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.g1
    @Nullable
    public g1.b E0() {
        return null;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.g1
    @Subscribe
    public void a1(@NotNull com.disney.wdpro.facilityui.event.g event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.a1(event);
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.g1
    public void k1(@NotNull List<? extends CategoryListItem> categories) {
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
        i1(categoryListItem, false);
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.g1
    public boolean y0() {
        return false;
    }
}
