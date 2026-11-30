package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInWalkUpListStickyHeaderBinding;
import com.disney.wdpro.dinecheckin.dine.adapter.da.BindableViewHolder;
import com.disney.wdpro.support.section.e;
import com.disney.wdpro.support.sticky_header.f;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u0011B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA;", "Lcom/disney/wdpro/support/sticky_header/f;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA$ViewHolder;Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA$Model;)V", "onBindStickyHeaderViewHolder", "ViewHolder", "Model", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpListStickyHeaderDA implements f<ViewHolder, Model> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA$Model;", "Lcom/disney/wdpro/support/section/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "viewType", "", "header", "", "items", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model extends e<g> {
        public static final int $stable = 8;

        @NotNull
        private final String header;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Model(int i, @NotNull String str, @NotNull List<? extends g> list) {
            super(new e.a().p(i).m(list));
            Intrinsics.checkNotNullParameter(str, "header");
            Intrinsics.checkNotNullParameter(list, "items");
            this.header = str;
        }

        @NotNull
        public final String getHeader() {
            return this.header;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/BindableViewHolder;", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpListStickyHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA;Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpListStickyHeaderBinding;)V", "onBind", "", "item", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends BindableViewHolder<DineCheckInWalkUpListStickyHeaderBinding> {
        final /* synthetic */ WalkUpListStickyHeaderDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull WalkUpListStickyHeaderDA walkUpListStickyHeaderDA, DineCheckInWalkUpListStickyHeaderBinding dineCheckInWalkUpListStickyHeaderBinding) {
            super(dineCheckInWalkUpListStickyHeaderBinding);
            Intrinsics.checkNotNullParameter(dineCheckInWalkUpListStickyHeaderBinding, "binding");
            this.this$0 = walkUpListStickyHeaderDA;
        }

        public final void onBind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            getBinding().headerTexView.setText(item.getHeader());
        }
    }

    @Inject
    public WalkUpListStickyHeaderDA() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindStickyHeaderViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.onBind(item);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DineCheckInWalkUpListStickyHeaderBinding dineCheckInWalkUpListStickyHeaderBindingInflate = DineCheckInWalkUpListStickyHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineCheckInWalkUpListStickyHeaderBindingInflate, "inflate(...)");
        return new ViewHolder(this, dineCheckInWalkUpListStickyHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.onBind(item);
    }
}
