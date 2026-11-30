package com.disney.wdpro.dinecheckin.dine.adapter.da;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.dinecheckin.databinding.DineSimpleHeaderBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextDA$ViewHolder;Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextRecyclerModel;)V", "Companion", "ViewHolder", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SimpleTextDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, SimpleTextRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2006;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/BindableViewHolder;", "Lcom/disney/wdpro/dinecheckin/databinding/DineSimpleHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/dinecheckin/databinding/DineSimpleHeaderBinding;)V", "bind", "", "item", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextRecyclerModel;", "bind$dinecheckin_release", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends BindableViewHolder<DineSimpleHeaderBinding> {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull DineSimpleHeaderBinding dineSimpleHeaderBinding) {
            super(dineSimpleHeaderBinding);
            Intrinsics.checkNotNullParameter(dineSimpleHeaderBinding, "binding");
        }

        public final void bind$dinecheckin_release(@NotNull SimpleTextRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = getBinding().headerTexView;
            textView.setText(StringsKt.trim(StringExtKt.toHtml(item.getText())));
            Integer color = item.getColor();
            if (color != null) {
                textView.setTextColor(androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), color.intValue()));
            }
            Float textSize = item.getTextSize();
            if (textSize != null) {
                textView.setTextSize(1, textSize.floatValue());
            }
        }
    }

    @Inject
    public SimpleTextDA() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DineSimpleHeaderBinding dineSimpleHeaderBindingInflate = DineSimpleHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineSimpleHeaderBindingInflate, "inflate(...)");
        return new ViewHolder(dineSimpleHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull SimpleTextRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dinecheckin_release(item);
    }
}
