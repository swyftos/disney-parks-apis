package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.animation.Animator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.LayoutDineReservationDetailsCtaButtonsCancelBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$Model;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$Model;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ActionsListener;", "Companion", "ViewHolder", "Model", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelConfirmationDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 507;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ActionsListener;", "", "onConfirmCancellation", "", "onDenyCancellation", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onConfirmCancellation();

        void onDenyCancellation();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "cancelConfirmationLabel", "yesLabel", "noLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getCancelConfirmationLabel", "()Ljava/lang/String;", "getYesLabel", "getNoLabel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements com.disney.wdpro.commons.adapter.g {

        @NotNull
        private final String cancelConfirmationLabel;

        @NotNull
        private final String noLabel;

        @NotNull
        private final String yesLabel;

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "cancelConfirmationLabel");
            Intrinsics.checkNotNullParameter(str2, "yesLabel");
            Intrinsics.checkNotNullParameter(str3, "noLabel");
            this.cancelConfirmationLabel = str;
            this.yesLabel = str2;
            this.noLabel = str3;
        }

        @NotNull
        public final String getCancelConfirmationLabel() {
            return this.cancelConfirmationLabel;
        }

        @NotNull
        public final String getNoLabel() {
            return this.noLabel;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 507;
        }

        @NotNull
        public final String getYesLabel() {
            return this.yesLabel;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/LayoutDineReservationDetailsCtaButtonsCancelBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCancelConfirmationDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancelConfirmationDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,70:1\n20#2:71\n*S KotlinDebug\n*F\n+ 1 CancelConfirmationDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CancelConfirmationDA$ViewHolder\n*L\n28#1:71\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<LayoutDineReservationDetailsCtaButtonsCancelBinding> {
        final /* synthetic */ CancelConfirmationDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull CancelConfirmationDA cancelConfirmationDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = cancelConfirmationDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            LayoutDineReservationDetailsCtaButtonsCancelBinding layoutDineReservationDetailsCtaButtonsCancelBindingInflate = LayoutDineReservationDetailsCtaButtonsCancelBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(layoutDineReservationDetailsCtaButtonsCancelBindingInflate, "create(...)");
            super(layoutDineReservationDetailsCtaButtonsCancelBindingInflate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(final ViewHolder viewHolder, final CancelConfirmationDA cancelConfirmationDA, View view) {
            ((RecyclerView.g0) viewHolder).itemView.animate().alpha(0.0f).setDuration(600L).setListener(new com.disney.wdpro.facilityui.activities.a() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CancelConfirmationDA$ViewHolder$bind$2$1
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ((RecyclerView.g0) this.this$0).itemView.setVisibility(4);
                    cancelConfirmationDA.actionsListener.onDenyCancellation();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2(CancelConfirmationDA cancelConfirmationDA, View view) {
            cancelConfirmationDA.actionsListener.onConfirmCancellation();
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            getBinding().tvCancelThisReservation.setText(item.getCancelConfirmationLabel());
            getBinding().tvYesCancel.setText(item.getYesLabel());
            getBinding().tvNoCancel.setText(item.getNoLabel());
            RelativeLayout relativeLayout = getBinding().rlCtaCancelButtons;
            relativeLayout.setVisibility(0);
            relativeLayout.getLayoutParams().height = -2;
            RelativeLayout relativeLayout2 = getBinding().rlDineNoGoBack;
            final CancelConfirmationDA cancelConfirmationDA = this.this$0;
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CancelConfirmationDA.ViewHolder.bind$lambda$1(this.a, cancelConfirmationDA, view);
                }
            });
            RelativeLayout relativeLayout3 = getBinding().rlDineYesCancel;
            final CancelConfirmationDA cancelConfirmationDA2 = this.this$0;
            relativeLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CancelConfirmationDA.ViewHolder.bind$lambda$2(cancelConfirmationDA2, view);
                }
            });
        }
    }

    @Inject
    public CancelConfirmationDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
