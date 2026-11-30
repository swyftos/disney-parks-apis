package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiSpecialRequestsCtaRecyclerItemBinding;
import com.disney.wdpro.support.util.u;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ActionsListener;", "getActionsListener", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialRequestDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, SpecialRequestRecyclerModel> {
    public static final int VIEW_TYPE = 106;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ActionsListener;", "", "onAddSpecialRequestSelected", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onAddSpecialRequestSelected();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSpecialRequestsCtaRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA;Landroid/view/ViewGroup;)V", "addSpecialRequest", "Landroid/widget/Button;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSpecialRequestDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,58:1\n20#2:59\n*S KotlinDebug\n*F\n+ 1 SpecialRequestDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestDA$ViewHolder\n*L\n30#1:59\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiSpecialRequestsCtaRecyclerItemBinding> {

        @NotNull
        private final Button addSpecialRequest;
        final /* synthetic */ SpecialRequestDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull final SpecialRequestDA specialRequestDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = specialRequestDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiSpecialRequestsCtaRecyclerItemBinding dineUiSpecialRequestsCtaRecyclerItemBindingInflate = DineUiSpecialRequestsCtaRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiSpecialRequestsCtaRecyclerItemBindingInflate, "create(...)");
            super(dineUiSpecialRequestsCtaRecyclerItemBindingInflate);
            HyperionButton hyperionButton = getBinding().btnAddSpecialRequest;
            Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnAddSpecialRequest");
            this.addSpecialRequest = hyperionButton;
            hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SpecialRequestDA.ViewHolder._init_$lambda$0(specialRequestDA, view);
                }
            });
            getBinding().getRoot().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.f
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    SpecialRequestDA.ViewHolder._init_$lambda$1(view, z);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(SpecialRequestDA specialRequestDA, View view) {
            specialRequestDA.getActionsListener().onAddSpecialRequestSelected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(View view, boolean z) {
            view.clearFocus();
            u.c(view);
        }

        public final void bind$dine_ui_release(@NotNull SpecialRequestRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = getBinding().getRoot().getContext();
            String string = item.getAppliedRequests() > 0 ? context.getString(R.string.dine_booking_form_add_special_request_quantity, Integer.valueOf(item.getAppliedRequests())) : context.getString(R.string.dine_booking_form_add_special_request);
            Intrinsics.checkNotNull(string);
            this.addSpecialRequest.setText(string);
        }
    }

    @Inject
    public SpecialRequestDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @NotNull
    public final ActionsListener getActionsListener() {
        return this.actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull SpecialRequestRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
