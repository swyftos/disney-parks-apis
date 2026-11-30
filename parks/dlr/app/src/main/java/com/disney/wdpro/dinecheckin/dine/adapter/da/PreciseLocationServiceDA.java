package com.disney.wdpro.dinecheckin.dine.adapter.da;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.databinding.DineLocationServicesItemBinding;
import com.disney.wdpro.dinecheckin.dine.adapter.model.PreciseLocationServicesRecyclerModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001a\u0019\u001bB\u001b\b\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00102\f\u0010\u000e\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ActionListener;", "actionListener", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ActionListener;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ViewHolder;Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;)V", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ActionListener;", "getActionListener", "()Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ActionListener;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Companion", "ViewHolder", "ActionListener", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreciseLocationServiceDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreciseLocationServiceDA.kt\ncom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
public final class PreciseLocationServiceDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, PreciseLocationServicesRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2008;

    @Nullable
    private final ActionListener actionListener;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ActionListener;", "", "requestPermission", "", "openAppSettings", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void openAppSettings();

        void requestPermission();
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/BindableViewHolder;", "Lcom/disney/wdpro/dinecheckin/databinding/DineLocationServicesItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA;Lcom/disney/wdpro/dinecheckin/databinding/DineLocationServicesItemBinding;)V", "header", "Landroid/widget/TextView;", "subHeader", "locationServices", "Landroid/widget/Button;", "viewGroup", "Landroid/view/View;", "bind", "", "item", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "bind$dinecheckin_release", "changeViewForRequestLocation", "changeViewForRequestPreciseLocation", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends BindableViewHolder<DineLocationServicesItemBinding> {

        @NotNull
        private final TextView header;

        @NotNull
        private final Button locationServices;

        @NotNull
        private final TextView subHeader;
        final /* synthetic */ PreciseLocationServiceDA this$0;

        @NotNull
        private final View viewGroup;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PreciseLocationServiceDA preciseLocationServiceDA, DineLocationServicesItemBinding dineLocationServicesItemBinding) {
            super(dineLocationServicesItemBinding);
            Intrinsics.checkNotNullParameter(dineLocationServicesItemBinding, "binding");
            this.this$0 = preciseLocationServiceDA;
            TextView textView = dineLocationServicesItemBinding.locationServicesViewGroup.headerTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "headerTextView");
            this.header = textView;
            TextView textView2 = dineLocationServicesItemBinding.locationServicesViewGroup.subHeaderTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "subHeaderTextView");
            this.subHeader = textView2;
            Button button = dineLocationServicesItemBinding.locationServicesViewGroup.locationServicesButton;
            Intrinsics.checkNotNullExpressionValue(button, "locationServicesButton");
            this.locationServices = button;
            ConstraintLayout root = dineLocationServicesItemBinding.locationServicesViewGroup.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            this.viewGroup = root;
        }

        private final void changeViewForRequestLocation(PreciseLocationServicesRecyclerModel item) {
            this.header.setText(item.getTitle());
            this.subHeader.setText(item.getSubtitle());
            Button button = this.locationServices;
            final PreciseLocationServiceDA preciseLocationServiceDA = this.this$0;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.dine.adapter.da.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PreciseLocationServiceDA.ViewHolder.changeViewForRequestLocation$lambda$0(preciseLocationServiceDA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void changeViewForRequestLocation$lambda$0(PreciseLocationServiceDA preciseLocationServiceDA, View view) {
            ActionListener actionListener = preciseLocationServiceDA.getActionListener();
            if (actionListener != null) {
                actionListener.requestPermission();
            }
        }

        private final void changeViewForRequestPreciseLocation(PreciseLocationServicesRecyclerModel item) {
            this.header.setText(item.getPreciseTitle());
            this.subHeader.setText(item.getPreciseSubtitle());
            this.locationServices.setText(this.this$0.getCopyProvider().getPreciseLocationRequiredCta());
            Button button = this.locationServices;
            final PreciseLocationServiceDA preciseLocationServiceDA = this.this$0;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.dine.adapter.da.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PreciseLocationServiceDA.ViewHolder.changeViewForRequestPreciseLocation$lambda$0(preciseLocationServiceDA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void changeViewForRequestPreciseLocation$lambda$0(PreciseLocationServiceDA preciseLocationServiceDA, View view) {
            ActionListener actionListener = preciseLocationServiceDA.getActionListener();
            if (actionListener != null) {
                actionListener.openAppSettings();
            }
        }

        public final void bind$dinecheckin_release(@NotNull PreciseLocationServicesRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getMatchParent()) {
                this.viewGroup.getLayoutParams().height = -1;
            }
            if (item.isPreciseLocationEnabled() || !item.isCourseLocationEnabled()) {
                changeViewForRequestLocation(item);
            } else {
                changeViewForRequestPreciseLocation(item);
            }
        }
    }

    @Inject
    public PreciseLocationServiceDA(@Nullable ActionListener actionListener, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider) {
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        this.actionListener = actionListener;
        this.copyProvider = dineCheckInCopyProvider;
    }

    @Nullable
    public final ActionListener getActionListener() {
        return this.actionListener;
    }

    @NotNull
    public final DineCheckInCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DineLocationServicesItemBinding dineLocationServicesItemBindingInflate = DineLocationServicesItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineLocationServicesItemBindingInflate, "inflate(...)");
        return new ViewHolder(this, dineLocationServicesItemBindingInflate);
    }

    public void onBindViewHolder(@Nullable ViewHolder holder, @Nullable PreciseLocationServicesRecyclerModel item) {
        if (item == null || holder == null) {
            return;
        }
        holder.bind$dinecheckin_release(item);
    }
}
