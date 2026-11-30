package com.disney.wdpro.dinecheckin.dine.adapter.da;

import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0011\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/commons/adapter/g;", "VT", "", "", "layoutResId", "<init>", "(I)V", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "viewHolder", "recyclerModel", "", "bind", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "", "payload", "bindPayload", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;Lcom/disney/wdpro/commons/adapter/g;Ljava/util/List;)V", "I", "getLayoutResId", "()I", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class WiredViewBinder<VT extends g> {
    public static final int $stable = 0;
    private final int layoutResId;

    public WiredViewBinder(int i) {
        this.layoutResId = i;
    }

    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull VT recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
    }

    public void bindPayload(@NotNull CacheViewHolder viewHolder, @NotNull VT recyclerModel, @NotNull List<Object> payload) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    public final int getLayoutResId() {
        return this.layoutResId;
    }
}
