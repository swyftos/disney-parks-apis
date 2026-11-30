package com.disney.wdpro.dinecheckin.dine.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/BindableViewHolder;", "Lz9/a;", "VB", "Landroidx/recyclerview/widget/RecyclerView$g0;", "binding", "<init>", "(Lz9/a;)V", "Lz9/a;", "getBinding", "()Lz9/a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class BindableViewHolder<VB extends z9.a> extends RecyclerView.g0 {
    public static final int $stable = 8;

    @NotNull
    private final VB binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindableViewHolder(@NotNull VB vb) {
        super(vb.getRoot());
        Intrinsics.checkNotNullParameter(vb, "binding");
        this.binding = vb;
    }

    @NotNull
    public final VB getBinding() {
        return this.binding;
    }
}
