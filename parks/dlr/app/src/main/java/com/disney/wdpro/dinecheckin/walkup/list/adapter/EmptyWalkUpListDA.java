package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInFragmentWalkUpListEmptyLayoutBinding;
import com.disney.wdpro.dinecheckin.dine.adapter.da.BindableViewHolder;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA$ViewHolder;Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA$Model;)V", "Companion", "ViewHolder", "Model", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmptyWalkUpListDA implements c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1400;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "message", "<init>", "(Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        public Model(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int getViewType() {
            return 1400;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/BindableViewHolder;", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInFragmentWalkUpListEmptyLayoutBinding;", "binding", "<init>", "(Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInFragmentWalkUpListEmptyLayoutBinding;)V", "onBind", "", "item", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends BindableViewHolder<DineCheckInFragmentWalkUpListEmptyLayoutBinding> {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull DineCheckInFragmentWalkUpListEmptyLayoutBinding dineCheckInFragmentWalkUpListEmptyLayoutBinding) {
            super(dineCheckInFragmentWalkUpListEmptyLayoutBinding);
            Intrinsics.checkNotNullParameter(dineCheckInFragmentWalkUpListEmptyLayoutBinding, "binding");
        }

        public final void onBind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            getBinding().messageTextView.setText(item.getMessage());
        }
    }

    @Inject
    public EmptyWalkUpListDA() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DineCheckInFragmentWalkUpListEmptyLayoutBinding dineCheckInFragmentWalkUpListEmptyLayoutBindingInflate = DineCheckInFragmentWalkUpListEmptyLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineCheckInFragmentWalkUpListEmptyLayoutBindingInflate, "inflate(...)");
        return new ViewHolder(dineCheckInFragmentWalkUpListEmptyLayoutBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.onBind(item);
    }
}
