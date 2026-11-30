package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.support.section.e;
import com.disney.wdpro.support.sticky_header.k;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B3\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\r2\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListAdapter;", "Lcom/disney/wdpro/support/sticky_header/k;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapters", "stickyHeaderDelegateAdapter", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/commons/adapter/c;)V", "", "Lcom/disney/wdpro/support/section/e;", CheckInServiceConstantsKt.PATH_RESTAURANTS, "", "displayRestaurants", "(Ljava/util/List;)V", "locationModel", "displayLocationServicesDisabled", "(Lcom/disney/wdpro/commons/adapter/g;)V", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpListAdapter extends k<g> {

    @NotNull
    public static final String WALK_UP_LIST_ADAPTERS = "WALK_UP_LIST_DAs";

    @NotNull
    public static final String WALK_UP_LIST_STICKY_HEADER_DA = "WALK_UP_LIST_STICKY_HEADER_DA";
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalkUpListAdapter(@NotNull Map<Integer, ? extends c<?, ?>> map, @NotNull c<?, ?> cVar) {
        super(map, cVar);
        Intrinsics.checkNotNullParameter(map, "delegateAdapters");
        Intrinsics.checkNotNullParameter(cVar, "stickyHeaderDelegateAdapter");
    }

    public final void displayLocationServicesDisabled(@Nullable g locationModel) {
        setItemAndNotify(locationModel);
    }

    public final void displayRestaurants(@NotNull List<? extends e<g>> restaurants) {
        Intrinsics.checkNotNullParameter(restaurants, CheckInServiceConstantsKt.PATH_RESTAURANTS);
        setSectionsAndNotify(restaurants);
    }
}
