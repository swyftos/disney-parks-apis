package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.walkup.wait.model.ConflictWalkUpModelWrapper;
import com.disney.wdpro.dinecheckin.walkup.wait.model.WaitTimeFragmentModelWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "modelWrapper", "", "displayWaitTimes", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;)V", "model", "updateWaitTime", "displayLoader", "(Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/ConflictWalkUpModelWrapper;", "displayConflicts", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/ConflictWalkUpModelWrapper;)V", "displayError", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWaitTimeFragmentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeFragmentAdapter.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ListExt.kt\ncom/disney/wdpro/dinecheckin/ext/ListExtKt\n*L\n1#1,55:1\n1869#2,2:56\n360#2,7:59\n49#3:58\n50#3,4:66\n*S KotlinDebug\n*F\n+ 1 WaitTimeFragmentAdapter.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter\n*L\n18#1:56,2\n27#1:59,7\n27#1:58\n27#1:66,4\n*E\n"})
public final class WaitTimeFragmentAdapter extends com.disney.wdpro.commons.adapter.e<g> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaitTimeFragmentAdapter(@NotNull Map<Integer, ? extends com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public final void displayConflicts(@NotNull ConflictWalkUpModelWrapper model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        list.clear();
        list.addAll(model.toRecyclerViewModelList());
        notifyDataSetChanged();
    }

    public final void displayError(@NotNull g model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(model);
        notifyDataSetChanged();
    }

    public final void displayLoader(@NotNull g model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        list.clear();
        list.add(model);
        notifyDataSetChanged();
    }

    public final void displayWaitTimes(@NotNull WaitTimeFragmentModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        Iterator<T> it = modelWrapper.getModels().iterator();
        while (it.hasNext()) {
            com.disney.wdpro.commons.monitor.g.addIfPresent(this, (g) it.next());
        }
        notifyDataSetChanged();
    }

    public final void updateWaitTime(@NotNull WaitTimeFragmentModelWrapper model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((g) it.next()) instanceof EstimatedWaitTimeViewBinder.Model) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            notifyItemChanged(i, model.getEstimatedWaiTime());
        }
    }
}
